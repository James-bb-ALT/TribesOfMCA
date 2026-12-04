package dev.arandu.tribes.infrastructure;

import dev.arandu.tribes.cartography.CartographerManager;
import dev.arandu.tribes.cartography.DouglasPeuckerSimplifier;
import dev.arandu.tribes.cartography.SurveyedObstacle;
import dev.arandu.tribes.chronicle.WorldChronicle;
import dev.arandu.tribes.events.DomainEvent;
import dev.arandu.tribes.events.DomainEventType;
import dev.arandu.tribes.landtravel.CaravanManager;
import dev.arandu.tribes.landtravel.CaravanRecord;
import dev.arandu.tribes.landtravel.LandRouteGraph;
import dev.arandu.tribes.living.SettlementRecord;
import dev.arandu.tribes.simlab.SimWorldSpi;
import net.minecraft.core.BlockPos;

import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * End-to-end verification of Sec 106 Integrated River-Bridge-Forestry-Caravan Pipeline:
 * 1. Settlements A and B separated by unbridged wide river; heavy wagons blocked
 * 2. Itinerant cartographer discovers obstacle + forestry site
 * 3. Settlement harvests physical wood sustainably & quarries stone -> WorkCamp -> builds parametric Cultural Bridge
 *    preserving river naval clearance
 * 4. Road evolves 1->2->3->4 via traffic, caravans cross bridge physically reserving & delivering cargo,
 *    and Chronicle records confirmed history.
 */
public final class TravelAndInfrastructureRegressionTest {
    public static void main(String[] args) {
        SimWorldSpi.HeadlessWorld world = new SimWorldSpi.HeadlessWorld(777L, "minecraft:overworld", false, true);
        WorldChronicle chronicle = new WorldChronicle();
        chronicle.attachToEventBus(world.eventBus());

        SettlementRecord west = new SettlementRecord(
            "west_nordic", "minecraft:overworld", "nordic", "nordic",
            "river_hold", 0L, new BlockPos(-100, 66, 0), 56, 12, 11L
        );
        SettlementRecord east = new SettlementRecord(
            "east_hausa", "minecraft:overworld", "hausa", "hausa",
            "river_market", 0L, new BlockPos(100, 66, 0), 56, 12, 22L
        );
        west.mirroredPhysicalStock.put("minecraft:bread", 32);
        west.mirroredPhysicalStock.put("minecraft:emerald", 20);
        world.put(west);
        world.put(east);

        // 1. Cartographer explores across x=[-14, +14] river
        CartographerManager carto = new CartographerManager();
        var mission = carto.launchExploration(west, east.centerPos, CartographerManager.Specialization.EXPEDITION_NAVIGATOR, 0L);
        assert mission != null;
        for (int t = 1; t <= 40; t++) {
            carto.stepMissions(world, world, world, chronicle, 200L, t * 200L);
            world.eventBus().drainTick();
        }
        assert mission.completed : "Cartographer should complete outbound + return survey";
        var blockingRiver = carto.findBlockingRiverBetween(west.centerPos, east.centerPos);
        assert blockingRiver != null : "Cartographer should detect WIDE_RIVER obstacle";

        // Validate Douglas-Peucker never cuts across unresolved obstacle
        List<BlockPos> rawLine = List.of(west.centerPos, new BlockPos(0, 65, 6), east.centerPos);
        List<BlockPos> simplified = DouglasPeuckerSimplifier.simplify(rawLine, 12.0, carto.knownObstacles());
        assert simplified.size() == 3 : "Douglas-Peucker must keep deflection near unresolved river obstacle";

        // 2. Heavy wagon blocked BEFORE bridge
        CaravanManager caravans = new CaravanManager();
        var blocked = caravans.dispatchCaravan(
            west, east, CaravanRecord.CaravanKind.TRADE,
            Map.of("minecraft:bread", 20), null, null, world, world.eventBus(), 9000L
        );
        assert blocked == null : "Heavy caravan should not magically teleport across unbridged wide river";

        // 3. Sustainable forestry & quarry + Work Camp + Cultural Parametric Bridge
        ResourceReserveManager eco = new ResourceReserveManager();
        var forest = eco.designateReserve(west, ResourceReserveManager.ReserveKind.FORESTRY_AREA, new BlockPos(-60, 66, 30), 20, world.eventBus(), 9100L);
        var quarry = eco.designateReserve(west, ResourceReserveManager.ReserveKind.QUARRY_SITE, new BlockPos(-70, 66, -20), 20, world.eventBus(), 9100L);
        eco.deployWorkCamp(west, "camp_bridge_1", "bridge_and_logging", new BlockPos(-20, 65, 0), world.eventBus(), 9200L);

        int logsHarvested = eco.executeForestryCycle(west, forest, 10, world.eventBus(), 9300L);
        int stoneHarvested = eco.extractStoneCycle(west, quarry, 8, 9300L);
        assert logsHarvested == 50 && stoneHarvested == 48;
        // Sustainable retention: 20 - 10 = 10 >= 30% canopy & 10 saplings pending
        assert forest.remainingUnits >= 6 && forest.pendingSaplings == 10;

        CulturalBridgePlanner bridges = new CulturalBridgePlanner();
        String corridorId = LandRouteGraph.canonicalRouteId(west.settlementId, east.settlementId);
        var bridge = bridges.planBridgeIfJustified(
            west, east, corridorId, new BlockPos(0, 65, 0), 28, 4, world.eventBus(), 9400L
        );
        assert bridge != null && bridge.navalClearanceBlocks >= 6 : "Nordic bridge must honor >=6 block naval clearance";

        for (int step = 0; step < bridge.totalModules + 4; step++) {
            boolean done = bridges.stepBridgeConstruction(bridge, west, world.eventBus(), 9500L + step * 100L);
            if (done) break;
        }
        assert bridge.state == CulturalBridgePlanner.BridgeState.OPEN_FOR_CARTS;
        blockingRiver.resolvedByInfrastructure = true;
        eco.dismantleWorkCamp("camp_bridge_1", world.eventBus(), 12000L);

        // 4. Road evolution & Heavy Caravan crossing opened bridge
        RoadDevelopmentPlanner roads = new RoadDevelopmentPlanner();
        for (int u = 0; u < 20; u++) {
            roads.recordTraffic(corridorId, west.settlementId, east.settlementId, "nordic", 12100L + u * 50L, world.eventBus());
        }
        assert roads.allRoads().iterator().next().stage == RoadDevelopmentPlanner.RoadStage.BUILT_ROAD;

        var activeCaravan = caravans.dispatchCaravan(
            west, east, CaravanRecord.CaravanKind.TRADE,
            Map.of("minecraft:bread", 20), bridge.centerPos, bridge.bridgeId, world, world.eventBus(), 13500L
        );
        assert activeCaravan != null : "Caravan should launch now that Cultural Bridge is open";
        assert activeCaravan.plannedLegs.stream().anyMatch(l -> l.mode() == LandRouteGraph.LegMode.BRIDGE_CROSSING);

        for (int t = 0; t < 60; t++) {
            caravans.stepAll(world, chronicle, 200L, 13600L + t * 200L);
        }
        world.eventBus().drainTick();

        assert activeCaravan.state == CaravanRecord.CaravanState.COMPLETED;
        assert east.mirroredPhysicalStock.getOrDefault("minecraft:bread", 0) == 20 : "Destination must receive exact bread cargo";
        assert west.mirroredPhysicalStock.getOrDefault("minecraft:bread", 0) == 12 : "Origin stock must reflect exact withdrawal";
        assert chronicle.allEntries().stream().anyMatch(e -> e.eventType == DomainEventType.BRIDGE_OPENED);
        assert chronicle.allEntries().stream().anyMatch(e -> e.eventType == DomainEventType.CARAVAN_ARRIVED);
        System.out.println("PASS TravelAndInfrastructureRegressionTest (Sec 106 full river-bridge-forestry-caravan pipeline)");
    }
}
