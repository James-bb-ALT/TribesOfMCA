package dev.arandu.tribes.politics;

import java.util.Collection;

/** Culture assignment policy shared by Forge runtime and Java-only regression tests.
 * A genuine Townstead assignment wins for normal villagers. An NPC explicitly
 * created by Tribes for an authentic FOT post always belongs to the pirate culture
 * within Tribes, even if another mod later assigned a town culture. This does
 * NOT rewrite Townstead's saved culture or any NPC custom name or NBT.
 */
public final class CultureIdentityPolicy {
    public static final String PIRATES = "tribesofmca:pirates";
    private CultureIdentityPolicy() {}
    public static String resolve(String townstead, Collection<String> tags) {
        String culture = CultureCatalog.normalize(townstead);
        if(isOwnFot(tags)) return PIRATES;
        if(culture != null) return culture;
        if(tags != null && (tags.contains("pmca_seapost") || ShipOrigin.tag(tags) != null))
            return PIRATES;
        return null;
    }
    public static boolean isOwnFot(Collection<String> tags) {
        return tags != null && tags.contains("tribes_fot_autospawn")
            && tags.contains("pmca_seapost") && hasFotOrigin(tags);
    }
    private static boolean hasFotOrigin(Collection<String> tags) {
        String value = ShipOrigin.tag(tags);
        return value != null && value.startsWith("pmca_origin_fot_");
    }
}
