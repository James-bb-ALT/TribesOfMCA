package dev.arandu.tribes.living;

import dev.arandu.tribes.living.SettlementEnums.TraversalStrategy;
import dev.arandu.tribes.living.SettlementStructureRegistry.StructureCategory;

import java.util.*;

/**
 * Maps real cultural TribesOfMCA modular/civic templates and authentic material bills
 * for progressive living construction, watchtowers, docks, walls, and repairs.
 */
public final class CulturalBlueprintCatalog {
    public record BlueprintSpec(
        String templateId,
        StructureCategory category,
        int estimatedWidth,
        int estimatedHeight,
        int estimatedDepth,
        int residentialCapacity,
        int storageCapacity,
        TraversalStrategy defaultTraversal,
        Map<String, Integer> materialCost
    ) {}

    private CulturalBlueprintCatalog() {}

    public static BlueprintSpec selectForNeed(String cultureId, StructureCategory category, int tierHint) {
        String c = SettlementPersonalityProfile.normalizeCulture(cultureId);
        return switch (c) {
            case "guarani" -> guaraniSpec(category, tierHint);
            case "haudenosaunee" -> haudSpec(category, tierHint);
            case "hausa" -> hausaSpec(category, tierHint);
            case "maya" -> mayaSpec(category, tierHint);
            case "nordic" -> nordicSpec(category, tierHint);
            case "pirates" -> pirateSpec(category, tierHint);
            default -> guaraniSpec(category, tierHint);
        };
    }

    private static BlueprintSpec guaraniSpec(StructureCategory cat, int tier) {
        return switch (cat) {
            case RESIDENTIAL -> tier > 1
                ? new BlueprintSpec("tribesofmca:modular/guarani/rev16_oga_medium", cat, 9, 6, 9, 6, 16, TraversalStrategy.HILBERT,
                    Map.of("minecraft:oak_planks", 24, "minecraft:oak_log", 12, "minecraft:wheat", 6))
                : new BlueprintSpec("tribesofmca:modular/guarani/rev16_oga_small", cat, 7, 5, 7, 4, 12, TraversalStrategy.HILBERT,
                    Map.of("minecraft:oak_planks", 16, "minecraft:oak_log", 8));
            case PRODUCTION -> new BlueprintSpec("tribesofmca:modular/guarani/rev16_kitchen_work_shelter", cat, 7, 5, 7, 0, 24, TraversalStrategy.HILBERT,
                Map.of("minecraft:oak_planks", 14, "minecraft:oak_log", 6, "minecraft:cobblestone", 6));
            case STORAGE -> new BlueprintSpec("tribesofmca:modular/guarani/rev16_raised_granary", cat, 7, 6, 7, 0, 64, TraversalStrategy.LAYER_BASED,
                Map.of("minecraft:oak_planks", 18, "minecraft:oak_log", 8, "minecraft:chest", 1));
            case AGRICULTURAL -> new BlueprintSpec("tribesofmca:modular/guarani/rev16_farm_shelter", cat, 9, 5, 9, 0, 24, TraversalStrategy.LINEAR,
                Map.of("minecraft:oak_planks", 12, "minecraft:oak_log", 6, "minecraft:wheat", 6));
            case DEFENSE -> new BlueprintSpec("tribesofmca:civic/guarani/gathering_space", cat, 7, 7, 7, 0, 12, TraversalStrategy.LAYER_BASED,
                Map.of("minecraft:oak_log", 16, "minecraft:oak_planks", 12, "minecraft:torch", 4));
            case NAVAL -> new BlueprintSpec("tribesofmca:civic/pirates/dock", cat, 9, 5, 9, 0, 32, TraversalStrategy.LINEAR,
                Map.of("minecraft:oak_planks", 20, "minecraft:oak_log", 8));
            default -> new BlueprintSpec("tribesofmca:modular/guarani/rev16_opy_prayer_house", cat, 9, 6, 9, 0, 16, TraversalStrategy.HILBERT,
                Map.of("minecraft:oak_planks", 20, "minecraft:oak_log", 10));
        };
    }

    private static BlueprintSpec haudSpec(StructureCategory cat, int tier) {
        return switch (cat) {
            case RESIDENTIAL -> tier > 1
                ? new BlueprintSpec("tribesofmca:modular/haudenosaunee/rev17_bark_longhouse_medium", cat, 11, 7, 9, 10, 20, TraversalStrategy.HILBERT,
                    Map.of("minecraft:oak_log", 16, "minecraft:oak_planks", 28))
                : new BlueprintSpec("tribesofmca:modular/haudenosaunee/rev17_bark_longhouse_small", cat, 9, 6, 7, 6, 16, TraversalStrategy.HILBERT,
                    Map.of("minecraft:oak_log", 10, "minecraft:oak_planks", 18));
            case PRODUCTION -> new BlueprintSpec("tribesofmca:modular/haudenosaunee/rev17_open_workshop", cat, 9, 6, 7, 0, 24, TraversalStrategy.HILBERT,
                Map.of("minecraft:oak_log", 8, "minecraft:oak_planks", 16));
            case STORAGE -> new BlueprintSpec("tribesofmca:modular/haudenosaunee/rev17_stilt_granary", cat, 7, 6, 7, 0, 64, TraversalStrategy.LAYER_BASED,
                Map.of("minecraft:oak_log", 10, "minecraft:oak_planks", 18, "minecraft:chest", 1));
            case AGRICULTURAL -> new BlueprintSpec("tribesofmca:modular/haudenosaunee/rev17_three_sisters_field", cat, 11, 4, 11, 0, 16, TraversalStrategy.LINEAR,
                Map.of("minecraft:oak_log", 6, "minecraft:oak_planks", 10, "minecraft:wheat", 6));
            case DEFENSE -> new BlueprintSpec("tribesofmca:modular/haudenosaunee/rev17_palisade_gate", cat, 7, 7, 7, 0, 12, TraversalStrategy.LAYER_BASED,
                Map.of("minecraft:oak_log", 18, "minecraft:oak_planks", 12, "minecraft:torch", 4));
            case NAVAL -> new BlueprintSpec("tribesofmca:civic/pirates/dock", cat, 9, 5, 9, 0, 32, TraversalStrategy.LINEAR,
                Map.of("minecraft:oak_planks", 20, "minecraft:oak_log", 8));
            default -> new BlueprintSpec("tribesofmca:modular/haudenosaunee/rev17_arched_council_house", cat, 11, 7, 9, 0, 24, TraversalStrategy.HILBERT,
                Map.of("minecraft:oak_log", 14, "minecraft:oak_planks", 22));
        };
    }

    private static BlueprintSpec hausaSpec(StructureCategory cat, int tier) {
        return switch (cat) {
            case RESIDENTIAL -> tier > 1
                ? new BlueprintSpec("tribesofmca:modular/hausa/rev18_gida_medium", cat, 11, 7, 9, 10, 24, TraversalStrategy.HILBERT,
                    Map.of("minecraft:cobblestone", 24, "minecraft:oak_planks", 16))
                : new BlueprintSpec("tribesofmca:modular/hausa/rev18_gida_small", cat, 9, 6, 7, 6, 16, TraversalStrategy.HILBERT,
                    Map.of("minecraft:cobblestone", 16, "minecraft:oak_planks", 10));
            case PRODUCTION -> new BlueprintSpec("tribesofmca:civic/hausa/textile_workshop", cat, 9, 6, 9, 0, 32, TraversalStrategy.HILBERT,
                Map.of("minecraft:cobblestone", 16, "minecraft:oak_planks", 14));
            case STORAGE -> new BlueprintSpec("tribesofmca:modular/hausa/rev18_granary_court", cat, 9, 6, 9, 0, 72, TraversalStrategy.LAYER_BASED,
                Map.of("minecraft:cobblestone", 20, "minecraft:oak_planks", 12, "minecraft:chest", 1));
            case AGRICULTURAL -> new BlueprintSpec("tribesofmca:civic/hausa/courtyard", cat, 9, 5, 9, 0, 24, TraversalStrategy.LINEAR,
                Map.of("minecraft:cobblestone", 12, "minecraft:wheat", 6));
            case DEFENSE -> new BlueprintSpec("tribesofmca:modular/hausa/rev18_city_gate", cat, 9, 8, 7, 0, 16, TraversalStrategy.LAYER_BASED,
                Map.of("minecraft:cobblestone", 24, "minecraft:oak_planks", 8, "minecraft:torch", 4));
            case NAVAL -> new BlueprintSpec("tribesofmca:civic/pirates/dock", cat, 9, 5, 9, 0, 32, TraversalStrategy.LINEAR,
                Map.of("minecraft:oak_planks", 20, "minecraft:cobblestone", 8));
            default -> new BlueprintSpec("tribesofmca:modular/hausa/rev18_suq_market", cat, 11, 7, 9, 0, 32, TraversalStrategy.HILBERT,
                Map.of("minecraft:cobblestone", 20, "minecraft:oak_planks", 14));
        };
    }

    private static BlueprintSpec mayaSpec(StructureCategory cat, int tier) {
        return switch (cat) {
            case RESIDENTIAL -> tier > 1
                ? new BlueprintSpec("tribesofmca:modular/maya/rev19_thatched_home_medium", cat, 9, 6, 9, 6, 18, TraversalStrategy.HILBERT,
                    Map.of("minecraft:cobblestone", 18, "minecraft:oak_planks", 16))
                : new BlueprintSpec("tribesofmca:modular/maya/rev19_thatched_home_small", cat, 7, 5, 7, 4, 12, TraversalStrategy.HILBERT,
                    Map.of("minecraft:cobblestone", 12, "minecraft:oak_planks", 12));
            case PRODUCTION -> new BlueprintSpec("tribesofmca:modular/maya/rev19_terrace_workyard", cat, 9, 6, 9, 0, 28, TraversalStrategy.HILBERT,
                Map.of("minecraft:cobblestone", 18, "minecraft:oak_planks", 12));
            case STORAGE -> new BlueprintSpec("tribesofmca:civic/maya/market", cat, 9, 6, 9, 0, 64, TraversalStrategy.LAYER_BASED,
                Map.of("minecraft:cobblestone", 18, "minecraft:oak_planks", 12, "minecraft:chest", 1));
            case DEFENSE -> new BlueprintSpec("tribesofmca:modular/maya/rev19_round_observatory", cat, 9, 9, 9, 0, 16, TraversalStrategy.LAYER_BASED,
                Map.of("minecraft:cobblestone", 28, "minecraft:torch", 4));
            case NAVAL -> new BlueprintSpec("tribesofmca:civic/pirates/dock", cat, 9, 5, 9, 0, 32, TraversalStrategy.LINEAR,
                Map.of("minecraft:oak_planks", 20, "minecraft:cobblestone", 8));
            default -> new BlueprintSpec("tribesofmca:modular/maya/rev19_courtyard_palace", cat, 11, 7, 11, 0, 24, TraversalStrategy.HILBERT,
                Map.of("minecraft:cobblestone", 24, "minecraft:oak_planks", 14));
        };
    }

    private static BlueprintSpec nordicSpec(StructureCategory cat, int tier) {
        return switch (cat) {
            case RESIDENTIAL -> tier > 1
                ? new BlueprintSpec("tribesofmca:modular/nordic/rev21_timber_longhouse_medium", cat, 11, 7, 9, 8, 20, TraversalStrategy.HILBERT,
                    Map.of("minecraft:oak_log", 14, "minecraft:oak_planks", 24, "minecraft:cobblestone", 12))
                : new BlueprintSpec("tribesofmca:modular/nordic/rev21_turf_house", cat, 7, 5, 7, 4, 12, TraversalStrategy.HILBERT,
                    Map.of("minecraft:oak_log", 8, "minecraft:oak_planks", 14, "minecraft:cobblestone", 8));
            case PRODUCTION -> new BlueprintSpec("tribesofmca:modular/nordic/rev21_carpentry_workshop", cat, 9, 6, 9, 0, 28, TraversalStrategy.HILBERT,
                Map.of("minecraft:oak_log", 10, "minecraft:oak_planks", 18, "minecraft:cobblestone", 10));
            case STORAGE -> new BlueprintSpec("tribesofmca:modular/nordic/rev21_barn_stable", cat, 9, 6, 9, 0, 64, TraversalStrategy.LAYER_BASED,
                Map.of("minecraft:oak_log", 12, "minecraft:oak_planks", 18, "minecraft:chest", 1));
            case AGRICULTURAL -> new BlueprintSpec("tribesofmca:modular/nordic/rev21_fishing_hut", cat, 7, 6, 7, 0, 24, TraversalStrategy.HILBERT,
                Map.of("minecraft:oak_log", 8, "minecraft:oak_planks", 14));
            case DEFENSE -> new BlueprintSpec("tribesofmca:modular/nordic/rev21_watchtower", cat, 7, 10, 7, 0, 12, TraversalStrategy.LAYER_BASED,
                Map.of("minecraft:cobblestone", 22, "minecraft:oak_log", 14, "minecraft:torch", 4));
            case NAVAL -> new BlueprintSpec("tribesofmca:modular/nordic/rev21_norse_shipyard", cat, 11, 7, 9, 0, 48, TraversalStrategy.LINEAR,
                Map.of("minecraft:oak_log", 14, "minecraft:oak_planks", 28));
            default -> new BlueprintSpec("tribesofmca:modular/nordic/rev21_chieftain_hall", cat, 11, 8, 11, 0, 32, TraversalStrategy.HILBERT,
                Map.of("minecraft:oak_log", 18, "minecraft:oak_planks", 28, "minecraft:cobblestone", 14));
        };
    }

    private static BlueprintSpec pirateSpec(StructureCategory cat, int tier) {
        return switch (cat) {
            case RESIDENTIAL -> tier > 1
                ? new BlueprintSpec("tribesofmca:modular/pirates/rev22_house_medium", cat, 9, 6, 9, 6, 18, TraversalStrategy.HILBERT,
                    Map.of("minecraft:oak_planks", 24, "minecraft:cobblestone", 14))
                : new BlueprintSpec("tribesofmca:modular/pirates/rev22_house_small", cat, 7, 5, 7, 4, 12, TraversalStrategy.HILBERT,
                    Map.of("minecraft:oak_planks", 16, "minecraft:cobblestone", 8));
            case PRODUCTION -> new BlueprintSpec("tribesofmca:modular/pirates/rev22_sailmakers_loft", cat, 9, 7, 9, 0, 28, TraversalStrategy.HILBERT,
                Map.of("minecraft:oak_planks", 20, "minecraft:cobblestone", 10));
            case STORAGE -> new BlueprintSpec("tribesofmca:modular/pirates/rev22_cargo_warehouse", cat, 11, 7, 9, 0, 80, TraversalStrategy.LAYER_BASED,
                Map.of("minecraft:oak_planks", 24, "minecraft:cobblestone", 16, "minecraft:chest", 1));
            case DEFENSE -> new BlueprintSpec("tribesofmca:modular/pirates/rev22_signal_tower", cat, 7, 11, 7, 0, 12, TraversalStrategy.LAYER_BASED,
                Map.of("minecraft:cobblestone", 24, "minecraft:oak_planks", 10, "minecraft:torch", 4));
            case NAVAL -> new BlueprintSpec("tribesofmca:modular/pirates/rev22_covered_shipyard", cat, 11, 7, 9, 0, 48, TraversalStrategy.LINEAR,
                Map.of("minecraft:oak_planks", 28, "minecraft:oak_log", 12));
            default -> new BlueprintSpec("tribesofmca:modular/pirates/rev22_captains_tavern", cat, 11, 7, 9, 0, 32, TraversalStrategy.HILBERT,
                Map.of("minecraft:oak_planks", 24, "minecraft:cobblestone", 16));
        };
    }

    public static String preferredWallBlock(String cultureId) {
        return switch (SettlementPersonalityProfile.normalizeCulture(cultureId)) {
            case "guarani", "haudenosaunee" -> "tribesofmca:palisade_log";
            case "hausa" -> "tribesofmca:adobe_bricks";
            case "maya" -> "tribesofmca:limestone_bricks";
            case "nordic" -> "tribesofmca:palisade_log";
            case "pirates" -> "minecraft:cobblestone";
            default -> "minecraft:cobblestone";
        };
    }

    public static String fallbackWallBlock(String cultureId) {
        return switch (SettlementPersonalityProfile.normalizeCulture(cultureId)) {
            case "guarani", "haudenosaunee", "nordic" -> "minecraft:oak_log";
            case "hausa", "maya", "pirates" -> "minecraft:cobblestone";
            default -> "minecraft:cobblestone";
        };
    }

    public static String preferredRoadBlock(String cultureId) {
        return switch (SettlementPersonalityProfile.normalizeCulture(cultureId)) {
            case "hausa" -> "minecraft:smooth_sandstone";
            case "maya" -> "minecraft:cobblestone";
            case "nordic" -> "minecraft:gravel";
            case "pirates" -> "minecraft:oak_planks";
            default -> "minecraft:dirt_path";
        };
    }
}
