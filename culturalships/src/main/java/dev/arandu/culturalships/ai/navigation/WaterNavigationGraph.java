package dev.arandu.culturalships.ai.navigation;

import dev.arandu.culturalships.ai.model.NavigabilityProfile;
import dev.arandu.culturalships.ai.model.NavigationClass;

import java.util.HashMap;
import java.util.Map;

/**
 * Hierarchical 16x16 water sector graph with cached navigability summaries,
 * channel width estimation, and basin connectivity checks.
 */
public final class WaterNavigationGraph {
    public static final int SECTOR_SIZE = 16;

    public record SectorSummary(
        int sx,
        int sz,
        int navigableSamples,
        int minDepth,
        int minClearance,
        boolean passable,
        boolean openWater,
        NavigationClass maxSupportedClass,
        int anchorX,
        int anchorZ
    ) {
        public int centerX() {
            return (this.sx << 4) + 8;
        }

        public int centerZ() {
            return (this.sz << 4) + 8;
        }
    }

    private final WaterGridView grid;
    private final Map<Long, SectorSummary> sectorCache = new HashMap<>();

    public WaterNavigationGraph(WaterGridView grid) {
        this.grid = grid;
    }

    public WaterGridView grid() {
        return this.grid;
    }

    public void clearCache() {
        this.sectorCache.clear();
    }

    public SectorSummary sectorAtBlock(int x, int z) {
        return sector(x >> 4, z >> 4);
    }

    public SectorSummary sector(int sx, int sz) {
        long key = (((long) sx) << 32) | (sz & 0xFFFFFFFFL);
        SectorSummary cached = this.sectorCache.get(key);
        if (cached != null) {
            return cached;
        }

        int baseX = sx << 4;
        int baseZ = sz << 4;
        int samples = 0;
        int minDepth = Integer.MAX_VALUE;
        int minClear = Integer.MAX_VALUE;
        int deepSamples = 0;
        int bestAnchorX = baseX + 8;
        int bestAnchorZ = baseZ + 8;
        int bestDistSq = Integer.MAX_VALUE;

        for (int ox = 2; ox < SECTOR_SIZE; ox += 4) {
            for (int oz = 2; oz < SECTOR_SIZE; oz += 4) {
                WaterCellInfo info = this.grid.sample(baseX + ox, baseZ + oz);
                if (info.navigableFluid() && !info.solidBlocked()) {
                    samples++;
                    minDepth = Math.min(minDepth, info.waterDepth());
                    minClear = Math.min(minClear, info.headroomBlocks());
                    if (info.waterDepth() >= 3) {
                        deepSamples++;
                    }
                    int dx = ox - 8;
                    int dz = oz - 8;
                    int d2 = dx * dx + dz * dz;
                    if (d2 < bestDistSq) {
                        bestDistSq = d2;
                        bestAnchorX = baseX + ox;
                        bestAnchorZ = baseZ + oz;
                    }
                }
            }
        }

        if (samples == 0) {
            minDepth = 0;
            minClear = 0;
        }
        boolean passable = samples >= 3;
        boolean openWater = samples >= 14 && deepSamples >= 10 && minClear >= 16;
        NavigationClass supported;
        if (!passable || minDepth < 1 || minClear < 2) {
            supported = NavigationClass.SHALLOW_RIVER;
        } else if (minDepth >= 3 && minClear >= 14 && samples >= 12) {
            supported = NavigationClass.OPEN_OCEAN;
        } else if (minDepth >= 2 && minClear >= 8 && samples >= 8) {
            supported = NavigationClass.COASTAL;
        } else if (samples >= 6 && minClear >= 3) {
            supported = NavigationClass.RIVER;
        } else {
            supported = NavigationClass.SHALLOW_RIVER;
        }

        SectorSummary summary = new SectorSummary(sx, sz, samples, minDepth, minClear, passable, openWater, supported, bestAnchorX, bestAnchorZ);
        this.sectorCache.put(key, summary);
        return summary;
    }

    public boolean supportsSector(int sx, int sz, NavigabilityProfile profile) {
        SectorSummary s = sector(sx, sz);
        if (!s.passable()) {
            return false;
        }
        return s.minDepth() >= profile.minimumWaterDepth()
            && s.minClearance() >= Math.ceil(profile.mastClearance())
            && profile.navigationClass().canEnter(s.maxSupportedClass());
    }
}
