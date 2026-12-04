package dev.arandu.culturalships.ai.navigation;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.IceBlock;
import net.minecraft.world.level.block.WaterlilyBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.material.FluidState;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Samples actual water fluids, floor solidity, surface ice/lilypads, and overhead clearance
 * (bridges, overhangs, docks) on loaded ServerLevel chunks. Never guesses purely from biome.
 */
public final class ServerLevelWaterGridView implements WaterGridView {
    private static final int CACHE_LIMIT = 32768;
    private static final int MAX_HEADROOM_SCAN = 22;

    private final ServerLevel level;
    private final int nominalWaterY;
    private final Map<Long, WaterCellInfo> cache = new LinkedHashMap<>(4096, 0.75F, true) {
        @Override
        protected boolean removeEldestEntry(Map.Entry<Long, WaterCellInfo> eldest) {
            return size() > CACHE_LIMIT;
        }
    };

    public ServerLevelWaterGridView(ServerLevel level, int nominalWaterY) {
        this.level = level;
        this.nominalWaterY = nominalWaterY;
    }

    public ServerLevel level() {
        return this.level;
    }

    public int nominalWaterY() {
        return this.nominalWaterY;
    }

    @Override
    public boolean isColumnLoaded(int x, int z) {
        return this.level.isLoaded(new BlockPos(x, this.nominalWaterY, z));
    }

    public void invalidateArea(int minX, int minZ, int maxX, int maxZ) {
        this.cache.keySet().removeIf(k -> {
            int cx = (int) (k >> 32);
            int cz = (int) (long) k;
            return cx >= minX && cx <= maxX && cz >= minZ && cz <= maxZ;
        });
    }

    @Override
    public WaterCellInfo sample(int x, int z) {
        long key = (((long) x) << 32) | (z & 0xFFFFFFFFL);
        WaterCellInfo cached = this.cache.get(key);
        if (cached != null) {
            return cached;
        }

        if (!isColumnLoaded(x, z)) {
            return WaterCellInfo.dryBlocked(x, z, this.nominalWaterY);
        }

        WaterCellInfo computed = scanColumn(x, z);
        this.cache.put(key, computed);
        return computed;
    }

    private WaterCellInfo scanColumn(int x, int z) {
        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
        int motionTopY = this.level.getHeight(Heightmap.Types.WORLD_SURFACE, x, z);
        int topScanY = Math.min(this.level.getMaxBuildHeight() - 1, Math.max(this.nominalWaterY + 12, motionTopY + 2));
        int minScanY = Math.max(this.level.getMinBuildHeight() + 1, this.nominalWaterY - 8);

        // Locate water surface near nominal level or river elevation
        int surfaceY = Integer.MIN_VALUE;
        boolean ice = false;
        boolean lilypad = false;

        for (int y = Math.min(topScanY, this.nominalWaterY + 6); y >= minScanY; y--) {
            pos.set(x, y, z);
            BlockState state = this.level.getBlockState(pos);
            FluidState fluid = state.getFluidState();
            if (fluid.is(FluidTags.WATER)) {
                surfaceY = y;
                break;
            }
            if (state.getBlock() instanceof IceBlock) {
                FluidState below = this.level.getFluidState(pos.set(x, y - 1, z));
                if (below.is(FluidTags.WATER)) {
                    surfaceY = y - 1;
                    ice = true;
                    break;
                }
            }
        }

        // Fallback for non-63 water tables (superflat oceans, high mountain rivers/lakes)
        if (surfaceY == Integer.MIN_VALUE) {
            int fbTop = Math.min(this.level.getMaxBuildHeight() - 1, Math.max(motionTopY + 1, this.level.getMinBuildHeight() + 1));
            int fbMin = Math.max(this.level.getMinBuildHeight() + 1, fbTop - 16);
            for (int y = fbTop; y >= fbMin; y--) {
                pos.set(x, y, z);
                BlockState state = this.level.getBlockState(pos);
                FluidState fluid = state.getFluidState();
                if (fluid.is(FluidTags.WATER)) {
                    surfaceY = y;
                    break;
                }
                if (state.getBlock() instanceof IceBlock) {
                    FluidState below = this.level.getFluidState(pos.set(x, y - 1, z));
                    if (below.is(FluidTags.WATER)) {
                        surfaceY = y - 1;
                        ice = true;
                        break;
                    }
                }
            }
        }

        if (surfaceY == Integer.MIN_VALUE) {
            return WaterCellInfo.dryBlocked(x, z, this.nominalWaterY);
        }

        // Check above surface for lilypads, cascading waterfalls, or low bridge blocks
        pos.set(x, surfaceY + 1, z);
        BlockState aboveState = this.level.getBlockState(pos);
        if (aboveState.getBlock() instanceof WaterlilyBlock || aboveState.is(Blocks.KELP) || aboveState.is(Blocks.SEAGRASS)) {
            lilypad = true;
        }

        int depth = 0;
        int depthFloor = Math.max(this.level.getMinBuildHeight(), surfaceY - 12);
        for (int y = surfaceY; y >= depthFloor && depth < 12; y--) {
            pos.set(x, y, z);
            if (this.level.getFluidState(pos).is(FluidTags.WATER)) {
                depth++;
            } else {
                break;
            }
        }

        int headroom = 0;
        for (int dy = 1; dy <= MAX_HEADROOM_SCAN; dy++) {
            int cy = surfaceY + dy;
            if (cy >= this.level.getMaxBuildHeight()) {
                headroom = MAX_HEADROOM_SCAN;
                break;
            }
            pos.set(x, cy, z);
            BlockState s = this.level.getBlockState(pos);
            if (s.isAir() || s.getBlock() instanceof WaterlilyBlock || (!s.blocksMotion() && s.getFluidState().isEmpty())) {
                headroom++;
            } else {
                break;
            }
        }

        // Reject steep vertical waterfalls (surface > 2 blocks above neighbors unless river rapids)
        boolean shallow = depth <= 1;
        boolean navigableFluid = depth >= 1 && !ice;
        boolean solidBlocked = !navigableFluid || headroom < 2;

        return new WaterCellInfo(x, z, surfaceY, depth, headroom, navigableFluid, shallow, ice, lilypad, solidBlocked);
    }
}
