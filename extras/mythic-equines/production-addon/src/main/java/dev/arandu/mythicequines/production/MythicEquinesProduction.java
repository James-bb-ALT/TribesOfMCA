package dev.arandu.mythicequines.production;

import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.simple.SimpleChannel;
import net.minecraftforge.fml.common.Mod;

@Mod(MythicEquinesProduction.MOD_ID)
public final class MythicEquinesProduction {
    public static final String MOD_ID = "mythicequineproduction";
    private static final String PROTOCOL = "1";
    public static final SimpleChannel NETWORK = NetworkRegistry.newSimpleChannel(
            new ResourceLocation(MOD_ID, "main"), () -> PROTOCOL, PROTOCOL::equals, PROTOCOL::equals);

    public MythicEquinesProduction() {
        NETWORK.registerMessage(0, ProductionVariantSyncPacket.class,
                ProductionVariantSyncPacket::encode, ProductionVariantSyncPacket::decode,
                ProductionVariantSyncPacket::handle);
    }
}
