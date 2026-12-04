package dev.arandu.tribes;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.levelgen.structure.BoundingBox;

/** Perimeter wall piece capable of testing whether a position lies inside its protected enclosure. */
public interface WalledPerimeterPiece {
    boolean containsInsideWall(BlockPos pos);
    BoundingBox wallProtectionBounds();
}
