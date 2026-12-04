package dev.arandu.tribes;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.IntArrayTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.StructurePiece;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceSerializationContext;

/** Hierarchical Nordic cobblestone-gravel main roads and packed-earth secondary lanes. */
final class NordicPathPiece extends StructurePiece implements CulturalPathPiece {
    private final List<int[]> routes = new ArrayList<>();
    private final List<BoundingBox> houses = new ArrayList<>();
    private final List<Integer> houseFloorYs = new ArrayList<>();

    NordicPathPiece(int x, int y, int z, List<int[]> routes, List<BoundingBox> houses) {
        this(x, y, z, routes, houses, defaultFloorYs(houses));
    }

    NordicPathPiece(int x, int y, int z, List<int[]> routes, List<BoundingBox> houses, int[] floorYs) {
        super(NordicSettlement.PATH.get(), 0, new BoundingBox(x - 84, y - 16, z - 84, x + 84, y + 32, z + 84));
        this.routes.addAll(routes);
        this.houses.addAll(houses);
        for (int fy : floorYs) this.houseFloorYs.add(fy);
    }

    private static int[] defaultFloorYs(List<BoundingBox> boxes) {
        int[] out = new int[boxes.size()];
        for (int i = 0; i < boxes.size(); i++) out[i] = boxes.get(i).minY() + 2;
        return out;
    }

    NordicPathPiece(StructurePieceSerializationContext context, CompoundTag tag) {
        super(NordicSettlement.PATH.get(), tag);
        for (var value : tag.getList("Routes", 11)) routes.add(((IntArrayTag) value).getAsIntArray());
        for (var value : tag.getList("Houses", 11)) {
            int[] b = ((IntArrayTag) value).getAsIntArray();
            houses.add(new BoundingBox(b[0], b[1], b[2], b[3], b[4], b[5]));
        }
        if (tag.contains("HouseFloorYs", 11)) {
            for (int fy : tag.getIntArray("HouseFloorYs")) houseFloorYs.add(fy);
        }
        while (houseFloorYs.size() < houses.size()) {
            houseFloorYs.add(houses.get(houseFloorYs.size()).minY() + 2);
        }
    }

    @Override
    protected void addAdditionalSaveData(StructurePieceSerializationContext context, CompoundTag tag) {
        var paths = new ListTag();
        for (var r : routes) paths.add(new IntArrayTag(r));
        tag.put("Routes", paths);
        var boxes = new ListTag();
        for (var b : houses) boxes.add(new IntArrayTag(new int[]{b.minX(), b.minY(), b.minZ(), b.maxX(), b.maxY(), b.maxZ()}));
        tag.put("Houses", boxes);
        tag.putIntArray("HouseFloorYs", houseFloorYs.stream().mapToInt(Integer::intValue).toArray());
    }

    @Override
    public void finishVegetation(ServerLevel level, ChunkPos chunk) {
        AdaptiveTerrainHelper.finishPathVegetation(level, chunk, routes, 0, houses);
    }

    @Override
    public void postProcess(WorldGenLevel level, StructureManager manager, ChunkGenerator generator,
                            RandomSource random, BoundingBox clip, ChunkPos chunk, BlockPos pivot) {
        var bridge = Blocks.SPRUCE_PLANKS.defaultBlockState();
        var sub = Blocks.COBBLESTONE.defaultBlockState();
        for (int idx = 0; idx < routes.size(); idx++) {
            int[] route = routes.get(idx);
            boolean primary = idx <= 1;
            for (int i = 0; i + 3 < route.length; i += 2) {
                int dx = route[i + 2] - route[i], dz = route[i + 3] - route[i + 1];
                int steps = Math.max(Math.abs(dx), Math.abs(dz));
                for (int step = 0; step <= steps; step++) {
                    int x = route[i] + (steps == 0 ? 0 : Math.round(dx * (float) step / steps));
                    int z = route[i + 1] + (steps == 0 ? 0 : Math.round(dz * (float) step / steps));
                    for (int side = -1; side <= 1; side++) {
                        int px = x + (Math.abs(dz) >= Math.abs(dx) ? side : 0);
                        int pz = z + (Math.abs(dz) < Math.abs(dx) ? side : 0);
                        boolean spine = primary && side == 0;
                        var surface = (spine
                            ? (Math.floorMod(px * 13 + pz * 7, 3) == 0 ? Blocks.COBBLESTONE : Blocks.GRAVEL)
                            : (Math.floorMod(px * 13 + pz * 7, 3) == 0 ? Blocks.COARSE_DIRT : Blocks.PACKED_MUD)).defaultBlockState();
                        AdaptiveTerrainHelper.paintCulturalRoadCell(level, clip, houses, px, pz, surface, bridge, sub);
                    }
                }
            }
        }
        AdaptiveTerrainHelper.connectExteriorRouteStarts(level, generator, clip, routes, 0, houses, houseFloorYs,
            Blocks.COBBLESTONE_STAIRS.defaultBlockState(), sub, Blocks.GRAVEL.defaultBlockState());
    }
}
