package dev.arandu.tribes;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.StructurePiece;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceSerializationContext;

/** Lightweight ocean encounter marker replaced at runtime with a real CulturalShips/SmallShips vessel and Pirate crew. */
final class PirateRealShipPiece extends StructurePiece {
    private final int cx, seaY, cz;

    PirateRealShipPiece(int cx, int seaY, int cz) {
        super(PirateSettlement.REAL_SHIP.get(), 0, new BoundingBox(cx - 8, seaY - 2, cz - 8, cx + 8, seaY + 8, cz + 8));
        this.cx = cx;
        this.seaY = seaY;
        this.cz = cz;
    }

    PirateRealShipPiece(StructurePieceSerializationContext context, CompoundTag tag) {
        super(PirateSettlement.REAL_SHIP.get(), tag);
        this.cx = tag.getInt("CX");
        this.seaY = tag.getInt("SeaY");
        this.cz = tag.getInt("CZ");
    }

    @Override
    protected void addAdditionalSaveData(StructurePieceSerializationContext context, CompoundTag tag) {
        tag.putInt("CX", cx);
        tag.putInt("SeaY", seaY);
        tag.putInt("CZ", cz);
    }

    @Override
    public void postProcess(WorldGenLevel level, StructureManager manager, ChunkGenerator generator,
                            RandomSource random, BoundingBox clip, ChunkPos chunk, BlockPos pivot) {
        // Real ship entity + crew are spawned safely on main server thread when a player approaches.
    }

    BlockPos anchor() {
        return new BlockPos(cx, seaY, cz);
    }
}
