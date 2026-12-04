package dev.arandu.tribes;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Supplier;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Mob;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.network.NetworkDirection;
import net.minecraftforge.network.NetworkEvent;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.PacketDistributor;
import net.minecraftforge.network.simple.SimpleChannel;

/**
 * Syncs villager "Origem" (origin culture + immigrant status) to tracking clients for display
 * in MCA's InteractScreen without using Traits.
 */
public final class OriginSyncChannel {
    private static final String PROTOCOL = "1";
    private static final SimpleChannel CHANNEL = NetworkRegistry.newSimpleChannel(
        new ResourceLocation("tribesofmca", "origin_sync"),
        () -> PROTOCOL,
        PROTOCOL::equals,
        PROTOCOL::equals
    );
    private static final Map<Integer, OriginInfo> CLIENT_CACHE = new ConcurrentHashMap<>();
    private static volatile boolean registered;

    public record OriginInfo(String originCulture, boolean immigrant) {}

    public static void init() {
        if (registered) return;
        synchronized (OriginSyncChannel.class) {
            if (registered) return;
            CHANNEL.messageBuilder(OriginPacket.class, 0, NetworkDirection.PLAY_TO_CLIENT)
                .encoder(OriginPacket::encode)
                .decoder(OriginPacket::decode)
                .consumerMainThread(OriginPacket::handle)
                .add();
            registered = true;
        }
    }

    public static OriginInfo getClientOrigin(int entityId) {
        return CLIENT_CACHE.get(entityId);
    }

    public static void syncToTracking(Mob npc) {
        if (npc == null || npc.level().isClientSide) return;
        String origin = McaOriginTraits.originCulture(npc);
        if (origin.isEmpty()) return;
        boolean immigrant = McaOriginTraits.isImmigrant(npc);
        CHANNEL.send(PacketDistributor.TRACKING_ENTITY.with(() -> npc), new OriginPacket(npc.getId(), origin, immigrant));
    }

    @SubscribeEvent
    public void onStartTracking(PlayerEvent.StartTracking event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) return;
        if (!(event.getTarget() instanceof Mob npc) || !McaCultureBridge.isMca(npc)) return;
        sendOriginToPlayer(player, npc);
    }

    @SubscribeEvent
    public void onEntityInteract(PlayerInteractEvent.EntityInteract event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) return;
        if (!(event.getTarget() instanceof Mob npc) || !McaCultureBridge.isMca(npc)) return;
        sendOriginToPlayer(player, npc);
    }

    private static void sendOriginToPlayer(ServerPlayer player, Mob npc) {
        String origin = McaOriginTraits.originCulture(npc);
        if (origin.isEmpty() && npc.level() instanceof ServerLevel level) {
            String detected = McaOriginTraits.detectStructureCulture(level, npc.blockPosition());
            if (detected != null) {
                McaOriginTraits.markNativeOrigin(npc, detected);
                origin = detected;
            }
        }
        if (origin.isEmpty()) return;
        boolean immigrant = McaOriginTraits.isImmigrant(npc);
        CHANNEL.send(PacketDistributor.PLAYER.with(() -> player), new OriginPacket(npc.getId(), origin, immigrant));
    }

    public record OriginPacket(int entityId, String originCulture, boolean immigrant) {
        static void encode(OriginPacket msg, FriendlyByteBuf buf) {
            buf.writeVarInt(msg.entityId);
            buf.writeUtf(msg.originCulture, 64);
            buf.writeBoolean(msg.immigrant);
        }

        static OriginPacket decode(FriendlyByteBuf buf) {
            return new OriginPacket(buf.readVarInt(), buf.readUtf(64), buf.readBoolean());
        }

        static void handle(OriginPacket msg, Supplier<NetworkEvent.Context> ctx) {
            ctx.get().enqueueWork(() -> CLIENT_CACHE.put(msg.entityId, new OriginInfo(msg.originCulture, msg.immigrant)));
            ctx.get().setPacketHandled(true);
        }
    }
}
