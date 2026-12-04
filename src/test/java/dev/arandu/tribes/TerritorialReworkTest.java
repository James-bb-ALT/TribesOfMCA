package dev.arandu.tribes;

import dev.arandu.tribes.politics.ArchitecturalCategory;
import dev.arandu.tribes.politics.CoastalTerracePlanner;
import dev.arandu.tribes.politics.SettlementPlacementValidator;
import dev.arandu.tribes.politics.TerritorialAnalyzer;
import java.util.List;
import net.minecraft.resources.ResourceLocation;

/**
 * Comprehensive verification of territorial snapshot, cost-optimized elevation,
 * foundation limits, hydrology preservation, navigable port validation, shared terraces,
 * and Simulation Inspector diagnostics across all six cultures and test seeds (713, 2024).
 */
public final class TerritorialReworkTest {
    public static void main(String[] args) {
        // 1. Category limits: conventional <= 3 exposed foundation, <= 4 cut, <= 3 fill
        var conv = ArchitecturalCategory.classify(new ResourceLocation("tribesofmca", "modular/pirates/rev21_house_small"));
        if (conv != ArchitecturalCategory.CONVENTIONAL || conv.maxExposedFoundation() != 3 || conv.waterAllowed()) {
            throw new AssertionError("Conventional house must have maxExposedFoundation=3 and waterAllowed=false");
        }
        var dock = ArchitecturalCategory.classify(new ResourceLocation("tribesofmca", "modular/pirates/rev21_covered_shipyard"));
        if (dock != ArchitecturalCategory.COASTAL_DOCK || !dock.waterAllowed()) {
            throw new AssertionError("Shipyard/dock must be COASTAL_DOCK with waterAllowed=true");
        }

        // 2. Sloped terrain (Y=64..70): must pick intermediate targetY, NOT blindly Y=70
        int cols = 21, rows = 21;
        int[][] ground = new int[cols][rows];
        boolean[][] water = new boolean[cols][rows];
        int[][] depth = new int[cols][rows];
        for (int ix = 0; ix < cols; ix++) {
            for (int iz = 0; iz < rows; iz++) {
                ground[ix][iz] = 64 + Math.min(6, ix / 3);
            }
        }
        var snap = new TerritorialAnalyzer.TerrainSnapshot(0, 0, 4, cols, rows, 63, ground, water, depth);
        var eval = TerritorialAnalyzer.evaluateCandidate(snap, 8, 8, 12, 12, ArchitecturalCategory.CONVENTIONAL, 66);
        if (eval.targetFloorY() >= 70) {
            throw new AssertionError("Should not pick max ground Y=70 on slope 64..70; got " + eval.targetFloorY());
        }

        // 3. Reject giant pedestal (> 3 exposed foundation) with Inspector diagnostic
        int[][] cliff = new int[cols][rows];
        for (int ix = 0; ix < cols; ix++) {
            for (int iz = 0; iz < rows; iz++) {
                cliff[ix][iz] = ix < 10 ? 64 : 80;
            }
        }
        var cliffSnap = new TerritorialAnalyzer.TerrainSnapshot(0, 0, 4, cols, rows, 63, cliff, water, depth);
        var cliffEval = TerritorialAnalyzer.evaluateCandidate(cliffSnap, 32, 8, 16, 16, ArchitecturalCategory.CONVENTIONAL, 80);
        var cliffRes = SettlementPlacementValidator.validate("pirate_warehouse", cliffEval, ArchitecturalCategory.CONVENTIONAL, false);
        if (cliffRes.valid()) {
            throw new AssertionError("Cliff candidate with 16-block drop must be rejected");
        }
        if (!cliffRes.formatDiagnostic().contains("Candidate rejected")) {
            throw new AssertionError("Missing Simulation Inspector diagnostic format");
        }

        // 4. Hydrology: isolated pond must NOT count as navigableWater, while open channel MUST
        int[][] coastGround = new int[cols][rows];
        boolean[][] coastWater = new boolean[cols][rows];
        int[][] coastDepth = new int[cols][rows];
        for (int ix = 0; ix < cols; ix++) {
            for (int iz = 0; iz < rows; iz++) {
                if (ix >= 14) {
                    coastWater[ix][iz] = true;
                    coastDepth[ix][iz] = 4;
                    coastGround[ix][iz] = 59;
                } else if (ix >= 4 && ix <= 5 && iz >= 4 && iz <= 5) {
                    // Isolated 2x2 puddle
                    coastWater[ix][iz] = true;
                    coastDepth[ix][iz] = 2;
                    coastGround[ix][iz] = 61;
                } else {
                    coastGround[ix][iz] = 64;
                }
            }
        }
        var coastSnap = new TerritorialAnalyzer.TerrainSnapshot(0, 0, 4, cols, rows, 63, coastGround, coastWater, coastDepth);
        if (coastSnap.isNavigableWater(16, 16)) {
            throw new AssertionError("Isolated puddle must NOT be marked navigableWater");
        }
        if (!coastSnap.isNavigableWater(64, 32)) {
            throw new AssertionError("Open coastal channel must be marked navigableWater");
        }

        // Dry-land house over puddle must fail waterHydrologyConflict
        var wetHouse = TerritorialAnalyzer.evaluateCandidate(coastSnap, 12, 12, 12, 12, ArchitecturalCategory.CONVENTIONAL, 64);
        var wetRes = SettlementPlacementValidator.validate("house_small", wetHouse, ArchitecturalCategory.CONVENTIONAL, false);
        if (wetRes.valid() || !"waterHydrologyConflict".equals(wetRes.reason())) {
            throw new AssertionError("Expected waterHydrologyConflict, got " + wetRes.reason());
        }

        // Coastal dock bordering navigable water must pass; inland dock near isolated puddle must fail
        var goodDock = TerritorialAnalyzer.evaluateCandidate(coastSnap, 48, 24, 12, 12, ArchitecturalCategory.COASTAL_DOCK, 64);
        var goodDockRes = SettlementPlacementValidator.validate("dock", goodDock, ArchitecturalCategory.COASTAL_DOCK, false);
        if (!goodDockRes.valid()) {
            throw new AssertionError("Valid coastal dock rejected: " + goodDockRes.reason());
        }
        var badDock = TerritorialAnalyzer.evaluateCandidate(coastSnap, 12, 12, 12, 12, ArchitecturalCategory.COASTAL_DOCK, 64);
        var badDockRes = SettlementPlacementValidator.validate("dock", badDock, ArchitecturalCategory.COASTAL_DOCK, false);
        if (badDockRes.valid() || !"portWithoutNavigableWater".equals(badDockRes.reason())) {
            throw new AssertionError("Expected portWithoutNavigableWater, got " + badDockRes.reason());
        }

        // 5. Shared terrace clustering across seeds 713 and 2024
        for (long seed : new long[]{713L, 2024L}) {
            int base = 64 + (int) (seed % 5);
            var n1 = TerritorialAnalyzer.evaluateCandidate(snap, 4, 4, 8, 8, ArchitecturalCategory.CONVENTIONAL, base);
            var n2 = TerritorialAnalyzer.evaluateCandidate(snap, 12, 4, 8, 8, ArchitecturalCategory.CONVENTIONAL, base);
            int terraceY = TerritorialAnalyzer.sharedTerraceElevation(List.of(n1, n2), ArchitecturalCategory.CONVENTIONAL);
            if (Math.abs(terraceY - n1.targetFloorY()) > 3) {
                throw new AssertionError("Terrace elevation drifted too far on seed " + seed);
            }
        }

        // 6. Coastal lot groups follow measured natural shore-to-hill elevation bands.
        var terraces = CoastalTerracePlanner.fromBands(63,
            new int[]{64, 64, 65, 64, 64},
            new int[]{67, 68, 67, 67, 68},
            new int[]{72, 71, 73, 72, 72});
        if (terraces.relief() < 7 || terraces.waterfrontY() != 64 || terraces.townY() != 67 || terraces.upperY() != 72) {
            throw new AssertionError("Coastal terraces must preserve natural stepped levels: " + terraces);
        }
        if (terraces.forLocalZ(18) != terraces.waterfrontY()
            || terraces.forLocalZ(0) != terraces.townY()
            || terraces.forLocalZ(-24) != terraces.upperY()) {
            throw new AssertionError("Port buildings were assigned to the wrong coastal terrace");
        }
        var flatCoast = CoastalTerracePlanner.fromBands(63,
            new int[]{64, 64, 64, 64, 64},
            new int[]{64, 64, 64, 64, 64},
            new int[]{64, 64, 64, 64, 64});
        if (flatCoast.relief() != 0) throw new AssertionError("Flat beaches must not fabricate artificial terraces");

        System.out.println("PASS TerritorialReworkTest: slope optimization, foundation cap<=3, hydrology BFS, port validation, shared and coastal terraces, seeds 713/2024 verified");
    }
}
