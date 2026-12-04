package dev.arandu.mythicequines.production;

import net.minecraft.world.entity.animal.horse.AbstractHorse;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.core.animation.AnimatableManager;
import software.bernie.geckolib.util.GeckoLibUtil;

import java.util.Map;
import java.util.WeakHashMap;

/** Per-horse static horn object; no animation controller or gameplay state. */
public final class ProductionHornAnimatable implements GeoAnimatable {
    private static final Map<AbstractHorse, ProductionHornAnimatable> INSTANCES = new WeakHashMap<>();
    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);

    private ProductionHornAnimatable() {}

    public static synchronized ProductionHornAnimatable get(AbstractHorse horse) {
        return INSTANCES.computeIfAbsent(horse, ignored -> new ProductionHornAnimatable());
    }

    @Override public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {}
    @Override public AnimatableInstanceCache getAnimatableInstanceCache() { return cache; }
    @Override public double getTick(Object relatedObject) { return 0.0D; }
}
