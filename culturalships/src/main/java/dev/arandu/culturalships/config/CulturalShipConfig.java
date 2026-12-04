package dev.arandu.culturalships.config;

import com.talhanation.smallships.config.SmallShipsConfig;
import com.talhanation.smallships.world.entity.ship.Ship;
import dev.arandu.culturalships.registry.CulturalShipCatalog;
import dev.arandu.culturalships.registry.CulturalShipDefinition;
import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.config.ModConfig;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Server configuration for every custom vessel built using Small Ships' native ShipAttributes definition helpers.
 */
public final class CulturalShipConfig {
    public static final ForgeConfigSpec SERVER_SPEC;

    private static final Map<String, SmallShipsConfig.ShipAttributes> ATTRIBUTES = new LinkedHashMap<>();
    private static final Map<String, ForgeConfigSpec.ConfigValue<Integer>> CONTAINER_SIZES = new LinkedHashMap<>();
    private static final Map<String, ForgeConfigSpec.EnumValue<Ship.BiomeModifierType>> BIOME_MODIFIERS = new LinkedHashMap<>();

    static {
        ForgeConfigSpec.Builder builder = new ForgeConfigSpec.Builder();
        builder.comment("Cultural Ships vessel attributes, storage capacity, and biome speed preferences.");
        for (CulturalShipDefinition def : CulturalShipCatalog.custom()) {
            builder.push(def.id());
            SmallShipsConfig.ShipAttributes attrs = SmallShipsConfig.defineAttributes(
                builder,
                def.configPrefix(),
                def.maxHealth(),
                def.maxSpeedKmh(),
                def.maxReverseSpeed(),
                def.maxTurnSpeed(),
                def.acceleration(),
                def.turnAcceleration()
            );
            ATTRIBUTES.put(def.id(), attrs);

            CONTAINER_SIZES.put(
                def.id(),
                builder.comment("Container slots (must be divisible by 9 and positive).")
                    .define("containerSize", def.containerSize(), v -> v instanceof Integer i && i > 0 && i % 9 == 0)
            );
            BIOME_MODIFIERS.put(
                def.id(),
                builder.comment("Biome speed preference: NONE, COLD, NEUTRAL, or WARM.")
                    .defineEnum("biomeModifierType", def.biomeModifierType())
            );
            builder.pop();
        }
        SERVER_SPEC = builder.build();
    }

    private CulturalShipConfig() {
    }

    public static void register() {
        ModLoadingContext.get().registerConfig(ModConfig.Type.SERVER, SERVER_SPEC);
    }

    public static SmallShipsConfig.ShipAttributes getShipAttributes(String shipId) {
        return ATTRIBUTES.get(shipId);
    }

    public static int getContainerSize(String shipId) {
        if (SERVER_SPEC.isLoaded()) {
            ForgeConfigSpec.ConfigValue<Integer> entry = CONTAINER_SIZES.get(shipId);
            if (entry != null) {
                return entry.get();
            }
        }
        return CulturalShipCatalog.requireCustom(shipId).containerSize();
    }

    public static Ship.BiomeModifierType getBiomeModifier(String shipId) {
        if (SERVER_SPEC.isLoaded()) {
            ForgeConfigSpec.EnumValue<Ship.BiomeModifierType> entry = BIOME_MODIFIERS.get(shipId);
            if (entry != null) {
                return entry.get();
            }
        }
        return CulturalShipCatalog.requireCustom(shipId).biomeModifierType();
    }
}
