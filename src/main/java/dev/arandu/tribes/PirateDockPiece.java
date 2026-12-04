package dev.arandu.tribes;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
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

/** Modular shoreline quay and seaward wooden finger piers with submerged pilings and mooring posts. */
final class PirateDockPiece extends StructurePiece {
    private final int cx, seaY, cz, quayFwd;
    private final Direction seaward;
    private final java.util.List<BoundingBox> buildings = new java.util.ArrayList<>();

    PirateDockPiece(int cx, int seaY, int cz, Direction seaward, int quayFwd, java.util.List<BoundingBox> buildings) {
        super(PirateSettlement.DOCK.get(), 0,
            new BoundingBox(cx - 80, seaY - 16, cz - 80, cx + 80, seaY + 12, cz + 80));
        this.cx = cx;
        this.seaY = seaY;
        this.cz = cz;
        this.seaward = seaward;
        this.quayFwd = quayFwd;
        this.buildings.addAll(buildings);
    }

    PirateDockPiece(StructurePieceSerializationContext context, CompoundTag tag) {
        super(PirateSettlement.DOCK.get(), tag);
        cx = tag.getInt("CX");
        seaY = tag.getInt("SeaY");
        cz = tag.getInt("CZ");
        seaward = Direction.from3DDataValue(tag.getInt("Seaward"));
        quayFwd = tag.contains("QuayFwd") ? tag.getInt("QuayFwd") : 22;
        for (var value : tag.getList("Buildings", 11)) {
            int[] b = ((net.minecraft.nbt.IntArrayTag) value).getAsIntArray();
            buildings.add(new BoundingBox(b[0], b[1], b[2], b[3], b[4], b[5]));
        }
    }

    @Override
    protected void addAdditionalSaveData(StructurePieceSerializationContext context, CompoundTag tag) {
        tag.putInt("CX", cx);
        tag.putInt("SeaY", seaY);
        tag.putInt("CZ", cz);
        tag.putInt("Seaward", seaward.get3DDataValue());
        tag.putInt("QuayFwd", quayFwd);
        var boxes = new net.minecraft.nbt.ListTag();
        for (var b : buildings) {
            boxes.add(new net.minecraft.nbt.IntArrayTag(new int[]{b.minX(), b.minY(), b.minZ(), b.maxX(), b.maxY(), b.maxZ()}));
        }
        tag.put("Buildings", boxes);
    }

    Direction seaward() {
        return seaward;
    }

    BlockPos mooredShipSpot() {
        int fx = seaward.getStepX(), fz = seaward.getStepZ();
        int rx = -fz, rz = fx;
        int wx = cx + fx * (quayFwd + 16) + rx * 8;
        int wz = cz + fz * (quayFwd + 16) + rz * 8;
        return new BlockPos(wx, seaY, wz);
    }

    private boolean overlapsBuilding(int x, int z) {
        for (var b : buildings) {
            if (x >= b.minX() - 1 && x <= b.maxX() + 1 && z >= b.minZ() - 1 && z <= b.maxZ() + 1) return true;
        }
        return false;
    }

    @Override
    public void postProcess(WorldGenLevel level, StructureManager manager, ChunkGenerator generator,
                            RandomSource random, BoundingBox clip, ChunkPos chunk, BlockPos pivot) {
        Block planks = block("dock_planks", Blocks.OAK_PLANKS);
        Block pillar = block("dock_support_pillar", Blocks.DARK_OAK_LOG);
        Block post = block("dock_mooring_post", Blocks.OAK_FENCE);
        Block barrel = block("cargo_barrel", Blocks.BARREL);
        Block rope = block("rope_coil", Blocks.HAY_BLOCK);

        int fx = seaward.getStepX(), fz = seaward.getStepZ();
        int rx = -fz, rz = fx;
        int deckY = seaY + 1;

        // Shoreline quay promenade anchored to detected shoreline (quayFwd..quayFwd+4)
        for (int side = -28; side <= 22; side++) {
            for (int fwd = quayFwd; fwd <= quayFwd + 4; fwd++) {
                int wx = cx + fx * fwd + rx * side;
                int wz = cz + fz * fwd + rz * side;
                if (overlapsBuilding(wx, wz)) continue;
                placeDeckTile(level, clip, wx, deckY, wz, planks, pillar,
                    (Math.abs(side) % 6 == 0) && (fwd == quayFwd || fwd == quayFwd + 4));
            }
        }
        // Three finger piers extending into navigable water
        for (int pierSide : new int[]{-16, 0, 16}) {
            int pierLen = quayFwd + (pierSide == 0 ? 22 : 16);
            for (int fwd = quayFwd + 5; fwd <= pierLen; fwd++) {
                for (int w = -2; w <= 2; w++) {
                    int wx = cx + fx * fwd + rx * (pierSide + w);
                    int wz = cz + fz * fwd + rz * (pierSide + w);
                    if (overlapsBuilding(wx, wz)) continue;
                    boolean isPiling = (Math.abs(w) == 2) && (fwd % 5 == 1);
                    placeDeckTile(level, clip, wx, deckY, wz, planks, pillar, isPiling);
                    if (isPiling && clip.isInside(new BlockPos(wx, deckY + 1, wz))) {
                        level.setBlock(new BlockPos(wx, deckY + 1, wz), post.defaultBlockState(), 2);
                    }
                }
            }
            int tipX = cx + fx * (pierLen - 1) + rx * (pierSide + 1);
            int tipZ = cz + fz * (pierLen - 1) + rz * (pierSide + 1);
            if (!overlapsBuilding(tipX, tipZ)) {
                var propPos = new BlockPos(tipX, deckY + 1, tipZ);
                if (clip.isInside(propPos)) {
                    level.setBlock(propPos, (pierSide == 0 ? rope : barrel).defaultBlockState(), 2);
                }
            }
        }
    }

    private static void placeDeckTile(WorldGenLevel level, BoundingBox clip, int x, int y, int z,
                                      Block planks, Block pillar, boolean piling) {
        var pos = new BlockPos(x, y, z);
        if (!clip.isInside(pos)) return;
        level.setBlock(pos, planks.defaultBlockState(), 2);
        for (int dy = 1; dy <= 3; dy++) {
            var above = pos.above(dy);
            if (clip.isInside(above) && !level.getBlockState(above).isAir()) {
                level.setBlock(above, Blocks.AIR.defaultBlockState(), 2);
            }
        }
        if (piling) {
            for (int dy = 1; dy <= 14; dy++) {
                var below = pos.below(dy);
                if (!clip.isInside(below)) break;
                var s = level.getBlockState(below);
                if (s.isAir() || s.is(BlockTags.REPLACEABLE) || !s.getFluidState().isEmpty()) {
                    level.setBlock(below, pillar.defaultBlockState(), 2);
                } else {
                    break;
                }
            }
        }
    }

    private static Block block(String name, Block fallback) {
        Block b = ForgeRegistries.BLOCKS.getValue(new ResourceLocation("tribesofmca", name));
        return b != null ? b : fallback;
    }
}
