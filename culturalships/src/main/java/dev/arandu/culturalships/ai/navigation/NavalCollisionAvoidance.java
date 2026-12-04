package dev.arandu.culturalships.ai.navigation;

import dev.arandu.culturalships.ai.model.NavigabilityProfile;
import net.minecraft.world.phys.Vec3;

import java.util.List;
import java.util.UUID;

/**
 * Pure RVO / starboard right-of-way collision avoidance and narrow-channel yield math
 * decoupled from Minecraft Entity classloading for deterministic standalone testing.
 */
public final class NavalCollisionAvoidance {
    public record PerceivedVessel(
        UUID shipUuid,
        double x,
        double z,
        double vx,
        double vz,
        float yawDeg,
        double hullLength,
        double hullWidth,
        String factionId,
        boolean hasSails,
        boolean combatCapable,
        boolean playerDriven
    ) {
    }

    public record AvoidanceResult(
        Vec3 avoidanceVector,
        boolean yieldInChannel,
        boolean imminentCollision,
        List<PerceivedVessel> nearbyVessels
    ) {
        public static final AvoidanceResult CLEAR = new AvoidanceResult(Vec3.ZERO, false, false, List.of());
    }

    private NavalCollisionAvoidance() {
    }

    public static AvoidanceResult computeVesselSeparation(
        UUID selfId,
        double selfX,
        double selfZ,
        double selfVx,
        double selfVz,
        float selfYawDeg,
        NavigabilityProfile profile,
        List<PerceivedVessel> others
    ) {
        double avoidX = 0.0;
        double avoidZ = 0.0;
        boolean yield = false;
        boolean imminent = false;

        double fwdX = -Math.sin(Math.toRadians(selfYawDeg));
        double fwdZ = Math.cos(Math.toRadians(selfYawDeg));
        double stbdX = -Math.cos(Math.toRadians(selfYawDeg));
        double stbdZ = -Math.sin(Math.toRadians(selfYawDeg));

        for (PerceivedVessel other : others) {
            if (other.shipUuid() != null && other.shipUuid().equals(selfId)) {
                continue;
            }
            double dx = other.x() - selfX;
            double dz = other.z() - selfZ;
            double dist = Math.hypot(dx, dz);
            double safeBubble = Math.max(6.0, (profile.hullLength() + other.hullLength()) * 0.55 + profile.hullWidth());

            if (dist < 0.1) {
                continue;
            }
            if (dist < Math.max(4.0, (profile.hullWidth() + other.hullWidth()) * 0.9)) {
                imminent = true;
            }
            if (dist > safeBubble * 1.65) {
                continue;
            }

            double ahead = (dx * fwdX + dz * fwdZ) / dist;
            if (ahead < -0.25 && dist > safeBubble * 0.75) {
                continue;
            }

            double strength = (safeBubble * 1.65 - dist) / safeBubble;
            double repulseX = -dx / dist;
            double repulseZ = -dz / dist;
            avoidX += (repulseX + stbdX * 0.85) * strength;
            avoidZ += (repulseZ + stbdZ * 0.85) * strength;

            if (ahead > 0.65 && dist < safeBubble * 1.15) {
                double relDot = fwdX * (-Math.sin(Math.toRadians(other.yawDeg()))) + fwdZ * Math.cos(Math.toRadians(other.yawDeg()));
                if (relDot < -0.5) {
                    boolean smaller = profile.hullLength() < other.hullLength() - 0.5;
                    boolean tieBreak = Math.abs(profile.hullLength() - other.hullLength()) <= 0.5
                        && selfId != null && other.shipUuid() != null && selfId.compareTo(other.shipUuid()) > 0;
                    if (smaller || tieBreak) {
                        yield = true;
                    }
                }
            }
        }
        return new AvoidanceResult(new Vec3(avoidX, 0.0, avoidZ), yield, imminent, others);
    }

    public static Vec3 sampleShoreAvoidance(double x, double z, float yawDeg, WaterGridView grid, NavigabilityProfile profile) {
        if (grid == null) {
            return Vec3.ZERO;
        }
        double probeDist = Math.max(4.5, profile.hullLength() * 0.75 + 2.5);
        double[] anglesDeg = {-35.0, 0.0, 35.0};
        double ax = 0.0;
        double az = 0.0;
        for (double offset : anglesDeg) {
            double rad = Math.toRadians(yawDeg + offset);
            double px = x - Math.sin(rad) * probeDist;
            double pz = z + Math.cos(rad) * probeDist;
            WaterCellInfo info = grid.sample((int) Math.floor(px), (int) Math.floor(pz));
            if (!info.supports(profile.minimumWaterDepth(), profile.mastClearance())) {
                ax += Math.sin(rad) * 0.75;
                az -= Math.cos(rad) * 0.75;
            }
        }
        return new Vec3(ax, 0.0, az);
    }
}
