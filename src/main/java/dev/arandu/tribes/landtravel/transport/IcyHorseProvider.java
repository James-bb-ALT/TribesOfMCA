package dev.arandu.tribes.landtravel.transport;

import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.animal.horse.AbstractHorse;
import net.minecraftforge.registries.ForgeRegistries;
import org.jetbrains.annotations.Nullable;

import java.lang.reflect.Method;

/**
 * Isolated reflective adapter for Icy's Better Horses (icys_better_horses 2.1.8).
 * Distinguishes draft breeds (Shire/Belgian/Clydesdale/Percheron) from swift mounts,
 * exposes BhWagonHitch status safely without hard linking external classes.
 */
public final class IcyHorseProvider implements TransportProvider {
    private static final String[] DRAFT_BREEDS = {
        "icys_better_horses:shire_horse",
        "icys_better_horses:belgian_horse",
        "icys_better_horses:clydesdale_horse",
        "icys_better_horses:percheron_horse"
    };
    private static final String[] LIGHT_BREEDS = {
        "icys_better_horses:arabian_horse",
        "icys_better_horses:mustang_horse",
        "icys_better_horses:quarter_horse",
        "icys_better_horses:morgan_horse"
    };

    private final boolean draft;

    public IcyHorseProvider(boolean draft) {
        this.draft = draft;
    }

    @Override public String providerId() { return draft ? "icy_draft_horse" : "icy_swift_horse"; }
    @Override public boolean isAvailable() { return TransportCapabilityRegistry.isIcyHorsesActive(); }
    @Override public TransportClass transportClass() { return draft ? TransportClass.PACK_ANIMAL : TransportClass.LIGHT_MOUNT; }

    @Override
    public @Nullable Entity spawnTransportUnit(ServerLevel level, BlockPos pos, String cultureId, boolean preferDraft) {
        if (!isAvailable() || level == null || pos == null) return null;
        String[] pool = (draft || preferDraft) ? DRAFT_BREEDS : LIGHT_BREEDS;
        for (String rl : pool) {
            EntityType<?> type = ForgeRegistries.ENTITY_TYPES.getValue(new ResourceLocation(rl));
            if (type == null) continue;
            Entity ent = type.create(level);
            if (ent == null) continue;
            ent.moveTo(pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5, 0.0f, 0.0f);
            if (ent instanceof AbstractHorse ah) ah.setTamed(true);
            if (ent instanceof Mob m) m.setPersistenceRequired();
            level.addFreshEntity(ent);
            return ent;
        }
        return null;
    }

    public static boolean isAlreadyHitchedToIcyCart(Entity horse) {
        if (!(horse instanceof Mob m) || !TransportCapabilityRegistry.isIcyHorsesActive()) return false;
        try {
            Class<?> hitchCls = Class.forName("icy.betterhorses.net.BhWagonHitch");
            Method hitchedM = hitchCls.getMethod("hitched", Mob.class);
            Object res = hitchedM.invoke(null, m);
            return Boolean.TRUE.equals(res);
        } catch (Throwable ignored) {
            return false;
        }
    }

    @Override public boolean canHitch(Entity horseOrMount, @Nullable Entity existingCart) { return false; }
    @Override public boolean hitch(Entity horseOrMount, Entity cart) { return false; }
    @Override public void unhitch(Entity horseOrMount, Entity cart) {}
}
