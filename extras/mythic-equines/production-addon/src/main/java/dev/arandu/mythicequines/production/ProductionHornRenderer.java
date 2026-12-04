package dev.arandu.mythicequines.production;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoObjectRenderer;

public final class ProductionHornRenderer extends GeoObjectRenderer<ProductionHornAnimatable> {
    public ProductionHornRenderer() { super(new ProductionHornModel()); }

    public void renderAt(PoseStack stack, ProductionHornAnimatable object, MultiBufferSource buffers,
                         float partialTick, int light) {
        ResourceLocation texture = getTextureLocation(object);
        RenderType type = getRenderType(object, texture, buffers, partialTick);
        VertexConsumer consumer = buffers.getBuffer(type);
        render(stack, object, buffers, type, consumer, light);
    }

    @Override public void preRender(PoseStack stack, ProductionHornAnimatable object, BakedGeoModel model,
                                    MultiBufferSource buffers, VertexConsumer consumer, boolean reRender,
                                    float partialTick, int light, int overlay,
                                    float red, float green, float blue, float alpha) {
        // The Icy head transform is already the GeoObjectRenderer origin.
    }
}
