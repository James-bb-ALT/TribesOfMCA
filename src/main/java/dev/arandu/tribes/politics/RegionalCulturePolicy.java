package dev.arandu.tribes.politics;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

/** Stable macroregions. Sampling is supplied by the active terrain generator. */
public final class RegionalCulturePolicy {
    private RegionalCulturePolicy() {}
    public static final int REGION_SIZE=1024;
    public enum Climate { COAST, COLD, DRY, TROPICAL, FOREST, TEMPERATE }
    public enum SampleTerrainKind { INLAND, RIVER, LAKE, COASTAL_LAND, OPEN_OCEAN, SUBTERRANEAN, MOUNTAIN, MIXED_REGION }
    public record SamplePoint(Climate climate, SampleTerrainKind terrainKind) {}

    public static int center(int coordinate) {
        return Math.floorDiv(coordinate,REGION_SIZE)*REGION_SIZE+REGION_SIZE/2;
    }
    public static String select(long seed,int x,int z,Climate climate) {
        long h=seed ^ (long)Math.floorDiv(x,REGION_SIZE)*341873128712L
            ^ (long)Math.floorDiv(z,REGION_SIZE)*132897987541L;
        h=(h^(h>>>30))*0xbf58476d1ce4e5b9L;
        h=(h^(h>>>27))*0x94d049bb133111ebL;h^=h>>>31;
        int choice=Math.floorMod(h,4);
        return "tribesofmca:"+switch(climate) {
            case COAST -> "pirates";
            case COLD -> "nordic";
            case DRY -> "hausa";
            case TROPICAL -> choice<2?"guarani":"maya";
            case FOREST -> choice==0?"guarani":"haudenosaunee";
            case TEMPERATE -> choice==0?"nordic":choice==1?"maya":"haudenosaunee";
        };
    }

    /** Aggregates 5x5 regional samples while filtering out subterranean biomes and isolated river/shore noise. */
    public static Climate aggregateRegionSamples(List<SamplePoint> samples) {
        if (samples == null || samples.isEmpty()) return Climate.TEMPERATE;
        int coastalLand = 0;
        int openOcean = 0;
        int inlandValid = 0;
        Map<Climate, Integer> inlandCounts = new EnumMap<>(Climate.class);

        for (SamplePoint sp : samples) {
            if (sp == null || sp.terrainKind() == SampleTerrainKind.SUBTERRANEAN) continue;
            switch (sp.terrainKind()) {
                case COASTAL_LAND -> coastalLand++;
                case OPEN_OCEAN -> openOcean++;
                case RIVER, LAKE -> {
                    // Rivers do not force coastal pirate regions; treat river bank climate as land context if non-COAST.
                    if (sp.climate() != Climate.COAST) {
                        inlandCounts.merge(sp.climate(), 1, Integer::sum);
                        inlandValid++;
                    }
                }
                default -> {
                    Climate c = sp.climate() == Climate.COAST ? Climate.TEMPERATE : sp.climate();
                    inlandCounts.merge(c, 1, Integer::sum);
                    inlandValid++;
                }
            }
        }

        if (inlandValid == 0) {
            return (coastalLand + openOcean) > 0 ? Climate.COAST : Climate.TEMPERATE;
        }
        // Only treat region as coastal/pirate when real shoreline exists AND marine/coastal coverage is substantial (>= 40% of surface samples).
        int totalSurface = inlandValid + coastalLand + openOcean;
        if (coastalLand >= 1 && (coastalLand + openOcean) * 5 >= totalSurface * 2) {
            return Climate.COAST;
        }

        Climate best = Climate.TEMPERATE;
        int bestCount = -1;
        for (Climate candidate : new Climate[]{Climate.DRY, Climate.TROPICAL, Climate.COLD, Climate.FOREST, Climate.TEMPERATE}) {
            int cnt = inlandCounts.getOrDefault(candidate, 0);
            if (cnt > bestCount) {
                bestCount = cnt;
                best = candidate;
            }
        }
        return best;
    }
}
