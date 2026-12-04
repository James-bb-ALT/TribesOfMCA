package dev.arandu.mythicequines.production;

import icy.betterhorses.net.entity.BhBreedHorse;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.network.PacketDistributor;

@Mod.EventBusSubscriber(modid = MythicEquinesProduction.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class ProductionVariantTracking {
    private static final String PEGASUS_TAG = "mythic_equines.pegasus";
    private static final String UNICORN_TAG = "mythic_equines.unicorn";

    private ProductionVariantTracking() {}

    @SubscribeEvent
    public static void startTracking(PlayerEvent.StartTracking event) {
        if (!(event.getEntity() instanceof ServerPlayer player) || !(event.getTarget() instanceof BhBreedHorse horse)) return;
        String variant = horse.getTags().contains(PEGASUS_TAG) ? "pegasus"
                : horse.getTags().contains(UNICORN_TAG) ? "unicorn" : "";
        if (!variant.isEmpty()) send(player, horse, variant);
    }

    @SubscribeEvent
    public static void stopTracking(PlayerEvent.StopTracking event) {
        if (event.getEntity() instanceof ServerPlayer player && event.getTarget() instanceof BhBreedHorse horse) {
            send(player, horse, "");
        }
    }

    private static void send(ServerPlayer player, BhBreedHorse horse, String variant) {
        MythicEquinesProduction.NETWORK.send(PacketDistributor.PLAYER.with(() -> player),
                new ProductionVariantSyncPacket(horse.getUUID(), variant));
    }
}
