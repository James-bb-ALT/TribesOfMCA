package dev.arandu.tribes.naval;

import net.minecraftforge.fml.ModList;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Resolves effective naval capabilities from:
 * 1) actual runtime mod presence (`smallships`, `culturalships`),
 * 2) bound `TribesNavalBridge.NavalRuntimeProvider` features, and
 * 3) `LivingShipsConfig` granular toggles.
 * Every missing or disabled capability falls back cleanly without crashes.
 */
public final class NavalCapabilityRegistry {
    public record EnvironmentOverride(
        @Nullable Boolean smallShipsLoaded,
        @Nullable Boolean culturalShipsLoaded,
        @Nullable Boolean cannonableSupported,
        @Nullable Boolean groundCannonSupported,
        @Nullable Boolean containerShipSupported,
        @Nullable Boolean walkableDeckSupported,
        @Nullable Boolean delegatedSteerSupported
    ) {}

    public record CapabilitySnapshot(
        boolean smallShipsLoaded,
        boolean culturalShipsLoaded,
        boolean providerBound,
        boolean masterNavalConfigEnabled,
        boolean autonomousVesselsActive,
        boolean emergentAdventuresActive,
        boolean mobileSettlementsActive,
        boolean shipboardModulesActive,
        boolean shipCannonsActive,
        boolean portCannonsActive,
        boolean explorationDiscoveryActive,
        boolean pirateProgressionActive,
        boolean shipboardDeckWalkingActive,
        boolean containerShipSupported,
        boolean delegatedSteerSupported,
        List<String> disableReasons
    ) {
        public String summaryLine() {
            return String.format(
                "smallships=%s culturalships=%s provider=%s masterCfg=%s vessels=%s adventures=%s mobile=%s modules=%s shipCannons=%s portCannons=%s reasons=%s",
                smallShipsLoaded, culturalShipsLoaded, providerBound, masterNavalConfigEnabled,
                autonomousVesselsActive, emergentAdventuresActive, mobileSettlementsActive,
                shipboardModulesActive, shipCannonsActive, portCannonsActive,
                disableReasons.isEmpty() ? "none" : String.join(";", disableReasons)
            );
        }
    }

    private static volatile @Nullable EnvironmentOverride envOverride;

    private NavalCapabilityRegistry() {}

    public static void setEnvironmentOverride(@Nullable EnvironmentOverride override) {
        envOverride = override;
    }

    public static boolean isModLoaded(String modId) {
        EnvironmentOverride ov = envOverride;
        if (ov != null) {
            if ("smallships".equals(modId) && ov.smallShipsLoaded() != null) {
                return ov.smallShipsLoaded();
            }
            if ("culturalships".equals(modId) && ov.culturalShipsLoaded() != null) {
                return ov.culturalShipsLoaded();
            }
        }
        try {
            return ModList.get() != null && ModList.get().isLoaded(modId);
        } catch (Throwable ignored) {
            return false;
        }
    }

    public static CapabilitySnapshot resolve() {
        LivingShipsConfig.Snapshot cfg = LivingShipsConfig.snapshot();
        TribesNavalBridge.NavalRuntimeProvider provider = TribesNavalBridge.runtimeProvider();
        EnvironmentOverride ov = envOverride;

        boolean smallShips = isModLoaded("smallships");
        boolean culturalShips = isModLoaded("culturalships");
        boolean providerBound = provider != null;

        boolean cannonableSupp = ov != null && ov.cannonableSupported() != null
            ? ov.cannonableSupported()
            : (provider != null && provider.supportsShipCannons());
        boolean groundCannonSupp = ov != null && ov.groundCannonSupported() != null
            ? ov.groundCannonSupported()
            : (provider != null && provider.supportsGroundCannons());
        boolean containerSupp = ov != null && ov.containerShipSupported() != null
            ? ov.containerShipSupported()
            : (provider != null && provider.supportsContainerShip());
        boolean walkableSupp = ov != null && ov.walkableDeckSupported() != null
            ? ov.walkableDeckSupported()
            : (provider != null && provider.supportsWalkableDeck());
        boolean steerSupp = ov != null && ov.delegatedSteerSupported() != null
            ? ov.delegatedSteerSupported()
            : (provider != null && provider.supportsDelegatedSteer());

        List<String> reasons = new ArrayList<>();
        if (!smallShips) reasons.add("mod_absent:smallships");
        if (!culturalShips) reasons.add("mod_absent:culturalships");
        if (smallShips && !providerBound) reasons.add("runtime_provider_unbound");
        if (!cfg.enableNavalIntegration()) reasons.add("config_disabled:enableNavalIntegration");
        if (!cfg.enableAutonomousVessels()) reasons.add("config_disabled:enableAutonomousVessels");
        if (!cfg.enableEmergentAdventures()) reasons.add("config_disabled:enableEmergentAdventures");
        if (!cfg.enableMobileSettlements()) reasons.add("config_disabled:enableMobileSettlements");
        if (!cfg.enableShipboardModules()) reasons.add("config_disabled:enableShipboardModules");
        if (!cfg.enableShipCannons()) reasons.add("config_disabled:enableShipCannons");
        else if (smallShips && !cannonableSupp) reasons.add("capability_unavailable:shipCannons");
        if (!cfg.enablePortCannons()) reasons.add("config_disabled:enablePortCannons");
        else if (smallShips && !groundCannonSupp) reasons.add("capability_unavailable:portCannons");
        if (!cfg.enableExplorationDiscovery()) reasons.add("config_disabled:enableExplorationDiscovery");
        if (!cfg.enablePirateShipboardProgression()) reasons.add("config_disabled:enablePirateShipboardProgression");
        if (!cfg.enableShipboardDeckWalking()) reasons.add("config_disabled:enableShipboardDeckWalking");
        else if (smallShips && !walkableSupp) reasons.add("capability_unavailable:walkableDeck");

        boolean vessels = smallShips && culturalShips && providerBound
            && cfg.enableNavalIntegration() && cfg.enableAutonomousVessels();
        // Adventures remain functional for village conversations & land-capable storylines,
        // while naval voyages require `vessels` to be active.
        boolean adventures = cfg.enableEmergentAdventures();
        boolean mobile = vessels && cfg.enableMobileSettlements();
        boolean modules = mobile && cfg.enableShipboardModules();
        boolean shipCannons = vessels && cfg.enableShipCannons() && cannonableSupp;
        boolean portCannons = smallShips && providerBound && cfg.enableNavalIntegration()
            && cfg.enablePortCannons() && groundCannonSupp;
        boolean exploration = cfg.enableExplorationDiscovery();
        boolean pirateProg = cfg.enablePirateShipboardProgression();
        boolean deckWalk = mobile && cfg.enableShipboardDeckWalking() && walkableSupp;

        return new CapabilitySnapshot(
            smallShips,
            culturalShips,
            providerBound,
            cfg.enableNavalIntegration(),
            vessels,
            adventures,
            mobile,
            modules,
            shipCannons,
            portCannons,
            exploration,
            pirateProg,
            deckWalk,
            containerSupp && vessels,
            steerSupp && vessels,
            Collections.unmodifiableList(reasons)
        );
    }
}
