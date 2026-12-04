package dev.arandu.culturalships.ai.professions;

import java.util.EnumSet;
import java.util.Locale;
import java.util.Set;

/**
 * Permanent social/economic naval occupation of a settlement NPC.
 * Distinct from temporary CrewRole aboard a vessel and from operational qualifications.
 */
public enum NavalProfession {
    NONE("none", "Sem ocupação naval", NavalSpecialization.RIVER_NAVIGATION, false, false, false, EnumSet.noneOf(NavalQualification.class)),
    FISHERMAN("fisherman", "Pescador", NavalSpecialization.FISHING, false, false, false,
        EnumSet.of(NavalQualification.FISHING, NavalQualification.CANOE_OPERATION, NavalQualification.ROWING, NavalQualification.RIVER_NAVIGATION)),
    CANOEIST("canoeist", "Canoeiro", NavalSpecialization.RIVER_NAVIGATION, false, false, false,
        EnumSet.of(NavalQualification.CANOE_OPERATION, NavalQualification.ROWING, NavalQualification.RIVER_NAVIGATION, NavalQualification.LAKE_NAVIGATION)),
    RIVER_MERCHANT("river_merchant", "Comerciante fluvial", NavalSpecialization.MARITIME_TRADE, false, false, false,
        EnumSet.of(NavalQualification.NAVAL_TRADE, NavalQualification.CARGO_HANDLING, NavalQualification.RIVER_NAVIGATION, NavalQualification.CANOE_OPERATION)),
    MARITIME_MERCHANT("maritime_merchant", "Comerciante marítimo", NavalSpecialization.MARITIME_TRADE, true, false, false,
        EnumSet.of(NavalQualification.NAVAL_TRADE, NavalQualification.CARGO_HANDLING, NavalQualification.COASTAL_NAVIGATION, NavalQualification.OCEAN_NAVIGATION, NavalQualification.SAIL_OPERATION)),
    SAILOR("sailor", "Marinheiro", NavalSpecialization.COASTAL_NAVIGATION, true, false, false,
        EnumSet.of(NavalQualification.SAIL_OPERATION, NavalQualification.ROWING, NavalQualification.COASTAL_NAVIGATION, NavalQualification.CARGO_HANDLING)),
    NAVIGATOR("navigator", "Navegador", NavalSpecialization.OCEAN_NAVIGATION, true, false, false,
        EnumSet.of(NavalQualification.RIVER_NAVIGATION, NavalQualification.COASTAL_NAVIGATION, NavalQualification.OCEAN_NAVIGATION, NavalQualification.SAIL_OPERATION)),
    NAVAL_EXPLORER("naval_explorer", "Explorador naval", NavalSpecialization.COASTAL_NAVIGATION, false, false, false,
        EnumSet.of(NavalQualification.RIVER_NAVIGATION, NavalQualification.COASTAL_NAVIGATION, NavalQualification.CANOE_OPERATION, NavalQualification.ROWING)),
    CANOE_BUILDER("canoe_builder", "Construtor de canoas", NavalSpecialization.SHIPBUILDING, false, false, true,
        EnumSet.of(NavalQualification.CANOE_CONSTRUCTION, NavalQualification.SHIP_REPAIR, NavalQualification.ROWING)),
    SHIPWRIGHT("shipwright", "Carpinteiro naval", NavalSpecialization.SHIPBUILDING, true, false, true,
        EnumSet.of(NavalQualification.SHIP_CONSTRUCTION, NavalQualification.CANOE_CONSTRUCTION, NavalQualification.SHIP_REPAIR)),
    SAILMAKER("sailmaker", "Fabricante de velas", NavalSpecialization.SHIPBUILDING, true, false, true,
        EnumSet.of(NavalQualification.SAILMAKING, NavalQualification.SHIP_REPAIR)),
    DOCKWORKER("dockworker", "Trabalhador portuário", NavalSpecialization.PORT_LOGISTICS, false, false, true,
        EnumSet.of(NavalQualification.CARGO_HANDLING, NavalQualification.ROWING)),
    MERCHANT_CAPTAIN("merchant_captain", "Capitão mercante", NavalSpecialization.NAVAL_COMMAND, true, false, false,
        EnumSet.of(NavalQualification.NAVAL_COMMAND, NavalQualification.NAVAL_TRADE, NavalQualification.COASTAL_NAVIGATION, NavalQualification.SAIL_OPERATION, NavalQualification.LARGE_SHIP_OPERATION, NavalQualification.CARGO_HANDLING)),
    WARSHIP_CAPTAIN("warship_captain", "Capitão de guerra", NavalSpecialization.NAVAL_COMMAND, true, true, false,
        EnumSet.of(NavalQualification.NAVAL_COMMAND, NavalQualification.FLEET_COMMAND, NavalQualification.MILITARY_EMBARKATION, NavalQualification.NAVAL_COMBAT, NavalQualification.OCEAN_NAVIGATION, NavalQualification.SAIL_OPERATION, NavalQualification.LARGE_SHIP_OPERATION)),
    PIRATE("pirate", "Pirata", NavalSpecialization.OCEAN_NAVIGATION, true, true, false,
        EnumSet.of(NavalQualification.NAVAL_COMBAT, NavalQualification.SAIL_OPERATION, NavalQualification.ROWING, NavalQualification.COASTAL_NAVIGATION, NavalQualification.CARGO_HANDLING)),
    BOATSWAIN("boatswain", "Contramestre", NavalSpecialization.PORT_LOGISTICS, true, false, false,
        EnumSet.of(NavalQualification.SAIL_OPERATION, NavalQualification.CARGO_HANDLING, NavalQualification.SHIP_REPAIR, NavalQualification.LARGE_SHIP_OPERATION, NavalQualification.COASTAL_NAVIGATION)),
    PIRATE_CAPTAIN("pirate_captain", "Capitão pirata", NavalSpecialization.NAVAL_COMMAND, true, true, false,
        EnumSet.of(NavalQualification.NAVAL_COMMAND, NavalQualification.FLEET_COMMAND, NavalQualification.NAVAL_COMBAT, NavalQualification.OCEAN_NAVIGATION, NavalQualification.SAIL_OPERATION, NavalQualification.LARGE_SHIP_OPERATION)),
    LAND_WARRIOR("land_warrior", "Guerreiro treinado naval", NavalSpecialization.NAVAL_COMMAND, false, true, false,
        EnumSet.of(NavalQualification.MILITARY_EMBARKATION, NavalQualification.NAVAL_COMBAT, NavalQualification.ROWING));

    private final String id;
    private final String displayNamePt;
    private final NavalSpecialization defaultSpecialization;
    private final boolean requiresSailedCulture;
    private final boolean combatOrHazardous;
    private final boolean primarilyShoreBased;
    private final Set<NavalQualification> baseQualifications;

    NavalProfession(
        String id,
        String displayNamePt,
        NavalSpecialization defaultSpecialization,
        boolean requiresSailedCulture,
        boolean combatOrHazardous,
        boolean primarilyShoreBased,
        Set<NavalQualification> baseQualifications
    ) {
        this.id = id;
        this.displayNamePt = displayNamePt;
        this.defaultSpecialization = defaultSpecialization;
        this.requiresSailedCulture = requiresSailedCulture;
        this.combatOrHazardous = combatOrHazardous;
        this.primarilyShoreBased = primarilyShoreBased;
        this.baseQualifications = Set.copyOf(baseQualifications);
    }

    public String id() {
        return this.id;
    }

    public String displayNamePt() {
        return this.displayNamePt;
    }

    public NavalSpecialization defaultSpecialization() {
        return this.defaultSpecialization;
    }

    public boolean requiresSailedCulture() {
        return this.requiresSailedCulture;
    }

    public boolean isCombatOrHazardous() {
        return this.combatOrHazardous;
    }

    public boolean isPrimarilyShoreBased() {
        return this.primarilyShoreBased;
    }

    public Set<NavalQualification> baseQualifications() {
        return this.baseQualifications;
    }

    public boolean isCaptainProfession() {
        return this == MERCHANT_CAPTAIN || this == WARSHIP_CAPTAIN || this == PIRATE_CAPTAIN;
    }

    public static NavalProfession fromId(String raw) {
        if (raw == null || raw.isBlank()) {
            return NONE;
        }
        String norm = raw.trim().toLowerCase(Locale.ROOT);
        for (NavalProfession p : values()) {
            if (p.id.equals(norm) || p.name().equalsIgnoreCase(norm)) {
                return p;
            }
        }
        return NONE;
    }
}
