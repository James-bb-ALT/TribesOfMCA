package dev.arandu.tribes.landtravel.transport;

import dev.arandu.tribes.simlab.SimWorldSpi;

import java.util.UUID;

/**
 * Standalone verification for Phase 6 Optional Land Transport Adapters & Policies:
 * - Graceful degradation across None / Icy-only / Astikor-only / Both
 * - Strict mutual exclusion hitch lock (Icy vs Astikor never both on same horse)
 * - Animal care stamina, injury fallback, feeding & rest recovery
 */
public final class TransportRegressionTest {
    public static void main(String[] args) {
        try {
            testOptionalProfilesAndCulturalPolicies();
            testHitchMutexAndAnimalCare();
        } finally {
            TransportCapabilityRegistry.setTestOverrideProfile(null);
        }
        System.out.println("PASS TransportRegressionTest (profiles/mutex/animal-care)");
    }

    private static void testOptionalProfilesAndCulturalPolicies() {
        // 1. Neither optional mod installed -> fallback to vanilla pack mules & pedestrian
        TransportCapabilityRegistry.setTestOverrideProfile(SimWorldSpi.OptionalModProfile.none());
        var guaraniPlan = CulturalTransportPolicy.resolveBestPlan("guarani", false, false);
        assert guaraniPlan.selectedProviderId().equals("vanilla_mule") || guaraniPlan.selectedProviderId().equals("pedestrian_porter");
        assert !guaraniPlan.usesDraftCart();

        // 2. Only Icy installed -> Hausa & Nordic heavy cargo select icy_horse_cart
        TransportCapabilityRegistry.setTestOverrideProfile(new SimWorldSpi.OptionalModProfile(true, false, false, false));
        var hausaPlan = CulturalTransportPolicy.resolveBestPlan("hausa", true, true);
        assert "icy_horse_cart".equals(hausaPlan.selectedProviderId()) : "Expected icy_horse_cart, got " + hausaPlan;
        assert hausaPlan.usesDraftCart();

        // If road is rough/unpaved (not cart passable), gracefully degrades to draft/pack animal!
        var roughHausa = CulturalTransportPolicy.resolveBestPlan("hausa", true, false);
        assert !roughHausa.usesDraftCart() : "Unpassable terrain must not pick heavy wagon";

        // 3. Only Astikor installed -> Maya / Nordic select astikor_supply_cart
        TransportCapabilityRegistry.setTestOverrideProfile(new SimWorldSpi.OptionalModProfile(false, true, false, false));
        var nordicAstikor = CulturalTransportPolicy.resolveBestPlan("nordic", true, true);
        assert "astikor_supply_cart".equals(nordicAstikor.selectedProviderId());

        // 4. Both installed
        TransportCapabilityRegistry.setTestOverrideProfile(SimWorldSpi.OptionalModProfile.full());
        assert TransportCapabilityRegistry.detectCapabilities().contains(TransportCapabilityRegistry.Capability.MULTIMODAL_SMALL_SHIPS);
    }

    private static void testHitchMutexAndAnimalCare() {
        AnimalCareManager care = new AnimalCareManager();
        UUID horseId = UUID.randomUUID();
        UUID cartIcy = UUID.randomUUID();
        UUID cartAstikor = UUID.randomUUID();

        var rec = care.register(horseId, "nordic_hold", "icy_draft_horse");
        assert rec.canTravelSafely();

        assert care.acquireHitchLock(horseId, cartIcy, "ICY");
        assert !care.acquireHitchLock(horseId, cartAstikor, "ASTIKOR") : "Mixed hitch must be blocked!";
        care.releaseHitchLock(horseId, cartIcy);
        assert care.acquireHitchLock(horseId, cartAstikor, "ASTIKOR") : "Releasing lock should allow re-hitch";

        // Drain stamina -> injury
        for (int i = 0; i < 40; i++) care.stepTravelExertion(horseId, 2.5, true);
        assert rec.injured && !rec.canTravelSafely();

        // Feed & rest -> recover
        for (int i = 0; i < 3; i++) care.restAndFeed(horseId, 1000L + i * 200L, true);
        assert !rec.injured && rec.canTravelSafely();
    }
}
