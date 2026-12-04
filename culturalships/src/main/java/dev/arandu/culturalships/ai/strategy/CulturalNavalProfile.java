package dev.arandu.culturalships.ai.strategy;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import dev.arandu.culturalships.ai.model.NavalMissionType;
import dev.arandu.culturalships.ai.model.NavigationClass;
import dev.arandu.culturalships.registry.Civilization;

import java.util.*;

/**
 * Data-driven cultural naval profile defining mission weights, preferred waterways,
 * vessel/settlement caps, escort policy, piracy behavior, and authorized trade goods.
 * Loaded from datapacks (`data/culturalships/naval_profiles/*.json`) with deterministic defaults.
 */
public record CulturalNavalProfile(
    String civilizationId,
    Map<NavalMissionType, Double> missionWeights,
    Set<NavigationClass> preferredNavigation,
    boolean piracyEnabled,
    boolean merchantEscortEnabled,
    boolean colonizationEnabled,
    int maxShipsSmallSettlement,
    int maxShipsMediumSettlement,
    int maxShipsLargeSettlement,
    int minVillageKeeperFloor,
    int cooldownTicksBetweenMissions,
    double riskAversionFactor,
    List<String> preferredTradeGoods
) {
    public double missionWeight(NavalMissionType type) {
        return this.missionWeights.getOrDefault(type, 0.0);
    }

    public int shipCapForPopulation(int population) {
        if (population <= 0) {
            return 0;
        }
        if (population < 8) {
            return this.maxShipsSmallSettlement;
        }
        if (population < 18) {
            return this.maxShipsMediumSettlement;
        }
        return this.maxShipsLargeSettlement;
    }

    public static CulturalNavalProfile fromJson(String fallbackId, JsonObject root) {
        String civ = root.has("civilization") ? root.get("civilization").getAsString().toLowerCase(Locale.ROOT) : fallbackId;
        Map<NavalMissionType, Double> weights = new EnumMap<>(NavalMissionType.class);
        if (root.has("mission_weights") && root.get("mission_weights").isJsonObject()) {
            JsonObject mw = root.getAsJsonObject("mission_weights");
            mapWeight(mw, weights, "fishing", NavalMissionType.FISHING);
            mapWeight(mw, weights, "river_trade", NavalMissionType.RIVER_TRADE);
            mapWeight(mw, weights, "coastal_trade", NavalMissionType.COASTAL_TRADE);
            mapWeight(mw, weights, "ocean_trade", NavalMissionType.OCEAN_TRADE);
            mapWeight(mw, weights, "trade", NavalMissionType.COASTAL_TRADE, NavalMissionType.RIVER_TRADE);
            mapWeight(mw, weights, "exploration", NavalMissionType.EXPLORATION);
            mapWeight(mw, weights, "transport", NavalMissionType.RIVER_TRANSPORT, NavalMissionType.PASSENGER_TRANSPORT, NavalMissionType.RESOURCE_TRANSPORT);
            mapWeight(mw, weights, "diplomacy", NavalMissionType.DIPLOMATIC_TRAVEL);
            mapWeight(mw, weights, "patrol", NavalMissionType.DEFENSIVE_PATROL, NavalMissionType.CONVOY_ESCORT);
            mapWeight(mw, weights, "military_transport", NavalMissionType.MILITARY_TRANSPORT, NavalMissionType.COASTAL_RAID);
            mapWeight(mw, weights, "piracy", NavalMissionType.PIRATE_CRUISE, NavalMissionType.NAVAL_INTERCEPTION);
            mapWeight(mw, weights, "colonization", NavalMissionType.SETTLEMENT_EXPEDITION);
        }

        Set<NavigationClass> nav = EnumSet.noneOf(NavigationClass.class);
        if (root.has("preferred_navigation") && root.get("preferred_navigation").isJsonArray()) {
            for (JsonElement el : root.getAsJsonArray("preferred_navigation")) {
                try {
                    nav.add(NavigationClass.valueOf(el.getAsString().toUpperCase(Locale.ROOT)));
                } catch (IllegalArgumentException ignored) {
                }
            }
        }
        if (nav.isEmpty()) {
            nav.addAll(EnumSet.of(NavigationClass.RIVER, NavigationClass.COASTAL));
        }

        boolean piracy = root.has("piracy_enabled") && root.get("piracy_enabled").getAsBoolean();
        boolean escort = !root.has("merchant_escort_enabled") || root.get("merchant_escort_enabled").getAsBoolean();
        boolean col = root.has("colonization_enabled") && root.get("colonization_enabled").getAsBoolean();

        int maxSmall = root.has("max_ships_small") ? root.get("max_ships_small").getAsInt() : 2;
        int maxMed = root.has("max_ships_medium") ? root.get("max_ships_medium").getAsInt() : 4;
        int maxLarge = root.has("max_ships_large") ? root.get("max_ships_large").getAsInt() : 8;
        int keeperFloor = root.has("min_village_keeper_floor") ? root.get("min_village_keeper_floor").getAsInt() : 2;
        int cooldown = root.has("cooldown_ticks") ? root.get("cooldown_ticks").getAsInt() : 400;
        double risk = root.has("risk_aversion") ? root.get("risk_aversion").getAsDouble() : 1.0;

        List<String> goods = new ArrayList<>();
        if (root.has("preferred_trade_goods") && root.get("preferred_trade_goods").isJsonArray()) {
            for (JsonElement el : root.getAsJsonArray("preferred_trade_goods")) {
                goods.add(el.getAsString());
            }
        }
        if (goods.isEmpty()) {
            goods = List.of("minecraft:wheat", "minecraft:cod", "minecraft:oak_planks", "minecraft:paper");
        }

        return new CulturalNavalProfile(
            civ, Collections.unmodifiableMap(weights), Collections.unmodifiableSet(nav),
            piracy, escort, col, maxSmall, maxMed, maxLarge, keeperFloor, cooldown, risk, List.copyOf(goods)
        );
    }

    private static void mapWeight(JsonObject obj, Map<NavalMissionType, Double> out, String key, NavalMissionType... targets) {
        if (!obj.has(key)) {
            return;
        }
        double v = Math.max(0.0, obj.get(key).getAsDouble());
        for (NavalMissionType t : targets) {
            out.merge(t, v, Math::max);
        }
    }

    public static Map<String, CulturalNavalProfile> builtInDefaults() {
        Map<String, CulturalNavalProfile> map = new LinkedHashMap<>();

        map.put("guarani", new CulturalNavalProfile(
            "guarani",
            weightsOf(
                NavalMissionType.FISHING, 45,
                NavalMissionType.RIVER_TRANSPORT, 20,
                NavalMissionType.PASSENGER_TRANSPORT, 18,
                NavalMissionType.RESOURCE_TRANSPORT, 16,
                NavalMissionType.RIVER_TRADE, 20,
                NavalMissionType.EXPLORATION, 10,
                NavalMissionType.DEFENSIVE_PATROL, 5
            ),
            EnumSet.of(NavigationClass.SHALLOW_RIVER, NavigationClass.RIVER, NavigationClass.LAKE, NavigationClass.COASTAL),
            false, false, false, 2, 4, 8, 2, 300, 1.35,
            List.of("minecraft:cod", "minecraft:salmon", "minecraft:melon_slice", "minecraft:cocoa_beans", "minecraft:oak_planks")
        ));

        map.put("haudenosaunee", new CulturalNavalProfile(
            "haudenosaunee",
            weightsOf(
                NavalMissionType.FISHING, 25,
                NavalMissionType.RIVER_TRADE, 30,
                NavalMissionType.RIVER_TRANSPORT, 15,
                NavalMissionType.PASSENGER_TRANSPORT, 15,
                NavalMissionType.DIPLOMATIC_TRAVEL, 18,
                NavalMissionType.EXPLORATION, 15,
                NavalMissionType.DEFENSIVE_PATROL, 10,
                NavalMissionType.MILITARY_TRANSPORT, 5
            ),
            EnumSet.of(NavigationClass.SHALLOW_RIVER, NavigationClass.RIVER, NavigationClass.LAKE, NavigationClass.COASTAL),
            false, true, false, 2, 4, 8, 2, 300, 1.10,
            List.of("minecraft:wheat", "minecraft:leather", "minecraft:birch_planks", "minecraft:salmon", "minecraft:paper")
        ));

        map.put("hausa", new CulturalNavalProfile(
            "hausa",
            weightsOf(
                NavalMissionType.FISHING, 15,
                NavalMissionType.RIVER_TRADE, 55,
                NavalMissionType.RESOURCE_TRANSPORT, 20,
                NavalMissionType.RIVER_TRANSPORT, 10,
                NavalMissionType.PASSENGER_TRANSPORT, 12,
                NavalMissionType.EXPLORATION, 10,
                NavalMissionType.CONVOY_ESCORT, 12,
                NavalMissionType.DEFENSIVE_PATROL, 5,
                NavalMissionType.MILITARY_TRANSPORT, 5
            ),
            EnumSet.of(NavigationClass.SHALLOW_RIVER, NavigationClass.RIVER, NavigationClass.LAKE),
            false, true, false, 2, 5, 10, 3, 280, 1.25,
            List.of("minecraft:wheat", "minecraft:terracotta", "minecraft:white_wool", "minecraft:paper", "minecraft:sugar", "minecraft:cobblestone")
        ));

        map.put("maya", new CulturalNavalProfile(
            "maya",
            weightsOf(
                NavalMissionType.FISHING, 25,
                NavalMissionType.COASTAL_TRADE, 40,
                NavalMissionType.RIVER_TRADE, 25,
                NavalMissionType.RESOURCE_TRANSPORT, 18,
                NavalMissionType.PASSENGER_TRANSPORT, 10,
                NavalMissionType.EXPLORATION, 10,
                NavalMissionType.CONVOY_ESCORT, 16,
                NavalMissionType.DEFENSIVE_PATROL, 10,
                NavalMissionType.MILITARY_TRANSPORT, 5
            ),
            EnumSet.of(NavigationClass.SHALLOW_RIVER, NavigationClass.RIVER, NavigationClass.LAKE, NavigationClass.COASTAL),
            false, true, false, 3, 6, 15, 2, 260, 1.20,
            List.of("minecraft:cocoa_beans", "minecraft:terracotta", "minecraft:obsidian", "minecraft:sugar", "minecraft:white_wool", "minecraft:wheat")
        ));

        map.put("nordic", new CulturalNavalProfile(
            "nordic",
            weightsOf(
                NavalMissionType.FISHING, 15,
                NavalMissionType.COASTAL_TRADE, 25,
                NavalMissionType.OCEAN_TRADE, 25,
                NavalMissionType.EXPLORATION, 15,
                NavalMissionType.RESOURCE_TRANSPORT, 8,
                NavalMissionType.DEFENSIVE_PATROL, 10,
                NavalMissionType.CONVOY_ESCORT, 14,
                NavalMissionType.MILITARY_TRANSPORT, 25,
                NavalMissionType.COASTAL_RAID, 22,
                NavalMissionType.SETTLEMENT_EXPEDITION, 10
            ),
            EnumSet.of(NavigationClass.RIVER, NavigationClass.COASTAL, NavigationClass.OPEN_OCEAN),
            false, true, true, 3, 8, 20, 2, 240, 0.75,
            List.of("minecraft:cod", "minecraft:spruce_planks", "minecraft:iron_ingot", "minecraft:iron_axe", "minecraft:white_wool")
        ));

        map.put("pirate", new CulturalNavalProfile(
            "pirate",
            weightsOf(
                NavalMissionType.FISHING, 5,
                NavalMissionType.COASTAL_TRADE, 10,
                NavalMissionType.EXPLORATION, 15,
                NavalMissionType.RESOURCE_TRANSPORT, 5,
                NavalMissionType.DEFENSIVE_PATROL, 10,
                NavalMissionType.MILITARY_TRANSPORT, 10,
                NavalMissionType.PIRATE_CRUISE, 45,
                NavalMissionType.NAVAL_INTERCEPTION, 45,
                NavalMissionType.COASTAL_RAID, 20
            ),
            EnumSet.of(NavigationClass.RIVER, NavigationClass.COASTAL, NavigationClass.OPEN_OCEAN),
            true, false, false, 2, 6, 15, 1, 200, 0.55,
            List.of("minecraft:gold_ingot", "minecraft:gunpowder", "minecraft:cod", "minecraft:oak_planks", "minecraft:wheat")
        ));
        map.put("pirates", map.get("pirate"));
        return map;
    }

    private static Map<NavalMissionType, Double> weightsOf(Object... pairs) {
        Map<NavalMissionType, Double> m = new EnumMap<>(NavalMissionType.class);
        for (int i = 0; i < pairs.length; i += 2) {
            m.put((NavalMissionType) pairs[i], ((Number) pairs[i + 1]).doubleValue());
        }
        return Collections.unmodifiableMap(m);
    }

    public static String normalizeCultureKey(String raw) {
        if (raw == null || raw.isBlank()) {
            return "guarani";
        }
        String clean = raw.toLowerCase(Locale.ROOT);
        int colon = clean.indexOf(':');
        if (colon >= 0) {
            clean = clean.substring(colon + 1);
        }
        if ("pirates".equals(clean) || Civilization.PIRATE.id().equals(clean)) {
            return "pirate";
        }
        return clean;
    }
}
