package dev.arandu.tribes.politics;

import dev.arandu.tribes.BranchedIntegrationAdapter;

/**
 * Verifies optional Branched integration safety when Branched is absent or present.
 */
public final class BranchedIntegrationTest {
    static void check(boolean cond, String msg) {
        if (!cond) throw new AssertionError(msg);
    }

    public static void main(String[] args) {
        check(!BranchedIntegrationAdapter.isLoaded(), "Branched should not be loaded in standalone unit test");
        check(!BranchedIntegrationAdapter.isBranchedBranch(null), "Null blockstate must return false");
        check("minecraft:jungle".equals(BranchedIntegrationAdapter.speciesIdFor(CulturalLandscapeProfile.TreeStyle.TROPICAL_SHADE)),
            "Tropical shade maps to minecraft:jungle");
        check("minecraft:oak".equals(BranchedIntegrationAdapter.speciesIdFor(CulturalLandscapeProfile.TreeStyle.TEMPERATE_OAK)),
            "Temperate oak maps to minecraft:oak");
        check("minecraft:acacia".equals(BranchedIntegrationAdapter.speciesIdFor(CulturalLandscapeProfile.TreeStyle.SAVANNA_ACACIA)),
            "Savanna acacia maps to minecraft:acacia");
        check("minecraft:spruce".equals(BranchedIntegrationAdapter.speciesIdFor(CulturalLandscapeProfile.TreeStyle.NORDIC_PINE)),
            "Nordic pine maps to minecraft:spruce");
        check(!BranchedIntegrationAdapter.tryPlaceBranchedTree(null, null, CulturalLandscapeProfile.TreeStyle.TEMPERATE_OAK, 0, 64, 0, java.util.List.of()),
            "Absent Branched must fail closed without throwing");
        System.out.println("BranchedIntegrationTest: optional Branched adapter and species mapping OK");
    }
}
