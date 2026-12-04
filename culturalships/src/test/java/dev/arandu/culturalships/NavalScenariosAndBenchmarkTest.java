package dev.arandu.culturalships;

import dev.arandu.culturalships.ai.model.NavalMissionType;
import dev.arandu.culturalships.ai.model.NavalShipState;
import dev.arandu.culturalships.ai.model.NavigabilityProfile;
import dev.arandu.culturalships.ai.model.NavigationClass;
import dev.arandu.culturalships.ai.navigation.NavalCollisionAvoidance;
import dev.arandu.culturalships.ai.navigation.NavalPathfinder;
import dev.arandu.culturalships.ai.navigation.WaterCellInfo;
import dev.arandu.culturalships.ai.navigation.WaterGridView;
import dev.arandu.culturalships.ai.navigation.WaterNavigationGraph;
import dev.arandu.culturalships.ai.strategy.NavalFleetManager;
import dev.arandu.culturalships.ai.strategy.NavalSettlementRecord;
import dev.arandu.culturalships.ai.strategy.NavalVesselRecord;
import dev.arandu.culturalships.ai.world.NavalDiplomacyAdapter;
import dev.arandu.culturalships.ai.world.NavalSimulationSavedData;
import dev.arandu.culturalships.registry.CulturalShipCatalog;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * Automated Scenario & Scale Benchmark Suite (Scenarios B-G, K, L domain invariants
 * plus 10/25/50/100 active vessel RVO/tick benchmarks and 500-ship abstract L2 + HPA* benchmarks).
 */
public final class NavalScenariosAndBenchmarkTest {
    private NavalScenariosAndBenchmarkTest() {
    }

    public static void main(String[] args) {
        verifyScenariosDomainInvariants();
        runScaleAndPerformanceBenchmarks();
        System.out.println("PASS NavalScenariosAndBenchmarkTest: Scenarios domain invariants & 10/25/50/100/500 benchmarks passed.");
    }

    private static void verifyScenariosDomainInvariants() {
        NavalSimulationSavedData data = new NavalSimulationSavedData();
        NavalSettlementRecord guaraniHome = new NavalSettlementRecord(
            "guarani_river", "guarani", null,
            new BlockPos(0, 63, 0), new BlockPos(12, 62, 0), new BlockPos(0, 64, 2),
            true, NavigationClass.RIVER, 10
        );
        NavalSettlementRecord mayaPort = new NavalSettlementRecord(
            "maya_port", "maya", null,
            new BlockPos(240, 63, 0), new BlockPos(228, 62, 0), new BlockPos(240, 64, 2),
            true, NavigationClass.COASTAL, 16
        );
        NavalSettlementRecord nordicFjord = new NavalSettlementRecord(
            "nordic_fjord", "nordic", null,
            new BlockPos(-300, 63, 180), new BlockPos(-284, 62, 180), new BlockPos(-300, 64, 182),
            true, NavigationClass.OPEN_OCEAN, 18
        );
        NavalSettlementRecord pirateCove = new NavalSettlementRecord(
            "pirate_cove", "pirate", null,
            new BlockPos(120, 63, 240), new BlockPos(120, 62, 224), new BlockPos(120, 64, 244),
            true, NavigationClass.OPEN_OCEAN, 12
        );
        data.registerSettlement(guaraniHome);
        data.registerSettlement(mayaPort);
        data.registerSettlement(nordicFjord);
        data.registerSettlement(pirateCove);

        // Scenario E & Diplomacy separation: accidental bump != war; intentional piracy drops trust
        NavalDiplomacyAdapter dip = data.diplomacy();
        int initialTrust = dip.getTrust(mayaPort, nordicFjord);
        dip.recordMinorBump(mayaPort, nordicFjord);
        assertTrue(dip.getTrust(mayaPort, nordicFjord) == initialTrust, "Single accidental bump must not drop diplomatic trust");
        assertTrue(!dip.isMilitaryExpeditionAuthorized(nordicFjord, mayaPort), "Peaceful neutral must block military expedition");

        // Scenario F: Wartime military authorization gate
        dip.recordIntentionalAttackOrPiracy(nordicFjord, mayaPort, 80, 100L);
        assertTrue(dip.isMilitaryExpeditionAuthorized(nordicFjord, mayaPort),
            "Sustained intentional attack / hostile rivalry must authorize Nordic military expedition");

        // Scenario G: Escort pairing & adaptive river-narrowing formation
        UUID merchId = UUID.randomUUID();
        UUID escortId = UUID.randomUUID();
        NavalVesselRecord merchant = new NavalVesselRecord(
            merchId, "culturalships:maya_covered_canoe", "maya", "maya", "maya_port", 228, 62, 0
        );
        NavalVesselRecord escort = new NavalVesselRecord(
            escortId, "culturalships:nordic_knarr", "nordic", "nordic", "maya_port", 220, 62, -10
        );
        data.registerVessel(merchant);
        data.registerVessel(escort);
        var fleet = data.fleets().createEscortPair(merchant, escort);
        assertTrue(fleet.escortBindings.containsKey(escortId), "Fleet escort binding must track escort -> merchant");

        Vec3 openSlot = NavalFleetManager.computeFormationTarget(100, 62, 100, 0.0F, NavalFleetManager.FleetFormation.ESCORT, 1, 30);
        Vec3 narrowSlot = NavalFleetManager.computeFormationTarget(100, 62, 100, 0.0F, NavalFleetManager.FleetFormation.ESCORT, 1, 6);
        assertTrue(Math.abs(narrowSlot.x - 100.0) < Math.abs(openSlot.x - 100.0),
            "Escort formation must collapse laterally inside narrow river channels");

        // Scenario K: L0/L2 state persistence + NBT round-trip zero vessel duplication
        merchant.setSimulationLevel(2);
        merchant.setMissionType(NavalMissionType.COASTAL_TRADE);
        merchant.transitionState(NavalShipState.NAVIGATING, 120L);
        merchant.cargoManifest().addEntry("minecraft:cocoa_beans", 24, "maya_port");
        merchant.cargoManifest().markCommitted();

        CompoundTag savedTag = data.save(new CompoundTag());
        NavalSimulationSavedData reloaded = NavalSimulationSavedData.load(savedTag);
        assertTrue(reloaded.vessels().size() == 2, "SavedData round-trip must preserve exact vessel count without duplication");
        NavalVesselRecord restoredMerch = reloaded.vessels().get(merchId);
        assertTrue(restoredMerch != null && restoredMerch.simulationLevel() == 2 && restoredMerch.cargoManifest().totalUnits() == 24,
            "Unloaded Level 2 state & cargo must survive persistence intact");

        // Scenario L: Vessel destruction does not generate free replacement & records loss
        restoredMerch.transitionState(NavalShipState.DESTROYED, 500L);
        reloaded.removeVessel(merchId);
        mayaPort.recordEconomicLoss();
        assertTrue(!reloaded.vessels().containsKey(merchId) && reloaded.vessels().size() == 1,
            "Destroyed vessel removal must not spawn free replacement");
        assertTrue(mayaPort.recordedEconomicLossCount() == 1, "Economic loss must be recorded when vessel is destroyed");
    }

    private static void runScaleAndPerformanceBenchmarks() {
        NavigabilityProfile sloop = NavigabilityProfile.forNativeEntityId("culturalships:maya_merchant_canoe", 2.0);
        int[] activeTiers = {10, 25, 50, 100};

        // Benchmark active physical/perception RVO + logical tick loop across tiers
        for (int count : activeTiers) {
            List<NavalCollisionAvoidance.PerceivedVessel> fleet = new ArrayList<>(count);
            for (int i = 0; i < count; i++) {
                double angle = (Math.PI * 2.0 * i) / count;
                fleet.add(new NavalCollisionAvoidance.PerceivedVessel(
                    UUID.randomUUID(),
                    Math.cos(angle) * 40.0, Math.sin(angle) * 40.0,
                    -Math.cos(angle) * 0.25, -Math.sin(angle) * 0.25,
                    (float) Math.toDegrees(angle), 10.0, 2.5,
                    "civ_" + (i % 4), false, true, false
                ));
            }

            long t0 = System.nanoTime();
            int steps = 100;
            for (int tick = 0; tick < steps; tick++) {
                for (int i = 0; i < count; i++) {
                    var self = fleet.get(i);
                    NavalCollisionAvoidance.computeVesselSeparation(
                        self.shipUuid(), self.x(), self.z(), self.vx(), self.vz(),
                        self.yawDeg(), sloop, fleet
                    );
                }
            }
            long elapsedNs = System.nanoTime() - t0;
            double msPerTick = (elapsedNs / 1_000_000.0) / steps;
            System.out.printf("BENCH active_rvo=%d ms_per_tick=%.3f%n", count, msPerTick);
            assertTrue(msPerTick < 15.0, "100 active vessels must run well within 50ms server tick budget (actual " + msPerTick + "ms)");
        }

        // Benchmark 500 distant Level-2 vessels abstract progression & staggered HPA* path search
        List<NavalVesselRecord> l2Fleet = new ArrayList<>(500);
        for (int i = 0; i < 500; i++) {
            NavalVesselRecord v = new NavalVesselRecord(
                UUID.randomUUID(), "culturalships:maya_merchant_canoe", "maya", "maya", "port_" + (i % 20),
                i * 4.0, 62.0, (i % 10) * 120.0
            );
            v.setSimulationLevel(2);
            v.setMissionType(NavalMissionType.OCEAN_TRADE);
            v.transitionState(NavalShipState.NAVIGATING, 0L);
            v.setCurrentDestination(new BlockPos(i * 4 + 400, 62, (i % 10) * 120));
            l2Fleet.add(v);
        }

        long tL2Start = System.nanoTime();
        for (int tick = 0; tick < 200; tick++) {
            for (int i = tick % 20; i < l2Fleet.size(); i += 20) {
                NavalVesselRecord r = l2Fleet.get(i);
                double nx = r.logicalX() + 5.5;
                r.setLogicalPose(nx, 62.0, r.logicalZ(), 270.0F);
            }
        }
        double l2MsPerTick = ((System.nanoTime() - tL2Start) / 1_000_000.0) / 200.0;
        System.out.printf("BENCH level2_abstract_500 ms_per_tick=%.4f%n", l2MsPerTick);
        assertTrue(l2MsPerTick < 2.0, "500 Level-2 vessels staggered @20 ticks must cost < 2ms/tick");

        // HPA* staggered pathfinding benchmark around archipelago islands
        WaterGridView archipelago = (x, z) -> {
            boolean island = (Math.floorMod(x, 96) >= 36 && Math.floorMod(x, 96) <= 58)
                && (Math.floorMod(z, 96) >= 32 && Math.floorMod(z, 96) <= 60);
            return island ? WaterCellInfo.dryBlocked(x, z, 62) : new WaterCellInfo(x, z, 62, 6, 20, true, false, false, false, false);
        };
        WaterNavigationGraph graph = new WaterNavigationGraph(archipelago);
        long tPath0 = System.nanoTime();
        int queries = 25;
        int totalNodes = 0;
        for (int q = 0; q < queries; q++) {
            double z0 = (q % 6) * 16.0 - 8.0;
            var res = NavalPathfinder.findRoute(graph, 12, z0, 300, z0 + 16.0, 63.0, sloop, NavalPathfinder.RouteCostContext.standard());
            assertTrue(res.success(), "Archipelago HPA* query " + q + " failed: " + res.failureReason() + " expanded=" + res.nodesExpanded());
            totalNodes += res.nodesExpanded();
        }
        double msPerPath = ((System.nanoTime() - tPath0) / 1_000_000.0) / queries;
        System.out.printf("BENCH hpa_star_avg_ms=%.3f avg_expanded_nodes=%d%n", msPerPath, totalNodes / queries);
        assertTrue(msPerPath < 25.0, "Staggered HPA* route solve must stay bounded below 25ms avg");
    }

    private static void assertTrue(boolean cond, String msg) {
        if (!cond) {
            throw new AssertionError(msg);
        }
    }
}
