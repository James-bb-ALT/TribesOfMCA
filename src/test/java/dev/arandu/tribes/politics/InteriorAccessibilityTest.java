package dev.arandu.tribes.politics;

/** Regression tests for shared semantic interior accessibility and doorway clearance rules. */
public final class InteriorAccessibilityTest {
    public static void main(String[] args) {
        int passed = 0;
        assertTrue(InteriorAccessibilityValidator.hasNpcHeadroom(true, true), "2-block headroom valid");
        assertTrue(!InteriorAccessibilityValidator.hasNpcHeadroom(true, false), "1-block headroom blocked");
        assertTrue(InteriorAccessibilityValidator.isAccessibleFromAdjacent(new boolean[]{false, true, false, false}), "1 clear side");
        assertTrue(!InteriorAccessibilityValidator.isAccessibleFromAdjacent(new boolean[]{false, false, false, false}), "boxed-in POI");
        assertTrue(InteriorAccessibilityValidator.isFurnitureClearOfDoorway(5, 5, 5, 2, 2), "clear of doorway");
        assertTrue(!InteriorAccessibilityValidator.isFurnitureClearOfDoorway(5, 3, 5, 2, 2), "blocks doorway");
        passed += 6;
        System.out.println("InteriorAccessibilityTest: " + passed + " checks passed");
    }

    private static void assertTrue(boolean cond, String msg) {
        if (!cond) throw new AssertionError("Failed: " + msg);
    }
}
