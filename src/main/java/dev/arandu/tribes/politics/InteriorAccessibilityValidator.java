package dev.arandu.tribes.politics;

/** Semantic interior accessibility & headroom validator shared across all 6 civilizations. */
public final class InteriorAccessibilityValidator {
    public enum RoomType {
        RESIDENTIAL, DORMITORY, KITCHEN, LIVING, CEREMONIAL,
        ADMINISTRATIVE, COMMERCIAL, STORAGE, WORKSHOP, STABLE, GUARD, NAVIGATION, CIRCULATION
    }

    private InteriorAccessibilityValidator() {}

    public static boolean hasNpcHeadroom(boolean lowerFree, boolean upperFree) {
        return lowerFree && upperFree;
    }

    public static boolean isAccessibleFromAdjacent(boolean[] adjacentTwoBlockFree) {
        for (boolean ok : adjacentTwoBlockFree) {
            if (ok) return true;
        }
        return false;
    }

    public static boolean isFurnitureClearOfDoorway(int fx, int fz, int doorX, int doorZ, int minClearance) {
        return Math.abs(fx - doorX) + Math.abs(fz - doorZ) >= minClearance;
    }
}
