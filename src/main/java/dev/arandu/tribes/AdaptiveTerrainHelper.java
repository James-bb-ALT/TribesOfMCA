package dev.arandu.tribes;

import dev.arandu.tribes.politics.ArchitecturalCategory;
import dev.arandu.tribes.politics.CutFillOptimizer;
import dev.arandu.tribes.politics.TerritorialAnalyzer;
import dev.arandu.tribes.politics.VillageRoadPlanner;
import java.util.List;
import java.util.Optional;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Half;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraftforge.registries.ForgeRegistries;

/**
 * Shared worldgen terrain sampler, pre-construction territorial snapshot builder,
 * and layered cut-and-fill / foundation / natural biome-fill helper.
 */
final class AdaptiveTerrainHelper {
    private AdaptiveTerrainHelper() {}

    static int dryGroundY(Structure.GenerationContext c, int x, int z) {
        int sea = c.chunkGenerator().getSeaLevel();
        int firstFreeY = c.chunkGenerator().getBaseHeight(x, z, Heightmap.Types.OCEAN_FLOOR_WG, c.heightAccessor(), c.randomState());
        int solidY = firstFreeY - 1;
        return solidY >= sea ? solidY : Integer.MIN_VALUE;
    }

    static int dryGroundYCached(Structure.GenerationContext c, int x, int z, java.util.Map<Long, Integer> cache) {
        if (cache == null) return dryGroundY(c, x, z);
        long key = (((long) x) << 32) | (z & 0xFFFFFFFFL);
        Integer hit = cache.get(key);
        if (hit != null) return hit;
        int val = dryGroundY(c, x, z);
        cache.put(key, val);
        return val;
    }

    static boolean passFastDrySlopeGate(Structure.GenerationContext c, int cx, int cz, int halfSpan,
                                        int maxRelief, java.util.Map<Long, Integer> cache) {
        int minY = Integer.MAX_VALUE;
        int maxY = Integer.MIN_VALUE;
        for (int[] d : new int[][]{{0, 0}, {halfSpan, 0}, {-halfSpan, 0}, {0, halfSpan}, {0, -halfSpan}}) {
            int g = dryGroundYCached(c, cx + d[0], cz + d[1], cache);
            if (g == Integer.MIN_VALUE) return false;
            minY = Math.min(minY, g);
            maxY = Math.max(maxY, g);
            if (maxY - minY > maxRelief) return false;
        }
        return true;
    }

    static TerritorialAnalyzer.TerrainSnapshot captureSnapshot(Structure.GenerationContext c, int centerX, int centerZ, int radius, int step) {
        int originX = centerX - radius;
        int originZ = centerZ - radius;
        int cols = (radius * 2) / step + 1;
        int rows = (radius * 2) / step + 1;
        int sea = c.chunkGenerator().getSeaLevel();
        int[][] groundY = new int[cols][rows];
        boolean[][] waterMask = new boolean[cols][rows];
        int[][] waterDepth = new int[cols][rows];

        for (int ix = 0; ix < cols; ix++) {
            int wx = originX + ix * step;
            for (int iz = 0; iz < rows; iz++) {
                int wz = originZ + iz * step;
                int firstFreeY = c.chunkGenerator().getBaseHeight(wx, wz, Heightmap.Types.OCEAN_FLOOR_WG, c.heightAccessor(), c.randomState());
                int solidY = firstFreeY - 1;
                groundY[ix][iz] = solidY;
                if (solidY < sea) {
                    waterMask[ix][iz] = true;
                    waterDepth[ix][iz] = sea - solidY;
                }
            }
        }
        return new TerritorialAnalyzer.TerrainSnapshot(originX, originZ, step, cols, rows, sea, groundY, waterMask, waterDepth);
    }

    /**
     * Validates that a fortified settlement core is free of bisecting river channels and major water bodies.
     * Rejects sites where >20% of the core is submerged or where opposite N/S or E/W ring sectors hit water.
     */
    static boolean isCoreSiteDryAndCoherent(Structure.GenerationContext c, int cx, int cz, int radius) {
        return isCoreSiteDryAndCoherent(c, cx, cz, radius, null);
    }

    static boolean isCoreSiteDryAndCoherent(Structure.GenerationContext c, int cx, int cz, int radius,
                                            java.util.Map<Long, Integer> cache) {
        int total = 0;
        int wet = 0;
        int step = 12;
        for (int dx = -radius; dx <= radius; dx += step) {
            for (int dz = -radius; dz <= radius; dz += step) {
                if (dx * dx + dz * dz > radius * radius) continue;
                total++;
                if (dryGroundYCached(c, cx + dx, cz + dz, cache) == Integer.MIN_VALUE) wet++;
            }
        }
        if (total == 0 || wet * 5 > total) return false;
        // Detect through-running channels along X or Z crossing the center corridor
        int wetNorth = 0, wetSouth = 0, wetEast = 0, wetWest = 0;
        for (int s = step; s <= radius; s += step) {
            if (dryGroundYCached(c, cx, cz - s, cache) == Integer.MIN_VALUE) wetNorth++;
            if (dryGroundYCached(c, cx, cz + s, cache) == Integer.MIN_VALUE) wetSouth++;
            if (dryGroundYCached(c, cx + s, cz, cache) == Integer.MIN_VALUE) wetEast++;
            if (dryGroundYCached(c, cx - s, cz, cache) == Integer.MIN_VALUE) wetWest++;
        }
        return !((wetNorth >= 2 && wetSouth >= 2) || (wetEast >= 2 && wetWest >= 2));
    }

    static Optional<CutFillOptimizer.Plan> planDryLot(Structure.GenerationContext c, int x0, int z0, int w, int d,
                                                      int maxCut, int maxFill) {
        return planDryLot(c, x0, z0, w, d, maxCut, maxFill, null);
    }

    static Optional<CutFillOptimizer.Plan> planDryLot(Structure.GenerationContext c, int x0, int z0, int w, int d,
                                                      int maxCut, int maxFill, java.util.Map<Long, Integer> cache) {
        int step = Math.max(2, Math.min(4, Math.min(w, d) / 4));
        int cols = Math.max(2, w / step + 1);
        int rows = Math.max(2, d / step + 1);
        int[][] heights = new int[cols][rows];
        int valid = 0;
        int total = cols * rows;
        for (int ix = 0; ix < cols; ix++) {
            int sx = x0 + Math.min(w - 1, ix * step);
            for (int iz = 0; iz < rows; iz++) {
                int sz = z0 + Math.min(d - 1, iz * step);
                int g = dryGroundYCached(c, sx, sz, cache);
                heights[ix][iz] = g;
                if (g != Integer.MIN_VALUE) valid++;
            }
        }
        if (valid * 2 < total) return Optional.empty();
        var plan = CutFillOptimizer.optimize(heights, 2, 3, maxCut, maxFill);
        return plan.withinBudget() ? Optional.of(plan) : Optional.empty();
    }

    static void prepareCutAndFill(WorldGenLevel level, BoundingBox clip, int minX, int maxX, int minZ, int maxZ,
                                  int floorY, Block fillBlock, int maxCut, int maxFill) {
        prepareCutAndFill(level, clip, minX, maxX, minZ, maxZ, floorY, fillBlock, maxCut, maxFill, false);
    }

    static void prepareCutAndFill(WorldGenLevel level, BoundingBox clip, int minX, int maxX, int minZ, int maxZ,
                                  int floorY, Block fillBlock, int maxCut, int maxFill, boolean allowWaterFill) {
        int cutLimit = Math.max(1, Math.min(maxCut, 8));
        int fillLimit = Math.max(1, Math.min(maxFill, 8));
        for (int x = minX; x <= maxX; x++) {
            for (int z = minZ; z <= maxZ; z++) {
                if (x < clip.minX() || x > clip.maxX() || z < clip.minZ() || z > clip.maxZ()) continue;
                for (int dy = 1; dy <= cutLimit; dy++) {
                    var p = new BlockPos(x, floorY + dy, z);
                    if (!clip.isInside(p)) continue;
                    var s = level.getBlockState(p);
                    if (s.is(BlockTags.DIRT) || s.is(BlockTags.SAND) || s.is(BlockTags.BASE_STONE_OVERWORLD)
                        || s.is(BlockTags.TERRACOTTA) || s.is(BlockTags.SNOW) || s.is(BlockTags.ICE)
                        || s.is(Blocks.GRAVEL) || s.is(Blocks.MUD)
                        || s.is(BlockTags.LOGS) || s.is(BlockTags.LEAVES) || s.is(BlockTags.REPLACEABLE)
                        || BranchedIntegrationAdapter.isBranchedBranch(s)) {
                        level.setBlock(p, Blocks.AIR.defaultBlockState(), 2);
                    }
                }
                for (int dy = 1; dy <= fillLimit; dy++) {
                    var p = new BlockPos(x, floorY - dy, z);
                    if (!clip.isInside(p)) break;
                    var s = level.getBlockState(p);
                    if (!allowWaterFill && !s.getFluidState().isEmpty()) {
                        // Preserve hydrology: never fill navigable water with dry-land pedestals
                        break;
                    }
                    if (s.isAir() || s.is(BlockTags.LEAVES) || s.is(BlockTags.REPLACEABLE)
                        || (allowWaterFill && !s.getFluidState().isEmpty())) {
                        BlockState chosen = dy <= 2 ? fillBlock.defaultBlockState() : Blocks.DIRT.defaultBlockState();
                        level.setBlock(p, chosen, 2);
                    } else {
                        break;
                    }
                }
            }
        }
    }

    /**
     * Layered foundation: places cultural masonry only for the top {@code structuralDepth} blocks
     * (bounded by {@link ArchitecturalCategory#maxExposedFoundation()}), then uses natural local
     * fill (dirt/stone) for any remaining gap up to {@code maxDepth}, preserving water channels.
     */
    static void fillLayeredFoundation(WorldGenLevel level, BoundingBox clip, int minX, int maxX, int minZ, int maxZ,
                                        int floorY, BlockState foundationMaterial, ArchitecturalCategory category) {
        int structuralDepth = category.maxExposedFoundation();
        int maxTotalDepth = Math.min(structuralDepth + 2, 10);
        boolean allowWater = category.waterAllowed();
        for (int x = minX; x <= maxX; x++) {
            for (int z = minZ; z <= maxZ; z++) {
                if (x < clip.minX() || x > clip.maxX() || z < clip.minZ() || z > clip.maxZ()) continue;
                var floorPos = new BlockPos(x, floorY, z);
                if (!clip.isInside(floorPos)) continue;
                var floorState = level.getBlockState(floorPos);
                if (floorState.isAir() || !floorState.getFluidState().isEmpty()) continue;
                for (int dy = 1; dy <= maxTotalDepth; dy++) {
                    var p = floorPos.below(dy);
                    if (!clip.isInside(p)) break;
                    var s = level.getBlockState(p);
                    if (!allowWater && !s.getFluidState().isEmpty()) break;
                    if (s.isAir() || s.is(BlockTags.LEAVES) || s.is(BlockTags.REPLACEABLE)
                        || (allowWater && !s.getFluidState().isEmpty())) {
                        BlockState layer = dy <= structuralDepth
                            ? foundationMaterial
                            : (dy <= structuralDepth + 1 ? Blocks.DIRT.defaultBlockState() : Blocks.STONE.defaultBlockState());
                        level.setBlock(p, layer, 2);
                    } else {
                        break;
                    }
                }
            }
        }
    }

    static void fillSolidFoundation(WorldGenLevel level, BoundingBox clip, int minX, int maxX, int minZ, int maxZ,
                                    int floorY, BlockState material, int maxDepth) {
        int capped = Math.min(maxDepth, 6);
        for (int x = minX; x <= maxX; x++) {
            for (int z = minZ; z <= maxZ; z++) {
                if (x < clip.minX() || x > clip.maxX() || z < clip.minZ() || z > clip.maxZ()) continue;
                var floorPos = new BlockPos(x, floorY, z);
                if (!clip.isInside(floorPos)) continue;
                var floorState = level.getBlockState(floorPos);
                if (floorState.isAir() || !floorState.getFluidState().isEmpty()) continue;
                for (int dy = 1; dy <= capped; dy++) {
                    var p = floorPos.below(dy);
                    if (!clip.isInside(p)) break;
                    var s = level.getBlockState(p);
                    if (s.isAir() || s.is(BlockTags.LEAVES) || s.is(BlockTags.REPLACEABLE)) {
                        level.setBlock(p, dy <= 3 ? material : Blocks.DIRT.defaultBlockState(), 2);
                    } else {
                        break;
                    }
                }
            }
        }
    }

    /**
     * Adds a tapered natural earth/stone retaining skirt around a dry-land footprint so sloped borders
     * never overhang open air, while strictly preserving water channels.
     */
    static void addNaturalRetainingSkirt(WorldGenLevel level, BoundingBox clip, int minX, int maxX, int minZ, int maxZ,
                                         int floorY, BlockState skirtBlock) {
        for (int x = minX - 2; x <= maxX + 2; x++) {
            for (int z = minZ - 2; z <= maxZ + 2; z++) {
                if (x >= minX && x <= maxX && z >= minZ && z <= maxZ) continue;
                int dist = Math.max(Math.max(0, minX - x), Math.max(0, x - maxX))
                    + Math.max(Math.max(0, minZ - z), Math.max(0, z - maxZ));
                if (dist > 2) continue;
                int skirtTop = floorY - dist;
                var topPos = new BlockPos(x, skirtTop, z);
                if (!clip.isInside(topPos)) continue;
                var topState = level.getBlockState(topPos);
                if (!topState.getFluidState().isEmpty()) continue;
                if (!topState.isAir() && !topState.is(BlockTags.LEAVES) && !topState.is(BlockTags.REPLACEABLE)) continue;
                for (int dy = 0; dy <= 5; dy++) {
                    var p = topPos.below(dy);
                    if (!clip.isInside(p)) break;
                    var s = level.getBlockState(p);
                    if (!s.getFluidState().isEmpty()) break;
                    if (s.isAir() || s.is(BlockTags.LEAVES) || s.is(BlockTags.REPLACEABLE)) {
                        level.setBlock(p, dy == 0 ? Blocks.GRASS_BLOCK.defaultBlockState() : (dy == 1 ? skirtBlock : Blocks.DIRT.defaultBlockState()), 2);
                    } else {
                        break;
                    }
                }
            }
        }
    }

    /**
     * Connects every route's exterior doorway start (strictly outside its source building) and any raised hub
     * approach using {@link #buildExteriorThresholdConnection}, never writing inside buildings or spamming flat stairs.
     */
    static void connectExteriorRouteStarts(WorldGenLevel level, ChunkGenerator generator, BoundingBox clip,
                                           List<int[]> routes, int routeStartIdx,
                                           List<BoundingBox> buildings, List<Integer> floorYs,
                                           BlockState stairBlock, BlockState supportBlock, BlockState pathBlock) {
        if (buildings.isEmpty()) return;
        List<int[]> boxInts = SettlementRoadHelper.toBoxList(buildings);
        for (var route : routes) {
            if (route.length < routeStartIdx + 4) continue;
            int sx = route[routeStartIdx];
            int sz = route[routeStartIdx + 1];
            int srcIdx = VillageRoadPlanner.nearestBoxIndex(boxInts, sx, sz, 3);
            if (srcIdx >= 0) {
                int[] sb = boxInts.get(srcIdx);
                var anchor = VillageRoadPlanner.exteriorAnchor(sb, sx, sz);
                int targetFloor = srcIdx < floorYs.size() ? floorYs.get(srcIdx) : buildings.get(srcIdx).minY() + 2;
                buildExteriorThresholdConnection(level, generator, clip, buildings,
                    anchor.x(), anchor.z(), anchor.outDx(), anchor.outDz(), targetFloor, stairBlock, supportBlock, pathBlock);
            }
            int gx = route[route.length - 2];
            int gz = route[route.length - 1];
            int dstIdx = VillageRoadPlanner.nearestBoxIndex(boxInts, gx, gz, 3);
            if (dstIdx >= 0 && dstIdx != srcIdx) {
                int[] db = boxInts.get(dstIdx);
                var anchor = VillageRoadPlanner.exteriorAnchor(db, gx, gz);
                int targetFloor = dstIdx < floorYs.size() ? floorYs.get(dstIdx) : buildings.get(dstIdx).minY() + 2;
                buildExteriorThresholdConnection(level, generator, clip, buildings,
                    anchor.x(), anchor.z(), anchor.outDx(), anchor.outDz(), targetFloor, stairBlock, supportBlock, pathBlock);
            }
        }
    }

    /**
     * Builds a strictly-exterior doorway threshold landing and optional stepped ramp (only when |diff| >= 2)
     * starting 1 block OUTSIDE {@code protectedBuildings} and advancing outward along {@code (outDx, outDz)}.
     * Never writes inside building footprints, never overwrites doors/waystones/masonry, and never creates
     * unnecessary stairs on flat or 1-block natural terrain.
     */
    static void buildExteriorThresholdConnection(WorldGenLevel level, ChunkGenerator generator, BoundingBox clip,
                                                 List<BoundingBox> protectedBuildings,
                                                 int exteriorX, int exteriorZ, int outDx, int outDz, int targetFloorY,
                                                 BlockState stairBlock, BlockState supportBlock, BlockState pathBlock) {
        if ((outDx == 0 && outDz == 0) || Math.abs(outDx) + Math.abs(outDz) != 1) return;
        int sideDx = outDz != 0 ? 1 : 0;
        int sideDz = outDx != 0 ? 1 : 0;
        int sampleDist = 3;
        int sampleX = exteriorX + outDx * sampleDist;
        int sampleZ = exteriorZ + outDz * sampleDist;
        int approachGround = naturalGroundY(level, generator, sampleX, sampleZ, targetFloorY);
        int diff = targetFloorY - approachGround;
        if (Math.abs(diff) > 8) return;

        int steps = Math.abs(diff) >= 2 ? Math.min(4, Math.abs(diff)) : 1;
        Direction dirTowardBuilding = directionFromDelta(-outDx, -outDz);
        Direction stairFacing = diff >= 2 ? dirTowardBuilding : dirTowardBuilding.getOpposite();

        for (int i = 0; i <= steps; i++) {
            int cx = exteriorX + outDx * i;
            int cz = exteriorZ + outDz * i;
            for (int side = -1; side <= 1; side++) {
                int px = cx + sideDx * side;
                int pz = cz + sideDz * side;
                if (isInsideAnyBuilding(px, pz, protectedBuildings)) continue;
                int y = i == 0
                    ? targetFloorY
                    : (Math.abs(diff) <= 1 ? naturalGroundY(level, generator, px, pz, targetFloorY)
                        : (diff > 0 ? targetFloorY - Math.min(diff, i) + 1 : targetFloorY + Math.min(-diff, i)));
                var pos = new BlockPos(px, y, pz);
                if (!clip.isInside(pos)) continue;
                var cur = level.getBlockState(pos);
                if (!cur.getFluidState().isEmpty() || isArchitecturalBlock(cur)) continue;

                boolean placeStair = Math.abs(diff) >= 2 && i >= 1 && i <= Math.abs(diff)
                    && stairBlock.hasProperty(StairBlock.FACING);
                if (placeStair) {
                    BlockState st = stairBlock.setValue(StairBlock.FACING, stairFacing);
                    if (st.hasProperty(StairBlock.HALF)) st = st.setValue(StairBlock.HALF, Half.BOTTOM);
                    level.setBlock(pos, st, 2);
                    supportBelow(level, clip, pos, supportBlock);
                } else if (i == 0 && (cur.isAir() || isNaturalSurface(cur))) {
                    level.setBlock(pos, pathBlock, 2);
                    supportBelow(level, clip, pos, supportBlock);
                }

                for (int clear = 1; clear <= 4; clear++) {
                    var above = new BlockPos(px, y + clear, pz);
                    if (!clip.isInside(above)) continue;
                    var aState = level.getBlockState(above);
                    if (isClearableObstacle(aState)) {
                        level.setBlock(above, Blocks.AIR.defaultBlockState(), 2);
                    }
                }
            }
        }
    }

    /** Paints one terrain-following road cell strictly outside buildings, placing plank bridges on shallow water. */
    static void paintCulturalRoadCell(WorldGenLevel level, BoundingBox clip, List<BoundingBox> protectedBuildings,
                                      int x, int z, BlockState surfaceBlock, BlockState bridgePlanks, BlockState roadSubFill) {
        if (x < clip.minX() || x > clip.maxX() || z < clip.minZ() || z > clip.maxZ()) return;
        if (isInsideAnyBuilding(x, z, protectedBuildings)) return;

        int top = level.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, x, z) - 1;
        for (int y = top; y > top - 20; y--) {
            var p = new BlockPos(x, y, z);
            if (!clip.isInside(p)) return;
            var state = level.getBlockState(p);
            if (!state.getFluidState().isEmpty()) {
                // CTOV pattern: span shallow 1-2 block water channels with flush timber planks.
                var b1 = level.getBlockState(p.below(1));
                var b2 = level.getBlockState(p.below(2));
                if (b1.getFluidState().isEmpty() || b2.getFluidState().isEmpty()) {
                    level.setBlock(p, bridgePlanks, 2);
                    clearHeadroomColumns(level, clip, x, y, z, protectedBuildings);
                }
                return;
            }
            if (state.is(BlockTags.LOGS) || state.is(BlockTags.LEAVES) || state.is(BlockTags.REPLACEABLE) || state.isAir()
                || BranchedIntegrationAdapter.isBranchedBranch(state)) {
                continue;
            }
            if (isArchitecturalBlock(state)) return;
            if (!state.canOcclude() || !isNaturalSurface(state)) return;

            level.setBlock(p, surfaceBlock, 2);
            var under = p.below();
            if (clip.isInside(under) && level.getBlockState(under).isAir()) {
                level.setBlock(under, roadSubFill, 2);
            }
            clearHeadroomColumns(level, clip, x, y, z, protectedBuildings);
            return;
        }
    }

    /** Post-decoration path headroom sweep invoked on chunk load across all 6 cultures. */
    static void finishPathVegetation(ServerLevel level, ChunkPos chunk, List<int[]> routes, int routeStartIdx,
                                     List<BoundingBox> buildings) {
        var chunkClip = new BoundingBox(chunk.getMinBlockX(), level.getMinBuildHeight(), chunk.getMinBlockZ(),
            chunk.getMaxBlockX(), level.getMaxBuildHeight() - 1, chunk.getMaxBlockZ());
        for (var route : routes) {
            for (int i = routeStartIdx; i + 3 < route.length; i += 2) {
                int dx = route[i + 2] - route[i], dz = route[i + 3] - route[i + 1];
                int steps = Math.max(Math.abs(dx), Math.abs(dz));
                for (int step = 0; step <= steps; step++) {
                    int x = route[i] + (steps == 0 ? 0 : Math.round(dx * (float) step / steps));
                    int z = route[i + 1] + (steps == 0 ? 0 : Math.round(dz * (float) step / steps));
                    for (int side = -1; side <= 1; side++) {
                        int px = x + (Math.abs(dz) >= Math.abs(dx) ? side : 0);
                        int pz = z + (Math.abs(dz) < Math.abs(dx) ? side : 0);
                        if ((px >> 4) != chunk.x || (pz >> 4) != chunk.z) continue;
                        if (isInsideAnyBuilding(px, pz, buildings)) continue;
                        int ground = level.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, px, pz) - 1;
                        var scan = new BoundingBox(px, ground + 1, pz, px, ground + 5, pz);
                        TreeConflictResolver.clearConflictingTrees(level, scan, chunkClip, buildings);
                        TreeConflictResolver.clearUndergrowthOnly(level, scan, chunkClip);
                    }
                }
            }
        }
    }

    static boolean isInsideAnyBuilding(int x, int z, List<BoundingBox> buildings) {
        for (var b : buildings) {
            if (x >= b.minX() && x <= b.maxX() && z >= b.minZ() && z <= b.maxZ()) return true;
        }
        return false;
    }

    static boolean isArchitecturalBlock(BlockState state) {
        if (state.is(BlockTags.DOORS) || state.is(BlockTags.FENCE_GATES) || state.is(BlockTags.FENCES)
            || state.is(BlockTags.WALLS) || state.is(BlockTags.SLABS) || state.is(BlockTags.STAIRS)
            || state.is(BlockTags.PLANKS) || state.is(BlockTags.BEDS) || state.is(BlockTags.STONE_BRICKS)
            || state.is(BlockTags.WOODEN_TRAPDOORS) || state.is(Blocks.CHEST) || state.is(Blocks.BARREL)
            || state.is(Blocks.CRAFTING_TABLE) || state.is(Blocks.LECTERN) || state.is(Blocks.CAMPFIRE)) {
            return true;
        }
        ResourceLocation key = ForgeRegistries.BLOCKS.getKey(state.getBlock());
        if (key == null) return false;
        String ns = key.getNamespace();
        return "tribesofmca".equals(ns) || "waystones".equals(ns) || "bountiful".equals(ns)
            || "farmersdelight".equals(ns) || "chefsdelight".equals(ns) || "friendsandfoes".equals(ns);
    }

    private static boolean isNaturalSurface(BlockState s) {
        return s.is(BlockTags.DIRT) || s.is(BlockTags.SAND) || s.is(Blocks.GRASS_BLOCK)
            || s.is(Blocks.GRAVEL) || s.is(Blocks.SNOW_BLOCK) || s.is(Blocks.MUD)
            || s.is(Blocks.COARSE_DIRT) || s.is(Blocks.DIRT_PATH) || s.is(Blocks.CLAY);
    }

    private static boolean isClearableObstacle(BlockState aState) {
        return aState.is(BlockTags.DIRT) || aState.is(BlockTags.SAND) || aState.is(BlockTags.BASE_STONE_OVERWORLD)
            || aState.is(BlockTags.LEAVES) || aState.is(BlockTags.LOGS) || aState.is(BlockTags.REPLACEABLE)
            || aState.is(Blocks.BAMBOO) || aState.is(Blocks.BAMBOO_SAPLING)
            || BranchedIntegrationAdapter.isBranchedBranch(aState);
    }

    private static void clearHeadroomColumns(WorldGenLevel level, BoundingBox clip, int x, int groundY, int z,
                                             List<BoundingBox> buildings) {
        var headScan = new BoundingBox(x, groundY + 1, z, x, groundY + 4, z);
        TreeConflictResolver.clearConflictingTrees(level, headScan, clip, buildings);
        TreeConflictResolver.clearUndergrowthOnly(level, headScan, clip);
    }

    private static Direction directionFromDelta(int dx, int dz) {
        if (dx > 0) return Direction.EAST;
        if (dx < 0) return Direction.WEST;
        return dz >= 0 ? Direction.SOUTH : Direction.NORTH;
    }

    private static int naturalGroundY(WorldGenLevel level, ChunkGenerator generator, int x, int z, int fallbackY) {
        if (generator != null) {
            try {
                var srv = level.getLevel();
                if (srv != null) {
                    int h = generator.getFirstOccupiedHeight(x, z, Heightmap.Types.OCEAN_FLOOR_WG, level, srv.getChunkSource().randomState());
                    if (h >= level.getMinBuildHeight()) return h;
                }
            } catch (Exception ignored) {
                // Fall back to column scan when running outside full ServerChunkCache context.
            }
        }
        return fallbackY;
    }

    private static void supportBelow(WorldGenLevel level, BoundingBox clip, BlockPos p, BlockState supportBlock) {
        for (int d = 1; d <= 6; d++) {
            var below = p.below(d);
            if (!clip.isInside(below)) break;
            var cur = level.getBlockState(below);
            if (!cur.getFluidState().isEmpty()) break;
            if (cur.isAir() || cur.is(BlockTags.LEAVES) || cur.is(BlockTags.REPLACEABLE)) {
                level.setBlock(below, d <= 2 ? supportBlock : Blocks.DIRT.defaultBlockState(), 2);
            } else {
                break;
            }
        }
    }
}
