package dev.arandu.tribes.living;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import dev.arandu.tribes.WalledVillageProtection;
import dev.arandu.tribes.living.SettlementEnums.*;
import dev.arandu.tribes.living.SettlementStructureRegistry.StructureCategory;
import net.minecraft.commands.Commands;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.Container;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.entity.BarrelBlockEntity;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.*;

/**
 * Live Forge 1.20.1 Server verifier (`-Dtribes.livingCheck=true`) and interactive visual
 * progression showcase (`-Dtribes.livingShowcase=true`). Completely inert in normal gameplay.
 */
@Mod.EventBusSubscriber(modid = "tribesofmca", bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class LivingSettlementsLiveSelfCheck {
    private static final boolean CHECK_ACTIVE = Boolean.getBoolean("tribes.livingCheck");
    private static final boolean SHOWCASE_ACTIVE = Boolean.getBoolean("tribes.livingShowcase");

    private static boolean initialized = false;
    private static boolean completed = false;
    private static int tickCounter = 0;

    private LivingSettlementsLiveSelfCheck() {}

    @SubscribeEvent
    public static void onRegisterCommands(RegisterCommandsEvent event) {
        if (!SHOWCASE_ACTIVE && !CHECK_ACTIVE) return;
        event.getDispatcher().register(
            Commands.literal("tribes")
                .then(Commands.literal("living_stage")
                    .requires(src -> src.hasPermission(2))
                    .then(Commands.argument("stage", IntegerArgumentType.integer(1, 3))
                        .executes(ctx -> {
                            int stage = IntegerArgumentType.getInteger(ctx, "stage");
                            setupOrAdvanceShowcase(ctx.getSource().getLevel(), stage);
                            return 1;
                        })))
        );
    }

    @SubscribeEvent
    public static void onServerTick(TickEvent.ServerTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;
        if (!CHECK_ACTIVE && !SHOWCASE_ACTIVE) return;
        MinecraftServer server = event.getServer();
        ServerLevel level = server.overworld();

        if (SHOWCASE_ACTIVE && !initialized) {
            initialized = true;
            setupOrAdvanceShowcase(level, 1);
            System.out.println("[LIVING_SETTLEMENTS_SHOWCASE_READY] Stage 1 spawned at (0, 65, 0)");
            return;
        }

        if (!CHECK_ACTIVE || completed) return;
        tickCounter++;
        if (tickCounter == 10 && !initialized) {
            initialized = true;
            try {
                runLiveServerVerification(server, level);
                completed = true;
                System.out.println("[LIVING_SETTLEMENTS_SERVER_PASS] Live Forge 1.20.1 verification succeeded.");
                server.halt(false);
            } catch (Throwable t) {
                t.printStackTrace();
                System.err.println("[LIVING_SETTLEMENTS_SERVER_FAIL] " + t.getMessage());
                completed = true;
                server.halt(false);
            }
        }
    }

    private static void runLiveServerVerification(MinecraftServer server, ServerLevel level) {
        final int cx = 320, cy = 64, cz = 320;
        prepareFlatGrassPlatform(level, cx, cy, cz, 32);

        // 1. Place real warehouse barrel stocked with logs, planks, wheat, bread, iron sword
        BlockPos barrelPos = new BlockPos(cx + 1, cy + 1, cz + 1);
        level.setBlock(barrelPos, Blocks.BARREL.defaultBlockState(), 3);
        if (level.getBlockEntity(barrelPos) instanceof BarrelBlockEntity barrel) {
            barrel.setItem(0, new ItemStack(Items.OAK_LOG, 64));
            barrel.setItem(1, new ItemStack(Items.OAK_PLANKS, 64));
            barrel.setItem(2, new ItemStack(Items.WHEAT, 64));
            barrel.setItem(3, new ItemStack(Items.BREAD, 16));
            barrel.setItem(4, new ItemStack(Items.IRON_SWORD, 4));
            barrel.setChanged();
        }
        int initialLogs = countBarrelItem(level, barrelPos, Items.OAK_LOG);
        int initialPlanks = countBarrelItem(level, barrelPos, Items.OAK_PLANKS);

        // 2. Place a real tree AND a protected player Chest inside the target build box (non-adjacent so tree safety check clears tree cleanly)
        BlockPos buildOrigin = new BlockPos(cx + 8, cy + 1, cz - 4);
        BlockPos treeBase = buildOrigin.offset(1, 0, 1);
        placeSimpleVanillaTree(level, treeBase);

        BlockPos playerChestPos = buildOrigin.offset(5, 0, 5);
        level.setBlock(playerChestPos, Blocks.CHEST.defaultBlockState(), 3);
        if (level.getBlockEntity(playerChestPos) instanceof ChestBlockEntity chest) {
            chest.setItem(0, new ItemStack(Items.DIAMOND, 3));
            chest.setChanged();
        }

        // 3. Register SettlementRecord + starter structure + active defensive perimeter v1 + road nodes
        SettlementWorldSavedData data = SettlementWorldSavedData.get(level);
        SettlementRecord s = new SettlementRecord(
            "live_guarani_check", level.dimension().location().toString(),
            "guarani", "guarani", "agricultural_village",
            level.getGameTime(), new BlockPos(cx, cy + 1, cz), 52, 10, 2026L
        );
        s.warehouseBarrels.add(barrelPos.asLong());
        s.structures.put(new SettlementStructureRegistry.StructureRecord(
            "starter_0", "tribesofmca:modular/guarani/rev16_oga_medium",
            new BlockPos(cx - 5, cy + 1, cz - 5), new BlockPos(7, 5, 7),
            0, 0, "starter", "guarani", 1, StructureCategory.RESIDENTIAL, 8, 16, true
        ));
        for (int dx = -4; dx <= 6; dx++) {
            s.roadNodes.add(new BlockPos(cx + dx, cy, cz));
        }
        // Intentionally leave 1 broken grass gap + dark spot to test Regrowth maintenance
        level.setBlock(new BlockPos(cx + 2, cy, cz), Blocks.GRASS_BLOCK.defaultBlockState(), 3);
        s.darkSpotRatio = 0.35;

        var perim1 = AdaptivePerimeterPlanner.planPerimeter(
            s, 1, 8, 4, List.of(buildOrigin.offset(4, 0, 4)), p -> p.getZ() == cz, cy + 1
        );
        perim1.perimeter().state = PerimeterVersionState.ACTIVE;
        s.walls.putPerimeter(perim1.perimeter());
        for (var seg : perim1.segments()) s.walls.putSegment(seg);
        data.registerSettlement(s);

        // 4. Verify WalledVillageProtection isolation: active core YES, deep cave NO, external farm NO, spawner NO
        assertTrue(WalledVillageProtection.shouldBlockSpawnForLiving(level, MobSpawnType.NATURAL, new BlockPos(cx, cy + 1, cz)),
            "Protected village surface core must block NATURAL zombie spawns");
        assertTrue(!WalledVillageProtection.shouldBlockSpawnForLiving(level, MobSpawnType.NATURAL, new BlockPos(cx, 20, cz)),
            "Deep underground cave below protected village must NOT block natural cave spawns");
        assertTrue(!WalledVillageProtection.shouldBlockSpawnForLiving(level, MobSpawnType.REINFORCEMENT, new BlockPos(cx, cy + 1, cz)),
            "REINFORCEMENT / raid spawns must never be suppressed");

        // 5. Spawn villager citizens + builder + enlist one real Guard via GuardAndHordeBridge
        Villager guardCandidate = null;
        for (int i = 0; i < 6; i++) {
            Villager v = EntityType.VILLAGER.create(level);
            assertTrue(v != null, "Villager creation failed");
            v.moveTo(cx + 0.5 + (i % 3), cy + 1, cz + 2.5, 0f, 0f);
            level.addFreshEntity(v);
            s.residentNpcIds.add(v.getUUID());
            if (i == 0) guardCandidate = v;
        }
        Mob guard = GuardAndHordeBridge.convertVillagerToGuard(level, guardCandidate, s, new BlockPos(cx + 8, cy + 1, cz));
        assertTrue(guard != null && guard.isAlive(), "Guard recruitment bridge must yield an active patrolling guard");
        s.activeGuardIds.add(guard.getUUID());
        assertTrue(!SettlementDefensePlanner.isTargetWithinGuardPursuitLimit(s, new BlockPos(cx + 150, cy + 1, cz), guard.blockPosition(), false),
            "Territorial defense must block chasing distant threats beyond pursuit radius");

        // 6. Queue cultural template WorkOrder overlapping tree & player chest, consume real barrel stock, and build progressively
        SettlementWorkOrder wo = new SettlementWorkOrder(
            UUID.randomUUID(), s.settlementId, WorkOrderType.BUILD_STRUCTURE,
            "live:test:oga_small", 85, "Nova oga guarani viva",
            buildOrigin, new BlockPos(8, 6, 8),
            "tribesofmca:modular/guarani/rev16_oga_small", 0, TraversalStrategy.DEPENDENCY_BASED, level.getGameTime()
        );
        wo.requiredMaterials.put("minecraft:oak_planks", 24);
        wo.requiredMaterials.put("minecraft:oak_log", 8);
        data.workOrders().enqueueIfAbsent(wo);
        for (var e : wo.requiredMaterials.entrySet()) {
            data.requests().ensureForOrder(s, wo, e.getKey(), e.getValue(), level.getGameTime());
        }

        // Snapshot barrel stock into record and process request allocations -> physical subtraction
        s.mirroredPhysicalStock.put("minecraft:oak_log", initialLogs);
        s.mirroredPhysicalStock.put("minecraft:oak_planks", initialPlanks);
        s.mirroredPhysicalStock.put("minecraft:wheat", 64);
        data.requests().processSettlementRequests(s, data.workOrders(), List.of(), level.getGameTime() + 20L);
        assertTrue(!wo.hasMissingMaterials(), "RequestSystem must fulfill materials from real warehouse barrel stock");

        // Run progressive step loop on loaded ServerLevel
        int guardLoops = 0;
        while (wo.state != WorkOrderState.COMPLETED && guardLoops++ < 400) {
            PhysicalConstructionService.stepWorkOrderInWorld(level, s, wo, guardCandidate, 12, level.getGameTime() + guardLoops);
        }
        assertTrue(wo.state == WorkOrderState.COMPLETED, "Progressive WorkOrder must finish cleanly in ServerLevel");
        assertTrue(level.getBlockState(treeBase).isAir() && level.getBlockState(treeBase.above(2)).isAir(),
            "Whole-tree clearance must atomically remove conflicting tree logs & canopy before build");
        assertTrue(level.getBlockState(playerChestPos).is(Blocks.CHEST)
            && countContainerItemAt(level, playerChestPos, Items.DIAMOND) == 3,
            "Progressive construction must NEVER overwrite protected player containers or lose diamonds");

        // Execute engine real-barrel sync + maintenance directly so container stacks update physically
        LivingSettlementEngine.syncRealBarrelsAndPopulation(level, s);
        int maintEdits = PhysicalConstructionService.performIncrementalMaintenance(level, s, 3);
        assertTrue(maintEdits > 0, "Regrowth incremental maintenance must fix broken road / dark spot");
        int afterLogs = countBarrelItem(level, barrelPos, Items.OAK_LOG);
        int afterPlanks = countBarrelItem(level, barrelPos, Items.OAK_PLANKS);
        assertTrue(afterLogs < initialLogs && afterPlanks < initialPlanks,
            "Real warehouse barrel stacks must decrease physically after construction: logs " + initialLogs + "->" + afterLogs + ", planks " + initialPlanks + "->" + afterPlanks);

        // 7. Wall breach + incident + repair loop
        var firstSeg = s.walls.activeSegments().get(0);
        BlockPos segCol = firstSeg.columns.get(0);
        firstSeg.recordColumnDamage(segCol, level.getGameTime() + 500L);
        s.incidents.recordOrCoalesce(s.settlementId, level.getGameTime() + 500L, segCol, firstSeg.segmentId,
            "minecraft:zombie", "breach", IncidentType.WALL_DESTROYED, 0.95, 0.0, false, 1, 0, 0);
        SettlementDevelopmentPlanner.evaluateStrategicStep(s, data.workOrders(), data.requests(),
            pos -> PhysicalConstructionService.isProtectedBlock(level, pos, s), level.getGameTime() + 20000L);
        assertTrue(data.workOrders().activeForSettlement(s.settlementId).stream().anyMatch(w -> w.type == WorkOrderType.REPAIR_WALL),
            "Wall breach must trigger urgent REPAIR_WALL work order");

        // 8. Run live Brigadier commands via dispatcher
        int cmdRes = server.getCommands().performPrefixedCommand(server.createCommandSourceStack(), "tribes settlement stats");
        assertTrue(cmdRes >= 1, "Command `/tribes settlement stats` must execute cleanly");
        server.getCommands().performPrefixedCommand(server.createCommandSourceStack(), "tribes settlement inspect");
        server.getCommands().performPrefixedCommand(server.createCommandSourceStack(), "tribes settlement defense");
    }

    /** Builds repeatable 3-stage showcase settlement around (0, 65, 0) for real client screenshots. */
    public static void setupOrAdvanceShowcase(ServerLevel level, int stage) {
        final int cx = 0, cy = 64, cz = 0;
        if (stage == 1) {
            prepareFlatGrassPlatform(level, cx, cy, cz, 44);
        }
        SettlementWorldSavedData data = SettlementWorldSavedData.get(level);
        SettlementRecord s = data.getSettlement("showcase_guarani");
        if (s == null) {
            s = new SettlementRecord("showcase_guarani", level.dimension().location().toString(),
                "guarani", "guarani", "agricultural_village", level.getGameTime(),
                new BlockPos(cx, cy + 1, cz), 52, 8, 2026L);
            data.registerSettlement(s);
        }

        if (stage == 1) {
            // BEFORE: starter hub, forest trees, warehouse barrel, citizens, no expanded houses or perimeter wall yet
            buildTemplateViaService(level, s, data, "showcase_s1_base", "tribesofmca:modular/guarani/rev16_oga_medium",
                new BlockPos(-6, 65, -6), new BlockPos(9, 6, 9), StructureCategory.RESIDENTIAL, 0);
            BlockPos barrelPos = new BlockPos(2, 65, 2);
            level.setBlock(barrelPos, Blocks.BARREL.defaultBlockState(), 3);
            for (int dx = -2; dx <= 8; dx++) {
                level.setBlock(new BlockPos(dx, 64, 1), Blocks.DIRT_PATH.defaultBlockState(), 3);
            }
            placeSimpleVanillaTree(level, new BlockPos(12, 65, -3));
            placeSimpleVanillaTree(level, new BlockPos(-14, 65, 8));
            placeSimpleVanillaTree(level, new BlockPos(6, 65, 13));
            for (int i = 0; i < 4; i++) {
                Villager v = EntityType.VILLAGER.create(level);
                if (v != null) {
                    v.moveTo(i * 1.5 - 1.5, 65.0, 4.0, 0f, 0f);
                    level.addFreshEntity(v);
                }
            }
        } else if (stage == 2) {
            // DURING: tree cleared on east lot + progressive house halfway built + road path & torch
            SettlementWorkOrder wo = new SettlementWorkOrder(
                UUID.randomUUID(), s.settlementId, WorkOrderType.BUILD_STRUCTURE, "showcase:stage2:house",
                80, "Casa guarani em construcao", new BlockPos(9, 65, -5), new BlockPos(8, 6, 8),
                "tribesofmca:modular/guarani/rev16_oga_small", 0, TraversalStrategy.DEPENDENCY_BASED, level.getGameTime());
            data.workOrders().enqueueIfAbsent(wo);
            PhysicalConstructionService.stepWorkOrderInWorld(level, s, wo, null, 75, level.getGameTime() + 10);
            for (int dx = 2; dx <= 16; dx++) {
                level.setBlock(new BlockPos(dx, 64, 1), Blocks.DIRT_PATH.defaultBlockState(), 3);
            }
            level.setBlock(new BlockPos(7, 65, 2), Blocks.TORCH.defaultBlockState(), 3);
        } else if (stage == 3) {
            // AFTER: completed 2 new buildings (house + granary), cultural palisade wrapping ALL structures, gate, watchtower & patrolling Guard
            for (SettlementWorkOrder wo : data.workOrders().activeForSettlement(s.settlementId)) {
                PhysicalConstructionService.stepWorkOrderInWorld(level, s, wo, null, 2000, level.getGameTime() + 50);
            }
            buildTemplateViaService(level, s, data, "showcase_s3_granary", "tribesofmca:modular/guarani/rev16_raised_granary",
                new BlockPos(-4, 65, 8), new BlockPos(8, 6, 8), StructureCategory.STORAGE, 0);

            var perim = AdaptivePerimeterPlanner.planPerimeter(s, 1, 5, 4,
                List.of(new BlockPos(18, 65, 8)),
                p -> Math.abs(p.getZ() - 1) <= 1 && p.getX() > 6, 65);
            perim.perimeter().state = PerimeterVersionState.ACTIVE;
            s.walls.putPerimeter(perim.perimeter());
            for (var seg : perim.segments()) {
                s.walls.putSegment(seg);
                SettlementWorkOrder wWall = new SettlementWorkOrder(
                    UUID.randomUUID(), s.settlementId, WorkOrderType.BUILD_WALL,
                    "build_wall:" + seg.segmentId, 75, "Muralha cultural adaptativa",
                    seg.midpoint(), new BlockPos(4, 4, 4), CulturalBlueprintCatalog.preferredWallBlock("guarani"), 0, TraversalStrategy.LINEAR, level.getGameTime());
                PhysicalConstructionService.stepWorkOrderInWorld(level, s, wWall, null, 500, level.getGameTime() + 60);
            }
            // Cultural open watchtower near south-east corner
            SettlementWorkOrder wTower = new SettlementWorkOrder(
                UUID.randomUUID(), s.settlementId, WorkOrderType.BUILD_WATCHTOWER,
                "watchtower:se", 75, "Torre de vigia", new BlockPos(15, 65, 6), new BlockPos(5, 8, 5),
                "", 0, TraversalStrategy.LAYER_BASED, level.getGameTime());
            PhysicalConstructionService.stepWorkOrderInWorld(level, s, wTower, null, 500, level.getGameTime() + 80);

            Villager v = EntityType.VILLAGER.create(level);
            if (v != null) {
                v.moveTo(18.5, 65.0, 1.5, 0f, 0f);
                level.addFreshEntity(v);
                GuardAndHordeBridge.convertVillagerToGuard(level, v, s, new BlockPos(18, 65, 1));
            }
        }
        data.setDirty();
    }

    private static void buildTemplateViaService(
        ServerLevel level, SettlementRecord s, SettlementWorldSavedData data,
        String id, String templateId, BlockPos origin, BlockPos size, StructureCategory cat, int rot
    ) {
        s.structures.put(new SettlementStructureRegistry.StructureRecord(
            id, templateId, origin, size, rot, 0, "showcase", "guarani", 1, cat, 6, 16, true));
        SettlementWorkOrder wo = new SettlementWorkOrder(
            UUID.randomUUID(), s.settlementId, WorkOrderType.BUILD_STRUCTURE, "showcase:" + id,
            85, id, origin, size, templateId, rot, TraversalStrategy.DEPENDENCY_BASED, level.getGameTime());
        data.workOrders().enqueueIfAbsent(wo);
        PhysicalConstructionService.stepWorkOrderInWorld(level, s, wo, null, 4000, level.getGameTime() + 10);
    }

    private static void placeSimpleTemplateNow(ServerLevel level, String templateId, BlockPos pos, int rotIdx) {
        var tpl = level.getStructureManager().getOrCreate(new ResourceLocation(templateId));
        var rot = switch (rotIdx % 4) {
            case 1 -> net.minecraft.world.level.block.Rotation.CLOCKWISE_90;
            case 2 -> net.minecraft.world.level.block.Rotation.CLOCKWISE_180;
            case 3 -> net.minecraft.world.level.block.Rotation.COUNTERCLOCKWISE_90;
            default -> net.minecraft.world.level.block.Rotation.NONE;
        };
        var settings = new net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings().setRotation(rot);
        tpl.placeInWorld(level, pos, pos, settings, level.getRandom(), 2);
    }

    private static void prepareFlatGrassPlatform(ServerLevel level, int cx, int cy, int cz, int radius) {
        for (int dx = -radius; dx <= radius; dx++) {
            for (int dz = -radius; dz <= radius; dz++) {
                level.setBlock(new BlockPos(cx + dx, cy - 1, cz + dz), Blocks.DIRT.defaultBlockState(), 2);
                level.setBlock(new BlockPos(cx + dx, cy, cz + dz), Blocks.GRASS_BLOCK.defaultBlockState(), 2);
                for (int dy = 1; dy <= 14; dy++) {
                    BlockPos p = new BlockPos(cx + dx, cy + dy, cz + dz);
                    if (!level.getBlockState(p).isAir()) {
                        level.setBlock(p, Blocks.AIR.defaultBlockState(), 2);
                    }
                }
            }
        }
    }

    private static void placeSimpleVanillaTree(ServerLevel level, BlockPos base) {
        for (int dy = 0; dy <= 3; dy++) {
            level.setBlock(base.above(dy), Blocks.OAK_LOG.defaultBlockState(), 3);
        }
        for (int dx = -1; dx <= 1; dx++) {
            for (int dz = -1; dz <= 1; dz++) {
                for (int dy = 3; dy <= 4; dy++) {
                    if (dx == 0 && dz == 0 && dy == 3) continue;
                    level.setBlock(base.offset(dx, dy, dz),
                        Blocks.OAK_LEAVES.defaultBlockState().setValue(LeavesBlock.PERSISTENT, false), 3);
                }
            }
        }
    }

    private static int countBarrelItem(ServerLevel level, BlockPos pos, Item item) {
        return countContainerItemAt(level, pos, item);
    }

    private static int countContainerItemAt(ServerLevel level, BlockPos pos, Item item) {
        if (level.getBlockEntity(pos) instanceof Container c) {
            int sum = 0;
            for (int i = 0; i < c.getContainerSize(); i++) {
                ItemStack s = c.getItem(i);
                if (s.is(item)) sum += s.getCount();
            }
            return sum;
        }
        return 0;
    }

    private static void assertTrue(boolean cond, String msg) {
        if (!cond) throw new AssertionError(msg);
    }
}
