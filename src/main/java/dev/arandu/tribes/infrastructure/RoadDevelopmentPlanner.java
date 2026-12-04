package dev.arandu.tribes.infrastructure;

import dev.arandu.tribes.config.LivingWorldConfig;
import dev.arandu.tribes.events.DomainEvent;
import dev.arandu.tribes.events.DomainEventType;
import dev.arandu.tribes.events.GlobalEventBus;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;

import java.util.*;

/**
 * 4-Stage Emergent Road Evolution & Maintenance Engine (Sec 58-59):
 * 1. DISCOVERED_ROUTE -> 2. TRODDEN_PATH -> 3. CONSOLIDATED_ROAD -> 4. BUILT_ROAD.
 * Evolves incrementally based on real traffic usage & resources, and decays cleanly when abandoned.
 */
public final class RoadDevelopmentPlanner {
    public enum RoadStage {
        DISCOVERED_ROUTE(0, 1.0, false),
        TRODDEN_PATH(1, 1.12, false),
        CONSOLIDATED_ROAD(2, 1.25, true),
        BUILT_ROAD(3, 1.40, true);

        public final int tier;
        public final double speedMultiplier;
        public final boolean heavyCartFriendly;

        RoadStage(int tier, double speedMultiplier, boolean heavyCartFriendly) {
            this.tier = tier;
            this.speedMultiplier = speedMultiplier;
            this.heavyCartFriendly = heavyCartFriendly;
        }
    }

    public static final class RoadCorridorState {
        public final String corridorId;
        public final String settlementA;
        public final String settlementB;
        public final String dominantCulture;
        public RoadStage stage = RoadStage.DISCOVERED_ROUTE;
        public double progressPoints = 0.0;
        public double condition = 100.0;
        public long lastUsedTick;
        public int totalTraversals = 0;

        public RoadCorridorState(String corridorId, String a, String b, String culture, long nowTick) {
            this.corridorId = Objects.requireNonNull(corridorId);
            this.settlementA = a;
            this.settlementB = b;
            this.dominantCulture = culture != null ? culture : "guarani";
            this.lastUsedTick = nowTick;
        }

        public CompoundTag save() {
            CompoundTag t = new CompoundTag();
            t.putString("Id", corridorId);
            t.putString("A", settlementA);
            t.putString("B", settlementB);
            t.putString("Civ", dominantCulture);
            t.putString("Stage", stage.name());
            t.putDouble("Prog", progressPoints);
            t.putDouble("Cond", condition);
            t.putLong("Used", lastUsedTick);
            t.putInt("Trav", totalTraversals);
            return t;
        }

        public static RoadCorridorState load(CompoundTag t) {
            RoadCorridorState r = new RoadCorridorState(
                t.getString("Id"), t.getString("A"), t.getString("B"), t.getString("Civ"), t.getLong("Used")
            );
            r.stage = RoadStage.valueOf(t.getString("Stage"));
            r.progressPoints = t.getDouble("Prog");
            r.condition = t.getDouble("Cond");
            r.totalTraversals = t.getInt("Trav");
            return r;
        }
    }

    private final Map<String, RoadCorridorState> roads = new LinkedHashMap<>();

    public synchronized RoadCorridorState recordTraffic(
        String corridorId,
        String settlementA,
        String settlementB,
        String culture,
        long nowTick,
        GlobalEventBus bus
    ) {
        RoadCorridorState r = roads.computeIfAbsent(corridorId, k -> {
            RoadCorridorState st = new RoadCorridorState(k, settlementA, settlementB, culture, nowTick);
            if (bus != null) {
                bus.publish(DomainEvent.confirmed(DomainEventType.ROAD_DISCOVERED, nowTick, "roads")
                    .settlementId(settlementA).civilizationId(culture)
                    .put("corridor", corridorId)
                    .significance(DomainEvent.Significance.LOCAL)
                    .visibility(DomainEvent.Visibility.REGIONAL)
                    .idempotencyKey("road_disc:" + corridorId)
                    .build());
            }
            return st;
        });

        r.totalTraversals++;
        r.lastUsedTick = nowTick;
        r.condition = Math.min(100.0, r.condition + 5.0);
        r.progressPoints += 1.0;

        int thresh = Math.max(2, LivingWorldConfig.roadUpgradeThreshold());
        if (LivingWorldConfig.isDynamicRoadsEnabled()) {
            RoadStage old = r.stage;
            if (r.stage == RoadStage.DISCOVERED_ROUTE && r.progressPoints >= Math.max(2, thresh / 3)) {
                r.stage = RoadStage.TRODDEN_PATH;
            } else if (r.stage == RoadStage.TRODDEN_PATH && r.progressPoints >= thresh) {
                r.stage = RoadStage.CONSOLIDATED_ROAD;
            } else if (r.stage == RoadStage.CONSOLIDATED_ROAD && r.progressPoints >= thresh * 2.2) {
                r.stage = RoadStage.BUILT_ROAD;
            }
            if (r.stage != old && bus != null) {
                DomainEventType ev = r.stage == RoadStage.CONSOLIDATED_ROAD
                    ? DomainEventType.ROAD_ESTABLISHED : DomainEventType.ROAD_UPGRADED;
                bus.publish(DomainEvent.confirmed(ev, nowTick, "roads")
                    .settlementId(settlementA).civilizationId(culture)
                    .put("corridor", corridorId)
                    .put("stage", r.stage.name())
                    .significance(DomainEvent.Significance.REGIONAL)
                    .visibility(DomainEvent.Visibility.REGIONAL)
                    .idempotencyKey("road_up:" + corridorId + ":" + r.stage.name())
                    .build());
            }
        }
        return r;
    }

    public synchronized void stepDecay(long nowTick, long decayGraceTicks, GlobalEventBus bus) {
        for (RoadCorridorState r : roads.values()) {
            if (nowTick - r.lastUsedTick > decayGraceTicks) {
                r.condition = Math.max(0.0, r.condition - 8.0);
                if (r.condition <= 20.0 && r.stage.tier > 0) {
                    RoadStage prev = r.stage;
                    r.stage = RoadStage.values()[r.stage.tier - 1];
                    r.condition = 55.0;
                    if (bus != null && r.stage != prev) {
                        bus.publish(DomainEvent.confirmed(DomainEventType.ROAD_DECAYED, nowTick, "roads")
                            .settlementId(r.settlementA).civilizationId(r.dominantCulture)
                            .put("corridor", r.corridorId)
                            .put("newStage", r.stage.name())
                            .significance(DomainEvent.Significance.LOCAL)
                            .visibility(DomainEvent.Visibility.REGIONAL)
                            .build());
                    }
                }
            }
        }
    }

    public synchronized Collection<RoadCorridorState> allRoads() {
        return Collections.unmodifiableCollection(roads.values());
    }

    public synchronized CompoundTag save() {
        CompoundTag t = new CompoundTag();
        ListTag list = new ListTag();
        for (RoadCorridorState r : roads.values()) list.add(r.save());
        t.put("Roads", list);
        return t;
    }

    public synchronized void load(CompoundTag t) {
        roads.clear();
        if (t == null) return;
        ListTag list = t.getList("Roads", Tag.TAG_COMPOUND);
        for (int i = 0; i < list.size(); i++) {
            RoadCorridorState r = RoadCorridorState.load(list.getCompound(i));
            roads.put(r.corridorId, r);
        }
    }
}
