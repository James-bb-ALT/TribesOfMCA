package dev.arandu.culturalships.ai.control;

import dev.arandu.culturalships.ai.model.NavigabilityProfile;
import dev.arandu.culturalships.ai.model.ShipControlCommand;

/**
 * Pure Java PD heading + speed governor converting target waypoint & collision avoidance vectors
 * into smooth, oscillation-free ShipControlCommand instructions for Small Ships.
 */
public final class NavalSteeringController {
    public enum SpeedRegime {
        CRUISE(1.0F),
        EXPLORE(0.75F),
        COASTAL_APPROACH(0.55F),
        DOCKING(0.30F),
        FISHING(0.25F),
        PURSUIT(1.0F),
        EVASION(1.0F),
        NARROW_CHANNEL(0.45F);

        private final float throttleScale;

        SpeedRegime(float throttleScale) {
            this.throttleScale = throttleScale;
        }

        public float throttleScale() {
            return this.throttleScale;
        }
    }

    public record SteeringResult(
        ShipControlCommand command,
        double distanceToTarget,
        boolean arrived
    ) {
    }

    private NavalSteeringController() {
    }

    private static double finalArrivalRadius(NavigabilityProfile profile) {
        return Math.max(3.5, profile.hullLength() * 0.5 + 1.0);
    }

    /**
     * Minecraft / Small Ships yaw convention verified against Kalkuel.calculateMotionX/Z:
     * vx = -sin(yawRad) * speed, vz = cos(yawRad) * speed -> yawDeg = atan2(-dx, dz).
     */
    public static float headingTo(double dx, double dz) {
        return (float) Math.toDegrees(Math.atan2(-dx, dz));
    }

    public static float wrapDegrees(float deg) {
        float wrapped = deg % 360.0F;
        if (wrapped >= 180.0F) {
            wrapped -= 360.0F;
        }
        if (wrapped < -180.0F) {
            wrapped += 360.0F;
        }
        return wrapped;
    }

    public static SteeringResult compute(
        double shipX,
        double shipZ,
        float currentYawDeg,
        float currentRotSpeed,
        double currentSpeed,
        double targetX,
        double targetZ,
        double avoidanceX,
        double avoidanceZ,
        NavigabilityProfile profile,
        SpeedRegime regime,
        boolean finalDestination,
        double arrivalTolerance
    ) {
        double dx = targetX - shipX;
        double dz = targetZ - shipZ;
        double dist = Math.hypot(dx, dz);

        if (finalDestination && dist <= Math.max(1.2, arrivalTolerance)) {
            if (Math.abs(currentSpeed) < 0.04) {
                return new SteeringResult(ShipControlCommand.idleAnchor(currentYawDeg), dist, true);
            }
            // Progressive braking: negative throttle momentarily slows residual glide if forward momentum high
            float brakeThrottle = currentSpeed > 0.12 ? -0.35F : 0.0F;
            return new SteeringResult(
                new ShipControlCommand(currentYawDeg, brakeThrottle, 0.0F, false, (byte) 0, brakeThrottle == 0.0F, false),
                dist,
                true
            );
        }

        double steerX = dx;
        double steerZ = dz;
        double avoidMag = Math.hypot(avoidanceX, avoidanceZ);
        if (avoidMag > 0.01 && dist > 1e-4) {
            double normDist = Math.max(1.0, dist);
            steerX = (dx / normDist) + avoidanceX;
            steerZ = (dz / normDist) + avoidanceZ;
        }

        float desiredHeading = headingTo(steerX, steerZ);
        // Predictive PD control: Small Ships adds rotSpeed positively on right turn (yaw increases)
        float predictedYaw = currentYawDeg + currentRotSpeed * 3.8F;
        float headingError = wrapDegrees(desiredHeading - predictedYaw);

        float deadband = dist < 6.0 ? 2.5F : 4.0F;
        float steering = 0.0F;
        if (headingError > deadband) {
            steering = Math.min(1.0F, headingError / 28.0F);
        } else if (headingError < -deadband) {
            steering = Math.max(-1.0F, headingError / 28.0F);
        }

        float absError = Math.abs(wrapDegrees(desiredHeading - currentYawDeg));
        float desiredThrottle = regime.throttleScale();

        // Slow down sharply on tight turns or close maneuvering so vessels never orbit waypoints
        if (absError > 75.0F) {
            desiredThrottle = Math.min(desiredThrottle, dist < profile.turningRadius() * 1.6 ? 0.12F : 0.22F);
        } else if (absError > 32.0F) {
            desiredThrottle = Math.min(desiredThrottle, 0.45F);
        }

        // Progressive deceleration as approaching final dock/destination
        if (finalDestination) {
            double slowRadius = Math.max(profile.stoppingDistance() * 1.5, 9.0);
            if (dist < slowRadius) {
                float taper = (float) Math.max(0.20, dist / slowRadius);
                desiredThrottle = Math.min(desiredThrottle, taper);
            }
        }

        byte sailState = 0;
        boolean rowing = false;
        if (profile.propulsionType().hasSails()) {
            boolean nearDock = finalDestination && dist < Math.min(6.0, Math.max(4.5, finalArrivalRadius(profile)));
            boolean pivotTight = absError > 90.0F && dist < Math.max(5.5, profile.turningRadius());
            if (nearDock || pivotTight) {
                sailState = 0;
                rowing = profile.propulsionType().hasOars();
            } else if (desiredThrottle >= 0.85F) {
                sailState = 4;
                rowing = profile.propulsionType().hasOars();
            } else if (desiredThrottle >= 0.58F) {
                sailState = 3;
                rowing = profile.propulsionType().hasOars();
            } else if (desiredThrottle >= 0.35F) {
                sailState = 2;
                rowing = profile.propulsionType().hasOars();
            } else {
                sailState = 1;
                rowing = profile.propulsionType().hasOars();
            }
        } else {
            rowing = desiredThrottle > 0.05F;
        }

        return new SteeringResult(
            new ShipControlCommand(desiredHeading, desiredThrottle, steering, rowing, sailState, false, false),
            dist,
            false
        );
    }
}
