package dev.arandu.tribes.landtravel.transport;

import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.animal.horse.AbstractHorse;
import net.minecraftforge.registries.ForgeRegistries;
import org.jetbrains.annotations.Nullable;

import java.lang.reflect.Method;

/**
 * Isolated reflective adapter for Icy's Better Horses HorseCartEntity.
 * Enforces strict mutual exclusion against Astikor carts.
 */
public final class IcyCartProvider implements TransportProvider {
    public IcyCartProvider() {}

    @Override public String providerId() { return "icy_horse_cart"; }
    @Override public boolean isAvailable() { return TransportCapabilityRegistry.isIcyHorsesActive(); }
    @Override public TransportClass transportClass() { return TransportClass.HEAVY_WAGON; }

    @Override
    public @Nullable Entity spawnTransportUnit(ServerLevel level, BlockPos pos, String cultureId, boolean preferDraft) {
        if (!isAvailable() || level == null || pos == null) return null;
        try {
            EntityType<?> cartType = ForgeRegistries.ENTITY_TYPES.getValue(new ResourceLocation("icys_better_horses:horse_cart"));
            if (cartType == null) return null;
            Entity cart = cartType.create(level);
            if (cart == null) return null;
            cart.moveTo(pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5, 0.0f, 0.0f);
            level.addFreshEntity(cart);
            return cart;
        } catch (Throwable ignored) {
            return null;
        }
    }

    @Override
    public boolean canHitch(Entity horseOrMount, @Nullable Entity existingCart) {
        if (!isAvailable() || !(horseOrMount instanceof AbstractHorse)) return false;
        if (IcyHorseProvider.isAlreadyHitchedToIcyCart(horseOrMount)) return false;
        return !AstikorCartProvider.isPullingAstikorCart(horseOrMount);
    }

    @Override
    public boolean hitch(Entity horseOrMount, Entity cart) {
        if (!canHitch(horseOrMount, cart) || cart == null) return false;
        try {
            Class<?> cartCls = Class.forName("icy.betterhorses.net.entity.HorseCartEntity");
            if (!cartCls.isInstance(cart)) return false;
            Method bindTo = cartCls.getMethod("bindTo", AbstractHorse.class);
            bindTo.invoke(cart, (AbstractHorse) horseOrMount);
            return true;
        } catch (Throwable ignored) {
            return false;
        }
    }

    @Override
    public void unhitch(Entity horseOrMount, Entity cart) {
        if (cart == null || !isAvailable()) return;
        try {
            Class<?> cartCls = Class.forName("icy.betterhorses.net.entity.HorseCartEntity");
            if (cartCls.isInstance(cart)) {
                Method bindTo = cartCls.getMethod("bindTo", AbstractHorse.class);
                bindTo.invoke(cart, new Object[]{null});
            }
        } catch (Throwable ignored) {}
    }
}
