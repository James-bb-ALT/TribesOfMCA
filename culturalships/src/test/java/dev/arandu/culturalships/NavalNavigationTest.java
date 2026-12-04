package dev.arandu.culturalships;

import dev.arandu.culturalships.ai.model.NavigabilityProfile;
import dev.arandu.culturalships.ai.model.NavigationClass;
import dev.arandu.culturalships.ai.navigation.*;
import dev.arandu.culturalships.registry.CulturalShipCatalog;
import net.minecraft.core.BlockPos;

import java.util.*;

/**
 * Automated verification for Phase 2 Navigation:
 * - Scenario H: narrow shallow river passes Guarani dugout, rejects Pirate Galleon
 * - Scenario I: low bridge clearance passes dugout, blocks tall-masted Pirate Frigate
 * - Scenario J: non-overlapping berth reservations and expiration
 * - Hierarchical island/bend routing + RVO ship-to-ship separation
 */
public final class NavalNavigationTest {
    private NavalNavigationTest() {
    }

    public static void main(String[] args) {
        NavigabilityProfile igara = NavigabilityProfile.fromDefinition(CulturalShipCatalog.requireCustom("guarani_igara_small"));
        NavigabilityProfile galleon = NavigabilityProfile.fromDefinition(CulturalShipCatalog.get("pirate_galleon"));
        NavigabilityProfile frigate = NavigabilityProfile.fromDefinition(CulturalShipCatalog.requireCustom("pirate_frigate"));

        // 1. Scenario H: Narrow 5-block wide, 1-block deep winding stream
        WaterGridView narrowStream = (x, z) -> {
            if (x >= 0 && x <= 80 && Math.abs(z - 10) <= 2) {
                return new WaterCellInfo(x, z, 62, 1, 20, true, true, false, false, false);
            }
            return WaterCellInfo.dryBlocked(x, z, 62);
        };
        WaterNavigationGraph streamGraph = new WaterNavigationGraph(narrowStream);
        var canoeStream = NavalPathfinder.findRoute(streamGraph, 2, 10, 76, 10, 63.0, igara, NavalPathfinder.RouteCostContext.standard());
        assertTrue(canoeStream.success(), "Small canoe must navigate narrow 1-deep stream");
        var galleonStream = NavalPathfinder.findRoute(streamGraph, 2, 10, 76, 10, 63.0, galleon, NavalPathfinder.RouteCostContext.standard());
        assertTrue(!galleonStream.success(), "Ocean galleon must reject shallow narrow stream");

        // 2. Scenario I: Deep harbor channel spanned by a low stone bridge (headroom = 4 blocks) at x = 40..44
        WaterGridView lowBridgeChannel = (x, z) -> {
            if (x >= 0 && x <= 90 && Math.abs(z - 20) <= 8) {
                int headroom = (x >= 40 && x <= 44) ? 4 : 22;
                return new WaterCellInfo(x, z, 62, 5, headroom, true, false, false, false, false);
            }
            return WaterCellInfo.dryBlocked(x, z, 62);
        };
        WaterNavigationGraph bridgeGraph = new WaterNavigationGraph(lowBridgeChannel);
        var canoeBridge = NavalPathfinder.findRoute(bridgeGraph, 4, 20, 82, 20, 63.0, igara, NavalPathfinder.RouteCostContext.standard());
        assertTrue(canoeBridge.success(), "Mastless dugout must pass cleanly under 4-block bridge");
        var frigateBridge = NavalPathfinder.findRoute(bridgeGraph, 4, 20, 82, 20, 63.0, frigate, NavalPathfinder.RouteCostContext.standard());
        assertTrue(!frigateBridge.success(), "Tall-masted frigate must reject low 4-block bridge");

        // 3. Long multi-sector hierarchical ocean route around an island obstacle
        WaterGridView oceanWithIsland = (x, z) -> {
            boolean onIsland = x >= 80 && x <= 140 && z >= -40 && z <= 40;
            if (onIsland) {
                return WaterCellInfo.dryBlocked(x, z, 62);
            }
            return new WaterCellInfo(x, z, 62, 10, 22, true, false, false, false, false);
        };
        WaterNavigationGraph oceanGraph = new WaterNavigationGraph(oceanWithIsland);
        var detour = NavalPathfinder.findRoute(oceanGraph, 10, 0, 220, 0, 63.0, frigate, NavalPathfinder.RouteCostContext.standard());
        assertTrue(detour.success() && !detour.waypoints().isEmpty(), "Hierarchical ocean pathfinder must route around island");
        for (int i = 1; i < detour.waypoints().size(); i++) {
            var a = detour.waypoints().get(i - 1);
            var b = detour.waypoints().get(i);
            assertTrue(NavigabilityValidator.hasClearSweptCorridor(oceanWithIsland, a.x, a.z, b.x, b.z, frigate),
                "Smoothed segment must never clip island shore");
        }

        // 4. Scenario J: Multi-ship berth reservations + lease expiration
        NavalDockingController docking = new NavalDockingController();
        NavalBerth b1 = new NavalBerth("port_1", "maya_port", NavalBerth.BerthKind.PIER,
            new BlockPos(10, 62, 10), new BlockPos(18, 62, 10), new BlockPos(8, 63, 10),
            90.0F, 12.0, 4.0, 3, 1, EnumSet.allOf(NavigationClass.class));
        NavalBerth b2 = new NavalBerth("port_2", "maya_port", NavalBerth.BerthKind.PIER,
            new BlockPos(10, 62, 22), new BlockPos(18, 62, 22), new BlockPos(8, 63, 22),
            90.0F, 12.0, 4.0, 3, 1, EnumSet.allOf(NavigationClass.class));
        docking.registerBerth(b1);
        docking.registerBerth(b2);

        UUID shipA = UUID.randomUUID();
        UUID shipB = UUID.randomUUID();
        UUID shipC = UUID.randomUUID();
        NavalBerth resA = docking.reserveBestBerth("maya_port", shipA, igara, 100L, 400L);
        NavalBerth resB = docking.reserveBestBerth("maya_port", shipB, igara, 100L, 400L);
        NavalBerth resC = docking.reserveBestBerth("maya_port", shipC, igara, 100L, 400L);
        assertTrue(resA != null && resB != null && !resA.berthId().equals(resB.berthId()), "Two ships must receive distinct berths");
        assertTrue(resC == null, "Third ship must wait when both berths are occupied");
        NavalBerth afterExpiry = docking.reserveBestBerth("maya_port", shipC, igara, 600L, 400L);
        assertTrue(afterExpiry != null, "Expired lease must free berth automatically");

        // 5. Head-on narrow-channel RVO yield & starboard push
        UUID idSmall = UUID.fromString("00000000-0000-0000-0000-000000000002");
        UUID idBig = UUID.fromString("00000000-0000-0000-0000-000000000001");
        var sep = NavalCollisionAvoidance.computeVesselSeparation(
            idSmall, 0.0, 0.0, 0.0, 0.2, 0.0F, igara,
            List.of(new NavalCollisionAvoidance.PerceivedVessel(idBig, 0.0, 8.0, 0.0, -0.2, 180.0F, 13.0, 4.0, "pirates", true, true, false))
        );
        assertTrue(sep.yieldInChannel() && sep.avoidanceVector().lengthSqr() > 0.01,
            "Head-on smaller vessel must yield right-of-way and push starboard");

        System.out.println("PASS NavalNavigationTest: Scenarios H (narrow stream), I (low bridge), J (berth mutex), HPA* island detour & RVO verified.");
    }

    private static void assertTrue(boolean cond, String msg) {
        if (!cond) {
            throw new AssertionError(msg);
        }
    }
}
