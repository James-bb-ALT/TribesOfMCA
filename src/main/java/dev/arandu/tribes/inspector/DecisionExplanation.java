package dev.arandu.tribes.inspector;

import org.jetbrains.annotations.Nullable;

import java.util.*;

/**
 * Structured, zero-prose explanation record capturing real algorithm factors, thresholds,
 * candidates considered, rejection reasons, and final outcome for a simulation decision.
 */
public final class DecisionExplanation {
    public enum Domain {
        GROWTH,
        NEED_PRIORITY,
        WORK_ORDER,
        ECONOMY,
        DEFENSE,
        CARAVAN,
        ROUTE,
        CARTOGRAPHY,
        ROAD_OR_BRIDGE,
        MIGRATION,
        RUIN_OR_DECAY,
        PERFORMANCE
    }

    public final long gameTime;
    public final Domain domain;
    public final @Nullable String settlementId;
    public final @Nullable String subjectId;
    public final String decisionSummary;
    public final String outcome;
    public final String blockingReason;
    public final Map<String, Double> numericFactors;
    public final List<String> consideredOptions;

    public DecisionExplanation(
        long gameTime,
        Domain domain,
        @Nullable String settlementId,
        @Nullable String subjectId,
        String decisionSummary,
        String outcome,
        @Nullable String blockingReason,
        Map<String, Double> numericFactors,
        List<String> consideredOptions
    ) {
        this.gameTime = gameTime;
        this.domain = Objects.requireNonNull(domain);
        this.settlementId = settlementId;
        this.subjectId = subjectId;
        this.decisionSummary = decisionSummary != null ? decisionSummary : "";
        this.outcome = outcome != null ? outcome : "";
        this.blockingReason = blockingReason != null ? blockingReason : "";
        this.numericFactors = Collections.unmodifiableMap(new LinkedHashMap<>(numericFactors));
        this.consideredOptions = Collections.unmodifiableList(new ArrayList<>(consideredOptions));
    }

    public String formatCompactLine() {
        StringBuilder sb = new StringBuilder();
        sb.append("[t=").append(gameTime).append("][").append(domain.name()).append(']');
        if (settlementId != null) sb.append('[').append(settlementId).append(']');
        sb.append(' ').append(decisionSummary).append(" -> ").append(outcome);
        if (!blockingReason.isEmpty()) sb.append(" (blocked: ").append(blockingReason).append(')');
        if (!numericFactors.isEmpty()) {
            sb.append(" | factors={");
            int idx = 0;
            for (var e : numericFactors.entrySet()) {
                if (idx++ > 0) sb.append(", ");
                sb.append(e.getKey()).append('=').append(String.format(Locale.ROOT, "%.2f", e.getValue()));
            }
            sb.append('}');
        }
        return sb.toString();
    }
}
