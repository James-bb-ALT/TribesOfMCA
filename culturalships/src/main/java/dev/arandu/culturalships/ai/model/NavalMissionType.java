package dev.arandu.culturalships.ai.model;

/**
 * Shared mission catalog across all civilizations; weighted and filtered by cultural profile and context.
 */
public enum NavalMissionType {
    FISHING("fishing", false, false, false),
    RIVER_TRANSPORT("river_transport", false, false, false),
    PASSENGER_TRANSPORT("passenger_transport", false, false, false),
    RESOURCE_TRANSPORT("resource_transport", true, false, false),
    RIVER_TRADE("river_trade", true, false, false),
    COASTAL_TRADE("coastal_trade", true, false, false),
    OCEAN_TRADE("ocean_trade", true, false, false),
    EXPLORATION("exploration", false, false, false),
    DIPLOMATIC_TRAVEL("diplomatic_travel", false, false, false),
    DEFENSIVE_PATROL("defensive_patrol", false, true, false),
    CONVOY_ESCORT("convoy_escort", false, true, false),
    SEARCH_AND_RESCUE("search_and_rescue", false, false, false),
    PIRATE_CRUISE("pirate_cruise", false, true, true),
    NAVAL_INTERCEPTION("naval_interception", false, true, true),
    MILITARY_TRANSPORT("military_transport", false, true, false),
    COASTAL_RAID("coastal_raid", false, true, true),
    SETTLEMENT_EXPEDITION("settlement_expedition", true, false, false),
    REPAIR_AND_RESUPPLY("repair_and_resupply", false, false, false),
    RETURN_HOME("return_home", false, false, false);

    private final String id;
    private final boolean cargoMission;
    private final boolean combatCapable;
    private final boolean hostileMission;

    NavalMissionType(String id, boolean cargoMission, boolean combatCapable, boolean hostileMission) {
        this.id = id;
        this.cargoMission = cargoMission;
        this.combatCapable = combatCapable;
        this.hostileMission = hostileMission;
    }

    public String id() {
        return this.id;
    }

    public boolean isCargoMission() {
        return this.cargoMission;
    }

    public boolean isCombatCapable() {
        return this.combatCapable;
    }

    public boolean isHostileMission() {
        return this.hostileMission;
    }
}
