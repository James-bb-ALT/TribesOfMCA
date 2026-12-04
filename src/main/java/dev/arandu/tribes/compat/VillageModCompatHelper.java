package dev.arandu.tribes.compat;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.StructurePiece;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.registries.ForgeRegistries;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Optional worldgen integration for Waystones, Spell Engine, and Friends & Foes
 * inside TribesOfMCA cultural villages, building culture-coherent mini-structures.
 */
public final class VillageModCompatHelper {
    private VillageModCompatHelper() {}
    private static final Map<String, IntegrationSite> SITE_CACHE = new ConcurrentHashMap<>();

    private record CulturePalette(Block floor, Block pillar, Block slab, Block roof, Block light, Block fence,
                                  String waystoneVariant) {}
    private record IntegrationSite(int x, int z, int radius) {}

    private static CulturePalette paletteFor(String culture) {
        if (culture == null) culture = "";
        return switch (culture) {
            case "tribesofmca:nordic" -> new CulturePalette(
                    Blocks.COBBLESTONE, Blocks.SPRUCE_LOG, Blocks.SPRUCE_SLAB, Blocks.DARK_OAK_STAIRS, Blocks.LANTERN,
                    Blocks.SPRUCE_FENCE, "deepslate_waystone");
            case "tribesofmca:maya" -> new CulturePalette(
                    Blocks.MOSSY_STONE_BRICKS, Blocks.STONE_BRICKS, Blocks.STONE_BRICK_SLAB, Blocks.MOSSY_STONE_BRICK_STAIRS,
                    Blocks.TORCH, Blocks.JUNGLE_FENCE, "mossy_waystone");
            case "tribesofmca:guarani" -> new CulturePalette(
                    Blocks.JUNGLE_PLANKS, Blocks.JUNGLE_LOG, Blocks.JUNGLE_SLAB, Blocks.BAMBOO_SLAB, Blocks.LANTERN,
                    Blocks.JUNGLE_FENCE, "mossy_waystone");
            case "tribesofmca:hausa" -> new CulturePalette(
                    Blocks.SMOOTH_SANDSTONE, Blocks.TERRACOTTA, Blocks.SANDSTONE_SLAB, Blocks.ACACIA_SLAB, Blocks.LANTERN,
                    Blocks.ACACIA_FENCE, "sandy_waystone");
            case "tribesofmca:haudenosaunee" -> new CulturePalette(
                    Blocks.OAK_PLANKS, Blocks.OAK_LOG, Blocks.OAK_SLAB, Blocks.OAK_STAIRS, Blocks.LANTERN,
                    Blocks.OAK_FENCE, "waystone");
            case "tribesofmca:pirates" -> new CulturePalette(
                    Blocks.DARK_OAK_PLANKS, Blocks.DARK_OAK_LOG, Blocks.DARK_OAK_SLAB, Blocks.SPRUCE_SLAB, Blocks.LANTERN,
                    Blocks.DARK_OAK_FENCE, "waystone");
            default -> new CulturePalette(
                    Blocks.STONE_BRICKS, Blocks.OAK_LOG, Blocks.STONE_BRICK_SLAB, Blocks.OAK_SLAB, Blocks.LANTERN,
                    Blocks.OAK_FENCE, "waystone");
        };
    }

    public static void placeCompatBlocks(WorldGenLevel level, String culture, BoundingBox villageBox, BoundingBox chunkBox,
                                         List<StructurePiece> villagePieces) {
        if (villageBox == null || chunkBox == null) return;
        int centerX = (villageBox.minX() + villageBox.maxX()) / 2;
        int centerZ = (villageBox.minZ() + villageBox.maxZ()) / 2;
        CulturePalette pal = paletteFor(culture);
        List<IntegrationSite> occupiedSites = new ArrayList<>(3);

        if (ModList.get().isLoaded("spell_engine")) {
            IntegrationSite site = findCachedSite(level, "spell_engine", villageBox, villagePieces, occupiedSites, 3,
                new int[][]{{-12, 0}, {0, 12}, {0, -12}, {12, 0}, {-16, 8}, {16, 8}, {-16, -8}, {16, -8},
                    {-8, 16}, {8, 16}, {-8, -16}, {8, -16}, {-6, 6}, {6, 6}, {-6, -6}, {6, -6}});
            logSite("spell_engine", site, centerX, centerZ, chunkBox);
            if (site != null && chunkBox.isInside(site.x(), chunkBox.minY(), site.z())) {
                occupiedSites.add(site);
                logPlaced("spell_engine", site, placeSpellSanctuary(level, site.x(), site.z(), pal, chunkBox));
            } else if (site != null) {
                occupiedSites.add(site);
            }
        }
    }

    private static void logSite(String modId, IntegrationSite site, int centerX, int centerZ, BoundingBox chunkBox) {
        if (!Boolean.getBoolean("qa2000.village")) return;
        if (site == null && chunkBox.isInside(centerX, chunkBox.minY(), centerZ)) {
            System.out.printf("[QA2000] INTEGRATION %s NO_SITE%n", modId);
        } else if (site != null && chunkBox.isInside(site.x(), chunkBox.minY(), site.z())) {
            System.out.printf("[QA2000] INTEGRATION %s %d %d radius=%d%n", modId, site.x(), site.z(), site.radius());
        }
    }

    private static void logPlaced(String modId, IntegrationSite site, boolean placed) {
        if (Boolean.getBoolean("qa2000.village")) {
            System.out.printf("[QA2000] INTEGRATION_PLACED %s %s at %d %d%n",
                modId, placed ? "PASS" : "FAIL", site.x(), site.z());
        }
    }

    private static synchronized IntegrationSite findCachedSite(WorldGenLevel level, String modId, BoundingBox villageBox,
                                                   List<StructurePiece> villagePieces,
                                                   List<IntegrationSite> occupiedSites, int radius, int[][] offsets) {
        String key = level.getSeed() + ":" + modId + ":"
            + villageBox.minX() + ":" + villageBox.minZ() + ":" + villageBox.maxX() + ":" + villageBox.maxZ();
        IntegrationSite cached = SITE_CACHE.get(key);
        if (cached != null) return cached;
        IntegrationSite selected = findSite(level, villageBox, villagePieces, occupiedSites, radius, offsets);
        if (selected != null) {
            if (SITE_CACHE.size() > 8192) SITE_CACHE.clear();
            IntegrationSite raced = ((ConcurrentHashMap<String, IntegrationSite>) SITE_CACHE).putIfAbsent(key, selected);
            return raced == null ? selected : raced;
        }
        return null;
    }

    private static IntegrationSite findSite(WorldGenLevel level, BoundingBox villageBox, List<StructurePiece> villagePieces,
                                            List<IntegrationSite> occupiedSites, int radius, int[][] offsets) {
        if (villagePieces == null) return null;
        int cx = (villageBox.minX() + villageBox.maxX()) / 2;
        int cz = (villageBox.minZ() + villageBox.maxZ()) / 2;
        List<int[]> candidates = new ArrayList<>(offsets.length + 169);
        candidates.addAll(List.of(offsets));
        for (int ring = 4; ring <= 24; ring += 4) {
            for (int dx = -ring; dx <= ring; dx += 4) {
                for (int dz = -ring; dz <= ring; dz += 4) {
                    if (Math.max(Math.abs(dx), Math.abs(dz)) == ring) candidates.add(new int[]{dx, dz});
                }
            }
        }
        int insideVillage = 0;
        int sameChunk = 0;
        int obstructed = 0;
        int siteRejected = 0;
        for (int[] offset : candidates) {
            int x = cx + offset[0];
            int z = cz + offset[1];
            if (x - radius < villageBox.minX() || x + radius > villageBox.maxX()
                || z - radius < villageBox.minZ() || z + radius > villageBox.maxZ()) continue;
            insideVillage++;
            if ((x - radius) >> 4 != (x + radius) >> 4 || (z - radius) >> 4 != (z + radius) >> 4) continue;
            sameChunk++;
            if (!hasClearNaturalSite(level, x, z, radius)) { obstructed++; continue; }
            boolean overlapsSite = occupiedSites.stream().anyMatch(other ->
                Math.abs(x - other.x()) <= radius + other.radius()
                    && Math.abs(z - other.z()) <= radius + other.radius());
            if (overlapsSite) { siteRejected++; continue; }
            return new IntegrationSite(x, z, radius);
        }
        if (Boolean.getBoolean("qa2000.village")) {
            System.out.printf("[QA2000] SITE_SEARCH radius=%d candidates=%d inside=%d sameChunk=%d obstructed=%d siteRejected=%d box=%d,%d..%d,%d pieces=%d%n",
                radius, candidates.size(), insideVillage, sameChunk, obstructed, siteRejected,
                villageBox.minX(), villageBox.minZ(), villageBox.maxX(), villageBox.maxZ(), villagePieces.size());
        }
        return null;
    }

    private static boolean hasClearNaturalSite(WorldGenLevel level, int cx, int cz, int radius) {
        int minY = Integer.MAX_VALUE;
        int maxY = Integer.MIN_VALUE;
        for (int dx = -radius; dx <= radius; dx++) {
            for (int dz = -radius; dz <= radius; dz++) {
                int x = cx + dx;
                int z = cz + dz;
                int surface = level.getHeight(Heightmap.Types.WORLD_SURFACE_WG, x, z);
                minY = Math.min(minY, surface);
                maxY = Math.max(maxY, surface);
                BlockPos groundPos = new BlockPos(x, surface - 1, z);
                BlockState ground = level.getBlockState(groundPos);
                if (!(ground.is(BlockTags.DIRT) || ground.is(BlockTags.SAND) || ground.is(BlockTags.BASE_STONE_OVERWORLD)
                        || ground.is(Blocks.GRAVEL) || ground.is(Blocks.SNOW) || ground.is(Blocks.SNOW_BLOCK))) return false;
                for (int y = surface; y <= surface + 5; y++) {
                    BlockPos pos = new BlockPos(x, y, z);
                    if (!level.getBlockState(pos).getCollisionShape(level, pos).isEmpty()) return false;
                }
            }
        }
        return maxY - minY <= 2;
    }

    private static void setIfInside(WorldGenLevel level, BoundingBox chunkBox, BlockPos pos, BlockState state) {
        if (chunkBox.isInside(pos)) {
            level.setBlock(pos, state, 2);
        }
    }

    private static void preparePad(WorldGenLevel level, BoundingBox chunkBox, int cx, int y, int cz,
                                   CulturePalette pal, int radius) {
        for (int dx = -radius; dx <= radius; dx++) {
            for (int dz = -radius; dz <= radius; dz++) {
                setIfInside(level, chunkBox, new BlockPos(cx + dx, y - 1, cz + dz), pal.floor().defaultBlockState());
                for (int dy = 0; dy <= 4; dy++) {
                    setIfInside(level, chunkBox, new BlockPos(cx + dx, y + dy, cz + dz), Blocks.AIR.defaultBlockState());
                }
            }
        }
    }

    private static void placeCornerPosts(WorldGenLevel level, BoundingBox chunkBox, int cx, int y, int cz,
                                         int radius, CulturePalette pal, int height) {
        for (int[] corner : new int[][]{{-radius, -radius}, {radius, -radius}, {-radius, radius}, {radius, radius}}) {
            for (int dy = 0; dy < height; dy++) {
                setIfInside(level, chunkBox, new BlockPos(cx + corner[0], y + dy, cz + corner[1]), pal.pillar().defaultBlockState());
            }
        }
    }

    private static void placeRoofRing(WorldGenLevel level, BoundingBox chunkBox, int cx, int y, int cz,
                                      int radius, CulturePalette pal) {
        for (int dx = -radius; dx <= radius; dx++) {
            for (int dz = -radius; dz <= radius; dz++) {
                BlockState roof = pal.slab().defaultBlockState();
                if ((dx == 0) != (dz == 0) && (Math.abs(dx) == radius || Math.abs(dz) == radius)) {
                    roof = pal.roof().defaultBlockState();
                    if (roof.hasProperty(BlockStateProperties.HORIZONTAL_FACING)) {
                        Direction facing = dx == -radius ? Direction.WEST
                            : dx == radius ? Direction.EAST
                            : dz == -radius ? Direction.NORTH : Direction.SOUTH;
                        roof = roof.setValue(BlockStateProperties.HORIZONTAL_FACING, facing);
                    }
                }
                setIfInside(level, chunkBox, new BlockPos(cx + dx, y, cz + dz), roof);
            }
        }
    }

    private static boolean placeSpellSanctuary(WorldGenLevel level, int x, int z, CulturePalette pal, BoundingBox chunkBox) {
        Block block = ForgeRegistries.BLOCKS.getValue(new ResourceLocation("spell_engine", "spell_binding"));
        if (block == null || block == Blocks.AIR) return false;
        int y = level.getHeight(Heightmap.Types.WORLD_SURFACE_WG, x, z);
        if (y <= level.getMinBuildHeight() + 2) return false;

        preparePad(level, chunkBox, x, y, z, pal, 3);
        placeCornerPosts(level, chunkBox, x, y, z, 3, pal, 4);
        // Three walls and a high, open front turn the spell binding into a small study instead of a bare altar.
        for (int dx = -2; dx <= 2; dx++) {
            for (int dy = 0; dy <= 2; dy++) {
                setIfInside(level, chunkBox, new BlockPos(x + dx, y + dy, z - 3), pal.pillar().defaultBlockState());
            }
        }
        for (int dz = -2; dz <= 2; dz++) {
            for (int dy = 0; dy <= 1; dy++) {
                setIfInside(level, chunkBox, new BlockPos(x - 3, y + dy, z + dz), pal.pillar().defaultBlockState());
                setIfInside(level, chunkBox, new BlockPos(x + 3, y + dy, z + dz), pal.pillar().defaultBlockState());
            }
        }
        placeRoofRing(level, chunkBox, x, y + 3, z, 3, pal);
        setIfInside(level, chunkBox, new BlockPos(x - 2, y, z - 2), Blocks.BOOKSHELF.defaultBlockState());
        setIfInside(level, chunkBox, new BlockPos(x + 2, y, z - 2), Blocks.BOOKSHELF.defaultBlockState());
        setIfInside(level, chunkBox, new BlockPos(x - 1, y, z - 2), Blocks.BOOKSHELF.defaultBlockState());
        setIfInside(level, chunkBox, new BlockPos(x + 1, y, z - 2), Blocks.BOOKSHELF.defaultBlockState());
        setIfInside(level, chunkBox, new BlockPos(x, y, z), block.defaultBlockState());
        BlockState light = pal.light().defaultBlockState();
        if (light.hasProperty(BlockStateProperties.HANGING)) {
            light = light.setValue(BlockStateProperties.HANGING, true);
            setIfInside(level, chunkBox, new BlockPos(x, y + 2, z), light);
        } else {
            setIfInside(level, chunkBox, new BlockPos(x, y + 1, z), light);
        }
        return level.getBlockState(new BlockPos(x, y, z)).is(block);
    }
}
