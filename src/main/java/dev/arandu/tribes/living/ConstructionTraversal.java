package dev.arandu.tribes.living;

import dev.arandu.tribes.living.SettlementEnums.TraversalStrategy;
import net.minecraft.core.BlockPos;

import java.util.*;

/**
 * Spatial construction traversal iterators inspired conceptually by Structurize & colony builders.
 * Produces deterministic, accessibility-friendly block sequences across HILBERT, LINEAR,
 * LAYER_BASED, and DEPENDENCY_BASED passes, plus spatial batching for multiple builders.
 */
public final class ConstructionTraversal {
    public record BlockStep(
        BlockPos worldPos,
        String expectedBlockId,
        int phaseRank,        // 0=foundation, 1=frame/walls/floors, 2=roof/overhang, 3=dependent non-solid/decor
        boolean needsSupport,
        boolean removeAction
    ) {}

    private ConstructionTraversal() {}

    /** Order blueprint placement steps using the requested spatial traversal strategy. */
    public static List<BlockStep> orderSteps(List<BlockStep> rawSteps, TraversalStrategy strategy) {
        if (rawSteps == null || rawSteps.isEmpty()) return List.of();
        List<BlockStep> list = new ArrayList<>(rawSteps);

        if (strategy == TraversalStrategy.DEPENDENCY_BASED) {
            // Solid support passes first, then dependent blocks (doors, torches, beds, slabs, stairs, plants)
            list.sort(Comparator
                .comparingInt((BlockStep s) -> s.needsSupport() ? 1 : 0)
                .thenComparingInt(BlockStep::phaseRank)
                .thenComparingInt(s -> s.worldPos().getY())
                .thenComparingInt(s -> hilbertKeyFor(s.worldPos(), list)));
            return List.copyOf(list);
        }

        if (strategy == TraversalStrategy.LINEAR) {
            list.sort(Comparator
                .comparingInt(BlockStep::phaseRank)
                .thenComparingInt(s -> s.worldPos().getY())
                .thenComparingInt(s -> s.worldPos().getX())
                .thenComparingInt(s -> s.worldPos().getZ()));
            return List.copyOf(list);
        }

        if (strategy == TraversalStrategy.HILBERT) {
            int minX = Integer.MAX_VALUE, minZ = Integer.MAX_VALUE;
            int maxX = Integer.MIN_VALUE, maxZ = Integer.MIN_VALUE;
            for (BlockStep s : list) {
                minX = Math.min(minX, s.worldPos().getX());
                minZ = Math.min(minZ, s.worldPos().getZ());
                maxX = Math.max(maxX, s.worldPos().getX());
                maxZ = Math.max(maxZ, s.worldPos().getZ());
            }
            int span = Math.max(1, Math.max(maxX - minX + 1, maxZ - minZ + 1));
            int n = nextPowerOfTwo(Math.max(2, span));
            final int ox = minX, oz = minZ;
            list.sort(Comparator
                .comparingInt((BlockStep s) -> s.needsSupport() ? 1 : 0)
                .thenComparingInt(s -> s.worldPos().getY())
                .thenComparingInt(s -> xy2dHilbert(n, s.worldPos().getX() - ox, s.worldPos().getZ() - oz)));
            return List.copyOf(list);
        }

        // Default LAYER_BASED: strictly bottom-up by Y layer, solids before attached fixtures
        list.sort(Comparator
            .comparingInt((BlockStep s) -> s.worldPos().getY())
            .thenComparingInt(s -> s.needsSupport() ? 1 : 0)
            .thenComparingInt(s -> s.worldPos().getX())
            .thenComparingInt(s -> s.worldPos().getZ()));
        return List.copyOf(list);
    }

    /** Partition ordered work into nearby contiguous batches across N concurrent builders. */
    public static List<List<BlockStep>> partitionBatches(List<BlockStep> ordered, int workerCount, int batchSize) {
        if (ordered == null || ordered.isEmpty()) return List.of();
        int groups = Math.max(1, workerCount);
        int size = Math.max(1, batchSize);
        List<List<BlockStep>> out = new ArrayList<>();
        for (int i = 0; i < ordered.size(); i += size) {
            out.add(ordered.subList(i, Math.min(ordered.size(), i + size)));
        }
        while (out.size() > groups * 4 && out.size() >= 2) {
            // Keep coarse bounded batch count while preserving local spatial order
            List<List<BlockStep>> merged = new ArrayList<>();
            for (int i = 0; i < out.size(); i += 2) {
                if (i + 1 < out.size()) {
                    List<BlockStep> m = new ArrayList<>(out.get(i));
                    m.addAll(out.get(i + 1));
                    merged.add(m);
                } else {
                    merged.add(out.get(i));
                }
            }
            out = merged;
        }
        return out;
    }

    /**
     * Standard bit-rotation 2D Hilbert curve distance `xy2d` over an n x n grid (n power of 2).
     * Guarantees consecutive steps stay spatially adjacent, avoiding ping-pong builder travel.
     */
    public static int xy2dHilbert(int n, int x, int y) {
        int rx, ry, s, d = 0;
        int cx = Math.max(0, Math.min(n - 1, x));
        int cy = Math.max(0, Math.min(n - 1, y));
        for (s = n / 2; s > 0; s /= 2) {
            rx = (cx & s) > 0 ? 1 : 0;
            ry = (cy & s) > 0 ? 1 : 0;
            d += s * s * ((3 * rx) ^ ry);
            if (ry == 0) {
                if (rx == 1) {
                    cx = n - 1 - cx;
                    cy = n - 1 - cy;
                }
                int tmp = cx;
                cx = cy;
                cy = tmp;
            }
        }
        return d;
    }

    private static int hilbertKeyFor(BlockPos pos, List<BlockStep> all) {
        int minX = pos.getX(), minZ = pos.getZ();
        for (BlockStep s : all) {
            minX = Math.min(minX, s.worldPos().getX());
            minZ = Math.min(minZ, s.worldPos().getZ());
        }
        return xy2dHilbert(64, Math.min(63, pos.getX() - minX), Math.min(63, pos.getZ() - minZ));
    }

    private static int nextPowerOfTwo(int v) {
        int p = 1;
        while (p < v && p < 1024) p <<= 1;
        return p;
    }

    public static boolean isSupportDependentBlockId(String blockId) {
        if (blockId == null) return false;
        return blockId.contains("torch") || blockId.contains("lantern") || blockId.contains("door")
            || blockId.contains("bed") || blockId.contains("carpet") || blockId.contains("ladder")
            || blockId.contains("banner") || blockId.contains("sign") || blockId.contains("sapling")
            || blockId.contains("crop") || blockId.contains("wheat") || blockId.contains("maize")
            || blockId.contains("pot") || blockId.contains("rail");
    }
}
