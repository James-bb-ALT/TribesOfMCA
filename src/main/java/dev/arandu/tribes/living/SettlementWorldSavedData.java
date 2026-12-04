package dev.arandu.tribes.living;

import dev.arandu.tribes.chronicle.WorldChronicle;
import dev.arandu.tribes.events.GlobalEventBus;
import dev.arandu.tribes.inspector.SimulationInspectorRegistry;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.saveddata.SavedData;
import org.jetbrains.annotations.Nullable;

import java.util.*;

/**
 * Authoritative WorldSavedData persistence for all Living Settlements, active work orders,
 * resource requests, and perimeter versions across chunk reloads and server restarts.
 */
public final class SettlementWorldSavedData extends SavedData {
    private static final String DATA_NAME = "tribesofmca_living_settlements_v1";

    private final Map<String, SettlementRecord> settlements = new LinkedHashMap<>();
    private final SettlementWorkOrderManager workOrders = new SettlementWorkOrderManager();
    private final SettlementRequestSystem requests = new SettlementRequestSystem();
    private final GlobalSettlementScheduler scheduler = new GlobalSettlementScheduler();
    private final GlobalEventBus eventBus = new GlobalEventBus();
    private final SimulationInspectorRegistry inspector = new SimulationInspectorRegistry();
    private final WorldChronicle chronicle = new WorldChronicle();

    public SettlementWorldSavedData() {
        chronicle.attachToEventBus(eventBus);
    }

    public static SettlementWorldSavedData get(ServerLevel level) {
        ServerLevel overworld = level.getServer().overworld();
        return overworld.getDataStorage().computeIfAbsent(
            SettlementWorldSavedData::load,
            SettlementWorldSavedData::new,
            DATA_NAME
        );
    }

    public Map<String, SettlementRecord> settlements() {
        return settlements;
    }

    public @Nullable SettlementRecord getSettlement(String settlementId) {
        return settlements.get(settlementId);
    }

    public void registerSettlement(SettlementRecord record) {
        if (record != null) {
            settlements.put(record.settlementId, record);
            setDirty();
        }
    }

    public @Nullable SettlementRecord findByPosition(String dimensionId, BlockPos pos) {
        SettlementRecord best = null;
        double bestDistSq = Double.MAX_VALUE;
        for (SettlementRecord s : settlements.values()) {
            if (!s.dimensionId.equals(dimensionId)) continue;
            if (s.walls.isInsideActiveProtectedCore(pos)) return s;
            double dSq = s.centerPos.distSqr(pos);
            double limit = Math.max(48, s.administrativeRadius + 24);
            if (dSq <= limit * limit && dSq < bestDistSq) {
                bestDistSq = dSq;
                best = s;
            }
        }
        return best;
    }

    public boolean isInsideAnyProtectedCore(String dimensionId, BlockPos pos) {
        for (SettlementRecord s : settlements.values()) {
            if (s.dimensionId.equals(dimensionId) && s.walls.isInsideActiveProtectedCore(pos)) {
                return true;
            }
        }
        return false;
    }

    public SettlementWorkOrderManager workOrders() {
        return workOrders;
    }

    public SettlementRequestSystem requests() {
        return requests;
    }

    public GlobalSettlementScheduler scheduler() {
        return scheduler;
    }

    public GlobalEventBus eventBus() {
        return eventBus;
    }

    public SimulationInspectorRegistry inspector() {
        return inspector;
    }

    public WorldChronicle chronicle() {
        return chronicle;
    }

    @Override
    public CompoundTag save(CompoundTag tag) {
        ListTag list = new ListTag();
        for (SettlementRecord s : settlements.values()) {
            list.add(s.save());
        }
        tag.put("Settlements", list);
        tag.put("WorkOrders", workOrders.save());
        tag.put("Requests", requests.save());
        tag.put("EventBus", eventBus.save());
        tag.put("Chronicle", chronicle.save());
        return tag;
    }

    public static SettlementWorldSavedData load(CompoundTag tag) {
        SettlementWorldSavedData data = new SettlementWorldSavedData();
        if (tag == null) return data;
        ListTag list = tag.getList("Settlements", Tag.TAG_COMPOUND);
        for (int i = 0; i < list.size(); i++) {
            SettlementRecord r = SettlementRecord.load(list.getCompound(i));
            data.settlements.put(r.settlementId, r);
        }
        if (tag.contains("WorkOrders")) {
            data.workOrders.load(tag.getCompound("WorkOrders"));
        }
        if (tag.contains("Requests")) {
            data.requests.load(tag.getCompound("Requests"));
        }
        if (tag.contains("EventBus")) {
            data.eventBus.load(tag.getCompound("EventBus"));
        }
        if (tag.contains("Chronicle")) {
            data.chronicle.load(tag.getCompound("Chronicle"));
        }
        return data;
    }
}
