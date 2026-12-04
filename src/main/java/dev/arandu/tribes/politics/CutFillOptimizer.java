package dev.arandu.tribes.politics;

import java.util.Arrays;

/** Pure-Java 2D cut-and-fill elevation planner for adaptive village lot placement. */
public final class CutFillOptimizer {
    public record Plan(int targetY, int cutVolume, int fillVolume, int maxCut, int maxFill, int cost, boolean withinBudget) {}

    private CutFillOptimizer() {}

    public static Plan optimize(int[][] heights, int cutWeight, int fillWeight, int maxCutBudget, int maxFillBudget) {
        int count = 0;
        int minH = Integer.MAX_VALUE;
        int maxH = Integer.MIN_VALUE;
        for (int[] row : heights) {
            for (int h : row) {
                if (h == Integer.MIN_VALUE) continue;
                count++;
                if (h < minH) minH = h;
                if (h > maxH) maxH = h;
            }
        }
        if (count == 0) {
            return new Plan(64, 0, 0, 0, 0, 0, false);
        }

        Plan bestWithin = null;
        Plan bestFallback = null;
        for (int y = minH; y <= maxH; y++) {
            int cut = 0;
            int fill = 0;
            for (int[] row : heights) {
                for (int h : row) {
                    if (h == Integer.MIN_VALUE) continue;
                    if (h > y) cut += (h - y);
                    else if (h < y) fill += (y - h);
                }
            }
            int mCut = Math.max(0, maxH - y);
            int mFill = Math.max(0, y - minH);
            boolean ok = mCut <= maxCutBudget && mFill <= maxFillBudget;
            int cost = cutWeight * cut + fillWeight * fill + Math.abs(mCut - mFill);
            Plan candidate = new Plan(y, cut, fill, mCut, mFill, cost, ok);
            if (ok && (bestWithin == null || candidate.cost() < bestWithin.cost())) {
                bestWithin = candidate;
            }
            if (bestFallback == null || candidate.cost() < bestFallback.cost()) {
                bestFallback = candidate;
            }
        }
        return bestWithin != null ? bestWithin : bestFallback;
    }

    public static int median(int[][] heights) {
        int n = 0;
        for (int[] row : heights) {
            for (int h : row) if (h != Integer.MIN_VALUE) n++;
        }
        if (n == 0) return 64;
        int[] flat = new int[n];
        int i = 0;
        for (int[] row : heights) {
            for (int h : row) if (h != Integer.MIN_VALUE) flat[i++] = h;
        }
        Arrays.sort(flat);
        return flat[n / 2];
    }
}
