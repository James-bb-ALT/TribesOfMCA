package dev.arandu.culturalships.entity;

import com.talhanation.smallships.world.entity.ship.abilities.Paddleable;
import com.talhanation.smallships.world.entity.ship.abilities.Sailable;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.vehicle.Boat;
import net.minecraft.world.level.Level;

/**
 * Combined sail-and-oar vessel (e.g. Nordic Karvi, Snekkja, Longship) supporting both sails and oars.
 */
public abstract class CulturalOarSailShipEntity extends CulturalShipEntity implements Sailable, Paddleable {
    protected CulturalOarSailShipEntity(EntityType<? extends Boat> entityType, Level level, String shipId) {
        super(entityType, level, shipId);
    }
}
