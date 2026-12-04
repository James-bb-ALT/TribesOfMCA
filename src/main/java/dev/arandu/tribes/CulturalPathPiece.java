package dev.arandu.tribes;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.ChunkPos;

/** Shared post-decoration vegetation clearing contract for all cultural path pieces. */
interface CulturalPathPiece {
    void finishVegetation(ServerLevel level, ChunkPos chunk);
}
