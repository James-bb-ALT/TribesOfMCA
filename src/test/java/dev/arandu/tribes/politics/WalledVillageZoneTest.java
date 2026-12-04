package dev.arandu.tribes.politics;

/** Regression tests for shared elliptical wall-zone containment and reduced-garrison caps. */
public final class WalledVillageZoneTest {
    public static void main(String[] args) {
        int passed = 0;

        // Haudenosaunee (48, 45), Hausa (39, 37), Nordic (48, 48)
        assertTrue(WalledVillageZone.isInsideWall(100, 200, 48, 45, 50, 90, 100, 65, 200), "center inside Haudenosaunee");
        passed++;
        assertTrue(WalledVillageZone.isInsideWall(100, 200, 39, 37, 50, 90, 130, 65, 210), "interior inside Hausa");
        passed++;
        assertTrue(WalledVillageZone.isInsideWall(100, 200, 48, 48, 50, 90, 100, 65, 247), "just inside Nordic wall");
        passed++;

        // Outside wall and out-of-Y-range checks
        assertTrue(!WalledVillageZone.isInsideWall(100, 200, 48, 48, 50, 90, 149, 65, 200), "outside Nordic X radius");
        passed++;
        assertTrue(!WalledVillageZone.isInsideWall(100, 200, 39, 37, 50, 90, 100, 49, 200), "below wall Y bounds");
        passed++;
        assertTrue(!WalledVillageZone.isInsideWall(100, 200, 39, 37, 50, 90, 100, 91, 200), "above wall Y bounds");
        passed++;

        // Wall ring check reused by wall generators
        assertTrue(WalledVillageZone.isWallRing(0, 0, 48, 48, 48, 0), "cardinal point on wall ring");
        passed++;
        assertTrue(!WalledVillageZone.isWallRing(0, 0, 48, 48, 20, 20), "interior point not on wall ring");
        passed++;

        // Reduced garrison caps inside walled villages
        assertTrue(WalledVillageZone.shouldAllowGolemSpawn(0), "allow 1st golem");
        assertTrue(!WalledVillageZone.shouldAllowGolemSpawn(1), "deny 2nd golem");
        assertTrue(WalledVillageZone.shouldAllowGuardSpawn(0), "allow 1st guard");
        assertTrue(WalledVillageZone.shouldAllowGuardSpawn(7), "allow 8th guard");
        assertTrue(!WalledVillageZone.shouldAllowGuardSpawn(8), "deny 9th guard");
        passed += 5;

        // Wall-to-gate seam closure: never draw inside gate, always connect flush to gate corners
        int gMinX = -8, gMaxX = 8, gMinZ = 41, gMaxZ = 49;
        assertTrue(!WalledVillageZone.isWallOrGateWing(0, 0, 48, 45, gMinX, gMaxX, gMinZ, gMaxZ, 0, 45),
            "inside gate opening must remain clear");
        assertTrue(!WalledVillageZone.isWallOrGateWing(0, 0, 48, 45, gMinX, gMaxX, gMinZ, gMaxZ, 2, 46),
            "no wall across gate corridor");
        assertTrue(WalledVillageZone.isWallOrGateWing(0, 0, 48, 45, gMinX, gMaxX, gMinZ, gMaxZ, gMinX - 1, 45),
            "left corner of gate must meet palisade wing");
        assertTrue(WalledVillageZone.isWallOrGateWing(0, 0, 48, 45, gMinX, gMaxX, gMinZ, gMaxZ, gMaxX + 1, 45),
            "right corner of gate must meet palisade wing");
        assertTrue(WalledVillageZone.isWallOrGateWing(0, 0, 48, 45, gMinX, gMaxX, gMinZ, gMaxZ, 48, 0),
            "main elliptical wall still places normally away from gate");
        passed += 5;

        System.out.println("WalledVillageZoneTest: " + passed + " checks passed");
    }

    private static void assertTrue(boolean condition, String msg) {
        if (!condition) throw new AssertionError("Failed: " + msg);
    }
}
