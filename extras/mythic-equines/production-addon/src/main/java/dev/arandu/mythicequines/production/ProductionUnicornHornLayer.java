package dev.arandu.mythicequines.production;

import com.mojang.blaze3d.vertex.PoseStack;
import icy.betterhorses.net.client.render.BhHorseModel;
import icy.betterhorses.net.entity.BhBreedHorse;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;

import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public final class ProductionUnicornHornLayer<T extends BhBreedHorse> extends RenderLayer<T, BhHorseModel<T>> {
    private static final org.slf4j.Logger LOGGER = org.slf4j.LoggerFactory.getLogger("MythicEquinesProduction");
    private static final Set<UUID> LOGGED_ENTITIES = ConcurrentHashMap.newKeySet();
    private static final ProductionHornRenderer RENDERER = new ProductionHornRenderer();

    public ProductionUnicornHornLayer(RenderLayerParent<T, BhHorseModel<T>> parent) { super(parent); }

    @Override
    public void render(PoseStack stack, MultiBufferSource buffers, int light, T entity,
                       float limbSwing, float limbSwingAmount, float partialTick,
                       float ageInTicks, float netHeadYaw, float headPitch) {
        if (entity.isInvisible() || entity.isBaby() || !ProductionVariantClientCache.isUnicorn(entity)) return;
        if (LOGGED_ENTITIES.add(entity.getUUID()))
            LOGGER.info("Rendering synced Unicorn horn candidate for tracked Icy entity {} at {}", entity.getType(), entity.blockPosition());
        BhHorseModel<T> model = getParentModel();
        stack.pushPose();
        try {
            model.root().translateAndRotate(stack);
            model.bh_getBody().translateAndRotate(stack);
            model.neck().translateAndRotate(stack);
            model.head().translateAndRotate(stack);
            RENDERER.renderAt(stack, ProductionHornAnimatable.get(entity), buffers, partialTick, light);
        } finally {
            stack.popPose();
        }
    }
}
