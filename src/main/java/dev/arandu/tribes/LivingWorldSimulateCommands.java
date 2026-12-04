package dev.arandu.tribes;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.arandu.tribes.cartography.CartographerManager;
import dev.arandu.tribes.landtravel.CaravanManager;
import dev.arandu.tribes.landtravel.CaravanRecord;
import dev.arandu.tribes.living.SettlementRecord;
import dev.arandu.tribes.living.SettlementWorldSavedData;
import dev.arandu.tribes.simlab.SimWorldSpi;
import java.util.Map;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.animal.horse.Horse;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.entity.npc.VillagerProfession;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraftforge.registries.ForgeRegistries;

/**
 * In-game Living World test commands:
 * - /tribes simulate caravan (and /tribes livingworld simulate caravan)
 * - /tribes simulate cartographer (and /tribes livingworld simulate cartographer)
 */
final class LivingWorldSimulateCommands {
    private static final CaravanManager CARAVANS = new CaravanManager();
    private static final CartographerManager CARTOGRAPHERS = new CartographerManager();
    private static final SimWorldSpi.TerrainSnapshot FLAT_TERRAIN = new SimWorldSpi.TerrainSnapshot() {
        @Override public double slopePenalty(BlockPos from, BlockPos to) { return 0.0; }
        @Override public boolean crossesNavigableWater(BlockPos from, BlockPos to) { return false; }
        @Override public int waterWidthBetween(BlockPos from, BlockPos to) { return 0; }
        @Override public int clearanceAboveWater(BlockPos pos) { return 0; }
    };

    private LivingWorldSimulateCommands() {}

    static void registerSubcommands(LiteralArgumentBuilder<CommandSourceStack> root) {
        root.then(buildSimulateNode());
        root.then(Commands.literal("livingworld").then(buildSimulateNode()));
    }

    private static LiteralArgumentBuilder<CommandSourceStack> buildSimulateNode() {
        return Commands.literal("simulate")
            .requires(src -> src.hasPermission(2))
            .then(Commands.literal("caravan").executes(ctx -> simulateCaravan(ctx.getSource())))
            .then(Commands.literal("cartographer").executes(ctx -> simulateCartographer(ctx.getSource())));
    }

    private static int simulateCaravan(CommandSourceStack src) {
        if (!(src.getEntity() instanceof ServerPlayer player)) {
            src.sendFailure(Component.literal("Comando requer um jogador em mundo."));
            return 0;
        }
        ServerLevel level = player.serverLevel();
        SettlementWorldSavedData data = SettlementWorldSavedData.get(level);
        long now = level.getGameTime();
        SettlementRecord origin = resolveOrEnsureOrigin(level, data, player.blockPosition(), now);
        SettlementRecord dest = resolveOrCreateDestination(level, data, origin, now);

        if (origin.unreservedStockOf("food") < 8) {
            origin.mirroredPhysicalStock.merge("food", 16, Integer::sum);
        }
        if (origin.unreservedStockOf("wood") < 8) {
            origin.mirroredPhysicalStock.merge("wood", 16, Integer::sum);
        }

        CaravanRecord rec = CARAVANS.dispatchCaravan(
            origin, dest, CaravanRecord.CaravanKind.TRADE,
            Map.of("food", 8, "wood", 8),
            null, null,
            FLAT_TERRAIN,
            data.eventBus(), now
        );
        data.setDirty();

        Mob spawned = spawnVisualNpc(level, player.blockPosition().offset(2, 0, 2), origin.civilizationId,
            VillagerProfession.LEATHERWORKER, "traveler", dest.centerPos);
        String msg = rec != null
            ? "[LivingWorld] Caravana simulada da vila '" + origin.settlementId + "' (" + origin.civilizationId + ") -> '"
                + dest.settlementId + "' | transporte=" + rec.transportProviderId + " | cargo=" + rec.outboundCargo
                + (spawned != null ? " | NPC=" + spawned.getUUID() : "")
            : "[LivingWorld] Caravana ja ativa entre '" + origin.settlementId + "' e '" + dest.settlementId + "'; NPC de teste spawnado="
                + (spawned != null ? spawned.getUUID() : "none");
        src.sendSuccess(() -> Component.literal(msg), true);
        return 1;
    }

    private static int simulateCartographer(CommandSourceStack src) {
        if (!(src.getEntity() instanceof ServerPlayer player)) {
            src.sendFailure(Component.literal("Comando requer um jogador em mundo."));
            return 0;
        }
        ServerLevel level = player.serverLevel();
        SettlementWorldSavedData data = SettlementWorldSavedData.get(level);
        long now = level.getGameTime();
        SettlementRecord origin = resolveOrEnsureOrigin(level, data, player.blockPosition(), now);
        BlockPos frontier = origin.centerPos.offset(180, 0, 120);

        var mission = CARTOGRAPHERS.launchExploration(
            origin, frontier, CartographerManager.Specialization.EXPLORATION_CARTOGRAPHER, now
        );
        data.setDirty();

        Mob spawned = spawnVisualNpc(level, player.blockPosition().offset(-2, 0, 2), origin.civilizationId,
            VillagerProfession.CARTOGRAPHER, "cartographer", frontier);
        String msg = mission != null
            ? "[LivingWorld] Cartografo simulado da vila '" + origin.settlementId + "' (" + origin.civilizationId + ") | alvo="
                + mission.targetFrontierPos.toShortString() + " | id=" + mission.missionId
                + (spawned != null ? " | NPC=" + spawned.getUUID() : "")
            : "[LivingWorld] Missao de cartografo ja ativa para '" + origin.settlementId + "'; NPC de teste spawnado="
                + (spawned != null ? spawned.getUUID() : "none");
        src.sendSuccess(() -> Component.literal(msg), true);
        return 1;
    }

    private static SettlementRecord resolveOrEnsureOrigin(ServerLevel level, SettlementWorldSavedData data, BlockPos pos, long now) {
        String dim = level.dimension().location().toString();
        String structCulture = McaOriginTraits.detectStructureCulture(level, pos);
        if (structCulture != null) {
            String shortName = structCulture.substring(structCulture.indexOf(':') + 1);
            var key = ResourceKey.create(Registries.STRUCTURE, new ResourceLocation("tribesofmca", shortName + "_village"));
            var start = level.structureManager().getStructureWithPieceAt(pos, key);
            if (start.isValid()) {
                var bb = start.getBoundingBox();
                BlockPos center = new BlockPos((bb.minX() + bb.maxX()) / 2, bb.minY() + 2, (bb.minZ() + bb.maxZ()) / 2);
                String sid = shortName + "_" + (center.getX() >> 4) + "_" + (center.getZ() >> 4);
                SettlementRecord existing = data.getSettlement(sid);
                if (existing != null) return existing;
                SettlementRecord created = new SettlementRecord(
                    sid, dim, structCulture, structCulture, "cultural_village", now, center, 48, 8, level.getSeed()
                );
                created.mirroredPhysicalStock.put("food", 40);
                created.mirroredPhysicalStock.put("wood", 40);
                data.registerSettlement(created);
                return created;
            }
        }
        SettlementRecord byPos = data.findByPosition(dim, pos);
        if (byPos != null) return byPos;
        if (!data.settlements().isEmpty()) {
            return data.settlements().values().iterator().next();
        }
        String fallbackCulture = RegionalCultures.at(level, pos.getX(), pos.getZ());
        String sid = "sim_" + (pos.getX() >> 4) + "_" + (pos.getZ() >> 4);
        SettlementRecord created = new SettlementRecord(
            sid, dim, fallbackCulture, fallbackCulture, "cultural_village", now, pos, 48, 8, level.getSeed()
        );
        created.mirroredPhysicalStock.put("food", 40);
        created.mirroredPhysicalStock.put("wood", 40);
        data.registerSettlement(created);
        return created;
    }

    private static SettlementRecord resolveOrCreateDestination(ServerLevel level, SettlementWorldSavedData data, SettlementRecord origin, long now) {
        for (SettlementRecord rec : data.settlements().values()) {
            if (!rec.settlementId.equals(origin.settlementId) && !rec.ruinState) {
                return rec;
            }
        }
        BlockPos destPos = origin.centerPos.offset(160, 0, 96);
        String destId = "partner_" + (destPos.getX() >> 4) + "_" + (destPos.getZ() >> 4);
        String destCulture = origin.civilizationId.equals("nordic") ? "hausa" : "nordic";
        SettlementRecord dest = new SettlementRecord(
            destId, origin.dimensionId, destCulture, destCulture, "cultural_village", now, destPos, 48, 8, level.getSeed() ^ 77L
        );
        dest.mirroredPhysicalStock.put("food", 30);
        dest.mirroredPhysicalStock.put("wood", 30);
        data.registerSettlement(dest);
        return dest;
    }

    private static Mob spawnVisualNpc(ServerLevel level, BlockPos near, String fullCulture,
                                      VillagerProfession prof, String role, BlockPos destPos) {
        EntityType<?> male = ForgeRegistries.ENTITY_TYPES.getValue(new ResourceLocation("mca", "male_villager"));
        if (male == null) return null;
        int y = level.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, near.getX(), near.getZ());
        BlockPos spawnPos = new BlockPos(near.getX(), y, near.getZ());
        Entity raw = male.create(level);
        if (!(raw instanceof Mob npc)) return null;
        npc.moveTo(spawnPos.getX() + 0.5, spawnPos.getY() + 0.1, spawnPos.getZ() + 0.5, 0f, 0f);
        String normalizedCulture = fullCulture.contains(":") ? fullCulture : "tribesofmca:" + fullCulture;
        var data = npc.getPersistentData();
        data.putString("tribes_structure_culture", normalizedCulture);
        data.putBoolean("tribes_sim_traveler", true);
        data.putString("tribes_sim_mode", role);
        data.putInt("tribes_sim_dest_x", destPos.getX());
        data.putInt("tribes_sim_dest_z", destPos.getZ());
        npc.finalizeSpawn(level, level.getCurrentDifficultyAt(spawnPos), MobSpawnType.COMMAND, null, null);
        if (npc instanceof Villager v && prof != null) {
            v.setVillagerData(v.getVillagerData().setProfession(prof));
        }
        String outfit = "cartographer".equals(role)
            ? dev.arandu.tribes.politics.WardrobeCatalog.cartographerOutfit(normalizedCulture, dev.arandu.tribes.politics.WardrobeCatalog.Gender.MALE)
            : dev.arandu.tribes.politics.WardrobeCatalog.travelerOutfit(normalizedCulture, dev.arandu.tribes.politics.WardrobeCatalog.Gender.MALE);
        McaOutfitBridge.applyBirth(npc, outfit, true);
        if ("cartographer".equals(role)) {
            npc.setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(Items.FILLED_MAP));
            npc.setItemSlot(EquipmentSlot.OFFHAND, new ItemStack(Items.COMPASS));
        } else {
            npc.setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(Items.IRON_SWORD));
            npc.setItemSlot(EquipmentSlot.OFFHAND, new ItemStack(Items.LANTERN));
        }
        level.addFreshEntity(npc);

        // Mount both caravan travelers and cartographers on a saddled horse.
        Horse horse = EntityType.HORSE.create(level);
        if (horse != null) {
            horse.moveTo(spawnPos.getX() + 0.5, spawnPos.getY() + 0.1, spawnPos.getZ() + 0.5, 0f, 0f);
            horse.finalizeSpawn(level, level.getCurrentDifficultyAt(spawnPos), MobSpawnType.COMMAND, null, null);
            horse.setTamed(true);
            horse.equipSaddle(null);
            level.addFreshEntity(horse);
            npc.startRiding(horse, true);

            if (!"cartographer".equals(role)) {
                spawnAstikorCartBehind(level, horse, spawnPos);
            }
        }

        stepTravelerNavigation(level, npc, destPos.getX(), destPos.getZ());
        return npc;
    }

    private static void spawnAstikorCartBehind(ServerLevel level, Horse horse, BlockPos spawnPos) {
        EntityType<?> cartType = ForgeRegistries.ENTITY_TYPES.getValue(new ResourceLocation("astikorcartsredux", "supply_cart"));
        if (cartType == null) {
            cartType = ForgeRegistries.ENTITY_TYPES.getValue(new ResourceLocation("astikorcarts", "supply_cart"));
        }
        if (cartType == null) return;
        Entity cart = cartType.create(level);
        if (cart == null) return;
        cart.moveTo(spawnPos.getX() + 0.5, spawnPos.getY() + 0.1, spawnPos.getZ() + 2.5, 0f, 0f);
        level.addFreshEntity(cart);
        try {
            cart.getClass().getMethod("setPulling", Entity.class).invoke(cart, horse);
        } catch (Throwable ignored) {
            // Optional mod API: cart still spawns behind the horse if setPulling signature differs.
        }
    }

    static void tickTravelers(ServerLevel level) {
        if (level == null || level.getGameTime() % 10L != 0L) return;
        for (Entity e : level.getAllEntities()) {
            if (!(e instanceof Mob npc) || !npc.isAlive()) continue;
            var tag = npc.getPersistentData();
            if (!tag.getBoolean("tribes_sim_traveler")) continue;
            int destX = tag.getInt("tribes_sim_dest_x");
            int destZ = tag.getInt("tribes_sim_dest_z");
            double dx = destX - npc.getX();
            double dz = destZ - npc.getZ();
            if (dx * dx + dz * dz <= 10.0 * 10.0) {
                tag.remove("tribes_sim_traveler");
                npc.getNavigation().stop();
                continue;
            }
            stepTravelerNavigation(level, npc, destX, destZ);
        }
    }

    private static void stepTravelerNavigation(ServerLevel level, Mob npc, int destX, int destZ) {
        double dx = destX - npc.getX();
        double dz = destZ - npc.getZ();
        double dist = Math.hypot(dx, dz);
        if (dist < 1.0) return;
        double step = Math.min(16.0, dist);
        int wx = (int) Math.round(npc.getX() + (dx / dist) * step);
        int wz = (int) Math.round(npc.getZ() + (dz / dist) * step);
        int wy = level.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, wx, wz);
        Mob navigator = npc.getVehicle() instanceof Mob mount ? mount : npc;
        double speed = navigator != npc ? 1.35D : 1.15D;
        navigator.getNavigation().moveTo(wx + 0.5, wy, wz + 0.5, speed);
    }
}
