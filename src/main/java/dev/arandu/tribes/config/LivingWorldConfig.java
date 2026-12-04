package dev.arandu.tribes.config;

import net.minecraftforge.common.ForgeConfigSpec;

/**
 * Unified Forge configuration for Tribes Living World systems (Sec 76).
 * Safe to query even in headless contexts without initialized ForgeConfigSpec values.
 */
public final class LivingWorldConfig {
    public static final ForgeConfigSpec SPEC;

    private static final ForgeConfigSpec.BooleanValue ENABLE_LIVING_WORLD;
    private static final ForgeConfigSpec.BooleanValue ENABLE_CARAVANS;
    private static final ForgeConfigSpec.BooleanValue ENABLE_CARTOGRAPHERS;
    private static final ForgeConfigSpec.BooleanValue ENABLE_DYNAMIC_ROADS;
    private static final ForgeConfigSpec.BooleanValue ENABLE_CULTURAL_BRIDGES;
    private static final ForgeConfigSpec.BooleanValue ENABLE_PHYSICAL_ECONOMY;
    private static final ForgeConfigSpec.BooleanValue ENABLE_SUSTAINABLE_FORESTRY;
    private static final ForgeConfigSpec.BooleanValue ENABLE_MIGRATIONS;
    private static final ForgeConfigSpec.BooleanValue ENABLE_HISTORICAL_RUINS;
    private static final ForgeConfigSpec.BooleanValue ENABLE_CHRONICLE_BOOKS;
    private static final ForgeConfigSpec.BooleanValue ENABLE_ICY_BETTER_HORSES;
    private static final ForgeConfigSpec.BooleanValue ENABLE_ASTIKOR_CARTS;
    private static final ForgeConfigSpec.BooleanValue ENABLE_SMALL_SHIPS_MULTIMODAL;
    private static final ForgeConfigSpec.BooleanValue ENABLE_SIMULATION_COMMANDS;

    private static final ForgeConfigSpec.IntValue MAX_SETTLEMENTS_PER_TICK;
    private static final ForgeConfigSpec.IntValue MAX_ACTIVE_CARAVANS;
    private static final ForgeConfigSpec.IntValue MAX_ACTIVE_EXPEDITIONS;
    private static final ForgeConfigSpec.DoubleValue RUIN_DECAY_MULTIPLIER;
    private static final ForgeConfigSpec.IntValue ROAD_UPGRADE_THRESHOLD;
    private static final ForgeConfigSpec.IntValue CHRONICLE_MAX_RAW_ENTRIES;

    static {
        ForgeConfigSpec.Builder b = new ForgeConfigSpec.Builder();
        b.push("living_world");
        ENABLE_LIVING_WORLD = b.define("enableLivingWorld", true);
        ENABLE_CARAVANS = b.define("enableCaravans", true);
        ENABLE_CARTOGRAPHERS = b.define("enableCartographers", true);
        ENABLE_DYNAMIC_ROADS = b.define("enableDynamicRoads", true);
        ENABLE_CULTURAL_BRIDGES = b.define("enableCulturalBridges", true);
        ENABLE_PHYSICAL_ECONOMY = b.define("enablePhysicalResourceEconomy", true);
        ENABLE_SUSTAINABLE_FORESTRY = b.define("enableSustainableForestry", true);
        ENABLE_MIGRATIONS = b.define("enableMigrations", true);
        ENABLE_HISTORICAL_RUINS = b.define("enableHistoricalRuins", true);
        ENABLE_CHRONICLE_BOOKS = b.define("enableChronicleBooks", true);
        ENABLE_SIMULATION_COMMANDS = b.define("enableSimulationInspectorCommands", true);
        b.pop();

        b.push("optional_integrations");
        ENABLE_ICY_BETTER_HORSES = b.define("enableIcyBetterHorsesIntegration", true);
        ENABLE_ASTIKOR_CARTS = b.define("enableAstikorCartsIntegration", true);
        ENABLE_SMALL_SHIPS_MULTIMODAL = b.define("enableSmallShipsMultimodalIntegration", true);
        b.pop();

        b.push("limits_and_tuning");
        MAX_SETTLEMENTS_PER_TICK = b.defineInRange("maxSimulatedSettlementsPerTick", 16, 1, 256);
        MAX_ACTIVE_CARAVANS = b.defineInRange("maxActiveCaravans", 24, 1, 256);
        MAX_ACTIVE_EXPEDITIONS = b.defineInRange("maxActiveExpeditions", 12, 1, 128);
        RUIN_DECAY_MULTIPLIER = b.defineInRange("ruinDecayRateMultiplier", 1.0, 0.0, 10.0);
        ROAD_UPGRADE_THRESHOLD = b.defineInRange("roadUpgradeUsageThreshold", 8, 1, 1000);
        CHRONICLE_MAX_RAW_ENTRIES = b.defineInRange("chronicleMaxRawEntries", 1024, 64, 16384);
        b.pop();

        SPEC = b.build();
    }

    private LivingWorldConfig() {}

    private static boolean getBool(ForgeConfigSpec.BooleanValue v, boolean def) {
        try { return SPEC.isLoaded() ? v.get() : def; } catch (Throwable ignored) { return def; }
    }

    private static int getInt(ForgeConfigSpec.IntValue v, int def) {
        try { return SPEC.isLoaded() ? v.get() : def; } catch (Throwable ignored) { return def; }
    }

    private static double getDouble(ForgeConfigSpec.DoubleValue v, double def) {
        try { return SPEC.isLoaded() ? v.get() : def; } catch (Throwable ignored) { return def; }
    }

    public static boolean isLivingWorldEnabled() { return getBool(ENABLE_LIVING_WORLD, true); }
    public static boolean isCaravansEnabled() { return getBool(ENABLE_CARAVANS, true); }
    public static boolean isCartographersEnabled() { return getBool(ENABLE_CARTOGRAPHERS, true); }
    public static boolean isDynamicRoadsEnabled() { return getBool(ENABLE_DYNAMIC_ROADS, true); }
    public static boolean isCulturalBridgesEnabled() { return getBool(ENABLE_CULTURAL_BRIDGES, true); }
    public static boolean isPhysicalEconomyEnabled() { return getBool(ENABLE_PHYSICAL_ECONOMY, true); }
    public static boolean isSustainableForestryEnabled() { return getBool(ENABLE_SUSTAINABLE_FORESTRY, true); }
    public static boolean isMigrationsEnabled() { return getBool(ENABLE_MIGRATIONS, true); }
    public static boolean isHistoricalRuinsEnabled() { return getBool(ENABLE_HISTORICAL_RUINS, true); }
    public static boolean isChronicleBooksEnabled() { return getBool(ENABLE_CHRONICLE_BOOKS, true); }
    public static boolean isIcyHorsesEnabled() { return getBool(ENABLE_ICY_BETTER_HORSES, true); }
    public static boolean isAstikorCartsEnabled() { return getBool(ENABLE_ASTIKOR_CARTS, true); }
    public static boolean isSmallShipsMultimodalEnabled() { return getBool(ENABLE_SMALL_SHIPS_MULTIMODAL, true); }
    public static boolean isSimulationCommandsEnabled() { return getBool(ENABLE_SIMULATION_COMMANDS, true); }

    public static int maxSettlementsPerTick() { return getInt(MAX_SETTLEMENTS_PER_TICK, 16); }
    public static int maxActiveCaravans() { return getInt(MAX_ACTIVE_CARAVANS, 24); }
    public static int maxActiveExpeditions() { return getInt(MAX_ACTIVE_EXPEDITIONS, 12); }
    public static double ruinDecayMultiplier() { return getDouble(RUIN_DECAY_MULTIPLIER, 1.0); }
    public static int roadUpgradeThreshold() { return getInt(ROAD_UPGRADE_THRESHOLD, 8); }
    public static int chronicleMaxRawEntries() { return getInt(CHRONICLE_MAX_RAW_ENTRIES, 1024); }
}
