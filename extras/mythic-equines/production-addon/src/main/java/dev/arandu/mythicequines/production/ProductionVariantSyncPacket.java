package dev.arandu.mythicequines.production;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.network.NetworkEvent;

import java.util.UUID;
import java.util.function.Supplier;

/** Syncs server-only entity tags to tracking clients for renderer selection. */
public record ProductionVariantSyncPacket(UUID entityId, String variant) {
    public ProductionVariantSyncPacket(FriendlyByteBuf buffer) {
        this(buffer.readUUID(), buffer.readUtf(16));
    }

    public static void encode(ProductionVariantSyncPacket packet, FriendlyByteBuf buffer) {
        buffer.writeUUID(packet.entityId);
        buffer.writeUtf(packet.variant, 16);
    }

    public static ProductionVariantSyncPacket decode(FriendlyByteBuf buffer) {
        return new ProductionVariantSyncPacket(buffer);
    }

    public static void handle(ProductionVariantSyncPacket packet, Supplier<NetworkEvent.Context> contextSupplier) {
        NetworkEvent.Context context = contextSupplier.get();
        context.enqueueWork(() -> DistExecutor.unsafeRunWhenOn(Dist.CLIENT,
                () -> () -> ProductionVariantClientCache.apply(packet.entityId, packet.variant)));
        context.setPacketHandled(true);
    }
}
