package dev.arandu.tribes;

import dev.arandu.tribes.politics.TerritorialAnalyzer;
import dev.arandu.tribes.politics.CoastalTerracePlanner;
import java.util.Optional;
import net.minecraft.core.Direction;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.structure.Structure;

/**
 * Samples local coastline heightmaps and BFS-connected navigable water to locate buildable land,
 * validate real port/ocean connectivity, and provide a pre-construction terrain snapshot.
 */
final class PirateCoastlineAnalyzer {
    enum CellType {
        BUILDABLE_LAND,
        STEEP_TERRAIN,
        SHORELINE,
        SHALLOW_WATER,
        DEEP_WATER,
        NAVIGABLE_WATER
    }

    record CoastalSite(int cx, int cz, int landY, int seaLevel, Direction seaward,
                       int shoreFwd, int landScore, int waterScore, CoastalTerracePlanner.Levels terraces,
                       TerritorialAnalyzer.TerrainSnapshot snapshot) {}

    private PirateCoastlineAnalyzer() {}

    static CellType classify(Structure.GenerationContext c, int x, int z) {
        int sea = c.chunkGenerator().getSeaLevel();
        int solidY = c.chunkGenerator().getBaseHeight(x, z, Heightmap.Types.OCEAN_FLOOR_WG, c.heightAccessor(), c.randomState()) - 1;
        if (solidY < sea) {
            int depth = sea - solidY;
            if (depth <= 2) return CellType.SHALLOW_WATER;
            if (depth <= 6) return CellType.DEEP_WATER;
            return CellType.NAVIGABLE_WATER;
        }
        if (solidY <= sea + 1) return CellType.SHORELINE;
        if (solidY - sea > 14) return CellType.STEEP_TERRAIN;
        return CellType.BUILDABLE_LAND;
    }

    static int groundY(Structure.GenerationContext c, int x, int z) {
        int sea = c.chunkGenerator().getSeaLevel();
        int solidY = c.chunkGenerator().getBaseHeight(x, z, Heightmap.Types.OCEAN_FLOOR_WG, c.heightAccessor(), c.randomState()) - 1;
        return solidY >= sea ? solidY : Integer.MIN_VALUE;
    }

    static boolean isFootprintDry(Structure.GenerationContext c, int left, int front, int width, int depth) {
        int[][] pts = {
            {0, 0}, {width - 1, 0}, {0, depth - 1}, {width - 1, depth - 1},
            {width / 2, 0}, {width / 2, depth - 1}, {0, depth / 2}, {width - 1, depth / 2}, {width / 2, depth / 2}
        };
        for (int[] p : pts) {
            if (groundY(c, left + p[0], front + p[1]) == Integer.MIN_VALUE) return false;
        }
        return true;
    }

    static int findShorelineForward(Structure.GenerationContext c, int cx, int cz, Direction dir) {
        int fx = dir.getStepX(), fz = dir.getStepZ();
        for (int fwd = 6; fwd <= 52; fwd += 2) {
            int wx = cx + fx * fwd;
            int wz = cz + fz * fwd;
            if (groundY(c, wx, wz) == Integer.MIN_VALUE) {
                // Verify continuous water ahead for at least 14 blocks (not a 2-block puddle)
                boolean continuous = true;
                for (int check = 4; check <= 16; check += 4) {
                    if (groundY(c, wx + fx * check, wz + fz * check) != Integer.MIN_VALUE) {
                        continuous = false;
                        break;
                    }
                }
                if (continuous) return fwd;
            }
        }
        return -1;
    }

    static Optional<CoastalSite> analyze(Structure.GenerationContext c, int cx, int cz) {
        int surfaceY=c.chunkGenerator().getBaseHeight(cx,cz,Heightmap.Types.WORLD_SURFACE_WG,
            c.heightAccessor(),c.randomState());
        var biome = c.biomeSource().getNoiseBiome(cx >> 2, Math.floorDiv(surfaceY,4), cz >> 2, c.randomState().sampler());
        if (biome.is(net.minecraft.world.level.biome.Biomes.MUSHROOM_FIELDS)
            || biome.is(net.minecraft.tags.TagKey.create(net.minecraft.core.registries.Registries.BIOME,
                new net.minecraft.resources.ResourceLocation("forge", "is_mushroom")))) {
            return Optional.empty();
        }
        int centerY = groundY(c, cx, cz);
        if (centerY == Integer.MIN_VALUE) return Optional.empty();
        int sea = c.chunkGenerator().getSeaLevel();
        if (centerY < sea || centerY - sea > 14) return Optional.empty();

        // Ship berths and narrow channels are smaller than the old 12-block grid. A 4-block
        // snapshot keeps the connected-water test aligned with actual vessel footprints.
        TerritorialAnalyzer.TerrainSnapshot snapshot = AdaptiveTerrainHelper.captureSnapshot(c, cx, cz, 80, 4);
        if (snapshot.countNavigableCells() < 6) {
            // Isolated pond or non-navigable water: reject port settlement
            return Optional.empty();
        }

        Direction bestDir = null;
        int bestScore = Integer.MIN_VALUE;
        int bestLand = 0;
        int bestWater = 0;
        int bestShoreFwd = 22;
        CoastalTerracePlanner.Levels bestTerraces = null;

        for (Direction dir : Direction.Plane.HORIZONTAL) {
            int shoreFwd = findShorelineForward(c, cx, cz, dir);
            if (shoreFwd < 0) continue;
            var terraces = CoastalTerracePlanner.sample(snapshot, cx, cz, dir, shoreFwd);
            // Reject flat ports: the requested settlement needs natural elevation for stepped districts.
            if (terraces.relief() < 3) continue;
            int fx = dir.getStepX(), fz = dir.getStepZ();
            int rx = -fz, rz = fx;
            int navigableCount = 0;
            int landCount = 0;
            // Verify connected navigable water channel seaward beyond the shoreline
            for (int fwd = shoreFwd + 6; fwd <= shoreFwd + 48; fwd += 8) {
                for (int side = -16; side <= 16; side += 8) {
                    int wx = cx + fx * fwd + rx * side;
                    int wz = cz + fz * fwd + rz * side;
                    if (snapshot.isNavigableWater(wx, wz)) {
                        navigableCount++;
                    }
                }
            }
            if (navigableCount < 6) continue;

            for (int fwd = shoreFwd - 48; fwd <= shoreFwd - 4; fwd += 12) {
                for (int side = -24; side <= 24; side += 12) {
                    var cell = classify(c, cx + fx * fwd + rx * side, cz + fz * fwd + rz * side);
                    if (cell == CellType.BUILDABLE_LAND || cell == CellType.SHORELINE) {
                        landCount++;
                    }
                }
            }
            if (landCount >= 6) {
                int score = landCount * 2 + navigableCount + Math.min(terraces.relief(), 12) * 4;
                if (score > bestScore) {
                    bestScore = score;
                    bestDir = dir;
                    bestShoreFwd = shoreFwd;
                    bestLand = landCount;
                    bestWater = navigableCount;
                    bestTerraces = terraces;
                }
            }
        }
        if (bestDir == null || bestTerraces == null) return Optional.empty();
        return Optional.of(new CoastalSite(cx, cz, centerY, sea, bestDir, bestShoreFwd, bestLand, bestWater,
            bestTerraces, snapshot));
    }
}
