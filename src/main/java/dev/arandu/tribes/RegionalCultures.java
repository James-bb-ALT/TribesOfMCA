package dev.arandu.tribes;

import dev.arandu.tribes.politics.RegionalCulturePolicy;
import dev.arandu.tribes.politics.RegionalCulturePolicy.SamplePoint;
import dev.arandu.tribes.politics.RegionalCulturePolicy.SampleTerrainKind;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BiomeTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.LevelHeightAccessor;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeSource;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.RandomState;

/**
 * Surface-aware 5x5 regional culture selector with bounded per-world LRU cache.
 * Excludes subterranean cave biomes and isolates interior rivers from forcing coastal Pirates lock.
 */
public final class RegionalCultures {
    private static final int[] GRID_OFFSETS = {-320, 0, 320};
    private static final int CACHE_MAX = 4096;

    private record CacheKey(long seed, int sourceIdentity, int rx, int rz) {}

    private static final Map<CacheKey, RegionalCulturePolicy.Climate> REGION_CACHE =
        Collections.synchronizedMap(new LinkedHashMap<>(256, 0.75f, true) {
            @Override
            protected boolean removeEldestEntry(Map.Entry<CacheKey, RegionalCulturePolicy.Climate> eldest) {
                return size() > CACHE_MAX;
            }
        });

    private RegionalCultures() {}

    public static String at(ServerLevel level, int x, int z) {
        int surfaceY = level.getHeight(Heightmap.Types.WORLD_SURFACE, x, z);
        var gen = level.getChunkSource().getGenerator();
        return at(level.getSeed(), x, z, gen.getBiomeSource(),
            level.getChunkSource().randomState(), Math.floorDiv(surfaceY, 4), gen, level);
    }

    static String at(long seed, int x, int z, BiomeSource source, RandomState state) {
        return at(seed, x, z, source, state, 24, null, null);
    }

    static String at(long seed, int x, int z, BiomeSource source, RandomState state, int quartY) {
        return at(seed, x, z, source, state, quartY, null, null);
    }

    public static String at(long seed, int x, int z, BiomeSource source, RandomState state, int quartY,
                            ChunkGenerator generator, LevelHeightAccessor heightAccessor) {
        RegionalCulturePolicy.Climate climate = regionClimate(seed, x, z, source, state, quartY, generator, heightAccessor);
        return RegionalCulturePolicy.select(seed, x, z, climate);
    }

    public static RegionalCulturePolicy.Climate regionClimate(long seed, int x, int z, BiomeSource source, RandomState state,
                                                              int hintQuartY, ChunkGenerator generator, LevelHeightAccessor heightAccessor) {
        int rx = Math.floorDiv(x, RegionalCulturePolicy.REGION_SIZE);
        int rz = Math.floorDiv(z, RegionalCulturePolicy.REGION_SIZE);
        var key = new CacheKey(seed, System.identityHashCode(source), rx, rz);
        RegionalCulturePolicy.Climate cached = REGION_CACHE.get(key);
        if (cached != null) return cached;

        int cx = RegionalCulturePolicy.center(x);
        int cz = RegionalCulturePolicy.center(z);
        List<SamplePoint> samples = new ArrayList<>(25);
        int baseQuart = Math.max(20, hintQuartY);

        for (int dx : GRID_OFFSETS) {
            for (int dz : GRID_OFFSETS) {
                int sx = cx + dx;
                int sz = cz + dz;
                Holder<Biome> b = source.getNoiseBiome(Math.floorDiv(sx, 4), 20, Math.floorDiv(sz, 4), state.sampler());
                if (isSubterranean(b)) {
                    Holder<Biome> high = source.getNoiseBiome(Math.floorDiv(sx, 4), 32, Math.floorDiv(sz, 4), state.sampler());
                    if (!isSubterranean(high)) b = high;
                }
                SampleTerrainKind kind = classifyTerrainKind(b);
                samples.add(new SamplePoint(climate(b), kind));
            }
        }
        RegionalCulturePolicy.Climate resolved = RegionalCulturePolicy.aggregateRegionSamples(samples);
        REGION_CACHE.put(key, resolved);
        return resolved;
    }

    public static boolean isSubterranean(Holder<Biome> b) {
        if (b == null) return false;
        String path = b.unwrapKey().map(k -> k.location().getPath().toLowerCase(Locale.ROOT)).orElse("");
        return path.contains("cave") || path.contains("cavern") || path.contains("prismachasm")
            || path.contains("deep_dark") || path.contains("underground");
    }

    public static SampleTerrainKind classifyTerrainKind(Holder<Biome> b) {
        if (b == null) return SampleTerrainKind.INLAND;
        if (isSubterranean(b)) return SampleTerrainKind.SUBTERRANEAN;
        String path = b.unwrapKey().map(k -> k.location().getPath().toLowerCase(Locale.ROOT)).orElse("");
        if (b.is(BiomeTags.IS_RIVER) || path.contains("river")) return SampleTerrainKind.RIVER;
        if (b.is(BiomeTags.IS_BEACH) || path.contains("beach") || path.contains("shore") || path.contains("reef")) {
            return SampleTerrainKind.COASTAL_LAND;
        }
        if (b.is(BiomeTags.IS_OCEAN) || path.contains("ocean")) return SampleTerrainKind.OPEN_OCEAN;
        if (b.is(BiomeTags.IS_MOUNTAIN) || path.contains("mountain") || path.contains("peak")) return SampleTerrainKind.MOUNTAIN;
        return SampleTerrainKind.INLAND;
    }

    public static RegionalCulturePolicy.Climate climate(Holder<Biome> b) {
        if (b == null || isSubterranean(b)) return RegionalCulturePolicy.Climate.TEMPERATE;
        String path = b.unwrapKey().map(k -> k.location().getPath().toLowerCase(Locale.ROOT)).orElse("");
        boolean isRiver = b.is(BiomeTags.IS_RIVER) || path.contains("river");
        if (!isRiver && (b.is(BiomeTags.IS_OCEAN) || b.is(BiomeTags.IS_BEACH)
            || path.contains("beach") || path.contains("shore") || tag(b, "forge:is_water"))) {
            return RegionalCulturePolicy.Climate.COAST;
        }
        if (tag(b, "tribesofmca:climate_nordic") || b.value().getBaseTemperature() < .3F || b.is(BiomeTags.IS_TAIGA)
            || tag(b, "forge:is_cold/overworld") || tag(b, "forge:is_snowy") || tag(b, "forge:is_coniferous")) {
            return RegionalCulturePolicy.Climate.COLD;
        }
        if (tag(b, "tribesofmca:climate_maya") || tag(b, "tribesofmca:climate_guarani") || b.is(BiomeTags.IS_JUNGLE)
            || tag(b, "forge:is_swamp") || (tag(b, "forge:is_hot/overworld") && tag(b, "forge:is_wet/overworld"))) {
            return RegionalCulturePolicy.Climate.TROPICAL;
        }
        if (tag(b, "tribesofmca:climate_hausa") || b.value().getBaseTemperature() > 1.0F || b.is(BiomeTags.IS_SAVANNA)
            || tag(b, "forge:is_dry/overworld") || tag(b, "forge:is_desert") || tag(b, "forge:is_savanna")) {
            return RegionalCulturePolicy.Climate.DRY;
        }
        if (tag(b, "tribesofmca:climate_haudenosaunee") || b.is(BiomeTags.IS_FOREST) || tag(b, "forge:is_lush")) {
            return RegionalCulturePolicy.Climate.FOREST;
        }
        return RegionalCulturePolicy.Climate.TEMPERATE;
    }

    static boolean isBiomeValidForCulture(String culture, Holder<Biome> b) {
        if (culture == null || b == null) return true;
        if (isSubterranean(b)) return false;
        String id = b.unwrapKey().map(k -> k.location().getPath().toLowerCase(Locale.ROOT)).orElse("");
        if (id.contains("mushroom")) return false;
        // Explicit cultural climate tag membership overrides heuristic keyword blacklists.
        String shortName = culture.replace("tribesofmca:", "");
        if (tag(b, "tribesofmca:climate_" + shortName) && !b.is(BiomeTags.IS_OCEAN) && !b.is(BiomeTags.IS_RIVER)) {
            return true;
        }
        float temp = b.value().getBaseTemperature();
        boolean cold = b.is(BiomeTags.IS_TAIGA) || temp < 0.45F
            || tag(b, "forge:is_cold/overworld") || tag(b, "forge:is_snowy") || tag(b, "forge:is_coniferous")
            || id.contains("snow") || id.contains("ice") || id.contains("frozen") || id.contains("glacial")
            || id.contains("boreal") || id.contains("taiga") || id.contains("tundra") || id.contains("frigid")
            || id.contains("frost") || id.contains("winter");
        boolean fantasy = id.contains("rainbow") || id.contains("mystic") || id.contains("enchanted");
        return switch (culture) {
            case "tribesofmca:guarani" -> !cold && !tag(b, "forge:is_desert") && !tag(b, "forge:is_badlands") && !fantasy;
            case "tribesofmca:hausa" -> !cold && !fantasy
                && (temp >= 0.75F || b.is(BiomeTags.IS_SAVANNA) || b.is(BiomeTags.IS_BADLANDS)
                || tag(b, "forge:is_dry/overworld") || tag(b, "forge:is_desert") || tag(b, "forge:is_savanna"));
            case "tribesofmca:haudenosaunee" -> !cold && !fantasy && !tag(b, "forge:is_desert");
            case "tribesofmca:maya" -> !cold && temp >= 0.55F && !tag(b, "forge:is_desert");
            case "tribesofmca:nordic" -> temp <= 0.85F && !b.is(BiomeTags.IS_JUNGLE) && !b.is(BiomeTags.IS_SAVANNA) && !tag(b, "forge:is_desert");
            case "tribesofmca:pirates" -> !cold;
            default -> true;
        };
    }

    private static boolean tag(Holder<Biome> b, String id) {
        return b.is(TagKey.create(Registries.BIOME, new ResourceLocation(id)));
    }
}
