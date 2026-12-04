package dev.arandu.tribes.living;

import dev.arandu.tribes.living.SettlementEnums.WorkOrderState;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import org.jetbrains.annotations.Nullable;

import java.util.*;

/**
 * Persistent priority work-order manager with canonical dedupe keys, dependency readiness checks,
 * and concurrent active-work limits per settlement.
 */
public final class SettlementWorkOrderManager {
    private final Map<UUID, SettlementWorkOrder> orders = new LinkedHashMap<>();

    public synchronized @Nullable SettlementWorkOrder enqueueIfAbsent(SettlementWorkOrder candidate) {
        if (candidate == null) return null;
        for (SettlementWorkOrder existing : orders.values()) {
            if (existing.settlementId.equals(candidate.settlementId)
                && existing.state.isActiveWork()
                && existing.dedupeKey.equals(candidate.dedupeKey)) {
                if (candidate.priority > existing.priority) {
                    existing.priority = candidate.priority;
                }
                return null; // Deduplicated: same issue does not generate duplicate orders per tick
            }
        }
        orders.put(candidate.orderId, candidate);
        return candidate;
    }

    public synchronized @Nullable SettlementWorkOrder get(UUID id) {
        return orders.get(id);
    }

    public synchronized List<SettlementWorkOrder> activeForSettlement(String settlementId) {
        List<SettlementWorkOrder> list = new ArrayList<>();
        for (SettlementWorkOrder w : orders.values()) {
            if (settlementId.equals(w.settlementId) && w.state.isActiveWork()) {
                list.add(w);
            }
        }
        list.sort(Comparator.comparingInt((SettlementWorkOrder w) -> w.priority).reversed()
            .thenComparingLong(w -> w.createdTick));
        return list;
    }

    public synchronized List<SettlementWorkOrder> allForSettlement(String settlementId) {
        List<SettlementWorkOrder> list = new ArrayList<>();
        for (SettlementWorkOrder w : orders.values()) {
            if (settlementId.equals(w.settlementId)) list.add(w);
        }
        return list;
    }

    public synchronized int countActiveBuildingOrders(String settlementId) {
        int c = 0;
        for (SettlementWorkOrder w : orders.values()) {
            if (settlementId.equals(w.settlementId) && w.state.isActiveWork() && !w.type.isDefenseOrRepairEmergency()) {
                c++;
            }
        }
        return c;
    }

    public synchronized boolean hasAreaConflict(String settlementId, net.minecraft.core.BlockPos origin, net.minecraft.core.BlockPos size) {
        for (SettlementWorkOrder w : orders.values()) {
            if (settlementId.equals(w.settlementId) && w.state.isActiveWork() && w.overlapsReservedArea(origin, size)) {
                return true;
            }
        }
        return false;
    }

    public synchronized boolean areDependenciesCompleted(SettlementWorkOrder order) {
        if (order.dependencies.isEmpty()) return true;
        for (UUID depId : order.dependencies) {
            SettlementWorkOrder dep = orders.get(depId);
            if (dep == null || dep.state != WorkOrderState.COMPLETED) return false;
        }
        return true;
    }

    public synchronized void pruneCompletedOlderThan(long nowTick, long maxAgeTicks) {
        orders.values().removeIf(w -> w.state.isTerminal() && nowTick - w.lastUpdatedTick > maxAgeTicks);
    }

    public synchronized Collection<SettlementWorkOrder> all() {
        return Collections.unmodifiableCollection(new ArrayList<>(orders.values()));
    }

    public synchronized CompoundTag save() {
        CompoundTag t = new CompoundTag();
        ListTag list = new ListTag();
        for (SettlementWorkOrder w : orders.values()) list.add(w.save());
        t.put("orders", list);
        return t;
    }

    public synchronized void load(CompoundTag t) {
        orders.clear();
        if (t == null) return;
        ListTag list = t.getList("orders", Tag.TAG_COMPOUND);
        for (int i = 0; i < list.size(); i++) {
            SettlementWorkOrder w = SettlementWorkOrder.load(list.getCompound(i));
            orders.put(w.orderId, w);
        }
    }
}
