package dev.arandu.tribes.politics;

import java.util.List;
import java.util.Locale;

/**
 * Parameterizable cultural landscaping profiles and semantic zone classification
 * for all six civilizations.
 */
public final class CulturalLandscapeProfile {
    public enum Zone {
        RESIDENTIAL, COMMUNAL, COMMERCIAL, AGRICULTURAL, WORK, CEREMONIAL, DEFENSIVE, PORT, NATURAL_TRANSITION
    }

    public enum TreeStyle {
        TROPICAL_SHADE, TEMPERATE_OAK, SAVANNA_ACACIA, MAYA_CANOPY, NORDIC_PINE, COASTAL_PALM
    }

    public record Profile(
        String culture,
        TreeStyle treeStyle,
        int desiredTrees,
        int treeRadius,
        int treeSpacing,
        int propDensityPercent,
        boolean allowBamboo,
        boolean allowBoulders,
        boolean allowFlowers,
        boolean allowWoodpiles,
        boolean allowNauticalProps
    ) {}

    private static final List<Profile> PROFILES = List.of(
        new Profile("guarani", TreeStyle.TROPICAL_SHADE, 22, 3, 7, 32, true, false, true, false, false),
        new Profile("haudenosaunee", TreeStyle.TEMPERATE_OAK, 16, 3, 8, 24, false, false, true, true, false),
        new Profile("hausa", TreeStyle.SAVANNA_ACACIA, 10, 3, 10, 22, false, false, true, false, false),
        new Profile("maya", TreeStyle.MAYA_CANOPY, 16, 3, 8, 24, false, true, true, false, false),
        new Profile("nordic", TreeStyle.NORDIC_PINE, 18, 2, 7, 28, false, true, false, true, false),
        new Profile("pirates", TreeStyle.COASTAL_PALM, 24, 3, 7, 26, false, false, true, false, true)
    );

    private CulturalLandscapeProfile() {}

    public static Profile forCulture(String culture) {
        if (culture != null) {
            String key = culture.toLowerCase(Locale.ROOT);
            for (var p : PROFILES) {
                if (p.culture().equals(key)) return p;
            }
        }
        return PROFILES.get(0);
    }

    public static Zone classifyZone(String culture, int dx, int dz, int radius) {
        double dist = Math.hypot(dx, dz);
        if (dist > radius * 0.78) return Zone.NATURAL_TRANSITION;
        if (dist < 10) {
            return switch (culture == null ? "" : culture.toLowerCase(Locale.ROOT)) {
                case "maya" -> Zone.CEREMONIAL;
                case "pirates" -> Zone.PORT;
                default -> Zone.COMMUNAL;
            };
        }
        if ("pirates".equalsIgnoreCase(culture) && dz > 12) return Zone.PORT;
        if ("hausa".equalsIgnoreCase(culture) && dx > 10 && Math.abs(dz) < 12) return Zone.COMMERCIAL;
        if (dz > 18 && dx > 12) return Zone.AGRICULTURAL;
        if (dx < -16 && dz < 0) return Zone.WORK;
        return Zone.RESIDENTIAL;
    }
}
