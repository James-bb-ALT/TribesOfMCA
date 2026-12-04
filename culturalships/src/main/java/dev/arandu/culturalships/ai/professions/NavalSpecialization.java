package dev.arandu.culturalships.ai.professions;

import java.util.Locale;

/**
 * Secondary domain specialization shaping mission affinity, POI routines, and equipment focus.
 */
public enum NavalSpecialization {
    RIVER_NAVIGATION("river_navigation", "Navegação fluvial"),
    COASTAL_NAVIGATION("coastal_navigation", "Navegação costeira"),
    OCEAN_NAVIGATION("ocean_navigation", "Navegação oceânica"),
    FISHING("fishing", "Pesca"),
    MARITIME_TRADE("maritime_trade", "Comércio marítimo"),
    NAVAL_COMMAND("naval_command", "Comando naval"),
    SHIPBUILDING("shipbuilding", "Construção naval"),
    PORT_LOGISTICS("port_logistics", "Logística portuária");

    private final String id;
    private final String displayNamePt;

    NavalSpecialization(String id, String displayNamePt) {
        this.id = id;
        this.displayNamePt = displayNamePt;
    }

    public String id() {
        return this.id;
    }

    public String displayNamePt() {
        return this.displayNamePt;
    }

    public static NavalSpecialization fromId(String raw) {
        if (raw == null || raw.isBlank()) {
            return RIVER_NAVIGATION;
        }
        String norm = raw.trim().toLowerCase(Locale.ROOT);
        for (NavalSpecialization s : values()) {
            if (s.id.equals(norm) || s.name().equalsIgnoreCase(norm)) {
                return s;
            }
        }
        return RIVER_NAVIGATION;
    }
}
