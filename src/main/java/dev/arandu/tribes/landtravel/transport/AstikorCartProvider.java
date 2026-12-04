package dev.arandu.tribes.landtravel.transport;

import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraftforge.registries.ForgeRegistries;
import org.jetbrains.annotations.Nullable;

import java.lang.reflect.Method;

/**
 * Isolated reflective adapter for AstikorCarts Redux (astikorcartsredux 1.2.5).
 * Respects strict hitch mutex so no horse can ever be bound to both Icy's cart and Astikor's cart.
 */
public final class AstikorCartProvider implements TransportProvider {
    private final boolean heavyCargo;

    public AstikorCartProvider(boolean heavyCargo) {
        this.heavyCargo = heavyCargo;
    }

    @Override public String providerId() { return heavyCargo ? "astikor_supply_cart" : "astikor_animal_cart"; }
    @Override public boolean isAvailable() { return TransportCapabilityRegistry.isAstikorCartsActive(); }
    @Override public TransportClass transportClass() { return heavyCargo ? TransportClass.HEAVY_WAGON : TransportClass.LIGHT_CART; }

    @Override
    public @Nullable Entity spawnTransportUnit(ServerLevel level, BlockPos pos, String cultureId, boolean preferDraft) {
        if (!isAvailable() || level == null || pos == null) return null;
        String key = heavyCargo ? "astikorcartsredux:supply_cart" : "astikorcartsredux:animal_cart";
        EntityType<?> type = ForgeRegistries.ENTITY_TYPES.getValue(new ResourceLocation(key));
        if (type == null) return null;
        Entity ent = type.create(level);
        if (ent == null) return null;
        ent.moveTo(pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5, 0.0f, 0.0f);
        level.addFreshEntity(ent);
        return ent;
    }

    public static boolean isPullingAstikorCart(Entity horse) {
        if (horse == null || !TransportCapabilityRegistry.isAstikorCartsActive()) return false;
        try {
            for (Entity near : horse.level().getEntities(horse, horse.getBoundingBox().inflate(8.0))) {
                Class<?> drawn = Class.forName("com.jusipat.astikorcartsredux.entity.AbstractDrawnEntity");
                if (drawn.isInstance(near)) {
                    Method getPulling = drawn.getMethod("getPulling");
                    if (horse.equals(getPulling.invoke(near))) return true;
                }
            }
        } catch (Throwable ignored) {}
        return false;
    }

    @Override
    public boolean canHitch(Entity horseOrMount, @Nullable Entity existingCart) {
        if (!isAvailable() || horseOrMount == null) return false;
        if (IcyHorseProvider.isAlreadyHitchedToIcyCart(horseOrMount)) return false;
        return !isPullingAstikorCart(horseOrMount);
    }

    @Override
    public boolean hitch(Entity horseOrMount, Entity cart) {
        if (!canHitch(horseOrMount, cart) || cart == null) return false;
        try {
            Class<?> drawn = Class.forName("com.jusipat.astikorcartsredux.entity.AbstractDrawnEntity");
            if (!drawn.isInstance(cart)) return false;
            Method setPulling = drawn.getMethod("setPulling", Entity.class);
            setPulling.invoke(cart, horseOrMount);
            return true;
        } catch (Throwable ignored) {
            return false;
        }
    }

    @Override
    public void unhitch(Entity horseOrMount, Entity cart) {
        if (cart == null || !isAvailable()) return;
        try {
            Class<?> drawn = Class.forName("com.jusipat.astikorcartsredux.entity.AbstractDrawnEntity");
            if (drawn.isInstance(cart)) {
                Method setPulling = drawn.getMethod("setPulling", Entity.class);
                setPulling.invoke(cart, new Object[]{null});
            }
        } catch (Throwable ignored) {}
    }
}
