package dev.arandu.tribes.simlab;

import dev.arandu.tribes.living.SettlementEnums;
import dev.arandu.tribes.living.SettlementRecord;
import dev.arandu.tribes.living.SettlementStructureRegistry;
import net.minecraft.core.BlockPos;

import java.util.List;
import java.util.Random;

/**
 * Parameterized multi-scenario world initializers for the Headless Simulation Lab.
 * Covers all Sec 32, 81, and 106 scenarios reproducibly from seed.
 */
public final class SimulationScenarioCatalog {
    public static final List<String> CULTURES = List.of(
        "guarani", "haudenosaunee", "hausa", "maya", "nordic", "pirates"
    );

    public record ScenarioConfig(
        String scenarioId,
        long seed,
        int days,
        int settlementCount,
        SimWorldSpi.OptionalModProfile optionalMods,
        boolean scarcityBias,
        boolean hostileFrontier,
        boolean maritimeWorld,
        boolean crisisCollapseMode,
        boolean riverBridgeScenario
    ) {}

    private SimulationScenarioCatalog() {}

    public static ScenarioConfig resolve(
        String scenarioId,
        long seed,
        int daysOverride,
        int settlementsOverride,
        SimWorldSpi.OptionalModProfile modsOverride
    ) {
        String id = scenarioId == null || scenarioId.isBlank() ? "peaceful_growth" : scenarioId.trim().toLowerCase();
        int defaultDays = switch (id) {
            case "long_term_civilization" -> 1000;
            case "collapse_and_recovery", "mass_migration" -> 365;
            default -> 100;
        };
        int defaultSettlements = switch (id) {
            case "long_term_civilization" -> 25;
            case "river_bridge_caravan" -> 4;
            default -> 6;
        };
        int days = daysOverride > 0 ? daysOverride : defaultDays;
        int count = settlementsOverride > 0 ? settlementsOverride : defaultSettlements;
        SimWorldSpi.OptionalModProfile mods = modsOverride != null ? modsOverride : switch (id) {
            case "optional_dependencies" -> SimWorldSpi.OptionalModProfile.none();
            default -> SimWorldSpi.OptionalModProfile.full();
        };
        return new ScenarioConfig(
            id, seed, days, count, mods,
            "resource_scarcity".equals(id) || "collapse_and_recovery".equals(id),
            "hostile_frontier".equals(id) || "collapse_and_recovery".equals(id),
            "maritime_world".equals(id),
            "collapse_and_recovery".equals(id) || "mass_migration".equals(id),
            "river_bridge_caravan".equals(id)
        );
    }

    public static SimWorldSpi.HeadlessWorld bootstrapWorld(ScenarioConfig cfg) {
        SimWorldSpi.HeadlessWorld world = new SimWorldSpi.HeadlessWorld(
            cfg.seed(), "minecraft:overworld", cfg.maritimeWorld(), cfg.riverBridgeScenario()
        );
        Random rng = new Random(cfg.seed());

        for (int i = 0; i < cfg.settlementCount(); i++) {
            String culture = CULTURES.get(i % CULTURES.size());
            String sid = cfg.scenarioId() + "_" + culture + "_" + i;
            BlockPos center;
            if (cfg.riverBridgeScenario()) {
                // Place opposing east & west bank settlements across x = [-14, +14] river
                int side = (i % 2 == 0) ? -1 : 1;
                center = new BlockPos(side * (96 + (i / 2) * 80), 66, (i / 2) * 140);
            } else {
                double angle = (2.0 * Math.PI * i) / Math.max(1, cfg.settlementCount());
                int radius = 220 + (i / 6) * 240 + rng.nextInt(90);
                int cx = (int) Math.round(Math.cos(angle) * radius);
                int cz = (int) Math.round(Math.sin(angle) * radius);
                center = new BlockPos(cx, Math.max(64, world.surfaceHeight(cx, cz)), cz);
            }

            int pop = cfg.scarcityBias() ? 6 + rng.nextInt(4) : 10 + rng.nextInt(8);
            SettlementRecord s = new SettlementRecord(
                sid, world.dimensionId(), culture, culture,
                i % 3 == 0 ? "commercial_hub" : "balanced_village",
                0L, center, 56, pop, cfg.seed() + i * 31L
            );
            s.hasWaterAccess = cfg.maritimeWorld() || cfg.riverBridgeScenario() || world.isWaterAt(center.getX() + 48, center.getZ());
            s.coastal = cfg.maritimeWorld() && i % 2 == 0;
            s.knownGuardsCount = Math.max(1, pop / 4);
            s.foodDaysEstimate = cfg.scarcityBias() ? 2 : 7;
            s.cropsCount = cfg.scarcityBias() ? 3 : 10;

            // Populate initial structures matching realistic generated villages
            s.structures.put(new SettlementStructureRegistry.StructureRecord(
                "hall_" + i, "tribesofmca:" + culture + "_hall", center.offset(-4, 0, -4),
                new BlockPos(9, 7, 9), 0, 0, "civic", culture, 1,
                SettlementStructureRegistry.StructureCategory.CIVIC, 6, 32, true
            ));
            s.structures.put(new SettlementStructureRegistry.StructureRecord(
                "house_a_" + i, "tribesofmca:" + culture + "_house", center.offset(12, 0, 6),
                new BlockPos(7, 6, 7), 0, 0, "residential", culture, 1,
                SettlementStructureRegistry.StructureCategory.RESIDENTIAL, 6, 12, true
            ));
            s.structures.put(new SettlementStructureRegistry.StructureRecord(
                "wh_" + i, "tribesofmca:" + culture + "_warehouse", center.offset(-14, 0, 8),
                new BlockPos(7, 6, 7), 0, 0, "storage", culture, 1,
                SettlementStructureRegistry.StructureCategory.STORAGE, 0, 96, true
            ));

            // Realistic initial stock (using string IDs — zero vanilla Item registry init!)
            int mult = cfg.scarcityBias() ? 1 : 3;
            s.mirroredPhysicalStock.put("minecraft:oak_planks", 32 * mult);
            s.mirroredPhysicalStock.put("minecraft:oak_log", 16 * mult);
            s.mirroredPhysicalStock.put("minecraft:cobblestone", 28 * mult);
            s.mirroredPhysicalStock.put("minecraft:bread", 18 * mult);
            s.mirroredPhysicalStock.put("minecraft:emerald", (i % 2 == 0 ? 12 : 4) * mult);
            if ("guarani".equals(culture) || "maya".equals(culture)) {
                s.mirroredPhysicalStock.put("minecraft:bamboo", 24 * mult);
            }
            if ("hausa".equals(culture)) {
                s.mirroredPhysicalStock.put("minecraft:sandstone", 28 * mult);
            }
            if (cfg.hostileFrontier()) {
                s.alertState = SettlementEnums.AlertState.ALERT;
                s.securityIndex = 0.42;
            }
            if (cfg.crisisCollapseMode() && i == cfg.settlementCount() - 1) {
                s.foodDaysEstimate = 0;
                s.decayScore = 45.0;
                s.alertState = SettlementEnums.AlertState.UNDER_ATTACK;
            }
            world.put(s);
        }
        return world;
    }
}
