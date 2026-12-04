package dev.arandu.culturalships;

import com.talhanation.smallships.world.entity.ship.seat.SeatType;
import com.talhanation.smallships.world.entity.ship.seat.ShipSeat;
import dev.arandu.culturalships.registry.Civilization;
import dev.arandu.culturalships.registry.CulturalShipCatalog;
import dev.arandu.culturalships.registry.CulturalShipDefinition;
import dev.arandu.culturalships.registry.OriginType;

import java.util.HashSet;
import java.util.Set;

/**
 * Standalone Forge-free invariant test verifying Cultural Ships' 26-vessel catalog,
 * scaling hierarchy, propulsion contracts, seat assignments, and part specs.
 */
public final class CulturalShipsCatalogTest {
    public static void main(String[] args) {
        assertEquals(26, CulturalShipCatalog.all().size(), "Expected 26 catalog vessels");
        assertEquals(23, CulturalShipCatalog.custom().size(), "Expected 23 custom original vessels");
        assertEquals(3, CulturalShipCatalog.all().size() - CulturalShipCatalog.custom().size(), "Expected 3 Small Ships reused associations");

        assertEquals(3, CulturalShipCatalog.byCivilization(Civilization.GUARANI).size(), "Guarani count");
        assertEquals(3, CulturalShipCatalog.byCivilization(Civilization.HAUDENOSAUNEE).size(), "Haudenosaunee count");
        assertEquals(3, CulturalShipCatalog.byCivilization(Civilization.HAUSA).size(), "Hausa count");
        assertEquals(4, CulturalShipCatalog.byCivilization(Civilization.MAYA).size(), "Maya count");
        assertEquals(6, CulturalShipCatalog.byCivilization(Civilization.NORDIC).size(), "Nordic count");
        assertEquals(7, CulturalShipCatalog.byCivilization(Civilization.PIRATE).size(), "Pirate count");

        Set<String> seenIds = new HashSet<>();
        for (CulturalShipDefinition def : CulturalShipCatalog.custom()) {
            assertTrue(seenIds.add(def.id()), "Duplicate vessel id: " + def.id());
            assertTrue(def.containerSize() > 0 && def.containerSize() % 9 == 0, "Container size invalid on " + def.id());
            assertTrue(!def.parts().isEmpty(), "Missing hull parts on " + def.id());
            assertTrue(!def.seats().isEmpty(), "Missing seats on " + def.id());
            assertTrue(def.seats().stream().anyMatch(s -> s.type() == SeatType.DRIVER), "Missing DRIVER seat on " + def.id());
            assertTrue(def.renderPoseHeight() > 1.5F, "Invalid renderPoseHeight on " + def.id());

            if (def.propulsion().hasOars()) {
                assertTrue(def.oarFactor() > 0.5F, "Paddleable vessel missing positive oarFactor on " + def.id());
            } else {
                assertEquals(0.0F, def.oarFactor(), "Non-oar vessel must have zero oarFactor on " + def.id());
            }

            if (def.maxCannonsPerSide() > 0) {
                int totalSlots = def.maxCannonsPerSide() * 2;
                assertEquals(totalSlots, def.cannonPositions().size(), "Cannon position count mismatch on " + def.id());
                for (ShipSeat seat : def.seats()) {
                    if (seat.type() == SeatType.CANNON || seat.type() == SeatType.GUNNER) {
                        assertTrue(seat.mappedCannonSlot() >= 0 && seat.mappedCannonSlot() < totalSlots, "Bad mapped cannon slot on " + def.id());
                    }
                }
            }
        }

        // Strict monotonic scale & beam relationships across civilizations
        assertTrue(len("guarani_igara_small") < len("guarani_igara_medium") && len("guarani_igara_medium") < len("guarani_igara_large"), "Guarani progression");
        assertTrue(len("haudenosaunee_bark_canoe_small") < len("haudenosaunee_travel_canoe") && len("haudenosaunee_travel_canoe") < len("haudenosaunee_collective_canoe"), "Haudenosaunee progression");
        assertTrue(len("hausa_kwale_kwale") < len("hausa_abara") && len("hausa_abara") < len("hausa_river_merchant"), "Hausa progression");
        assertTrue(len("maya_fishing_canoe") < len("maya_transport_canoe") && len("maya_transport_canoe") < len("maya_merchant_canoe") && len("maya_merchant_canoe") < len("maya_covered_merchant_canoe"), "Maya progression");
        assertTrue(len("nordic_fishing_boat") < len("nordic_karvi") && len("nordic_karvi") < len("nordic_snekkja") && len("nordic_snekkja") < len("nordic_longship"), "Nordic progression");
        assertTrue(wid("nordic_knarr") > wid("nordic_longship"), "Knarr must be wider than Longship");
        assertTrue(len("pirate_boat") < len("pirate_sloop") && len("pirate_sloop") < len("pirate_schooner") && len("pirate_schooner") < len("pirate_brigantine") && len("pirate_brigantine") < len("pirate_frigate"), "Pirate progression");

        assertEquals(OriginType.REUSED_SMALL_SHIPS, CulturalShipCatalog.get("nordic_drakkar").origin(), "Drakkar association");
        assertEquals(OriginType.REUSED_SMALL_SHIPS, CulturalShipCatalog.get("pirate_brigg").origin(), "Brigg association");
        assertEquals(OriginType.REUSED_SMALL_SHIPS, CulturalShipCatalog.get("pirate_galleon").origin(), "Galleon association");

        System.out.println("PASS CulturalShipsCatalogTest: 26 vessels, 23 custom entity classes, strict proportions & propulsion verified.");
    }

    private static double len(String id) {
        return CulturalShipCatalog.requireCustom(id).targetLengthBlocks();
    }

    private static double wid(String id) {
        return CulturalShipCatalog.requireCustom(id).targetWidthBlocks();
    }

    private static void assertTrue(boolean cond, String msg) {
        if (!cond) {
            throw new AssertionError(msg);
        }
    }

    private static void assertEquals(Object expected, Object actual, String msg) {
        if (!java.util.Objects.equals(expected, actual)) {
            throw new AssertionError(msg + ": expected=" + expected + " actual=" + actual);
        }
    }
}
