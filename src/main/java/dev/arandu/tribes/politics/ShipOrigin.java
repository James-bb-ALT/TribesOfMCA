package dev.arandu.tribes.politics;

import java.util.Collection;
import java.util.Locale;
import java.util.Objects;
import java.util.regex.Pattern;

/**
 * Optional bridge for Pirates of MCA / Fish of Thieves style ship origins.
 *
 * There is no reliable FOT structure-id API in our verified Forge dependencies;
 * only an explicit, validated `pmca_origin_*` scoreboard tag identifies a ship.
 * A lone `pmca_seapost` marker does not identify which vessel an NPC belongs to.
 * This class does NOT infer ship identity from player coordinates / proximity.
 */
public final class ShipOrigin {
    public static final String PREFIX = "pmca_origin_";
    private static final Pattern VALUE = Pattern.compile("[a-z0-9][a-z0-9_.-]{0,47}");
    private static final Pattern DIMENSION = Pattern.compile("[a-z0-9_.-]+:[a-z0-9_./-]+");
    private ShipOrigin() {}

    /** Return the one unique valid origin tag, or null for untagged/ambiguous NPCs. */
    public static String tag(Collection<String> tags) {
        if (tags == null) return null;
        String found = null;
        for (String raw : tags) {
            if (raw == null || !raw.regionMatches(true, 0, PREFIX, 0, PREFIX.length())) continue;
            String tail = raw.substring(PREFIX.length()).toLowerCase(Locale.ROOT);
            if (!VALUE.matcher(tail).matches()) return null;
            String candidate = PREFIX + tail;
            if (found != null && !found.equals(candidate)) return null;
            found = candidate;
        }
        return found;
    }

    /** Dimension-qualified origin is stable across world reloads and unique across dimensions. */
    public static String key(String dimension, Collection<String> tags) {
        String t = tag(tags);
        if (t == null || dimension == null) return null;
        String dim = dimension.toLowerCase(Locale.ROOT);
        return DIMENSION.matcher(dim).matches() ? dim + "#" + t : null;
    }

    /** Admin-provided ship ID: bounded, scoreboard-safe, avoids arbitrary tags. */
    public static String newTag(String shipId) {
        Objects.requireNonNull(shipId, "shipId");
        String value = shipId.toLowerCase(Locale.ROOT);
        if (!VALUE.matcher(value).matches()) throw new IllegalArgumentException(
            "Identificador do navio: 1 a 48 caracteres [a-z0-9_.-], iniciando por letra ou numero");
        return PREFIX + value;
    }
}
