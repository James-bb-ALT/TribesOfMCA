package dev.arandu.tribes;

import dev.arandu.tribes.politics.CulturalLandscapeProfile;
import dev.arandu.tribes.politics.LandscapeSampler;
import dev.arandu.tribes.politics.LandscapeVolume;
import java.util.ArrayList;
import java.util.List;
import java.util.SplittableRandom;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.IntArrayTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.StructurePiece;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceSerializationContext;

/**
 * Shared procedural landscaping and ecological tree-replacement piece for all land civilizations.
 * Places whole volume-validated trees and zone-appropriate ground props without touching paths or structures.
 */
final class CulturalLandscapePiece extends StructurePiece {
    private final String culture;
    private final int cx;
    private final int cz;
    private final int radius;
    private final List<BoundingBox> excluded = new ArrayList<>();
    private final List<int[]> routes = new ArrayList<>();

    CulturalLandscapePiece(String culture, int cx, int cy, int cz, int radius,
                           List<BoundingBox> excluded, List<int[]> routes) {
        super(GuaraniSettlement.LANDSCAPE.get(), 0,
            new BoundingBox(cx - radius - 12, cy - 16, cz - radius - 12, cx + radius + 12, cy + 32, cz + radius + 12));
        this.culture = culture;
        this.cx = cx;
        this.cz = cz;
        this.radius = radius;
        this.excluded.addAll(excluded);
        for (var r : routes) this.routes.add(r.clone());
    }

    CulturalLandscapePiece(StructurePieceSerializationContext context, CompoundTag tag) {
        super(GuaraniSettlement.LANDSCAPE.get(), tag);
        this.culture = tag.getString("Culture");
        this.cx = tag.getInt("CX");
        this.cz = tag.getInt("CZ");
        this.radius = tag.getInt("Radius");
        for (var value : tag.getList("Excluded", 11)) {
            int[] b = ((IntArrayTag) value).getAsIntArray();
            excluded.add(new BoundingBox(b[0], b[1], b[2], b[3], b[4], b[5]));
        }
        for (var value : tag.getList("Routes", 11)) {
            routes.add(((IntArrayTag) value).getAsIntArray());
        }
    }

    @Override
    protected void addAdditionalSaveData(StructurePieceSerializationContext context, CompoundTag tag) {
        tag.putString("Culture", culture);
        tag.putInt("CX", cx);
        tag.putInt("CZ", cz);
        tag.putInt("Radius", radius);
        var boxes = new ListTag();
        for (var b : excluded) {
            boxes.add(new IntArrayTag(new int[]{b.minX(), b.minY(), b.minZ(), b.maxX(), b.maxY(), b.maxZ()}));
        }
        tag.put("Excluded", boxes);
        var paths = new ListTag();
        for (var r : routes) paths.add(new IntArrayTag(r));
        tag.put("Routes", paths);
    }

    @Override
    public void postProcess(WorldGenLevel level, StructureManager manager, ChunkGenerator generator,
                            RandomSource random, BoundingBox clip, ChunkPos chunk, BlockPos pivot) {
        var profile = CulturalLandscapeProfile.forCulture(culture);
        long seed = level.getSeed() ^ ((long) cx * 341873128712L) ^ ((long) cz * 132897987541L) ^ culture.hashCode();
        var area = new LandscapeSampler.Box(cx - radius, cz - radius, cx + radius, cz + radius);
        int treePad = Math.max(6, profile.treeRadius() + 5);
        var obstacles = excluded.stream()
            .map(b -> new LandscapeSampler.Box(b.minX() - treePad, b.minZ() - treePad, b.maxX() + treePad, b.maxZ() + treePad))
            .toList();
        var buildingVols = excluded.stream()
            .map(b -> new LandscapeVolume.Box(b.minX() - 6, b.minY(), b.minZ() - 6, b.maxX() + 6, b.maxY() + 10, b.maxZ() + 6))
            .toList();

        var treeCandidates = LandscapeSampler.sample(seed ^ 0x54524545L, area, profile.desiredTrees(),
            profile.treeRadius(), profile.treeSpacing(), 600, obstacles,
            (pt, r) -> insideChunkWithMargin(pt.x(), pt.z(), 3) && !nearRoute(pt.x(), pt.z(), 12));

        for (var pt : treeCandidates) {
            int x = pt.x(), z = pt.z();
            if ((x >> 4) != chunk.x || (z >> 4) != chunk.z) continue;
            int y = findDryGround(level, x, z);
            if (y == Integer.MIN_VALUE) continue;
            var zone = CulturalLandscapeProfile.classifyZone(culture, x - cx, z - cz, radius);
            if (zone == CulturalLandscapeProfile.Zone.CEREMONIAL || zone == CulturalLandscapeProfile.Zone.COMMERCIAL) {
                continue;
            }
            var rng = new SplittableRandom(seed ^ ((long) x * 73428767L) ^ ((long) z * 912931L));
            placeCulturalTree(level, clip, profile, x, y + 1, z, rng, buildingVols);
        }

        // Zone-based domestic / work / natural-transition props (non-grid Poisson sampling).
        var propCandidates = LandscapeSampler.sample(seed ^ 0x50524f50L, area,
            Math.max(12, profile.propDensityPercent()), 1, 4, 500, obstacles,
            (pt, r) -> insideChunkWithMargin(pt.x(), pt.z(), 1) && !nearRoute(pt.x(), pt.z(), 6));

        for (var pt : propCandidates) {
            int x = pt.x(), z = pt.z();
            if ((x >> 4) != chunk.x || (z >> 4) != chunk.z) continue;
            int y = findDryGround(level, x, z);
            if (y == Integer.MIN_VALUE) continue;
            var pos = new BlockPos(x, y + 1, z);
            if (!clip.isInside(pos) || !level.getBlockState(pos).isAir()) continue;
            var zone = CulturalLandscapeProfile.classifyZone(culture, x - cx, z - cz, radius);
            var rng = new SplittableRandom(seed ^ ((long) x * 492876847L) ^ ((long) z * 192837465L));
            placeZoneProp(level, clip, profile, zone, pos, rng);
        }
    }

    private void placeCulturalTree(WorldGenLevel level, BoundingBox clip, CulturalLandscapeProfile.Profile profile,
                                   int x, int y, int z, SplittableRandom rng, List<LandscapeVolume.Box> buildingVols) {
        if (BranchedIntegrationAdapter.tryPlaceBranchedTree(level, clip, profile.treeStyle(), x, y, z, buildingVols)) {
            return;
        }
        int height = 4 + rng.nextInt(3);
        var logs = new ArrayList<BlockPos>();
        var leaves = new ArrayList<BlockPos>();

        for (int i = 0; i < height; i++) {
            int leanX = (profile.treeStyle() == CulturalLandscapeProfile.TreeStyle.SAVANNA_ACACIA
                || profile.treeStyle() == CulturalLandscapeProfile.TreeStyle.COASTAL_PALM) && i >= height - 2 ? 1 : 0;
            logs.add(new BlockPos(x + leanX, y + i, z));
        }
        int tx = logs.get(logs.size() - 1).getX();
        int ty = y + height;
        int tz = z;

        if (profile.treeStyle() == CulturalLandscapeProfile.TreeStyle.NORDIC_PINE) {
            for (int dy = -2; dy <= 1; dy++) {
                int r = dy == 1 ? 0 : (dy == 0 ? 1 : 2);
                for (int dx = -r; dx <= r; dx++) {
                    for (int dz = -r; dz <= r; dz++) {
                        if (Math.abs(dx) + Math.abs(dz) <= r + 1) {
                            leaves.add(new BlockPos(tx + dx, ty + dy, tz + dz));
                        }
                    }
                }
            }
        } else {
            for (int dy = -1; dy <= 1; dy++) {
                int r = dy == 1 ? 1 : 2;
                for (int dx = -r; dx <= r; dx++) {
                    for (int dz = -r; dz <= r; dz++) {
                        if (Math.abs(dx) == r && Math.abs(dz) == r) continue;
                        leaves.add(new BlockPos(tx + dx, ty + dy, tz + dz));
                    }
                }
            }
        }

        var allBlocks = new ArrayList<LandscapeVolume.Point>(logs.size() + leaves.size());
        for (var p : logs) allBlocks.add(new LandscapeVolume.Point(p.getX(), p.getY(), p.getZ()));
        for (var p : leaves) allBlocks.add(new LandscapeVolume.Point(p.getX(), p.getY(), p.getZ()));

        if (!LandscapeVolume.clear(allBlocks, buildingVols, List.of())) return;
        for (var p : logs) {
            if (!clip.isInside(p) || !level.getBlockState(p).isAir()) return;
        }
        for (var p : leaves) {
            if (!clip.isInside(p)) return;
            var s = level.getBlockState(p);
            if (!s.isAir() && !s.is(BlockTags.REPLACEABLE)) return;
        }

        BlockState logState = switch (profile.treeStyle()) {
            case TROPICAL_SHADE, MAYA_CANOPY, COASTAL_PALM -> Blocks.JUNGLE_LOG.defaultBlockState();
            case SAVANNA_ACACIA -> Blocks.ACACIA_LOG.defaultBlockState();
            case NORDIC_PINE -> Blocks.SPRUCE_LOG.defaultBlockState();
            case TEMPERATE_OAK -> Blocks.OAK_LOG.defaultBlockState();
        };
        BlockState leafState = (switch (profile.treeStyle()) {
            case TROPICAL_SHADE, MAYA_CANOPY, COASTAL_PALM -> Blocks.JUNGLE_LEAVES;
            case SAVANNA_ACACIA -> Blocks.ACACIA_LEAVES;
            case NORDIC_PINE -> Blocks.SPRUCE_LEAVES;
            case TEMPERATE_OAK -> Blocks.OAK_LEAVES;
        }).defaultBlockState().setValue(LeavesBlock.PERSISTENT, true);

        for (var p : logs) level.setBlock(p, logState, 2);
        for (var p : leaves) {
            if (level.getBlockState(p).isAir()) level.setBlock(p, leafState, 2);
        }
    }

    private void placeZoneProp(WorldGenLevel level, BoundingBox clip, CulturalLandscapeProfile.Profile profile,
                               CulturalLandscapeProfile.Zone zone, BlockPos pos, SplittableRandom rng) {
        int roll = rng.nextInt(100);
        if (zone == CulturalLandscapeProfile.Zone.WORK && profile.allowWoodpiles() && roll < 30) {
            BlockState log = "nordic".equals(culture)
                ? Blocks.SPRUCE_LOG.defaultBlockState().setValue(RotatedPillarBlock.AXIS, Direction.Axis.X)
                : Blocks.OAK_LOG.defaultBlockState().setValue(RotatedPillarBlock.AXIS, Direction.Axis.X);
            level.setBlock(pos, log, 2);
            return;
        }
        if (profile.allowBoulders() && zone == CulturalLandscapeProfile.Zone.NATURAL_TRANSITION && roll < 20) {
            level.setBlock(pos, Blocks.MOSSY_COBBLESTONE.defaultBlockState(), 2);
            return;
        }
        if (profile.allowBamboo() && zone == CulturalLandscapeProfile.Zone.NATURAL_TRANSITION && roll < 25) {
            int h = 2 + rng.nextInt(3);
            for (int i = 0; i < h; i++) {
                var bp = pos.above(i);
                if (clip.isInside(bp) && level.getBlockState(bp).isAir()) {
                    level.setBlock(bp, Blocks.BAMBOO.defaultBlockState(), 2);
                }
            }
            return;
        }
        if (profile.allowFlowers() && (zone == CulturalLandscapeProfile.Zone.RESIDENTIAL || zone == CulturalLandscapeProfile.Zone.COMMUNAL) && roll < 45) {
            BlockState flower = switch (rng.nextInt(3)) {
                case 0 -> Blocks.DANDELION.defaultBlockState();
                case 1 -> Blocks.POPPY.defaultBlockState();
                default -> Blocks.AZURE_BLUET.defaultBlockState();
            };
            level.setBlock(pos, flower, 2);
            return;
        }
        if (roll < 75) {
            level.setBlock(pos, Blocks.GRASS.defaultBlockState(), 2);
        } else {
            level.setBlock(pos, Blocks.FERN.defaultBlockState(), 2);
        }
    }

    private static boolean insideChunkWithMargin(int x, int z, int margin) {
        int lx = Math.floorMod(x, 16), lz = Math.floorMod(z, 16);
        return lx >= margin && lx <= 15 - margin && lz >= margin && lz <= 15 - margin;
    }

    private boolean nearRoute(int x, int z, double maxDistSq) {
        for (var route : routes) {
            int start = (route.length % 2 == 1) ? 1 : 0; // Maya routes have sacbe flag at index 0
            for (int i = start; i + 3 < route.length; i += 2) {
                double ax = route[i], az = route[i + 1], dx = route[i + 2] - ax, dz = route[i + 3] - az;
                double len = dx * dx + dz * dz;
                double t = len == 0 ? 0 : Math.max(0, Math.min(1, ((x - ax) * dx + (z - az) * dz) / len));
                double px = x - (ax + t * dx), pz = z - (az + t * dz);
                if (px * px + pz * pz <= maxDistSq) return true;
            }
        }
        return false;
    }

    private static int findDryGround(WorldGenLevel level, int x, int z) {
        int top = level.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, x, z) - 1;
        for (int y = top; y > top - 16; y--) {
            var s = level.getBlockState(new BlockPos(x, y, z));
            if (!s.getFluidState().isEmpty()) return Integer.MIN_VALUE;
            if (!s.isAir() && !s.is(BlockTags.LOGS) && !s.is(BlockTags.LEAVES) && !s.is(BlockTags.REPLACEABLE)
                && !BranchedIntegrationAdapter.isBranchedBranch(s)) {
                return (s.is(BlockTags.DIRT) || s.is(BlockTags.SAND) || s.is(BlockTags.TERRACOTTA)
                    || s.is(Blocks.MOSS_BLOCK) || s.is(Blocks.MUD) || s.is(Blocks.SNOW_BLOCK))
                    ? y : Integer.MIN_VALUE;
            }
        }
        return Integer.MIN_VALUE;
    }
}
