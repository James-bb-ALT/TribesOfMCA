package dev.arandu.culturalships;

import dev.arandu.culturalships.ai.control.NavalSteeringController;
import dev.arandu.culturalships.ai.model.CaptainPersonality;
import dev.arandu.culturalships.ai.model.NavigabilityProfile;
import dev.arandu.culturalships.ai.model.NavigationClass;
import dev.arandu.culturalships.ai.model.ShipControlCommand;
import dev.arandu.culturalships.registry.CulturalShipCatalog;
import dev.arandu.culturalships.registry.CulturalShipDefinition;

import java.util.UUID;

/**
 * Verifies pure naval steering math, PD heading convergence, sail reef modulation,
 * and NavigabilityProfile tiers across all 26 Cultural Ships catalog definitions.
 */
public final class NavalSteeringControllerTest {
    private NavalSteeringControllerTest() {
    }

    public static void main(String[] args) {
        assertHeading(1.0, 0.0, -90.0F, "East +X should map to -90 deg");
        assertHeading(-1.0, 0.0, 90.0F, "West -X should map to +90 deg");
        assertHeading(0.0, 1.0, 0.0F, "South +Z should map to 0 deg");
        assertHeading(0.0, -1.0, -180.0F, "North -Z should map to +-180 deg");

        CulturalShipDefinition smallIgara = CulturalShipCatalog.requireCustom("guarani_igara_small");
        NavigabilityProfile igaraProf = NavigabilityProfile.fromDefinition(smallIgara);
        assertTrue(igaraProf.navigationClass() == NavigationClass.SHALLOW_RIVER, "Small igara must be SHALLOW_RIVER");
        assertTrue(igaraProf.minimumWaterDepth() == 1, "Small igara minWaterDepth must be 1");

        CulturalShipDefinition frigate = CulturalShipCatalog.requireCustom("pirate_frigate");
        NavigabilityProfile frigateProf = NavigabilityProfile.fromDefinition(frigate);
        assertTrue(frigateProf.navigationClass() == NavigationClass.OPEN_OCEAN, "Frigate must be OPEN_OCEAN");
        assertTrue(frigateProf.minimumWaterDepth() >= 3, "Frigate minWaterDepth must be >= 3");
        assertTrue(frigateProf.mastClearance() > 10.0, "Frigate mast clearance must exceed bridge clearance");

        // Turn direction verification: current yaw 0 (South), target is -90 (East) -> must turn LEFT (negative yaw -> negative steering)
        var steerEast = NavalSteeringController.compute(
            0.0, 0.0, 0.0F, 0.0F, 0.0,
            20.0, 0.0, 0.0, 0.0,
            frigateProf, NavalSteeringController.SpeedRegime.CRUISE, true, 2.0
        );
        assertTrue(steerEast.command().steering() < -0.2F, "Target East from South must steer LEFT (negative yaw delta)");
        assertTrue(steerEast.command().sailState() > 0 && steerEast.command().sailState() <= 2,
            "Sharp turn >65 deg must throttle down speed/sails automatically");

        // Aligned straight course -> deadband holds steering 0 and deploys full sail 4
        var straightEast = NavalSteeringController.compute(
            0.0, 0.0, -90.0F, 0.0F, 0.25,
            50.0, 0.0, 0.0, 0.0,
            frigateProf, NavalSteeringController.SpeedRegime.CRUISE, true, 2.0
        );
        assertTrue(Math.abs(straightEast.command().steering()) < 0.01F, "Aligned heading must stay in deadband");
        assertTrue(straightEast.command().sailState() == 4, "Straight open cruise must deploy sail state 4");

        // Close arrival inside braking distance tapers throttle / anchors on stop
        var arrived = NavalSteeringController.compute(
            49.2, 0.0, -90.0F, 0.0F, 0.01,
            50.0, 0.0, 0.0, 0.0,
            igaraProf, NavalSteeringController.SpeedRegime.DOCKING, true, 2.0
        );
        assertTrue(arrived.arrived() && arrived.command().anchorState(), "Slow arrival inside tolerance must anchor");

        // Captain personality determinism
        UUID cid = UUID.nameUUIDFromBytes("test-captain".getBytes());
        CaptainPersonality p1 = CaptainPersonality.seeded(cid);
        CaptainPersonality p2 = CaptainPersonality.seeded(cid);
        assertTrue(p1.equals(p2), "Seeded CaptainPersonality must be deterministic");

        // Verify all 26 vessels build valid NavigabilityProfile
        for (CulturalShipDefinition def : CulturalShipCatalog.all()) {
            NavigabilityProfile p = NavigabilityProfile.fromDefinition(def);
            assertTrue(p.hullLength() >= 3.0 && p.hullWidth() >= 1.0 && p.minimumWaterDepth() >= 1,
                "Invalid profile for " + def.id());
        }

        System.out.println("PASS NavalSteeringControllerTest: heading/PD/reef/braking + 26 vessel profiles verified.");
    }

    private static void assertHeading(double dx, double dz, float expectedDeg, String msg) {
        float h = NavalSteeringController.headingTo(dx, dz);
        float diff = Math.abs(NavalSteeringController.wrapDegrees(h - expectedDeg));
        if (diff > 0.5F) {
            throw new AssertionError(msg + " (got " + h + ", expected " + expectedDeg + ")");
        }
    }

    private static void assertTrue(boolean cond, String msg) {
        if (!cond) {
            throw new AssertionError(msg);
        }
    }
}
