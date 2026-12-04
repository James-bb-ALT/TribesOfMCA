package dev.arandu.tribes.infrastructure;

import dev.arandu.tribes.config.LivingWorldConfig;
import dev.arandu.tribes.events.DomainEvent;
import dev.arandu.tribes.events.DomainEventType;
import dev.arandu.tribes.events.GlobalEventBus;
import dev.arandu.tribes.living.SettlementRecord;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import org.jetbrains.annotations.Nullable;

import java.util.*;

/**
 * Physical Resource Economy, Sustainable Forestry, Whole-Tree Extraction, Milling,
 * and Temporary Work Camp Logistics (Secs 97-103).
 */
public final class ResourceReserveManager {
    public enum ReserveKind {
        FORESTRY_AREA,
        QUARRY_SITE,
        CLAY_BANK,
        RIVER_GRAVEL_BED,
        SANDSTONE_OUTCROP,
        PASTURE_ZONE,
        FISHING_AREA
    }

    public static final class ResourceReserve {
        public final String reserveId;
        public final String settlementId;
        public final ReserveKind kind;
        public final BlockPos centerPos;
        public int remainingUnits;
        public final int maxCapacityUnits;
        public int pendingSaplings = 0;
        public long lastHarvestTick = 0L;
        public boolean protectedZone = false;

        public ResourceReserve(String reserveId, String settlementId, ReserveKind kind, BlockPos centerPos, int capacity) {
            this.reserveId = Objects.requireNonNull(reserveId);
            this.settlementId = Objects.requireNonNull(settlementId);
            this.kind = Objects.requireNonNull(kind);
            this.centerPos = centerPos != null ? centerPos : BlockPos.ZERO;
            this.maxCapacityUnits = Math.max(10, capacity);
            this.remainingUnits = this.maxCapacityUnits;
        }

        public double canopyFraction() {
            return remainingUnits / (double) maxCapacityUnits;
        }

        public CompoundTag save() {
            CompoundTag t = new CompoundTag();
            t.putString("Id", reserveId);
            t.putString("Set", settlementId);
            t.putString("Kind", kind.name());
            t.putLong("Pos", centerPos.asLong());
            t.putInt("Rem", remainingUnits);
            t.putInt("Cap", maxCapacityUnits);
            t.putInt("Sap", pendingSaplings);
            t.putLong("Tick", lastHarvestTick);
            t.putBoolean("Prot", protectedZone);
            return t;
        }

        public static ResourceReserve load(CompoundTag t) {
            ResourceReserve r = new ResourceReserve(
                t.getString("Id"), t.getString("Set"), ReserveKind.valueOf(t.getString("Kind")),
                BlockPos.of(t.getLong("Pos")), t.getInt("Cap")
            );
            r.remainingUnits = Math.min(r.maxCapacityUnits, Math.max(0, t.getInt("Rem")));
            r.pendingSaplings = Math.max(0, t.getInt("Sap"));
            r.lastHarvestTick = t.getLong("Tick");
            r.protectedZone = t.getBoolean("Prot");
            return r;
        }
    }

    public static final class WorkCamp {
        public final String campId;
        public final String settlementId;
        public final String purpose;
        public final BlockPos pos;
        public boolean active = true;
        public final long createdTick;

        public WorkCamp(String campId, String settlementId, String purpose, BlockPos pos, long createdTick) {
            this.campId = Objects.requireNonNull(campId);
            this.settlementId = Objects.requireNonNull(settlementId);
            this.purpose = purpose != null ? purpose : "infrastructure";
            this.pos = pos != null ? pos : BlockPos.ZERO;
            this.createdTick = createdTick;
        }

        public CompoundTag save() {
            CompoundTag t = new CompoundTag();
            t.putString("Id", campId);
            t.putString("Set", settlementId);
            t.putString("Purp", purpose);
            t.putLong("Pos", pos.asLong());
            t.putBoolean("Act", active);
            t.putLong("Tick", createdTick);
            return t;
        }

        public static WorkCamp load(CompoundTag t) {
            WorkCamp w = new WorkCamp(
                t.getString("Id"), t.getString("Set"), t.getString("Purp"),
                BlockPos.of(t.getLong("Pos")), t.getLong("Tick")
            );
            w.active = t.getBoolean("Act");
            return w;
        }
    }

    private final Map<String, ResourceReserve> reserves = new LinkedHashMap<>();
    private final Map<String, WorkCamp> workCamps = new LinkedHashMap<>();

    public synchronized ResourceReserve designateReserve(
        SettlementRecord s,
        ReserveKind kind,
        BlockPos pos,
        int capacityUnits,
        GlobalEventBus bus,
        long nowTick
    ) {
        String id = s.settlementId + "_" + kind.name().toLowerCase(Locale.ROOT);
        return reserves.computeIfAbsent(id, k -> {
            ResourceReserve r = new ResourceReserve(k, s.settlementId, kind, pos, capacityUnits);
            if (bus != null) {
                bus.publish(DomainEvent.confirmed(DomainEventType.RESOURCE_RESERVE_DESIGNATED, nowTick, "economy")
                    .settlementId(s.settlementId).civilizationId(s.civilizationId)
                    .position(pos).put("reserveKind", kind.name())
                    .significance(DomainEvent.Significance.LOCAL).visibility(DomainEvent.Visibility.SETTLEMENT)
                    .idempotencyKey("res_desig:" + k).build());
            }
            return r;
        });
    }

    /**
     * Executes sustainable whole-tree felling (never leaves floating canopy!) with automatic replanting
     * and wood-milling chain (logs -> planks), enforcing >=30% minimum canopy retention.
     */
    public synchronized int executeForestryCycle(
        SettlementRecord supplier,
        ResourceReserve forestry,
        int treesToFell,
        GlobalEventBus bus,
        long nowTick
    ) {
        if (!LivingWorldConfig.isPhysicalEconomyEnabled() || supplier == null || forestry == null) return 0;
        if (forestry.kind != ReserveKind.FORESTRY_AREA || forestry.protectedZone) return 0;

        int minRetained = LivingWorldConfig.isSustainableForestryEnabled()
            ? (int) Math.ceil(forestry.maxCapacityUnits * 0.30)
            : 0;
        int availableToCut = Math.max(0, forestry.remainingUnits - minRetained);
        int felled = Math.min(Math.max(0, treesToFell), availableToCut);
        if (felled <= 0) return 0;

        forestry.remainingUnits -= felled;
        forestry.lastHarvestTick = nowTick;

        int logsYield = felled * 5;
        supplier.mirroredPhysicalStock.merge("minecraft:oak_log", logsYield, Integer::sum);

        // Process part of raw logs cleanly into milled planks
        int logsToMill = Math.min(logsYield, 4);
        if (logsToMill > 0) {
            supplier.mirroredPhysicalStock.merge("minecraft:oak_log", -logsToMill, Integer::sum);
            supplier.mirroredPhysicalStock.merge("minecraft:oak_planks", logsToMill * 4, Integer::sum);
        }

        if (LivingWorldConfig.isSustainableForestryEnabled()) {
            forestry.pendingSaplings += felled;
            if (bus != null) {
                bus.publish(DomainEvent.confirmed(DomainEventType.FOREST_REPLANTED, nowTick, "forestry")
                    .settlementId(supplier.settlementId).civilizationId(supplier.civilizationId)
                    .position(forestry.centerPos).put("saplings", felled)
                    .significance(DomainEvent.Significance.LOCAL).visibility(DomainEvent.Visibility.SETTLEMENT)
                    .idempotencyKey("replant:" + forestry.reserveId + ":" + nowTick).build());
            }
        }
        return logsYield;
    }

    public synchronized void stepSaplingRegrowth(long nowTick) {
        for (ResourceReserve r : reserves.values()) {
            if (r.kind == ReserveKind.FORESTRY_AREA && r.pendingSaplings > 0 && nowTick - r.lastHarvestTick >= 12000L) {
                int grown = Math.min(r.pendingSaplings, 2);
                r.pendingSaplings -= grown;
                r.remainingUnits = Math.min(r.maxCapacityUnits, r.remainingUnits + grown);
            }
        }
    }

    public synchronized int extractStoneCycle(SettlementRecord supplier, ResourceReserve quarry, int batches, long nowTick) {
        if (!LivingWorldConfig.isPhysicalEconomyEnabled() || supplier == null || quarry == null) return 0;
        if (quarry.kind != ReserveKind.QUARRY_SITE) return 0;
        int taken = Math.min(Math.max(0, batches), quarry.remainingUnits);
        if (taken <= 0) return 0;
        quarry.remainingUnits -= taken;
        quarry.lastHarvestTick = nowTick;
        int cobble = taken * 6;
        supplier.mirroredPhysicalStock.merge("minecraft:cobblestone", cobble, Integer::sum);
        return cobble;
    }

    public synchronized WorkCamp deployWorkCamp(
        SettlementRecord owner,
        String campId,
        String purpose,
        BlockPos pos,
        GlobalEventBus bus,
        long nowTick
    ) {
        return workCamps.computeIfAbsent(campId, id -> {
            WorkCamp wc = new WorkCamp(id, owner.settlementId, purpose, pos, nowTick);
            if (bus != null) {
                bus.publish(DomainEvent.confirmed(DomainEventType.WORK_CAMP_ESTABLISHED, nowTick, "infrastructure")
                    .settlementId(owner.settlementId).civilizationId(owner.civilizationId)
                    .position(pos).put("campId", campId).put("purpose", purpose)
                    .significance(DomainEvent.Significance.LOCAL).visibility(DomainEvent.Visibility.REGIONAL)
                    .idempotencyKey("camp_open:" + campId).build());
            }
            return wc;
        });
    }

    public synchronized void dismantleWorkCamp(String campId, GlobalEventBus bus, long nowTick) {
        WorkCamp wc = workCamps.get(campId);
        if (wc != null && wc.active) {
            wc.active = false;
            if (bus != null) {
                bus.publish(DomainEvent.confirmed(DomainEventType.WORK_CAMP_DISMANTLED, nowTick, "infrastructure")
                    .settlementId(wc.settlementId).position(wc.pos).put("campId", campId)
                    .significance(DomainEvent.Significance.LOCAL).visibility(DomainEvent.Visibility.SETTLEMENT)
                    .idempotencyKey("camp_close:" + campId).build());
            }
        }
    }

    public synchronized @Nullable ResourceReserve getReserve(String reserveId) {
        return reserves.get(reserveId);
    }

    public synchronized Collection<ResourceReserve> allReserves() {
        return Collections.unmodifiableCollection(reserves.values());
    }

    public synchronized Collection<WorkCamp> activeWorkCamps() {
        List<WorkCamp> out = new ArrayList<>();
        for (WorkCamp wc : workCamps.values()) if (wc.active) out.add(wc);
        return out;
    }

    public synchronized CompoundTag save() {
        CompoundTag t = new CompoundTag();
        ListTag rList = new ListTag();
        for (ResourceReserve r : reserves.values()) rList.add(r.save());
        t.put("Reserves", rList);
        ListTag wList = new ListTag();
        for (WorkCamp w : workCamps.values()) wList.add(w.save());
        t.put("WorkCamps", wList);
        return t;
    }

    public synchronized void load(CompoundTag t) {
        reserves.clear();
        workCamps.clear();
        if (t == null) return;
        ListTag rList = t.getList("Reserves", Tag.TAG_COMPOUND);
        for (int i = 0; i < rList.size(); i++) {
            ResourceReserve r = ResourceReserve.load(rList.getCompound(i));
            reserves.put(r.reserveId, r);
        }
        ListTag wList = t.getList("WorkCamps", Tag.TAG_COMPOUND);
        for (int i = 0; i < wList.size(); i++) {
            WorkCamp w = WorkCamp.load(wList.getCompound(i));
            workCamps.put(w.campId, w);
        }
    }
}
