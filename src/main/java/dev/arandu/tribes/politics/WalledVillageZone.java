package dev.arandu.tribes.politics;

/** Shared elliptical wall-zone geometry and reduced-garrison rules for walled villages. */
public final class WalledVillageZone {
    public static final int MAX_WALLED_IRON_GOLEMS = 1;
    public static final int MAX_WALLED_GUARDS = 8;

    private WalledVillageZone() {}

    public static double normalizedDistance(int cx, int cz, int rx, int rz, int x, int z) {
        if (rx <= 0 || rz <= 0) return Double.POSITIVE_INFINITY;
        double nx = (x - cx) / (double) rx;
        double nz = (z - cz) / (double) rz;
        return Math.hypot(nx, nz);
    }

    public static boolean isWallRing(int cx, int cz, int rx, int rz, int x, int z) {
        double d = normalizedDistance(cx, cz, rx, rz, x, z);
        return d >= 0.985 && d <= 1.015;
    }

    /**
     * Checks whether (x, z) belongs to the elliptical village wall OR a 4-connected wing segment
     * sealing the transition between the elliptical ring and the left/right edges of the gatehouse.
     */
    public static boolean isWallOrGateWing(int cx, int cz, int rx, int rz,
                                           int gateMinX, int gateMaxX, int gateMinZ, int gateMaxZ,
                                           int x, int z) {
        if (x >= gateMinX && x <= gateMaxX && z >= gateMinZ && z <= gateMaxZ) {
            return false;
        }
        int gateCenterZ = (gateMinZ + gateMaxZ) / 2;
        boolean southSide = gateCenterZ >= cz;
        boolean onGateSide = southSide ? (z >= cz) : (z <= cz);
        if (x >= gateMinX && x <= gateMaxX && onGateSide) {
            return false;
        }
        if (onGateSide && (x == gateMinX - 1 || x == gateMaxX + 1)) {
            int ringZ = ringZAt(cx, cz, rx, rz, x, southSide);
            if (ringZ != Integer.MIN_VALUE && z >= Math.min(gateCenterZ, ringZ) && z <= Math.max(gateCenterZ, ringZ)) {
                return true;
            }
        }
        if (onGateSide && (x == gateMinX - 2 || x == gateMaxX + 2)) {
            int adjX = x < gateMinX ? gateMinX - 1 : gateMaxX + 1;
            int adjRingZ = ringZAt(cx, cz, rx, rz, adjX, southSide);
            int myRingZ = ringZAt(cx, cz, rx, rz, x, southSide);
            if (adjRingZ != Integer.MIN_VALUE && myRingZ != Integer.MIN_VALUE) {
                int spanMin = Math.min(myRingZ, adjRingZ);
                int spanMax = Math.max(myRingZ, adjRingZ);
                if (Math.abs(adjRingZ - myRingZ) >= 2 && z >= spanMin && z <= spanMax) {
                    return true;
                }
            }
        }
        return isWallRing(cx, cz, rx, rz, x, z);
    }

    private static int ringZAt(int cx, int cz, int rx, int rz, int x, boolean southSide) {
        if (rx <= 0 || rz <= 0) return Integer.MIN_VALUE;
        double nx = (x - cx) / (double) rx;
        if (Math.abs(nx) >= 1.0) return Integer.MIN_VALUE;
        double offset = rz * Math.sqrt(1.0 - nx * nx);
        return cz + (int) Math.round(southSide ? offset : -offset);
    }

    public static boolean isInsideWall(int cx, int cz, int rx, int rz, int minY, int maxY, int x, int y, int z) {
        if (y < minY || y > maxY) return false;
        return normalizedDistance(cx, cz, rx, rz, x, z) < 1.0;
    }

    /** Expands elliptical (rx, rz) semi-axes proportionally (with safety padding) until all core XZ boxes satisfy normalizedDistance <= 0.94. */
    public static int[] expandEllipseAxes(int cx, int cz, int minRx, int minRz, int maxAxis, java.util.List<int[]> xzBoxes) {
        int rx = Math.max(16, minRx);
        int rz = Math.max(16, minRz);
        for (int[] b : xzBoxes) {
            if (b == null || b.length < 4) continue;
            double d = Math.max(
                Math.max(normalizedDistance(cx, cz, rx, rz, b[0] - 2, b[1] - 2), normalizedDistance(cx, cz, rx, rz, b[2] + 2, b[1] - 2)),
                Math.max(normalizedDistance(cx, cz, rx, rz, b[0] - 2, b[3] + 2), normalizedDistance(cx, cz, rx, rz, b[2] + 2, b[3] + 2))
            );
            if (d > 0.94) {
                double scale = d / 0.94;
                rx = Math.min(maxAxis, (int) Math.ceil(rx * scale) + 1);
                rz = Math.min(maxAxis, (int) Math.ceil(rz * scale) + 1);
            }
        }
        return new int[]{rx, rz};
    }

    public static boolean shouldAllowGolemSpawn(int existingGolems) {
        return existingGolems < MAX_WALLED_IRON_GOLEMS;
    }

    public static boolean shouldAllowGuardSpawn(int existingGuards) {
        return existingGuards < MAX_WALLED_GUARDS;
    }
}
