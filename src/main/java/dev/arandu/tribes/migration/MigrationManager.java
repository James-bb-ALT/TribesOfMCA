package dev.arandu.tribes.migration;

import dev.arandu.tribes.chronicle.WorldChronicle;
import dev.arandu.tribes.config.LivingWorldConfig;
import dev.arandu.tribes.events.DomainEvent;
import dev.arandu.tribes.events.DomainEventType;
import dev.arandu.tribes.events.GlobalEventBus;
import dev.arandu.tribes.living.SettlementRecord;
import dev.arandu.tribes.simlab.SimWorldSpi;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import org.jetbrains.annotations.Nullable;

import java.util.*;

/**
 * Migration, Crisis Exodus & Multicultural Settlement Integration Manager (Secs 61-65).
 * Negotiates destination capacity, conserves exact headcount, preserves cultural heritage,
 * and records minority cultural districts cleanly.
 */
public final class MigrationManager {
    private final Map<UUID, MigrationRecord> migrations = new LinkedHashMap<>();
    // settlementId -> (originCulture -> residentCountFromCulture)
    private final Map<String, Map<String, Integer>> multiculturalDemographics = new LinkedHashMap<>();
    private int completedMigrationsCount = 0;

    public synchronized @Nullable MigrationRecord negotiateAndStartMigration(
        SettlementRecord origin,
        SettlementRecord dest,
        MigrationRecord.MigrationType type,
        List<UUID> npcIds,
        String reason,
        GlobalEventBus bus,
        long nowTick
    ) {
        if (!LivingWorldConfig.isMigrationsEnabled() || origin == null || dest == null) return null;
        if (origin.settlementId.equals(dest.settlementId) || dest.ruinState) return null;

        int requestedCount = Math.max(1, npcIds != null ? npcIds.size() : (type == MigrationRecord.MigrationType.FAMILY ? 3 : 1));
        if (origin.population < requestedCount) return null;

        // Check destination capacity & host tolerance
        boolean crisisExodus = type == MigrationRecord.MigrationType.EXODUS_GROUP;
        int freeSlots = Math.max(0, dest.structures.totalResidentialCapacity() - dest.population);
        if (!crisisExodus && freeSlots < requestedCount) return null;
        if (crisisExodus && dest.population > dest.structures.totalResidentialCapacity() + 8) return null;
        if (dest.foodDaysEstimate <= 0 && !crisisExodus) return null;

        UUID mid = UUID.randomUUID();
        MigrationRecord mr = new MigrationRecord(
            mid, type, origin.settlementId, dest.settlementId, origin.civilizationId,
            reason, origin.centerPos, dest.centerPos, nowTick
        );
        if (npcIds != null && !npcIds.isEmpty()) {
            for (UUID uid : npcIds) {
                mr.memberNpcIds.add(uid);
                origin.residentNpcIds.remove(uid);
            }
        } else {
            for (int i = 0; i < requestedCount; i++) {
                mr.memberNpcIds.add(UUID.randomUUID());
            }
        }

        // Strict conservation: deduct from origin immediately on departure
        origin.population = Math.max(0, origin.population - mr.groupSize());
        mr.deductedFromOrigin = true;
        mr.state = MigrationRecord.MigrationState.IN_TRANSIT;
        migrations.put(mid, mr);

        if (bus != null) {
            DomainEventType evType = crisisExodus ? DomainEventType.EXODUS_STARTED : DomainEventType.MIGRATION_STARTED;
            bus.publish(DomainEvent.confirmed(evType, nowTick, "migration")
                .settlementId(origin.settlementId)
                .civilizationId(origin.civilizationId)
                .position(origin.centerPos)
                .put("destination", dest.settlementId)
                .put("cause", reason)
                .put("count", mr.groupSize())
                .significance(crisisExodus ? DomainEvent.Significance.CIVILIZATIONAL : DomainEvent.Significance.REGIONAL)
                .visibility(DomainEvent.Visibility.REGIONAL)
                .idempotencyKey("mig_start:" + mid)
                .build());
        }
        return mr;
    }

    public synchronized void stepAll(
        SimWorldSpi.SettlementRepository repo,
        @Nullable WorldChronicle chronicle,
        long tickDelta,
        long nowTick
    ) {
        if (repo == null || tickDelta <= 0) return;

        for (MigrationRecord mr : migrations.values()) {
            if (mr.isTerminal()) continue;
            double dist = Math.max(16.0, Math.sqrt(mr.currentPos.distSqr(mr.destinationPos)));
            double adv = ((tickDelta / 20.0) * 1.9) / dist;
            mr.progressFraction = Math.min(1.0, mr.progressFraction + adv);
            mr.lastUpdatedTick = nowTick;

            if (mr.progressFraction >= 1.0) {
                integrateAtDestination(mr, repo, chronicle, nowTick);
            }
        }
        migrations.values().removeIf(m -> m.isTerminal() && nowTick - m.lastUpdatedTick > 48000L);
    }

    private void integrateAtDestination(
        MigrationRecord mr,
        SimWorldSpi.SettlementRepository repo,
        @Nullable WorldChronicle chronicle,
        long nowTick
    ) {
        SettlementRecord dest = repo.get(mr.destinationSettlementId);
        if (dest == null || dest.ruinState) {
            // Rollback safely if destination vanished during journey -> conserve headcount cleanly
            SettlementRecord orig = repo.get(mr.originSettlementId);
            if (orig != null && mr.deductedFromOrigin && !mr.addedToDestination) {
                orig.population += mr.groupSize();
                orig.residentNpcIds.addAll(mr.memberNpcIds);
            }
            mr.state = MigrationStateHolder.abort(mr);
            return;
        }
        if (!mr.addedToDestination) {
            dest.population += mr.groupSize();
            dest.residentNpcIds.addAll(mr.memberNpcIds);
            mr.addedToDestination = true;
            mr.state = MigrationRecord.MigrationState.RESIDENT_AT_DESTINATION;
            completedMigrationsCount++;

            if (chronicle != null) {
                chronicle.knowledge().propagateBetweenSettlements(mr.originSettlementId, dest.settlementId, nowTick, 8);
            }

            if (!dest.civilizationId.equalsIgnoreCase(mr.originCultureId)) {
                Map<String, Integer> distMap = multiculturalDemographics.computeIfAbsent(dest.settlementId, k -> new LinkedHashMap<>());
                boolean firstFromCulture = !distMap.containsKey(mr.originCultureId);
                distMap.merge(mr.originCultureId, mr.groupSize(), Integer::sum);
                if (firstFromCulture) {
                    repo.eventBus().publish(DomainEvent.confirmed(DomainEventType.SETTLEMENT_BECAME_MULTICULTURAL, nowTick, "migration")
                        .settlementId(dest.settlementId).civilizationId(dest.civilizationId)
                        .position(dest.centerPos).put("minorityCulture", mr.originCultureId)
                        .significance(DomainEvent.Significance.REGIONAL).visibility(DomainEvent.Visibility.GLOBAL)
                        .idempotencyKey("multicult:" + dest.settlementId + ":" + mr.originCultureId).build());
                }
            }

            repo.eventBus().publish(DomainEvent.confirmed(DomainEventType.MIGRATION_COMPLETED, nowTick, "migration")
                .settlementId(dest.settlementId).civilizationId(dest.civilizationId)
                .position(dest.centerPos).put("origin", mr.originSettlementId)
                .put("count", mr.groupSize())
                .significance(DomainEvent.Significance.LOCAL).visibility(DomainEvent.Visibility.REGIONAL)
                .idempotencyKey("mig_done:" + mr.migrationId).build());
        }
    }

    private static final class MigrationStateHolder {
        static MigrationRecord.MigrationState abort(MigrationRecord r) {
            r.state = MigrationRecord.MigrationState.ABORTED_ROLLBACK;
            return r.state;
        }
    }

    public synchronized Map<String, Integer> culturalMinorities(String settlementId) {
        return multiculturalDemographics.getOrDefault(settlementId, Map.of());
    }

    public synchronized int completedMigrationsCount() {
        return completedMigrationsCount;
    }

    public synchronized Collection<MigrationRecord> all() {
        return Collections.unmodifiableCollection(migrations.values());
    }

    public synchronized CompoundTag save() {
        CompoundTag t = new CompoundTag();
        t.putInt("DoneCount", completedMigrationsCount);
        ListTag list = new ListTag();
        for (MigrationRecord mr : migrations.values()) list.add(mr.save());
        t.put("Migrations", list);
        CompoundTag multi = new CompoundTag();
        multiculturalDemographics.forEach((sid, map) -> {
            CompoundTag sub = new CompoundTag();
            map.forEach(sub::putInt);
            multi.put(sid, sub);
        });
        t.put("Multicultural", multi);
        return t;
    }

    public synchronized void load(CompoundTag t) {
        migrations.clear();
        multiculturalDemographics.clear();
        if (t == null) return;
        completedMigrationsCount = t.getInt("DoneCount");
        ListTag list = t.getList("Migrations", Tag.TAG_COMPOUND);
        for (int i = 0; i < list.size(); i++) {
            MigrationRecord mr = MigrationRecord.load(list.getCompound(i));
            if (mr != null) migrations.put(mr.migrationId, mr);
        }
        CompoundTag multi = t.getCompound("Multicultural");
        for (String sid : multi.getAllKeys()) {
            CompoundTag sub = multi.getCompound(sid);
            Map<String, Integer> map = new LinkedHashMap<>();
            for (String civ : sub.getAllKeys()) map.put(civ, sub.getInt(civ));
            multiculturalDemographics.put(sid, map);
        }
    }
}
