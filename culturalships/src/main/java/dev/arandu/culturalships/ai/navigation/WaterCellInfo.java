package dev.arandu.culturalships.ai.navigation;

/**
 * Physical block/fluid sample of a water column used by real terrain navigability checks.
 */
public record WaterCellInfo(
    int x,
    int z,
    int waterSurfaceY,
    int waterDepth,
    int headroomBlocks,
    boolean navigableFluid,
    boolean shallow,
    boolean iceSurface,
    boolean plantObstruction,
    boolean solidBlocked
) {
    public static WaterCellInfo dryBlocked(int x, int z, int y) {
        return new WaterCellInfo(x, z, y, 0, 0, false, false, false, false, true);
    }

    public boolean supports(int requiredDepth, double requiredClearance) {
        return this.navigableFluid
            && !this.solidBlocked
            && this.waterDepth >= requiredDepth
            && this.headroomBlocks >= Math.ceil(requiredClearance);
    }
}
