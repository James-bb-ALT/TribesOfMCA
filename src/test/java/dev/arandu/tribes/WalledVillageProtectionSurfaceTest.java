package dev.arandu.tribes;

import net.minecraft.world.entity.MobCategory;

public final class WalledVillageProtectionSurfaceTest {
    public static void main(String[] args) {
        if (!WalledVillageProtection.isAtSurface(64, 64)) throw new AssertionError("surface-level mob must count");
        if (WalledVillageProtection.isAtSurface(63, 64)) throw new AssertionError("underground mob must not count");
        if (!WalledVillageProtection.isAtSurface(72, 64)) throw new AssertionError("mob above the terrain surface must count");
        if (!WalledVillageProtection.isDangerousMob(false, MobCategory.MONSTER, false))
            throw new AssertionError("modded monsters must count even without the Enemy marker");
        if (!WalledVillageProtection.isDangerousMob(true, MobCategory.CREATURE, false))
            throw new AssertionError("Enemy marker must count for non-monster categories");
        if (!WalledVillageProtection.isDangerousMob(false, MobCategory.CREATURE, true))
            throw new AssertionError("mobs targeting villagers must count");
        if (WalledVillageProtection.isDangerousMob(false, MobCategory.CREATURE, false))
            throw new AssertionError("non-hostile mobs without a villager target must not count");
        System.out.println("WalledVillageProtectionSurfaceTest: surface threshold OK");
    }
}
