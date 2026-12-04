package dev.arandu.tribes.simlab;

import dev.arandu.tribes.events.GlobalEventBus;
import dev.arandu.tribes.living.SettlementRecord;
import dev.arandu.tribes.living.SettlementWorkOrder;
import net.minecraft.nbt.CompoundTag;
import org.jetbrains.annotations.Nullable;

import java.util.*;

/**
 * Automated invariant validator checking Population, Economy, Construction, Travel,
 * History/Chronicle, EventBus, Physical Resources, and Persistence guarantees.
 */
public final class InvariantChecker {
    public enum Severity {
        WARNING,
        ERROR,
        FATAL
    }

    public record InvariantViolation(
        String category,
        Severity severity,
        long tick,
        @Nullable String settlementId,
        String code,
        String message
    ) {}

    private InvariantChecker() {}

    public static List<InvariantViolation> checkWorld(
        SimWorldSpi.SettlementRepository repo,
        long nowTick,
        boolean checkSerializationRoundTrip
    ) {
        List<InvariantViolation> out = new ArrayList<>();
        if (repo == null) return out;

        Set<String> seenIds = new HashSet<>();
        for (SettlementRecord s : repo.all()) {
            if (!seenIds.add(s.settlementId)) {
                out.add(new InvariantViolation("PERSISTENCE", Severity.FATAL, nowTick, s.settlementId,
                    "DUPLICATE_SETTLEMENT_ID", "Duplicate settlementId detected: " + s.settlementId));
            }
            // Population invariants
            if (s.population < 0) {
                out.add(new InvariantViolation("POPULATION", Severity.FATAL, nowTick, s.settlementId,
                    "NEGATIVE_POPULATION", "Settlement population fell below zero: " + s.population));
            }
            if (s.knownGuardsCount < 0) {
                out.add(new InvariantViolation("POPULATION", Severity.ERROR, nowTick, s.settlementId,
                    "NEGATIVE_GUARDS", "Guard count negative: " + s.knownGuardsCount));
            }
            // Economy & storage invariants
            for (var entry : s.mirroredPhysicalStock.entrySet()) {
                if (entry.getValue() == null || entry.getValue() < 0) {
                    out.add(new InvariantViolation("ECONOMY", Severity.FATAL, nowTick, s.settlementId,
                        "NEGATIVE_STOCK", "Negative physical stock for " + entry.getKey() + ": " + entry.getValue()));
                }
            }
            if (s.foodDaysEstimate < 0) {
                out.add(new InvariantViolation("ECONOMY", Severity.ERROR, nowTick, s.settlementId,
                    "INVALID_FOOD_ESTIMATE", "Invalid foodDaysEstimate: " + s.foodDaysEstimate));
            }
            // Ruin / Decay invariants
            if (s.decayScore < 0.0 || s.decayScore > 100.0 || Double.isNaN(s.decayScore)) {
                out.add(new InvariantViolation("RUINS", Severity.ERROR, nowTick, s.settlementId,
                    "DECAY_OUT_OF_RANGE", "decayScore out of [0,100]: " + s.decayScore));
            }
            // WorkOrder deduplication & active-cap invariants
            List<SettlementWorkOrder> active = repo.workOrders().activeForSettlement(s.settlementId);
            Set<String> dedupeKeys = new HashSet<>();
            for (SettlementWorkOrder wo : active) {
                if (!dedupeKeys.add(wo.dedupeKey)) {
                    out.add(new InvariantViolation("CONSTRUCTION", Severity.ERROR, nowTick, s.settlementId,
                        "DUPLICATE_ACTIVE_ORDER", "Duplicate active work order dedupeKey: " + wo.dedupeKey));
                }
                if (wo.completedSteps < 0 || wo.completedSteps > Math.max(1, wo.totalSteps)) {
                    out.add(new InvariantViolation("CONSTRUCTION", Severity.ERROR, nowTick, s.settlementId,
                        "WORK_ORDER_PROGRESS_CORRUPT", "Invalid work order steps: " + wo.completedSteps + "/" + wo.totalSteps));
                }
            }
            if (active.size() > 24) {
                out.add(new InvariantViolation("CONSTRUCTION", Severity.WARNING, nowTick, s.settlementId,
                    "WORK_ORDER_BACKLOG_HIGH", "Active work order count exceeded 24: " + active.size()));
            }
        }

        // EventBus invariants
        GlobalEventBus.MetricsSnapshot metrics = repo.eventBus().metrics();
        if (metrics.dispatchedCount() > metrics.publishedCount()) {
            out.add(new InvariantViolation("EVENT_BUS", Severity.FATAL, nowTick, null,
                "DISPATCH_EXCEEDS_PUBLISH", "Dispatched count exceeds published count"));
        }
        if (metrics.cycleBlockedCount() > 500) {
            out.add(new InvariantViolation("EVENT_BUS", Severity.ERROR, nowTick, null,
                "EXCESSIVE_EVENT_CYCLES", "Excessive event cycle guard activations: " + metrics.cycleBlockedCount()));
        }

        // Persistence round-trip check
        if (checkSerializationRoundTrip) {
            CompoundTag busTag = repo.eventBus().save();
            GlobalEventBus restoredBus = new GlobalEventBus();
            restoredBus.load(busTag);
            if (restoredBus.metrics().historySize() != repo.eventBus().metrics().historySize()) {
                out.add(new InvariantViolation("PERSISTENCE", Severity.FATAL, nowTick, null,
                    "BUS_SERIALIZATION_MISMATCH", "EventBus history mismatch across NBT round-trip"));
            }
            for (SettlementRecord s : repo.all()) {
                SettlementRecord reloaded = SettlementRecord.load(s.save());
                if (reloaded.population != s.population || !reloaded.settlementId.equals(s.settlementId)
                    || reloaded.structures.all().size() != s.structures.all().size()) {
                    out.add(new InvariantViolation("PERSISTENCE", Severity.FATAL, nowTick, s.settlementId,
                        "SETTLEMENT_SERIALIZATION_MISMATCH", "SettlementRecord save/load mismatch"));
                }
            }
        }

        return out;
    }
}
