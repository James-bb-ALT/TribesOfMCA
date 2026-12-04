package dev.arandu.tribes.landtravel.transport;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.animal.horse.AbstractHorse;
import net.minecraft.world.entity.animal.horse.Donkey;
import net.minecraft.world.entity.animal.horse.Horse;
import net.minecraft.world.entity.animal.horse.Mule;
import org.jetbrains.annotations.Nullable;

/**
 * Always-available vanilla horse / donkey / mule provider requiring zero external mods or players.
 */
public final class VanillaHorseProvider implements TransportProvider {
    private final TransportClass kind;

    public VanillaHorseProvider(boolean packMule) {
        this.kind = packMule ? TransportClass.PACK_ANIMAL : TransportClass.LIGHT_MOUNT;
    }

    @Override public String providerId() { return kind == TransportClass.PACK_ANIMAL ? "vanilla_mule" : "vanilla_horse"; }
    @Override public boolean isAvailable() { return true; }
    @Override public TransportClass transportClass() { return kind; }

    @Override
    public @Nullable Entity spawnTransportUnit(ServerLevel level, BlockPos pos, String cultureId, boolean preferDraft) {
        if (level == null || pos == null) return null;
        if (kind == TransportClass.PACK_ANIMAL) {
            Mule mule = EntityType.MULE.create(level);
            if (mule == null) {
                Donkey donkey = EntityType.DONKEY.create(level);
                if (donkey == null) return null;
                configureTamedHorse(donkey, pos);
                donkey.setChest(true);
                level.addFreshEntity(donkey);
                return donkey;
            }
            configureTamedHorse(mule, pos);
            mule.setChest(true);
            level.addFreshEntity(mule);
            return mule;
        }
        Horse horse = EntityType.HORSE.create(level);
        if (horse == null) return null;
        configureTamedHorse(horse, pos);
        level.addFreshEntity(horse);
        return horse;
    }

    private static void configureTamedHorse(AbstractHorse horse, BlockPos pos) {
        horse.moveTo(pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5, 0.0f, 0.0f);
        horse.setTamed(true);
        horse.setPersistenceRequired();
    }

    @Override public boolean canHitch(Entity horseOrMount, @Nullable Entity existingCart) { return false; }
    @Override public boolean hitch(Entity horseOrMount, Entity cart) { return false; }
    @Override public void unhitch(Entity horseOrMount, Entity cart) {}
}
