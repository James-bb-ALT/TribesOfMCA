package dev.arandu.tribes.politics;

import java.util.Set;

/** Exact living NPC IDs from Dwarf's Tyranny 1.0.8f. */
public final class DwarfIdentityPolicy {
    private DwarfIdentityPolicy() {}
    public static final Set<String> IDS=Set.of(
        "dwarfs_tyranny:dwarf_blacksmith","dwarfs_tyranny:dwarf_guard","dwarfs_tyranny:dwarf_innkeeper",
        "dwarfs_tyranny:dwarf_jeweler","dwarfs_tyranny:dwarf_king","dwarfs_tyranny:dwarf_villager");
    public static boolean supports(String id) {return IDS.contains(id==null?"":id);}
}
