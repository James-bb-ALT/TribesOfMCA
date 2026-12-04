package dev.arandu.culturalships.registry;

import com.talhanation.smallships.world.entity.ship.Ship;
import com.talhanation.smallships.world.entity.ship.abilities.Cannonable;
import com.talhanation.smallships.world.entity.ship.hitbox.ShipPartEntity;
import com.talhanation.smallships.world.entity.ship.seat.ShipSeat;
import dev.arandu.culturalships.registry.CulturalShipDefinition.RecipeIngredientSpec;
import dev.arandu.culturalships.registry.CulturalShipDefinition.VillageAllocation;
import net.minecraft.resources.ResourceLocation;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Complete 26-vessel catalog across all 6 civilizations (23 original + 3 associated Small Ships hulls).
 */
public final class CulturalShipCatalog {
    public static final String MOD_ID = "culturalships";

    private static final Map<String, CulturalShipDefinition> ALL = new LinkedHashMap<>();
    private static final Map<String, CulturalShipDefinition> CUSTOM = new LinkedHashMap<>();

    static {
        // =========================================================================
        // 1. GUARANI — Monoxylous dugout canoes (Igaras), pure oar propulsion
        // =========================================================================
        register(custom(
            "guarani_igara_small", Civilization.GUARANI, "Igara Pequena", "canoe_small",
            HullProfileType.DUGOUT, PropulsionKind.OAR, 1.35F, 1.25F, 3.0, 1.15,
            9, 75.0F, 22.0F, 0.14F, 6.5F, 0.018F, 1.15F, 0.92F, 2.94F,
            1.0F, 1.0F, 1.0F, Ship.BiomeModifierType.WARM, false, (byte) 0, 0.0, 0.0F,
            600, List.of(
                RecipeIngredientSpec.ofTag("minecraft:planks", 16),
                RecipeIngredientSpec.ofItem("minecraft:wooden_shovel", 2)
            ),
            hullSpine(-0.85F, 0.85F, 1.15F, 0.9F, 0.0F),
            canoeSeats(2, 0.48F, -0.20F, 0.0F),
            List.of(),
            new VillageAllocation(0, 0, 1, 6, 1, 4)
        ));

        register(custom(
            "guarani_igara_medium", Civilization.GUARANI, "Igara Media", "canoe_medium",
            HullProfileType.DUGOUT, PropulsionKind.OAR, 1.6F, 1.25F, 4.6, 1.35,
            18, 115.0F, 25.0F, 0.14F, 5.8F, 0.016F, 1.0F, 0.94F, 2.96F,
            1.0F, 1.0F, 1.0F, Ship.BiomeModifierType.WARM, false, (byte) 0, 0.0, 0.0F,
            900, List.of(
                RecipeIngredientSpec.ofTag("minecraft:planks", 28),
                RecipeIngredientSpec.ofItem("minecraft:wooden_shovel", 4),
                RecipeIngredientSpec.ofItem("minecraft:chest", 1)
            ),
            hullSpine(-1.35F, 1.35F, 1.35F, 0.95F, 0.0F),
            canoeSeats(4, 0.78F, -0.24F, 0.0F),
            List.of(),
            new VillageAllocation(0, 0, 1, 6, 1, 4)
        ));

        register(custom(
            "guarani_igara_large", Civilization.GUARANI, "Igara Grande", "canoe_collective",
            HullProfileType.DUGOUT, PropulsionKind.OAR, 1.9F, 1.25F, 6.8, 1.60,
            36, 175.0F, 27.0F, 0.13F, 5.2F, 0.015F, 0.92F, 0.95F, 3.00F,
            1.0F, 1.0F, 1.0F, Ship.BiomeModifierType.WARM, false, (byte) 0, 0.0, 0.0F,
            1400, List.of(
                RecipeIngredientSpec.ofTag("minecraft:planks", 48),
                RecipeIngredientSpec.ofItem("minecraft:wooden_shovel", 6),
                RecipeIngredientSpec.ofItem("minecraft:chest", 2)
            ),
            hullSpine(-2.2F, 2.2F, 1.6F, 1.05F, -0.15F),
            canoeSeats(8, 0.68F, -0.18F, 0.34F),
            List.of(),
            new VillageAllocation(0, 0, 1, 6, 1, 4)
        ));

        // =========================================================================
        // 2. HAUDENOSAUNEE — Stitched birch-bark river canoes (sleek & fast)
        // =========================================================================
        register(custom(
            "haudenosaunee_bark_canoe_small", Civilization.HAUDENOSAUNEE, "Canoa de Casca Pequena", "canoe_small",
            HullProfileType.BARK_CANOE, PropulsionKind.OAR, 1.3F, 1.25F, 3.1, 1.05,
            9, 70.0F, 24.0F, 0.15F, 6.8F, 0.020F, 1.20F, 0.95F, 2.94F,
            1.0F, 1.0F, 1.0F, Ship.BiomeModifierType.NONE, false, (byte) 0, 0.0, 0.0F,
            600, List.of(
                RecipeIngredientSpec.ofTag("minecraft:planks", 12),
                RecipeIngredientSpec.ofItem("minecraft:string", 8),
                RecipeIngredientSpec.ofItem("minecraft:wooden_shovel", 2)
            ),
            hullSpine(-0.9F, 0.9F, 1.05F, 0.95F, 0.0F),
            canoeSeats(2, 0.48F, -0.20F, 0.0F),
            List.of(),
            new VillageAllocation(0, 0, 1, 5, 1, 4)
        ));

        register(custom(
            "haudenosaunee_travel_canoe", Civilization.HAUDENOSAUNEE, "Canoa de Viagem", "canoe_travel",
            HullProfileType.BARK_CANOE, PropulsionKind.OAR, 1.5F, 1.25F, 4.8, 1.25,
            27, 110.0F, 27.0F, 0.15F, 6.1F, 0.018F, 1.08F, 0.96F, 2.96F,
            1.0F, 1.0F, 1.0F, Ship.BiomeModifierType.NONE, false, (byte) 0, 0.0, 0.0F,
            950, List.of(
                RecipeIngredientSpec.ofTag("minecraft:planks", 24),
                RecipeIngredientSpec.ofItem("minecraft:string", 14),
                RecipeIngredientSpec.ofItem("minecraft:wooden_shovel", 4),
                RecipeIngredientSpec.ofItem("minecraft:chest", 1)
            ),
            hullSpine(-1.45F, 1.45F, 1.25F, 1.0F, 0.0F),
            canoeSeats(4, 0.80F, -0.24F, 0.0F),
            List.of(),
            new VillageAllocation(0, 0, 1, 5, 1, 4)
        ));

        register(custom(
            "haudenosaunee_collective_canoe", Civilization.HAUDENOSAUNEE, "Canoa Coletiva", "canoe_collective",
            HullProfileType.BARK_CANOE, PropulsionKind.OAR, 1.75F, 1.25F, 7.0, 1.50,
            54, 165.0F, 29.0F, 0.14F, 5.5F, 0.017F, 0.95F, 0.98F, 3.00F,
            1.0F, 1.0F, 1.0F, Ship.BiomeModifierType.NONE, false, (byte) 0, 0.0, 0.0F,
            1450, List.of(
                RecipeIngredientSpec.ofTag("minecraft:planks", 40),
                RecipeIngredientSpec.ofItem("minecraft:string", 20),
                RecipeIngredientSpec.ofItem("minecraft:wooden_shovel", 6),
                RecipeIngredientSpec.ofItem("minecraft:chest", 2)
            ),
            hullSpine(-2.3F, 2.3F, 1.5F, 1.05F, -0.15F),
            canoeSeats(8, 0.72F, -0.18F, 0.30F),
            List.of(),
            new VillageAllocation(0, 0, 1, 5, 1, 4)
        ));

        // =========================================================================
        // 3. HAUSA — Broad flat-bottom river skiffs, ferries, and trade barges
        // =========================================================================
        register(custom(
            "hausa_kwale_kwale", Civilization.HAUSA, "Kwale-Kwale", "river_skiff",
            HullProfileType.RIVER_PIROGUE, PropulsionKind.OAR, 1.55F, 1.25F, 3.8, 1.30,
            18, 95.0F, 21.0F, 0.13F, 5.9F, 0.015F, 1.0F, 0.88F, 2.96F,
            1.0F, 1.0F, 1.0F, Ship.BiomeModifierType.WARM, false, (byte) 0, 0.0, 0.0F,
            750, List.of(
                RecipeIngredientSpec.ofTag("minecraft:planks", 22),
                RecipeIngredientSpec.ofItem("minecraft:wooden_shovel", 2),
                RecipeIngredientSpec.ofItem("minecraft:chest", 1)
            ),
            hullSpine(-1.1F, 1.1F, 1.3F, 1.0F, 0.0F),
            canoeSeats(2, 0.85F, -0.24F, 0.0F),
            List.of(),
            new VillageAllocation(0, 0, 1, 5, 0, 3)
        ));

        register(custom(
            "hausa_abara", Civilization.HAUSA, "Abara", "river_transport",
            HullProfileType.RIVER_PIROGUE, PropulsionKind.OAR, 2.15F, 1.25F, 5.8, 1.95,
            54, 175.0F, 20.0F, 0.12F, 4.8F, 0.013F, 0.88F, 0.88F, 3.02F,
            1.0F, 1.0F, 1.0F, Ship.BiomeModifierType.WARM, false, (byte) 0, 0.0, 0.0F,
            1350, List.of(
                RecipeIngredientSpec.ofTag("minecraft:planks", 52),
                RecipeIngredientSpec.ofItem("minecraft:wooden_shovel", 4),
                RecipeIngredientSpec.ofItem("minecraft:chest", 2)
            ),
            hullSpine(-1.8F, 1.8F, 1.95F, 1.15F, -0.15F),
            canoeSeats(5, 0.78F, -0.16F, 0.42F),
            List.of(),
            new VillageAllocation(0, 0, 1, 5, 0, 3)
        ));

        register(custom(
            "hausa_river_merchant", Civilization.HAUSA, "Barco Mercante Hauca", "river_merchant",
            HullProfileType.RIVER_PIROGUE, PropulsionKind.OAR, 3.15F, 1.25F, 8.6, 2.75,
            108, 280.0F, 19.0F, 0.10F, 3.9F, 0.011F, 0.72F, 0.85F, 3.10F,
            1.0F, 1.0F, 1.0F, Ship.BiomeModifierType.WARM, false, (byte) 0, 0.0, 0.0F,
            2100, List.of(
                RecipeIngredientSpec.ofTag("minecraft:planks", 96),
                RecipeIngredientSpec.ofItem("minecraft:white_wool", 12),
                RecipeIngredientSpec.ofItem("minecraft:string", 8),
                RecipeIngredientSpec.ofItem("minecraft:chest", 4)
            ),
            hullSpine(-2.8F, 2.8F, 3.00F, 1.35F, -0.25F),
            canoeSeats(10, 0.75F, -0.04F, 0.65F),
            List.of(),
            new VillageAllocation(0, 0, 1, 5, 0, 3)
        ));

        // =========================================================================
        // 4. MAYA — Carved stepped canoes from small fishing skiff to covered flagship
        // =========================================================================
        register(custom(
            "maya_fishing_canoe", Civilization.MAYA, "Canoa de Pesca Maia", "canoe_small",
            HullProfileType.MAYA_CANOE, PropulsionKind.OAR, 1.35F, 1.25F, 3.2, 1.15,
            9, 80.0F, 22.0F, 0.14F, 6.2F, 0.017F, 1.12F, 0.90F, 2.94F,
            1.0F, 1.0F, 1.0F, Ship.BiomeModifierType.WARM, false, (byte) 0, 0.0, 0.0F,
            650, List.of(
                RecipeIngredientSpec.ofTag("minecraft:planks", 18),
                RecipeIngredientSpec.ofItem("minecraft:wooden_shovel", 2)
            ),
            hullSpine(-0.9F, 0.9F, 1.15F, 0.95F, 0.0F),
            canoeSeats(2, 0.50F, -0.20F, 0.0F),
            List.of(),
            new VillageAllocation(0, 0, 1, 6, 2, 10)
        ));

        register(custom(
            "maya_transport_canoe", Civilization.MAYA, "Canoa de Transporte Maia", "canoe_transport",
            HullProfileType.MAYA_CANOE, PropulsionKind.OAR, 1.8F, 1.25F, 5.3, 1.55,
            36, 145.0F, 24.0F, 0.13F, 5.2F, 0.015F, 0.94F, 0.90F, 2.98F,
            1.0F, 1.0F, 1.0F, Ship.BiomeModifierType.WARM, false, (byte) 0, 0.0, 0.0F,
            1150, List.of(
                RecipeIngredientSpec.ofTag("minecraft:planks", 38),
                RecipeIngredientSpec.ofItem("minecraft:wooden_shovel", 4),
                RecipeIngredientSpec.ofItem("minecraft:chest", 2)
            ),
            hullSpine(-1.65F, 1.65F, 1.55F, 1.10F, -0.15F),
            canoeSeats(5, 0.72F, -0.21F, 0.32F),
            List.of(),
            new VillageAllocation(0, 0, 1, 6, 2, 10)
        ));

        register(custom(
            "maya_merchant_canoe", Civilization.MAYA, "Canoa Mercante Maia", "canoe_merchant",
            HullProfileType.MAYA_CANOE, PropulsionKind.OAR, 2.45F, 1.25F, 7.8, 2.35,
            108, 240.0F, 22.0F, 0.11F, 4.3F, 0.012F, 0.78F, 0.88F, 3.04F,
            1.0F, 1.0F, 1.0F, Ship.BiomeModifierType.WARM, false, (byte) 0, 0.0, 0.0F,
            1950, List.of(
                RecipeIngredientSpec.ofTag("minecraft:planks", 78),
                RecipeIngredientSpec.ofItem("minecraft:wooden_shovel", 6),
                RecipeIngredientSpec.ofItem("minecraft:chest", 4)
            ),
            hullSpine(-2.55F, 2.55F, 2.35F, 1.25F, -0.25F),
            canoeSeats(10, 0.74F, -0.12F, 0.56F),
            List.of(),
            new VillageAllocation(0, 0, 1, 6, 2, 10)
        ));

        register(custom(
            "maya_covered_merchant_canoe", Civilization.MAYA, "Grande Canoa Coberta Maia", "canoe_covered_merchant",
            HullProfileType.MAYA_CANOE, PropulsionKind.OAR, 3.0F, 1.25F, 10.2, 2.90,
            162, 340.0F, 21.0F, 0.10F, 3.6F, 0.010F, 0.68F, 0.85F, 3.12F,
            1.0F, 1.0F, 1.0F, Ship.BiomeModifierType.WARM, false, (byte) 0, 0.0, 0.0F,
            2800, List.of(
                RecipeIngredientSpec.ofTag("minecraft:planks", 124),
                RecipeIngredientSpec.ofItem("minecraft:hay_block", 12),
                RecipeIngredientSpec.ofItem("minecraft:string", 12),
                RecipeIngredientSpec.ofItem("minecraft:chest", 6)
            ),
            hullSpine(-3.4F, 3.4F, 3.15F, 1.45F, -0.35F),
            canoeSeats(16, 0.65F, 0.01F, 0.72F),
            List.of(),
            new VillageAllocation(0, 0, 1, 6, 2, 10)
        ));

        // =========================================================================
        // 5. NORDIC — Clinker boats, trading knarr, nimble warships, + Drakkar link
        // =========================================================================
        register(custom(
            "nordic_fishing_boat", Civilization.NORDIC, "Barco de Pesca Nordico", "fishing_boat",
            HullProfileType.CLINKER, PropulsionKind.OAR, 1.75F, 1.25F, 4.3, 1.65,
            27, 130.0F, 23.0F, 0.13F, 5.6F, 0.016F, 0.96F, 0.90F, 3.04F,
            1.0F, 1.0F, 1.0F, Ship.BiomeModifierType.COLD, false, (byte) 0, 0.0, 0.0F,
            950, List.of(
                RecipeIngredientSpec.ofTag("minecraft:planks", 36),
                RecipeIngredientSpec.ofItem("minecraft:iron_nugget", 10),
                RecipeIngredientSpec.ofItem("minecraft:wooden_shovel", 4)
            ),
            hullSpine(-1.3F, 1.3F, 1.65F, 1.15F, -0.15F),
            canoeSeats(3, 0.72F, -0.14F, 0.35F),
            List.of(),
            new VillageAllocation(0, 0, 1, 5, 3, 12)
        ));

        register(custom(
            "nordic_karvi", Civilization.NORDIC, "Karvi", "coastal_raider",
            HullProfileType.CLINKER, PropulsionKind.OAR_AND_SAIL, 2.70F, 1.25F, 6.4, 2.15,
            54, 185.0F, 28.0F, 0.12F, 5.2F, 0.012F, 0.85F, 0.75F, 3.14F,
            0.35F, 1.1F, 1.4F, Ship.BiomeModifierType.COLD, false, (byte) 0, 0.0, 0.0F,
            1800, List.of(
                RecipeIngredientSpec.ofTag("minecraft:planks", 68),
                RecipeIngredientSpec.ofItem("minecraft:white_wool", 16),
                RecipeIngredientSpec.ofItem("minecraft:string", 12),
                RecipeIngredientSpec.ofItem("minecraft:iron_nugget", 16)
            ),
            withSingleMast(hullSpine(-2.0F, 2.0F, 2.1F, 1.45F, -0.35F), 0.15F, 6.8F),
            sailingCrewSeats(6, -1.75F, 1.55F, 0.13F, 0.45F),
            List.of(),
            new VillageAllocation(0, 0, 1, 5, 3, 12)
        ));

        register(custom(
            "nordic_knarr", Civilization.NORDIC, "Knarr", "nordic_merchant",
            HullProfileType.CLINKER, PropulsionKind.SAIL, 3.55F, 1.25F, 8.2, 3.60,
            162, 380.0F, 25.0F, 0.10F, 3.8F, 0.009F, 0.70F, 0.0F, 3.28F,
            0.25F, 1.0F, 1.5F, Ship.BiomeModifierType.COLD, false, (byte) 0, 0.0, 0.0F,
            3000, List.of(
                RecipeIngredientSpec.ofTag("minecraft:planks", 140),
                RecipeIngredientSpec.ofItem("minecraft:white_wool", 28),
                RecipeIngredientSpec.ofItem("minecraft:string", 18),
                RecipeIngredientSpec.ofItem("minecraft:iron_nugget", 32)
            ),
            withSingleMast(hullSpine(-3.00F, 3.00F, 3.45F, 1.95F, -0.65F), -0.15F, 8.8F),
            sailingCrewSeats(10, -2.35F, 2.70F, 0.83F, 0.90F),
            List.of(),
            new VillageAllocation(0, 0, 1, 5, 3, 12)
        ));

        register(custom(
            "nordic_snekkja", Civilization.NORDIC, "Snekkja", "fast_longship",
            HullProfileType.CLINKER, PropulsionKind.OAR_AND_SAIL, 2.35F, 1.25F, 9.8, 2.25,
            54, 210.0F, 33.0F, 0.12F, 5.1F, 0.013F, 0.82F, 0.82F, 3.18F,
            0.35F, 1.15F, 1.45F, Ship.BiomeModifierType.COLD, false, (byte) 0, 0.0, 0.0F,
            2350, List.of(
                RecipeIngredientSpec.ofTag("minecraft:planks", 92),
                RecipeIngredientSpec.ofItem("minecraft:white_wool", 24),
                RecipeIngredientSpec.ofItem("minecraft:string", 16),
                RecipeIngredientSpec.ofItem("minecraft:iron_nugget", 20)
            ),
            withSingleMast(hullSpine(-3.3F, 3.3F, 2.70F, 1.55F, -0.35F), 0.10F, 8.2F),
            sailingCrewSeats(14, -3.15F, 2.70F, 0.18F, 0.50F),
            List.of(),
            new VillageAllocation(0, 0, 1, 5, 3, 12)
        ));

        register(custom(
            "nordic_longship", Civilization.NORDIC, "Longship Nordico", "war_longship",
            HullProfileType.CLINKER, PropulsionKind.OAR_AND_SAIL, 2.6F, 1.25F, 11.5, 2.45,
            108, 260.0F, 34.0F, 0.12F, 4.7F, 0.012F, 0.78F, 0.85F, 3.22F,
            0.32F, 1.15F, 1.5F, Ship.BiomeModifierType.COLD, false, (byte) 0, 0.0, 0.0F,
            2900, List.of(
                RecipeIngredientSpec.ofTag("minecraft:planks", 120),
                RecipeIngredientSpec.ofItem("minecraft:white_wool", 32),
                RecipeIngredientSpec.ofItem("minecraft:string", 24),
                RecipeIngredientSpec.ofItem("minecraft:iron_nugget", 28)
            ),
            withSingleMast(hullSpine(-3.9F, 3.9F, 2.45F, 1.75F, -0.45F), 0.05F, 9.6F),
            sailingCrewSeats(20, -3.50F, 3.35F, 0.25F, 0.56F),
            List.of(),
            new VillageAllocation(0, 0, 1, 5, 3, 12)
        ));

        register(reused(
            "nordic_drakkar", Civilization.NORDIC, "Drakkar", "flagship_longship",
            new ResourceLocation("smallships", "drakkar"),
            HullProfileType.CLINKER, PropulsionKind.OAR_AND_SAIL,
            new VillageAllocation(0, 0, 1, 5, 3, 12)
        ));

        // =========================================================================
        // 6. PIRATE — Caribbean & Ocean fleet + Brigg & Galleon links
        // =========================================================================
        register(custom(
            "pirate_boat", Civilization.PIRATE, "Bote Pirata", "dinghy",
            HullProfileType.OCEAN_SHIP, PropulsionKind.OAR, 1.65F, 1.25F, 3.6, 1.45,
            18, 90.0F, 22.0F, 0.15F, 6.0F, 0.016F, 1.05F, 0.90F, 2.98F,
            1.0F, 1.0F, 1.0F, Ship.BiomeModifierType.NONE, false, (byte) 0, 0.0, 0.0F,
            700, List.of(
                RecipeIngredientSpec.ofTag("minecraft:planks", 24),
                RecipeIngredientSpec.ofItem("minecraft:wooden_shovel", 2)
            ),
            hullSpine(-1.05F, 1.05F, 1.45F, 1.05F, 0.0F),
            canoeSeats(3, 0.68F, -0.22F, 0.34F),
            List.of(),
            new VillageAllocation(0, 0, 1, 4, 3, 15)
        ));

        register(custom(
            "pirate_sloop", Civilization.PIRATE, "Sloop Pirata", "sloop",
            HullProfileType.OCEAN_SHIP, PropulsionKind.SAIL, 2.55F, 1.25F, 7.2, 2.45,
            54, 240.0F, 34.0F, 0.12F, 5.2F, 0.012F, 0.85F, 0.0F, 3.22F,
            0.30F, 1.25F, 1.50F, Ship.BiomeModifierType.WARM, false, (byte) 1, 3.0, -0.15F,
            2400, List.of(
                RecipeIngredientSpec.ofTag("minecraft:planks", 96),
                RecipeIngredientSpec.ofItem("minecraft:white_wool", 32),
                RecipeIngredientSpec.ofItem("minecraft:string", 18),
                RecipeIngredientSpec.ofItem("minecraft:iron_nugget", 24)
            ),
            withSingleMast(hullSpine(-2.2F, 2.2F, 2.45F, 1.75F, -0.45F), 0.10F, 9.8F),
            armedSeats(8, -2.0F, 1.7F, 0.67F, 0.98F, 0.72F, 1),
            broadsideCannons(1, 0.3F, 0.1F, 0.75F),
            new VillageAllocation(0, 0, 1, 4, 3, 15)
        ));

        register(custom(
            "pirate_schooner", Civilization.PIRATE, "Escuna Pirata", "schooner",
            HullProfileType.OCEAN_SHIP, PropulsionKind.SAIL, 3.15F, 1.25F, 9.2, 2.85,
            108, 360.0F, 33.0F, 0.11F, 4.4F, 0.011F, 0.78F, 0.0F, 3.26F,
            0.30F, 1.25F, 1.55F, Ship.BiomeModifierType.NONE, false, (byte) 2, 3.4, -0.08F,
            3400, List.of(
                RecipeIngredientSpec.ofTag("minecraft:planks", 168),
                RecipeIngredientSpec.ofItem("minecraft:white_wool", 48),
                RecipeIngredientSpec.ofItem("minecraft:string", 24),
                RecipeIngredientSpec.ofItem("minecraft:iron_ingot", 8)
            ),
            withTwoMasts(hullSpine(-3.0F, 3.0F, 3.15F, 2.05F, -0.65F), -1.3F, 1.5F, 10.6F, 10.0F),
            armedSeats(12, -2.7F, 2.3F, 0.76F, 1.11F, 0.85F, 2),
            broadsideCannons(2, 0.9F, 0.0F, 0.85F),
            new VillageAllocation(0, 0, 1, 4, 3, 15)
        ));

        register(custom(
            "pirate_brigantine", Civilization.PIRATE, "Bergantim Pirata", "brigantine",
            HullProfileType.OCEAN_SHIP, PropulsionKind.SAIL, 3.35F, 1.25F, 10.8, 3.40,
            162, 460.0F, 31.0F, 0.10F, 3.6F, 0.010F, 0.68F, 0.0F, 3.30F,
            0.25F, 1.20F, 1.50F, Ship.BiomeModifierType.NONE, false, (byte) 2, 3.6, -0.08F,
            4000, List.of(
                RecipeIngredientSpec.ofTag("minecraft:planks", 224),
                RecipeIngredientSpec.ofItem("minecraft:white_wool", 64),
                RecipeIngredientSpec.ofItem("minecraft:string", 28),
                RecipeIngredientSpec.ofItem("minecraft:iron_ingot", 12)
            ),
            withTwoMasts(hullSpine(-3.6F, 3.6F, 3.3F, 2.70F, -0.85F), -1.4F, 1.9F, 12.0F, 11.2F),
            armedSeats(16, -3.2F, 2.9F, 0.84F, 1.26F, 0.98F, 2),
            broadsideCannons(2, 1.2F, 0.08F, 0.95F),
            new VillageAllocation(0, 0, 1, 4, 3, 15)
        ));

        register(reused(
            "pirate_brigg", Civilization.PIRATE, "Brigue Pirata", "brig",
            new ResourceLocation("smallships", "brigg"),
            HullProfileType.OCEAN_SHIP, PropulsionKind.SAIL,
            new VillageAllocation(0, 0, 1, 4, 3, 15)
        ));

        register(custom(
            "pirate_frigate", Civilization.PIRATE, "Fragata Pirata", "frigate",
            HullProfileType.OCEAN_SHIP, PropulsionKind.SAIL, 3.9F, 1.25F, 13.2, 4.10,
            216, 620.0F, 29.0F, 0.09F, 2.4F, 0.008F, 0.56F, 0.0F, 3.42F,
            0.15F, 1.05F, 1.55F, Ship.BiomeModifierType.NONE, false, (byte) 4, 4.2, 0.0F,
            4900, List.of(
                RecipeIngredientSpec.ofTag("minecraft:planks", 312),
                RecipeIngredientSpec.ofItem("minecraft:white_wool", 104),
                RecipeIngredientSpec.ofItem("minecraft:string", 44),
                RecipeIngredientSpec.ofItem("minecraft:iron_ingot", 24)
            ),
            withThreeMasts(hullSpine(-4.5F, 4.5F, 4.0F, 3.1F, -1.1F), -3.3F, 0.0F, 3.3F, 10.6F, 14.0F, 11.8F),
            armedSeats(24, -4.1F, 3.6F, 1.07F, 1.63F, 1.20F, 4),
            broadsideCannons(4, 2.4F, 0.15F, 1.20F),
            new VillageAllocation(0, 0, 1, 4, 3, 15)
        ));

        register(reused(
            "pirate_galleon", Civilization.PIRATE, "Galeao Pirata", "galleon",
            new ResourceLocation("smallships", "galleon"),
            HullProfileType.OCEAN_SHIP, PropulsionKind.SAIL,
            new VillageAllocation(0, 0, 1, 4, 3, 15)
        ));
    }

    private CulturalShipCatalog() {
    }

    private static void register(CulturalShipDefinition def) {
        ALL.put(def.id(), def);
        if (def.isCustom()) {
            CUSTOM.put(def.id(), def);
        }
    }

    public static Collection<CulturalShipDefinition> all() {
        return Collections.unmodifiableCollection(ALL.values());
    }

    public static Collection<CulturalShipDefinition> custom() {
        return Collections.unmodifiableCollection(CUSTOM.values());
    }

    public static CulturalShipDefinition get(String id) {
        return ALL.get(id);
    }

    public static CulturalShipDefinition requireCustom(String id) {
        CulturalShipDefinition def = CUSTOM.get(id);
        if (def == null) {
            throw new IllegalArgumentException("Unknown custom cultural ship id: " + id);
        }
        return def;
    }

    public static List<CulturalShipDefinition> byCivilization(Civilization civ) {
        List<CulturalShipDefinition> out = new ArrayList<>();
        for (CulturalShipDefinition def : ALL.values()) {
            if (def.civilization() == civ) {
                out.add(def);
            }
        }
        return out;
    }

    private static CulturalShipDefinition custom(
        String id, Civilization civ, String displayName, String role,
        HullProfileType profile, PropulsionKind propulsion,
        float entityWidth, float entityHeight, double lenBlocks, double widBlocks,
        int containerSize, float health, float speedKmh, float revSpeed, float turnSpeed,
        float accel, float turnAccel, float oarFactor, float renderPoseHeight,
        float headWind, float sideWind, float tailWind, Ship.BiomeModifierType biomeMod,
        boolean bannerable, byte cannonsPerSide, double cannonAimY, float cannonHeightOffset,
        int buildTime, List<RecipeIngredientSpec> ingredients,
        List<ShipPartEntity.Definition> parts, List<ShipSeat> seats,
        List<Cannonable.CannonPosition> cannons, VillageAllocation allocation
    ) {
        return new CulturalShipDefinition(
            id, civ, displayName, role, OriginType.CUSTOM,
            new ResourceLocation(MOD_ID, id),
            profile, propulsion, entityWidth, entityHeight, lenBlocks, widBlocks,
            containerSize, health, speedKmh, revSpeed, turnSpeed, accel, turnAccel,
            oarFactor, renderPoseHeight, headWind, sideWind, tailWind, biomeMod,
            bannerable, cannonsPerSide, cannonAimY, cannonHeightOffset,
            buildTime, ingredients, parts, seats, cannons, allocation
        );
    }

    private static CulturalShipDefinition reused(
        String id, Civilization civ, String displayName, String role,
        ResourceLocation smallShipsTarget, HullProfileType profile, PropulsionKind propulsion,
        VillageAllocation allocation
    ) {
        return new CulturalShipDefinition(
            id, civ, displayName, role, OriginType.REUSED_SMALL_SHIPS,
            smallShipsTarget, profile, propulsion,
            0F, 0F, 0.0, 0.0, 0, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F,
            1F, 1F, 1F, Ship.BiomeModifierType.NONE, false, (byte) 0, 0.0, 0F,
            0, List.of(), List.of(), List.of(), List.of(), allocation
        );
    }

    private static List<ShipPartEntity.Definition> hullSpine(float vMin, float vMax, float width, float height, float keelY) {
        List<ShipPartEntity.Definition> list = new ArrayList<>();
        int segments = Math.max(2, Math.round((vMax - vMin) / Math.max(1.2F, width * 0.85F)) + 1);
        for (int i = 0; i < segments; i++) {
            float t = segments == 1 ? 0.5F : (float) i / (segments - 1);
            float v = vMin + (vMax - vMin) * t;
            float taper = 1.0F - 0.25F * Math.abs(t * 2.0F - 1.0F);
            list.add(ShipPartEntity.Definition.hull(v, keelY, 0.0F, Math.max(0.85F, width * taper), height));
        }
        return list;
    }

    private static List<ShipPartEntity.Definition> withSingleMast(List<ShipPartEntity.Definition> hull, float mastV, float mastHeight) {
        List<ShipPartEntity.Definition> list = new ArrayList<>(hull);
        list.add(ShipPartEntity.Definition.mast(mastV, 0.0F, 0.3F, mastHeight));
        return list;
    }

    private static List<ShipPartEntity.Definition> withTwoMasts(List<ShipPartEntity.Definition> hull, float sternMastV, float foreMastV, float sternH, float foreH) {
        List<ShipPartEntity.Definition> list = new ArrayList<>(hull);
        list.add(ShipPartEntity.Definition.mast(sternMastV, 0.0F, 0.3F, sternH));
        list.add(ShipPartEntity.Definition.mast(foreMastV, 0.0F, 0.3F, foreH));
        return list;
    }

    private static List<ShipPartEntity.Definition> withThreeMasts(List<ShipPartEntity.Definition> hull, float mizzenV, float mainV, float foreV, float mizzenH, float mainH, float foreH) {
        List<ShipPartEntity.Definition> list = new ArrayList<>(hull);
        list.add(ShipPartEntity.Definition.mast(mizzenV, 0.0F, 0.3F, mizzenH));
        list.add(ShipPartEntity.Definition.mast(mainV, 0.0F, 0.3F, mainH));
        list.add(ShipPartEntity.Definition.mast(foreV, 0.0F, 0.3F, foreH));
        return list;
    }

    private static List<ShipSeat> canoeSeats(int count, float spanHalfV, float seatY, float sideH) {
        List<ShipSeat> seats = new ArrayList<>();
        if (sideH <= 0.01F || count <= 4) {
            for (int i = 0; i < count; i++) {
                float t = count == 1 ? 0.5F : (float) i / (count - 1);
                float v = -spanHalfV + (spanHalfV * 2.0F) * t;
                seats.add(i == 0 ? ShipSeat.driver(0, v, seatY, 0.0F) : ShipSeat.passenger(i, v, seatY, 0.0F));
            }
        } else {
            seats.add(ShipSeat.driver(0, -spanHalfV * 1.1F, seatY, 0.0F));
            int remaining = count - 1;
            int rows = Math.max(1, (remaining + 1) / 2);
            int id = 1;
            for (int r = 0; r < rows && id < count; r++) {
                float t = (float) (r + 1) / (rows + 0.5F);
                float v = -spanHalfV + (spanHalfV * 2.0F) * t;
                seats.add(ShipSeat.passenger(id++, v, seatY, sideH));
                if (id < count) {
                    seats.add(ShipSeat.passenger(id++, v, seatY, -sideH));
                }
            }
        }
        return seats;
    }

    private static List<ShipSeat> sailingCrewSeats(int count, float vStern, float vBow, float seatY, float sideH) {
        List<ShipSeat> seats = new ArrayList<>();
        seats.add(ShipSeat.driver(0, vStern, seatY, 0.0F));
        int pairs = (count - 1) / 2;
        int id = 1;
        for (int p = 0; p < pairs && id < count; p++) {
            float t = (float) (p + 1) / (pairs + 1);
            float v = vStern + (vBow - vStern) * t;
            seats.add(ShipSeat.passenger(id++, v, seatY, sideH));
            if (id < count) {
                seats.add(ShipSeat.passenger(id++, v, seatY, -sideH));
            }
        }
        if (id < count) {
            seats.add(ShipSeat.passenger(id, vBow, seatY, 0.0F));
        }
        return seats;
    }

    private static List<ShipSeat> armedSeats(int count, float vStern, float vBow, float mainDeckY, float quarterDeckY, float sideH, int cannonsPerSide) {
        List<ShipSeat> seats = new ArrayList<>();
        seats.add(ShipSeat.driver(0, vStern, quarterDeckY, 0.0F));
        int id = 1;
        for (int c = 0; c < cannonsPerSide; c++) {
            float t = (float) (c + 1) / (cannonsPerSide + 1);
            float v = vStern + (vBow - vStern) * t;
            int portSlot = c * 2;
            int stbdSlot = c * 2 + 1;
            seats.add(ShipSeat.cannon(id++, v, mainDeckY, sideH, portSlot));
            seats.add(ShipSeat.cannon(id++, v, mainDeckY, -sideH, stbdSlot));
            if (id < count) {
                seats.add(ShipSeat.gunner(id++, v - 0.55F, mainDeckY, sideH * 0.72F, portSlot));
            }
            if (id < count) {
                seats.add(ShipSeat.gunner(id++, v - 0.55F, mainDeckY, -sideH * 0.72F, stbdSlot));
            }
        }
        int row = 0;
        while (id < count) {
            float t = (float) ((row / 2) + 1) / ((count / 2) + 2);
            float v = vStern + (vBow - vStern) * t;
            float h = (row % 2 == 0) ? 0.0F : ((row % 4 == 1) ? sideH * 0.5F : -sideH * 0.5F);
            seats.add(ShipSeat.passenger(id++, v, mainDeckY, h));
            row++;
        }
        return seats;
    }

    private static List<Cannonable.CannonPosition> broadsideCannons(int perSide, float spreadV, float y, float zOffset) {
        List<Cannonable.CannonPosition> positions = new ArrayList<>();
        for (int i = 0; i < perSide; i++) {
            float v = perSide == 1 ? 0.0F : (-spreadV + (spreadV * 2.0F) * ((float) i / (perSide - 1)));
            positions.add(new Cannonable.CannonPosition(v, y, zOffset, true));
            positions.add(new Cannonable.CannonPosition(v, y, zOffset, false));
        }
        return positions;
    }
}
