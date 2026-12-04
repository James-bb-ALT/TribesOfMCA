package dev.arandu.tribes.living;

import dev.arandu.tribes.living.SettlementEnums.*;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;

import java.util.*;

/**
 * Persistent work order unit modeled cleanly after industrial colony work queues.
 * Deduplicated by canonical dedupeKey so identical recurring issues never spam orders per tick.
 */
public final class SettlementWorkOrder {
    public final UUID orderId;
    public final String settlementId;
    public final WorkOrderType type;
    public final String dedupeKey;
    public int priority;
    public final String reason;
    public final BlockPos location;
    public final BlockPos reservedSize;
    public String blueprintId;
    public final int rotationSteps;
    public final TraversalStrategy traversalStrategy;

    public final Map<String, Integer> requiredMaterials = new LinkedHashMap<>();
    public final Map<String, Integer> availableMaterials = new LinkedHashMap<>();
    public final Set<UUID> dependencies = new LinkedHashSet<>();
    public final Set<UUID> assignedWorkers = new LinkedHashSet<>();
    public final List<BlockPos> pendingSteps = new ArrayList<>();
    public final List<BlockPos> temporaryScaffolds = new ArrayList<>();

    public int totalSteps;
    public int completedSteps;
    public ConstructionPhase currentPhase = ConstructionPhase.SITE_SURVEY;
    public WorkOrderState state = WorkOrderState.PLANNED;
    public final long createdTick;
    public long lastUpdatedTick;
    public String blockedReason = "";
    public final List<String> history = new ArrayList<>();

    public SettlementWorkOrder(
        UUID orderId,
        String settlementId,
        WorkOrderType type,
        String dedupeKey,
        int priority,
        String reason,
        BlockPos location,
        BlockPos reservedSize,
        String blueprintId,
        int rotationSteps,
        TraversalStrategy traversalStrategy,
        long createdTick
    ) {
        this.orderId = Objects.requireNonNull(orderId);
        this.settlementId = Objects.requireNonNull(settlementId);
        this.type = Objects.requireNonNull(type);
        this.dedupeKey = dedupeKey != null ? dedupeKey : (type.name() + ":" + location.asLong());
        this.priority = priority;
        this.reason = reason != null ? reason : "";
        this.location = location.immutable();
        this.reservedSize = reservedSize != null ? reservedSize.immutable() : new BlockPos(1, 1, 1);
        this.blueprintId = blueprintId != null ? blueprintId : "";
        this.rotationSteps = Math.floorMod(rotationSteps, 4);
        this.traversalStrategy = traversalStrategy != null ? traversalStrategy : TraversalStrategy.LAYER_BASED;
        this.createdTick = createdTick;
        this.lastUpdatedTick = createdTick;
        this.history.add("t=" + createdTick + " PLANNED (" + this.reason + ")");
    }

    public double progressRatio() {
        if (totalSteps <= 0) return state == WorkOrderState.COMPLETED ? 1.0 : 0.0;
        return Math.max(0.0, Math.min(1.0, completedSteps / (double) totalSteps));
    }

    public boolean hasMissingMaterials() {
        for (var e : requiredMaterials.entrySet()) {
            if (availableMaterials.getOrDefault(e.getKey(), 0) < e.getValue()) return true;
        }
        return false;
    }

    public Map<String, Integer> missingMaterials() {
        Map<String, Integer> miss = new LinkedHashMap<>();
        for (var e : requiredMaterials.entrySet()) {
            int delta = e.getValue() - availableMaterials.getOrDefault(e.getKey(), 0);
            if (delta > 0) miss.put(e.getKey(), delta);
        }
        return miss;
    }

    public void transitionTo(WorkOrderState next, long tick, String note) {
        if (this.state == next) return;
        this.state = next;
        this.lastUpdatedTick = tick;
        if (note != null && !note.isBlank()) {
            history.add("t=" + tick + " " + next.name() + ": " + note);
            while (history.size() > 24) history.remove(0);
        }
    }

    public boolean overlapsReservedArea(BlockPos otherOrigin, BlockPos otherSize) {
        int maxX1 = location.getX() + Math.max(1, reservedSize.getX()) - 1;
        int maxZ1 = location.getZ() + Math.max(1, reservedSize.getZ()) - 1;
        int maxX2 = otherOrigin.getX() + Math.max(1, otherSize.getX()) - 1;
        int maxZ2 = otherOrigin.getZ() + Math.max(1, otherSize.getZ()) - 1;
        return maxX1 >= otherOrigin.getX() && location.getX() <= maxX2
            && maxZ1 >= otherOrigin.getZ() && location.getZ() <= maxZ2;
    }

    public CompoundTag save() {
        CompoundTag t = new CompoundTag();
        t.putUUID("id", orderId);
        t.putString("set", settlementId);
        t.putString("tp", type.name());
        t.putString("dk", dedupeKey);
        t.putInt("pri", priority);
        t.putString("rsn", reason);
        t.putLong("loc", location.asLong());
        t.putLong("sz", reservedSize.asLong());
        t.putString("bp", blueprintId);
        t.putInt("rot", rotationSteps);
        t.putString("trv", traversalStrategy.name());
        t.put("reqM", saveIntMap(requiredMaterials));
        t.put("avlM", saveIntMap(availableMaterials));
        ListTag deps = new ListTag();
        for (UUID d : dependencies) {
            CompoundTag dt = new CompoundTag(); dt.putUUID("u", d); deps.add(dt);
        }
        t.put("deps", deps);
        ListTag wrks = new ListTag();
        for (UUID w : assignedWorkers) {
            CompoundTag wt = new CompoundTag(); wt.putUUID("u", w); wrks.add(wt);
        }
        t.put("wrks", wrks);
        t.putLongArray("steps", pendingSteps.stream().mapToLong(BlockPos::asLong).toArray());
        t.putLongArray("scaff", temporaryScaffolds.stream().mapToLong(BlockPos::asLong).toArray());
        t.putInt("tot", totalSteps);
        t.putInt("done", completedSteps);
        t.putString("ph", currentPhase.name());
        t.putString("st", state.name());
        t.putLong("ct", createdTick);
        t.putLong("lut", lastUpdatedTick);
        t.putString("blkR", blockedReason);
        ListTag hist = new ListTag();
        for (String h : history) {
            CompoundTag ht = new CompoundTag(); ht.putString("s", h); hist.add(ht);
        }
        t.put("hist", hist);
        return t;
    }

    public static SettlementWorkOrder load(CompoundTag t) {
        SettlementWorkOrder w = new SettlementWorkOrder(
            t.getUUID("id"),
            t.getString("set"),
            WorkOrderType.valueOf(t.getString("tp")),
            t.getString("dk"),
            t.getInt("pri"),
            t.getString("rsn"),
            BlockPos.of(t.getLong("loc")),
            BlockPos.of(t.getLong("sz")),
            t.getString("bp"),
            t.getInt("rot"),
            TraversalStrategy.valueOf(t.getString("trv")),
            t.getLong("ct")
        );
        loadIntMap(t.getCompound("reqM"), w.requiredMaterials);
        loadIntMap(t.getCompound("avlM"), w.availableMaterials);
        ListTag deps = t.getList("deps", Tag.TAG_COMPOUND);
        for (int i = 0; i < deps.size(); i++) w.dependencies.add(deps.getCompound(i).getUUID("u"));
        ListTag wrks = t.getList("wrks", Tag.TAG_COMPOUND);
        for (int i = 0; i < wrks.size(); i++) w.assignedWorkers.add(wrks.getCompound(i).getUUID("u"));
        for (long p : t.getLongArray("steps")) w.pendingSteps.add(BlockPos.of(p));
        for (long p : t.getLongArray("scaff")) w.temporaryScaffolds.add(BlockPos.of(p));
        w.totalSteps = t.getInt("tot");
        w.completedSteps = t.getInt("done");
        w.currentPhase = ConstructionPhase.valueOf(t.getString("ph"));
        w.state = WorkOrderState.valueOf(t.getString("st"));
        w.lastUpdatedTick = t.getLong("lut");
        w.blockedReason = t.getString("blkR");
        w.history.clear();
        ListTag hist = t.getList("hist", Tag.TAG_COMPOUND);
        for (int i = 0; i < hist.size(); i++) w.history.add(hist.getCompound(i).getString("s"));
        return w;
    }

    private static CompoundTag saveIntMap(Map<String, Integer> map) {
        CompoundTag t = new CompoundTag();
        for (var e : map.entrySet()) t.putInt(e.getKey(), e.getValue());
        return t;
    }

    private static void loadIntMap(CompoundTag t, Map<String, Integer> out) {
        for (String k : t.getAllKeys()) out.put(k, t.getInt(k));
    }
}
