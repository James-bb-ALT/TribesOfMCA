package dev.arandu.tribes.naval;

import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.config.ModConfig;
import org.jetbrains.annotations.Nullable;

/**
 * Granular feature & compatibility toggles for Living Ships, Mobile Settlements & Emergent Adventures.
 * Zero Small Ships imports: safely loaded regardless of whether Small Ships or Cultural Ships is present.
 */
public final class LivingShipsConfig {
    public record Snapshot(
        boolean enableNavalIntegration,
        boolean enableAutonomousVessels,
        boolean enableEmergentAdventures,
        boolean enableMobileSettlements,
        boolean enableShipboardModules,
        boolean enableShipCannons,
        boolean enablePortCannons,
        boolean enableExplorationDiscovery,
        boolean enablePirateShipboardProgression,
        boolean enableShipboardDeckWalking
    ) {
        public static Snapshot defaults() {
            return new Snapshot(true, true, true, true, true, true, true, true, true, true);
        }
    }

    public static final ForgeConfigSpec COMMON_SPEC;
    private static final ForgeConfigSpec.BooleanValue ENABLE_NAVAL_INTEGRATION;
    private static final ForgeConfigSpec.BooleanValue ENABLE_AUTONOMOUS_VESSELS;
    private static final ForgeConfigSpec.BooleanValue ENABLE_EMERGENT_ADVENTURES;
    private static final ForgeConfigSpec.BooleanValue ENABLE_MOBILE_SETTLEMENTS;
    private static final ForgeConfigSpec.BooleanValue ENABLE_SHIPBOARD_MODULES;
    private static final ForgeConfigSpec.BooleanValue ENABLE_SHIP_CANNONS;
    private static final ForgeConfigSpec.BooleanValue ENABLE_PORT_CANNONS;
    private static final ForgeConfigSpec.BooleanValue ENABLE_EXPLORATION_DISCOVERY;
    private static final ForgeConfigSpec.BooleanValue ENABLE_PIRATE_PROGRESSION;
    private static final ForgeConfigSpec.BooleanValue ENABLE_DECK_WALKING;

    private static volatile @Nullable Snapshot runtimeOverride;

    static {
        ForgeConfigSpec.Builder b = new ForgeConfigSpec.Builder();
        b.comment("Living Ships, Mobile Settlements & Emergent Adventures settings (Small Ships remains 100% optional).");
        b.push("naval");
        ENABLE_NAVAL_INTEGRATION = b.comment("Master toggle for integrating Tribes with Small Ships / Cultural Ships when loaded.")
            .define("enableNavalIntegration", true);
        ENABLE_AUTONOMOUS_VESSELS = b.comment("Enable autonomous NPC expeditions, fishing voyages, and trade/escort routes.")
            .define("enableAutonomousVessels", true);
        ENABLE_EMERGENT_ADVENTURES = b.comment("Enable player-joinable emergent adventures derived from active expeditions and village talks.")
            .define("enableEmergentAdventures", true);
        ENABLE_MOBILE_SETTLEMENTS = b.comment("Enable large vessels (pirates, longships, ocean merchants) as persistent floating communities.")
            .define("enableMobileSettlements", true);
        ENABLE_SHIPBOARD_MODULES = b.comment("Enable installable functional storage, crafting, furnace, smoker, hammock, and repair modules aboard ships.")
            .define("enableShipboardModules", true);
        ENABLE_SHIP_CANNONS = b.comment("Enable functional Small Ships cannon slots & armed ship variants.")
            .define("enableShipCannons", true);
        ENABLE_PORT_CANNONS = b.comment("Enable functional Small Ships GroundCannonEntity batteries inside pirate coastal ports.")
            .define("enablePortCannons", true);
        ENABLE_EXPLORATION_DISCOVERY = b.comment("Enable real fog-of-war sea exploration reporting back to settlement knowledge and rumors.")
            .define("enableExplorationDiscovery", true);
        ENABLE_PIRATE_PROGRESSION = b.comment("Enable pirate shipboard reputation ladder, recruitment, and captaincy progression.")
            .define("enablePirateShipboardProgression", true);
        ENABLE_DECK_WALKING = b.comment("Enable validated Level B/C local shipboard deck walking for crew on large vessels.")
            .define("enableShipboardDeckWalking", true);
        b.pop();
        COMMON_SPEC = b.build();
    }

    private LivingShipsConfig() {}

    public static void register() {
        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, COMMON_SPEC, "tribesofmca-living-ships.toml");
    }

    public static void setRuntimeOverride(@Nullable Snapshot override) {
        runtimeOverride = override;
    }

    public static Snapshot snapshot() {
        Snapshot ov = runtimeOverride;
        if (ov != null) {
            return ov;
        }
        try {
            if (COMMON_SPEC.isLoaded()) {
                return new Snapshot(
                    ENABLE_NAVAL_INTEGRATION.get(),
                    ENABLE_AUTONOMOUS_VESSELS.get(),
                    ENABLE_EMERGENT_ADVENTURES.get(),
                    ENABLE_MOBILE_SETTLEMENTS.get(),
                    ENABLE_SHIPBOARD_MODULES.get(),
                    ENABLE_SHIP_CANNONS.get(),
                    ENABLE_PORT_CANNONS.get(),
                    ENABLE_EXPLORATION_DISCOVERY.get(),
                    ENABLE_PIRATE_PROGRESSION.get(),
                    ENABLE_DECK_WALKING.get()
                );
            }
        } catch (Throwable ignored) {
        }
        return Snapshot.defaults();
    }
}
