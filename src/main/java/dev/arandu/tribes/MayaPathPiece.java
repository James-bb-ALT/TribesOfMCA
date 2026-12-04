package dev.arandu.tribes;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.IntArrayTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.StructurePiece;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceSerializationContext;
import net.minecraftforge.registries.ForgeRegistries;

/** Dual-tier Maya paths: limestone sacbeob causeways for monuments and packed-mud trails for homes. */
final class MayaPathPiece extends StructurePiece implements CulturalPathPiece {
    private final List<int[]> routes = new ArrayList<>();
    private final List<BoundingBox> buildings = new ArrayList<>();
    private final List<Integer> buildingFloorYs = new ArrayList<>();

    MayaPathPiece(int x, int y, int z, List<int[]> routes, List<BoundingBox> buildings) {
        this(x, y, z, routes, buildings, defaultFloorYs(buildings));
    }

    MayaPathPiece(int x, int y, int z, List<int[]> routes, List<BoundingBox> buildings, int[] floorYs) {
        super(MayaSettlement.PATH.get(), 0, new BoundingBox(x - 76, y - 16, z - 76, x + 76, y + 32, z + 76));
        this.routes.addAll(routes);
        this.buildings.addAll(buildings);
        for (int fy : floorYs) this.buildingFloorYs.add(fy);
    }

    private static int[] defaultFloorYs(List<BoundingBox> boxes) {
        int[] out = new int[boxes.size()];
        for (int i = 0; i < boxes.size(); i++) out[i] = boxes.get(i).minY() + 2;
        return out;
    }

    MayaPathPiece(StructurePieceSerializationContext context, CompoundTag tag) {
        super(MayaSettlement.PATH.get(), tag);
        for (var value : tag.getList("Routes", 11)) routes.add(((IntArrayTag) value).getAsIntArray());
        for (var value : tag.getList("Buildings", 11)) {
            int[] b = ((IntArrayTag) value).getAsIntArray();
            buildings.add(new BoundingBox(b[0], b[1], b[2], b[3], b[4], b[5]));
        }
        if (tag.contains("BuildingFloorYs", 11)) {
            for (int fy : tag.getIntArray("BuildingFloorYs")) buildingFloorYs.add(fy);
        }
        while (buildingFloorYs.size() < buildings.size()) {
            buildingFloorYs.add(buildings.get(buildingFloorYs.size()).minY() + 2);
        }
    }

    @Override
    protected void addAdditionalSaveData(StructurePieceSerializationContext context, CompoundTag tag) {
        var paths = new ListTag();
        for (var r : routes) paths.add(new IntArrayTag(r));
        tag.put("Routes", paths);
        var boxes = new ListTag();
        for (var b : buildings) boxes.add(new IntArrayTag(new int[]{b.minX(), b.minY(), b.minZ(), b.maxX(), b.maxY(), b.maxZ()}));
        tag.put("Buildings", boxes);
        tag.putIntArray("BuildingFloorYs", buildingFloorYs.stream().mapToInt(Integer::intValue).toArray());
    }

    @Override
    public void finishVegetation(ServerLevel level, ChunkPos chunk) {
        AdaptiveTerrainHelper.finishPathVegetation(level, chunk, routes, 1, buildings);
    }

    @Override
    public void postProcess(WorldGenLevel level, StructureManager manager, ChunkGenerator generator,
                            RandomSource random, BoundingBox clip, ChunkPos chunk, BlockPos pivot) {
        Block limestone = ForgeRegistries.BLOCKS.getValue(new ResourceLocation("tribesofmca", "limestone_block"));
        Block weathered = ForgeRegistries.BLOCKS.getValue(new ResourceLocation("tribesofmca", "weathered_limestone"));
        var bridge = Blocks.JUNGLE_PLANKS.defaultBlockState();
        var sub = (limestone != null ? limestone : Blocks.SMOOTH_SANDSTONE).defaultBlockState();
        for (var route : routes) {
            boolean isSacbe = route[0] == 1;
            for (int i = 1; i + 3 < route.length; i += 2) {
                int dx = route[i + 2] - route[i], dz = route[i + 3] - route[i + 1];
                int steps = Math.max(Math.abs(dx), Math.abs(dz));
                for (int step = 0; step <= steps; step++) {
                    int x = route[i] + (steps == 0 ? 0 : Math.round(dx * (float) step / steps));
                    int z = route[i + 1] + (steps == 0 ? 0 : Math.round(dz * (float) step / steps));
                    for (int side = -1; side <= 1; side++) {
                        boolean edge = isSacbe && Math.abs(side) == 1;
                        int px = x + (Math.abs(dz) >= Math.abs(dx) ? side : 0);
                        int pz = z + (Math.abs(dz) < Math.abs(dx) ? side : 0);
                        Block mat = isSacbe ? (edge && weathered != null ? weathered : (limestone != null ? limestone : Blocks.SMOOTH_SANDSTONE))
                            : (Math.floorMod(px * 19 + pz * 23, 5) == 0 ? Blocks.COARSE_DIRT : Blocks.PACKED_MUD);
                        AdaptiveTerrainHelper.paintCulturalRoadCell(level, clip, buildings, px, pz, mat.defaultBlockState(), bridge, sub);
                    }
                }
            }
        }
        AdaptiveTerrainHelper.connectExteriorRouteStarts(level, generator, clip, routes, 1, buildings, buildingFloorYs,
            Blocks.SANDSTONE_STAIRS.defaultBlockState(), sub, Blocks.PACKED_MUD.defaultBlockState());
    }
}
