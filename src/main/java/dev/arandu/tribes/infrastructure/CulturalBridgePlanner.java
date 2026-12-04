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
 * Autonomous Cultural Parametric Bridge Planner & Progressive Builder (Secs 88-96, 106).
 * Enforces river naval clearance, physical timber & stone consumption, progressive modular stages
 * (ABUTMENT -> PIER -> DECK -> RAMP -> RAILING -> DECORATION), and route reopening.
 */
public final class CulturalBridgePlanner {
    public enum CulturalBridgeProfile {
        GUARANI_WOOD_PILE_TIMBER("guarani", "minecraft:oak_log", "minecraft:oak_planks", 4),
        HAUDENOSAUNEE_LOG_FRAME("haudenosaunee", "minecraft:spruce_log", "minecraft:spruce_planks", 4),
        HAUSA_MASONRY_ARCH("hausa", "minecraft:cut_sandstone", "minecraft:smooth_sandstone", 5),
        MAYA_LIMESTONE_CAUSEWAY("maya", "minecraft:stone_bricks", "minecraft:mossy_stone_bricks", 5),
        NORDIC_TIMBER_STONE_ARCH("nordic", "minecraft:cobblestone", "minecraft:spruce_planks", 6),
        PIRATE_REINFORCED_PORT_TRUSS("pirates", "minecraft:dark_oak_log", "minecraft:dark_oak_planks", 6);

        public final String cultureId;
        public final String pierMaterialId;
        public final String deckMaterialId;
        public final int requiredNavalClearanceBlocks;

        CulturalBridgeProfile(String cultureId, String pierMaterialId, String deckMaterialId, int requiredNavalClearanceBlocks) {
            this.cultureId = cultureId;
            this.pierMaterialId = pierMaterialId;
            this.deckMaterialId = deckMaterialId;
            this.requiredNavalClearanceBlocks = requiredNavalClearanceBlocks;
        }

        public static CulturalBridgeProfile forCulture(String civ) {
            if (civ == null) return GUARANI_WOOD_PILE_TIMBER;
            for (CulturalBridgeProfile p : values()) {
                if (p.cultureId.equalsIgnoreCase(civ)) return p;
            }
            return NORDIC_TIMBER_STONE_ARCH;
        }
    }

    public enum BridgeModuleType {
        BRIDGE_ABUTMENT,
        BRIDGE_PIER,
        BRIDGE_DECK,
        BRIDGE_RAMP,
        BRIDGE_RAILING,
        BRIDGE_DECORATION
    }

    public enum BridgeState {
        PROPOSED,
        ABUTMENTS_READY,
        IN_CONSTRUCTION,
        OPEN_FOR_CARTS,
        DAMAGED
    }

    public static final class BridgeProject {
        public final String bridgeId;
        public final String ownerSettlementId;
        public final String linkedSettlementId;
        public final String corridorId;
        public final CulturalBridgeProfile profile;
        public final BlockPos centerPos;
        public final int spanBlocks;
        public final int navalClearanceBlocks;
        public BridgeState state = BridgeState.PROPOSED;
        public int completedModules = 0;
        public final int totalModules;
        public int materialDeliveredUnits = 0;
        public final int materialRequiredUnits;
        public final long createdTick;
        public long openedTick = -1L;

        public BridgeProject(
            String bridgeId,
            String ownerSettlementId,
            String linkedSettlementId,
            String corridorId,
            CulturalBridgeProfile profile,
            BlockPos centerPos,
            int spanBlocks,
            int navalClearanceBlocks,
            long createdTick
        ) {
            this.bridgeId = Objects.requireNonNull(bridgeId);
            this.ownerSettlementId = Objects.requireNonNull(ownerSettlementId);
            this.linkedSettlementId = Objects.requireNonNull(linkedSettlementId);
            this.corridorId = Objects.requireNonNull(corridorId);
            this.profile = Objects.requireNonNull(profile);
            this.centerPos = centerPos != null ? centerPos : BlockPos.ZERO;
            this.spanBlocks = Math.max(8, spanBlocks);
            this.navalClearanceBlocks = Math.max(profile.requiredNavalClearanceBlocks, navalClearanceBlocks);
            this.totalModules = Math.max(6, Math.min(24, (this.spanBlocks / 4) + 4));
            this.materialRequiredUnits = this.totalModules * 4;
            this.createdTick = createdTick;
        }

        public BridgeModuleType currentModuleType() {
            if (completedModules == 0) return BridgeModuleType.BRIDGE_ABUTMENT;
            if (completedModules < Math.max(2, totalModules / 4)) return BridgeModuleType.BRIDGE_PIER;
            if (completedModules < (totalModules * 3) / 4) return BridgeModuleType.BRIDGE_DECK;
            if (completedModules == totalModules - 2) return BridgeModuleType.BRIDGE_RAMP;
            if (completedModules == totalModules - 1) return BridgeModuleType.BRIDGE_RAILING;
            return BridgeModuleType.BRIDGE_DECORATION;
        }

        public CompoundTag save() {
            CompoundTag t = new CompoundTag();
            t.putString("Id", bridgeId);
            t.putString("Own", ownerSettlementId);
            t.putString("Link", linkedSettlementId);
            t.putString("Corr", corridorId);
            t.putString("Prof", profile.name());
            t.putLong("Pos", centerPos.asLong());
            t.putInt("Span", spanBlocks);
            t.putInt("Clr", navalClearanceBlocks);
            t.putString("St", state.name());
            t.putInt("ModDone", completedModules);
            t.putInt("MatDel", materialDeliveredUnits);
            t.putLong("Tick", createdTick);
            t.putLong("Open", openedTick);
            return t;
        }

        public static BridgeProject load(CompoundTag t) {
            BridgeProject bp = new BridgeProject(
                t.getString("Id"), t.getString("Own"), t.getString("Link"), t.getString("Corr"),
                CulturalBridgeProfile.valueOf(t.getString("Prof")),
                BlockPos.of(t.getLong("Pos")), t.getInt("Span"), t.getInt("Clr"), t.getLong("Tick")
            );
            bp.state = BridgeState.valueOf(t.getString("St"));
            bp.completedModules = t.getInt("ModDone");
            bp.materialDeliveredUnits = t.getInt("MatDel");
            bp.openedTick = t.getLong("Open");
            return bp;
        }
    }

    private final Map<String, BridgeProject> bridges = new LinkedHashMap<>();

    public synchronized @Nullable BridgeProject planBridgeIfJustified(
        SettlementRecord owner,
        SettlementRecord partner,
        String corridorId,
        BlockPos crossingCenter,
        int riverWidthBlocks,
        int detectedChannelClearance,
        GlobalEventBus bus,
        long nowTick
    ) {
        if (!LivingWorldConfig.isCulturalBridgesEnabled()) return null;
        if (owner == null || partner == null || riverWidthBlocks > 96) return null;
        if (bridges.containsKey(corridorId)) return bridges.get(corridorId);

        CulturalBridgeProfile prof = CulturalBridgeProfile.forCulture(owner.civilizationId);
        // Never allow bridge clearance below navigable river boat deck height!
        int clearance = Math.max(prof.requiredNavalClearanceBlocks, Math.max(4, detectedChannelClearance));

        String bid = "bridge_" + corridorId.replace("->", "_");
        BridgeProject bp = new BridgeProject(
            bid, owner.settlementId, partner.settlementId, corridorId, prof,
            crossingCenter, riverWidthBlocks, clearance, nowTick
        );
        bridges.put(corridorId, bp);
        if (bus != null) {
            bus.publish(DomainEvent.confirmed(DomainEventType.BRIDGE_PLANNED, nowTick, "bridges")
                .settlementId(owner.settlementId)
                .civilizationId(owner.civilizationId)
                .position(crossingCenter)
                .put("bridgeId", bid)
                .put("profile", prof.name())
                .put("clearance", clearance)
                .significance(DomainEvent.Significance.REGIONAL)
                .visibility(DomainEvent.Visibility.REGIONAL)
                .idempotencyKey("bridge_plan:" + bid)
                .build());
        }
        return bp;
    }

    /**
     * Advances progressive modular bridge assembly strictly backed by physical wood/stone stock.
     */
    public synchronized boolean stepBridgeConstruction(
        BridgeProject bp,
        SettlementRecord supplier,
        GlobalEventBus bus,
        long nowTick
    ) {
        if (bp == null || bp.state == BridgeState.OPEN_FOR_CARTS || supplier == null) return false;

        int unitCost = 4;
        String logKey = "minecraft:oak_log";
        String plankKey = "minecraft:oak_planks";
        String stoneKey = "minecraft:cobblestone";
        int planksAvail = supplier.mirroredPhysicalStock.getOrDefault(plankKey, 0);
        int logAvail = supplier.mirroredPhysicalStock.getOrDefault(logKey, 0);
        int stoneAvail = supplier.mirroredPhysicalStock.getOrDefault(stoneKey, 0);

        if (planksAvail + logAvail + stoneAvail < unitCost) {
            return false; // Wait for physical resource extraction / delivery!
        }

        // Consume real stock proportionally
        int remaining = unitCost;
        if (planksAvail > 0) {
            int take = Math.min(remaining, planksAvail);
            supplier.mirroredPhysicalStock.put(plankKey, planksAvail - take);
            remaining -= take;
        }
        if (remaining > 0 && stoneAvail > 0) {
            int take = Math.min(remaining, stoneAvail);
            supplier.mirroredPhysicalStock.put(stoneKey, stoneAvail - take);
            remaining -= take;
        }
        if (remaining > 0 && logAvail > 0) {
            int take = Math.min(remaining, logAvail);
            supplier.mirroredPhysicalStock.put(logKey, logAvail - take);
        }

        if (bp.state == BridgeState.PROPOSED) {
            bp.state = BridgeState.ABUTMENTS_READY;
            if (bus != null) {
                bus.publish(DomainEvent.confirmed(DomainEventType.BRIDGE_FOUNDATION_STARTED, nowTick, "bridges")
                    .settlementId(bp.ownerSettlementId).civilizationId(bp.profile.cultureId)
                    .position(bp.centerPos).put("bridgeId", bp.bridgeId)
                    .significance(DomainEvent.Significance.LOCAL).visibility(DomainEvent.Visibility.REGIONAL)
                    .idempotencyKey("bridge_found:" + bp.bridgeId).build());
            }
        } else {
            bp.state = BridgeState.IN_CONSTRUCTION;
        }

        bp.materialDeliveredUnits += unitCost;
        BridgeModuleType builtMod = bp.currentModuleType();
        bp.completedModules++;

        if (bus != null && bp.completedModules % 3 == 0) {
            bus.publish(DomainEvent.confirmed(DomainEventType.BRIDGE_MODULE_COMPLETED, nowTick, "bridges")
                .settlementId(bp.ownerSettlementId).civilizationId(bp.profile.cultureId)
                .position(bp.centerPos).put("module", builtMod.name())
                .significance(DomainEvent.Significance.LOCAL).visibility(DomainEvent.Visibility.SETTLEMENT)
                .idempotencyKey("bridge_mod:" + bp.bridgeId + ":" + bp.completedModules).build());
        }

        if (bp.completedModules >= bp.totalModules) {
            bp.state = BridgeState.OPEN_FOR_CARTS;
            bp.openedTick = nowTick;
            if (bus != null) {
                bus.publish(DomainEvent.confirmed(DomainEventType.BRIDGE_OPENED, nowTick, "bridges")
                    .settlementId(bp.ownerSettlementId).civilizationId(bp.profile.cultureId)
                    .position(bp.centerPos).put("bridgeId", bp.bridgeId)
                    .put("linkedSettlement", bp.linkedSettlementId)
                    .significance(DomainEvent.Significance.REGIONAL).visibility(DomainEvent.Visibility.GLOBAL)
                    .idempotencyKey("bridge_open:" + bp.bridgeId).build());
                bus.publish(DomainEvent.confirmed(DomainEventType.REGIONAL_ROUTE_CONNECTED, nowTick, "bridges")
                    .settlementId(bp.ownerSettlementId).civilizationId(bp.profile.cultureId)
                    .position(bp.centerPos).put("corridor", bp.corridorId)
                    .significance(DomainEvent.Significance.REGIONAL).visibility(DomainEvent.Visibility.REGIONAL)
                    .idempotencyKey("route_conn:" + bp.bridgeId).build());
            }
            return true;
        }
        return false;
    }

    public synchronized @Nullable BridgeProject findOpenBridgeForCorridor(String corridorId) {
        BridgeProject bp = bridges.get(corridorId);
        return (bp != null && bp.state == BridgeState.OPEN_FOR_CARTS) ? bp : null;
    }

    public synchronized Collection<BridgeProject> allBridges() {
        return Collections.unmodifiableCollection(bridges.values());
    }

    public synchronized int openBridgesCount() {
        int c = 0;
        for (BridgeProject b : bridges.values()) if (b.state == BridgeState.OPEN_FOR_CARTS) c++;
        return c;
    }

    public synchronized CompoundTag save() {
        CompoundTag t = new CompoundTag();
        ListTag list = new ListTag();
        for (BridgeProject b : bridges.values()) list.add(b.save());
        t.put("Bridges", list);
        return t;
    }

    public synchronized void load(CompoundTag t) {
        bridges.clear();
        if (t == null) return;
        ListTag list = t.getList("Bridges", Tag.TAG_COMPOUND);
        for (int i = 0; i < list.size(); i++) {
            BridgeProject b = BridgeProject.load(list.getCompound(i));
            bridges.put(b.corridorId, b);
        }
    }
}
