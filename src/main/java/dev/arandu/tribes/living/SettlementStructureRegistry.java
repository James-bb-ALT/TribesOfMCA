package dev.arandu.tribes.living;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import org.jetbrains.annotations.Nullable;

import java.util.*;

/**
 * Persistent identity-preserving registry of settlement structures, their expected blueprint metadata,
 * repair deltas, and authorized player/addon modifications.
 */
public final class SettlementStructureRegistry {
    public enum StructureCategory {
        RESIDENTIAL,
        PRODUCTION,
        STORAGE,
        AGRICULTURAL,
        CIVIC,
        DEFENSE,
        NAVAL
    }

    public static final class StructureRecord {
        public final String structureId;
        public String templateId;
        public final BlockPos origin;
        public BlockPos size;
        public int rotationSteps; // 0, 1, 2, 3 (90 deg clockwise steps)
        public int mirrorMode;    // 0 = NONE, 1 = LEFT_RIGHT, 2 = FRONT_BACK
        public String variant;
        public String palette;
        public int version;
        public StructureCategory category;
        public int residentialCapacity;
        public int storageCapacity;
        public double condition;
        public boolean completed;
        public @Nullable UUID activeWorkOrderId;
        public final Set<Long> damagedBlocks = new LinkedHashSet<>();
        public final Set<Long> authorizedPlayerMods = new LinkedHashSet<>();
        public final Map<Long, String> expectedBlocksSnapshot = new HashMap<>();

        public StructureRecord(
            String structureId,
            String templateId,
            BlockPos origin,
            BlockPos size,
            int rotationSteps,
            int mirrorMode,
            String variant,
            String palette,
            int version,
            StructureCategory category,
            int residentialCapacity,
            int storageCapacity,
            boolean completed
        ) {
            this.structureId = Objects.requireNonNull(structureId);
            this.templateId = templateId != null ? templateId : "";
            this.origin = Objects.requireNonNull(origin).immutable();
            this.size = size != null ? size.immutable() : new BlockPos(5, 4, 5);
            this.rotationSteps = Math.floorMod(rotationSteps, 4);
            this.mirrorMode = Math.max(0, Math.min(2, mirrorMode));
            this.variant = variant != null ? variant : "default";
            this.palette = palette != null ? palette : "cultural_default";
            this.version = Math.max(1, version);
            this.category = category != null ? category : StructureCategory.CIVIC;
            this.residentialCapacity = Math.max(0, residentialCapacity);
            this.storageCapacity = Math.max(0, storageCapacity);
            this.condition = 1.0;
            this.completed = completed;
        }

        public boolean contains(BlockPos pos) {
            int maxX = origin.getX() + Math.max(1, size.getX()) - 1;
            int maxY = origin.getY() + Math.max(1, size.getY()) - 1;
            int maxZ = origin.getZ() + Math.max(1, size.getZ()) - 1;
            return pos.getX() >= origin.getX() && pos.getX() <= maxX
                && pos.getY() >= origin.getY() && pos.getY() <= maxY
                && pos.getZ() >= origin.getZ() && pos.getZ() <= maxZ;
        }

        public boolean intersects(BlockPos otherOrigin, BlockPos otherSize, int pad) {
            int minX1 = origin.getX() - pad;
            int minZ1 = origin.getZ() - pad;
            int maxX1 = origin.getX() + Math.max(1, size.getX()) - 1 + pad;
            int maxZ1 = origin.getZ() + Math.max(1, size.getZ()) - 1 + pad;
            int maxX2 = otherOrigin.getX() + Math.max(1, otherSize.getX()) - 1;
            int maxZ2 = otherOrigin.getZ() + Math.max(1, otherSize.getZ()) - 1;
            return maxX1 >= otherOrigin.getX() && minX1 <= maxX2 && maxZ1 >= otherOrigin.getZ() && minZ1 <= maxZ2;
        }

        public void recordDamagedBlock(BlockPos pos, String expectedBlockId) {
            long packed = pos.asLong();
            if (authorizedPlayerMods.contains(packed)) return;
            damagedBlocks.add(packed);
            if (expectedBlockId != null && !expectedBlockId.isEmpty()) {
                expectedBlocksSnapshot.put(packed, expectedBlockId);
            }
            recalcCondition();
        }

        public void markBlockRepaired(BlockPos pos) {
            damagedBlocks.remove(pos.asLong());
            recalcCondition();
        }

        public void authorizePlayerModification(BlockPos pos) {
            long packed = pos.asLong();
            authorizedPlayerMods.add(packed);
            damagedBlocks.remove(packed);
            recalcCondition();
        }

        public void recalcCondition() {
            int footprint = Math.max(12, size.getX() * Math.max(1, size.getY()) * size.getZ() / 4);
            this.condition = Math.max(0.0, Math.min(1.0, 1.0 - (damagedBlocks.size() / (double) footprint)));
        }

        public CompoundTag save() {
            CompoundTag t = new CompoundTag();
            t.putString("id", structureId);
            t.putString("tpl", templateId);
            t.putLong("orig", origin.asLong());
            t.putLong("sz", size.asLong());
            t.putInt("rot", rotationSteps);
            t.putInt("mir", mirrorMode);
            t.putString("var", variant);
            t.putString("pal", palette);
            t.putInt("ver", version);
            t.putString("cat", category.name());
            t.putInt("cap", residentialCapacity);
            t.putInt("stor", storageCapacity);
            t.putDouble("cond", condition);
            t.putBoolean("done", completed);
            if (activeWorkOrderId != null) t.putUUID("wo", activeWorkOrderId);
            t.putLongArray("dmg", damagedBlocks.stream().mapToLong(Long::longValue).toArray());
            t.putLongArray("mods", authorizedPlayerMods.stream().mapToLong(Long::longValue).toArray());
            ListTag snap = new ListTag();
            for (var e : expectedBlocksSnapshot.entrySet()) {
                CompoundTag item = new CompoundTag();
                item.putLong("p", e.getKey());
                item.putString("b", e.getValue());
                snap.add(item);
            }
            t.put("snap", snap);
            return t;
        }

        public static StructureRecord load(CompoundTag t) {
            StructureRecord r = new StructureRecord(
                t.getString("id"),
                t.getString("tpl"),
                BlockPos.of(t.getLong("orig")),
                BlockPos.of(t.getLong("sz")),
                t.getInt("rot"),
                t.getInt("mir"),
                t.getString("var"),
                t.getString("pal"),
                t.getInt("ver"),
                StructureCategory.valueOf(t.getString("cat")),
                t.getInt("cap"),
                t.getInt("stor"),
                t.getBoolean("done")
            );
            r.condition = t.getDouble("cond");
            if (t.hasUUID("wo")) r.activeWorkOrderId = t.getUUID("wo");
            for (long p : t.getLongArray("dmg")) r.damagedBlocks.add(p);
            for (long p : t.getLongArray("mods")) r.authorizedPlayerMods.add(p);
            ListTag snap = t.getList("snap", Tag.TAG_COMPOUND);
            for (int i = 0; i < snap.size(); i++) {
                CompoundTag item = snap.getCompound(i);
                r.expectedBlocksSnapshot.put(item.getLong("p"), item.getString("b"));
            }
            return r;
        }
    }

    private final Map<String, StructureRecord> structures = new LinkedHashMap<>();

    public void put(StructureRecord rec) {
        if (rec != null) structures.put(rec.structureId, rec);
    }

    public @Nullable StructureRecord get(String structureId) {
        return structures.get(structureId);
    }

    public Collection<StructureRecord> all() {
        return Collections.unmodifiableCollection(structures.values());
    }

    public @Nullable StructureRecord findContaining(BlockPos pos) {
        for (StructureRecord r : structures.values()) {
            if (r.contains(pos)) return r;
        }
        return null;
    }

    public boolean overlapsAny(BlockPos origin, BlockPos size, int pad) {
        for (StructureRecord r : structures.values()) {
            if (r.intersects(origin, size, pad)) return true;
        }
        return false;
    }

    public int totalResidentialCapacity() {
        int sum = 0;
        for (StructureRecord r : structures.values()) {
            if (r.completed && r.condition > 0.35) {
                sum += r.residentialCapacity;
            }
        }
        return sum;
    }

    public int totalStorageCapacity() {
        int sum = 0;
        for (StructureRecord r : structures.values()) {
            if (r.completed && r.condition > 0.35) {
                sum += r.storageCapacity;
            }
        }
        return Math.max(64, sum);
    }

    public long countByCategory(StructureCategory cat) {
        long c = 0;
        for (StructureRecord r : structures.values()) {
            if (r.category == cat && r.completed) c++;
        }
        return c;
    }

    public CompoundTag save() {
        CompoundTag t = new CompoundTag();
        ListTag list = new ListTag();
        for (StructureRecord r : structures.values()) list.add(r.save());
        t.put("items", list);
        return t;
    }

    public void load(CompoundTag t) {
        structures.clear();
        if (t == null) return;
        ListTag list = t.getList("items", Tag.TAG_COMPOUND);
        for (int i = 0; i < list.size(); i++) {
            StructureRecord r = StructureRecord.load(list.getCompound(i));
            structures.put(r.structureId, r);
        }
    }
}
