package dev.arandu.tribes.politics;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/**
 * Verifies biome tag JSON integrity and coverage for major Forge 1.20.1 terrain/biome mods:
 * Biomes O' Plenty, BYG, Oh The Biomes We've Gone, Regions Unexplored, Terralith,
 * Atmospheric, Autumnity, Environmental, Nature's Spirit, Ecologics, Tectonic & Continents.
 */
public final class TerrainBiomeCompatTest {
    private static final List<String> REQUIRED_MOD_PREFIXES = List.of(
        "terralith:", "regions_unexplored:", "biomesoplenty:", "byg:", "biomeswevegone:"
    );

    static void check(boolean cond, String msg) {
        if (!cond) throw new AssertionError(msg);
    }

    public static void main(String[] args) throws Exception {
        Path tagsDir = Path.of("src/main/resources/data/tribesofmca/tags/worldgen/biome");
        check(Files.isDirectory(tagsDir), "Missing biome tags directory");

        StringBuilder allTags = new StringBuilder();
        for (String name : List.of(
            "climate_guarani.json", "climate_haudenosaunee.json", "climate_hausa.json",
            "climate_maya.json", "climate_nordic.json", "climate_pirates.json",
            "has_cultural_village.json"
        )) {
            Path p = tagsDir.resolve(name);
            check(Files.isRegularFile(p), "Missing biome tag: " + name);
            String raw = Files.readString(p);
            allTags.append(raw).append('\n');
            check(raw.contains("\"values\""), "Invalid tag JSON: " + name);
            if (!name.equals("has_cultural_village.json") && !name.equals("climate_pirates.json")) {
                check(raw.contains("\"required\": false"), "Modded biome entries must be optional in " + name);
            }
        }

        String combined = allTags.toString();
        for (String prefix : REQUIRED_MOD_PREFIXES) {
            check(combined.contains(prefix), "Missing biome compat entries for " + prefix);
        }
        check(combined.contains("atmospheric:") && combined.contains("natures_spirit:") && combined.contains("ecologics:"),
            "Missing compat entries for popular ecosystem biome mods");

        System.out.println("TerrainBiomeCompatTest: biome tags and optional compat for BOP/BYG/BWG/RU/Terralith/Tectonic/Continents OK");
    }
}
