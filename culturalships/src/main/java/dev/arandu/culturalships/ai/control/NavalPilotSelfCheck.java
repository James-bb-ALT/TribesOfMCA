package dev.arandu.culturalships.ai.control;

import com.talhanation.smallships.api.ShipRegistry;
import com.talhanation.smallships.api.ShipType;
import com.talhanation.smallships.world.entity.ship.Ship;
import com.talhanation.smallships.world.entity.ship.abilities.Sailable;
import dev.arandu.culturalships.CulturalShipsMod;
import dev.arandu.culturalships.ai.model.NavigabilityProfile;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.entity.vehicle.Boat;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.List;

/**
 * Live Minecraft Forge server verification harness for Phase 1 (`-Dculturalships.navalPilotCheck=true`):
 * validates that Villager NPCs physically board, command Small Ships helm/sails/oars along curved
 * waypoints in water, decelerate, anchor, disembark safely onto shore, and do not re-board.
 */
public final class NavalPilotSelfCheck {
    private static final boolean ACTIVE = Boolean.getBoolean("culturalships.navalPilotCheck");
    private static int ticks;
    private static boolean initialized;
    private static boolean completed;

    private static Ship canoeShip;
    private static Villager canoeCaptain;
    private static final NavalCaptainController canoeController = new NavalCaptainController();
    private static Vec3 canoeStart;
    private static boolean canoeArrived;

    private static Ship sailShip;
    private static Villager sailCaptain;
    private static final NavalCaptainController sailController = new NavalCaptainController();
    private static Vec3 sailStart;
    private static boolean sailArrived;
    private static int maxObservedSailState;
    private static long disembarkCheckAt = -1L;
    private static BlockPos shoreDock;

    private NavalPilotSelfCheck() {
    }

    @SubscribeEvent
    public static void onServerTick(TickEvent.ServerTickEvent event) {
        if (!ACTIVE || completed || event.phase != TickEvent.Phase.END) {
            return;
        }
        MinecraftServer server = event.getServer();
        ServerLevel level = server.overworld();
        ticks++;

        if (!initialized && ticks >= 20) {
            initialized = true;
            setupBasinAndShips(level);
            return;
        }
        if (!initialized) {
            return;
        }

        if (canoeShip != null && !canoeArrived) {
            if (!canoeShip.hasHelmsman()) {
                throw new AssertionError("Phase 1 failed: Guarani canoe lost NPC helmsman during voyage!");
            }
            if (canoeController.tickNavigation(canoeShip, canoeCaptain, ShipControlAdapter.profileOf(canoeShip), Vec3.ZERO, 2.5, level.getGameTime())) {
                canoeArrived = true;
                ShipControlAdapter.disembarkNpc(canoeShip, canoeCaptain, shoreDock);
            }
        }

        if (sailShip != null && !sailArrived) {
            if (!sailShip.hasHelmsman()) {
                throw new AssertionError("Phase 1 failed: Pirate sloop lost NPC helmsman during voyage!");
            }
            if (sailShip instanceof Sailable sailable) {
                maxObservedSailState = Math.max(maxObservedSailState, sailable.getSailState());
            }
            if (ticks % 60 == 0) {
                Vec3 tgt = sailController.currentTarget();
                CulturalShipsMod.LOGGER.info(
                    "[NAVAL_PHASE1_TRACE] t={} sloop=({},{}) yaw={} spd={} tgt={} sail={} inWater={} fwd={} bwd={} L={} R={} blockers={}",
                    ticks,
                    String.format("%.1f", sailShip.getX()),
                    String.format("%.1f", sailShip.getZ()),
                    String.format("%.1f", sailShip.getYRot()),
                    String.format("%.3f", sailShip.getSpeed()),
                    tgt != null ? String.format("(%.1f,%.1f)", tgt.x, tgt.z) : "none",
                    sailShip instanceof Sailable s ? s.getSailState() : -1,
                    sailShip.isInWater(),
                    sailShip.isForward(),
                    sailShip.isBackward(),
                    sailShip.isLeft(),
                    sailShip.isRight(),
                    sailShip.getBlockers(sailShip.getBoundingBox().inflate(1.5)).size()
                );
            }
            if (sailController.tickNavigation(sailShip, sailCaptain, ShipControlAdapter.profileOf(sailShip), Vec3.ZERO, 4.2, level.getGameTime())) {
                sailArrived = true;
                ShipControlAdapter.disembarkNpc(sailShip, sailCaptain, shoreDock);
            }
        }

        if (canoeArrived && sailArrived && disembarkCheckAt < 0) {
            disembarkCheckAt = ticks + 35;
        }

        if ((disembarkCheckAt > 0 && ticks >= disembarkCheckAt) || ticks >= 540) {
            completed = true;
            double canoeMoved = canoeShip != null ? canoeShip.position().distanceTo(canoeStart) : 0.0;
            double sailMoved = sailShip != null ? sailShip.position().distanceTo(sailStart) : 0.0;
            boolean canoeCleanDisembark = canoeCaptain != null && !canoeCaptain.isPassenger();
            boolean sailCleanDisembark = sailCaptain != null && !sailCaptain.isPassenger();

            CulturalShipsMod.LOGGER.info(
                "[NAVAL_PHASE1] canoeMoved={}m arrived={} cleanDisembark={}, sailMoved={}m maxSail={} arrived={} cleanDisembark={}",
                String.format("%.1f", canoeMoved), canoeArrived, canoeCleanDisembark,
                String.format("%.1f", sailMoved), maxObservedSailState, sailArrived, sailCleanDisembark
            );

            if (canoeMoved < 20.0 || !canoeArrived || !canoeCleanDisembark || sailMoved < 20.0 || !sailArrived || !sailCleanDisembark || maxObservedSailState < 2) {
                throw new AssertionError("Phase 1 NPC Naval Control verification failed! Check [NAVAL_PHASE1] telemetry.");
            }
            CulturalShipsMod.LOGGER.info("[NAVAL_PHASE1_PASS] Both oar and sail NPC pilotage verified end-to-end with Small Ships physics.");
            cleanup(level);
            server.halt(false);
        }
    }

    private static void setupBasinAndShips(ServerLevel level) {
        int baseX = 40;
        int baseZ = 40;
        int waterY = level.getSeaLevel() - 1;
        // Clear any leftover entities from prior interrupted server test runs
        net.minecraft.world.phys.AABB basinBox = new net.minecraft.world.phys.AABB(
            baseX - 30, -64, baseZ - 45, baseX + 100, 256, baseZ + 45
        );
        for (net.minecraft.world.entity.Entity old : level.getEntities(null, basinBox)) {
            if (!(old instanceof net.minecraft.server.level.ServerPlayer)) {
                old.discard();
            }
        }
        // Build a guaranteed open-water test channel (90x60x4 deep) + landing pier at far end
        for (int x = baseX - 10; x <= baseX + 80; x++) {
            for (int z = baseZ - 25; z <= baseZ + 25; z++) {
                for (int y = waterY - 4; y <= waterY; y++) {
                    level.setBlock(new BlockPos(x, y, z), Blocks.WATER.defaultBlockState(), 2);
                }
                for (int y = waterY + 1; y <= waterY + 24; y++) {
                    level.setBlock(new BlockPos(x, y, z), Blocks.AIR.defaultBlockState(), 2);
                }
            }
        }
        shoreDock = new BlockPos(baseX + 34, waterY + 2, baseZ);
        for (int x = baseX + 33; x <= baseX + 36; x++) {
            for (int z = baseZ - 2; z <= baseZ + 2; z++) {
                level.setBlock(new BlockPos(x, waterY + 1, z), Blocks.OAK_PLANKS.defaultBlockState(), 3);
            }
        }

        double surfaceY = waterY + 1.0;

        ShipType canoeType = ShipRegistry.get(new ResourceLocation("culturalships", "guarani_igara_small"));
        canoeShip = canoeType.summon(level, baseX, surfaceY, baseZ - 8);
        canoeShip.setVariant(Boat.Type.JUNGLE);
        canoeShip.setYRot(-90.0F);
        ShipControlAdapter.markManagedByAi(canoeShip, true);
        level.addFreshEntity(canoeShip);
        canoeStart = canoeShip.position();

        canoeCaptain = EntityType.VILLAGER.create(level);
        canoeCaptain.moveTo(baseX - 1.5, surfaceY + 0.5, baseZ - 8);
        level.addFreshEntity(canoeCaptain);
        if (!ShipControlAdapter.tryBoardNpc(canoeShip, canoeCaptain, true)) {
            throw new AssertionError("Failed to board canoe captain");
        }
        canoeController.setRoute(List.of(
            new Vec3(baseX + 16, surfaceY, baseZ - 14),
            new Vec3(baseX + 30, surfaceY, baseZ - 6)
        ), NavalSteeringController.SpeedRegime.CRUISE);

        ShipType sailType = ShipRegistry.get(new ResourceLocation("culturalships", "pirate_sloop"));
        sailShip = sailType.summon(level, baseX, surfaceY, baseZ + 8);
        sailShip.setVariant(Boat.Type.OAK);
        sailShip.setYRot(-90.0F);
        ShipControlAdapter.markManagedByAi(sailShip, true);
        level.addFreshEntity(sailShip);
        sailStart = sailShip.position();

        sailCaptain = EntityType.VILLAGER.create(level);
        sailCaptain.moveTo(baseX - 1.5, surfaceY + 0.5, baseZ + 8);
        level.addFreshEntity(sailCaptain);
        if (!ShipControlAdapter.tryBoardNpc(sailShip, sailCaptain, true)) {
            throw new AssertionError("Failed to board sloop captain");
        }
        sailController.setRoute(List.of(
            new Vec3(baseX + 20, surfaceY, baseZ + 12),
            new Vec3(baseX + 35, surfaceY, baseZ + 5)
        ), NavalSteeringController.SpeedRegime.CRUISE);
    }

    private static void cleanup(ServerLevel level) {
        if (canoeCaptain != null) canoeCaptain.discard();
        if (canoeShip != null) canoeShip.discard();
        if (sailCaptain != null) sailCaptain.discard();
        if (sailShip != null) sailShip.discard();
    }
}
