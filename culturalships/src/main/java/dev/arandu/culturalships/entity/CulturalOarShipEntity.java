package dev.arandu.culturalships.entity;

import com.talhanation.smallships.world.entity.ship.abilities.Paddleable;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.vehicle.Boat;
import net.minecraft.world.level.Level;

/**
 * Pure oar/paddle vessel (does NOT implement Sailable so sails, wind penalties, and wool repair do not apply).
 */
public abstract class CulturalOarShipEntity extends CulturalShipEntity implements Paddleable {
    protected CulturalOarShipEntity(EntityType<? extends Boat> entityType, Level level, String shipId) {
        super(entityType, level, shipId);
    }
}
