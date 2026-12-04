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
import net.minecraft.world.level.block.FenceGateBlock;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.StructurePiece;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceSerializationContext;
import net.minecraftforge.registries.ForgeRegistries;

/** Terrain-adaptive Nordic earth-and-timber palisade with stone base, sharpened posts and shields. */
final class NordicPalisadePiece extends StructurePiece implements WalledPerimeterPiece {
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

    NordicPalisadePiece(int cx, int cy, int cz, int rx, int rz, BoundingBox gateOpening) {
        this(cx, cy, cz, rx, rz, gateOpening, java.util.List.of());
    }

    NordicPalisadePiece(int cx, int cy, int cz, int rx, int rz, BoundingBox gateOpening, java.util.List<BoundingBox> protectedBuildings) {
        super(NordicSettlement.PALISADE.get(), 0,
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

    NordicPalisadePiece(StructurePieceSerializationContext context, CompoundTag tag) {
        super(NordicSettlement.PALISADE.get(), tag);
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
        Block stoneBase = block("stone_foundation");
        Block log = block("palisade_log");
        Block spike = block("palisade_spike");
        Block brace = block("norse_diagonal_brace");
        Block shield = block("norse_round_shield");
        Block gate = block("palisade_gate");
        if (log == null || spike == null) return;
        Block foundation = stoneBase != null ? stoneBase : Blocks.COBBLESTONE;

        // Only add fallback open fence gates if no real rev21_timber_gate house was placed.
        if (gate instanceof FenceGateBlock && gateOpening.getXSpan() <= 10) {
            int gateZ = cz + rz;
            for (int gateX = cx - 1; gateX <= cx + 1; gateX++) {
                if (gateX < clip.minX() || gateX > clip.maxX() || gateZ < clip.minZ() || gateZ > clip.maxZ()) continue;
                int ground = findGround(level, gateX, gateZ);
                if (ground == Integer.MIN_VALUE) continue;
                BlockPos gatePos = new BlockPos(gateX, ground + 1, gateZ);
                if (clip.isInside(gatePos) && level.getBlockState(gatePos).isAir()) {
                    level.setBlock(gatePos, gate.defaultBlockState()
                        .setValue(FenceGateBlock.FACING, Direction.SOUTH)
                        .setValue(FenceGateBlock.OPEN, true), 2);
                }
            }
        }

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

                for (int i = 0; i < 16; i++) {
                    var below = new BlockPos(x, ground - i, z);
                    if (!clip.isInside(below)) break;
                    var s = level.getBlockState(below);
                    if (i == 0 || s.isAir() || s.is(BlockTags.REPLACEABLE) || !s.getFluidState().isEmpty()) {
                        level.setBlock(below, foundation.defaultBlockState(), 2);
                    } else {
                        break;
                    }
                }
                for (int dy = 1; dy <= 3; dy++) {
                    var p = new BlockPos(x, ground + dy, z);
                    if (clip.isInside(p)) level.setBlock(p, log.defaultBlockState(), 2);
                }
                var top = new BlockPos(x, ground + 4, z);
                if (clip.isInside(top)) level.setBlock(top, spike.defaultBlockState(), 2);

                if (brace != null && ((x + z) & 3) == 0) {
                    Direction inward = Math.abs(nx) > Math.abs(nz)
                        ? (nx > 0 ? Direction.WEST : Direction.EAST)
                        : (nz > 0 ? Direction.NORTH : Direction.SOUTH);
                    var inner = new BlockPos(x + inward.getStepX(), ground + 1, z + inward.getStepZ());
                    if (clip.isInside(inner) && level.getBlockState(inner).isAir()) {
                        level.setBlock(inner, brace.defaultBlockState().setValue(HorizontalDirectionalBlock.FACING, inward), 2);
                    }
                    if (shield != null && ((x + z) & 7) == 0) {
                        var outer = new BlockPos(x - inward.getStepX(), ground + 2, z - inward.getStepZ());
                        if (clip.isInside(outer) && level.getBlockState(outer).isAir()) {
                            level.setBlock(outer, shield.defaultBlockState().setValue(HorizontalDirectionalBlock.FACING, inward.getOpposite()), 2);
                        }
                    }
                }
            }
        }
    }

    private static int findGround(WorldGenLevel level, int x, int z) {
        int top = level.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, x, z) - 1;
        for (int y = top; y > top - 24; y--) {
            var s = level.getBlockState(new BlockPos(x, y, z));
            if (!s.getFluidState().isEmpty()) return Integer.MIN_VALUE;
            if (!s.isAir() && !s.is(BlockTags.LOGS) && !s.is(BlockTags.LEAVES) && !s.is(BlockTags.REPLACEABLE)) {
                return y;
            }
        }
        return Integer.MIN_VALUE;
    }

    private static Block block(String name) {
        return ForgeRegistries.BLOCKS.getValue(new ResourceLocation("tribesofmca", name));
    }
}
