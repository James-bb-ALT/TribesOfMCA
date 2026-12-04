package dev.arandu.tribes.landtravel.transport;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Mob;
import org.jetbrains.annotations.Nullable;

/**
 * Isolated SPI contract for overland transport modes (Pedestrian, Vanilla Horses/Mules,
 * Icy's Better Horses mounts/carts, and AstikorCarts Redux wagons/supply carts).
 */
public interface TransportProvider {
    enum TransportClass {
        PEDESTRIAN(1.0, 27, "PEDESTRIAN"),
        PACK_ANIMAL(1.20, 54, "PACK_ANIMAL"),
        LIGHT_MOUNT(1.45, 27, "MOUNTED_RIDER"),
        LIGHT_CART(1.22, 108, "LIGHT_CART"),
        HEAVY_WAGON(1.08, 216, "HEAVY_WAGON");

        public final double speedFactor;
        public final int cargoSlotCapacity;
        public final String navigabilityProfileId;

        TransportClass(double speedFactor, int cargoSlotCapacity, String navigabilityProfileId) {
            this.speedFactor = speedFactor;
            this.cargoSlotCapacity = cargoSlotCapacity;
            this.navigabilityProfileId = navigabilityProfileId;
        }
    }

    String providerId();
    boolean isAvailable();
    TransportClass transportClass();

    /**
     * Spawns or binds an appropriate mount/cart cleanly on the dedicated server without FakePlayer hacks.
     */
    @Nullable Entity spawnTransportUnit(ServerLevel level, BlockPos pos, String cultureId, boolean preferDraft);

    /**
     * Checks whether the pulling animal can safely hitch a cart (verifying mutual exclusion across Icy & Astikor).
     */
    boolean canHitch(Entity horseOrMount, @Nullable Entity existingCart);

    boolean hitch(Entity horseOrMount, Entity cart);
    void unhitch(Entity horseOrMount, Entity cart);
}
