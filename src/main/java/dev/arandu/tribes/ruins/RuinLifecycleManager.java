package dev.arandu.tribes.ruins;

import dev.arandu.tribes.config.LivingWorldConfig;
import dev.arandu.tribes.events.DomainEvent;
import dev.arandu.tribes.events.DomainEventType;
import dev.arandu.tribes.events.GlobalEventBus;
import dev.arandu.tribes.living.*;
import org.jetbrains.annotations.Nullable;

import java.util.*;

/**
 * 11-State Settlement Decline, Historical Ruin, Vegetation Reclaim, Discovery, Reoccupation,
 * and Progressive Repair Engine (Secs 66-69).
 */
public final class RuinLifecycleManager {
    public enum SettlementLifecycleState {
        ACTIVE,
        PROSPERING,
        STAGNANT,
        DECLINING,
        ABANDONED_RECENT,
        DETERIORATING,
        PARTIALLY_RUINED,
        HISTORICAL_RUIN,
        REOCCUPIED,
        UNDER_RECONSTRUCTION,
        RECOVERED
    }

    public static final class RuinHistoricalOrigin {
        public final String settlementId;
        public final String originCultureId;
        public final long foundingTick;
        public long abandonmentTick = -1L;
        public int peakPopulation = 0;
        public String abandonmentCause = "";
        public SettlementLifecycleState lifecycleState = SettlementLifecycleState.ACTIVE;
        public double naturalOvergrowth = 0.0; // [0..1]
        public boolean discoveredByExplorer = false;

        public RuinHistoricalOrigin(String settlementId, String originCultureId, long foundingTick, int peakPopulation) {
            this.settlementId = Objects.requireNonNull(settlementId);
            this.originCultureId = originCultureId != null ? originCultureId : "guarani";
            this.foundingTick = foundingTick;
            this.peakPopulation = Math.max(0, peakPopulation);
        }

        public net.minecraft.nbt.CompoundTag save() {
            var t = new net.minecraft.nbt.CompoundTag();
            t.putString("Sid", settlementId);
            t.putString("Civ", originCultureId);
            t.putLong("Found", foundingTick);
            t.putLong("Aband", abandonmentTick);
            t.putInt("Peak", peakPopulation);
            t.putString("Cause", abandonmentCause);
            t.putString("State", lifecycleState.name());
            t.putDouble("Over", naturalOvergrowth);
            t.putBoolean("Disc", discoveredByExplorer);
            return t;
        }

        public static RuinHistoricalOrigin load(net.minecraft.nbt.CompoundTag t) {
            var o = new RuinHistoricalOrigin(t.getString("Sid"), t.getString("Civ"), t.getLong("Found"), t.getInt("Peak"));
            o.abandonmentTick = t.getLong("Aband");
            o.abandonmentCause = t.getString("Cause");
            o.lifecycleState = SettlementLifecycleState.valueOf(t.getString("State"));
            o.naturalOvergrowth = t.getDouble("Over");
            o.discoveredByExplorer = t.getBoolean("Disc");
            return o;
        }
    }

    private final Map<String, RuinHistoricalOrigin> histories = new LinkedHashMap<>();

    public synchronized RuinHistoricalOrigin getOrCreateHistory(SettlementRecord s) {
        return histories.computeIfAbsent(s.settlementId, k ->
            new RuinHistoricalOrigin(s.settlementId, s.civilizationId, s.foundingTick, s.population)
        );
    }

    public synchronized void stepLifecycleAndDecay(
        SettlementRecord s,
        @Nullable SettlementWorkOrderManager workOrders,
        GlobalEventBus bus,
        long nowTick
    ) {
        if (s == null) return;
        RuinHistoricalOrigin h = getOrCreateHistory(s);
        h.peakPopulation = Math.max(h.peakPopulation, s.population);

        if (!LivingWorldConfig.isHistoricalRuinsEnabled()) return;

        // Classify current trajectory
        if (s.population == 0 || s.ruinState) {
            if (!s.ruinState) {
                s.ruinState = true;
                h.abandonmentTick = nowTick;
                h.abandonmentCause = s.foodDaysEstimate <= 0 ? "famine_and_exodus" : "collapse";
                h.lifecycleState = SettlementLifecycleState.ABANDONED_RECENT;
                if (bus != null) {
                    bus.publish(DomainEvent.confirmed(DomainEventType.SETTLEMENT_ABANDONED, nowTick, "ruins")
                        .settlementId(s.settlementId).civilizationId(s.civilizationId)
                        .position(s.centerPos).put("cause", h.abandonmentCause)
                        .significance(DomainEvent.Significance.CIVILIZATIONAL).visibility(DomainEvent.Visibility.GLOBAL)
                        .idempotencyKey("abandoned:" + s.settlementId).build());
                }
            }

            // Gradual structural decay & biome reclamation (bounded [0..100])
            double rate = 3.5 * LivingWorldConfig.ruinDecayMultiplier();
            s.decayScore = Math.min(100.0, s.decayScore + rate);
            h.naturalOvergrowth = Math.min(1.0, h.naturalOvergrowth + 0.04);

            for (var sr : s.structures.all()) {
                sr.condition = Math.max(0.20, sr.condition - 0.03 * LivingWorldConfig.ruinDecayMultiplier());
            }

            SettlementLifecycleState prev = h.lifecycleState;
            if (s.decayScore >= 85.0) h.lifecycleState = SettlementLifecycleState.HISTORICAL_RUIN;
            else if (s.decayScore >= 60.0) h.lifecycleState = SettlementLifecycleState.PARTIALLY_RUINED;
            else if (s.decayScore >= 35.0) h.lifecycleState = SettlementLifecycleState.DETERIORATING;

            if (h.lifecycleState == SettlementLifecycleState.HISTORICAL_RUIN && prev != SettlementLifecycleState.HISTORICAL_RUIN && bus != null) {
                bus.publish(DomainEvent.confirmed(DomainEventType.SETTLEMENT_DESTROYED, nowTick, "ruins")
                    .settlementId(s.settlementId).civilizationId(s.civilizationId)
                    .position(s.centerPos).put("cause", "gradual_ruin_decay")
                    .significance(DomainEvent.Significance.CIVILIZATIONAL).visibility(DomainEvent.Visibility.GLOBAL)
                    .idempotencyKey("ruin_full:" + s.settlementId).build());
            }
            return;
        }

        // Populated settlement: monitor reoccupation / recovery vs decline
        if (h.lifecycleState == SettlementLifecycleState.REOCCUPIED || h.lifecycleState == SettlementLifecycleState.UNDER_RECONSTRUCTION) {
            s.decayScore = Math.max(0.0, s.decayScore - 6.0);
            h.naturalOvergrowth = Math.max(0.0, h.naturalOvergrowth - 0.08);
            if (workOrders != null && s.decayScore > 5.0) {
                for (var sr : s.structures.all()) {
                    if (sr.condition < 0.90) sr.condition = Math.min(1.0, sr.condition + 0.12);
                }
            }
            if (s.decayScore <= 5.0) {
                h.lifecycleState = SettlementLifecycleState.RECOVERED;
                if (bus != null) {
                    bus.publish(DomainEvent.confirmed(DomainEventType.SETTLEMENT_REPAIRED, nowTick, "ruins")
                        .settlementId(s.settlementId).civilizationId(s.civilizationId)
                        .position(s.centerPos).significance(DomainEvent.Significance.REGIONAL)
                        .visibility(DomainEvent.Visibility.GLOBAL)
                        .idempotencyKey("recovered:" + s.settlementId).build());
                }
            }
        } else if (s.decayScore >= 25.0) {
            h.lifecycleState = SettlementLifecycleState.DECLINING;
        } else if (s.population >= 14 && s.foodDaysEstimate >= 5) {
            h.lifecycleState = SettlementLifecycleState.PROSPERING;
        } else if (h.lifecycleState != SettlementLifecycleState.RECOVERED) {
            h.lifecycleState = SettlementLifecycleState.ACTIVE;
        }
    }

    public synchronized boolean markDiscoveredByExplorer(SettlementRecord s, String discovererSettlementId, GlobalEventBus bus, long nowTick) {
        if (s == null || !s.ruinState) return false;
        RuinHistoricalOrigin h = getOrCreateHistory(s);
        if (h.discoveredByExplorer) return false;
        h.discoveredByExplorer = true;
        if (bus != null) {
            bus.publish(DomainEvent.confirmed(DomainEventType.RUIN_DISCOVERED, nowTick, "ruins")
                .settlementId(s.settlementId).civilizationId(h.originCultureId)
                .position(s.centerPos).put("discoveredBy", discovererSettlementId)
                .put("originCause", h.abandonmentCause)
                .significance(DomainEvent.Significance.REGIONAL).visibility(DomainEvent.Visibility.GLOBAL)
                .idempotencyKey("ruin_disc:" + s.settlementId).build());
        }
        return true;
    }

    public synchronized boolean reoccupyRuin(SettlementRecord ruin, int pioneerCount, String pioneerCiv, GlobalEventBus bus, long nowTick) {
        if (ruin == null || !ruin.ruinState || pioneerCount <= 0) return false;
        RuinHistoricalOrigin h = getOrCreateHistory(ruin);
        ruin.ruinState = false;
        ruin.population += pioneerCount;
        ruin.foodDaysEstimate = Math.max(ruin.foodDaysEstimate, 4);
        h.lifecycleState = SettlementLifecycleState.REOCCUPIED;
        if (bus != null) {
            bus.publish(DomainEvent.confirmed(DomainEventType.SETTLEMENT_REOCCUPIED, nowTick, "ruins")
                .settlementId(ruin.settlementId).civilizationId(pioneerCiv != null ? pioneerCiv : ruin.civilizationId)
                .position(ruin.centerPos).put("pioneers", pioneerCount)
                .significance(DomainEvent.Significance.CIVILIZATIONAL).visibility(DomainEvent.Visibility.GLOBAL)
                .idempotencyKey("reocc:" + ruin.settlementId + ":" + nowTick).build());
        }
        return true;
    }

    public synchronized net.minecraft.nbt.CompoundTag save() {
        var tag = new net.minecraft.nbt.CompoundTag();
        var list = new net.minecraft.nbt.ListTag();
        for (var h : histories.values()) list.add(h.save());
        tag.put("Histories", list);
        return tag;
    }

    public synchronized void load(net.minecraft.nbt.CompoundTag tag) {
        histories.clear();
        if (tag == null) return;
        var list = tag.getList("Histories", net.minecraft.nbt.Tag.TAG_COMPOUND);
        for (int i = 0; i < list.size(); i++) {
            var h = RuinHistoricalOrigin.load(list.getCompound(i));
            histories.put(h.settlementId, h);
        }
    }
}
