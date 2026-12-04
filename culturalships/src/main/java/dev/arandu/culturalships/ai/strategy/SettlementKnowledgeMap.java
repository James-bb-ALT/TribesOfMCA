package dev.arandu.culturalships.ai.strategy;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;

import java.util.*;

/**
 * Partial fog-of-war geographical memory owned per settlement.
 * Decisions use ONLY what explorers/merchants/scouts have discovered and reported back,
 * never global omniscient knowledge of every world structure.
 */
public final class SettlementKnowledgeMap {
    public record KnownSettlement(String settlementId, String cultureId, BlockPos position, long lastObservedTick) {
        public CompoundTag save() {
            CompoundTag t = new CompoundTag();
            t.putString("Id", this.settlementId);
            t.putString("Culture", this.cultureId);
            t.putInt("X", this.position.getX());
            t.putInt("Y", this.position.getY());
            t.putInt("Z", this.position.getZ());
            t.putLong("Tick", this.lastObservedTick);
            return t;
        }

        public static KnownSettlement load(CompoundTag t) {
            return new KnownSettlement(
                t.getString("Id"), t.getString("Culture"),
                new BlockPos(t.getInt("X"), t.getInt("Y"), t.getInt("Z")), t.getLong("Tick")
            );
        }
    }

    public record KnownHazard(double x, double z, double radius, double severity, long reportedAtTick) {
        public CompoundTag save() {
            CompoundTag t = new CompoundTag();
            t.putDouble("X", this.x);
            t.putDouble("Z", this.z);
            t.putDouble("R", this.radius);
            t.putDouble("S", this.severity);
            t.putLong("T", this.reportedAtTick);
            return t;
        }

        public static KnownHazard load(CompoundTag t) {
            return new KnownHazard(t.getDouble("X"), t.getDouble("Z"), t.getDouble("R"), t.getDouble("S"), t.getLong("T"));
        }
    }

    private final Map<String, KnownSettlement> knownSettlements = new LinkedHashMap<>();
    private final List<BlockPos> knownFishingGrounds = new ArrayList<>();
    private final Set<Long> exploredSectors = new LinkedHashSet<>();
    private final List<KnownHazard> hazards = new ArrayList<>();

    public void learnSettlement(String settlementId, String cultureId, BlockPos pos, long tick) {
        if (settlementId == null || settlementId.isBlank() || pos == null) {
            return;
        }
        this.knownSettlements.put(settlementId, new KnownSettlement(settlementId, cultureId, pos.immutable(), tick));
    }

    public Map<String, KnownSettlement> knownSettlements() {
        return Collections.unmodifiableMap(this.knownSettlements);
    }

    public void learnFishingGround(BlockPos pos) {
        if (pos == null) {
            return;
        }
        for (BlockPos existing : this.knownFishingGrounds) {
            if (existing.distSqr(pos) < 256.0) {
                return;
            }
        }
        if (this.knownFishingGrounds.size() < 32) {
            this.knownFishingGrounds.add(pos.immutable());
        }
    }

    public List<BlockPos> knownFishingGrounds() {
        return Collections.unmodifiableList(this.knownFishingGrounds);
    }

    public void markSectorExplored(int sectorX, int sectorZ) {
        if (this.exploredSectors.size() < 2048) {
            this.exploredSectors.add((((long) sectorX) << 32) | (sectorZ & 0xFFFFFFFFL));
        }
    }

    public boolean isSectorExplored(int sectorX, int sectorZ) {
        return this.exploredSectors.contains((((long) sectorX) << 32) | (sectorZ & 0xFFFFFFFFL));
    }

    public int exploredSectorCount() {
        return this.exploredSectors.size();
    }

    public void reportHazard(double x, double z, double radius, double severity, long tick) {
        this.hazards.removeIf(h -> tick - h.reportedAtTick() > 24000L);
        if (this.hazards.size() >= 24) {
            this.hazards.remove(0);
        }
        this.hazards.add(new KnownHazard(x, z, radius, severity, tick));
    }

    public List<KnownHazard> hazards(long nowTick) {
        this.hazards.removeIf(h -> nowTick - h.reportedAtTick() > 24000L);
        return Collections.unmodifiableList(this.hazards);
    }

    public CompoundTag save() {
        CompoundTag tag = new CompoundTag();
        ListTag settlementsTag = new ListTag();
        for (KnownSettlement ks : this.knownSettlements.values()) {
            settlementsTag.add(ks.save());
        }
        tag.put("KnownSettlements", settlementsTag);

        ListTag fishTag = new ListTag();
        for (BlockPos p : this.knownFishingGrounds) {
            CompoundTag pt = new CompoundTag();
            pt.putInt("X", p.getX());
            pt.putInt("Y", p.getY());
            pt.putInt("Z", p.getZ());
            fishTag.add(pt);
        }
        tag.put("FishingGrounds", fishTag);
        tag.putLongArray("ExploredSectors", this.exploredSectors.stream().mapToLong(Long::longValue).toArray());

        ListTag hazTag = new ListTag();
        for (KnownHazard kh : this.hazards) {
            hazTag.add(kh.save());
        }
        tag.put("Hazards", hazTag);
        return tag;
    }

    public static SettlementKnowledgeMap load(CompoundTag tag) {
        SettlementKnowledgeMap map = new SettlementKnowledgeMap();
        ListTag sList = tag.getList("KnownSettlements", Tag.TAG_COMPOUND);
        for (int i = 0; i < sList.size(); i++) {
            KnownSettlement ks = KnownSettlement.load(sList.getCompound(i));
            map.knownSettlements.put(ks.settlementId(), ks);
        }
        ListTag fList = tag.getList("FishingGrounds", Tag.TAG_COMPOUND);
        for (int i = 0; i < fList.size(); i++) {
            CompoundTag pt = fList.getCompound(i);
            map.knownFishingGrounds.add(new BlockPos(pt.getInt("X"), pt.getInt("Y"), pt.getInt("Z")));
        }
        for (long sec : tag.getLongArray("ExploredSectors")) {
            map.exploredSectors.add(sec);
        }
        ListTag hList = tag.getList("Hazards", Tag.TAG_COMPOUND);
        for (int i = 0; i < hList.size(); i++) {
            map.hazards.add(KnownHazard.load(hList.getCompound(i)));
        }
        return map;
    }
}
