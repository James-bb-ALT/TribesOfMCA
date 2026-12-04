package dev.arandu.tribes.adventures;

/**
 * Shared enums separating autonomous mission lifecycles from individual player participation.
 */
public final class AdventureEnums {
    private AdventureEnums() {}

    public enum AdventureCategory {
        GUARANI_FISHING("guarani_fishing", "Pescaria Fluvial Guarani", "guarani"),
        HAUDENOSAUNEE_RIVER_SCOUT("haudenosaunee_river_scout", "Travessia Fluvial Haudenosaunee", "haudenosaunee"),
        HAUSA_RIVER_TRADE("hausa_river_trade", "Rota Comercial Fluvial Hauca", "hausa"),
        MAYA_COASTAL_VOYAGE("maya_coastal_voyage", "Viagem Costeira Mercante Maia", "maya"),
        NORDIC_EXPLORATION("nordic_exploration", "Expedicao Nordica de Descoberta", "nordic"),
        NORDIC_RAID_OR_DIPLOMACY("nordic_raid_or_diplomacy", "Incursao ou Diplomacia Nordica", "nordic"),
        PIRATE_CRUISE("pirate_cruise", "Cruzeiro da Frota Pirata", "pirates"),
        LAND_PATROL_FALLBACK("land_patrol_fallback", "Escoltas e Patrulha Terrestre", "neutral");

        public final String id;
        public final String displayNamePt;
        public final String defaultCulture;

        AdventureCategory(String id, String displayNamePt, String defaultCulture) {
            this.id = id;
            this.displayNamePt = displayNamePt;
            this.defaultCulture = defaultCulture;
        }
    }

    /** Lifecycle of the autonomous ship/mission itself (never frozen waiting for a player). */
    public enum AdventureMissionState {
        ANNOUNCED(false),
        BOARDING_WINDOW(false),
        UNDERWAY(false),
        IN_MISSION(false),
        RETURNING_WITH_INFORMATION(false),
        COMPLETED(true),
        FAILED(true),
        EXPIRED(true),
        PAUSED_CAPABILITY_UNAVAILABLE(false);

        public final boolean terminal;

        AdventureMissionState(boolean terminal) {
            this.terminal = terminal;
        }
    }

    /** Per-player participation status decoupled from the ship's state machine. */
    public enum PlayerParticipationState {
        DISCOVERED,
        APPLIED,
        APPROVED,
        BOARDED,
        ACTIVE_IN_MISSION,
        COMPLETED_ONBOARD,
        LEFT_EARLY,
        ABANDONED,
        COMPLETED,
        REJECTED
    }

    public enum PlayerAdventureRole {
        PASSENGER("Passageiro", 0.5),
        CREW_HELPER("Tripulante Auxiliar", 0.85),
        ANGLER_MATE("Pescador", 1.0),
        ESCORT_GUARD("Escolta", 1.1),
        ENVOY("Emissario", 1.0),
        CARGO_STEWARD("Supercargo", 1.05),
        RECRUIT("Recruta Naval", 0.9);

        public final String displayPt;
        public final double rewardWeight;

        PlayerAdventureRole(String displayPt, double rewardWeight) {
            this.displayPt = displayPt;
            this.rewardWeight = rewardWeight;
        }
    }
}
