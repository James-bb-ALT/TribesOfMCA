package dev.arandu.tribes.ruins;

import dev.arandu.tribes.chronicle.WorldChronicle;
import dev.arandu.tribes.events.DomainEventType;
import dev.arandu.tribes.living.SettlementRecord;
import dev.arandu.tribes.living.SettlementStructureRegistry;
import dev.arandu.tribes.migration.MigrationManager;
import dev.arandu.tribes.migration.MigrationRecord;
import dev.arandu.tribes.simlab.SimWorldSpi;
import net.minecraft.core.BlockPos;

import java.util.List;
import java.util.UUID;

/**
 * Standalone verification for Phases 10 & 11:
 * - Crisis Exodus & Multicultural Migration conserve exact population and preserve MCA IDs
 * - Ruined settlement goes through gradual decay while retaining real historical origin
 * - Discovery -> Reoccupation -> Progressive Repair recovers settlement to RECOVERED state
 */
public final class MigrationAndRuinsRegressionTest {
    public static void main(String[] args) {
        SimWorldSpi.HeadlessWorld world = new SimWorldSpi.HeadlessWorld(555L, "minecraft:overworld", false, false);
        WorldChronicle chron = new WorldChronicle();
        chron.attachToEventBus(world.eventBus());

        SettlementRecord origin = new SettlementRecord(
            "fallen_maya", "minecraft:overworld", "maya", "maya",
            "jungle_city", 0L, new BlockPos(-300, 68, 200), 56, 8, 1L
        );
        origin.structures.put(new SettlementStructureRegistry.StructureRecord(
            "temple_1", "tribesofmca:maya_temple", origin.centerPos, new BlockPos(9, 8, 9),
            0, 0, "civic", "maya", 1, SettlementStructureRegistry.StructureCategory.CIVIC, 4, 16, true
        ));
        origin.foodDaysEstimate = 0;

        SettlementRecord host = new SettlementRecord(
            "safe_nordic", "minecraft:overworld", "nordic", "nordic",
            "fjord_port", 0L, new BlockPos(240, 65, 200), 56, 10, 2L
        );
        host.structures.put(new SettlementStructureRegistry.StructureRecord(
            "longhouse_1", "tribesofmca:nordic_hall", host.centerPos, new BlockPos(11, 8, 9),
            0, 0, "residential", "nordic", 1, SettlementStructureRegistry.StructureCategory.RESIDENTIAL, 24, 32, true
        ));
        host.foodDaysEstimate = 8;

        world.put(origin);
        world.put(host);

        MigrationManager mig = new MigrationManager();
        RuinLifecycleManager ruins = new RuinLifecycleManager();
        ruins.getOrCreateHistory(origin);

        // 1. Crisis exodus of all 8 residents preserves exact IDs
        List<UUID> evacuees = List.of(
            UUID.randomUUID(), UUID.randomUUID(), UUID.randomUUID(), UUID.randomUUID(),
            UUID.randomUUID(), UUID.randomUUID(), UUID.randomUUID(), UUID.randomUUID()
        );
        var exodus = mig.negotiateAndStartMigration(
            origin, host, MigrationRecord.MigrationType.EXODUS_GROUP, evacuees, "famine", world.eventBus(), 1000L
        );
        assert exodus != null;
        assert origin.population == 0 : "Origin population deducted atomically upon exodus departure";

        for (int t = 1; t <= 40; t++) {
            mig.stepAll(world, chron, 400L, 1000L + t * 400L);
            ruins.stepLifecycleAndDecay(origin, world.workOrders(), world.eventBus(), 1000L + t * 400L);
            world.eventBus().drainTick();
        }

        // Exact conservation: 10 + 8 = 18
        assert host.population == 18 : "Host must integrate all 8 evacuees without loss or duplication";
        assert host.residentNpcIds.containsAll(evacuees) : "Original MCA UUIDs must be preserved!";
        assert mig.culturalMinorities(host.settlementId).getOrDefault("maya", 0) == 8;
        assert origin.ruinState && origin.decayScore >= 85.0;
        assert ruins.getOrCreateHistory(origin).lifecycleState == RuinLifecycleManager.SettlementLifecycleState.HISTORICAL_RUIN;
        assert ruins.getOrCreateHistory(origin).peakPopulation == 8;

        // 2. Explorer discovers ruin -> Pioneers reoccupy -> Progressive reconstruction
        assert ruins.markDiscoveredByExplorer(origin, host.settlementId, world.eventBus(), 20000L);
        assert ruins.reoccupyRuin(origin, 4, "nordic", world.eventBus(), 21000L);
        for (int r = 1; r <= 20; r++) {
            ruins.stepLifecycleAndDecay(origin, world.workOrders(), world.eventBus(), 21000L + r * 400L);
        }
        world.eventBus().drainTick();

        assert !origin.ruinState && origin.decayScore <= 5.0;
        assert ruins.getOrCreateHistory(origin).lifecycleState == RuinLifecycleManager.SettlementLifecycleState.RECOVERED;
        assert chron.allEntries().stream().anyMatch(e -> e.eventType == DomainEventType.SETTLEMENT_BECAME_MULTICULTURAL);
        assert chron.allEntries().stream().anyMatch(e -> e.eventType == DomainEventType.RUIN_DISCOVERED);
        assert chron.allEntries().stream().anyMatch(e -> e.eventType == DomainEventType.SETTLEMENT_REOCCUPIED);
        System.out.println("PASS MigrationAndRuinsRegressionTest (exodus/conservation/multicultural/ruins/reoccupation)");
    }
}
