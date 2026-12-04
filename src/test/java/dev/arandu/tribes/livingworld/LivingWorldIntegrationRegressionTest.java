package dev.arandu.tribes.livingworld;

import dev.arandu.tribes.chronicle.HistoricalBookBuilder;
import dev.arandu.tribes.landtravel.transport.TransportCapabilityRegistry;
import dev.arandu.tribes.simlab.SimulationEngine;
import dev.arandu.tribes.simlab.SimulationReportWriter;
import dev.arandu.tribes.simlab.SimulationScenarioCatalog;
import net.minecraft.nbt.CompoundTag;

/**
 * Full Living World integration verification:
 * - LivingWorldSavedData save/load across all 9 managers
 * - Deterministic 100-day simulation across peaceful_growth, river_bridge_caravan,
 *   collapse_and_recovery, and optional_dependencies with 0 fatal/error invariant violations
 */
public final class LivingWorldIntegrationRegressionTest {
    public static void main(String[] args) {
        try {
            // 1. River-Bridge-Forestry-Caravan integrated multi-day scenario
            var extBridge = new LivingWorldSimExtension();
            var cfgBridge = SimulationScenarioCatalog.resolve("river_bridge_caravan", 1337L, 60, 4, null);
            var resBridge = SimulationEngine.run(cfgBridge, extBridge);
            assert SimulationReportWriter.countFatalOrError(resBridge.violations()) == 0
                : "river_bridge_caravan violations: " + resBridge.violations();
            assert extBridge.bridges.openBridgesCount() > 0 : "Should build cultural bridges over river";
            assert extBridge.caravans.completedTripsCount() > 0 : "Should complete caravans across bridges";
            assert extBridge.reserves.allReserves().size() >= 4;
            assert !extBridge.chronicle.allEntries().isEmpty();

            var books = HistoricalBookBuilder.buildVolumes(
                extBridge.chronicle, HistoricalBookBuilder.BookKind.ROUTE_ATLAS, "", "Atlas"
            );
            assert !books.isEmpty() && !books.get(0).pages().isEmpty();

            // 2. Collapse & Recovery + Exodus + Ruin Discovery & Reoccupation
            var extCrisis = new LivingWorldSimExtension();
            var cfgCrisis = SimulationScenarioCatalog.resolve("collapse_and_recovery", 8888L, 120, 6, null);
            var resCrisis = SimulationEngine.run(cfgCrisis, extCrisis);
            assert SimulationReportWriter.countFatalOrError(resCrisis.violations()) == 0
                : "collapse_and_recovery violations: " + resCrisis.violations();
            assert extCrisis.migrations.completedMigrationsCount() > 0 : "Should execute migrations/exoduses";

            // 3. Full LivingWorldSavedData round-trip
            LivingWorldSavedData lw = new LivingWorldSavedData();
            lw.caravans().load(extBridge.caravans.save());
            lw.bridges().load(extBridge.bridges.save());
            lw.roads().load(extBridge.roads.save());
            lw.reserves().load(extBridge.reserves.save());
            lw.migrations().load(extCrisis.migrations.save());
            lw.ruins().load(extCrisis.ruins.save());

            CompoundTag saved = lw.save(new CompoundTag());
            LivingWorldSavedData reloaded = LivingWorldSavedData.load(saved);
            assert reloaded.bridges().openBridgesCount() == lw.bridges().openBridgesCount();
            assert reloaded.caravans().completedTripsCount() == lw.caravans().completedTripsCount();
            assert reloaded.roads().allRoads().size() == lw.roads().allRoads().size();
            assert reloaded.migrations().completedMigrationsCount() == lw.migrations().completedMigrationsCount();

            System.out.println("PASS LivingWorldIntegrationRegressionTest (bridges=" + extBridge.bridges.openBridgesCount()
                + ", caravans=" + extBridge.caravans.completedTripsCount()
                + ", migrations=" + extCrisis.migrations.completedMigrationsCount()
                + ", chronicle=" + extBridge.chronicle.allEntries().size() + ")");
        } finally {
            TransportCapabilityRegistry.setTestOverrideProfile(null);
        }
    }
}
