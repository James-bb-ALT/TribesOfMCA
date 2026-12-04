package dev.arandu.tribes.naval;

import dev.arandu.tribes.naval.ShipboardCommunity.VesselEquipmentTier;
import net.minecraft.server.level.ServerLevel;
import org.jetbrains.annotations.Nullable;

import java.util.Locale;

/**
 * Reuses Small Ships `Cannonable` natively via `TribesNavalBridge` SPI to configure
 * armed vessel variants (CIVILIAN..FLAGSHIP), respect per-hull cannon slot ceilings,
 * and provision genuine Small Ships cannonball munitions.
 */
public final class NavalArtilleryAdapter {
    private NavalArtilleryAdapter() {}

    public static int maxCannonsForHull(String shipTypeId) {
        if (shipTypeId == null) return 0;
        String t = shipTypeId.toLowerCase(Locale.ROOT);
        if (t.contains("galleon")) return 10;
        if (t.contains("frigate")) return 8;
        if (t.contains("brigantine") || t.contains("brigg")) return 6;
        if (t.contains("schooner") || t.contains("cog") || t.contains("caravel")) return 4;
        if (t.contains("sloop")) return 2;
        // Cultural canoes / kayaks / small fishing hulls remain strictly unarmed (0 cannons)
        return 0;
    }

    public static boolean equipShipVariant(
        @Nullable ServerLevel level,
        ShipboardCommunity com,
        VesselEquipmentTier tier,
        int loadAmmoCount
    ) {
        if (com == null || com.wrecked) {
            return false;
        }
        int hullCap = maxCannonsForHull(com.shipTypeId);
        int desired = Math.min(hullCap, Math.max(0, tier.defaultMaxCannons));
        com.equipmentTier = desired == 0 ? VesselEquipmentTier.CIVILIAN : tier;
        com.maxCannons = hullCap;

        if (!OptionalNavalIntegration.capabilities().shipCannonsActive()) {
            com.installedCannons = 0;
            return false;
        }
        int installed = TribesNavalBridge.installShipCannons(level, com.shipId, desired);
        com.installedCannons = installed;
        if (installed > 0 && loadAmmoCount > 0) {
            TribesNavalBridge.loadShipAmmo(level, com.shipId, loadAmmoCount);
        }
        com.addHistory("Equipamento naval atualizado: " + com.equipmentTier.name() + " (" + installed + "/" + hullCap + " canhoes)");
        return true;
    }
}
