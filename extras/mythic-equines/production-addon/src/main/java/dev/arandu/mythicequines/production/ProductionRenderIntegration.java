package dev.arandu.mythicequines.production;

import icy.betterhorses.net.ModEntities;
import icy.betterhorses.net.client.render.BhHorseRenderer;
import icy.betterhorses.net.client.render.BhHorseModel;
import icy.betterhorses.net.client.render.BhUnicornHornLayer;
import icy.betterhorses.net.entity.BhBreedHorse;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.world.entity.EntityType;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.util.ObfuscationReflectionHelper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.List;

@Mod.EventBusSubscriber(modid = MythicEquinesProduction.MOD_ID,
        bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class ProductionRenderIntegration {
    private static final Logger LOGGER = LoggerFactory.getLogger("MythicEquinesProduction");
    private ProductionRenderIntegration() {}

    @SubscribeEvent
    public static void addLayers(EntityRenderersEvent.AddLayers event) {
        attach(event, ModEntities.ARABIAN_HORSE.get(), true);
        attach(event, ModEntities.ANDALUSIAN_HORSE.get(), false);
    }

    private static <T extends BhBreedHorse> void attach(EntityRenderersEvent.AddLayers event, EntityType<T> type,
                                                       boolean small) {
        @SuppressWarnings("unchecked")
        BhHorseRenderer<T> renderer = (BhHorseRenderer<T>) (Object) event.getRenderer(type);
        if (renderer == null) throw new IllegalStateException("Icy renderer is missing for " + type);
        if (small) {
            if (ModList.get().isLoaded("caverns_and_chasms")) retainNativeHornForOrdinaryHorses(renderer);
            renderer.addLayer(new ProductionUnicornHornLayer<>(renderer));
        } else {
            renderer.addLayer(new ProductionPegasusLayer<>(renderer));
        }
        LOGGER.info("Added Mythic Equines production candidate layers to Icy renderer {} ({})",
                type, renderer.getClass().getName());
    }

    private static <T extends BhBreedHorse> void retainNativeHornForOrdinaryHorses(BhHorseRenderer<T> renderer) {
        List<RenderLayer<T, BhHorseModel<T>>> layers = ObfuscationReflectionHelper.getPrivateValue(
                LivingEntityRenderer.class, renderer, "f_115291_"); // LivingEntityRenderer.layers, Forge 1.20.1 SRG
        for (int i = 0; i < layers.size(); i++) {
            RenderLayer<T, BhHorseModel<T>> nativeLayer = layers.get(i);
            if (!(nativeLayer instanceof BhUnicornHornLayer<?>)) continue;
            layers.set(i, new RenderLayer<>(renderer) {
                @Override
                public void render(PoseStack stack, MultiBufferSource buffers, int light, T horse,
                                   float swing, float amount, float partialTick, float age, float yaw, float pitch) {
                    if (horse.isBaby() || !ProductionVariantClientCache.isUnicorn(horse))
                        nativeLayer.render(stack, buffers, light, horse, swing, amount, partialTick, age, yaw, pitch);
                }
            });
        }
    }
}
