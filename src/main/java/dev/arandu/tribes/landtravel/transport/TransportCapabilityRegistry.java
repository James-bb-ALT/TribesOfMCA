package dev.arandu.tribes.landtravel.transport;

import dev.arandu.tribes.config.LivingWorldConfig;
import dev.arandu.tribes.simlab.SimWorldSpi;
import net.minecraftforge.fml.ModList;
import org.jetbrains.annotations.Nullable;

import java.util.EnumSet;
import java.util.Set;

/**
 * Granular capability detection for optional land/naval transport mods.
 * Never links directly to optional mod classes; inspects runtime availability and fails closed.
 */
public final class TransportCapabilityRegistry {
    public enum Capability {
        HORSE_MOUNTING,
        PACK_MULE_STORAGE,
        CART_ENTITY_SPAWNING,
        CART_HITCHING,
        CART_STORAGE_ACCESS,
        HORSE_BREED_DISPATCH,
        NPC_CART_CONTROL,
        MULTIMODAL_SMALL_SHIPS
    }

    public static final String MOD_ICY_HORSES = "icys_better_horses";
    public static final String MOD_ASTIKOR = "astikorcartsredux";
    public static final String MOD_SMALLSHIPS = "smallships";

    private static volatile @Nullable SimWorldSpi.OptionalModProfile testOverrideProfile;

    private TransportCapabilityRegistry() {}

    public static void setTestOverrideProfile(@Nullable SimWorldSpi.OptionalModProfile profile) {
        testOverrideProfile = profile;
    }

    public static boolean isModAvailable(String modId) {
        SimWorldSpi.OptionalModProfile override = testOverrideProfile;
        if (override != null) {
            return switch (modId) {
                case MOD_ICY_HORSES -> override.icyBetterHorses();
                case MOD_ASTIKOR -> override.astikorCartsRedux();
                case MOD_SMALLSHIPS -> override.smallShips();
                default -> false;
            };
        }
        try {
            ModList list = ModList.get();
            return list != null && list.isLoaded(modId);
        } catch (Throwable ignored) {
            return false;
        }
    }

    public static boolean isIcyHorsesActive() {
        return LivingWorldConfig.isIcyHorsesEnabled() && isModAvailable(MOD_ICY_HORSES);
    }

    public static boolean isAstikorCartsActive() {
        return LivingWorldConfig.isAstikorCartsEnabled() && isModAvailable(MOD_ASTIKOR);
    }

    public static boolean isSmallShipsActive() {
        return LivingWorldConfig.isSmallShipsMultimodalEnabled() && isModAvailable(MOD_SMALLSHIPS);
    }

    public static Set<Capability> detectCapabilities() {
        EnumSet<Capability> caps = EnumSet.of(
            Capability.HORSE_MOUNTING,
            Capability.PACK_MULE_STORAGE
        );
        if (isIcyHorsesActive()) {
            caps.add(Capability.HORSE_BREED_DISPATCH);
            caps.add(Capability.CART_ENTITY_SPAWNING);
            caps.add(Capability.CART_HITCHING);
            caps.add(Capability.CART_STORAGE_ACCESS);
            caps.add(Capability.NPC_CART_CONTROL);
        }
        if (isAstikorCartsActive()) {
            caps.add(Capability.CART_ENTITY_SPAWNING);
            caps.add(Capability.CART_HITCHING);
            caps.add(Capability.CART_STORAGE_ACCESS);
            caps.add(Capability.NPC_CART_CONTROL);
        }
        if (isSmallShipsActive()) {
            caps.add(Capability.MULTIMODAL_SMALL_SHIPS);
        }
        return caps;
    }

    public static String summaryLine() {
        return "TransportCaps[icy=" + isIcyHorsesActive()
            + ", astikor=" + isAstikorCartsActive()
            + ", smallships=" + isSmallShipsActive()
            + ", caps=" + detectCapabilities().size() + "]";
    }
}
