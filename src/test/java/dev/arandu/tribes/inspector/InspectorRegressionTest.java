package dev.arandu.tribes.inspector;

import dev.arandu.tribes.events.DomainEvent;
import dev.arandu.tribes.events.DomainEventType;
import dev.arandu.tribes.events.GlobalEventBus;
import dev.arandu.tribes.living.SettlementRecord;
import dev.arandu.tribes.living.SettlementRequestSystem;
import dev.arandu.tribes.living.SettlementWorkOrderManager;
import net.minecraft.core.BlockPos;

import java.util.List;
import java.util.Map;

/**
 * Standalone verification for Phase 4 Simulation Inspector:
 * - Structured decision factor explanations & blocking reasons
 * - Tabbed overview/needs/economy/construction/population/defense/events/performance reports
 * - Spatial overlay snapshot across layers
 */
public final class InspectorRegressionTest {
    public static void main(String[] args) {
        SimulationInspectorRegistry reg = new SimulationInspectorRegistry();
        SettlementWorkOrderManager wos = new SettlementWorkOrderManager();
        SettlementRequestSystem reqs = new SettlementRequestSystem();
        GlobalEventBus bus = new GlobalEventBus();

        SettlementRecord s = new SettlementRecord(
            "guarani_river_1", "minecraft:overworld", "guarani", "guarani",
            "river_village", 0L, new BlockPos(120, 65, -40), 56, 14, 77L
        );
        s.mirroredPhysicalStock.put("minecraft:bread", 24);
        s.roadNodes.add(new BlockPos(120, 65, -40));
        s.roadNodes.add(new BlockPos(136, 65, -40));

        reg.recordDecision(new DecisionExplanation(
            2400L, DecisionExplanation.Domain.WORK_ORDER, s.settlementId, "wo_house_1",
            "Evaluate housing expansion", "WAITING_MATERIALS", "missing:minecraft:oak_planks",
            Map.of("pop", 14.0, "housingCap", 12.0, "shortfall", 2.0),
            List.of("BUILD_HOUSE", "EXPAND_FARM")
        ));
        reg.recordPerf(2400L, "living_tick", 0.84, 1);

        bus.publish(DomainEvent.confirmed(DomainEventType.SETTLEMENT_FOUNDED, 100L, "living")
            .settlementId(s.settlementId).civilizationId("guarani").build());
        bus.drainTick();

        List<String> overview = reg.buildSettlementReport(s, wos, reqs, bus, "overview");
        List<String> economy = reg.buildSettlementReport(s, wos, reqs, bus, "economy");
        List<String> events = reg.buildSettlementReport(s, wos, reqs, bus, "events");
        List<String> perf = reg.buildSettlementReport(s, wos, reqs, bus, "performance");

        assert overview.stream().anyMatch(l -> l.contains("Evaluate housing expansion"));
        assert economy.stream().anyMatch(l -> l.contains("minecraft:bread = 24"));
        assert events.stream().anyMatch(l -> l.contains("SETTLEMENT_FOUNDED"));
        assert perf.stream().anyMatch(l -> l.contains("Samples=1"));

        SpatialOverlaySnapshot overlay = SpatialOverlaySnapshot.captureSettlements(List.of(s), 2400L);
        assert overlay.byLayer(SpatialOverlaySnapshot.Layer.TERRITORY_AND_PERIMETER).size() == 1;
        assert overlay.byLayer(SpatialOverlaySnapshot.Layer.BUILT_ROADS_AND_BRIDGES).size() == 1;
        System.out.println("PASS InspectorRegressionTest (overview/economy/events/perf/overlay)");
    }
}
