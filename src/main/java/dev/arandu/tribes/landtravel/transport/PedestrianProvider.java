package dev.arandu.tribes.landtravel.transport;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import org.jetbrains.annotations.Nullable;

/**
 * Guaranteed baseline pedestrian / porter fallback when mounts or carts are absent or paths are impassable.
 */
public final class PedestrianProvider implements TransportProvider {
    @Override public String providerId() { return "pedestrian_porter"; }
    @Override public boolean isAvailable() { return true; }
    @Override public TransportClass transportClass() { return TransportClass.PEDESTRIAN; }

    @Override
    public @Nullable Entity spawnTransportUnit(ServerLevel level, BlockPos pos, String cultureId, boolean preferDraft) {
        return null; // Porters walk on foot directly using MCA/Tribes escort NPCs
    }

    @Override public boolean canHitch(Entity horseOrMount, @Nullable Entity existingCart) { return false; }
    @Override public boolean hitch(Entity horseOrMount, Entity cart) { return false; }
    @Override public void unhitch(Entity horseOrMount, Entity cart) {}
}
