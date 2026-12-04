package dev.arandu.tribes.living;

import dev.arandu.tribes.living.CompatStructureRegistry.CompatEntry;
import dev.arandu.tribes.living.CompatStructureRegistry.FunctionalRole;
import dev.arandu.tribes.living.CompatStructureRegistry.PreferredZone;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.SplittableRandom;

/**
 * Variable, deterministic procedural composition planner for Cultural Compatibility Structures.
 * Evaluates optional mod presence, population &amp; development thresholds, biome/flower suitability,
 * economic demand, redundancy avoidance, semantic zoning, and emits Simulation Inspector reports.
 */
public final class CompatCompositionPlanner {
    @FunctionalInterface
    public interface ModAvailability {
        boolean isLoaded(String modId);
    }

    public record SettlementContext(
        String cultureId,
        long worldSeed,
        int centerX,
        int centerZ,
        int population,
        int developmentLevel,
        String archetype,
        boolean hasFlowers,
        boolean arableSoil,
        boolean vampirismThreat,
        boolean foodDemandHigh,
        boolean honeyDemandHigh,
        boolean hasBountyBoardAlready,
        boolean hasWaystoneAlready,
        boolean hasTotemAlready,
        int existingCookCount,
        int existingChefCount,
        int existingApiaryCount,
        int existingPlantationCount,
        int existingOrchardCount,
        int availableWorkforce
    ) {}

    public record InspectorRecord(
        String structureId,
        boolean modAvailable,
        boolean populationSatisfied,
        boolean developmentSatisfied,
        boolean suitableBiome,
        String productionDemand,
        int availableWorkforce,
        double candidateWeight,
        String terrainValidation,
        boolean accepted,
        String reason
    ) {
        public String format() {
            return "Structure: " + structureId + "\n\n"
                + "Mod available: " + modAvailable + "\n"
                + "Population requirement: " + (populationSatisfied ? "satisfied" : "insufficient") + "\n"
                + "Development requirement: " + (developmentSatisfied ? "satisfied" : "insufficient") + "\n"
                + "Suitable biome: " + suitableBiome + "\n"
                + "Production demand: " + productionDemand + "\n"
                + "Available workforce: " + availableWorkforce + "\n"
                + "Candidate weight: " + String.format(java.util.Locale.ROOT, "%.2f", candidateWeight) + "\n"
                + "Terrain validation: " + terrainValidation + "\n"
                + "Selection result: " + (accepted ? "accepted" : "rejected (" + reason + ")");
        }
    }

    public record SelectionPlan(
        List<CompatEntry> selected,
        Map<String, Integer> countsByRole,
        List<InspectorRecord> inspectorRecords,
        boolean suppressLegacyBountyKiosk
    ) {}

    private CompatCompositionPlanner() {}

    public static SelectionPlan plan(SettlementContext ctx, ModAvailability mods) {
        List<CompatEntry> candidates = CompatStructureRegistry.forCulture(ctx.cultureId());
        SplittableRandom rng = new SplittableRandom(
            ctx.worldSeed() ^ ((long) ctx.centerX() * 0x9E3779B97F4A7C15L) ^ ((long) ctx.centerZ() * 0xBF58476D1CE4E5B9L)
        );

        List<CompatEntry> selected = new ArrayList<>();
        Map<String, Integer> counts = new LinkedHashMap<>();
        List<InspectorRecord> report = new ArrayList<>();
        boolean suppressLegacyBounty = false;

        for (CompatEntry entry : candidates) {
            boolean modsOk = true;
            for (String reqMod : entry.requiredMods()) {
                if (!mods.isLoaded(reqMod)) {
                    modsOk = false;
                    break;
                }
            }
            if (!modsOk) {
                report.add(new InspectorRecord(entry.structureId(), false, false, false, false,
                    "none", ctx.availableWorkforce(), 0.0, "skipped", false, "missingModDependency"));
                continue;
            }

            boolean popOk = ctx.population() >= entry.minimumPopulation();
            boolean devOk = ctx.developmentLevel() >= entry.minimumDevelopment();
            boolean biomeOk = checkBiomeSuitability(entry, ctx);
            int currentCount = currentCountFor(entry.functionalRole(), ctx, counts);
            boolean maxReached = currentCount >= entry.maximumCount();
            boolean redundant = checkRedundancy(entry, ctx, selected);

            String demand = computeDemandLabel(entry, ctx);
            double weight = computeDynamicWeight(entry, ctx, demand);

            if (!popOk) {
                report.add(new InspectorRecord(entry.structureId(), true, false, devOk, biomeOk,
                    demand, ctx.availableWorkforce(), weight, "pending", false, "insufficientPopulation"));
                continue;
            }
            if (!devOk) {
                report.add(new InspectorRecord(entry.structureId(), true, true, false, biomeOk,
                    demand, ctx.availableWorkforce(), weight, "pending", false, "insufficientDevelopment"));
                continue;
            }
            if (!biomeOk) {
                report.add(new InspectorRecord(entry.structureId(), true, true, true, false,
                    demand, ctx.availableWorkforce(), weight, "pending", false, "unsuitableBiomeOrSoil"));
                continue;
            }
            if (maxReached) {
                report.add(new InspectorRecord(entry.structureId(), true, true, true, true,
                    demand, ctx.availableWorkforce(), weight, "pending", false, "maxCountReached"));
                continue;
            }
            if (redundant) {
                report.add(new InspectorRecord(entry.structureId(), true, true, true, true,
                    demand, ctx.availableWorkforce(), weight, "pending", false, "existingEquivalentStructure"));
                continue;
            }

            // Variable procedural selection based on modulated weight
            double roll = rng.nextDouble();
            boolean accepted = roll <= weight;
            String reason = accepted ? "accepted" : "proceduralVarietyOmitted";
            report.add(new InspectorRecord(entry.structureId(), true, true, true, true,
                demand, ctx.availableWorkforce(), weight, "passed", accepted, reason));

            if (accepted) {
                selected.add(entry);
                counts.merge(entry.functionalRole().name(), 1, Integer::sum);
                if (entry.functionalRole() == FunctionalRole.BOUNTY_POST) {
                    suppressLegacyBounty = true;
                }
            }
        }

        return new SelectionPlan(List.copyOf(selected), Map.copyOf(counts), List.copyOf(report), suppressLegacyBounty);
    }

    public static int[][] offsetsForZone(PreferredZone zone) {
        return switch (zone) {
            case PLAZA_CORE, ADMIN_PROTECTED -> new int[][]{
                {12, 0}, {-12, 0}, {0, 14}, {0, -14}, {14, -14}, {-14, -14}, {18, 0}, {-18, 0}
            };
            case COMMERCIAL_CORE, COMMUNITY_SPECIALIZED, CRAFT_WORKSHOP -> new int[][]{
                {18, -14}, {-18, -14}, {22, 6}, {-22, 6}, {14, 20}, {-14, 20}, {26, -6}, {-26, -6}
            };
            case RESIDENTIAL_DEFENSE, RESIDENTIAL_PRODUCTIVE -> new int[][]{
                {24, 16}, {-24, 16}, {24, -20}, {-24, -20}, {30, 0}, {-30, 0}, {0, 28}, {0, -28}
            };
            case AGRICULTURAL, AGRICULTURAL_VEGETATED, AGRICULTURAL_TRANSITION -> new int[][]{
                {32, 16}, {-32, 16}, {32, -20}, {-32, -20}, {0, 36}, {0, -36}, {38, 0}, {-38, 0},
                {24, 34}, {-24, 34}
            };
        };
    }

    private static boolean checkBiomeSuitability(CompatEntry entry, SettlementContext ctx) {
        return switch (entry.functionalRole()) {
            case APIARY -> ctx.hasFlowers();
            case CROP_PLANTATION, FRUIT_ORCHARD -> ctx.arableSoil();
            default -> true;
        };
    }

    private static int currentCountFor(FunctionalRole role, SettlementContext ctx, Map<String, Integer> planned) {
        int existing = switch (role) {
            case TELEPORT_MONUMENT -> ctx.hasWaystoneAlready() ? 1 : 0;
            case BOUNTY_POST -> ctx.hasBountyBoardAlready() ? 1 : 0;
            case TERRITORIAL_TOTEM -> ctx.hasTotemAlready() ? 1 : 0;
            case COOK_KITCHEN -> ctx.existingCookCount();
            case CHEF_KITCHEN -> ctx.existingChefCount();
            case APIARY -> ctx.existingApiaryCount();
            case CROP_PLANTATION -> ctx.existingPlantationCount();
            case FRUIT_ORCHARD -> ctx.existingOrchardCount();
            default -> 0;
        };
        return existing + planned.getOrDefault(role.name(), 0);
    }

    private static boolean checkRedundancy(CompatEntry entry, SettlementContext ctx, List<CompatEntry> alreadySelected) {
        if (entry.functionalRole() == FunctionalRole.TELEPORT_MONUMENT && ctx.hasWaystoneAlready()) return true;
        if (entry.functionalRole() == FunctionalRole.BOUNTY_POST && ctx.hasBountyBoardAlready()) return true;
        if (entry.functionalRole() == FunctionalRole.TERRITORIAL_TOTEM && ctx.hasTotemAlready()) return true;
        // If Chef House was selected for small/medium village, avoid redundant Cook House when food demand is normal
        if (entry.functionalRole() == FunctionalRole.COOK_KITCHEN && !ctx.foodDemandHigh()) {
            boolean hasChef = alreadySelected.stream().anyMatch(e -> e.functionalRole() == FunctionalRole.CHEF_KITCHEN);
            if (hasChef) return true;
        }
        return false;
    }

    private static String computeDemandLabel(CompatEntry entry, SettlementContext ctx) {
        return switch (entry.functionalRole()) {
            case APIARY -> ctx.honeyDemandHigh() ? "high" : "medium";
            case COOK_KITCHEN, CHEF_KITCHEN, CROP_PLANTATION, FRUIT_ORCHARD -> ctx.foodDemandHigh() ? "high" : "medium";
            case HUNTER_RESIDENCE, PURIFICATION_SANCTUARY, TERRITORIAL_TOTEM -> ctx.vampirismThreat() ? "high" : "low";
            default -> ctx.developmentLevel() >= 2 ? "high" : "medium";
        };
    }

    private static double computeDynamicWeight(CompatEntry entry, SettlementContext ctx, String demand) {
        double w = entry.spawnProbability();
        if ("high".equals(demand)) w = Math.min(0.98, w + 0.15);
        else if ("low".equals(demand)) w = Math.max(0.15, w - 0.15);
        if ("TOWN".equalsIgnoreCase(ctx.archetype()) || "PORT_FORTRESS".equalsIgnoreCase(ctx.archetype())
            || "CITY".equalsIgnoreCase(ctx.archetype())) {
            w = Math.min(0.98, w + 0.08);
        }
        if (entry.functionalRole() == FunctionalRole.COPPER_WORKSHOP && ctx.availableWorkforce() < 2) {
            w = Math.max(0.10, w - 0.10);
        }
        return w;
    }
}
