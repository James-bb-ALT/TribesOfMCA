package dev.arandu.tribes;

import dev.arandu.tribes.politics.WalledVillageZone;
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
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.StructurePiece;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceSerializationContext;
import net.minecraftforge.registries.ForgeRegistries;

/** Terrain-adaptive Hausa mudbrick city wall with buttresses, parapets and zankwaye pinnacles. */
final class HausaWallPiece extends StructurePiece implements WalledPerimeterPiece {
    private final int cx, cy, cz, rx, rz;
    private final BoundingBox gateOpening;
    private final java.util.List<BoundingBox> protectedBuildings = new java.util.ArrayList<>();

    @Override
    public boolean containsInsideWall(BlockPos pos) {
        return WalledVillageZone.isInsideWall(cx, cz, rx, rz, boundingBox.minY(), boundingBox.maxY(),
            pos.getX(), pos.getY(), pos.getZ());
    }

    @Override
    public BoundingBox wallProtectionBounds() {
        return boundingBox;
    }

    HausaWallPiece(int cx, int cy, int cz, int rx, int rz, BoundingBox gateOpening) {
        this(cx, cy, cz, rx, rz, gateOpening, java.util.List.of());
    }

    HausaWallPiece(int cx, int cy, int cz, int rx, int rz, BoundingBox gateOpening, java.util.List<BoundingBox> protectedBuildings) {
        super(HausaSettlement.WALL.get(), 0,
            new BoundingBox(
                Math.min(cx - rx - 4, gateOpening.minX() - 3), cy - 16,
                Math.min(cz - rz - 4, gateOpening.minZ() - 3),
                Math.max(cx + rx + 4, gateOpening.maxX() + 3), cy + 24,
                Math.max(cz + rz + 4, gateOpening.maxZ() + 3)));
        this.cx = cx;
        this.cy = cy;
        this.cz = cz;
        this.rx = rx;
        this.rz = rz;
        this.gateOpening = gateOpening;
        if (protectedBuildings != null) this.protectedBuildings.addAll(protectedBuildings);
    }

    HausaWallPiece(StructurePieceSerializationContext context, CompoundTag tag) {
        super(HausaSettlement.WALL.get(), tag);
        cx = tag.getInt("CX");
        cy = tag.getInt("CY");
        cz = tag.getInt("CZ");
        rx = tag.getInt("RX");
        rz = tag.getInt("RZ");
        int[] g = tag.getIntArray("Gate");
        gateOpening = new BoundingBox(g[0], g[1], g[2], g[3], g[4], g[5]);
        if (tag.contains("Prot", 9)) {
            for (var v : tag.getList("Prot", 11)) {
                int[] b = ((net.minecraft.nbt.IntArrayTag) v).getAsIntArray();
                protectedBuildings.add(new BoundingBox(b[0], b[1], b[2], b[3], b[4], b[5]));
            }
        }
    }

    @Override
    protected void addAdditionalSaveData(StructurePieceSerializationContext context, CompoundTag tag) {
        tag.putInt("CX", cx);
        tag.putInt("CY", cy);
        tag.putInt("CZ", cz);
        tag.putInt("RX", rx);
        tag.putInt("RZ", rz);
        tag.putIntArray("Gate", new int[]{gateOpening.minX(), gateOpening.minY(), gateOpening.minZ(),
            gateOpening.maxX(), gateOpening.maxY(), gateOpening.maxZ()});
        var prot = new net.minecraft.nbt.ListTag();
        for (var b : protectedBuildings) {
            prot.add(new net.minecraft.nbt.IntArrayTag(new int[]{b.minX(), b.minY(), b.minZ(), b.maxX(), b.maxY(), b.maxZ()}));
        }
        tag.put("Prot", prot);
    }

    @Override
    public void postProcess(WorldGenLevel level, StructureManager manager, ChunkGenerator generator,
                            RandomSource random, BoundingBox clip, ChunkPos chunk, BlockPos pivot) {
        Block bricks = block("adobe_bricks");
        Block adobe = block("adobe_block");
        Block parapet = block("adobe_parapet");
        Block pinnacle = block("hausa_pinnacle");
        Block buttress = block("adobe_buttress");
        if (bricks == null || adobe == null || parapet == null || pinnacle == null || buttress == null) return;

        int minLoopX = Math.min(cx - rx - 1, gateOpening.minX() - 2);
        int maxLoopX = Math.max(cx + rx + 1, gateOpening.maxX() + 2);
        int minLoopZ = Math.min(cz - rz - 1, gateOpening.minZ() - 2);
        int maxLoopZ = Math.max(cz + rz + 1, gateOpening.maxZ() + 2);
        for (int x = minLoopX; x <= maxLoopX; x++) {
            for (int z = minLoopZ; z <= maxLoopZ; z++) {
                if (x < clip.minX() || x > clip.maxX() || z < clip.minZ() || z > clip.maxZ()) continue;
                if (!WalledVillageZone.isWallOrGateWing(cx, cz, rx, rz,
                        gateOpening.minX(), gateOpening.maxX(), gateOpening.minZ(), gateOpening.maxZ(), x, z)) {
                    continue;
                }
                boolean touchesBuilding = false;
                for (var b : protectedBuildings) {
                    if (x >= b.minX() - 1 && x <= b.maxX() + 1 && z >= b.minZ() - 1 && z <= b.maxZ() + 1) {
                        touchesBuilding = true;
                        break;
                    }
                }
                if (touchesBuilding) continue;
                double nx = (x - cx) / (double) rx;
                double nz = (z - cz) / (double) rz;

                int ground = findGround(level, x, z);
                if (ground == Integer.MIN_VALUE) continue;

                var scan = new BoundingBox(x, ground + 1, z, x, ground + 8, z);
                TreeConflictResolver.clearConflictingTrees(level, scan, clip, java.util.List.of());
                TreeConflictResolver.clearUndergrowthOnly(level, scan, clip);

                for (int y = ground - 2; y <= ground; y++) {
                    var pos = new BlockPos(x, y, z);
                    if (clip.isInside(pos)) level.setBlock(pos, bricks.defaultBlockState(), 2);
                }

                int height = 4 + (Math.floorMod(x * 7 + z * 11, 5) == 0 ? 1 : 0);
                for (int dy = 1; dy <= height; dy++) {
                    var pos = new BlockPos(x, ground + dy, z);
                    if (clip.isInside(pos)) level.setBlock(pos, (dy <= 2 ? bricks : adobe).defaultBlockState(), 2);
                }
                Direction outward = Math.abs(nx) > Math.abs(nz)
                    ? (nx > 0 ? Direction.EAST : Direction.WEST)
                    : (nz > 0 ? Direction.SOUTH : Direction.NORTH);
                var topPos = new BlockPos(x, ground + height + 1, z);
                if (clip.isInside(topPos)) {
                    if (Math.floorMod(x + z, 4) == 0) {
                        level.setBlock(topPos, pinnacle.defaultBlockState(), 2);
                    } else {
                        level.setBlock(topPos, parapet.defaultBlockState().setValue(HorizontalDirectionalBlock.FACING, outward), 2);
                    }
                }
                if (Math.floorMod(x * 3 + z * 5, 7) == 0) {
                    var butPos = new BlockPos(x + outward.getStepX(), ground + 1, z + outward.getStepZ());
                    if (clip.isInside(butPos) && level.getBlockState(butPos).isAir()) {
                        level.setBlock(butPos, buttress.defaultBlockState().setValue(HorizontalDirectionalBlock.FACING, outward.getOpposite()), 2);
                    }
                }
            }
        }
    }

    private static Block block(String name) {
        return ForgeRegistries.BLOCKS.getValue(new ResourceLocation("tribesofmca", name));
    }

    private static int findGround(WorldGenLevel level, int x, int z) {
        int top = level.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, x, z) - 1;
        for (int y = top; y > top - 24; y--) {
            var s = level.getBlockState(new BlockPos(x, y, z));
            if (!s.getFluidState().isEmpty()) return Integer.MIN_VALUE;
            if (s.is(BlockTags.LOGS) || s.is(BlockTags.LEAVES) || !s.canOcclude()) continue;
            return y;
        }
        return Integer.MIN_VALUE;
    }
}
