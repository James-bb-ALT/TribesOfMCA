package dev.arandu.tribes.living;

import dev.arandu.tribes.living.SettlementEnums.PerimeterVersionState;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import org.jetbrains.annotations.Nullable;

import java.util.*;

/**
 * Registry of logical wall segments (8-16 blocks), gate nodes, and versioned defensive perimeters.
 * Preserves active spawn-protection bounds safely during incremental expansion or local breaches.
 */
public final class SettlementWallRegistry {
    public static final class WallSegment {
        public final String segmentId;
        public final String settlementId;
        public final int perimeterVersion;
        public final BlockPos startPosition;
        public final BlockPos endPosition;
        public final List<BlockPos> columns = new ArrayList<>();
        public final Set<Long> breachedColumns = new LinkedHashSet<>();
        public final Set<Long> gateColumns = new LinkedHashSet<>();
        public int expectedHeight;
        public int expectedThickness;
        public String materialProfile;
        public String expectedBlockId;
        public @Nullable String gateAssociation;
        public @Nullable String towerAssociation;
        public double condition = 1.0;
        public long lastDamageTick;
        public long lastRepairTick;
        public double vulnerabilityScore;
        public double localThreatScore;
        public int heightUpgradesApplied;
        public boolean overhangAdded;
        public boolean constructed;

        public WallSegment(
            String segmentId,
            String settlementId,
            int perimeterVersion,
            BlockPos startPosition,
            BlockPos endPosition,
            int expectedHeight,
            int expectedThickness,
            String materialProfile,
            String expectedBlockId
        ) {
            this.segmentId = Objects.requireNonNull(segmentId);
            this.settlementId = Objects.requireNonNull(settlementId);
            this.perimeterVersion = perimeterVersion;
            this.startPosition = startPosition.immutable();
            this.endPosition = endPosition.immutable();
            this.expectedHeight = Math.max(2, expectedHeight);
            this.expectedThickness = Math.max(1, expectedThickness);
            this.materialProfile = materialProfile != null ? materialProfile : "cultural_default";
            this.expectedBlockId = expectedBlockId != null ? expectedBlockId : "minecraft:cobblestone";
        }

        public void recordColumnDamage(BlockPos col, long tick) {
            breachedColumns.add(col.immutable().asLong());
            lastDamageTick = Math.max(lastDamageTick, tick);
            recalcCondition();
        }

        public void markColumnRepaired(BlockPos col, long tick) {
            breachedColumns.remove(col.asLong());
            lastRepairTick = Math.max(lastRepairTick, tick);
            recalcCondition();
        }

        public void recalcCondition() {
            int total = Math.max(1, columns.size());
            this.condition = Math.max(0.0, Math.min(1.0, 1.0 - (breachedColumns.size() / (double) total)));
        }

        public boolean hasPhysicalBreach() {
            return !breachedColumns.isEmpty();
        }

        public BlockPos midpoint() {
            if (columns.isEmpty()) {
                return new BlockPos(
                    (startPosition.getX() + endPosition.getX()) / 2,
                    (startPosition.getY() + endPosition.getY()) / 2,
                    (startPosition.getZ() + endPosition.getZ()) / 2
                );
            }
            return columns.get(columns.size() / 2);
        }

        public CompoundTag save() {
            CompoundTag t = new CompoundTag();
            t.putString("id", segmentId);
            t.putString("set", settlementId);
            t.putInt("pver", perimeterVersion);
            t.putLong("st", startPosition.asLong());
            t.putLong("en", endPosition.asLong());
            t.putLongArray("cols", columns.stream().mapToLong(BlockPos::asLong).toArray());
            t.putLongArray("br", breachedColumns.stream().mapToLong(Long::longValue).toArray());
            t.putLongArray("gt", gateColumns.stream().mapToLong(Long::longValue).toArray());
            t.putInt("h", expectedHeight);
            t.putInt("th", expectedThickness);
            t.putString("mp", materialProfile);
            t.putString("blk", expectedBlockId);
            if (gateAssociation != null) t.putString("ga", gateAssociation);
            if (towerAssociation != null) t.putString("ta", towerAssociation);
            t.putDouble("cond", condition);
            t.putLong("ld", lastDamageTick);
            t.putLong("lr", lastRepairTick);
            t.putDouble("vuln", vulnerabilityScore);
            t.putDouble("lthr", localThreatScore);
            t.putInt("hup", heightUpgradesApplied);
            t.putBoolean("ovh", overhangAdded);
            t.putBoolean("built", constructed);
            return t;
        }

        public static WallSegment load(CompoundTag t) {
            WallSegment s = new WallSegment(
                t.getString("id"),
                t.getString("set"),
                t.getInt("pver"),
                BlockPos.of(t.getLong("st")),
                BlockPos.of(t.getLong("en")),
                t.getInt("h"),
                t.getInt("th"),
                t.getString("mp"),
                t.getString("blk")
            );
            for (long c : t.getLongArray("cols")) s.columns.add(BlockPos.of(c));
            for (long b : t.getLongArray("br")) s.breachedColumns.add(b);
            for (long g : t.getLongArray("gt")) s.gateColumns.add(g);
            if (t.contains("ga")) s.gateAssociation = t.getString("ga");
            if (t.contains("ta")) s.towerAssociation = t.getString("ta");
            s.condition = t.getDouble("cond");
            s.lastDamageTick = t.getLong("ld");
            s.lastRepairTick = t.getLong("lr");
            s.vulnerabilityScore = t.getDouble("vuln");
            s.localThreatScore = t.getDouble("lthr");
            s.heightUpgradesApplied = t.getInt("hup");
            s.overhangAdded = t.getBoolean("ovh");
            s.constructed = t.getBoolean("built");
            return s;
        }
    }

    public static final class PerimeterVersion {
        public final int version;
        public PerimeterVersionState state;
        public int minY;
        public int maxY;
        public final List<BlockPos> polygonVertices = new ArrayList<>();
        public final List<BlockPos> orderedBoundaryNodes = new ArrayList<>();
        public final Set<Long> gateNodeSet = new LinkedHashSet<>();

        public PerimeterVersion(int version, PerimeterVersionState state, int minY, int maxY) {
            this.version = version;
            this.state = state;
            this.minY = minY;
            this.maxY = maxY;
        }

        /** Point-in-polygon check respecting vertical cave isolation bounds. */
        public boolean contains(int x, int y, int z) {
            if (polygonVertices.size() < 3 || y < minY || y > maxY) {
                return false;
            }
            boolean inside = false;
            int n = polygonVertices.size();
            for (int i = 0, j = n - 1; i < n; j = i++) {
                int xi = polygonVertices.get(i).getX(), zi = polygonVertices.get(i).getZ();
                int xj = polygonVertices.get(j).getX(), zj = polygonVertices.get(j).getZ();
                boolean intersect = ((zi > z) != (zj > z))
                    && (x < (double) (xj - xi) * (z - zi) / (double) (zj - zi) + xi);
                if (intersect) inside = !inside;
            }
            return inside;
        }

        public CompoundTag save() {
            CompoundTag t = new CompoundTag();
            t.putInt("v", version);
            t.putString("st", state.name());
            t.putInt("minY", minY);
            t.putInt("maxY", maxY);
            t.putLongArray("poly", polygonVertices.stream().mapToLong(BlockPos::asLong).toArray());
            t.putLongArray("nodes", orderedBoundaryNodes.stream().mapToLong(BlockPos::asLong).toArray());
            t.putLongArray("gates", gateNodeSet.stream().mapToLong(Long::longValue).toArray());
            return t;
        }

        public static PerimeterVersion load(CompoundTag t) {
            PerimeterVersion pv = new PerimeterVersion(
                t.getInt("v"),
                PerimeterVersionState.valueOf(t.getString("st")),
                t.getInt("minY"),
                t.getInt("maxY")
            );
            for (long p : t.getLongArray("poly")) pv.polygonVertices.add(BlockPos.of(p));
            for (long p : t.getLongArray("nodes")) pv.orderedBoundaryNodes.add(BlockPos.of(p));
            for (long p : t.getLongArray("gates")) pv.gateNodeSet.add(p);
            return pv;
        }
    }

    private final Map<Integer, PerimeterVersion> perimeters = new LinkedHashMap<>();
    private final Map<String, WallSegment> segments = new LinkedHashMap<>();

    public void putPerimeter(PerimeterVersion version) {
        if (version != null) perimeters.put(version.version, version);
    }

    public @Nullable PerimeterVersion activePerimeter() {
        for (PerimeterVersion pv : perimeters.values()) {
            if (pv.state == PerimeterVersionState.ACTIVE) return pv;
        }
        return null;
    }

    public @Nullable PerimeterVersion pendingExpansion() {
        for (PerimeterVersion pv : perimeters.values()) {
            if (pv.state == PerimeterVersionState.PROPOSED
                || pv.state == PerimeterVersionState.UNDER_CONSTRUCTION
                || pv.state == PerimeterVersionState.VALIDATING
                || pv.state == PerimeterVersionState.READY_TO_ACTIVATE) {
                return pv;
            }
        }
        return null;
    }

    public boolean isInsideActiveProtectedCore(BlockPos pos) {
        PerimeterVersion active = activePerimeter();
        return active != null && active.contains(pos.getX(), pos.getY(), pos.getZ());
    }

    /** Atomically promote READY_TO_ACTIVATE perimeter and retire the prior active ring. */
    public boolean activateReadyPerimeter() {
        PerimeterVersion ready = null;
        for (PerimeterVersion pv : perimeters.values()) {
            if (pv.state == PerimeterVersionState.READY_TO_ACTIVATE) {
                ready = pv;
                break;
            }
        }
        if (ready == null) return false;
        for (PerimeterVersion pv : perimeters.values()) {
            if (pv.state == PerimeterVersionState.ACTIVE) {
                pv.state = PerimeterVersionState.RETIRED;
            }
        }
        ready.state = PerimeterVersionState.ACTIVE;
        return true;
    }

    public void retireAllActive() {
        for (PerimeterVersion pv : perimeters.values()) {
            if (pv.state == PerimeterVersionState.ACTIVE) {
                pv.state = PerimeterVersionState.RETIRED;
            }
        }
    }

    public void putSegment(WallSegment segment) {
        if (segment != null) segments.put(segment.segmentId, segment);
    }

    public @Nullable WallSegment segment(String id) {
        return segments.get(id);
    }

    public Collection<WallSegment> allSegments() {
        return Collections.unmodifiableCollection(segments.values());
    }

    public List<WallSegment> activeSegments() {
        PerimeterVersion active = activePerimeter();
        if (active == null) return List.of();
        List<WallSegment> out = new ArrayList<>();
        for (WallSegment s : segments.values()) {
            if (s.perimeterVersion == active.version) out.add(s);
        }
        return out;
    }

    public double averageWallIntegrity() {
        List<WallSegment> active = activeSegments();
        if (active.isEmpty()) return 0.50;
        double sum = 0.0;
        for (WallSegment s : active) sum += s.condition;
        return sum / active.size();
    }

    public int totalPerimeterLength() {
        PerimeterVersion active = activePerimeter();
        return active != null ? active.orderedBoundaryNodes.size() : 0;
    }

    public @Nullable WallSegment findNearestSegment(BlockPos pos) {
        WallSegment best = null;
        double bestDist = Double.MAX_VALUE;
        for (WallSegment s : activeSegments()) {
            double d = s.midpoint().distSqr(pos);
            if (d < bestDist) {
                bestDist = d;
                best = s;
            }
        }
        return best;
    }

    public Collection<PerimeterVersion> allPerimeters() {
        return Collections.unmodifiableCollection(perimeters.values());
    }

    public CompoundTag save() {
        CompoundTag t = new CompoundTag();
        ListTag pvs = new ListTag();
        for (PerimeterVersion pv : perimeters.values()) pvs.add(pv.save());
        t.put("pvs", pvs);
        ListTag segs = new ListTag();
        for (WallSegment s : segments.values()) segs.add(s.save());
        t.put("segs", segs);
        return t;
    }

    public void load(CompoundTag t) {
        perimeters.clear();
        segments.clear();
        if (t == null) return;
        ListTag pvs = t.getList("pvs", Tag.TAG_COMPOUND);
        for (int i = 0; i < pvs.size(); i++) {
            PerimeterVersion pv = PerimeterVersion.load(pvs.getCompound(i));
            perimeters.put(pv.version, pv);
        }
        ListTag segs = t.getList("segs", Tag.TAG_COMPOUND);
        for (int i = 0; i < segs.size(); i++) {
            WallSegment s = WallSegment.load(segs.getCompound(i));
            segments.put(s.segmentId, s);
        }
    }
}
