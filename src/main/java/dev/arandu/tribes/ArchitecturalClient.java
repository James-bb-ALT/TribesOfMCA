package dev.arandu.tribes;

import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

/** Cutout straw fibers are baked into the chunk mesh; registers invisible seat renderer. */
@Mod.EventBusSubscriber(modid="tribesofmca",bus=Mod.EventBusSubscriber.Bus.MOD,value=Dist.CLIENT)
public final class ArchitecturalClient {
    @SubscribeEvent public static void setup(FMLClientSetupEvent event){
        event.enqueueWork(()->net.minecraft.client.renderer.ItemBlockRenderTypes.setRenderLayer(
            net.minecraftforge.registries.ForgeRegistries.BLOCKS.getValue(new ResourceLocation("tribesofmca","thatch_eave")),
            net.minecraft.client.renderer.RenderType.cutout()));
    }

    @SubscribeEvent public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event){
        event.registerEntityRenderer(ArchitecturalBlocks.SEAT_ENTITY.get(), NoopSeatRenderer::new);
    }

    private static final class NoopSeatRenderer extends EntityRenderer<SeatEntity> {
        NoopSeatRenderer(EntityRendererProvider.Context ctx) { super(ctx); }
        @Override public boolean shouldRender(SeatEntity entity, Frustum frustum, double x, double y, double z) { return false; }
        @Override public ResourceLocation getTextureLocation(SeatEntity entity) { return new ResourceLocation("minecraft", "textures/block/oak_planks.png"); }
    }

    private ArchitecturalClient(){}
}
