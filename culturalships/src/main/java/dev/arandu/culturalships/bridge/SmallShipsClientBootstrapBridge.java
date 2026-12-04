package dev.arandu.culturalships.bridge;

import dev.arandu.culturalships.client.CulturalShipsClient;
import dev.arandu.culturalships.client.CulturalShipsClientShowcase;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;

/**
 * Isolated client-only bridge classloaded strictly when `smallships` is present.
 */
public final class SmallShipsClientBootstrapBridge {
    private SmallShipsClientBootstrapBridge() {
    }

    public static void init(IEventBus modEventBus) {
        modEventBus.register(CulturalShipsClient.class);
        MinecraftForge.EVENT_BUS.register(CulturalShipsClientShowcase.class);
    }
}
