package dev.arandu.tribes.naval;

import net.minecraft.server.MinecraftServer;
import org.jetbrains.annotations.Nullable;

import java.util.List;

/**
 * Clean facade inside `tribesofmca` summarizing optional naval readiness and executing graceful
 * shutdown/disabling sequences without ever importing Small Ships classes directly.
 */
public final class OptionalNavalIntegration {
    private static volatile boolean loggedStartupBanner;

    private OptionalNavalIntegration() {}

    public static NavalCapabilityRegistry.CapabilitySnapshot capabilities() {
        return NavalCapabilityRegistry.resolve();
    }

    public static boolean isSmallShipsAvailable() {
        return capabilities().smallShipsLoaded();
    }

    public static boolean isNavalSimulationActive() {
        return capabilities().autonomousVesselsActive();
    }

    public static void logStartupCapabilitiesOnce() {
        if (loggedStartupBanner) {
            return;
        }
        loggedStartupBanner = true;
        NavalCapabilityRegistry.CapabilitySnapshot snap = capabilities();
        System.out.println("[TribesOfMCA] Optional Naval Integration -> " + snap.summaryLine());
    }

    public static void resetStartupBannerForTests() {
        loggedStartupBanner = false;
    }

    public static List<String> formatStatusLines() {
        NavalCapabilityRegistry.CapabilitySnapshot s = capabilities();
        return List.of(
            "SmallShips carregado: " + s.smallShipsLoaded() + " | CulturalShips carregado: " + s.culturalShipsLoaded() + " | Provider SPI: " + s.providerBound(),
            "Integracao naval mestra (config): " + s.masterNavalConfigEnabled() + " | Embarcacoes autonomas: " + s.autonomousVesselsActive(),
            "Aventuras emergentes: " + s.emergentAdventuresActive() + " | Assentamentos moveis: " + s.mobileSettlementsActive() + " | Modulos a bordo: " + s.shipboardModulesActive(),
            "Canhoes navais (Cannonable): " + s.shipCannonsActive() + " | Canhoes portuarios (GroundCannon): " + s.portCannonsActive(),
            "Exploracao marinha: " + s.explorationDiscoveryActive() + " | Progresso pirata: " + s.pirateProgressionActive() + " | Caminhada em conves: " + s.shipboardDeckWalkingActive(),
            "Motivos de desativacao/fallback: " + (s.disableReasons().isEmpty() ? "nenhum (capacidade total)" : String.join(", ", s.disableReasons()))
        );
    }

    /**
     * Prepare a live world cleanly before toggling naval integration off or removing Small Ships:
     * disembarks embarked players/crew to nearby shore safely, snapshots mobile communities & cargo,
     * and preserves adventures in a non-corrupt paused state.
     */
    public static TribesNavalBridge.PrepareDisableReport prepareDisable(@Nullable MinecraftServer server) {
        TribesNavalBridge.NavalRuntimeProvider provider = TribesNavalBridge.runtimeProvider();
        if (provider != null && server != null) {
            return provider.prepareDisableNavalIntegration(server);
        }
        return new TribesNavalBridge.PrepareDisableReport(
            0, 0, 0, "Sem provedor Small Ships ativo; estado terrestre já seguro para desligamento."
        );
    }
}
