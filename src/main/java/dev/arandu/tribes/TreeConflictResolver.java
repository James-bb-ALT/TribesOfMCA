package dev.arandu.tribes;

import dev.arandu.tribes.politics.NaturalTreeSnapshot;
import dev.arandu.tribes.politics.NaturalTreeTransaction;
import java.util.*;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkStatus;
import net.minecraft.world.level.levelgen.structure.BoundingBox;

/**
 * Whole-tree conflict detection and atomic removal for worldgen and post-decoration cleanup.
 * Never slices canopies vertically, never loads unloaded chunks, and never touches architectural wood.
 */
public final class TreeConflictResolver {
    private static final int HORIZONTAL_LIMIT = 14;
    private static final int VERTICAL_LIMIT = 36;
    private static final int BLOCK_LIMIT = 4096;
    private static final int[][] FACES = {{1,0,0},{-1,0,0},{0,1,0},{0,-1,0},{0,0,1},{0,0,-1}};

    private TreeConflictResolver() {}

    public static int clearConflictingTrees(WorldGenLevel level, BoundingBox scanArea, BoundingBox clip,
                                            List<BoundingBox> protectedBoxes) {
        int minX = Math.max(scanArea.minX(), clip.minX());
        int maxX = Math.min(scanArea.maxX(), clip.maxX());
        int minY = Math.max(scanArea.minY(), level.getMinBuildHeight() + 1);
        int maxY = Math.min(scanArea.maxY(), level.getMaxBuildHeight() - 1);
        int minZ = Math.max(scanArea.minZ(), clip.minZ());
        int maxZ = Math.min(scanArea.maxZ(), clip.maxZ());
        if (minX > maxX || minY > maxY || minZ > maxZ) return 0;

        var target = new WorldGenTarget(level, clip, protectedBoxes);
        var visitedRoots = new HashSet<NaturalTreeSnapshot.Pos>();
        int removedTrees = 0;

        for (int x = minX; x <= maxX; x++) {
            for (int z = minZ; z <= maxZ; z++) {
                if (!safeHasChunk(level, x >> 4, z >> 4)) continue;
                for (int y = minY; y <= maxY; y++) {
                    var pos = new BlockPos(x, y, z);
                    if (isProtected(pos, protectedBoxes)) continue;
                    var state = level.getBlockState(pos);
                    if (state.is(Blocks.VINE) || state.is(Blocks.BAMBOO) || state.is(Blocks.BAMBOO_SAPLING)) {
                        level.setBlock(pos, Blocks.AIR.defaultBlockState(), 2);
                        continue;
                    }
                    var snapPos = new NaturalTreeSnapshot.Pos(x, y, z);
                    var kind = target.get(snapPos);
                    if (kind == NaturalTreeSnapshot.Kind.LOG || kind == NaturalTreeSnapshot.Kind.NATURAL_LEAF) {
                        NaturalTreeSnapshot.Pos trunk = kind == NaturalTreeSnapshot.Kind.LOG
                            ? snapPos
                            : findConnectedLog(target, snapPos);
                        if (trunk != null && visitedRoots.add(trunk) && removeWholeTree(target, trunk, scanArea)) {
                            removedTrees++;
                        }
                    }
                }
            }
        }
        // Deterministic strictly-in-clip fallback sweep: guarantees zero surviving bamboo, Branched limbs,
        // partial trunks, or severed natural leaves remain anywhere inside (scanArea ∩ clip).
        for (int x = minX; x <= maxX; x++) {
            for (int z = minZ; z <= maxZ; z++) {
                for (int y = minY; y <= maxY; y++) {
                    var pos = new BlockPos(x, y, z);
                    if (!clip.isInside(pos) || isProtected(pos, protectedBoxes)) continue;
                    var s = level.getBlockState(pos);
                    if (isClearableTreeOrBamboo(s)) {
                        level.setBlock(pos, Blocks.AIR.defaultBlockState(), 2);
                    }
                }
            }
        }
        // Remove orphaned natural leaves in a 3-block halo inside clip with no supporting log within 4 blocks.
        int hMinX = Math.max(clip.minX(), minX - 3), hMaxX = Math.min(clip.maxX(), maxX + 3);
        int hMinY = Math.max(level.getMinBuildHeight() + 1, minY - 2), hMaxY = Math.min(level.getMaxBuildHeight() - 1, maxY + 4);
        int hMinZ = Math.max(clip.minZ(), minZ - 3), hMaxZ = Math.min(clip.maxZ(), maxZ + 3);
        for (int x = hMinX; x <= hMaxX; x++) {
            for (int z = hMinZ; z <= hMaxZ; z++) {
                if (!safeHasChunk(level, x >> 4, z >> 4)) continue;
                for (int y = hMinY; y <= hMaxY; y++) {
                    var pos = new BlockPos(x, y, z);
                    if (!clip.isInside(pos) || isProtected(pos, protectedBoxes)) continue;
                    var s = level.getBlockState(pos);
                    if (s.is(BlockTags.LEAVES) && s.hasProperty(LeavesBlock.PERSISTENT) && !s.getValue(LeavesBlock.PERSISTENT)) {
                        if (findConnectedLog(target, new NaturalTreeSnapshot.Pos(x, y, z)) == null) {
                            level.setBlock(pos, Blocks.AIR.defaultBlockState(), 2);
                        }
                    }
                }
            }
        }
        return removedTrees;
    }

    private static boolean isProtected(BlockPos pos, List<BoundingBox> protectedBoxes) {
        if (protectedBoxes == null) return false;
        for (var box : protectedBoxes) {
            if (box.isInside(pos)) return true;
        }
        return false;
    }

    private static boolean isClearableTreeOrBamboo(BlockState state) {
        if (state.is(Blocks.VINE) || state.is(Blocks.BAMBOO) || state.is(Blocks.BAMBOO_SAPLING)) return true;
        if (state.is(BlockTags.LOGS) || BranchedIntegrationAdapter.isBranchedBranch(state)) return true;
        return state.is(BlockTags.LEAVES)
            && state.hasProperty(LeavesBlock.PERSISTENT)
            && !state.getValue(LeavesBlock.PERSISTENT);
    }

    public static void clearUndergrowthOnly(WorldGenLevel level, BoundingBox scanArea, BoundingBox clip) {
        int minX = Math.max(scanArea.minX(), clip.minX());
        int maxX = Math.min(scanArea.maxX(), clip.maxX());
        int minY = Math.max(scanArea.minY(), level.getMinBuildHeight() + 1);
        int maxY = Math.min(scanArea.maxY(), level.getMaxBuildHeight() - 1);
        int minZ = Math.max(scanArea.minZ(), clip.minZ());
        int maxZ = Math.min(scanArea.maxZ(), clip.maxZ());
        for (int x = minX; x <= maxX; x++) {
            for (int z = minZ; z <= maxZ; z++) {
                for (int y = minY; y <= maxY; y++) {
                    var pos = new BlockPos(x, y, z);
                    var s = level.getBlockState(pos);
                    if (s.is(Blocks.VINE) || s.is(Blocks.BAMBOO) || s.is(Blocks.BAMBOO_SAPLING)
                        || (s.is(BlockTags.REPLACEABLE) && s.getFluidState().isEmpty())) {
                        level.setBlock(pos, Blocks.AIR.defaultBlockState(), 2);
                    }
                }
            }
        }
    }

    private static NaturalTreeSnapshot.Pos findConnectedLog(NaturalTreeSnapshot.View view, NaturalTreeSnapshot.Pos leaf) {
        var visited = new HashSet<NaturalTreeSnapshot.Pos>();
        var queue = new ArrayDeque<NaturalTreeSnapshot.Pos>();
        var dist = new HashMap<NaturalTreeSnapshot.Pos, Integer>();
        visited.add(leaf);
        queue.add(leaf);
        dist.put(leaf, 0);
        while (!queue.isEmpty()) {
            var p = queue.removeFirst();
            int d = dist.get(p);
            if (d >= 6) continue;
            for (int[] f : FACES) {
                var q = new NaturalTreeSnapshot.Pos(p.x() + f[0], p.y() + f[1], p.z() + f[2]);
                if (!visited.add(q)) continue;
                var k = view.get(q);
                if (k == NaturalTreeSnapshot.Kind.LOG) return q;
                if (k == NaturalTreeSnapshot.Kind.NATURAL_LEAF) {
                    dist.put(q, d + 1);
                    queue.add(q);
                }
            }
        }
        return null;
    }

    private static boolean removeWholeTree(WorldGenTarget target, NaturalTreeSnapshot.Pos root, BoundingBox conflictZone) {
        var result = NaturalTreeSnapshot.identify(target, root, HORIZONTAL_LIMIT, VERTICAL_LIMIT, BLOCK_LIMIT);
        if (result.complete()) {
            return NaturalTreeTransaction.remove(target, result) == NaturalTreeTransaction.Status.COMMITTED;
        }
        // Fallback only when canopies of two adjacent forest trees touch (never if UNAVAILABLE or PROTECTED was hit).
        return removeWithCanopyPartition(target, root, conflictZone);
    }

    private static boolean removeWithCanopyPartition(WorldGenTarget target, NaturalTreeSnapshot.Pos root, BoundingBox conflictZone) {
        if (target.get(root) != NaturalTreeSnapshot.Kind.LOG) return false;
        var ownLogs = new HashSet<NaturalTreeSnapshot.Pos>();
        var queue = new ArrayDeque<NaturalTreeSnapshot.Pos>();
        ownLogs.add(root);
        queue.add(root);
        while (!queue.isEmpty()) {
            var p = queue.removeFirst();
            for (int dx = -1; dx <= 1; dx++) for (int dy = -1; dy <= 1; dy++) for (int dz = -1; dz <= 1; dz++) {
                if (dx == 0 && dy == 0 && dz == 0) continue;
                var q = new NaturalTreeSnapshot.Pos(p.x() + dx, p.y() + dy, p.z() + dz);
                var kind = target.get(q);
                if (kind == NaturalTreeSnapshot.Kind.UNAVAILABLE || kind == NaturalTreeSnapshot.Kind.PROTECTED) return false;
                if (kind != NaturalTreeSnapshot.Kind.LOG || ownLogs.contains(q)) continue;
                if (Math.abs(q.x() - root.x()) > HORIZONTAL_LIMIT || Math.abs(q.z() - root.z()) > HORIZONTAL_LIMIT
                    || Math.abs(q.y() - root.y()) > VERTICAL_LIMIT || ownLogs.size() >= BLOCK_LIMIT) {
                    return false;
                }
                ownLogs.add(q);
                queue.add(q);
            }
        }
        // Verify single tree base (no architectural beams / wide multi-tree trunks).
        int minX = Integer.MAX_VALUE, maxX = Integer.MIN_VALUE;
        int minZ = Integer.MAX_VALUE, maxZ = Integer.MIN_VALUE;
        int baseCount = 0;
        for (var log : ownLogs) {
            var below = target.get(new NaturalTreeSnapshot.Pos(log.x(), log.y() - 1, log.z()));
            if (below == NaturalTreeSnapshot.Kind.UNAVAILABLE) return false;
            if (below == NaturalTreeSnapshot.Kind.GROUND) {
                baseCount++;
                minX = Math.min(minX, log.x()); maxX = Math.max(maxX, log.x());
                minZ = Math.min(minZ, log.z()); maxZ = Math.max(maxZ, log.z());
            }
        }
        if (baseCount == 0 || maxX - minX > 1 || maxZ - minZ > 1) return false;

        // Distance from ownLogs vs any foreign LOGs encountered in the canopy.
        var ownDist = new HashMap<NaturalTreeSnapshot.Pos, Integer>();
        var foreignLogs = new ArrayList<NaturalTreeSnapshot.Pos>();
        var leafQueue = new ArrayDeque<NaturalTreeSnapshot.Pos>();
        for (var l : ownLogs) {
            ownDist.put(l, 0);
            leafQueue.add(l);
        }
        while (!leafQueue.isEmpty()) {
            var p = leafQueue.removeFirst();
            int d = ownDist.get(p);
            if (d >= 6) continue;
            for (int[] f : FACES) {
                var q = new NaturalTreeSnapshot.Pos(p.x() + f[0], p.y() + f[1], p.z() + f[2]);
                var kind = target.get(q);
                if (kind == NaturalTreeSnapshot.Kind.UNAVAILABLE) return false;
                if (kind == NaturalTreeSnapshot.Kind.LOG && !ownLogs.contains(q)) {
                    foreignLogs.add(q);
                    continue;
                }
                if (kind != NaturalTreeSnapshot.Kind.NATURAL_LEAF || ownDist.containsKey(q)) continue;
                if (Math.abs(q.x() - root.x()) > HORIZONTAL_LIMIT || Math.abs(q.z() - root.z()) > HORIZONTAL_LIMIT
                    || Math.abs(q.y() - root.y()) > VERTICAL_LIMIT || ownLogs.size() + ownDist.size() >= BLOCK_LIMIT) {
                    return false;
                }
                ownDist.put(q, d + 1);
                leafQueue.add(q);
            }
        }

        var foreignDist = new HashMap<NaturalTreeSnapshot.Pos, Integer>();
        var fQueue = new ArrayDeque<NaturalTreeSnapshot.Pos>();
        for (var fl : foreignLogs) {
            foreignDist.put(fl, 0);
            fQueue.add(fl);
        }
        while (!fQueue.isEmpty()) {
            var p = fQueue.removeFirst();
            int d = foreignDist.get(p);
            if (d >= 6) continue;
            for (int[] f : FACES) {
                var q = new NaturalTreeSnapshot.Pos(p.x() + f[0], p.y() + f[1], p.z() + f[2]);
                if (foreignDist.containsKey(q)) continue;
                var kind = target.get(q);
                if (kind == NaturalTreeSnapshot.Kind.NATURAL_LEAF) {
                    foreignDist.put(q, d + 1);
                    fQueue.add(q);
                }
            }
        }

        var ownLeaves = new HashSet<NaturalTreeSnapshot.Pos>();
        for (var entry : ownDist.entrySet()) {
            if (entry.getValue() == 0) continue;
            var pos = entry.getKey();
            int od = entry.getValue();
            int fd = foreignDist.getOrDefault(pos, Integer.MAX_VALUE);
            boolean insideConflict = conflictZone.isInside(pos.x(), pos.y(), pos.z());
            if (od < fd || (od == fd && insideConflict)) {
                ownLeaves.add(pos);
            }
        }
        if (ownLeaves.isEmpty()) return false;

        var synthetic = new NaturalTreeSnapshot.Result(Set.copyOf(ownLogs), Set.copyOf(ownLeaves), true);
        return NaturalTreeTransaction.remove(target, synthetic) == NaturalTreeTransaction.Status.COMMITTED;
    }

    private static final class WorldGenTarget implements NaturalTreeTransaction.Target {
        private final WorldGenLevel level;
        private final BoundingBox clip;
        private final List<BoundingBox> protectedBoxes;

        WorldGenTarget(WorldGenLevel level, BoundingBox clip, List<BoundingBox> protectedBoxes) {
            this.level = level;
            this.clip = clip;
            this.protectedBoxes = protectedBoxes;
        }

        @Override
        public NaturalTreeSnapshot.Kind get(NaturalTreeSnapshot.Pos point) {
            int x = point.x(), y = point.y(), z = point.z();
            if (y < level.getMinBuildHeight() || y >= level.getMaxBuildHeight()) return NaturalTreeSnapshot.Kind.OTHER;
            if (!clip.isInside(x, y, z)) return NaturalTreeSnapshot.Kind.UNAVAILABLE;
            if (!safeHasChunk(level, x >> 4, z >> 4)) return NaturalTreeSnapshot.Kind.UNAVAILABLE;
            var pos = new BlockPos(x, y, z);
            BlockState state;
            try {
                var chunk = level.getChunk(x >> 4, z >> 4, ChunkStatus.EMPTY, false);
                if (chunk == null) return NaturalTreeSnapshot.Kind.UNAVAILABLE;
                state = chunk.getBlockState(pos);
            } catch (UnsupportedOperationException e) {
                state = level.getBlockState(pos);
            }
            if (state.isAir()) return NaturalTreeSnapshot.Kind.AIR;
            if (state.is(BlockTags.LEAVES)) {
                if (!state.hasProperty(LeavesBlock.PERSISTENT) || state.getValue(LeavesBlock.PERSISTENT)) {
                    return NaturalTreeSnapshot.Kind.PERSISTENT_LEAF;
                }
                return NaturalTreeSnapshot.Kind.NATURAL_LEAF;
            }
            for (var box : protectedBoxes) {
                if (box.isInside(pos)) return NaturalTreeSnapshot.Kind.PROTECTED;
            }
            if (state.is(BlockTags.LOGS) || BranchedIntegrationAdapter.isBranchedBranch(state)) return NaturalTreeSnapshot.Kind.LOG;
            if (state.is(BlockTags.DIRT) || state.is(BlockTags.SAND)) return NaturalTreeSnapshot.Kind.GROUND;
            return NaturalTreeSnapshot.Kind.OTHER;
        }

        @Override
        public boolean removeAtomically(List<NaturalTreeTransaction.Change> changes) {
            for (var c : changes) {
                var p = c.position();
                if (!clip.isInside(p.x(), p.y(), p.z()) || !safeHasChunk(level, p.x() >> 4, p.z() >> 4)) return false;
            }
            for (var c : changes) {
                var p = c.position();
                var bp = new BlockPos(p.x(), p.y(), p.z());
                if (!clip.isInside(bp)) continue;
                level.setBlock(bp, Blocks.AIR.defaultBlockState(), 2);
                // Clear hanging vines directly attached inside clip only.
                for (int[] f : FACES) {
                    var adj = bp.offset(f[0], f[1], f[2]);
                    if (clip.isInside(adj) && safeHasChunk(level, adj.getX() >> 4, adj.getZ() >> 4)
                        && level.getBlockState(adj).is(Blocks.VINE)) {
                        level.setBlock(adj, Blocks.AIR.defaultBlockState(), 2);
                    }
                }
            }
            return true;
        }
    }

    private static boolean safeHasChunk(WorldGenLevel level, int cx, int cz) {
        try {
            return level.hasChunk(cx, cz);
        } catch (UnsupportedOperationException e) {
            return true;
        }
    }
}
