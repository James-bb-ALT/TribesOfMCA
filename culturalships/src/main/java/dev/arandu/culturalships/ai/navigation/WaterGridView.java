package dev.arandu.culturalships.ai.navigation;

/**
 * Abstraction over block/fluid queries so hierarchical naval pathfinding and swept hull
 * validation execute identically on ServerLevel chunks and headless test scenarios.
 */
public interface WaterGridView {
    WaterCellInfo sample(int x, int z);

    /**
     * Quick check if a chunk/sector is safe to read (avoids loading unloaded chunks synchronously).
     */
    default boolean isColumnLoaded(int x, int z) {
        return true;
    }
}
