package dev.arandu.culturalships.registry;

/**
 * Supported civilizations for the 26-vessel Cultural Ships catalog.
 */
public enum Civilization {
    GUARANI("guarani", "Guarani"),
    HAUDENOSAUNEE("haudenosaunee", "Haudenosaunee"),
    HAUSA("hausa", "Hauçá"),
    MAYA("maya", "Maia"),
    NORDIC("nordic", "Nórdica"),
    PIRATE("pirate", "Pirata");

    private final String id;
    private final String displayName;

    Civilization(String id, String displayName) {
        this.id = id;
        this.displayName = displayName;
    }

    public String id() {
        return this.id;
    }

    public String displayName() {
        return this.displayName;
    }
}
