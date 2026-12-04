package dev.arandu.culturalships.ai.navigation;

import com.talhanation.smallships.world.entity.ship.Ship;
import com.talhanation.smallships.world.entity.ship.abilities.Cannonable;
import com.talhanation.smallships.world.entity.ship.abilities.Sailable;
import dev.arandu.culturalships.ai.model.NavigabilityProfile;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayList;
import java.util.List;

/**
 * Local vessel & obstacle perception scanning world ships/hazards cleanly without peeking foreign inventory.
 */
public final class NavalPerceptionSystem {
    private NavalPerceptionSystem() {
    }

    public static NavalCollisionAvoidance.AvoidanceResult scanLocalEnvironment(
        Ship self,
        WaterGridView grid,
        NavigabilityProfile profile,
        String selfFactionId,
        double scanRange
    ) {
        if (self == null || self.level().isClientSide()) {
            return NavalCollisionAvoidance.AvoidanceResult.CLEAR;
        }
        double range = Math.max(12.0, Math.min(72.0, scanRange));
        AABB box = self.getBoundingBox().inflate(range, 8.0, range);
        List<NavalCollisionAvoidance.PerceivedVessel> nearby = new ArrayList<>();
        for (Ship other : self.level().getEntitiesOfClass(Ship.class, box)) {
            if (other == self || other.isSunken() || other.isSinking()) {
                continue;
            }
            if (self.distanceToSqr(other) > range * range) {
                continue;
            }
            Vec3 vel = other.getDeltaMovement();
            String otherFaction = other.getPersistentData().getString("cultural_faction_id");
            boolean playerDriven = other.getDriverAnySide() != null;
            boolean hasSails = other instanceof Sailable;
            boolean armed = other instanceof Cannonable c && c.getCannonCount() > 0;
            double otherLen = Math.max(3.5, other.getBbWidth() * 2.5);
            nearby.add(new NavalCollisionAvoidance.PerceivedVessel(
                other.getUUID(),
                other.getX(),
                other.getZ(),
                vel.x,
                vel.z,
                other.getYRot(),
                otherLen,
                other.getBbWidth(),
                otherFaction,
                hasSails,
                armed,
                playerDriven
            ));
        }

        Vec3 shoreAvoid = NavalCollisionAvoidance.sampleShoreAvoidance(self.getX(), self.getZ(), self.getYRot(), grid, profile);
        NavalCollisionAvoidance.AvoidanceResult shipAvoid = NavalCollisionAvoidance.computeVesselSeparation(
            self.getUUID(), self.getX(), self.getZ(), self.getDeltaMovement().x, self.getDeltaMovement().z,
            self.getYRot(), profile, nearby
        );

        Vec3 combined = shoreAvoid.add(shipAvoid.avoidanceVector());
        if (combined.lengthSqr() > 2.25) {
            combined = combined.normalize().scale(1.5);
        }
        return new NavalCollisionAvoidance.AvoidanceResult(combined, shipAvoid.yieldInChannel(), shipAvoid.imminentCollision(), nearby);
    }
}
