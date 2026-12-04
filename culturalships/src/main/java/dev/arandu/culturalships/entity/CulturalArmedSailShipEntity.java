package dev.arandu.culturalships.entity;

import com.talhanation.smallships.world.entity.ship.abilities.Cannonable;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.vehicle.Boat;
import net.minecraft.world.level.Level;

import java.util.List;

/**
 * Armed sailing warship (e.g. Pirate Sloop, Schooner, Brigantine, Frigate) supporting deck cannons.
 */
public abstract class CulturalArmedSailShipEntity extends CulturalSailShipEntity implements Cannonable {
    protected CulturalArmedSailShipEntity(EntityType<? extends Boat> entityType, Level level, String shipId) {
        super(entityType, level, shipId);
    }

    @Override
    public Cannonable.CannonPosition getCannonPosition(int index) {
        List<Cannonable.CannonPosition> positions = this.getDefinition().cannonPositions();
        return positions.get(Math.max(0, Math.min(index, positions.size() - 1)));
    }

    @Override
    public double getCannonAimY() {
        return this.getDefinition().cannonAimY();
    }

    @Override
    public byte getMaxCannonPerSide() {
        return this.getDefinition().maxCannonsPerSide();
    }
}
