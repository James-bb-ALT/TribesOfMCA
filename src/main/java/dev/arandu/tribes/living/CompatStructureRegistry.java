package dev.arandu.tribes.living;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.arandu.tribes.living.SettlementEnums.TraversalStrategy;
import dev.arandu.tribes.living.SettlementStructureRegistry.StructureCategory;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;

/**
 * Centralized metadata registry for all 66 Cultural Compatibility Structures
 * (6 civilizations x 11 mod integrations). Extends Tribes' existing StructureCategory
 * and CulturalBlueprintCatalog abstractions and supports datapack JSON overrides.
 */
public final class CompatStructureRegistry {
    public enum FunctionalRole {
        TELEPORT_MONUMENT,
        BOUNTY_POST,
        HUNTER_RESIDENCE,
        TERRITORIAL_TOTEM,
        PURIFICATION_SANCTUARY,
        COPPER_WORKSHOP,
        APIARY,
        COOK_KITCHEN,
        CHEF_KITCHEN,
        CROP_PLANTATION,
        FRUIT_ORCHARD
    }

    public enum PreferredZone {
        PLAZA_CORE,
        COMMERCIAL_CORE,
        RESIDENTIAL_DEFENSE,
        ADMIN_PROTECTED,
        COMMUNITY_SPECIALIZED,
        CRAFT_WORKSHOP,
        AGRICULTURAL_VEGETATED,
        RESIDENTIAL_PRODUCTIVE,
        AGRICULTURAL,
        AGRICULTURAL_TRANSITION
    }

    public record CompatEntry(
        String structureId,
        String templateName,
        String templateId,
        String civilizationId,
        String compatibilityMod,
        List<String> requiredMods,
        List<String> requiredCapabilities,
        StructureCategory structureCategory,
        FunctionalRole functionalRole,
        PreferredZone preferredZone,
        int width,
        int height,
        int depth,
        String entrancePosition,
        int placementPriority,
        int minimumPopulation,
        int minimumDevelopment,
        int minimumCount,
        int maximumCount,
        double selectionWeight,
        double spawnProbability,
        List<String> requiredProfessions,
        List<String> supportedProfessions,
        Map<String, Integer> constructionCost,
        int maintenanceCost,
        List<String> incompatibleStructures,
        List<String> requiredStructures,
        boolean insideWalledCorePreferred,
        int maximumFoundationHeight,
        boolean supportsAutonomousConstruction
    ) {
        public CulturalBlueprintCatalog.BlueprintSpec toBlueprintSpec() {
            return new CulturalBlueprintCatalog.BlueprintSpec(
                templateId,
                structureCategory,
                width,
                height,
                depth,
                functionalRole == FunctionalRole.HUNTER_RESIDENCE || functionalRole == FunctionalRole.COOK_KITCHEN ? 2 : 0,
                16,
                TraversalStrategy.LAYER_BASED,
                constructionCost
            );
        }
    }

    private record BaseTypeDef(
        String templateName,
        String compatibilityMod,
        List<String> requiredMods,
        List<String> requiredCapabilities,
        StructureCategory category,
        FunctionalRole role,
        PreferredZone zone,
        int w, int h, int d,
        int priority,
        int minPop,
        int minDev,
        int minCount,
        int maxCount,
        double weight,
        double prob,
        List<String> reqProfs,
        List<String> supProfs,
        int maintCost,
        boolean insideWalls,
        int maxFoundation,
        boolean autonomous
    ) {}

    private static final List<String> CULTURES = List.of(
        "guarani", "haudenosaunee", "hausa", "maya", "nordic", "pirates"
    );

    private static final List<BaseTypeDef> BASE_TYPES = List.of(
        new BaseTypeDef("catalog_waystone_monument", "waystones", List.of("waystones"), List.of("teleport"),
            StructureCategory.CIVIC, FunctionalRole.TELEPORT_MONUMENT, PreferredZone.PLAZA_CORE,
            7, 7, 7, 100, 4, 1, 0, 1, 1.0, 0.80,
            List.of(), List.of(), 2, true, 3, true),
        new BaseTypeDef("catalog_bounty_post", "bountiful", List.of("bountiful"), List.of("bountyboard"),
            StructureCategory.CIVIC, FunctionalRole.BOUNTY_POST, PreferredZone.COMMERCIAL_CORE,
            9, 8, 7, 95, 8, 1, 0, 1, 0.95, 0.65,
            List.of(), List.of(), 3, true, 3, true),
        new BaseTypeDef("catalog_hunter_residence", "vampirism", List.of("vampirism"), List.of("hunter_trainer"),
            StructureCategory.DEFENSE, FunctionalRole.HUNTER_RESIDENCE, PreferredZone.RESIDENTIAL_DEFENSE,
            13, 10, 15, 70, 12, 2, 0, 2, 0.75, 0.35,
            List.of(), List.of("vampirism:hunter"), 6, true, 3, true),
        new BaseTypeDef("catalog_territorial_monument", "vampirism", List.of("vampirism"), List.of("village_totem"),
            StructureCategory.CIVIC, FunctionalRole.TERRITORIAL_TOTEM, PreferredZone.ADMIN_PROTECTED,
            7, 7, 7, 90, 4, 1, 0, 1, 0.90, 0.50,
            List.of(), List.of(), 2, true, 3, true),
        new BaseTypeDef("catalog_cleansing_sanctuary", "vampirism", List.of("vampirism"), List.of("altar_cleansing"),
            StructureCategory.CIVIC, FunctionalRole.PURIFICATION_SANCTUARY, PreferredZone.COMMUNITY_SPECIALIZED,
            11, 9, 13, 65, 16, 2, 0, 1, 0.70, 0.40,
            List.of(), List.of("minecraft:cleric"), 5, true, 3, true),
        new BaseTypeDef("catalog_copper_golem_workshop", "friendsandfoes", List.of("friendsandfoes"), List.of("copper_golem"),
            StructureCategory.PRODUCTION, FunctionalRole.COPPER_WORKSHOP, PreferredZone.CRAFT_WORKSHOP,
            11, 9, 11, 75, 12, 2, 0, 2, 0.80, 0.30,
            List.of(), List.of("minecraft:toolsmith"), 8, true, 3, true),
        new BaseTypeDef("catalog_apiary", "friendsandfoes", List.of("friendsandfoes"), List.of("beehive"),
            StructureCategory.AGRICULTURAL, FunctionalRole.APIARY, PreferredZone.AGRICULTURAL_VEGETATED,
            13, 8, 15, 82, 6, 1, 0, 4, 0.85, 0.60,
            List.of(), List.of("friendsandfoes:beekeeper"), 3, false, 3, true),
        new BaseTypeDef("catalog_cook_house", "chefsdelight", List.of("chefsdelight", "farmersdelight"), List.of("skillet"),
            StructureCategory.PRODUCTION, FunctionalRole.COOK_KITCHEN, PreferredZone.RESIDENTIAL_PRODUCTIVE,
            9, 9, 11, 88, 6, 1, 0, 4, 0.90, 0.75,
            List.of(), List.of("chefsdelight:cook"), 4, true, 3, true),
        new BaseTypeDef("catalog_chef_house", "chefsdelight", List.of("chefsdelight", "farmersdelight"), List.of("cooking_pot"),
            StructureCategory.PRODUCTION, FunctionalRole.CHEF_KITCHEN, PreferredZone.COMMERCIAL_CORE,
            13, 10, 15, 72, 20, 3, 0, 3, 0.80, 0.50,
            List.of(), List.of("chefsdelight:chef", "chefsdelight:cook"), 7, true, 3, true),
        new BaseTypeDef("catalog_plantation", "croptopia", List.of("croptopia"), List.of("croptopia_crops"),
            StructureCategory.AGRICULTURAL, FunctionalRole.CROP_PLANTATION, PreferredZone.AGRICULTURAL,
            15, 7, 15, 92, 4, 1, 0, 6, 0.95, 0.85,
            List.of(), List.of("minecraft:farmer"), 3, false, 3, true),
        new BaseTypeDef("catalog_orchard", "croptopia", List.of("croptopia"), List.of("croptopia_trees"),
            StructureCategory.AGRICULTURAL, FunctionalRole.FRUIT_ORCHARD, PreferredZone.AGRICULTURAL_TRANSITION,
            17, 7, 17, 78, 8, 2, 0, 4, 0.82, 0.60,
            List.of(), List.of("minecraft:farmer"), 4, false, 3, true)
    );

    private static final Map<String, CompatEntry> ENTRIES = new LinkedHashMap<>();
    private static final Map<String, EnumMap<FunctionalRole, CompatEntry>> BY_CULTURE_ROLE = new LinkedHashMap<>();
    private static final Map<String, Double> OVERRIDE_PROB = new LinkedHashMap<>();

    static {
        rebuildDefaults();
    }

    private CompatStructureRegistry() {}

    private static void rebuildDefaults() {
        ENTRIES.clear();
        BY_CULTURE_ROLE.clear();
        for (String culture : CULTURES) {
            EnumMap<FunctionalRole, CompatEntry> roleMap = new EnumMap<>(FunctionalRole.class);
            BY_CULTURE_ROLE.put(culture, roleMap);
            for (BaseTypeDef b : BASE_TYPES) {
                String shortType = b.templateName().replace("catalog_", "");
                String sid = culture + "_compat_" + shortType;
                String tid = "tribesofmca:modular/" + culture + "/" + b.templateName();
                Map<String, Integer> cost = buildCulturalMaterialBill(culture, b.role());
                List<String> incomp = b.role() == FunctionalRole.BOUNTY_POST
                    ? List.of("bounty_board_kiosk")
                    : List.of();
                CompatEntry entry = new CompatEntry(
                    sid, b.templateName(), tid, culture, b.compatibilityMod(),
                    b.requiredMods(), b.requiredCapabilities(), b.category(), b.role(), b.zone(),
                    b.w(), b.h(), b.d(),
                    (b.w() / 2) + ",1,0",
                    b.priority(), b.minPop(), b.minDev(), b.minCount(), b.maxCount(),
                    b.weight(), OVERRIDE_PROB.getOrDefault(sid, b.prob()),
                    b.reqProfs(), b.supProfs(), cost, b.maintCost(),
                    incomp, List.of(), b.insideWalls(), b.maxFoundation(), b.autonomous()
                );
                ENTRIES.put(sid, entry);
                roleMap.put(b.role(), entry);
            }
        }
    }

    private static Map<String, Integer> buildCulturalMaterialBill(String culture, FunctionalRole role) {
        String plank = switch (culture) {
            case "guarani", "maya" -> "minecraft:jungle_planks";
            case "hausa" -> "minecraft:acacia_planks";
            case "haudenosaunee" -> "minecraft:dark_oak_planks";
            case "nordic" -> "minecraft:spruce_planks";
            default -> "minecraft:oak_planks";
        };
        Map<String, Integer> cost = new LinkedHashMap<>();
        cost.put(plank, role == FunctionalRole.TELEPORT_MONUMENT || role == FunctionalRole.TERRITORIAL_TOTEM ? 8 : 24);
        cost.put("minecraft:cobblestone", 12);
        switch (role) {
            case COPPER_WORKSHOP -> {
                cost.put("minecraft:copper_ingot", 18);
                cost.put("minecraft:carved_pumpkin", 2);
                cost.put("minecraft:lightning_rod", 2);
            }
            case APIARY -> {
                cost.put("minecraft:beehive", 4);
                cost.put("minecraft:campfire", 4);
            }
            case COOK_KITCHEN, CHEF_KITCHEN -> {
                cost.put("minecraft:iron_ingot", role == FunctionalRole.CHEF_KITCHEN ? 8 : 4);
                cost.put("minecraft:brick", 6);
            }
            case CROP_PLANTATION, FRUIT_ORCHARD -> cost.put("minecraft:wheat_seeds", 12);
            case HUNTER_RESIDENCE, PURIFICATION_SANCTUARY -> cost.put("minecraft:gold_ingot", 4);
            default -> {}
        }
        return Collections.unmodifiableMap(cost);
    }

    public static void loadDatapackOverrides(ResourceManager manager) {
        OVERRIDE_PROB.clear();
        if (manager == null) {
            rebuildDefaults();
            return;
        }
        try {
            var res = manager.getResource(new ResourceLocation("tribesofmca", "compat_structures/registry.json"));
            if (res.isPresent()) {
                try (var reader = new InputStreamReader(res.get().open(), StandardCharsets.UTF_8)) {
                    JsonObject root = JsonParser.parseReader(reader).getAsJsonObject();
                    if (root.has("probabilities") && root.get("probabilities").isJsonObject()) {
                        for (Map.Entry<String, JsonElement> e : root.getAsJsonObject("probabilities").entrySet()) {
                            OVERRIDE_PROB.put(e.getKey(), Math.max(0.0, Math.min(1.0, e.getValue().getAsDouble())));
                        }
                    }
                }
            }
        } catch (Exception ignored) {}
        rebuildDefaults();
    }

    public static List<CompatEntry> all() {
        return List.copyOf(ENTRIES.values());
    }

    public static List<CompatEntry> forCulture(String culture) {
        String norm = SettlementPersonalityProfile.normalizeCulture(culture);
        List<CompatEntry> out = new ArrayList<>();
        for (CompatEntry e : ENTRIES.values()) {
            if (e.civilizationId().equals(norm)) out.add(e);
        }
        return out;
    }

    public static CompatEntry byId(String structureId) {
        return ENTRIES.get(structureId);
    }

    public static CompatEntry byCultureAndRole(String culture, FunctionalRole role) {
        EnumMap<FunctionalRole, CompatEntry> roleMap = BY_CULTURE_ROLE.get(SettlementPersonalityProfile.normalizeCulture(culture));
        return roleMap != null ? roleMap.get(role) : null;
    }
}
