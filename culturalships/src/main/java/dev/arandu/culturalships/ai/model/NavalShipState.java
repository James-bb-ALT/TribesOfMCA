package dev.arandu.culturalships.ai.model;

/**
 * Shared operational state machine lifecycle for every autonomous vessel.
 */
public enum NavalShipState {
    DOCKED(false, 24000L),
    IDLE(false, 12000L),
    ASSIGNING_MISSION(false, 200L),
    RECRUITING_CREW(false, 600L),
    LOADING_CARGO(false, 600L),
    BOARDING(false, 800L),
    DEPARTING(true, 400L),
    NAVIGATING(true, 4800L),
    EXPLORING(true, 3600L),
    FISHING(true, 2400L),
    APPROACHING_DESTINATION(true, 1200L),
    DOCKING(true, 800L),
    TRADING(false, 600L),
    UNLOADING_CARGO(false, 600L),
    PATROLLING(true, 3600L),
    ESCORTING(true, 4800L),
    TRACKING_TARGET(true, 1200L),
    PURSUING(true, 1200L),
    NAVAL_ENCOUNTER(true, 1200L),
    BOARDING_TARGET(false, 800L),
    LANDING_PARTY(false, 1800L),
    EVADING(true, 900L),
    RETREATING(true, 1800L),
    RETURNING_HOME(true, 4800L),
    REPAIRING(false, 1200L),
    STRANDED(false, 600L),
    ABANDONED(false, 0L),
    DESTROYED(false, 0L);

    private final boolean underway;
    private final long defaultTimeoutTicks;

    NavalShipState(boolean underway, long defaultTimeoutTicks) {
        this.underway = underway;
        this.defaultTimeoutTicks = defaultTimeoutTicks;
    }

    public boolean isUnderway() {
        return this.underway;
    }

    public long defaultTimeoutTicks() {
        return this.defaultTimeoutTicks;
    }

    public boolean isTerminal() {
        return this == ABANDONED || this == DESTROYED;
    }
}
