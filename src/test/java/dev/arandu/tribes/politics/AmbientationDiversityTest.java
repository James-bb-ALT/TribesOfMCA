package dev.arandu.tribes.politics;

import java.util.*;

/**
 * Verifies 20-seed per-civilization procedural diversity, archetype variation,
 * residential capacity, and cultural landscaping profiles.
 */
public final class AmbientationDiversityTest {
    private static final List<String> CULTURES = List.of(
        "guarani", "haudenosaunee", "hausa", "maya", "nordic", "pirates"
    );

    static void check(boolean cond, String msg) {
        if (!cond) throw new AssertionError(msg);
    }

    public static void main(String[] args) {
        for (String culture : CULTURES) {
            var distinctPlans = new HashSet<String>();
            var distinctArchetypes = new HashSet<SettlementCompositionCatalog.Archetype>();
            var distinctPops = new HashSet<Integer>();

            for (int i = 0; i < 20; i++) {
                long seed = 713L + i * 9973L;
                int cx = (i % 5) * 16 - 32;
                int cz = (i / 5) * 16 - 32;
                var a = SettlementCompositionCatalog.planForSettlement(culture, seed, cx, cz);
                var b = SettlementCompositionCatalog.planForSettlement(culture, seed, cx, cz);
                check(a.equals(b), "Determinism failed for " + culture + " seed " + seed);
                check(a.plan().feasible(), "Infeasible plan for " + culture + " seed " + seed);
                check(a.plan().capacity() >= a.plannedPopulation(), "Insufficient housing capacity for " + culture);

                distinctArchetypes.add(a.archetype());
                distinctPops.add(a.plannedPopulation());
                distinctPlans.add(a.archetype().id + ":" + a.plan().counts());
            }

            check(distinctArchetypes.size() >= 2, culture + " must produce >=2 archetypes across 20 seeds");
            check(distinctPops.size() >= 5, culture + " must vary planned population across 20 seeds");
            check(distinctPlans.size() >= 10, culture + " must produce >=10 distinct compositions across 20 seeds, got " + distinctPlans.size());

            var profile = CulturalLandscapeProfile.forCulture(culture);
            check(profile.culture().equals(culture), "Profile mismatch for " + culture);
            check(CulturalLandscapeProfile.classifyZone(culture, 45, 0, 48) == CulturalLandscapeProfile.Zone.NATURAL_TRANSITION,
                "Perimeter must classify as NATURAL_TRANSITION");
        }
        System.out.println("AmbientationDiversityTest: 120 settlements (20x6 cultures), determinism, archetypes, capacity and zones OK");
    }
}
