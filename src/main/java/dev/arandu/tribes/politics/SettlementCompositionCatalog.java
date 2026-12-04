package dev.arandu.tribes.politics;

import java.util.*;

/**
 * Culture-specific archetypes, population thresholds, and data-driven composition rules
 * backed by SettlementCompositionPlanner.
 */
public final class SettlementCompositionCatalog {
    public enum Archetype {
        SMALL_HAMLET("small_hamlet", 6, 12, 1600),
        AGRICULTURAL_VILLAGE("agricultural_village", 14, 28, 2600),
        PRODUCTIVE_VILLAGE("productive_village", 16, 30, 2800),
        COMMERCIAL_HUB("commercial_hub", 22, 42, 3400),
        FORTIFIED_VILLAGE("fortified_village", 24, 46, 3800),
        ADMINISTRATIVE_CENTER("administrative_center", 32, 54, 4400),
        CEREMONIAL_CENTER("ceremonial_center", 24, 44, 4000),
        REGIONAL_CITY("regional_city", 36, 60, 5200),
        COASTAL_COVE("coastal_cove", 10, 22, 2400),
        COMMERCIAL_PORT("commercial_port", 22, 42, 3600),
        PORT_FORTRESS("port_fortress", 32, 52, 4600);

        public final String id;
        public final int minPop;
        public final int maxPop;
        public final int areaBudget;

        Archetype(String id, int minPop, int maxPop, int areaBudget) {
            this.id = id;
            this.minPop = minPop;
            this.maxPop = maxPop;
            this.areaBudget = areaBudget;
        }
    }

    public record Result(String culture, Archetype archetype, int plannedPopulation, SettlementCompositionPlanner.Plan plan) {}

    private SettlementCompositionCatalog() {}

    public static Result planForSettlement(String culture, long worldSeed, int chunkX, int chunkZ) {
        long mixed = worldSeed ^ ((long) chunkX * 341873128712L) ^ ((long) chunkZ * 132897987541L) ^ culture.hashCode();
        var rng = new SplittableRandom(mixed);
        var archetypes = archetypesFor(culture);
        var arch = archetypes.get(rng.nextInt(archetypes.size()));
        int pop = arch.minPop + rng.nextInt(Math.max(1, arch.maxPop - arch.minPop + 1));
        var rules = rulesFor(culture);
        var plan = SettlementCompositionPlanner.plan(mixed ^ 0x434f4d50L, pop, 2, arch.areaBudget, arch.id, rules);
        if (!plan.feasible()) {
            pop = arch.minPop;
            plan = SettlementCompositionPlanner.plan(mixed ^ 0x434f4d50L, pop, 0, arch.areaBudget * 2, arch.id, rules);
        }
        return new Result(culture, arch, pop, plan);
    }

    public static List<Archetype> archetypesFor(String culture) {
        return switch (culture) {
            case "guarani" -> List.of(
                Archetype.SMALL_HAMLET, Archetype.AGRICULTURAL_VILLAGE,
                Archetype.PRODUCTIVE_VILLAGE, Archetype.CEREMONIAL_CENTER
            );
            case "haudenosaunee" -> List.of(
                Archetype.SMALL_HAMLET, Archetype.AGRICULTURAL_VILLAGE,
                Archetype.FORTIFIED_VILLAGE, Archetype.ADMINISTRATIVE_CENTER
            );
            case "hausa" -> List.of(
                Archetype.AGRICULTURAL_VILLAGE, Archetype.COMMERCIAL_HUB,
                Archetype.FORTIFIED_VILLAGE, Archetype.REGIONAL_CITY
            );
            case "maya" -> List.of(
                Archetype.AGRICULTURAL_VILLAGE, Archetype.CEREMONIAL_CENTER,
                Archetype.ADMINISTRATIVE_CENTER, Archetype.REGIONAL_CITY
            );
            case "nordic" -> List.of(
                Archetype.SMALL_HAMLET, Archetype.PRODUCTIVE_VILLAGE,
                Archetype.FORTIFIED_VILLAGE, Archetype.COASTAL_COVE
            );
            case "pirates" -> List.of(
                Archetype.COASTAL_COVE, Archetype.COMMERCIAL_PORT, Archetype.PORT_FORTRESS
            );
            default -> List.of(Archetype.SMALL_HAMLET, Archetype.AGRICULTURAL_VILLAGE);
        };
    }

    /** Structure lots that are allowed to fail only by rejecting the entire settlement start. */
    public static boolean isRequiredVillageLot(String culture, String lotId) {
        if ("palisade_gate".equals(lotId) || "city_gate".equals(lotId) || "timber_gate".equals(lotId)) return true;
        return rulesFor(culture).stream().anyMatch(r -> r.id().equals(lotId) && r.housing());
    }

    public static List<SettlementCompositionPlanner.Rule> rulesFor(String culture) {
        return switch (culture) {
            case "guarani" -> List.of(
                rule("oga_small", 0, 4, 4, 4, 120, 1.0, 4, true, Set.of(), Set.of()),
                rule("oga_medium", 0, 3, 6, 6, 176, 1.0, 3, true, Set.of(), Set.of()),
                rule("oga_large", 0, 2, 12, 8, 315, 1.0, 2, true, Set.of(), Set.of()),
                rule("tatyi_communal_house", 0, 1, 12, 0, 345, 0.80, 1, false, Set.of(), Set.of()),
                rule("opy_prayer_house", 0, 1, 8, 0, 247, 0.80, 1, false, Set.of(), Set.of()),
                rule("kitchen_work_shelter", 0, 2, 4, 0, 143, 0.55, 1, false, Set.of(), Set.of()),
                rule("raised_granary", 0, 2, 8, 0, 117, 0.65, 1, false, Set.of(), Set.of()),
                rule("farm_shelter", 0, 2, 6, 0, 247, 0.70, 1, false, Set.of(), Set.of())
            );
            case "haudenosaunee" -> List.of(
                rule("ceremonial_plaza", 1, 1, 0, 0, 196, 1.0, 1, false, Set.of(), Set.of()),
                rule("bark_longhouse_small", 0, 3, 4, 6, 160, 1.0, 3, true, Set.of(), Set.of()),
                rule("bark_longhouse_medium", 0, 2, 8, 10, 240, 1.0, 3, true, Set.of(), Set.of()),
                rule("bark_longhouse_large", 0, 2, 14, 14, 340, 1.0, 2, true, Set.of(), Set.of()),
                rule("arched_council_house", 0, 1, 16, 0, 260, 0.85, 1, false, Set.of(), Set.of()),
                rule("stilt_granary", 0, 2, 8, 0, 100, 0.70, 1, false, Set.of(), Set.of()),
                rule("open_workshop", 0, 2, 8, 0, 130, 0.65, 1, false, Set.of(), Set.of()),
                rule("three_sisters_field", 1, 2, 4, 0, 220, 0.75, 1, false, Set.of(), Set.of()),
                rule("palisade_gate", 1, 1, 0, 0, 120, 1.0, 1, false, Set.of(), Set.of())
            );
            case "hausa" -> List.of(
                rule("adobe_plaza", 1, 1, 0, 0, 196, 1.0, 1, false, Set.of(), Set.of()),
                rule("gida_small", 0, 3, 4, 6, 140, 1.0, 3, true, Set.of(), Set.of()),
                rule("gida_medium", 0, 2, 8, 10, 210, 1.0, 3, true, Set.of(), Set.of()),
                rule("gida_large", 0, 2, 16, 14, 300, 1.0, 2, true, Set.of(), Set.of()),
                rule("mosque", 0, 1, 8, 0, 260, 0.80, 1, false, Set.of(), Set.of()),
                rule("royal_palace", 0, 1, 45, 0, 380, 0.85, 1, false,
                    Set.of("regional_city", "administrative_center"), Set.of()),
                rule("suq_market", 0, 2, 12, 0, 220, 0.75, 1, false, Set.of(), Set.of()),
                rule("granary_court", 0, 2, 8, 0, 180, 0.70, 1, false, Set.of(), Set.of()),
                rule("city_gate", 1, 1, 0, 0, 140, 1.0, 1, false, Set.of(), Set.of())
            );
            case "maya" -> List.of(
                rule("ceremonial_square", 1, 1, 0, 0, 196, 1.0, 1, false, Set.of(), Set.of()),
                rule("thatched_home_small", 0, 3, 4, 6, 120, 1.0, 3, true, Set.of(), Set.of()),
                rule("thatched_home_medium", 0, 2, 8, 10, 180, 1.0, 3, true, Set.of(), Set.of()),
                rule("thatched_home_large", 0, 2, 14, 14, 240, 1.0, 2, true, Set.of(), Set.of()),
                rule("pyramid_temple", 0, 1, 20, 0, 420, 0.85, 1, false, Set.of(), Set.of()),
                rule("courtyard_palace", 0, 1, 40, 0, 380, 0.80, 1, false,
                    Set.of("ceremonial_center", "administrative_center", "regional_city"), Set.of()),
                rule("ball_court", 0, 1, 25, 0, 280, 0.65, 1, false, Set.of(), Set.of()),
                rule("round_observatory", 0, 1, 50, 0, 220, 0.70, 1, false,
                    Set.of("administrative_center", "regional_city"), Set.of()),
                rule("terrace_workyard", 1, 2, 4, 0, 200, 0.70, 1, false, Set.of(), Set.of())
            );
            case "nordic" -> List.of(
                rule("moot_square", 1, 1, 0, 0, 196, 1.0, 1, false, Set.of(), Set.of()),
                rule("timber_longhouse_small", 0, 3, 4, 6, 150, 1.0, 3, true, Set.of(), Set.of()),
                rule("timber_longhouse_medium", 0, 2, 8, 10, 220, 1.0, 3, true, Set.of(), Set.of()),
                rule("timber_longhouse_large", 0, 2, 14, 14, 320, 1.0, 2, true, Set.of(), Set.of()),
                rule("turf_house", 0, 2, 4, 6, 130, 0.60, 2, true, Set.of(), Set.of()),
                rule("chieftain_hall", 0, 1, 20, 0, 360, 0.85, 1, false, Set.of(), Set.of()),
                rule("smithy", 0, 2, 10, 0, 160, 0.75, 1, false, Set.of(), Set.of()),
                rule("barn_stable", 0, 2, 8, 0, 210, 0.70, 1, false, Set.of(), Set.of()),
                rule("carpentry_workshop", 0, 1, 8, 0, 160, 0.65, 1, false, Set.of(), Set.of()),
                rule("fishing_hut", 0, 1, 4, 0, 140, 0.65, 1, false, Set.of(), Set.of()),
                rule("watchtower", 0, 2, 16, 0, 100, 0.70, 1, false, Set.of(), Set.of()),
                rule("timber_gate", 1, 1, 0, 0, 120, 1.0, 1, false, Set.of(), Set.of()),
                rule("norse_harbor", 0, 1, 12, 0, 220, 0.75, 1, false, Set.of("coastal_cove"), Set.of()),
                rule("norse_shipyard", 0, 1, 16, 0, 240, 0.65, 1, false, Set.of(), Set.of())
            );
            case "pirates" -> List.of(
                rule("harbor_square", 1, 1, 0, 0, 220, 1.0, 1, false, Set.of(), Set.of()),
                rule("house_small", 0, 3, 4, 6, 120, 1.0, 3, true, Set.of(), Set.of()),
                rule("house_medium", 0, 2, 8, 10, 180, 1.0, 3, true, Set.of(), Set.of()),
                rule("house_large", 0, 2, 14, 14, 260, 1.0, 2, true, Set.of(), Set.of()),
                rule("captains_tavern", 0, 2, 8, 0, 240, 0.85, 1, false, Set.of(), Set.of()),
                rule("cargo_warehouse", 0, 2, 8, 0, 260, 0.75, 1, false, Set.of(), Set.of()),
                rule("sailmakers_loft", 0, 1, 10, 0, 180, 0.65, 1, false, Set.of(), Set.of()),
                rule("covered_shipyard", 0, 1, 16, 0, 280, 0.70, 1, false, Set.of(), Set.of()),
                rule("coastal_fort", 0, 1, 40, 0, 380, 1.0, 1, false, Set.of("port_fortress"), Set.of()),
                rule("captains_residence", 0, 1, 25, 0, 260, 0.80, 1, false,
                    Set.of("commercial_port", "port_fortress"), Set.of()),
                rule("signal_tower", 0, 2, 8, 0, 100, 0.70, 1, false, Set.of(), Set.of())
            );
            default -> List.of();
        };
    }

    public static <T> List<T> selectLots(String culture, List<T> candidates,
                                         java.util.function.Function<T, String> idFn,
                                         Map<String, Integer> plannedCounts, long seed) {
        var byType = new LinkedHashMap<String, List<T>>();
        for (T item : candidates) {
            byType.computeIfAbsent(idFn.apply(item), k -> new ArrayList<>()).add(item);
        }
        var rng = new SplittableRandom(seed ^ 0x534c4f54L);
        var chosen = new ArrayList<T>();
        for (var entry : byType.entrySet()) {
            int want = plannedCounts.getOrDefault(entry.getKey(), 0);
            if (want <= 0) continue;
            var pool = new ArrayList<>(entry.getValue());
            for (int i = pool.size() - 1; i > 0; i--) {
                int j = rng.nextInt(i + 1);
                T tmp = pool.get(i);
                pool.set(i, pool.get(j));
                pool.set(j, tmp);
            }
            for (int i = 0; i < Math.min(want, pool.size()); i++) {
                chosen.add(pool.get(i));
            }
        }
        Set<String> housingIds = rulesFor(culture).stream().filter(SettlementCompositionPlanner.Rule::housing)
            .map(SettlementCompositionPlanner.Rule::id).collect(java.util.stream.Collectors.toSet());
        int selectedHomes = chosen.stream().map(idFn).filter(housingIds::contains).mapToInt(ignored -> 1).sum();
        if (selectedHomes < 2) {
            var fallbackHomes = candidates.stream().filter(candidate -> housingIds.contains(idFn.apply(candidate)))
                .filter(candidate -> !chosen.contains(candidate)).collect(java.util.stream.Collectors.toCollection(ArrayList::new));
            for (int i = fallbackHomes.size() - 1; i > 0; i--) {
                int j = rng.nextInt(i + 1);
                T tmp = fallbackHomes.get(i);
                fallbackHomes.set(i, fallbackHomes.get(j));
                fallbackHomes.set(j, tmp);
            }
            for (T home : fallbackHomes) {
                if (selectedHomes >= 2) break;
                chosen.add(home);
                selectedHomes++;
            }
        }
        return chosen;
    }

    public static <T> boolean hasMinimumHousingLots(String culture, List<T> selected,
                                                     java.util.function.Function<T, String> idFn) {
        Set<String> housingIds = rulesFor(culture).stream().filter(SettlementCompositionPlanner.Rule::housing)
            .map(SettlementCompositionPlanner.Rule::id).collect(java.util.stream.Collectors.toSet());
        return selected.stream().map(idFn).filter(housingIds::contains).count() >= 2;
    }

    private static SettlementCompositionPlanner.Rule rule(String id, int min, int max, int minPop, int cap, int area,
                                                          double prob, int weight, boolean housing,
                                                          Set<String> archetypes, Set<String> deps) {
        return new SettlementCompositionPlanner.Rule(id, min, max, minPop, cap, area, prob, weight, housing, archetypes, deps);
    }
}
