package dev.arandu.tribes.cartography;

import net.minecraft.core.BlockPos;

import java.util.ArrayList;
import java.util.List;

/**
 * Obstacle-validated Douglas-Peucker polyline simplifier for real terrain & cartographic routes.
 * Preserves intermediate deflection points whenever a simplified chord would intersect a surveyed hazard or river.
 */
public final class DouglasPeuckerSimplifier {
    private DouglasPeuckerSimplifier() {}

    public static List<BlockPos> simplify(
        List<BlockPos> points,
        double epsilonBlocks,
        List<SurveyedObstacle> obstacles
    ) {
        if (points == null || points.size() <= 2) {
            return points == null ? List.of() : new ArrayList<>(points);
        }
        List<BlockPos> result = new ArrayList<>();
        simplifyRange(points, 0, points.size() - 1, Math.max(0.5, epsilonBlocks), obstacles, result);
        result.add(points.get(points.size() - 1));
        return result;
    }

    private static void simplifyRange(
        List<BlockPos> pts,
        int first,
        int last,
        double epsilon,
        List<SurveyedObstacle> obstacles,
        List<BlockPos> out
    ) {
        if (last <= first + 1) {
            out.add(pts.get(first));
            return;
        }
        double maxDist = 0.0;
        int index = first;
        BlockPos a = pts.get(first);
        BlockPos b = pts.get(last);
        for (int i = first + 1; i < last; i++) {
            double d = perpendicularDistanceXZ(pts.get(i), a, b);
            if (d > maxDist) {
                maxDist = d;
                index = i;
            }
        }
        boolean chordBlocked = segmentHitsAnyObstacle(a, b, obstacles);
        if (maxDist > epsilon || chordBlocked) {
            if (index == first) index = (first + last) / 2;
            simplifyRange(pts, first, index, epsilon, obstacles, out);
            simplifyRange(pts, index, last, epsilon, obstacles, out);
        } else {
            out.add(a);
        }
    }

    private static boolean segmentHitsAnyObstacle(BlockPos a, BlockPos b, List<SurveyedObstacle> obstacles) {
        if (obstacles == null || obstacles.isEmpty()) return false;
        for (SurveyedObstacle ob : obstacles) {
            if (ob.resolvedByInfrastructure) continue;
            if (ob.kind == SurveyedObstacle.ObstacleKind.WIDE_RIVER
                || ob.kind == SurveyedObstacle.ObstacleKind.STEEP_ESCARPMENT
                || ob.kind == SurveyedObstacle.ObstacleKind.LAVA_HAZARD) {
                double dist = perpendicularDistanceXZ(ob.position, a, b);
                double hitRadius = Math.max(6.0, ob.spanBlocks * 0.5);
                if (dist <= hitRadius && isWithinSegmentBounds(ob.position, a, b, hitRadius)) {
                    return true;
                }
            }
        }
        return false;
    }

    private static boolean isWithinSegmentBounds(BlockPos p, BlockPos a, BlockPos b, double pad) {
        double minX = Math.min(a.getX(), b.getX()) - pad;
        double maxX = Math.max(a.getX(), b.getX()) + pad;
        double minZ = Math.min(a.getZ(), b.getZ()) - pad;
        double maxZ = Math.max(a.getZ(), b.getZ()) + pad;
        return p.getX() >= minX && p.getX() <= maxX && p.getZ() >= minZ && p.getZ() <= maxZ;
    }

    private static double perpendicularDistanceXZ(BlockPos p, BlockPos a, BlockPos b) {
        double dx = b.getX() - a.getX();
        double dz = b.getZ() - a.getZ();
        double lenSq = dx * dx + dz * dz;
        if (lenSq < 1e-6) {
            return Math.hypot(p.getX() - a.getX(), p.getZ() - a.getZ());
        }
        double num = Math.abs(dz * p.getX() - dx * p.getZ() + b.getX() * (double) a.getZ() - b.getZ() * (double) a.getX());
        return num / Math.sqrt(lenSq);
    }
}
