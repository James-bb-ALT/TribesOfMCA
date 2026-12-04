package dev.arandu.culturalships.ai.navigation;

import dev.arandu.culturalships.ai.model.NavigabilityProfile;

/**
 * Validates whether a vessel's full 3D footprint (bow/stern length, beam width, draft,
 * and mast vertical clearance) fits cleanly at a pose or along a swept corridor segment.
 */
public final class NavigabilityValidator {
    private NavigabilityValidator() {
    }

    /**
     * Validate footprint clearance across center, bow, stern, and port/starboard edges.
     */
    public static boolean fitsAtPose(WaterGridView grid, double x, double z, float yawDeg, NavigabilityProfile profile) {
        double angleRad = -yawDeg * (Math.PI / 180.0) - (Math.PI / 2.0);
        // Ship forward vector in Small Ships coordinates: (-sin(yaw), cos(yaw))
        double fwdX = -Math.sin(Math.toRadians(yawDeg));
        double fwdZ = Math.cos(Math.toRadians(yawDeg));
        double rightX = Math.cos(Math.toRadians(yawDeg));
        double rightZ = Math.sin(Math.toRadians(yawDeg));

        double halfL = Math.max(0.8, profile.hullLength() * 0.45);
        double halfW = Math.max(0.5, profile.hullWidth() * 0.5 + 0.35);

        // Longitudinal slices: stern, midship, bow
        double[] longFracs = {-halfL, 0.0, halfL};
        double[] latFracs = {-halfW, 0.0, halfW};
        int minDepth = profile.minimumWaterDepth();
        double minClear = profile.mastClearance();

        for (double lf : longFracs) {
            for (double tf : latFracs) {
                int sx = (int) Math.floor(x + fwdX * lf + rightX * tf);
                int sz = (int) Math.floor(z + fwdZ * lf + rightZ * tf);
                WaterCellInfo cell = grid.sample(sx, sz);
                if (!cell.supports(minDepth, minClear)) {
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * Swept disk check used by coarse graph nodes (rotation-invariant lower bound on half-beam).
     */
    public static boolean fitsTurnCircleCenter(WaterGridView grid, int cx, int cz, NavigabilityProfile profile) {
        int beamPad = (int) Math.ceil(profile.hullWidth() * 0.5);
        int minDepth = profile.minimumWaterDepth();
        double minClear = profile.mastClearance();

        for (int dx = -beamPad; dx <= beamPad; dx++) {
            for (int dz = -beamPad; dz <= beamPad; dz++) {
                if (dx * dx + dz * dz > beamPad * beamPad + 1) {
                    continue;
                }
                WaterCellInfo cell = grid.sample(cx + dx, cz + dz);
                if (!cell.supports(minDepth, minClear)) {
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * Validate a continuous segment from (x0, z0) to (x1, z1) accounting for bow/stern orientation,
     * mast clearance under bridges, and beam clearance.
     */
    public static boolean hasClearSweptCorridor(
        WaterGridView grid,
        double x0,
        double z0,
        double x1,
        double z1,
        NavigabilityProfile profile
    ) {
        double dx = x1 - x0;
        double dz = z1 - z0;
        double dist = Math.hypot(dx, dz);
        float yaw = (float) Math.toDegrees(Math.atan2(-dx, dz));
        int steps = Math.max(2, (int) Math.ceil(dist / 1.5));
        for (int i = 0; i <= steps; i++) {
            double t = (double) i / steps;
            double px = x0 + dx * t;
            double pz = z0 + dz * t;
            if (!fitsAtPose(grid, px, pz, yaw, profile)) {
                return false;
            }
        }
        return true;
    }

    /**
     * Estimate local channel half-width (in blocks) around (x, z) perpendicular to heading for tactical/formation sizing.
     */
    public static int estimateChannelWidth(WaterGridView grid, int cx, int cz, int maxScanRadius, NavigabilityProfile profile) {
        int clearCells = 1;
        int minDepth = profile.minimumWaterDepth();
        double clearH = profile.mastClearance();
        for (int r = 1; r <= maxScanRadius; r++) {
            boolean allSideClear = grid.sample(cx + r, cz).supports(minDepth, clearH)
                && grid.sample(cx - r, cz).supports(minDepth, clearH)
                && grid.sample(cx, cz + r).supports(minDepth, clearH)
                && grid.sample(cx, cz - r).supports(minDepth, clearH);
            if (!allSideClear) {
                break;
            }
            clearCells += 2;
        }
        return clearCells;
    }
}
