package dev.arandu.tribes.simlab;

import dev.arandu.tribes.events.DomainEvent;
import dev.arandu.tribes.living.SettlementDevelopmentPlanner;
import dev.arandu.tribes.living.SettlementEnums;
import dev.arandu.tribes.living.SettlementRecord;
import dev.arandu.tribes.living.SettlementWorkOrder;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.*;

/**
 * Deterministic Headless Simulation Engine driving real Tribes Living Settlements, Request System,
 * Work Orders, Event Bus, and (as Phases 4-11 come online) Living World hooks across days/years.
 */
public final class SimulationEngine {
    public interface LivingWorldStepExtension {
        void onDayStep(
            SimulationScenarioCatalog.ScenarioConfig config,
            SimWorldSpi.HeadlessWorld world,
            SimulationClock clock,
            int day
        );

        default int activeCaravans() { return 0; }
        default int completedRoutes() { return 0; }
        default int builtBridges() { return 0; }
        default int migrationsCount() { return 0; }
    }

    private SimulationEngine() {}

    public static SimulationReportWriter.SimulationResult run(
        SimulationScenarioCatalog.ScenarioConfig cfg
    ) {
        return run(cfg, null);
    }

    public static SimulationReportWriter.SimulationResult run(
        SimulationScenarioCatalog.ScenarioConfig cfg,
        LivingWorldStepExtension extension
    ) {
        long startAll = System.nanoTime();
        SimulationClock clock = new SimulationClock(0L);
        SimWorldSpi.HeadlessWorld world = SimulationScenarioCatalog.bootstrapWorld(cfg);

        List<SimulationReportWriter.DayMetricRow> dailyMetrics = new ArrayList<>(cfg.days() + 1);
        List<InvariantChecker.InvariantViolation> violations = new ArrayList<>();
        List<Double> stepTimesMs = new ArrayList<>(cfg.days());

        // Subscribe collector to confirm bus events without mutating simulation
        List<DomainEvent> recordedEvents = new ArrayList<>();
        world.eventBus().subscribe("simlab_recorder", dev.arandu.tribes.events.GlobalEventBus.SubscriberMode.ALL,
            ev -> true, recordedEvents::add);

        for (int day = 1; day <= cfg.days(); day++) {
            long stepStart = System.nanoTime();
            // Advance 24,000 ticks in 4 realistic LOD strategic checkpoints per simulated day
            for (int phase = 0; phase < 4; phase++) {
                clock.advanceTicks(SimulationClock.TICKS_PER_DAY / 4L);
                long nowTick = clock.nowTick();
                for (SettlementRecord s : world.all()) {
                    SettlementDevelopmentPlanner.simulateStrategicLod2Step(
                        s, world.workOrders(), world.requests(), world.all(), nowTick
                    );
                    world.requests().processSettlementRequests(s, world.workOrders(), world.all(), nowTick);

                    // Headless settlement progress step: consume available materials for READY/ACTIVE orders
                    for (SettlementWorkOrder wo : world.workOrders().activeForSettlement(s.settlementId)) {
                        if (wo.state == SettlementEnums.WorkOrderState.APPROVED
                            || wo.state == SettlementEnums.WorkOrderState.IN_PROGRESS
                            || wo.state == SettlementEnums.WorkOrderState.WAITING_RESOURCES
                            || wo.state == SettlementEnums.WorkOrderState.PLANNED) {
                            wo.completedSteps = Math.min(Math.max(1, wo.totalSteps), wo.completedSteps + 4);
                            if (wo.completedSteps >= Math.max(1, wo.totalSteps)) {
                                SettlementDevelopmentPlanner.completeOrderInModel(s, wo, nowTick);
                                dev.arandu.tribes.events.LivingEventPublishers.publishOrderCompleted(
                                    world.eventBus(), s, wo.type, wo.orderId, wo.location, nowTick
                                );
                            }
                        }
                    }

                    // Realistic daily production & consumption cycle
                    if (phase == 0 && !s.ruinState) {
                        int foodProd = Math.max(2, s.cropsCount / (cfg.scarcityBias() ? 3 : 2));
                        int woodProd = cfg.scarcityBias() ? 1 : 4;
                        world.addStock(s.settlementId, "minecraft:bread", foodProd);
                        world.addStock(s.settlementId, "minecraft:oak_planks", woodProd);
                        int consumption = Math.max(1, s.population / 5);
                        world.consumeStock(s.settlementId, "minecraft:bread", consumption);
                    }
                    s.lastSimulatedTick = nowTick;
                }
                world.eventBus().drainUpTo(256);
            }
            world.workOrders().pruneCompletedOlderThan(clock.nowTick(), 48000L);
            world.requests().pruneTerminalOlderThan(clock.nowTick(), 48000L);

            if (extension != null) {
                extension.onDayStep(cfg, world, clock, day);
                world.eventBus().drainUpTo(256);
            }

            boolean doRoundTrip = (day == 1 || day == cfg.days() || day % 50 == 0);
            violations.addAll(InvariantChecker.checkWorld(world, clock.nowTick(), doRoundTrip));

            double stepMs = (System.nanoTime() - stepStart) / 1_000_000.0;
            stepTimesMs.add(stepMs);

            int activeSet = 0, ruinedSet = 0, totalPop = 0, totalGuards = 0, totalStruct = 0, activeWo = 0;
            int totalFood = 0, totalWood = 0;
            for (SettlementRecord s : world.all()) {
                if (s.ruinState) ruinedSet++;
                else activeSet++;
                totalPop += s.population;
                totalGuards += s.knownGuardsCount;
                totalStruct += s.structures.all().size();
                activeWo += world.workOrders().activeForSettlement(s.settlementId).size();
                totalFood += world.getStock(s.settlementId, "minecraft:bread");
                totalWood += world.getStock(s.settlementId, "minecraft:oak_planks") + world.getStock(s.settlementId, "minecraft:oak_log");
            }
            var bm = world.eventBus().metrics();
            dailyMetrics.add(new SimulationReportWriter.DayMetricRow(
                day, clock.nowTick(), activeSet, ruinedSet, totalPop, totalGuards, totalStruct,
                activeWo, totalFood, totalWood, bm.publishedCount(), bm.dispatchedCount(), stepMs,
                extension != null ? extension.activeCaravans() : 0,
                extension != null ? extension.completedRoutes() : 0,
                extension != null ? extension.builtBridges() : 0,
                extension != null ? extension.migrationsCount() : 0
            ));
        }

        long elapsedNanos = System.nanoTime() - startAll;
        Collections.sort(stepTimesMs);
        double avgMs = stepTimesMs.stream().mapToDouble(Double::doubleValue).average().orElse(0.0);
        double p95Ms = stepTimesMs.isEmpty() ? 0.0
            : stepTimesMs.get(Math.min(stepTimesMs.size() - 1, (int) Math.floor(stepTimesMs.size() * 0.95)));

        String digest = computeDigest(cfg, world);
        Map<String, Object> extras = new LinkedHashMap<>();
        extras.put("settlements", new ArrayList<>(world.all()));
        return new SimulationReportWriter.SimulationResult(
            cfg, dailyMetrics, violations, recordedEvents, elapsedNanos, avgMs, p95Ms, digest, extras
        );
    }

    private static String computeDigest(SimulationScenarioCatalog.ScenarioConfig cfg, SimWorldSpi.HeadlessWorld world) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            md.update((cfg.scenarioId() + "|" + cfg.seed() + "|" + cfg.days()).getBytes(StandardCharsets.UTF_8));
            for (SettlementRecord s : world.all()) {
                String line = s.settlementId + ":" + s.population + ":" + s.knownGuardsCount + ":"
                    + s.structures.all().size() + ":" + String.format(Locale.ROOT, "%.2f", s.decayScore) + ":" + s.ruinState;
                md.update(line.getBytes(StandardCharsets.UTF_8));
            }
            byte[] bytes = md.digest();
            StringBuilder hex = new StringBuilder();
            for (int i = 0; i < 8; i++) hex.append(String.format("%02x", bytes[i]));
            return hex.toString();
        } catch (Exception e) {
            return "digest_err";
        }
    }
}
