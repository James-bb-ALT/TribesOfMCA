package dev.arandu.tribes.politics;

import net.minecraft.core.Direction;

/** Samples natural elevations into a waterfront, town, and upper-residential terrace profile. */
public final class CoastalTerracePlanner {
    public record Levels(int waterfrontY, int townY, int upperY) {
        public int relief() {
            return upperY - waterfrontY;
        }

        public int forLocalZ(int localZ) {
            if (localZ >= 12) return waterfrontY;
            if (localZ >= -14) return townY;
            return upperY;
        }
    }

    private CoastalTerracePlanner() {}

    public static Levels sample(TerritorialAnalyzer.TerrainSnapshot terrain, int cx, int cz,
                                Direction seaward, int shorelineForward) {
        int fx = seaward.getStepX();
        int fz = seaward.getStepZ();
        int rx = -fz;
        int rz = fx;
        int[] waterfront = sampleBand(terrain, cx, cz, fx, fz, rx, rz, shorelineForward - 6);
        int[] town = sampleBand(terrain, cx, cz, fx, fz, rx, rz, shorelineForward - 22);
        int[] upper = sampleBand(terrain, cx, cz, fx, fz, rx, rz, shorelineForward - 40);
        return fromBands(terrain.seaLevel, waterfront, town, upper);
    }

    public static Levels fromBands(int seaLevel, int[] waterfront, int[] town, int[] upper) {
        int low = Math.max(seaLevel + 1, medianLand(waterfront, seaLevel + 1));
        int middle = Math.max(low, medianLand(town, low));
        int high = Math.max(middle, medianLand(upper, middle));
        return new Levels(low, middle, high);
    }

    private static int[] sampleBand(TerritorialAnalyzer.TerrainSnapshot terrain, int cx, int cz,
                                    int fx, int fz, int rx, int rz, int forward) {
        int[] values = new int[5];
        for (int i = 0; i < values.length; i++) {
            int side = (i - 2) * 8;
            int x = cx + fx * forward + rx * side;
            int z = cz + fz * forward + rz * side;
            values[i] = terrain.sampleGround(x, z);
        }
        return values;
    }

    private static int medianLand(int[] samples, int fallback) {
        int count = 0;
        for (int sample : samples) if (sample != Integer.MIN_VALUE) count++;
        if (count == 0) return fallback;
        int[] land = new int[count];
        int index = 0;
        for (int sample : samples) if (sample != Integer.MIN_VALUE) land[index++] = sample;
        java.util.Arrays.sort(land);
        return land[land.length / 2];
    }
}
