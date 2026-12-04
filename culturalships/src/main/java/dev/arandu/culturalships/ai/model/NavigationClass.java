package dev.arandu.culturalships.ai.model;

/**
 * Waterbody clearance tiers from narrow shallow streams up to open ocean vessels.
 */
public enum NavigationClass {
    SHALLOW_RIVER(1, 0),
    RIVER(1, 1),
    LAKE(2, 2),
    COASTAL(2, 3),
    OPEN_OCEAN(3, 4);

    private final int minWaterDepth;
    private final int tierRank;

    NavigationClass(int minWaterDepth, int tierRank) {
        this.minWaterDepth = minWaterDepth;
        this.tierRank = tierRank;
    }

    public int minWaterDepth() {
        return this.minWaterDepth;
    }

    public int tierRank() {
        return this.tierRank;
    }

    public boolean canEnter(NavigationClass waterwayClass) {
        return this.tierRank <= waterwayClass.tierRank;
    }
}
