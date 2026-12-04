package dev.arandu.tribes.politics;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/** Regression tests for exterior threshold placement and CTOV/RoadWeaver contour road routing. */
public final class VillageRoadPlannerTest {
    public static void main(String[] args) {
        int passed = 0;

        // 1. Exterior anchor must always stay strictly 1 block outside the building box
        int[] houseBox = {10, 20, 20, 32};
        var aInside = VillageRoadPlanner.exteriorAnchor(houseBox, 15, 29);
        assertTrue(!VillageRoadPlanner.isInsideBox(houseBox, aInside.x(), aInside.z(), 0),
            "anchor from interior hint must lie strictly outside house box");
        assertTrue(aInside.z() == 33 && aInside.outDx() == 0 && aInside.outDz() == 1,
            "south-biased hint must step to maxZ + 1");
        passed += 2;

        // 2. Plan road avoids steep 8-block hill AND avoids all building boxes
        int cols = 41, rows = 41;
        int[][] g = new int[cols][rows];
        boolean[][] w = new boolean[cols][rows];
        int[][] d = new int[cols][rows];
        for (int ix = 0; ix < cols; ix++) {
            for (int iz = 0; iz < rows; iz++) {
                int wx = ix * 2;
                int wz = iz * 2;
                // Place steep 8-block plateau directly between (10,40) and (50,40) around z=34..46
                boolean onHill = wx >= 22 && wx <= 38 && wz >= 34 && wz <= 46;
                g[ix][iz] = onHill ? 72 : 64;
            }
        }
        var snap = new TerritorialAnalyzer.TerrainSnapshot(0, 0, 2, cols, rows, 63, g, w, d);
        List<int[]> buildings = List.of(
            new int[]{34, 6, 46, 16}, // plaza / neighbor building
            new int[]{6, 36, 12, 44}  // start house
        );
        Set<Long> shared = new HashSet<>();
        int[] poly = VillageRoadPlanner.planRoad(snap, buildings, shared, 14, 40, 50, 40);
        assertTrue(poly.length >= 6, "contour route around hill must bend instead of straight-line crossing");

        int hitHill = 0;
        int hitBuilding = 0;
        for (int i = 0; i < poly.length; i += 2) {
            int x = poly[i], z = poly[i + 1];
            if (snap.sampleGround(x, z) > 65) hitHill++;
            for (int[] b : buildings) {
                if (VillageRoadPlanner.isInsideBox(b, x, z, 0)) hitBuilding++;
            }
        }
        assertTrue(hitHill == 0, "road must route around steep hill rather than climbing it");
        assertTrue(hitBuilding == 0, "road waypoints must never enter any building box");
        passed += 3;

        // 3. planSettlementRoutes determinism & open-court target (Guarani style)
        List<int[]> raw = List.of(new int[]{10, 40, 40, 60});
        List<int[]> r1 = VillageRoadPlanner.planSettlementRoutes(snap, buildings, raw, 0, false);
        List<int[]> r2 = VillageRoadPlanner.planSettlementRoutes(snap, buildings, raw, 0, false);
        assertTrue(r1.size() == 1 && r2.size() == 1 && r1.get(0).length == r2.get(0).length,
            "settlement routing must be deterministic");
        assertTrue(r1.get(0)[r1.get(0).length - 2] == 40 && r1.get(0)[r1.get(0).length - 1] == 60,
            "open court endpoint must remain un-snapped");
        passed += 2;

        System.out.println("VillageRoadPlannerTest: " + passed + " checks passed");
    }

    private static void assertTrue(boolean cond, String msg) {
        if (!cond) throw new AssertionError("Failed: " + msg);
    }
}
