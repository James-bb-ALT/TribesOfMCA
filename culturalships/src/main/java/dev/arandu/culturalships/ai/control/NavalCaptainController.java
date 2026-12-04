package dev.arandu.culturalships.ai.control;

import com.talhanation.smallships.world.entity.ship.Ship;
import dev.arandu.culturalships.ai.model.NavigabilityProfile;
import dev.arandu.culturalships.ai.model.ShipControlCommand;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

/**
 * Executes high-level waypoint sailing/paddling for a single NPC-captained vessel,
 * including stall detection, brief astern backing recovery, arrival braking, and safe disembarking.
 */
public final class NavalCaptainController {
    private final List<Vec3> waypoints = new ArrayList<>();
    private int currentWaypointIndex;
    private int stuckTicks;
    private int backingTicks;
    private double lastCheckX;
    private double lastCheckZ;
    private long lastProgressCheckTick = -1L;
    private NavalSteeringController.SpeedRegime speedRegime = NavalSteeringController.SpeedRegime.CRUISE;

    public void setRoute(List<Vec3> route, NavalSteeringController.SpeedRegime regime) {
        this.waypoints.clear();
        if (route != null) {
            this.waypoints.addAll(route);
        }
        this.currentWaypointIndex = 0;
        this.stuckTicks = 0;
        this.backingTicks = 0;
        this.lastProgressCheckTick = -1L;
        this.speedRegime = regime != null ? regime : NavalSteeringController.SpeedRegime.CRUISE;
    }

    public List<Vec3> waypoints() {
        return List.copyOf(this.waypoints);
    }

    public int currentWaypointIndex() {
        return this.currentWaypointIndex;
    }

    public boolean hasActiveRoute() {
        return !this.waypoints.isEmpty() && this.currentWaypointIndex < this.waypoints.size();
    }

    public boolean isStuckSeverely() {
        return this.stuckTicks > 140;
    }

    public void resetStuck() {
        this.stuckTicks = 0;
        this.backingTicks = 0;
    }

    public @Nullable Vec3 currentTarget() {
        if (!hasActiveRoute()) {
            return null;
        }
        return this.waypoints.get(this.currentWaypointIndex);
    }

    /**
     * Advance steering along active waypoints. Returns true once final waypoint is reached and settled.
     */
    public boolean tickNavigation(
        Ship ship,
        Mob captain,
        NavigabilityProfile profile,
        Vec3 avoidanceVec,
        double finalTolerance,
        long gameTime
    ) {
        if (!hasActiveRoute()) {
            ShipControlAdapter.releaseAllControls(ship);
            return true;
        }

        if (captain != null && captain.getVehicle() != ship) {
            if (!ShipControlAdapter.tryBoardNpc(ship, captain, true)) {
                ShipControlAdapter.releaseAllControls(ship);
                return false;
            }
        }

        // Stall monitor sampled every 20 ticks
        if (this.lastProgressCheckTick < 0) {
            this.lastProgressCheckTick = gameTime;
            this.lastCheckX = ship.getX();
            this.lastCheckZ = ship.getZ();
        } else if (gameTime - this.lastProgressCheckTick >= 20L) {
            double moved = Math.hypot(ship.getX() - this.lastCheckX, ship.getZ() - this.lastCheckZ);
            this.lastCheckX = ship.getX();
            this.lastCheckZ = ship.getZ();
            this.lastProgressCheckTick = gameTime;
            double minMove = (ship instanceof com.talhanation.smallships.world.entity.ship.abilities.Sailable s && s.getSailState() == 0) ? 0.14 : 0.35;
            if (moved < minMove && !this.waypoints.isEmpty()) {
                this.stuckTicks += 20;
                if (this.stuckTicks >= 80 && this.backingTicks == 0) {
                    this.backingTicks = 30;
                }
            } else {
                this.stuckTicks = Math.max(0, this.stuckTicks - 10);
            }
        }

        if (this.backingTicks > 0) {
            this.backingTicks--;
            float reverseSteer = (this.stuckTicks % 80 < 40) ? 1.0F : -1.0F;
            ShipControlAdapter.applyCommand(ship, new ShipControlCommand(ship.getYRot(), -0.6F, reverseSteer, false, (byte) 0, false, false));
            return false;
        }

        Vec3 target = this.waypoints.get(this.currentWaypointIndex);
        boolean isFinal = this.currentWaypointIndex >= this.waypoints.size() - 1;
        double intermediateTol = Math.max(2.8, profile.hullWidth() * 1.15);
        double tol = isFinal ? Math.max(1.8, finalTolerance) : intermediateTol;

        NavalSteeringController.SteeringResult result = NavalSteeringController.compute(
            ship.getX(),
            ship.getZ(),
            ship.getYRot(),
            ship.getRotSpeed(),
            ship.getSpeed(),
            target.x,
            target.z,
            avoidanceVec.x,
            avoidanceVec.z,
            profile,
            this.speedRegime,
            isFinal,
            tol
        );

        if (!isFinal && result.distanceToTarget() <= tol) {
            this.currentWaypointIndex++;
            this.stuckTicks = 0;
            return tickNavigation(ship, captain, profile, avoidanceVec, finalTolerance, gameTime);
        }

        ShipControlAdapter.applyCommand(ship, result.command());
        return isFinal && result.arrived();
    }
}
