package dev.arandu.tribes.livingworld;

import dev.arandu.tribes.cartography.CartographerManager;
import dev.arandu.tribes.cartography.SurveyedObstacle;
import dev.arandu.tribes.chronicle.WorldChronicle;
import dev.arandu.tribes.config.LivingWorldConfig;
import dev.arandu.tribes.infrastructure.CulturalBridgePlanner;
import dev.arandu.tribes.infrastructure.ResourceReserveManager;
import dev.arandu.tribes.infrastructure.RoadDevelopmentPlanner;
import dev.arandu.tribes.landtravel.CaravanManager;
import dev.arandu.tribes.landtravel.CaravanRecord;
import dev.arandu.tribes.landtravel.LandRouteGraph;
import dev.arandu.tribes.landtravel.TravelingMerchantRegistry;
import dev.arandu.tribes.migration.MigrationManager;
import dev.arandu.tribes.migration.MigrationRecord;
import dev.arandu.tribes.ruins.RuinLifecycleManager;
import dev.arandu.tribes.simlab.SimWorldSpi;
import net.minecraft.core.BlockPos;

import java.util.*;

/**
 * Shared domain orchestration step executing Caravans, Cartographers, Roads, Parametric Cultural Bridges,
 * Physical Resource Reserves, Sustainable Forestry, Migrations, Exoduses, and Historical Ruins
 * uniformly across both the live Forge server and the Headless Simulation Lab.
 */
public final class LivingWorldCoordinator {
    private LivingWorldCoordinator() {}

    public static void stepWorldSystems(
        SimWorldSpi.SettlementRepository repo,
        SimWorldSpi.WorldAccess worldAccess,
        SimWorldSpi.TerrainSnapshot terrain,
        WorldChronicle chronicle,
        CaravanManager caravans,
        TravelingMerchantRegistry travelers,
        CartographerManager cartographers,
        RoadDevelopmentPlanner roads,
        CulturalBridgePlanner bridges,
        ResourceReserveManager reserves,
        MigrationManager migrations,
        RuinLifecycleManager ruins,
        long tickDelta,
        long nowTick,
        boolean crisisCollapseMode
    ) {
        if (!LivingWorldConfig.isLivingWorldEnabled() || repo == null) return;

        List<dev.arandu.tribes.living.SettlementRecord> all = new ArrayList<>(repo.all());
        // 1. Ruins lifecycle, decay, recovery & crisis exodus
        for (int i = 0; i < all.size(); i++) {
            var s = all.get(i);
            ruins.stepLifecycleAndDecay(s, repo.workOrders(), repo.eventBus(), nowTick);

            if (!s.ruinState) {
                // Designate sustainable forestry & quarry reserves if missing
                var forest = reserves.designateReserve(
                    s, ResourceReserveManager.ReserveKind.FORESTRY_AREA, s.centerPos.offset(36, 0, 18), 24, repo.eventBus(), nowTick
                );
                var quarry = reserves.designateReserve(
                    s, ResourceReserveManager.ReserveKind.QUARRY_SITE, s.centerPos.offset(-34, 0, -22), 20, repo.eventBus(), nowTick
                );
                if (nowTick % 6000L == 0L) {
                    reserves.executeForestryCycle(s, forest, 2, repo.eventBus(), nowTick);
                    reserves.extractStoneCycle(s, quarry, 2, nowTick);
                }
            }

            // Trigger exodus if settlement suffers famine / siege collapse and neighbors exist
            if ((crisisCollapseMode || s.foodDaysEstimate <= 0) && s.population >= 4 && s.decayScore >= 40.0 && all.size() > 1) {
                var host = all.get((i + 1) % all.size());
                if (!host.settlementId.equals(s.settlementId) && !host.ruinState) {
                    migrations.negotiateAndStartMigration(
                        s, host, MigrationRecord.MigrationType.EXODUS_GROUP,
                        List.of(UUID.randomUUID(), UUID.randomUUID()),
                        "famine_crisis", repo.eventBus(), nowTick
                    );
                }
            }
        }
        reserves.stepSaplingRegrowth(nowTick);

        // 2. Cartographers, settlement/ruin discovery, and bridge planning across rivers
        if (LivingWorldConfig.isCartographersEnabled()) {
            cartographers.stepMissions(repo, worldAccess, terrain, chronicle, tickDelta, nowTick);
            if (all.size() >= 2 && nowTick % 12000L == 0L) {
                var explorerOrigin = all.get((int) ((nowTick / 12000L) % all.size()));
                var target = all.get((int) (((nowTick / 12000L) + 1) % all.size()));
                if (!explorerOrigin.ruinState) {
                    cartographers.launchExploration(
                        explorerOrigin, target.centerPos,
                        CartographerManager.Specialization.EXPLORATION_CARTOGRAPHER, nowTick
                    );
                }
            }
            for (var s : all) {
                if (s.ruinState && !all.get(0).settlementId.equals(s.settlementId)) {
                    ruins.markDiscoveredByExplorer(s, all.get(0).settlementId, repo.eventBus(), nowTick);
                }
            }
        }

        // 3. Evaluate pair corridors for Cultural Bridges & Trade Caravans
        if (all.size() >= 2 && LivingWorldConfig.isCaravansEnabled()) {
            for (int i = 0; i < Math.min(all.size() - 1, 6); i++) {
                var a = all.get(i);
                var b = all.get(i + 1);
                if (a.ruinState || b.ruinState) continue;
                String corridorId = LandRouteGraph.canonicalRouteId(a.settlementId, b.settlementId);

                boolean waterBetween = terrain != null && terrain.crossesNavigableWater(a.centerPos, b.centerPos);
                var openBridge = bridges.findOpenBridgeForCorridor(corridorId);

                if (waterBetween && openBridge == null && LivingWorldConfig.isCulturalBridgesEnabled()) {
                    BlockPos mid = new BlockPos(
                        (a.centerPos.getX() + b.centerPos.getX()) / 2,
                        a.centerPos.getY(),
                        (a.centerPos.getZ() + b.centerPos.getZ()) / 2
                    );
                    int width = Math.max(16, terrain.waterWidthBetween(a.centerPos, b.centerPos));
                    var proj = bridges.planBridgeIfJustified(
                        a, b, corridorId, mid, width, terrain.clearanceAboveWater(mid), repo.eventBus(), nowTick
                    );
                    if (proj != null) {
                        var camp = reserves.deployWorkCamp(a, "camp_" + proj.bridgeId, "bridge", mid, repo.eventBus(), nowTick);
                        boolean finished = bridges.stepBridgeConstruction(proj, a, repo.eventBus(), nowTick);
                        if (finished) {
                            reserves.dismantleWorkCamp(camp.campId, repo.eventBus(), nowTick);
                            for (SurveyedObstacle ob : cartographers.knownObstacles()) {
                                if (ob.kind == SurveyedObstacle.ObstacleKind.WIDE_RIVER
                                    && ob.position.distSqr(mid) <= 160.0 * 160.0) {
                                    ob.resolvedByInfrastructure = true;
                                }
                            }
                            openBridge = proj;
                        }
                    }
                }

                // Dispatch periodic caravan when corridor has passable route or bridge
                if (nowTick % 6000L == 0L && (!waterBetween || openBridge != null)) {
                    BlockPos bPos = openBridge != null ? openBridge.centerPos : null;
                    String bId = openBridge != null ? openBridge.bridgeId : null;
                    var launched = caravans.dispatchCaravan(
                        a, b, CaravanRecord.CaravanKind.TRADE,
                        Map.of("minecraft:bread", 6), bPos, bId, terrain, repo.eventBus(), nowTick
                    );
                    if (launched != null) {
                        roads.recordTraffic(corridorId, a.settlementId, b.settlementId, a.civilizationId, nowTick, repo.eventBus());
                    }
                }
            }
            caravans.stepAll(repo, chronicle, tickDelta, nowTick);
        }

        // 4. Advance travelers & migrations
        travelers.stepAll(tickDelta);
        if (LivingWorldConfig.isMigrationsEnabled()) {
            if (all.size() >= 2 && nowTick % 24000L == 0L) {
                var orig = all.get(0);
                var dst = all.get(1);
                if (!orig.ruinState && !dst.ruinState && orig.population >= 10) {
                    migrations.negotiateAndStartMigration(
                        orig, dst, MigrationRecord.MigrationType.INDIVIDUAL,
                        List.of(UUID.randomUUID()), "trade_opportunity", repo.eventBus(), nowTick
                    );
                }
            }
            migrations.stepAll(repo, chronicle, tickDelta, nowTick);
        }

        // 5. Opportunistic pioneer reoccupation of mature discoveries
        if (LivingWorldConfig.isHistoricalRuinsEnabled() && nowTick % 24000L == 0L && all.size() >= 2) {
            for (var s : all) {
                var hist = ruins.getOrCreateHistory(s);
                if (s.ruinState && hist.discoveredByExplorer && hist.abandonmentTick >= 0 && nowTick - hist.abandonmentTick > 48000L) {
                    ruins.reoccupyRuin(s, 4, all.get(0).civilizationId, repo.eventBus(), nowTick);
                    break;
                }
            }
        }
    }
}
