package dev.arandu.tribes.living;

import dev.arandu.tribes.living.SettlementEnums.PerimeterVersionState;
import dev.arandu.tribes.living.SettlementWallRegistry.PerimeterVersion;
import dev.arandu.tribes.living.SettlementWallRegistry.WallSegment;
import net.minecraft.core.BlockPos;

import java.util.*;
import java.util.function.Predicate;

/**
 * Clean-room adaptive settlement perimeter planner inspired conceptually by Regrowth Revamped (MIT).
 * Builds an expanded convex hull around essential settlement footprints, rasterizes closed orthogonal
 * boundary nodes, detects road crossings up to width 5 (filling 1-2 block gaps), partitions walls into
 * 8-16 block maintainable segments, and evaluates multi-factor perimeter cost.
 */
public final class AdaptivePerimeterPlanner {
    public static final int MAXIMUM_GATE_WIDTH = 5;
    public static final int MAXIMUM_ROAD_GAP = 2;
    public static final int TARGET_SEGMENT_LENGTH = 12;

    public record PerimeterCandidate(
        PerimeterVersion perimeter,
        List<WallSegment> segments,
        double compositeCost,
        double constructionCost,
        double terrainAdaptationCost,
        double exposedAreaCost,
        double defensibilityPenalty
    ) {}

    private AdaptivePerimeterPlanner() {}

    public static PerimeterCandidate planPerimeter(
        SettlementRecord settlement,
        int version,
        int marginBlocks,
        int wallHeight,
        Collection<BlockPos> extraReservedCenters,
        Predicate<BlockPos> isRoadAt,
        int baseGroundY
    ) {
        List<BlockPos> points = new ArrayList<>();
        points.add(settlement.centerPos);

        for (SettlementStructureRegistry.StructureRecord sr : settlement.structures.all()) {
            // Essential core structures only; outer agricultural huts remain outside main protected wall
            if (sr.category == SettlementStructureRegistry.StructureCategory.AGRICULTURAL) continue;
            int minX = sr.origin.getX() - marginBlocks;
            int minZ = sr.origin.getZ() - marginBlocks;
            int maxX = sr.origin.getX() + Math.max(1, sr.size.getX()) + marginBlocks;
            int maxZ = sr.origin.getZ() + Math.max(1, sr.size.getZ()) + marginBlocks;
            points.add(new BlockPos(minX, baseGroundY, minZ));
            points.add(new BlockPos(maxX, baseGroundY, minZ));
            points.add(new BlockPos(maxX, baseGroundY, maxZ));
            points.add(new BlockPos(minX, baseGroundY, maxZ));
        }

        if (extraReservedCenters != null) {
            for (BlockPos ex : extraReservedCenters) {
                points.add(new BlockPos(ex.getX() - marginBlocks, baseGroundY, ex.getZ() - marginBlocks));
                points.add(new BlockPos(ex.getX() + marginBlocks, baseGroundY, ex.getZ() - marginBlocks));
                points.add(new BlockPos(ex.getX() + marginBlocks, baseGroundY, ex.getZ() + marginBlocks));
                points.add(new BlockPos(ex.getX() - marginBlocks, baseGroundY, ex.getZ() + marginBlocks));
            }
        }

        if (points.size() < 4) {
            int r = Math.max(18, marginBlocks + 12);
            int cx = settlement.centerPos.getX(), cz = settlement.centerPos.getZ();
            points.add(new BlockPos(cx - r, baseGroundY, cz - r));
            points.add(new BlockPos(cx + r, baseGroundY, cz - r));
            points.add(new BlockPos(cx + r, baseGroundY, cz + r));
            points.add(new BlockPos(cx - r, baseGroundY, cz + r));
        }

        List<BlockPos> hull = convexHull2D(points, baseGroundY);
        List<BlockPos> raster = rasterizeClosedOrthogonal(hull, baseGroundY);

        PerimeterVersion pv = new PerimeterVersion(
            version, PerimeterVersionState.PROPOSED, baseGroundY - 6, baseGroundY + 24
        );
        pv.polygonVertices.addAll(hull);
        pv.orderedBoundaryNodes.addAll(raster);

        // Identify road crossings along ordered orthogonal ring
        int n = raster.size();
        boolean[] roadFlag = new boolean[n];
        for (int i = 0; i < n; i++) {
            BlockPos node = raster.get(i);
            roadFlag[i] = isRoadAt != null && isRoadAt.test(node);
        }
        // Coalesce 1-2 block gaps in broken roads (Regrowth Revamped MAXIMUM_ROAD_GAP=2)
        boolean[] mergedRoad = roadFlag.clone();
        for (int i = 0; i < n; i++) {
            if (!roadFlag[i]) continue;
            for (int reach = 2; reach <= MAXIMUM_ROAD_GAP + 1; reach++) {
                if (roadFlag[(i + reach) % n]) {
                    for (int g = 1; g < reach; g++) mergedRoad[(i + g) % n] = true;
                }
            }
        }

        int run = 0;
        for (int i = 0; i < n; i++) {
            if (mergedRoad[i]) {
                run++;
            } else {
                if (run > 0 && run <= MAXIMUM_GATE_WIDTH) {
                    for (int k = i - run; k < i; k++) {
                        pv.gateNodeSet.add(raster.get(Math.floorMod(k, n)).asLong());
                    }
                }
                run = 0;
            }
        }

        // Partition into logical segments of 8..16 columns
        List<WallSegment> segs = new ArrayList<>();
        String matBlock = CulturalBlueprintCatalog.preferredWallBlock(settlement.civilizationId);
        int step = Math.max(8, Math.min(16, TARGET_SEGMENT_LENGTH));
        int segIdx = 0;
        for (int i = 0; i < n; i += step) {
            int end = Math.min(n, i + step);
            List<BlockPos> sub = raster.subList(i, end);
            if (sub.isEmpty()) continue;
            String sid = settlement.settlementId + "_v" + version + "_seg_" + segIdx++;
            WallSegment ws = new WallSegment(
                sid, settlement.settlementId, version,
                sub.get(0), sub.get(sub.size() - 1),
                wallHeight, 1, settlement.civilizationId, matBlock
            );
            ws.columns.addAll(sub);
            for (BlockPos bp : sub) {
                if (pv.gateNodeSet.contains(bp.asLong())) {
                    ws.gateColumns.add(bp.asLong());
                    ws.gateAssociation = "gate_" + segIdx;
                }
            }
            segs.add(ws);
        }

        double constrCost = n * wallHeight * 0.85;
        double terrainCost = Math.abs(hull.size() - 4) * 4.0;
        double maintCost = n * 0.15;
        double areaEst = polygonArea2D(hull);
        double exposedCost = Math.max(0.0, areaEst * 0.02);
        double defPen = pv.gateNodeSet.size() > 12 ? (pv.gateNodeSet.size() - 12) * 3.5 : 0.0;
        double landscapeDmg = hull.size() * 1.5;
        double accessPen = pv.gateNodeSet.isEmpty() && !settlement.roadNodes.isEmpty() ? 25.0 : 0.0;
        double total = constrCost + terrainCost + maintCost + exposedCost + defPen + landscapeDmg + accessPen;

        return new PerimeterCandidate(pv, segs, total, constrCost, terrainCost, exposedCost, defPen);
    }

    /** Compute 2D Andrew's Monotone Chain convex hull over XZ coordinates. */
    public static List<BlockPos> convexHull2D(List<BlockPos> pts, int y) {
        List<BlockPos> sorted = pts.stream()
            .map(p -> new BlockPos(p.getX(), y, p.getZ()))
            .distinct()
            .sorted(Comparator.<BlockPos>comparingInt(BlockPos::getX).thenComparingInt(BlockPos::getZ))
            .toList();
        if (sorted.size() <= 3) return sorted;

        List<BlockPos> lower = new ArrayList<>();
        for (BlockPos p : sorted) {
            while (lower.size() >= 2 && cross(lower.get(lower.size() - 2), lower.get(lower.size() - 1), p) <= 0) {
                lower.remove(lower.size() - 1);
            }
            lower.add(p);
        }
        List<BlockPos> upper = new ArrayList<>();
        for (int i = sorted.size() - 1; i >= 0; i--) {
            BlockPos p = sorted.get(i);
            while (upper.size() >= 2 && cross(upper.get(upper.size() - 2), upper.get(upper.size() - 1), p) <= 0) {
                upper.remove(upper.size() - 1);
            }
            upper.add(p);
        }
        lower.remove(lower.size() - 1);
        upper.remove(upper.size() - 1);
        lower.addAll(upper);
        return lower;
    }

    /** Orthogonal 4-neighbor Bresenham-style stepping guaranteeing zero diagonal spider gaps. */
    public static List<BlockPos> rasterizeClosedOrthogonal(List<BlockPos> polygon, int y) {
        if (polygon == null || polygon.isEmpty()) return List.of();
        LinkedHashSet<BlockPos> set = new LinkedHashSet<>();
        for (int i = 0; i < polygon.size(); i++) {
            BlockPos a = polygon.get(i);
            BlockPos b = polygon.get((i + 1) % polygon.size());
            int x = a.getX(), z = a.getZ();
            int tx = b.getX(), tz = b.getZ();
            int dx = Math.abs(tx - x), dz = Math.abs(tz - z);
            int sx = Integer.compare(tx, x), sz = Integer.compare(tz, z);
            int err = dx - dz;
            set.add(new BlockPos(x, y, z));
            while (x != tx || z != tz) {
                int e2 = 2 * err;
                if (e2 > -dz) {
                    err -= dz;
                    x += sx;
                    set.add(new BlockPos(x, y, z));
                }
                if (e2 < dx) {
                    err += dx;
                    z += sz;
                    set.add(new BlockPos(x, y, z));
                }
            }
        }
        return new ArrayList<>(set);
    }

    private static long cross(BlockPos o, BlockPos a, BlockPos b) {
        return (long) (a.getX() - o.getX()) * (b.getZ() - o.getZ())
            - (long) (a.getZ() - o.getZ()) * (b.getX() - o.getX());
    }

    private static double polygonArea2D(List<BlockPos> poly) {
        if (poly.size() < 3) return 0.0;
        long sum = 0;
        for (int i = 0; i < poly.size(); i++) {
            BlockPos a = poly.get(i), b = poly.get((i + 1) % poly.size());
            sum += (long) a.getX() * b.getZ() - (long) b.getX() * a.getZ();
        }
        return Math.abs(sum) * 0.5;
    }
}
