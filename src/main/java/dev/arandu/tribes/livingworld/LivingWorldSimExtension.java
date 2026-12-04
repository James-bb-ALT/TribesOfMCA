package dev.arandu.tribes.livingworld;

import dev.arandu.tribes.cartography.CartographerManager;
import dev.arandu.tribes.chronicle.WorldChronicle;
import dev.arandu.tribes.infrastructure.CulturalBridgePlanner;
import dev.arandu.tribes.infrastructure.ResourceReserveManager;
import dev.arandu.tribes.infrastructure.RoadDevelopmentPlanner;
import dev.arandu.tribes.landtravel.CaravanManager;
import dev.arandu.tribes.landtravel.TravelingMerchantRegistry;
import dev.arandu.tribes.landtravel.transport.TransportCapabilityRegistry;
import dev.arandu.tribes.migration.MigrationManager;
import dev.arandu.tribes.ruins.RuinLifecycleManager;
import dev.arandu.tribes.simlab.SimWorldSpi;
import dev.arandu.tribes.simlab.SimulationClock;
import dev.arandu.tribes.simlab.SimulationEngine;
import dev.arandu.tribes.simlab.SimulationScenarioCatalog;

/**
 * Connects the Headless Simulation Lab directly to the unified Living World subsystems.
 */
public final class LivingWorldSimExtension implements SimulationEngine.LivingWorldStepExtension {
    public final WorldChronicle chronicle = new WorldChronicle();
    public final CaravanManager caravans = new CaravanManager();
    public final TravelingMerchantRegistry travelers = new TravelingMerchantRegistry();
    public final CartographerManager cartographers = new CartographerManager();
    public final RoadDevelopmentPlanner roads = new RoadDevelopmentPlanner();
    public final CulturalBridgePlanner bridges = new CulturalBridgePlanner();
    public final ResourceReserveManager reserves = new ResourceReserveManager();
    public final MigrationManager migrations = new MigrationManager();
    public final RuinLifecycleManager ruins = new RuinLifecycleManager();

    private boolean initialized = false;

    @Override
    public void onDayStep(
        SimulationScenarioCatalog.ScenarioConfig config,
        SimWorldSpi.HeadlessWorld world,
        SimulationClock clock,
        int day
    ) {
        if (!initialized) {
            chronicle.attachToEventBus(world.eventBus());
            TransportCapabilityRegistry.setTestOverrideProfile(config.optionalMods());
            initialized = true;
        }
        // Step in 4 phases across the day for realistic caravan, bridge, forestry & ruin evolution
        for (int p = 0; p < 4; p++) {
            long stepTick = Math.max(0L, clock.nowTick() - (3 - p) * 6000L);
            LivingWorldCoordinator.stepWorldSystems(
                world, world, world, chronicle,
                caravans, travelers, cartographers,
                roads, bridges, reserves, migrations, ruins,
                6000L, stepTick, config.crisisCollapseMode()
            );
        }
    }

    @Override public int activeCaravans() { return caravans.activeCount(); }
    @Override public int completedRoutes() { return roads.allRoads().size(); }
    @Override public int builtBridges() { return bridges.openBridgesCount(); }
    @Override public int migrationsCount() { return migrations.completedMigrationsCount(); }

    public static SimulationEngine.LivingWorldStepExtension factory() {
        return new LivingWorldSimExtension();
    }
}
