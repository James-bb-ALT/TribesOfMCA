package dev.arandu.tribes;

import dev.arandu.tribes.politics.DwarfIdentityPolicy;
import java.lang.reflect.Method;
import java.util.UUID;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.registries.ForgeRegistries;

/**
 * Clean dual-interaction bridge between Dwarf's Tyranny NPCs and MCA Reborn:
 * - Normal right-click: preserves 100% of Dwarf's Tyranny native trades, quests, and GUIs.
 * - Shift + right-click: opens MCA Reborn's full InteractScreen via a linked silent/invisible MCA dwarf proxy.
 */
final class DwarfTyrannyMcaBridge {
    private static final String PROXY_UUID_KEY = "tribes_mca_proxy_uuid";

    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public void onEntityInteract(PlayerInteractEvent.EntityInteract event) {
        if (event.getHand() != InteractionHand.MAIN_HAND) return;
        Player player = event.getEntity();
        if (!player.isShiftKeyDown()) return;
        Entity target = event.getTarget();
        ResourceLocation key = ForgeRegistries.ENTITY_TYPES.getKey(target.getType());
        if (key == null || !"dwarfs_tyranny".equals(key.getNamespace())
            || !DwarfIdentityPolicy.supports(key.toString())
            || !(target instanceof Mob dwarf) || !dwarf.isAlive()) {
            return;
        }

        if (!(event.getLevel() instanceof ServerLevel level) || !(player instanceof ServerPlayer serverPlayer)) {
            event.setCanceled(true);
            event.setCancellationResult(InteractionResult.SUCCESS);
            return;
        }

        Mob proxy = getOrCreateProxy(level, dwarf, key.getPath());
        if (proxy == null) return;
        proxy.moveTo(dwarf.getX(), dwarf.getY(), dwarf.getZ(), dwarf.getYRot(), dwarf.getXRot());

        try {
            Object interactions = proxy.getClass().getMethod("getInteractions").invoke(proxy);
            Method interactAt = interactions.getClass().getMethod("interactAt", Player.class, Vec3.class, InteractionHand.class);
            interactAt.invoke(interactions, serverPlayer, Vec3.ZERO, InteractionHand.MAIN_HAND);
            event.setCanceled(true);
            event.setCancellationResult(InteractionResult.SUCCESS);
        } catch (ReflectiveOperationException | LinkageError ignored) {
            // If MCA is absent or API differs, never break Dwarf's Tyranny.
        }
    }

    private static Mob getOrCreateProxy(ServerLevel level, Mob dwarf, String rolePath) {
        var data = dwarf.getPersistentData();
        if (data.hasUUID(PROXY_UUID_KEY)) {
            UUID id = data.getUUID(PROXY_UUID_KEY);
            Entity existing = level.getEntity(id);
            if (existing instanceof Mob m && m.isAlive()) {
                return m;
            }
        }
        EntityType<?> mcaType = ForgeRegistries.ENTITY_TYPES.getValue(new ResourceLocation("mca", "male_villager"));
        if (mcaType == null) return null;
        Entity raw = mcaType.create(level);
        if (!(raw instanceof Mob proxy)) return null;

        proxy.moveTo(dwarf.getX(), dwarf.getY(), dwarf.getZ(), dwarf.getYRot(), dwarf.getXRot());
        proxy.setNoAi(true);
        proxy.setSilent(true);
        proxy.setInvulnerable(true);
        proxy.setInvisible(true);
        proxy.getPersistentData().putBoolean("tribes_dwarf_proxy", true);
        proxy.getPersistentData().putBoolean("tribes_culture_preserved", true);

        Component displayName = dwarf.hasCustomName() ? dwarf.getCustomName() : dwarf.getName();
        proxy.setCustomName(displayName);
        proxy.setCustomNameVisible(false);

        proxy.finalizeSpawn(level, level.getCurrentDifficultyAt(dwarf.blockPosition()), MobSpawnType.COMMAND, null, null);
        McaOriginTraits.applyDwarfismTrait(proxy);
        if (level.addFreshEntity(proxy)) {
            data.putUUID(PROXY_UUID_KEY, proxy.getUUID());
            return proxy;
        }
        return null;
    }
}
