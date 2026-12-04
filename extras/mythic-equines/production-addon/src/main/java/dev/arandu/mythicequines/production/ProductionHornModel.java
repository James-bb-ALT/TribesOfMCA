package dev.arandu.mythicequines.production;

import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public final class ProductionHornModel extends GeoModel<ProductionHornAnimatable> {
    @Override public ResourceLocation getModelResource(ProductionHornAnimatable object) { return id("geo/mythic_horn.geo.json"); }
    @Override public ResourceLocation getTextureResource(ProductionHornAnimatable object) { return id("textures/neutral_diagnostic.png"); }
    @Override public ResourceLocation getAnimationResource(ProductionHornAnimatable object) { return id("animations/empty.animation.json"); }
    private static ResourceLocation id(String path) { return new ResourceLocation(MythicEquinesProduction.MOD_ID, path); }
}
