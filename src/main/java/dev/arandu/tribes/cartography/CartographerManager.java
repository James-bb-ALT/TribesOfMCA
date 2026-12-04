package dev.arandu.tribes.cartography;

import dev.arandu.tribes.chronicle.WorldChronicle;
import dev.arandu.tribes.events.DomainEvent;
import dev.arandu.tribes.events.DomainEventType;
import dev.arandu.tribes.events.GlobalEventBus;
import dev.arandu.tribes.living.SettlementRecord;
import dev.arandu.tribes.simlab.SimWorldSpi;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import org.jetbrains.annotations.Nullable;

import java.util.*;

/**
 * Itinerant Cartographer simulation engine (Sec 54-57):
 * - Genuine frontier exploration starting from settlement known territory (zero omniscient global cheating)
 * - Settlement discovery, obstacle mapping (WIDE_RIVER -> bridge candidate), and resource survey
 * - Shares findings physically when returning to base or passing settlements
 */
public final class CartographerManager {
    public enum Specialization {
        LOCAL_CARTOGRAPHER,
        EXPLORATION_CARTOGRAPHER,
        EXPEDITION_NAVIGATOR,
        ROYAL_SURVEYOR
    }

    public static final class CartographerMission {
        public final UUID missionId;
        public final String originSettlementId;
        public final String civilizationId;
        public final Specialization specialization;
        public BlockPos currentPos;
        public BlockPos targetFrontierPos;
        public boolean returningHome = false;
        public boolean completed = false;
        public final List<BlockPos> breadcrumbs = new ArrayList<>();
        public final Set<String> newlyDiscoveredSettlementIds = new LinkedHashSet<>();
        public final List<SurveyedObstacle> surveyedObstacles = new ArrayList<>();
        public long createdTick;

        public CartographerMission(
            UUID missionId,
            String originSettlementId,
            String civilizationId,
            Specialization specialization,
            BlockPos startPos,
            BlockPos frontierTarget,
            long createdTick
        ) {
            this.missionId = Objects.requireNonNull(missionId);
            this.originSettlementId = Objects.requireNonNull(originSettlementId);
            this.civilizationId = civilizationId != null ? civilizationId : "guarani";
            this.specialization = Objects.requireNonNull(specialization);
            this.currentPos = startPos;
            this.targetFrontierPos = frontierTarget;
            this.createdTick = createdTick;
            this.breadcrumbs.add(startPos);
        }

        public CompoundTag save() {
            CompoundTag t = new CompoundTag();
            t.putUUID("Id", missionId);
            t.putString("Orig", originSettlementId);
            t.putString("Civ", civilizationId);
            t.putString("Spec", specialization.name());
            t.putLong("Pos", currentPos.asLong());
            t.putLong("Tgt", targetFrontierPos.asLong());
            t.putBoolean("Ret", returningHome);
            t.putBoolean("Done", completed);
            t.putLong("Tick", createdTick);
            return t;
        }

        public static CartographerMission load(CompoundTag t) {
            CartographerMission m = new CartographerMission(
                t.getUUID("Id"), t.getString("Orig"), t.getString("Civ"),
                Specialization.valueOf(t.getString("Spec")),
                BlockPos.of(t.getLong("Pos")), BlockPos.of(t.getLong("Tgt")), t.getLong("Tick")
            );
            m.returningHome = t.getBoolean("Ret");
            m.completed = t.getBoolean("Done");
            return m;
        }
    }

    private final Map<UUID, CartographerMission> missions = new LinkedHashMap<>();
    private final List<SurveyedObstacle> knownObstacles = new ArrayList<>();

    public synchronized @Nullable CartographerMission launchExploration(
        SettlementRecord origin,
        BlockPos frontierDirectionHint,
        Specialization spec,
        long nowTick
    ) {
        if (origin == null || origin.ruinState) return null;
        for (CartographerMission existing : missions.values()) {
            if (!existing.completed && existing.originSettlementId.equals(origin.settlementId)) {
                return null;
            }
        }
        UUID id = UUID.randomUUID();
        CartographerMission m = new CartographerMission(
            id, origin.settlementId, origin.civilizationId, spec, origin.centerPos, frontierDirectionHint, nowTick
        );
        missions.put(id, m);
        return m;
    }

    public synchronized void stepMissions(
        SimWorldSpi.SettlementRepository repo,
        SimWorldSpi.WorldAccess worldAccess,
        SimWorldSpi.TerrainSnapshot terrain,
        @Nullable WorldChronicle chronicle,
        long tickDelta,
        long nowTick
    ) {
        if (repo == null) return;
        for (CartographerMission m : missions.values()) {
            if (m.completed) continue;
            SettlementRecord origin = repo.get(m.originSettlementId);
            if (origin == null) {
                m.completed = true;
                continue;
            }
            BlockPos goal = m.returningHome ? origin.centerPos : m.targetFrontierPos;
            double dx = goal.getX() - m.currentPos.getX();
            double dz = goal.getZ() - m.currentPos.getZ();
            double dist = Math.hypot(dx, dz);
            double stepDist = Math.max(12.0, (tickDelta / 20.0) * 3.0);
            if (dist <= stepDist) {
                m.currentPos = goal;
                m.breadcrumbs.add(goal);
                if (!m.returningHome) {
                    m.returningHome = true;
                } else {
                    finishMissionReport(m, repo, chronicle, nowTick);
                }
            } else {
                int nx = (int) Math.round(m.currentPos.getX() + (dx / dist) * stepDist);
                int nz = (int) Math.round(m.currentPos.getZ() + (dz / dist) * stepDist);
                int ny = worldAccess != null ? worldAccess.surfaceHeight(nx, nz) : m.currentPos.getY();
                BlockPos nextPos = new BlockPos(nx, ny, nz);
                m.currentPos = nextPos;
                m.breadcrumbs.add(nextPos);

                // Local sensory scan around explorer (never omniscient global scan)
                if (worldAccess != null && worldAccess.isWaterAt(nx, nz)) {
                    recordObstacleIfNew(new SurveyedObstacle(
                        UUID.randomUUID(), SurveyedObstacle.ObstacleKind.WIDE_RIVER, nextPos, 24, m.originSettlementId, nowTick
                    ), repo.eventBus(), origin.civilizationId);
                } else if (worldAccess != null && "forest".equals(worldAccess.biomeCategoryAt(nx, nz)) && m.breadcrumbs.size() % 5 == 0) {
                    recordObstacleIfNew(new SurveyedObstacle(
                        UUID.randomUUID(), SurveyedObstacle.ObstacleKind.FORESTRY_SITE, nextPos, 32, m.originSettlementId, nowTick
                    ), repo.eventBus(), origin.civilizationId);
                }
            }

            // Detect unknown settlements only within real exploratory proximity (<= 140 blocks)
            for (SettlementRecord candidate : repo.all()) {
                if (candidate.settlementId.equals(origin.settlementId)) continue;
                if (candidate.centerPos.distSqr(m.currentPos) <= 140.0 * 140.0) {
                    boolean knownAlready = chronicle != null
                        && chronicle.knowledge().doesSettlementKnowOther(origin.settlementId, candidate.settlementId);
                    if (!knownAlready && m.newlyDiscoveredSettlementIds.add(candidate.settlementId)) {
                        repo.eventBus().publish(DomainEvent.confirmed(DomainEventType.CARTOGRAPHER_DISCOVERED_SETTLEMENT, nowTick, "cartography")
                            .settlementId(origin.settlementId)
                            .civilizationId(origin.civilizationId)
                            .position(candidate.centerPos)
                            .put("discoveredSettlement", candidate.settlementId)
                            .put("destination", candidate.settlementId)
                            .significance(DomainEvent.Significance.REGIONAL)
                            .visibility(DomainEvent.Visibility.REGIONAL)
                            .idempotencyKey("carto_disc:" + origin.settlementId + ":" + candidate.settlementId)
                            .build());
                    }
                }
            }
        }
        missions.values().removeIf(m -> m.completed && nowTick - m.createdTick > 72000L);
    }

    private void recordObstacleIfNew(SurveyedObstacle ob, GlobalEventBus bus, String civId) {
        for (SurveyedObstacle existing : knownObstacles) {
            if (existing.kind == ob.kind && existing.position.distSqr(ob.position) <= 48.0 * 48.0) {
                return;
            }
        }
        knownObstacles.add(ob);
        if (bus != null) {
            bus.publish(DomainEvent.confirmed(DomainEventType.OBSTACLE_DISCOVERED, ob.discoveredTick, "cartography")
                .settlementId(ob.discoveredBySettlementId)
                .civilizationId(civId)
                .position(ob.position)
                .put("obstacle", ob.kind.name())
                .significance(ob.kind == SurveyedObstacle.ObstacleKind.WIDE_RIVER
                    ? DomainEvent.Significance.REGIONAL : DomainEvent.Significance.LOCAL)
                .visibility(DomainEvent.Visibility.REGIONAL)
                .idempotencyKey("obs:" + ob.kind + ":" + (ob.position.getX() >> 4) + "," + (ob.position.getZ() >> 4))
                .build());
        }
    }

    private void finishMissionReport(
        CartographerMission m,
        SimWorldSpi.SettlementRepository repo,
        @Nullable WorldChronicle chronicle,
        long nowTick
    ) {
        m.completed = true;
        List<BlockPos> simplified = DouglasPeuckerSimplifier.simplify(m.breadcrumbs, 12.0, knownObstacles);
        if (chronicle != null) {
            for (String foundId : m.newlyDiscoveredSettlementIds) {
                chronicle.knowledge().propagateBetweenSettlements(foundId, m.originSettlementId, nowTick, 6);
            }
        }
        if (!m.newlyDiscoveredSettlementIds.isEmpty()) {
            repo.eventBus().publish(DomainEvent.confirmed(DomainEventType.ROUTE_ESTABLISHED, nowTick, "cartography")
                .settlementId(m.originSettlementId)
                .civilizationId(m.civilizationId)
                .position(m.currentPos)
                .put("waypoints", simplified.size())
                .significance(DomainEvent.Significance.REGIONAL)
                .visibility(DomainEvent.Visibility.REGIONAL)
                .idempotencyKey("route_est:" + m.missionId)
                .build());
        }
    }

    public synchronized List<SurveyedObstacle> knownObstacles() {
        return Collections.unmodifiableList(knownObstacles);
    }

    public synchronized @Nullable SurveyedObstacle findBlockingRiverBetween(BlockPos a, BlockPos b) {
        for (SurveyedObstacle ob : knownObstacles) {
            if (ob.kind == SurveyedObstacle.ObstacleKind.WIDE_RIVER && !ob.resolvedByInfrastructure) {
                double midX = (a.getX() + b.getX()) * 0.5;
                double midZ = (a.getZ() + b.getZ()) * 0.5;
                double dSq = (ob.position.getX() - midX) * (ob.position.getX() - midX)
                    + (ob.position.getZ() - midZ) * (ob.position.getZ() - midZ);
                if (dSq <= 160.0 * 160.0) return ob;
            }
        }
        return null;
    }

    public synchronized Collection<CartographerMission> allMissions() {
        return Collections.unmodifiableCollection(missions.values());
    }

    public synchronized CompoundTag save() {
        CompoundTag t = new CompoundTag();
        ListTag mList = new ListTag();
        for (CartographerMission m : missions.values()) mList.add(m.save());
        t.put("Missions", mList);
        ListTag oList = new ListTag();
        for (SurveyedObstacle o : knownObstacles) oList.add(o.save());
        t.put("Obstacles", oList);
        return t;
    }

    public synchronized void load(CompoundTag t) {
        missions.clear();
        knownObstacles.clear();
        if (t == null) return;
        ListTag mList = t.getList("Missions", Tag.TAG_COMPOUND);
        for (int i = 0; i < mList.size(); i++) {
            CartographerMission m = CartographerMission.load(mList.getCompound(i));
            missions.put(m.missionId, m);
        }
        ListTag oList = t.getList("Obstacles", Tag.TAG_COMPOUND);
        for (int i = 0; i < oList.size(); i++) {
            knownObstacles.add(SurveyedObstacle.load(oList.getCompound(i)));
        }
    }
}
