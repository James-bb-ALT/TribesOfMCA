package dev.arandu.culturalships.bridge;

import dev.arandu.culturalships.CulturalShipsMod;
import dev.arandu.culturalships.ai.control.NavalPilotSelfCheck;
import dev.arandu.culturalships.ai.professions.NavalProfessionInteractionHandler;
import dev.arandu.culturalships.ai.world.NavalCommands;
import dev.arandu.culturalships.ai.world.NavalSimulationManager;
import dev.arandu.culturalships.ai.world.NavalWorldScenariosSelfCheck;
import dev.arandu.culturalships.command.CulturalShipsCommands;
import dev.arandu.culturalships.config.CulturalShipConfig;
import dev.arandu.culturalships.registry.CulturalShipCatalog;
import dev.arandu.culturalships.registry.CulturalShipRegistry;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;

/**
 * Isolated Small Ships bootstrap bridge: ONLY classloaded when `ModList.get().isLoaded("smallships")` is true.
 * Guarantees that `culturalships` + `tribesofmca` never touch Small Ships classes when `smallships` is absent.
 */
public final class SmallShipsBootstrapBridge {
    private SmallShipsBootstrapBridge() {
    }

    public static void init(IEventBus modEventBus) {
        CulturalShipConfig.register();
        CulturalShipRegistry.init(modEventBus);
        modEventBus.addListener(SmallShipsBootstrapBridge::onCommonSetup);

        MinecraftForge.EVENT_BUS.register(NavalSimulationManager.class);
        MinecraftForge.EVENT_BUS.register(NavalCommands.class);
        MinecraftForge.EVENT_BUS.register(NavalProfessionInteractionHandler.class);
        MinecraftForge.EVENT_BUS.register(CulturalShipsCommands.class);
        MinecraftForge.EVENT_BUS.register(NavalPilotSelfCheck.class);
        MinecraftForge.EVENT_BUS.register(NavalWorldScenariosSelfCheck.class);
    }

    private static void onCommonSetup(FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            CulturalShipRegistry.registerShipTypes();
            SmallShipsRuntimeProvider.bindIntoTribesBridge();
            CulturalShipsMod.LOGGER.info(
                "Registered {} custom Cultural Ships vessels ({} total catalog entries with {} Small Ships links).",
                CulturalShipCatalog.custom().size(),
                CulturalShipCatalog.all().size(),
                CulturalShipCatalog.all().size() - CulturalShipCatalog.custom().size()
            );
        });
    }
}
