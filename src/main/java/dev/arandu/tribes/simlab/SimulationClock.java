package dev.arandu.tribes.simlab;

/**
 * Injectable deterministic simulation clock for both headless simulations and live verification.
 * Uses Minecraft ticks (24,000 ticks per day) with zero wall-clock time coupling.
 */
public final class SimulationClock {
    public static final long TICKS_PER_DAY = 24000L;

    private long currentTick;

    public SimulationClock(long initialTick) {
        this.currentTick = Math.max(0L, initialTick);
    }

    public long nowTick() {
        return currentTick;
    }

    public int simulatedDay() {
        return (int) (currentTick / TICKS_PER_DAY);
    }

    public long tickOfDay() {
        return currentTick % TICKS_PER_DAY;
    }

    public void advanceTicks(long ticks) {
        if (ticks > 0L) {
            currentTick += ticks;
        }
    }

    public void advanceDays(int days) {
        if (days > 0) {
            currentTick += days * TICKS_PER_DAY;
        }
    }
}
