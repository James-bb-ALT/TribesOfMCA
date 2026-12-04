package dev.arandu.tribes.politics;

import java.util.Collection;
import java.util.Objects;

/**
 * Pure policy for changing outfits on Fish of Thieves MCA villagers.
 * An outfit locked by MCA/the player is never replaced unless this mod has
 * previously applied it AND the villager still wears a known mod-owned preset.
 * If another mod/player changed the clothes, do not steal the lock or clothing.
 * No reflection or Minecraft types: executable with standalone Java 17 tests.
 */
public final class OutfitOwnershipPolicy {
    private OutfitOwnershipPolicy() {}
    public enum Decision { APPLY, ALREADY_SET, REJECT }

    public static Decision decide(String current, String desired, boolean locked,
                                  boolean ownedByTribes, boolean pendingFirstApplication,
                                  Collection<String> allTribesPiratePresets) {
        Objects.requireNonNull(allTribesPiratePresets, "presets");
        if(desired==null || !allTribesPiratePresets.contains(desired))return Decision.REJECT;
        if(ownedByTribes){
            if(current==null || !allTribesPiratePresets.contains(current))return Decision.REJECT;
            return desired.equals(current) ? Decision.ALREADY_SET : Decision.APPLY;
        }
        // Fresh spawns may inherit a randomly selected MCA outfit. Only a known,
        // explicit pending marker authorizes replacing the unlocked initial outfit.
        if(!pendingFirstApplication || locked)return Decision.REJECT;
        return desired.equals(current) ? Decision.ALREADY_SET : Decision.APPLY;
    }
}
