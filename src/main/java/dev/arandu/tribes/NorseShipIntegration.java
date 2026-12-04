package dev.arandu.tribes;

import net.minecraftforge.fml.ModList;

/** Optional runtime adapter for Small Ships without introducing a hard mod dependency. */
final class NorseShipIntegration {
    private static final String SMALL_SHIPS_MOD_ID = "smallships";

    private NorseShipIntegration() {}

    static boolean isSmallShipsLoaded() {
        return ModList.get().isLoaded(SMALL_SHIPS_MOD_ID);
    }

    static String harborDeckStyle() {
        return isSmallShipsLoaded() ? "smallships_compatible_pier" : "vanilla_viking_pier";
    }
}
