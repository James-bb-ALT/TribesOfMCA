package dev.arandu.tribes.politics;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;

/**
 * Pure-Java village street and doorway threshold planner inspired by CTOV and RoadWeaver:
 * computes strictly exterior building thresholds, routes 2D grid A* with quadratic elevation-change
 * penalties and hard building obstacle exclusion, and encourages shared trunk avenues.
 */
public final class VillageRoadPlanner {
    private static final int GRID_STEP = 2;
    private static final int MAX_ASTAR_EXPANSIONS = 3500;
    private static final int[][] DIRS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public record ExteriorAnchor(int x, int z, int outDx, int outDz) {}

    private VillageRoadPlanner() {}

    /**
     * Given a building footprint [minX, minZ, maxX, maxZ] and a door-side world coordinate (hintX, hintZ),
     * returns the nearest walkable tile located strictly 1 block OUTSIDE the footprint plus the unit outward vector.
     */
    public static ExteriorAnchor exteriorAnchor(int[] box, int hintX, int hintZ) {
        int minX = box[0], minZ = box[1], maxX = box[2], maxZ = box[3];
        int clampedX = Math.max(minX, Math.min(maxX, hintX));
        int clampedZ = Math.max(minZ, Math.min(maxZ, hintZ));

        int dWest = Math.abs(hintX - minX);
        int dEast = Math.abs(maxX - hintX);
        int dNorth = Math.abs(hintZ - minZ);
        int dSouth = Math.abs(maxZ - hintZ);

        // If hint is already strictly outside on a side, keep its outward axis while snapping adjacent to box edge.
        if (hintZ > maxZ) return new ExteriorAnchor(clampedX, maxZ + 1, 0, 1);
        if (hintZ < minZ) return new ExteriorAnchor(clampedX, minZ - 1, 0, -1);
        if (hintX > maxX) return new ExteriorAnchor(maxX + 1, clampedZ, 1, 0);
        if (hintX < minX) return new ExteriorAnchor(minX - 1, clampedZ, -1, 0);

        int best = Math.min(Math.min(dWest, dEast), Math.min(dNorth, dSouth));
        if (best == dSouth) return new ExteriorAnchor(clampedX, maxZ + 1, 0, 1);
        if (best == dNorth) return new ExteriorAnchor(clampedX, minZ - 1, 0, -1);
        if (best == dEast) return new ExteriorAnchor(maxX + 1, clampedZ, 1, 0);
        return new ExteriorAnchor(minX - 1, clampedZ, -1, 0);
    }

    /** Returns true if (x, z) lies inside [minX - pad, minZ - pad, maxX + pad, maxZ + pad]. */
    public static boolean isInsideBox(int[] box, int x, int z, int pad) {
        return x >= box[0] - pad && x <= box[2] + pad && z >= box[1] - pad && z <= box[3] + pad;
    }

    /** Finds index of the box whose boundary (or exterior threshold) is closest to (x, z), or -1 if none within maxDist. */
    public static int nearestBoxIndex(List<int[]> boxes, int x, int z, int maxDist) {
        int bestIdx = -1;
        int bestDist = Integer.MAX_VALUE;
        for (int i = 0; i < boxes.size(); i++) {
            int[] b = boxes.get(i);
            int dx = x < b[0] ? b[0] - x : (x > b[2] ? x - b[2] : 0);
            int dz = z < b[1] ? b[1] - z : (z > b[3] ? z - b[3] : 0);
            int d = dx + dz;
            if (d <= maxDist && d < bestDist) {
                bestDist = d;
                bestIdx = i;
            }
        }
        return bestIdx;
    }

    /**
     * Plans a deterministic, obstacle-free, contour-following polyline on the terrain snapshot between
     * an exterior start coordinate and an exterior goal coordinate, reusing existing road cells when nearby.
     */
    public static int[] planRoad(TerritorialAnalyzer.TerrainSnapshot snap,
                                 List<int[]> obstacles,
                                 Set<Long> existingRoadCells,
                                 int startX, int startZ,
                                 int goalX, int goalZ) {
        int gStartX = snapToGrid(startX);
        int gStartZ = snapToGrid(startZ);
        int gGoalX = snapToGrid(goalX);
        int gGoalZ = snapToGrid(goalZ);

        if (isBlocked(obstacles, gStartX, gStartZ)) {
            int[] free = findNearestFreeGrid(obstacles, gStartX, gStartZ);
            gStartX = free[0];
            gStartZ = free[1];
        }
        if (isBlocked(obstacles, gGoalX, gGoalZ)) {
            int[] free = findNearestFreeGrid(obstacles, gGoalX, gGoalZ);
            gGoalX = free[0];
            gGoalZ = free[1];
        }

        int minBoundX = Math.max(snap.originX, Math.min(gStartX, gGoalX) - 28);
        int maxBoundX = Math.min(snap.originX + (snap.cols - 1) * snap.step, Math.max(gStartX, gGoalX) + 28);
        int minBoundZ = Math.max(snap.originZ, Math.min(gStartZ, gGoalZ) - 28);
        int maxBoundZ = Math.min(snap.originZ + (snap.rows - 1) * snap.step, Math.max(gStartZ, gGoalZ) + 28);

        record Node(long key, int x, int z, double g, double f) {}

        Map<Long, Double> bestG = new HashMap<>();
        Map<Long, Long> parent = new HashMap<>();
        PriorityQueue<Node> open = new PriorityQueue<>(Comparator.comparingDouble(Node::f).thenComparingLong(Node::key));

        long startKey = pack(gStartX, gStartZ);
        long goalKey = pack(gGoalX, gGoalZ);
        bestG.put(startKey, 0.0);
        open.add(new Node(startKey, gStartX, gStartZ, 0.0, heuristic(gStartX, gStartZ, gGoalX, gGoalZ)));

        long reached = -1L;
        int expansions = 0;

        while (!open.isEmpty() && expansions < MAX_ASTAR_EXPANSIONS) {
            Node cur = open.poll();
            if (cur.g() > bestG.getOrDefault(cur.key(), Double.POSITIVE_INFINITY)) continue;
            expansions++;
            if (cur.key() == goalKey) {
                reached = cur.key();
                break;
            }

            int curH = snap.sampleGround(cur.x(), cur.z());
            for (int[] d : DIRS) {
                int nx = cur.x() + d[0] * GRID_STEP;
                int nz = cur.z() + d[1] * GRID_STEP;
                if (nx < minBoundX || nx > maxBoundX || nz < minBoundZ || nz > maxBoundZ) continue;
                long nKey = pack(nx, nz);
                if (nKey != goalKey && isBlocked(obstacles, nx, nz)) continue;

                double stepCost = stepCost(snap, curH, nx, nz, existingRoadCells.contains(nKey));
                if (!Double.isFinite(stepCost)) continue;
                double nextG = cur.g() + stepCost;
                if (nextG < bestG.getOrDefault(nKey, Double.POSITIVE_INFINITY)) {
                    bestG.put(nKey, nextG);
                    parent.put(nKey, cur.key());
                    open.add(new Node(nKey, nx, nz, nextG, nextG + heuristic(nx, nz, gGoalX, gGoalZ)));
                }
            }
        }

        List<int[]> pts = new ArrayList<>();
        pts.add(new int[]{startX, startZ});
        if (reached != -1L) {
            List<int[]> back = new ArrayList<>();
            long k = reached;
            while (k != startKey && parent.containsKey(k)) {
                back.add(new int[]{unpackX(k), unpackZ(k)});
                existingRoadCells.add(k);
                k = parent.get(k);
            }
            existingRoadCells.add(startKey);
            Collections.reverse(back);
            pts.addAll(back);
        }
        if (pts.get(pts.size() - 1)[0] != goalX || pts.get(pts.size() - 1)[1] != goalZ) {
            // Append goal only if segment from last point doesn't cut across an obstacle.
            int[] last = pts.get(pts.size() - 1);
            if (!segmentHitsBox(obstacles, last[0], last[1], goalX, goalZ)) {
                pts.add(new int[]{goalX, goalZ});
            }
        }

        List<int[]> simplified = simplifyCollinear(pts);
        int[] flat = new int[simplified.size() * 2];
        for (int i = 0; i < simplified.size(); i++) {
            flat[i * 2] = simplified.get(i)[0];
            flat[i * 2 + 1] = simplified.get(i)[1];
        }
        return flat;
    }

    /**
     * Re-plans a list of raw village routes so every doorway endpoint starts strictly outside its source
     * building box and connects around all buildings along flat/low-slope ground to the plaza perimeter.
     */
    public static List<int[]> planSettlementRoutes(TerritorialAnalyzer.TerrainSnapshot snap,
                                                   List<int[]> buildingBoxes,
                                                   List<int[]> rawRoutes,
                                                   int hubIndex,
                                                   boolean hasPrefix) {
        if (buildingBoxes.isEmpty() || rawRoutes.isEmpty()) return rawRoutes;
        int[] hubBox = buildingBoxes.get(Math.max(0, Math.min(hubIndex, buildingBoxes.size() - 1)));
        int hubCx = (hubBox[0] + hubBox[2]) / 2;
        int hubCz = (hubBox[1] + hubBox[3]) / 2;

        List<int[]> planned = new ArrayList<>(rawRoutes.size());
        Set<Long> sharedRoadCells = new HashSet<>();

        for (int[] raw : rawRoutes) {
            int off = hasPrefix ? 1 : 0;
            if (raw.length < off + 4) continue;
            int rawStartX = raw[off];
            int rawStartZ = raw[off + 1];
            int rawEndX = raw[raw.length - 2];
            int rawEndZ = raw[raw.length - 1];

            int srcIdx = nearestBoxIndex(buildingBoxes, rawStartX, rawStartZ, 6);
            int startX = rawStartX;
            int startZ = rawStartZ;
            if (srcIdx >= 0) {
                int[] srcBox = buildingBoxes.get(srcIdx);
                int hintX = raw.length >= off + 4 ? raw[off + 2] : hubCx;
                int hintZ = raw.length >= off + 4 ? raw[off + 3] : hubCz;
                // Keep boundary doorway edges on their own face; only use interior hint when strictly deep inside.
                ExteriorAnchor anchor = isInsideBox(srcBox, rawStartX, rawStartZ, -2)
                    ? exteriorAnchor(srcBox, hintX, hintZ)
                    : exteriorAnchor(srcBox, rawStartX, rawStartZ);
                startX = anchor.x();
                startZ = anchor.z();
            }

            // Route to the exterior perimeter of the destination box when one sits at (rawEndX, rawEndZ),
            // or directly to open court centers (e.g. Guarani grass court) without mis-snapping to another house.
            int dstIdx = nearestBoxIndex(buildingBoxes, rawEndX, rawEndZ, 2);
            if (dstIdx == srcIdx) dstIdx = -1;
            int goalX = rawEndX;
            int goalZ = rawEndZ;
            if (dstIdx >= 0) {
                ExteriorAnchor goalAnchor = exteriorAnchor(buildingBoxes.get(dstIdx), startX, startZ);
                goalX = goalAnchor.x();
                goalZ = goalAnchor.z();
            }

            int[] poly = planRoad(snap, buildingBoxes, sharedRoadCells, startX, startZ, goalX, goalZ);
            if (hasPrefix) {
                int[] withPrefix = new int[poly.length + 1];
                withPrefix[0] = raw[0];
                System.arraycopy(poly, 0, withPrefix, 1, poly.length);
                planned.add(withPrefix);
            } else {
                planned.add(poly);
            }
        }
        return planned;
    }

    private static double stepCost(TerritorialAnalyzer.TerrainSnapshot snap, int curH, int nx, int nz, boolean existingRoad) {
        if (snap.isNavigableWater(nx, nz)) return Double.POSITIVE_INFINITY;
        int ix = Math.max(0, Math.min(snap.cols - 1, Math.round((nx - snap.originX) / (float) snap.step)));
        int iz = Math.max(0, Math.min(snap.rows - 1, Math.round((nz - snap.originZ) / (float) snap.step)));
        if (snap.waterMask[ix][iz] && snap.waterDepth[ix][iz] > 2) return Double.POSITIVE_INFINITY;

        int nextH = snap.groundY[ix][iz];
        int dh = Math.abs(nextH - curH);
        double base = existingRoad ? 0.35 : 1.0;
        double slopePenalty = dh == 0 ? 0.0 : (dh == 1 ? 6.0 : (dh == 2 ? 36.0 : 200.0 * dh));
        double waterPenalty = snap.waterMask[ix][iz] ? 12.0 : 0.0;
        return base + slopePenalty + waterPenalty;
    }

    private static double heuristic(int x, int z, int gx, int gz) {
        return (Math.abs(gx - x) + Math.abs(gz - z)) * 0.5;
    }

    private static boolean isBlocked(List<int[]> boxes, int x, int z) {
        for (int[] b : boxes) {
            if (isInsideBox(b, x, z, 1)) return true;
        }
        return false;
    }

    private static boolean segmentHitsBox(List<int[]> boxes, int x0, int z0, int x1, int z1) {
        int steps = Math.max(Math.abs(x1 - x0), Math.abs(z1 - z0));
        for (int s = 1; s < steps; s++) {
            int x = Math.round(x0 + (x1 - x0) * (float) s / steps);
            int z = Math.round(z0 + (z1 - z0) * (float) s / steps);
            for (int[] b : boxes) {
                if (isInsideBox(b, x, z, 0)) return true;
            }
        }
        return false;
    }

    private static int[] findNearestFreeGrid(List<int[]> boxes, int x, int z) {
        for (int r = GRID_STEP; r <= 10; r += GRID_STEP) {
            for (int dx = -r; dx <= r; dx += GRID_STEP) {
                for (int dz = -r; dz <= r; dz += GRID_STEP) {
                    if (Math.abs(dx) != r && Math.abs(dz) != r) continue;
                    int cx = x + dx, cz = z + dz;
                    if (!isBlocked(boxes, cx, cz)) return new int[]{cx, cz};
                }
            }
        }
        return new int[]{x, z};
    }

    private static List<int[]> simplifyCollinear(List<int[]> pts) {
        if (pts.size() <= 2) return pts;
        List<int[]> out = new ArrayList<>(pts.size());
        out.add(pts.get(0));
        for (int i = 1; i + 1 < pts.size(); i++) {
            int[] prev = out.get(out.size() - 1);
            int[] cur = pts.get(i);
            int[] next = pts.get(i + 1);
            int dx1 = Integer.compare(cur[0] - prev[0], 0);
            int dz1 = Integer.compare(cur[1] - prev[1], 0);
            int dx2 = Integer.compare(next[0] - cur[0], 0);
            int dz2 = Integer.compare(next[1] - cur[1], 0);
            if (dx1 != dx2 || dz1 != dz2) {
                out.add(cur);
            }
        }
        out.add(pts.get(pts.size() - 1));
        return out;
    }

    private static int snapToGrid(int v) {
        return Math.floorDiv(v + 1, GRID_STEP) * GRID_STEP;
    }

    private static long pack(int x, int z) {
        return (((long) x) << 32) | (z & 0xFFFFFFFFL);
    }

    private static int unpackX(long k) {
        return (int) (k >> 32);
    }

    private static int unpackZ(long k) {
        return (int) k;
    }
}
