package dev.arandu.culturalships.ai.model;

/**
 * Temporary aboard-ship crew duties; NPCs return to their permanent occupation after disembarking.
 * Non-crew travelers retain PASSENGER without being converted into sailors.
 */
public enum CrewRole {
    CAPTAIN,
    HELMSMAN,
    ROWER,
    FISHERMAN,
    MERCHANT,
    NAVIGATOR,
    SAILOR,
    BOATSWAIN,
    LOOKOUT,
    CARGO_HANDLER,
    QUARTERMASTER,
    SUPPLIES_OFFICER,
    COOK,
    SURGEON,
    GUARD,
    EXPLORER,
    WARRIOR,
    REPAIRER,
    PASSENGER;

    public boolean isDriverSeat() {
        return this == CAPTAIN || this == HELMSMAN;
    }

    public boolean countsAsWorkingCrew() {
        return this != PASSENGER;
    }
}
