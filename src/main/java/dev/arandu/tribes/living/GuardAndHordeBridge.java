package dev.arandu.tribes.living;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.fml.ModList;
import org.jetbrains.annotations.Nullable;

import java.lang.reflect.Method;
import java.util.Optional;
import java.util.UUID;

/**
 * Runtime-safe compatibility layer for Guard Villagers, MCA Mob Compatibility
 * (transactional enlistHired), MCA personal identity reads, and Enhanced Hordes 2.0 tags/rules.
 * Zero hard-dependency crashes if optional mods are absent.
 */
public final class GuardAndHordeBridge {
    public static final ResourceLocation GUARD_ENTITY_ID = new ResourceLocation("guardvillagers", "guard");
    public static final TagKey<EntityType<?>> EH_HORDES_TAG = TagKey.create(Registries.ENTITY_TYPE, new ResourceLocation("forge", "hordes"));
    public static final TagKey<EntityType<?>> EH_LEAPING_TAG = TagKey.create(Registries.ENTITY_TYPE, new ResourceLocation("forge", "leaping_mobs"));
    public static final TagKey<Block> EH_HORDE_BREAKABLE = TagKey.create(Registries.BLOCK, new ResourceLocation("forge", "horde_breakable"));
    public static final TagKey<Block> EH_HORDE_UNBREAKABLE = TagKey.create(Registries.BLOCK, new ResourceLocation("forge", "horde_unbreakable"));

    private static volatile boolean mcaCompatChecked;
    private static volatile @Nullable Method enlistHiredMethod;
    private static volatile @Nullable Method outcomeAcceptedMethod;
    private static volatile @Nullable Method outcomeActorMethod;

    private static volatile boolean guardMethodsChecked;
    private static volatile @Nullable Method guardSetPatrolPos;
    private static volatile @Nullable Method guardSetPatrolling;
    private static volatile @Nullable Method guardGetPatrolPos;

    private GuardAndHordeBridge() {}

    public static boolean isGuardVillagersLoaded() {
        var ml = ModList.get();
        return ml != null && ml.isLoaded("guardvillagers");
    }

    public static boolean isMcaMobCompatLoaded() {
        var ml = ModList.get();
        return ml != null && ml.isLoaded("mcamobcompat");
    }

    public static boolean isEnhancedHordesLoaded() {
        var ml = ModList.get();
        return ml != null && ml.isLoaded("enhanced_hordes");
    }

    public static boolean isGuardEntity(Entity entity) {
        if (entity == null) return false;
        if (entity.getTags().contains("tribes_guard")) return true;
        ResourceLocation key = BuiltInRegistries.ENTITY_TYPE.getKey(entity.getType());
        return GUARD_ENTITY_ID.equals(key) || entity.getClass().getName().contains("tallestegg.guardvillagers.entities.Guard");
    }

    public static boolean isEnhancedHordeMember(Entity entity) {
        return entity != null && entity.getType().is(EH_HORDES_TAG);
    }

    public static boolean isEnhancedHordeLeaper(Entity entity) {
        return entity != null && entity.getType().is(EH_LEAPING_TAG);
    }

    public static boolean isHordeUnbreakable(BlockState state) {
        return state != null && state.is(EH_HORDE_UNBREAKABLE);
    }

    public static boolean isHordeBreakable(BlockState state) {
        return state != null && state.is(EH_HORDE_BREAKABLE);
    }

    /**
     * Atomically convert an adult MCA/Vanilla villager into a Guard Villagers Guard preserving MCA
     * identity/family/personality via `mcamobcompat`'s `CharacterTransitions.enlistHired` when installed,
     * falling back cleanly to tagged militia guard when optional mods are absent.
     * Never allows both the original villager and enlisted guard to coexist alive.
     */
    public static @Nullable Mob convertVillagerToGuard(
        ServerLevel level,
        Villager sourceVillager,
        SettlementRecord settlement,
        @Nullable BlockPos postPos
    ) {
        if (level == null || sourceVillager == null || !sourceVillager.isAlive() || sourceVillager.isBaby()) {
            return null;
        }
        String settlementId = settlement.settlementId;
        String cultureId = settlement.civilizationId;
        String savedName = sourceVillager.hasCustomName() && sourceVillager.getCustomName() != null
            ? sourceVillager.getCustomName().getString()
            : sourceVillager.getDisplayName().getString();
        String personality = dev.arandu.tribes.politics.McaPersonalityReader.read(sourceVillager);

        Optional<EntityType<?>> guardTypeOpt = BuiltInRegistries.ENTITY_TYPE.getOptional(GUARD_ENTITY_ID);
        if (guardTypeOpt.isPresent()) {
            EntityType<?> guardType = guardTypeOpt.get();
            // Path A: MCA Mob Compatibility verified atomic transition preserving GuardIdentityStore
            Mob bridgedGuard = tryEnlistViaMcaCompat(level, sourceVillager, guardType);
            if (bridgedGuard != null) {
                stampGuardMetadata(bridgedGuard, settlementId, cultureId, personality, postPos);
                equipDefaultGuardGear(bridgedGuard);
                return bridgedGuard;
            }
            // Path B: Direct Guard Villagers spawn with atomic original villager removal
            Entity created = guardType.create(level);
            if (created instanceof Mob guardMob) {
                guardMob.moveTo(sourceVillager.getX(), sourceVillager.getY(), sourceVillager.getZ(), sourceVillager.getYRot(), sourceVillager.getXRot());
                if (!savedName.isEmpty()) {
                    guardMob.setCustomName(net.minecraft.network.chat.Component.literal(savedName));
                }
                guardMob.setPersistenceRequired();
                stampGuardMetadata(guardMob, settlementId, cultureId, personality, postPos);
                equipDefaultGuardGear(guardMob);
                sourceVillager.discard(); // Strictly atomic: never keep both alive
                level.addFreshEntity(guardMob);
                return guardMob;
            }
        }

        // Path C: Vanilla/MCA native militia defender when guardvillagers mod is not installed
        stampGuardMetadata(sourceVillager, settlementId, cultureId, personality, postPos);
        equipDefaultGuardGear(sourceVillager);
        return sourceVillager;
    }

    public static void assignPatrolPost(Mob guard, BlockPos postPos) {
        if (guard == null || postPos == null) return;
        guard.getPersistentData().putLong("tribes_guard_post", postPos.asLong());
        ensureGuardReflection(guard);
        try {
            if (guardSetPatrolPos != null) guardSetPatrolPos.invoke(guard, postPos);
            if (guardSetPatrolling != null) guardSetPatrolling.invoke(guard, true);
        } catch (ReflectiveOperationException | LinkageError ignored) {
        }
    }

    public static @Nullable BlockPos readGuardPost(Mob guard) {
        if (guard == null) return null;
        if (guard.getPersistentData().contains("tribes_guard_post")) {
            return BlockPos.of(guard.getPersistentData().getLong("tribes_guard_post"));
        }
        ensureGuardReflection(guard);
        try {
            if (guardGetPatrolPos != null) {
                Object res = guardGetPatrolPos.invoke(guard);
                if (res instanceof BlockPos bp) return bp;
            }
        } catch (ReflectiveOperationException | LinkageError ignored) {
        }
        return null;
    }

    private static void equipDefaultGuardGear(Mob guard) {
        if (guard.getItemBySlot(EquipmentSlot.MAINHAND).isEmpty()) {
            guard.setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(Items.IRON_SWORD));
        }
        if (guard.getItemBySlot(EquipmentSlot.CHEST).isEmpty()) {
            guard.setItemSlot(EquipmentSlot.CHEST, new ItemStack(Items.IRON_CHESTPLATE));
        }
    }

    private static void stampGuardMetadata(
        Mob guard,
        String settlementId,
        String cultureId,
        @Nullable String personality,
        @Nullable BlockPos postPos
    ) {
        guard.addTag("tribes_guard");
        guard.getPersistentData().putString("tribes_living_settlement", settlementId);
        guard.getPersistentData().putString("tribes_guard_culture", cultureId);
        if (personality != null && !personality.isEmpty()) {
            guard.getPersistentData().putString("tribes_guard_personality", personality);
        }
        if (postPos != null) {
            assignPatrolPost(guard, postPos);
        }
    }

    private static @Nullable Mob tryEnlistViaMcaCompat(ServerLevel level, Villager source, EntityType<?> guardType) {
        if (!isMcaMobCompatLoaded()) return null;
        try {
            if (!mcaCompatChecked) {
                mcaCompatChecked = true;
                Class<?> ct = Class.forName("dev.otectus.mcamobcompat.character.CharacterTransitions");
                enlistHiredMethod = ct.getMethod("enlistHired",
                    ServerLevel.class, Villager.class, EntityType.class, net.minecraft.server.level.ServerPlayer.class, Object.class);
                Class<?> outCls = Class.forName("dev.otectus.mcamobcompat.character.CharacterTransitions$Outcome");
                outcomeAcceptedMethod = outCls.getMethod("accepted");
                outcomeActorMethod = outCls.getMethod("actor");
            }
            if (enlistHiredMethod != null) {
                Object outcome = enlistHiredMethod.invoke(null, level, source, guardType, null, null);
                if (outcome != null && outcomeAcceptedMethod != null && Boolean.TRUE.equals(outcomeAcceptedMethod.invoke(outcome))) {
                    Object actor = outcomeActorMethod != null ? outcomeActorMethod.invoke(outcome) : null;
                    if (actor instanceof Mob m) return m;
                }
            }
        } catch (ReflectiveOperationException | LinkageError | RuntimeException ignored) {
        }
        return null;
    }

    private static void ensureGuardReflection(Mob guard) {
        if (guardMethodsChecked || !guard.getClass().getName().contains("guardvillagers")) return;
        guardMethodsChecked = true;
        try {
            guardSetPatrolPos = guard.getClass().getMethod("setPatrolPos", BlockPos.class);
            guardSetPatrolling = guard.getClass().getMethod("setPatrolling", boolean.class);
            guardGetPatrolPos = guard.getClass().getMethod("getPatrolPos");
        } catch (ReflectiveOperationException | LinkageError ignored) {
        }
    }
}
