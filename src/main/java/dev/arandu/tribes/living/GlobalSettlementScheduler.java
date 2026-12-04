package dev.arandu.tribes.living;

/**
 * Global adaptive scheduler maintaining tick budgets and LOD cadence across 1..50+ settlements
 * while scaling gracefully under elevated server MSPT.
 */
public final class GlobalSettlementScheduler {
    public record BudgetSnapshot(
        int maxBlockEditsPerTick,
        int maxBlockQueriesPerTick,
        int maxPathPlansPerTick,
        int maxStrategicEvalsPerTick,
        int lod1IntervalMultiplier
    ) {}

    private double smoothedMspt = 8.0;
    private long ticksProcessed;

    public void recordServerTickMspt(double msptSample) {
        if (Double.isFinite(msptSample) && msptSample >= 0.0) {
            smoothedMspt = smoothedMspt * 0.90 + msptSample * 0.10;
        }
        ticksProcessed++;
    }

    public double smoothedMspt() {
        return smoothedMspt;
    }

    public BudgetSnapshot currentBudget() {
        if (smoothedMspt >= 42.0) {
            // Heavy load: strictly throttle non-critical block mutations to protect 20 TPS
            return new BudgetSnapshot(12, 64, 1, 1, 4);
        }
        if (smoothedMspt >= 28.0) {
            return new BudgetSnapshot(24, 128, 2, 2, 2);
        }
        return new BudgetSnapshot(48, 256, 4, 4, 1);
    }

    public boolean shouldRunDue(String settlementId, long nowTick, int baseIntervalTicks, SettlementEnums.SimulationLod lod) {
        int mult = switch (lod) {
            case LOD_0_PHYSICAL_FULL -> 1;
            case LOD_1_INTERMEDIATE -> 3 * currentBudget().lod1IntervalMultiplier();
            case LOD_2_STRATEGIC_UNLOADED -> 12;
        };
        int interval = Math.max(20, baseIntervalTicks * mult);
        int stagger = Math.floorMod(settlementId.hashCode(), interval);
        return Math.floorMod(nowTick + stagger, interval) == 0;
    }

    public long ticksProcessed() {
        return ticksProcessed;
    }
}
