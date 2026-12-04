package dev.arandu.tribes.landtravel;

import dev.arandu.tribes.chronicle.WorldChronicle;
import dev.arandu.tribes.config.LivingWorldConfig;
import dev.arandu.tribes.events.DomainEvent;
import dev.arandu.tribes.events.DomainEventType;
import dev.arandu.tribes.events.GlobalEventBus;
import dev.arandu.tribes.landtravel.transport.CulturalTransportPolicy;
import dev.arandu.tribes.landtravel.transport.TransportCapabilityRegistry;
import dev.arandu.tribes.living.SettlementRecord;
import dev.arandu.tribes.simlab.SimWorldSpi;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import org.jetbrains.annotations.Nullable;

import java.util.*;

/**
 * Autonomous Caravan & Traveling Merchant scheduler, cargo warehouse reservation coordinator,
 * stuck-recovery engine, multimodal bridge/river stepper, and chronicle/event publisher.
 */
public final class CaravanManager {
    private final Map<UUID, CaravanRecord> caravans = new LinkedHashMap<>();
    private final LandRouteGraph routeGraph = new LandRouteGraph();
    private int completedTripsCount = 0;
    private int totalTradeUnitsMoved = 0;

    public LandRouteGraph routeGraph() {
        return routeGraph;
    }

    public synchronized Collection<CaravanRecord> all() {
        return Collections.unmodifiableCollection(caravans.values());
    }

    public synchronized int activeCount() {
        int c = 0;
        for (CaravanRecord cr : caravans.values()) {
            if (!cr.isTerminal()) c++;
        }
        return c;
    }

    public synchronized int completedTripsCount() { return completedTripsCount; }
    public synchronized int totalTradeUnitsMoved() { return totalTradeUnitsMoved; }

    /**
     * Dispatches a new cargo-backed caravan between origin and dest if transport, route & stock allow.
     */
    public synchronized @Nullable CaravanRecord dispatchCaravan(
        SettlementRecord origin,
        SettlementRecord dest,
        CaravanRecord.CaravanKind kind,
        Map<String, Integer> requestedCargo,
        @Nullable BlockPos availableBridgePos,
        @Nullable String bridgeId,
        SimWorldSpi.TerrainSnapshot terrain,
        GlobalEventBus eventBus,
        long nowTick
    ) {
        if (origin == null || dest == null || origin.settlementId.equals(dest.settlementId)) return null;
        if (origin.ruinState || dest.ruinState) return null;
        if (activeCount() >= LivingWorldConfig.maxActiveCaravans()) return null;

        // Deduplicate: max 1 active caravan per origin->dest direction
        for (CaravanRecord existing : caravans.values()) {
            if (!existing.isTerminal()
                && existing.originSettlementId.equals(origin.settlementId)
                && existing.destSettlementId.equals(dest.settlementId)) {
                return null;
            }
        }

        // Verify real stock reservation (zero item fabrication)
        Map<String, Integer> actualCargo = new LinkedHashMap<>();
        int totalQty = 0;
        for (var e : requestedCargo.entrySet()) {
            int have = origin.unreservedStockOf(e.getKey());
            int take = Math.min(have, Math.max(0, e.getValue()));
            if (take > 0) {
                actualCargo.put(e.getKey(), take);
                totalQty += take;
            }
        }
        if (kind == CaravanRecord.CaravanKind.TRADE && totalQty <= 0) return null;

        boolean heavyCargo = totalQty >= 16;
        boolean routeHasBridge = availableBridgePos != null && bridgeId != null;
        boolean waterBlocked = terrain != null && terrain.crossesNavigableWater(origin.centerPos, dest.centerPos) && !routeHasBridge;

        var transportPlan = CulturalTransportPolicy.resolveBestPlan(origin.civilizationId, heavyCargo, !waterBlocked);
        LandRouteGraph.NavigabilityProfile profile = LandRouteGraph.NavigabilityProfile.valueOf(transportPlan.transportClass().navigabilityProfileId);

        LandRouteGraph.RegionalRoute route = routeGraph.planOrUpdateRoute(
            origin.settlementId, origin.centerPos,
            dest.settlementId, dest.centerPos,
            availableBridgePos, bridgeId, terrain, profile, nowTick
        );
        if (!route.isPassableFor(profile)) {
            if (eventBus != null && route.blockingWaterPos != null) {
                eventBus.publish(DomainEvent.confirmed(DomainEventType.OBSTACLE_DISCOVERED, nowTick, "caravans")
                    .settlementId(origin.settlementId)
                    .civilizationId(origin.civilizationId)
                    .position(route.blockingWaterPos)
                    .put("obstacle", "WIDE_RIVER")
                    .put("destSettlement", dest.settlementId)
                    .significance(DomainEvent.Significance.REGIONAL)
                    .visibility(DomainEvent.Visibility.REGIONAL)
                    .idempotencyKey("obs_river:" + route.routeId)
                    .build());
            }
            return null;
        }

        // Reserve & withdraw physical stock from origin cleanly
        for (var e : actualCargo.entrySet()) {
            int prev = origin.mirroredPhysicalStock.getOrDefault(e.getKey(), 0);
            origin.mirroredPhysicalStock.put(e.getKey(), Math.max(0, prev - e.getValue()));
        }

        UUID cid = UUID.randomUUID();
        CaravanRecord rec = new CaravanRecord(
            cid, origin.settlementId, dest.settlementId, origin.civilizationId, kind, origin.centerPos, nowTick
        );
        rec.transportProviderId = transportPlan.selectedProviderId();
        rec.profile = profile;
        rec.outboundCargo.putAll(actualCargo);
        rec.cargoReservedAtOrigin = true;
        rec.plannedLegs.addAll(route.legs);
        rec.state = CaravanRecord.CaravanState.EN_ROUTE;
        rec.crewRoles.put(UUID.randomUUID(), CaravanRecord.CaravanRole.CARAVAN_LEADER);
        rec.crewRoles.put(UUID.randomUUID(), CaravanRecord.CaravanRole.CARAVAN_GUARD);
        caravans.put(cid, rec);

        if (eventBus != null) {
            eventBus.publish(DomainEvent.confirmed(DomainEventType.CARAVAN_LAUNCHED, nowTick, "caravans")
                .settlementId(origin.settlementId)
                .civilizationId(origin.civilizationId)
                .position(origin.centerPos)
                .addInvolvedEntity(cid.toString())
                .put("destination", dest.settlementId)
                .put("transport", rec.transportProviderId)
                .put("cargoUnits", totalQty)
                .significance(DomainEvent.Significance.LOCAL)
                .visibility(DomainEvent.Visibility.REGIONAL)
                .idempotencyKey("caravan_launch:" + cid)
                .build());
        }
        return rec;
    }

    /**
     * Advances all active caravans along their multi-leg land / bridge / river paths,
     * executing atomic unloading, return leg, diegetic news exchange, and stuck recovery.
     */
    public synchronized void stepAll(
        SimWorldSpi.SettlementRepository repo,
        @Nullable WorldChronicle chronicle,
        long tickDelta,
        long nowTick
    ) {
        if (repo == null || tickDelta <= 0) return;

        for (CaravanRecord cr : caravans.values()) {
            if (cr.isTerminal()) continue;

            if (cr.state == CaravanRecord.CaravanState.RESTING_CAMP) {
                if (nowTick - cr.lastProgressTick >= 1200L) {
                    cr.state = cr.currentLegIndex >= cr.plannedLegs.size()
                        ? CaravanRecord.CaravanState.RETURNING
                        : CaravanRecord.CaravanState.EN_ROUTE;
                    cr.stuckTicks = 0;
                    cr.lastProgressTick = nowTick;
                }
                continue;
            }

            LandRouteGraph.RouteLeg leg = cr.activeLeg();
            if (leg == null) {
                completeDeliveryAndStartReturnOrFinish(cr, repo, chronicle, nowTick);
                continue;
            }

            double legLen = Math.max(8.0, Math.sqrt(leg.from().distSqr(leg.to())));
            double speedFactor = cr.profile.nominalSpeed * (leg.mode() == LandRouteGraph.LegMode.BRIDGE_CROSSING ? 1.25 : 1.0);
            double advanceDist = (tickDelta / 20.0) * 2.2 * speedFactor;

            // Progress along current leg
            cr.legProgressFraction = Math.min(1.0, cr.legProgressFraction + (advanceDist / legLen));
            int nx = (int) Math.round(leg.from().getX() + (leg.to().getX() - leg.from().getX()) * cr.legProgressFraction);
            int ny = (int) Math.round(leg.from().getY() + (leg.to().getY() - leg.from().getY()) * cr.legProgressFraction);
            int nz = (int) Math.round(leg.from().getZ() + (leg.to().getZ() - leg.from().getZ()) * cr.legProgressFraction);
            cr.currentPos = new BlockPos(nx, ny, nz);
            cr.lastProgressTick = nowTick;

            if (cr.legProgressFraction >= 1.0) {
                cr.legProgressFraction = 0.0;
                cr.currentLegIndex++;
                if (cr.currentLegIndex >= cr.plannedLegs.size()) {
                    completeDeliveryAndStartReturnOrFinish(cr, repo, chronicle, nowTick);
                }
            }
        }
        caravans.values().removeIf(c -> c.isTerminal() && nowTick - c.lastProgressTick > 48000L);
    }

    private void completeDeliveryAndStartReturnOrFinish(
        CaravanRecord cr,
        SimWorldSpi.SettlementRepository repo,
        @Nullable WorldChronicle chronicle,
        long nowTick
    ) {
        if (!cr.cargoDeliveredToDest) {
            SettlementRecord dest = repo.get(cr.destSettlementId);
            if (dest != null && !dest.ruinState) {
                int moved = 0;
                for (var e : cr.outboundCargo.entrySet()) {
                    dest.mirroredPhysicalStock.merge(e.getKey(), e.getValue(), Integer::sum);
                    moved += e.getValue();
                }
                totalTradeUnitsMoved += moved;
                cr.cargoDeliveredToDest = true;
                // Propagate route usage & chronicle news diegetically!
                var route = routeGraph.getRoute(cr.originSettlementId, cr.destSettlementId);
                if (route != null) route.usageCount++;
                if (chronicle != null) {
                    chronicle.knowledge().propagateBetweenSettlements(cr.originSettlementId, cr.destSettlementId, nowTick, 8);
                }
                repo.eventBus().publish(DomainEvent.confirmed(DomainEventType.CARAVAN_ARRIVED, nowTick, "caravans")
                    .settlementId(dest.settlementId)
                    .civilizationId(dest.civilizationId)
                    .position(dest.centerPos)
                    .addInvolvedEntity(cr.caravanId.toString())
                    .put("origin", cr.originSettlementId)
                    .put("cargoUnits", moved)
                    .significance(DomainEvent.Significance.LOCAL)
                    .visibility(DomainEvent.Visibility.REGIONAL)
                    .idempotencyKey("caravan_arrived:" + cr.caravanId)
                    .build());
            }
        }
        cr.state = CaravanRecord.CaravanState.COMPLETED;
        cr.lastProgressTick = nowTick;
        completedTripsCount++;
    }

    /**
     * Stuck recovery mechanism: establishes a temporary camp and downgrades wagon -> pack fallback on repeated block.
     */
    public synchronized void handleStuckRecovery(CaravanRecord cr, GlobalEventBus bus, long nowTick) {
        if (cr == null || cr.isTerminal()) return;
        cr.detourCount++;
        cr.stuckTicks = 0;
        if (cr.detourCount >= 2 && cr.profile.requiresBridgedWater) {
            cr.profile = LandRouteGraph.NavigabilityProfile.PACK_ANIMAL;
            cr.transportProviderId = "vanilla_mule_fallback";
        }
        cr.state = CaravanRecord.CaravanState.RESTING_CAMP;
        cr.temporaryCampPositions.add(cr.currentPos);
        if (bus != null) {
            bus.publish(DomainEvent.confirmed(DomainEventType.CAMP_ESTABLISHED, nowTick, "caravans")
                .settlementId(cr.originSettlementId)
                .position(cr.currentPos)
                .put("caravanId", cr.caravanId.toString())
                .significance(DomainEvent.Significance.LOCAL)
                .visibility(DomainEvent.Visibility.SETTLEMENT)
                .idempotencyKey("camp:" + cr.caravanId + ":" + cr.detourCount)
                .build());
        }
    }

    public synchronized CompoundTag save() {
        CompoundTag tag = new CompoundTag();
        tag.put("Graph", routeGraph.save());
        tag.putInt("Completed", completedTripsCount);
        tag.putInt("TradeUnits", totalTradeUnitsMoved);
        ListTag list = new ListTag();
        for (CaravanRecord cr : caravans.values()) list.add(cr.save());
        tag.put("Caravans", list);
        return tag;
    }

    public synchronized void load(CompoundTag tag) {
        caravans.clear();
        if (tag == null) return;
        if (tag.contains("Graph")) routeGraph.load(tag.getCompound("Graph"));
        completedTripsCount = tag.getInt("Completed");
        totalTradeUnitsMoved = tag.getInt("TradeUnits");
        ListTag list = tag.getList("Caravans", Tag.TAG_COMPOUND);
        for (int i = 0; i < list.size(); i++) {
            CaravanRecord cr = CaravanRecord.load(list.getCompound(i));
            caravans.put(cr.caravanId, cr);
        }
    }
}
