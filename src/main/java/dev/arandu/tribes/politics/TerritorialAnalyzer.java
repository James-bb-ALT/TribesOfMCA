package dev.arandu.tribes.politics;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Pre-construction territorial snapshot and multi-criteria candidate evaluator.
 * Samples ground elevation, water mask, slope, curvature, and BFS-connected navigable water
 * BEFORE any physical modification so newly placed foundations never skew later lots.
 */
public final class TerritorialAnalyzer {
    public static final class TerrainSnapshot {
        public final int originX;
        public final int originZ;
        public final int step;
        public final int cols;
        public final int rows;
        public final int seaLevel;
        public final int[][] groundY;
        public final boolean[][] waterMask;
        public final int[][] waterDepth;
        public final int[][] slope;
        public final boolean[][] navigableWater;

        public TerrainSnapshot(int originX, int originZ, int step, int cols, int rows, int seaLevel,
                               int[][] groundY, boolean[][] waterMask, int[][] waterDepth) {
            this.originX = originX;
            this.originZ = originZ;
            this.step = step;
            this.cols = cols;
            this.rows = rows;
            this.seaLevel = seaLevel;
            this.groundY = groundY;
            this.waterMask = waterMask;
            this.waterDepth = waterDepth;
            this.slope = new int[cols][rows];
            this.navigableWater = new boolean[cols][rows];
            computeSlope();
            computeNavigableWater();
        }

        private void computeSlope() {
            for (int ix = 0; ix < cols; ix++) {
                for (int iz = 0; iz < rows; iz++) {
                    int h = groundY[ix][iz];
                    int maxD = 0;
                    for (int[] d : new int[][]{{1,0},{-1,0},{0,1},{0,-1}}) {
                        int nx = ix + d[0], nz = iz + d[1];
                        if (nx >= 0 && nx < cols && nz >= 0 && nz < rows) {
                            maxD = Math.max(maxD, Math.abs(h - groundY[nx][nz]));
                        }
                    }
                    slope[ix][iz] = maxD;
                }
            }
        }

        private void computeNavigableWater() {
            boolean[][] visited = new boolean[cols][rows];
            for (int ix = 0; ix < cols; ix++) {
                for (int iz = 0; iz < rows; iz++) {
                    if (visited[ix][iz] || !waterMask[ix][iz] || waterDepth[ix][iz] < 2) continue;
                    List<int[]> component = new ArrayList<>();
                    ArrayDeque<int[]> queue = new ArrayDeque<>();
                    queue.add(new int[]{ix, iz});
                    visited[ix][iz] = true;
                    boolean touchesEdgeOrDeep = false;
                    while (!queue.isEmpty()) {
                        int[] cur = queue.poll();
                        component.add(cur);
                        int cx = cur[0], cz = cur[1];
                        if (cx == 0 || cz == 0 || cx == cols - 1 || cz == rows - 1 || waterDepth[cx][cz] >= 4) {
                            touchesEdgeOrDeep = true;
                        }
                        for (int[] d : new int[][]{{1,0},{-1,0},{0,1},{0,-1}}) {
                            int nx = cx + d[0], nz = cz + d[1];
                            if (nx >= 0 && nx < cols && nz >= 0 && nz < rows && !visited[nx][nz]
                                && waterMask[nx][nz] && waterDepth[nx][nz] >= 2) {
                                visited[nx][nz] = true;
                                queue.add(new int[]{nx, nz});
                            }
                        }
                    }
                    if (touchesEdgeOrDeep && component.size() >= 6) {
                        for (int[] cell : component) {
                            navigableWater[cell[0]][cell[1]] = true;
                        }
                    }
                }
            }
        }

        public int sampleGround(int worldX, int worldZ) {
            int ix = Math.max(0, Math.min(cols - 1, Math.round((worldX - originX) / (float) step)));
            int iz = Math.max(0, Math.min(rows - 1, Math.round((worldZ - originZ) / (float) step)));
            return groundY[ix][iz];
        }

        public boolean isNavigableWater(int worldX, int worldZ) {
            int ix = Math.max(0, Math.min(cols - 1, Math.round((worldX - originX) / (float) step)));
            int iz = Math.max(0, Math.min(rows - 1, Math.round((worldZ - originZ) / (float) step)));
            return navigableWater[ix][iz];
        }

        public boolean isWater(int worldX, int worldZ) {
            int ix = Math.max(0, Math.min(cols - 1, Math.round((worldX - originX) / (float) step)));
            int iz = Math.max(0, Math.min(rows - 1, Math.round((worldZ - originZ) / (float) step)));
            return waterMask[ix][iz];
        }

        public int countNavigableCells() {
            int count = 0;
            for (int ix = 0; ix < cols; ix++) {
                for (int iz = 0; iz < rows; iz++) {
                    if (navigableWater[ix][iz]) count++;
                }
            }
            return count;
        }
    }

    public record CandidateEvaluation(
        int targetFloorY,
        int minGroundY,
        int maxGroundY,
        int medianGroundY,
        double avgSlope,
        int maxSlope,
        int cutVolume,
        int fillVolume,
        int maxExposedFoundation,
        int maxCut,
        int entranceDeltaY,
        int waterCellsInFootprint,
        boolean bordersNavigableWater,
        double placementCost
    ) {}

    private TerritorialAnalyzer() {}

    public static CandidateEvaluation evaluateCandidate(TerrainSnapshot snap, int leftX, int frontZ,
                                                        int width, int depth, ArchitecturalCategory category,
                                                        int roadAnchorY) {
        int step = Math.max(2, Math.min(4, Math.min(width, depth) / 4));
        List<Integer> heights = new ArrayList<>();
        int waterCount = 0;
        int slopeSum = 0;
        int maxSlope = 0;
        boolean bordersNavigable = false;

        for (int dx = 0; dx < width; dx += step) {
            for (int dz = 0; dz < depth; dz += step) {
                int wx = leftX + dx;
                int wz = frontZ + dz;
                int h = snap.sampleGround(wx, wz);
                heights.add(h);
                if (snap.isWater(wx, wz)) waterCount++;
                int ix = Math.max(0, Math.min(snap.cols - 1, Math.round((wx - snap.originX) / (float) snap.step)));
                int iz = Math.max(0, Math.min(snap.rows - 1, Math.round((wz - snap.originZ) / (float) snap.step)));
                int sl = snap.slope[ix][iz];
                slopeSum += sl;
                if (sl > maxSlope) maxSlope = sl;
            }
        }

        // Check perimeter for navigable water (relevant for docks/ports)
        for (int dx = -4; dx <= width + 4; dx += 4) {
            if (snap.isNavigableWater(leftX + dx, frontZ - 4) || snap.isNavigableWater(leftX + dx, frontZ + depth + 4)) {
                bordersNavigable = true;
                break;
            }
        }
        if (!bordersNavigable) {
            for (int dz = -4; dz <= depth + 4; dz += 4) {
                if (snap.isNavigableWater(leftX - 4, frontZ + dz) || snap.isNavigableWater(leftX + width + 4, frontZ + dz)) {
                    bordersNavigable = true;
                    break;
                }
            }
        }

        int[] sorted = heights.stream().mapToInt(Integer::intValue).sorted().toArray();
        int minY = sorted[0];
        int maxY = sorted[sorted.length - 1];
        int medianY = sorted[sorted.length / 2];
        double avgSlope = heights.isEmpty() ? 0.0 : (double) slopeSum / heights.size();

        int searchLow = Math.max(minY, medianY - 4);
        int searchHigh = Math.min(maxY, medianY + 4);
        int bestTargetY = medianY + 1;
        int bestCut = 0, bestFill = 0, bestMaxCut = 0, bestMaxFill = 0;
        double bestCost = Double.MAX_VALUE;

        for (int ty = searchLow; ty <= searchHigh; ty++) {
            int cut = 0, fill = 0;
            for (int h : sorted) {
                if (h > ty) cut += (h - ty);
                else if (h < ty) fill += (ty - h);
            }
            int mCut = Math.max(0, maxY - ty);
            int mFill = Math.max(0, ty - minY);
            int accessDelta = roadAnchorY == Integer.MIN_VALUE ? 0 : Math.abs(ty - roadAnchorY);
            double cost = cut * 2.0 + fill * 3.0 + mFill * 6.0 + accessDelta * 4.0 + avgSlope * 2.5;
            if (mFill > category.maxExposedFoundation()) cost += (mFill - category.maxExposedFoundation()) * 40.0;
            if (mCut > category.maxCut()) cost += (mCut - category.maxCut()) * 30.0;
            if (cost < bestCost) {
                bestCost = cost;
                bestTargetY = ty;
                bestCut = cut;
                bestFill = fill;
                bestMaxCut = mCut;
                bestMaxFill = mFill;
            }
        }

        int entranceDelta = roadAnchorY == Integer.MIN_VALUE ? 0 : Math.abs(bestTargetY - roadAnchorY);
        double waterPenalty = category.waterAllowed() ? 0.0 : waterCount * 50.0;
        return new CandidateEvaluation(
            bestTargetY,
            minY,
            maxY,
            medianY,
            avgSlope,
            maxSlope,
            bestCut,
            bestFill,
            bestMaxFill,
            bestMaxCut,
            entranceDelta,
            waterCount,
            bordersNavigable,
            bestCost + waterPenalty
        );
    }

    /**
     * Groups nearby lots with compatible altitudes onto a shared terrace targetY when doing so
     * keeps every member within its foundation and cut/fill limits.
     */
    public static int sharedTerraceElevation(List<CandidateEvaluation> neighbors, ArchitecturalCategory category) {
        if (neighbors == null || neighbors.isEmpty()) return 64;
        int[] ys = neighbors.stream().mapToInt(CandidateEvaluation::targetFloorY).sorted().toArray();
        int median = ys[ys.length / 2];
        for (CandidateEvaluation c : neighbors) {
            if (Math.max(0, median - c.minGroundY()) > category.maxExposedFoundation()) {
                return neighbors.get(0).targetFloorY();
            }
            if (Math.max(0, c.maxGroundY() - median) > category.maxCut()) {
                return neighbors.get(0).targetFloorY();
            }
        }
        return median;
    }
}
