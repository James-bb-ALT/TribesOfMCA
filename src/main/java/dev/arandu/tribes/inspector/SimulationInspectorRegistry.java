package dev.arandu.tribes.inspector;

import dev.arandu.tribes.events.GlobalEventBus;
import dev.arandu.tribes.living.*;
import org.jetbrains.annotations.Nullable;

import java.util.*;

/**
 * Bounded runtime trace collector and query engine for the Tribes Simulation Inspector.
 * Records real factor-level decision explanations and step latency profiles without unbounded memory growth.
 */
public final class SimulationInspectorRegistry {
    public static final int MAX_EXPLANATIONS = 512;
    public static final int MAX_PERF_SAMPLES = 240;

    public record PerfSample(long tick, String stage, double durationMs, int entitiesProcessed) {}

    private final ArrayDeque<DecisionExplanation> explanations = new ArrayDeque<>();
    private final ArrayDeque<PerfSample> perfSamples = new ArrayDeque<>();

    public synchronized void recordDecision(DecisionExplanation exp) {
        if (exp == null) return;
        explanations.addLast(exp);
        while (explanations.size() > MAX_EXPLANATIONS) {
            explanations.pollFirst();
        }
    }

    public synchronized void recordPerf(long tick, String stage, double durationMs, int entitiesProcessed) {
        perfSamples.addLast(new PerfSample(tick, stage, durationMs, entitiesProcessed));
        while (perfSamples.size() > MAX_PERF_SAMPLES) {
            perfSamples.pollFirst();
        }
    }

    public synchronized List<DecisionExplanation> queryDecisions(
        @Nullable String settlementId,
        @Nullable DecisionExplanation.Domain domain,
        int limit
    ) {
        List<DecisionExplanation> matches = new ArrayList<>();
        for (DecisionExplanation d : explanations) {
            if (settlementId != null && !settlementId.equals(d.settlementId)) continue;
            if (domain != null && domain != d.domain) continue;
            matches.add(d);
        }
        int from = Math.max(0, matches.size() - Math.max(1, limit));
        return Collections.unmodifiableList(matches.subList(from, matches.size()));
    }

    public synchronized List<String> buildSettlementReport(
        SettlementRecord s,
        SettlementWorkOrderManager workOrders,
        SettlementRequestSystem requests,
        GlobalEventBus eventBus,
        String tab
    ) {
        List<String> lines = new ArrayList<>();
        if (s == null) {
            lines.add("Settlement not found.");
            return lines;
        }
        String t = tab == null ? "overview" : tab.toLowerCase(Locale.ROOT);
        switch (t) {
            case "needs" -> {
                lines.add("=== NEEDS [" + s.settlementId + "] ===");
                lines.add("Hysteresis active needs: " + s.activeHysteresisNeeds);
                lines.add("FoodDays=" + s.foodDaysEstimate + " Crops=" + s.cropsCount + " HousingCap=" + s.structures.totalResidentialCapacity() + " Pop=" + s.population);
                for (var d : queryDecisions(s.settlementId, DecisionExplanation.Domain.NEED_PRIORITY, 6)) {
                    lines.add("  " + d.formatCompactLine());
                }
            }
            case "economy" -> {
                lines.add("=== ECONOMY [" + s.settlementId + "] ===");
                lines.add("Stock keys=" + s.mirroredPhysicalStock.size() + " Reserved=" + s.reservedStock.size());
                s.mirroredPhysicalStock.forEach((k, v) -> lines.add("  stock " + k + " = " + v));
                lines.add("Open requests=" + requests.openForSettlement(s.settlementId).size());
            }
            case "construction" -> {
                lines.add("=== CONSTRUCTION [" + s.settlementId + "] ===");
                lines.add("Structures=" + s.structures.all().size() + " StorageCap=" + s.structures.totalStorageCapacity());
                for (SettlementWorkOrder wo : workOrders.activeForSettlement(s.settlementId)) {
                    lines.add("  WO " + wo.type + " state=" + wo.state + " steps=" + wo.completedSteps + "/" + wo.totalSteps
                        + (wo.blockedReason.isEmpty() ? "" : " blocked=" + wo.blockedReason));
                }
                for (var d : queryDecisions(s.settlementId, DecisionExplanation.Domain.WORK_ORDER, 6)) {
                    lines.add("  " + d.formatCompactLine());
                }
            }
            case "population" -> {
                lines.add("=== POPULATION [" + s.settlementId + "] ===");
                lines.add("Population=" + s.population + " ResidentIds=" + s.residentNpcIds.size() + " Guards=" + s.knownGuardsCount + " CasualtiesRecent=" + s.guardCasualtiesRecent);
            }
            case "defense" -> {
                lines.add("=== DEFENSE [" + s.settlementId + "] ===");
                lines.add("Alert=" + s.alertState + " Doctrine=" + s.defenseDoctrine + " SecurityIndex=" + String.format(Locale.ROOT, "%.2f", s.securityIndex));
                lines.add("Watchtowers=" + s.watchtowers.size() + " Posts=" + s.defensivePosts.size() + " ActiveGuards=" + s.activeGuardIds.size());
            }
            case "events" -> {
                lines.add("=== EVENTS [" + s.settlementId + "] ===");
                var evs = eventBus.historyForSettlement(s.settlementId, 12);
                if (evs.isEmpty()) lines.add("No recent events for settlement.");
                for (var ev : evs) {
                    lines.add("  [t=" + ev.gameTime + "] " + ev.eventType + " (" + ev.eventKind + "/" + ev.significance + ")");
                }
            }
            case "performance" -> lines.addAll(buildPerformanceReport(eventBus));
            default -> {
                lines.add("=== OVERVIEW [" + s.settlementId + "] ===");
                lines.add("Civ=" + s.civilizationId + " Arch=" + s.archetype + " Lvl=" + s.developmentLevel + " Center=" + s.centerPos.toShortString());
                lines.add("Pop=" + s.population + " Guards=" + s.knownGuardsCount + " FoodDays=" + s.foodDaysEstimate + " Decay=" + String.format(Locale.ROOT, "%.1f", s.decayScore) + " Ruin=" + s.ruinState);
                lines.add("ActiveOrders=" + workOrders.activeForSettlement(s.settlementId).size() + " Coastal=" + s.coastal + " Harbor=" + s.hasWaterAccess);
                for (var d : queryDecisions(s.settlementId, null, 4)) {
                    lines.add("  " + d.formatCompactLine());
                }
            }
        }
        return lines;
    }

    public synchronized List<String> buildPerformanceReport(GlobalEventBus eventBus) {
        List<String> lines = new ArrayList<>();
        lines.add("=== SIMULATION PERFORMANCE ===");
        double avg = perfSamples.stream().mapToDouble(PerfSample::durationMs).average().orElse(0.0);
        double max = perfSamples.stream().mapToDouble(PerfSample::durationMs).max().orElse(0.0);
        lines.add(String.format(Locale.ROOT, "Samples=%d AvgMs=%.3f MaxMs=%.3f", perfSamples.size(), avg, max));
        if (eventBus != null) {
            var m = eventBus.metrics();
            lines.add("EventBus published=" + m.publishedCount() + " dispatched=" + m.dispatchedCount()
                + " dedup=" + m.deduplicatedCount() + " dropped=" + m.droppedCount()
                + " cyclesBlocked=" + m.cycleBlockedCount() + " errors=" + m.subscriberErrorCount());
        }
        return lines;
    }
}
