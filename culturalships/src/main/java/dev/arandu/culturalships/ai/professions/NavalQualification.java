package dev.arandu.culturalships.ai.professions;

import java.util.Locale;

/**
 * Operational clearances stored independently of a citizen's permanent profession.
 * A river trader trained in canoeing can pilot a canoe without abandoning mercantile identity.
 */
public enum NavalQualification {
    CANOE_OPERATION("canoe_operation"),
    ROWING("rowing"),
    RIVER_NAVIGATION("river_navigation"),
    LAKE_NAVIGATION("lake_navigation"),
    COASTAL_NAVIGATION("coastal_navigation"),
    OCEAN_NAVIGATION("ocean_navigation"),
    SAIL_OPERATION("sail_operation"),
    LARGE_SHIP_OPERATION("large_ship_operation"),
    NAVAL_COMMAND("naval_command"),
    FLEET_COMMAND("fleet_command"),
    FISHING("fishing"),
    NAVAL_TRADE("naval_trade"),
    SHIP_REPAIR("ship_repair"),
    CANOE_CONSTRUCTION("canoe_construction"),
    SHIP_CONSTRUCTION("ship_construction"),
    SAILMAKING("sailmaking"),
    CARGO_HANDLING("cargo_handling"),
    MILITARY_EMBARKATION("military_embarkation"),
    NAVAL_COMBAT("naval_combat");

    private final String id;

    NavalQualification(String id) {
        this.id = id;
    }

    public String id() {
        return this.id;
    }

    public static NavalQualification fromId(String raw) {
        if (raw == null || raw.isBlank()) {
            return null;
        }
        String norm = raw.trim().toLowerCase(Locale.ROOT);
        for (NavalQualification q : values()) {
            if (q.id.equals(norm) || q.name().equalsIgnoreCase(norm)) {
                return q;
            }
        }
        return null;
    }
}
