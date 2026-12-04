package dev.arandu.tribes;

import java.util.ArrayList;
import java.util.List;
import java.util.SplittableRandom;
import dev.arandu.tribes.politics.CulturalLandscapeProfile;
import dev.arandu.tribes.politics.LandscapeSampler;
import dev.arandu.tribes.politics.LandscapeVolume;
import net.minecraft.core.BlockPos;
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
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.StructurePiece;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceSerializationContext;

/** Places Caribbean coastal palm trees on dry land outside building and road footprints. */
final class PirateVegetationPiece extends StructurePiece {
    private final int cx, cz;
    private final List<BoundingBox> excluded = new ArrayList<>();
    private final List<int[]> routes = new ArrayList<>();

    PirateVegetationPiece(int cx, int cy, int cz, List<BoundingBox> excluded, List<int[]> routes) {
        super(PirateSettlement.VEGETATION.get(), 0, new BoundingBox(cx - 64, cy - 16, cz - 64, cx + 64, cy + 32, cz + 64));
        this.cx = cx;
        this.cz = cz;
        this.excluded.addAll(excluded);
        for (var route : routes) this.routes.add(route.clone());
    }

    PirateVegetationPiece(StructurePieceSerializationContext context, CompoundTag tag) {
        super(PirateSettlement.VEGETATION.get(), tag);
        cx = tag.getInt("CX");
        cz = tag.getInt("CZ");
        for (var value : tag.getList("Excluded", 11)) {
            int[] b = ((IntArrayTag) value).getAsIntArray();
            excluded.add(new BoundingBox(b[0], b[1], b[2], b[3], b[4], b[5]));
        }
        for (var value : tag.getList("Routes", 11)) routes.add(((IntArrayTag)value).getAsIntArray());
    }

    @Override
    protected void addAdditionalSaveData(StructurePieceSerializationContext context, CompoundTag tag) {
        tag.putInt("CX", cx);
        tag.putInt("CZ", cz);
        var boxes = new ListTag();
        for (var b : excluded) boxes.add(new IntArrayTag(new int[]{b.minX(), b.minY(), b.minZ(), b.maxX(), b.maxY(), b.maxZ()}));
        tag.put("Excluded", boxes);
        var paths = new ListTag();
        for (var route : routes) paths.add(new IntArrayTag(route));
        tag.put("Routes", paths);
    }

    @Override
    public void postProcess(WorldGenLevel level, StructureManager manager, ChunkGenerator generator,
                            RandomSource random, BoundingBox clip, ChunkPos chunk, BlockPos pivot) {
        long seed = level.getSeed() ^ ((long)cx * 341873128712L) ^ ((long)cz * 132897987541L) ^ 0x50414c4dL;
        var area = new LandscapeSampler.Box(cx-44,cz-44,cx+44,cz+44);
        var obstacles = excluded.stream().map(b -> new LandscapeSampler.Box(b.minX() - 6, b.minZ() - 6, b.maxX() + 6, b.maxZ() + 6)).toList();
        var candidates = LandscapeSampler.sample(seed,area,36,3,7,700,obstacles,
            (point,radius)->insideOneChunk(point.x(),point.z())&&!nearRoute(point.x(),point.z()));
        var buildingVols = excluded.stream()
            .map(b -> new LandscapeVolume.Box(b.minX() - 4, b.minY(), b.minZ() - 4, b.maxX() + 4, b.maxY() + 10, b.maxZ() + 4))
            .toList();
        for (var point : candidates) {
            int x=point.x(),z=point.z();
            if ((x>>4)!=chunk.x || (z>>4)!=chunk.z) continue;
            int y=findGround(level,x,z);
            if (y==Integer.MIN_VALUE) continue;
            if (BranchedIntegrationAdapter.tryPlaceBranchedTree(level, clip, CulturalLandscapeProfile.TreeStyle.COASTAL_PALM, x, y + 1, z, buildingVols)) {
                continue;
            }
            int height=5+new SplittableRandom(seed^((long)x*73428767L)^((long)z*912931L)).nextInt(3);
            placePalm(level,clip,x,y+1,z,height);
        }
    }

    private static boolean insideOneChunk(int x,int z) {
        int localX=Math.floorMod(x,16),localZ=Math.floorMod(z,16);
        // Palm extends x-1..x+3 and z-2..z+2; never split its crown across chunk writes.
        return localX>=1 && localX<=12 && localZ>=2 && localZ<=13;
    }

    private boolean nearRoute(int x,int z) {
        for (var route : routes) for(int i=0;i+3<route.length;i+=2) {
            double ax=route[i],az=route[i+1],dx=route[i+2]-ax,dz=route[i+3]-az;
            double length=dx*dx+dz*dz;
            double t=length==0?0:Math.max(0,Math.min(1,((x-ax)*dx+(z-az)*dz)/length));
            double px=x-(ax+t*dx),pz=z-(az+t*dz);
            if(px*px+pz*pz<=16)return true;
        }
        return false;
    }

    private static int findGround(WorldGenLevel level, int x, int z) {
        int top = level.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, x, z) - 1;
        for (int y = top; y > top - 16; y--) {
            var s = level.getBlockState(new BlockPos(x, y, z));
            if (!s.getFluidState().isEmpty()) return Integer.MIN_VALUE;
            if (!s.isAir() && !s.is(BlockTags.LOGS) && !s.is(BlockTags.LEAVES) && !s.is(BlockTags.REPLACEABLE)
                && !BranchedIntegrationAdapter.isBranchedBranch(s)) {
                return (s.is(BlockTags.DIRT) || s.is(BlockTags.SAND) || s.is(BlockTags.TERRACOTTA)
                    || s.is(Blocks.MOSS_BLOCK) || s.is(Blocks.MUD)) ? y : Integer.MIN_VALUE;
            }
        }
        return Integer.MIN_VALUE;
    }

    private static void placePalm(WorldGenLevel level, BoundingBox clip, int x, int y, int z, int height) {
        var positions = new ArrayList<BlockPos>();
        for (int i = 0; i < height; i++) {
            positions.add(new BlockPos(x + (i >= height - 2 ? 1 : 0), y + i, z));
        }
        int tx = x + 1, ty = y + height, tz = z;
        for (int[] d : new int[][]{{0, 0, 0}, {1, 0, 0}, {-1, 0, 0}, {0, 0, 1}, {0, 0, -1},
            {2, -1, 0}, {-2, -1, 0}, {0, -1, 2}, {0, -1, -2}})
            positions.add(new BlockPos(tx+d[0],ty+d[1],tz+d[2]));
        // Check every intended block before writing anything; preserve natural trees and structures.
        for(var p:positions)if(!clip.isInside(p)||!level.getBlockState(p).isAir())return;
        var leaves = Blocks.JUNGLE_LEAVES.defaultBlockState().setValue(LeavesBlock.PERSISTENT, true);
        for(int i=0;i<positions.size();i++)level.setBlock(positions.get(i),i<height?Blocks.JUNGLE_LOG.defaultBlockState():leaves,2);
    }
}
