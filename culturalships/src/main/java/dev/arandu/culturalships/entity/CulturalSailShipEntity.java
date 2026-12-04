package dev.arandu.culturalships.entity;

import com.talhanation.smallships.world.entity.ship.abilities.Sailable;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.vehicle.Boat;
import net.minecraft.world.level.Level;

/**
 * Pure wind-powered sailing vessel implementing Sailable.
 */
public abstract class CulturalSailShipEntity extends CulturalShipEntity implements Sailable {
    protected CulturalSailShipEntity(EntityType<? extends Boat> entityType, Level level, String shipId) {
        super(entityType, level, shipId);
    }
}
