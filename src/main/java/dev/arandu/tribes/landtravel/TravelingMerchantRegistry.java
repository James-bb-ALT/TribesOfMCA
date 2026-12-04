package dev.arandu.tribes.landtravel;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;

import java.util.*;

/**
 * Persistent independent travelers, nomadic peddlers, pilgrims, and emissaries
 * moving autonomously across known roads with finite inventory and rumors.
 */
public final class TravelingMerchantRegistry {
    public enum TravelerKind {
        NOMADIC_PEDDLER,
        REGIONAL_TRADER,
        RURAL_PILGRIM,
        MESSENGER,
        DIPLOMATIC_ENVOY
    }

    public static final class TravelerRecord {
        public final UUID travelerId;
        public final String civilizationId;
        public final TravelerKind kind;
        public String homeSettlementId;
        public String targetSettlementId;
        public BlockPos currentPos;
        public BlockPos targetPos;
        public double progressFraction = 0.0;
        public final Map<String, Integer> carriedGoods = new LinkedHashMap<>();
        public long createdTick;

        public TravelerRecord(
            UUID travelerId,
            String civilizationId,
            TravelerKind kind,
            String homeSettlementId,
            String targetSettlementId,
            BlockPos startPos,
            BlockPos targetPos,
            long createdTick
        ) {
            this.travelerId = Objects.requireNonNull(travelerId);
            this.civilizationId = civilizationId != null ? civilizationId : "guarani";
            this.kind = Objects.requireNonNull(kind);
            this.homeSettlementId = homeSettlementId;
            this.targetSettlementId = targetSettlementId;
            this.currentPos = startPos;
            this.targetPos = targetPos;
            this.createdTick = createdTick;
        }

        public CompoundTag save() {
            CompoundTag t = new CompoundTag();
            t.putUUID("Id", travelerId);
            t.putString("Civ", civilizationId);
            t.putString("Kind", kind.name());
            t.putString("Home", homeSettlementId);
            t.putString("Tgt", targetSettlementId);
            t.putLong("Pos", currentPos.asLong());
            t.putLong("TPos", targetPos.asLong());
            t.putDouble("Prog", progressFraction);
            t.putLong("Tick", createdTick);
            CompoundTag g = new CompoundTag();
            carriedGoods.forEach(g::putInt);
            t.put("Goods", g);
            return t;
        }

        public static TravelerRecord load(CompoundTag t) {
            TravelerRecord r = new TravelerRecord(
                t.getUUID("Id"), t.getString("Civ"), TravelerKind.valueOf(t.getString("Kind")),
                t.getString("Home"), t.getString("Tgt"),
                BlockPos.of(t.getLong("Pos")), BlockPos.of(t.getLong("TPos")), t.getLong("Tick")
            );
            r.progressFraction = t.getDouble("Prog");
            CompoundTag g = t.getCompound("Goods");
            for (String k : g.getAllKeys()) r.carriedGoods.put(k, g.getInt(k));
            return r;
        }
    }

    private final Map<UUID, TravelerRecord> travelers = new LinkedHashMap<>();

    public synchronized TravelerRecord spawnTraveler(
        String civ,
        TravelerKind kind,
        String homeId,
        String targetId,
        BlockPos startPos,
        BlockPos targetPos,
        Map<String, Integer> initialGoods,
        long nowTick
    ) {
        UUID id = UUID.randomUUID();
        TravelerRecord tr = new TravelerRecord(id, civ, kind, homeId, targetId, startPos, targetPos, nowTick);
        if (initialGoods != null) tr.carriedGoods.putAll(initialGoods);
        travelers.put(id, tr);
        return tr;
    }

    public synchronized void stepAll(long tickDelta) {
        Iterator<TravelerRecord> it = travelers.values().iterator();
        while (it.hasNext()) {
            TravelerRecord tr = it.next();
            double dist = Math.max(16.0, Math.sqrt(tr.currentPos.distSqr(tr.targetPos)));
            double adv = ((tickDelta / 20.0) * 1.8) / dist;
            tr.progressFraction = Math.min(1.0, tr.progressFraction + adv);
            if (tr.progressFraction >= 1.0) {
                tr.currentPos = tr.targetPos;
                it.remove();
            }
        }
    }

    public synchronized Collection<TravelerRecord> all() {
        return Collections.unmodifiableCollection(travelers.values());
    }

    public synchronized CompoundTag save() {
        CompoundTag t = new CompoundTag();
        ListTag list = new ListTag();
        for (TravelerRecord tr : travelers.values()) list.add(tr.save());
        t.put("Travelers", list);
        return t;
    }

    public synchronized void load(CompoundTag t) {
        travelers.clear();
        if (t == null) return;
        ListTag list = t.getList("Travelers", Tag.TAG_COMPOUND);
        for (int i = 0; i < list.size(); i++) {
            TravelerRecord tr = TravelerRecord.load(list.getCompound(i));
            travelers.put(tr.travelerId, tr);
        }
    }
}
