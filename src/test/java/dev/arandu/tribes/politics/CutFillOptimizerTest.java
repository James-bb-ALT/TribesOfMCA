package dev.arandu.tribes.politics;

/** Regression tests for 2D cut-and-fill optimization including Y=12..15 addendum cases. */
public final class CutFillOptimizerTest {
    public static void main(String[] args) {
        int passed = 0;

        // 1. Addendum Y=12..15 15-column surface: 4 cut, 10 fill at Y=14
        int[][] addendum = {
            {15, 15, 15, 15, 14},
            {14, 14, 13, 13, 13},
            {13, 13, 12, 12, 12}
        };
        var planEq = CutFillOptimizer.optimize(addendum, 1, 1, 4, 4);
        assertTrue(planEq.withinBudget(), "addendum within 4-block budget");
        assertTrue(planEq.targetY() == 13 || planEq.targetY() == 14, "optimal targetY is 13 or 14");
        assertTrue(planEq.cutVolume() + planEq.fillVolume() <= 14, "minimal total volume");
        passed += 3;

        // 2. Flat terrain
        int[][] flat = {{64, 64, 64}, {64, 64, 64}, {64, 64, 64}};
        var flatPlan = CutFillOptimizer.optimize(flat, 1, 1, 4, 4);
        assertTrue(flatPlan.targetY() == 64 && flatPlan.cutVolume() == 0 && flatPlan.fillVolume() == 0, "flat zero work");
        passed++;

        // 3. Moderate 1..3 block slope
        int[][] gentle = {{62, 63, 64}, {63, 64, 65}, {63, 64, 64}};
        var gentlePlan = CutFillOptimizer.optimize(gentle, 1, 1, 4, 4);
        assertTrue(gentlePlan.withinBudget() && gentlePlan.targetY() == 64, "gentle slope median target");
        passed++;

        // 4. Steep cliff exceeding 4-block budget must report withinBudget = false
        int[][] cliff = {{50, 50, 50}, {65, 65, 65}, {70, 70, 70}};
        var cliffPlan = CutFillOptimizer.optimize(cliff, 1, 1, 4, 4);
        assertTrue(!cliffPlan.withinBudget(), "steep cliff rejected");
        passed++;

        System.out.println("CutFillOptimizerTest: " + passed + " checks passed");
    }

    private static void assertTrue(boolean cond, String msg) {
        if (!cond) throw new AssertionError("Failed: " + msg);
    }
}
