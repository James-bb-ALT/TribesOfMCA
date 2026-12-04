package dev.arandu.tribes.living;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.arandu.tribes.events.LivingEventPublishers;
import dev.arandu.tribes.living.SettlementEnums.*;
import dev.arandu.tribes.naval.TribesNavalBridge;
import dev.arandu.tribes.politics.SettlementCompositionCatalog;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.Container;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.levelgen.structure.StructureStart;
import net.minecraft.world.phys.AABB;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.living.LivingDamageEvent;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.*;

/**
 * Main server coordinator bridging Living Settlements into TribesOfMCA's Forge lifecycle,
 * localized perception, Guard Villagers / MCA Mob Compat / Enhanced Hordes, real warehouse
 * snapshots, adaptive defense, LOD 0/1/2 stepping, and `/tribes settlement ...` commands.
 */
@Mod.EventBusSubscriber(modid = "tribesofmca", bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class LivingSettlementEngine {
    private static long lastServerTickStartNs;

    private LivingSettlementEngine() {}

    public static boolean isInsideActiveProtectedCore(ServerLevel level, BlockPos pos) {
        SettlementWorldSavedData data = SettlementWorldSavedData.get(level);
        return data.isInsideAnyProtectedCore(level.dimension().location().toString(), pos);
    }

    @SubscribeEvent
    public static void onServerTick(TickEvent.ServerTickEvent event) {
        MinecraftServer server = event.getServer();
        if (event.phase == TickEvent.Phase.START) {
            lastServerTickStartNs = System.nanoTime();
            return;
        }
        ServerLevel overworld = server.overworld();
        SettlementWorldSavedData data = SettlementWorldSavedData.get(overworld);
        double tickMs = Math.max(0.1, (System.nanoTime() - lastServerTickStartNs) / 1_000_000.0);
        data.scheduler().recordServerTickMspt(tickMs);

        long nowTick = overworld.getGameTime();
        if (nowTick % 20L != 0L) return;

        // Discover Tribes settlements around active players lazily without re-running worldgen
        if (nowTick % 100L == 0L) {
            discoverSettlementsNearPlayers(server, data, nowTick);
            syncMaritimeEvents(data, nowTick);
        }

        var budget = data.scheduler().currentBudget();
        int totalBlockEdits = 0;

        int tickEntities = 0;
        long tickStartNs = System.nanoTime();
        for (SettlementRecord s : new ArrayList<>(data.settlements().values())) {
            ServerLevel targetLevel = findLevelById(server, s.dimensionId);
            if (targetLevel == null) continue;

            boolean chunkLoaded = targetLevel.isLoaded(s.centerPos);
            SimulationLod lod;
            if (!chunkLoaded) {
                lod = SimulationLod.LOD_2_STRATEGIC_UNLOADED;
            } else {
                boolean playerClose = hasPlayerWithin(targetLevel, s.centerPos, Math.max(96.0, s.administrativeRadius + 48.0));
                lod = playerClose ? SimulationLod.LOD_0_PHYSICAL_FULL : SimulationLod.LOD_1_INTERMEDIATE;
            }

            if (lod == SimulationLod.LOD_2_STRATEGIC_UNLOADED) {
                if (data.scheduler().shouldRunDue(s.settlementId, nowTick, 100, lod)) {
                    SettlementDevelopmentPlanner.simulateStrategicLod2Step(
                        s, data.workOrders(), data.requests(), data.settlements().values(), nowTick
                    );
                    data.setDirty();
                }
                continue;
            }

            // LOD 0 / LOD 1 physical perception, real stock sync, requests, guards, and incremental construction
            if (data.scheduler().shouldRunDue(s.settlementId, nowTick, lod == SimulationLod.LOD_0_PHYSICAL_FULL ? 20 : 60, lod)) {
                syncRealBarrelsAndPopulation(targetLevel, s);
                evaluateLocalizedThreatsAndDefense(targetLevel, data, s, nowTick);
                data.requests().processSettlementRequests(s, data.workOrders(), data.settlements().values(), nowTick);

                // Step active work orders physically
                for (SettlementWorkOrder wo : data.workOrders().activeForSettlement(s.settlementId)) {
                    if (wo.type == WorkOrderType.RECRUIT_GUARD && !wo.hasMissingMaterials()) {
                        if (tryExecuteGuardRecruitment(targetLevel, s, wo, nowTick)) {
                            SettlementDevelopmentPlanner.completeOrderInModel(s, wo, nowTick);
                            LivingEventPublishers.publishOrderCompleted(data.eventBus(), s, wo.type, wo.orderId, wo.location, nowTick);
                        }
                        continue;
                    }
                    if (totalBlockEdits < budget.maxBlockEditsPerTick()) {
                        Mob builder = findIdleAdultBuilder(targetLevel, s);
                        int perOrderCap = lod == SimulationLod.LOD_0_PHYSICAL_FULL ? 8 : 16;
                        totalBlockEdits += PhysicalConstructionService.stepWorkOrderInWorld(
                            targetLevel, s, wo, builder, Math.min(perOrderCap, budget.maxBlockEditsPerTick() - totalBlockEdits), nowTick
                        );
                    }
                }

                if (lod == SimulationLod.LOD_0_PHYSICAL_FULL && nowTick - s.lastMaintenanceTick >= 200L && totalBlockEdits < budget.maxBlockEditsPerTick()) {
                    s.lastMaintenanceTick = nowTick;
                    totalBlockEdits += PhysicalConstructionService.performIncrementalMaintenance(
                        targetLevel, s, Math.min(3, budget.maxBlockEditsPerTick() - totalBlockEdits)
                    );
                }

                if (nowTick % 120L == 0L) {
                    SettlementDevelopmentPlanner.evaluateStrategicStep(
                        s, data.workOrders(), data.requests(),
                        pos -> PhysicalConstructionService.isProtectedBlock(targetLevel, pos, s),
                        nowTick
                    );
                }
                s.lastSimulatedTick = nowTick;
                tickEntities += s.residentNpcIds.size() + s.activeGuardIds.size();
                data.setDirty();
            }
        }
        if (nowTick % 1200L == 0L) {
            data.workOrders().pruneCompletedOlderThan(nowTick, 48000L);
            data.requests().pruneTerminalOlderThan(nowTick, 48000L);
            data.setDirty();
        }
        if (data.eventBus().drainTick() > 0) {
            data.setDirty();
        }
        data.inspector().recordPerf(nowTick, "living_settlements_tick", (System.nanoTime() - tickStartNs) / 1_000_000.0, tickEntities);
    }

    @SubscribeEvent
    public static void onLivingDamage(LivingDamageEvent event) {
        if (!(event.getEntity().level() instanceof ServerLevel level)) return;
        LivingEntity victim = event.getEntity();
        DamageSource source = event.getSource();
        Entity attacker = source != null ? source.getEntity() : null;
        if (!(attacker instanceof Enemy) && !(attacker != null && GuardAndHordeBridge.isEnhancedHordeMember(attacker))) return;

        SettlementWorldSavedData data = SettlementWorldSavedData.get(level);
        SettlementRecord s = data.findByPosition(level.dimension().location().toString(), victim.blockPosition());
        if (s == null) return;

        boolean guard = GuardAndHordeBridge.isGuardEntity(victim);
        boolean civilian = victim instanceof Villager && !guard;
        if (!guard && !civilian) return;

        long now = level.getGameTime();
        s.lastDefenseIncidentTick = now;
        var nearestSeg = s.walls.findNearestSegment(victim.blockPosition());
        IncidentType itype = civilian ? IncidentType.CIVILIAN_ATTACKED : IncidentType.HOSTILE_INTRUSION;
        if (attacker != null && GuardAndHordeBridge.isEnhancedHordeLeaper(attacker) && nearestSeg != null
            && victim.blockPosition().distSqr(nearestSeg.midpoint()) <= 10.0 * 10.0) {
            itype = IncidentType.WALL_CLIMBED;
        }
        String attackerId = attacker != null ? BuiltInRegistries.ENTITY_TYPE.getKey(attacker.getType()).toString() : "unknown";
        s.incidents.recordOrCoalesce(
            s.settlementId, now, victim.blockPosition(),
            nearestSeg != null ? nearestSeg.segmentId : "",
            attackerId, "combat_contact", itype, 0.85,
            event.getAmount(), s.walls.isInsideActiveProtectedCore(victim.blockPosition()),
            0, 0, 0
        );
        data.setDirty();
    }

    @SubscribeEvent
    public static void onLivingDeath(LivingDeathEvent event) {
        if (!(event.getEntity().level() instanceof ServerLevel level)) return;
        LivingEntity victim = event.getEntity();
        SettlementWorldSavedData data = SettlementWorldSavedData.get(level);
        SettlementRecord s = data.findByPosition(level.dimension().location().toString(), victim.blockPosition());
        if (s == null) return;

        long now = level.getGameTime();
        boolean guard = GuardAndHordeBridge.isGuardEntity(victim);
        if (guard) {
            s.activeGuardIds.remove(victim.getUUID());
            s.guardCasualtiesRecent++;
            s.lastDefenseIncidentTick = now;
            var seg = s.walls.findNearestSegment(victim.blockPosition());
            s.incidents.recordOrCoalesce(s.settlementId, now, victim.blockPosition(),
                seg != null ? seg.segmentId : "", "hostile", "guard_lost",
                IncidentType.GUARD_KILLED, 0.90, 0.0, true, 0, 1, 0);
            s.recordHistory(now, "Guarda abatido em servico");
            LivingEventPublishers.publishCitizenOrGuardDeath(data.eventBus(), s, true, victim.getUUID().toString(), victim.blockPosition(), now);
            data.setDirty();
        } else if (victim instanceof Villager) {
            s.residentNpcIds.remove(victim.getUUID());
            s.population = Math.max(0, s.population - 1);
            s.lastDefenseIncidentTick = now;
            LivingEventPublishers.publishCitizenOrGuardDeath(data.eventBus(), s, false, victim.getUUID().toString(), victim.blockPosition(), now);
            data.setDirty();
        }
    }

    private static void discoverSettlementsNearPlayers(MinecraftServer server, SettlementWorldSavedData data, long nowTick) {
        for (ServerPlayer player : server.getPlayerList().getPlayers()) {
            ServerLevel level = player.serverLevel();
            BlockPos p = player.blockPosition();
            String dim = level.dimension().location().toString();
            if (data.findByPosition(dim, p) != null) continue;

            for (String culture : List.of("guarani", "haudenosaunee", "hausa", "maya", "nordic", "pirates")) {
                ResourceLocation structId = new ResourceLocation("tribesofmca", culture + "_village");
                StructureStart start = level.structureManager().getStructureAt(p,
                    level.registryAccess().registryOrThrow(net.minecraft.core.registries.Registries.STRUCTURE).get(structId));
                if (start != null && start.isValid()) {
                    BlockPos center = start.getBoundingBox().getCenter();
                    String sid = dim + "@" + (center.getX() >> 4) + "," + (center.getZ() >> 4);
                    if (data.getSettlement(sid) == null) {
                        var comp = SettlementCompositionCatalog.planForSettlement(culture, level.getSeed(), center.getX() >> 4, center.getZ() >> 4);
                        SettlementRecord rec = new SettlementRecord(
                            sid, dim, culture, culture, comp.archetype().id, nowTick, center, 56, Math.max(6, comp.plannedPopulation()), level.getSeed()
                        );
                        // Register existing structure pieces as initial structures (preserving original buildings intact)
                        int idx = 0;
                        for (var piece : start.getPieces()) {
                            var bb = piece.getBoundingBox();
                            var origin = new BlockPos(bb.minX(), bb.minY(), bb.minZ());
                            var sz = new BlockPos(Math.max(1, bb.getXSpan()), Math.max(1, bb.getYSpan()), Math.max(1, bb.getZSpan()));
                            rec.structures.put(new SettlementStructureRegistry.StructureRecord(
                                "init_" + (idx++), "tribesofmca:initial_piece", origin, sz, 0, 0, "initial", culture, 1,
                                SettlementStructureRegistry.StructureCategory.RESIDENTIAL, 6, 16, true
                            ));
                        }
                        var perim = AdaptivePerimeterPlanner.planPerimeter(rec, 1, 6,
                            SettlementDoctrineCatalog.forDoctrine(rec.defenseDoctrine).initialWallHeight(),
                            List.of(), pos -> false, center.getY());
                        perim.perimeter().state = PerimeterVersionState.ACTIVE;
                        rec.walls.putPerimeter(perim.perimeter());
                        for (var seg : perim.segments()) rec.walls.putSegment(seg);
                        data.registerSettlement(rec);
                        LivingEventPublishers.publishSettlementDiscovered(data.eventBus(), rec, nowTick);
                    }
                    break;
                }
            }
        }
    }

    static void syncRealBarrelsAndPopulation(ServerLevel level, SettlementRecord s) {
        AABB box = new AABB(s.centerPos).inflate(s.administrativeRadius + 16.0, 24.0, s.administrativeRadius + 16.0);
        int adults = 0;
        for (Mob mob : level.getEntitiesOfClass(Mob.class, box)) {
            if (!mob.isAlive()) continue;
            if (GuardAndHordeBridge.isGuardEntity(mob)) {
                s.activeGuardIds.add(mob.getUUID());
                adults++;
            } else if (mob instanceof Villager v && TribesNavalBridge.isNpcAdultForNaval(v)) {
                s.residentNpcIds.add(mob.getUUID());
                adults++;
            }
        }
        s.activeGuardIds.removeIf(id -> {
            Entity e = level.getEntity(id);
            return e != null && !e.isAlive();
        });
        if (adults > 0) {
            s.population = Math.max(adults, s.population);
        }
        s.knownGuardsCount = s.activeGuardIds.size();

        // Sync real barrel stocks and subtract physical withdrawals from loaded barrels without fabricating items
        if (!s.warehouseBarrels.isEmpty()) {
            if (!s.pendingPhysicalWithdrawals.isEmpty()) {
                for (long packed : s.warehouseBarrels) {
                    if (s.pendingPhysicalWithdrawals.isEmpty()) break;
                    BlockPos bp = BlockPos.of(packed);
                    if (!level.isLoaded(bp)) continue;
                    if (level.getBlockEntity(bp) instanceof Container cont) {
                        boolean dirty = false;
                        for (int i = 0; i < cont.getContainerSize(); i++) {
                            ItemStack stack = cont.getItem(i);
                            if (stack.isEmpty() || stack.hasTag() || stack.hasCustomHoverName()) continue;
                            String itemId = BuiltInRegistries.ITEM.getKey(stack.getItem()).toString();
                            int need = s.pendingPhysicalWithdrawals.getOrDefault(itemId, 0);
                            if (need <= 0) continue;
                            int take = Math.min(need, stack.getCount());
                            cont.removeItem(i, take);
                            int rem = need - take;
                            if (rem <= 0) s.pendingPhysicalWithdrawals.remove(itemId);
                            else s.pendingPhysicalWithdrawals.put(itemId, rem);
                            dirty = true;
                        }
                        if (dirty) cont.setChanged();
                    }
                }
            }

            Map<String, Integer> agg = new TreeMap<>();
            for (long packed : s.warehouseBarrels) {
                BlockPos bp = BlockPos.of(packed);
                if (!level.isLoaded(bp)) continue;
                if (level.getBlockEntity(bp) instanceof Container cont) {
                    for (int i = 0; i < cont.getContainerSize(); i++) {
                        ItemStack stack = cont.getItem(i);
                        if (!stack.isEmpty() && !stack.hasTag() && !stack.hasCustomHoverName()) {
                            String itemId = BuiltInRegistries.ITEM.getKey(stack.getItem()).toString();
                            agg.merge(itemId, stack.getCount(), Integer::sum);
                        }
                    }
                }
            }
            for (var pw : s.pendingPhysicalWithdrawals.entrySet()) {
                int cur = agg.getOrDefault(pw.getKey(), 0);
                int net = Math.max(0, cur - pw.getValue());
                if (net == 0) agg.remove(pw.getKey());
                else agg.put(pw.getKey(), net);
            }
            s.setPhysicalStockSnapshot(agg);
            int wheat = s.unreservedStockOf("minecraft:wheat") + s.unreservedStockOf("minecraft:bread") * 3;
            s.foodDaysEstimate = Math.max(0, Math.min(14, wheat / Math.max(1, s.population)));
        }
    }

    private static void syncMaritimeEvents(SettlementWorldSavedData data, long nowTick) {
        var reports = TribesNavalBridge.drainPendingReports();
        if (reports.isEmpty()) return;
        for (var rep : reports) {
            for (SettlementRecord s : data.settlements().values()) {
                if (s.civilizationId.equals(SettlementPersonalityProfile.normalizeCulture(rep.cultureId()))) {
                    boolean loss = rep.eventType().contains("LOSS") || rep.eventType().contains("PIRATE") || rep.eventType().contains("CAPTURED");
                    if (loss) {
                        s.orphanedShipsCount++;
                        s.incidents.recordOrCoalesce(
                            s.settlementId, nowTick, s.harborPos != null ? s.harborPos : s.centerPos,
                            "harbor", rep.eventType(), "naval_event", IncidentType.NAVAL_INTRUSION,
                            0.85, rep.severity(), false, 0, 0, 1
                        );
                    }
                    s.recordHistory(nowTick, "Evento naval: " + rep.eventType() + " (" + rep.detail() + ")");
                    break;
                }
            }
        }
    }

    private static void evaluateLocalizedThreatsAndDefense(
        ServerLevel level,
        SettlementWorldSavedData data,
        SettlementRecord s,
        long nowTick
    ) {
        SettlementDoctrineCatalog.DoctrineSettings doc = SettlementDoctrineCatalog.forDoctrine(s.defenseDoctrine);
        double scanRadius = Math.max(s.administrativeRadius + 18.0, doc.observationRadius() + 12.0);
        AABB box = new AABB(s.centerPos).inflate(scanRadius, 24.0, scanRadius);
        List<SettlementDefensePlanner.ThreatObservation> observations = new ArrayList<>();

        for (Entity e : level.getEntities(null, box)) {
            if (!e.isAlive()) continue;
            if (e instanceof Animal) continue; // Peaceful animals never treated as invaders
            if (!(e instanceof Enemy) && !GuardAndHordeBridge.isEnhancedHordeMember(e)) continue;

            boolean insideCore = s.walls.isInsideActiveProtectedCore(e.blockPosition());
            // Strict localized perception: threat only detected if inside village OR visible near a guard/watchtower/witness
            boolean detected = insideCore;
            if (!detected) {
                for (UUID gid : s.activeGuardIds) {
                    Entity g = level.getEntity(gid);
                    if (g != null && g.isAlive() && g.distanceToSqr(e) <= doc.observationRadius() * doc.observationRadius()) {
                        detected = true;
                        break;
                    }
                }
            }
            if (!detected) {
                for (var wt : s.watchtowers.values()) {
                    if (wt.pos().distSqr(e.blockPosition()) <= wt.observationRadius() * wt.observationRadius()) {
                        detected = true;
                        break;
                    }
                }
            }
            if (!detected) continue;

            double distB = Math.max(0.0, Math.hypot(e.getX() - s.centerPos.getX(), e.getZ() - s.centerPos.getZ()) - s.administrativeRadius * 0.65);
            String tid = BuiltInRegistries.ENTITY_TYPE.getKey(e.getType()).toString();
            observations.add(new SettlementDefensePlanner.ThreatObservation(
                e.getUUID(), tid, e.blockPosition(), false, false, false, true,
                GuardAndHordeBridge.isEnhancedHordeLeaper(e) || tid.contains("spider"),
                GuardAndHordeBridge.isEnhancedHordeMember(e),
                insideCore, distB, insideCore ? 0.90 : 0.70, nowTick
            ));
        }

        SettlementDefensePlanner.updateAlertState(s, observations, nowTick);

        // Territorial guard target enforcement: clear distant chasing outside guard pursuit limit
        for (UUID gid : new ArrayList<>(s.activeGuardIds)) {
            if (!(level.getEntity(gid) instanceof Mob guard) || !guard.isAlive()) continue;
            BlockPos post = GuardAndHordeBridge.readGuardPost(guard);
            var target = guard.getTarget();
            if (target != null && !SettlementDefensePlanner.isTargetWithinGuardPursuitLimit(s, target.blockPosition(), post, false)) {
                guard.setTarget(null);
                if (post != null) {
                    guard.getNavigation().moveTo(post.getX() + 0.5, post.getY(), post.getZ() + 0.5, 1.0);
                }
            }
        }
    }

    private static boolean tryExecuteGuardRecruitment(ServerLevel level, SettlementRecord s, SettlementWorkOrder wo, long nowTick) {
        if (s.population <= 3) return false;
        AABB box = new AABB(s.centerPos).inflate(s.administrativeRadius + 8.0, 16.0, s.administrativeRadius + 8.0);
        for (Villager candidate : level.getEntitiesOfClass(Villager.class, box)) {
            if (!candidate.isAlive() || candidate.isBaby() || GuardAndHordeBridge.isGuardEntity(candidate)) continue;
            BlockPos post = s.gateNodes.isEmpty() ? s.centerPos : s.gateNodes.get(0);
            Mob guard = GuardAndHordeBridge.convertVillagerToGuard(level, candidate, s, post);
            if (guard != null) {
                s.activeGuardIds.add(guard.getUUID());
                s.guardCasualtiesRecent = Math.max(0, s.guardCasualtiesRecent - 1);
                s.recordHistory(nowTick, "Novo guarda recrutado e equipado (" + guard.getDisplayName().getString() + ")");
                return true;
            }
        }
        return false;
    }

    private static Mob findIdleAdultBuilder(ServerLevel level, SettlementRecord s) {
        AABB box = new AABB(s.centerPos).inflate(s.administrativeRadius + 12.0, 16.0, s.administrativeRadius + 12.0);
        for (Villager v : level.getEntitiesOfClass(Villager.class, box)) {
            if (v.isAlive() && !v.isBaby() && !GuardAndHordeBridge.isGuardEntity(v)) return v;
        }
        return null;
    }

    private static ServerLevel findLevelById(MinecraftServer server, String dimId) {
        for (ServerLevel sl : server.getAllLevels()) {
            if (sl.dimension().location().toString().equals(dimId)) return sl;
        }
        return server.overworld();
    }

    private static boolean hasPlayerWithin(ServerLevel level, BlockPos pos, double radius) {
        double rSq = radius * radius;
        for (ServerPlayer sp : level.players()) {
            if (sp.distanceToSqr(pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5) <= rSq) return true;
        }
        return false;
    }

    @SubscribeEvent
    public static void onRegisterCommands(RegisterCommandsEvent event) {
        LiteralArgumentBuilder<CommandSourceStack> root = Commands.literal("tribes")
            .then(Commands.literal("settlement")
                .requires(src -> src.hasPermission(2))
                .then(Commands.literal("inspect").executes(ctx -> runInfoCommand(ctx.getSource(), "inspect")))
                .then(Commands.literal("needs").executes(ctx -> runInfoCommand(ctx.getSource(), "needs")))
                .then(Commands.literal("economy").executes(ctx -> runInfoCommand(ctx.getSource(), "economy")))
                .then(Commands.literal("workorders").executes(ctx -> runInfoCommand(ctx.getSource(), "workorders")))
                .then(Commands.literal("requests").executes(ctx -> runInfoCommand(ctx.getSource(), "requests")))
                .then(Commands.literal("growth").executes(ctx -> runInfoCommand(ctx.getSource(), "growth")))
                .then(Commands.literal("defense").executes(ctx -> runInfoCommand(ctx.getSource(), "defense")))
                .then(Commands.literal("incidents").executes(ctx -> runInfoCommand(ctx.getSource(), "incidents")))
                .then(Commands.literal("guards").executes(ctx -> runInfoCommand(ctx.getSource(), "guards")))
                .then(Commands.literal("perimeter").executes(ctx -> runInfoCommand(ctx.getSource(), "perimeter")))
                .then(Commands.literal("preview_expansion").executes(ctx -> runInfoCommand(ctx.getSource(), "preview_expansion")))
                .then(Commands.literal("simulate").executes(ctx -> runInfoCommand(ctx.getSource(), "simulate")))
                .then(Commands.literal("stats").executes(ctx -> runInfoCommand(ctx.getSource(), "stats"))));
        event.getDispatcher().register(root);
    }

    private static int runInfoCommand(CommandSourceStack src, String mode) {
        ServerLevel level = src.getLevel();
        SettlementWorldSavedData data = SettlementWorldSavedData.get(level);
        if ("stats".equals(mode)) {
            src.sendSuccess(() -> Component.literal("[LivingSettlements] settlements=" + data.settlements().size()
                + " activeOrders=" + data.workOrders().all().size()
                + " smoothedMspt=" + String.format(Locale.ROOT, "%.2f", data.scheduler().smoothedMspt())), false);
            return 1;
        }
        BlockPos pos = BlockPos.containing(src.getPosition());
        SettlementRecord s = data.findByPosition(level.dimension().location().toString(), pos);
        if (s == null && !data.settlements().isEmpty()) {
            s = data.settlements().values().iterator().next();
        }
        if (s == null) {
            src.sendSuccess(() -> Component.literal("[LivingSettlements] Nenhum assentamento registrado nas proximidades."), false);
            return 0;
        }
        final SettlementRecord target = s;
        switch (mode) {
            case "inspect" -> src.sendSuccess(() -> Component.literal(
                "[Settlement " + target.settlementId + "] civ=" + target.civilizationId + " arch=" + target.archetype
                    + " pop=" + target.population + "/" + target.residentialCapacity()
                    + " dev=" + target.developmentLevel + " sec=" + String.format(Locale.ROOT, "%.2f", target.securityIndex)
                    + " alert=" + target.alertState + " doctrine=" + target.defenseDoctrine), false);
            case "needs" -> {
                var map = SettlementNeedsEvaluator.evaluateAll(target);
                StringBuilder sb = new StringBuilder("[Needs ").append(target.settlementId).append("]");
                for (var e : map.values()) {
                    if (e.triggered() || e.severity() > 0.1) sb.append(" ").append(e.need().id).append("=").append(String.format(Locale.ROOT, "%.2f", e.severity()));
                }
                src.sendSuccess(() -> Component.literal(sb.toString()), false);
            }
            case "economy" -> src.sendSuccess(() -> Component.literal(
                "[Economy " + target.settlementId + "] foodDays=" + target.foodDaysEstimate
                    + " stockUnits=" + target.totalStoredUnits() + " barrels=" + target.warehouseBarrels.size()), false);
            case "workorders" -> src.sendSuccess(() -> Component.literal(
                "[WorkOrders " + target.settlementId + "] active=" + data.workOrders().activeForSettlement(target.settlementId).size()), false);
            case "requests" -> src.sendSuccess(() -> Component.literal(
                "[Requests " + target.settlementId + "] open=" + data.requests().openForSettlement(target.settlementId).size()), false);
            case "defense", "guards" -> src.sendSuccess(() -> Component.literal(
                "[Defense " + target.settlementId + "] alert=" + target.alertState
                    + " guards=" + target.activeGuardIds.size() + " towers=" + target.watchtowers.size()
                    + " secIndex=" + String.format(Locale.ROOT, "%.2f", target.securityIndex)), false);
            case "incidents" -> src.sendSuccess(() -> Component.literal(
                "[Incidents " + target.settlementId + "] count=" + target.incidents.all().size()), false);
            case "perimeter", "preview_expansion" -> src.sendSuccess(() -> Component.literal(
                "[Perimeter " + target.settlementId + "] len=" + target.walls.totalPerimeterLength()
                    + " segs=" + target.walls.activeSegments().size()
                    + " integrity=" + String.format(Locale.ROOT, "%.2f", target.walls.averageWallIntegrity())), false);
            case "simulate" -> {
                SettlementDevelopmentPlanner.simulateStrategicLod2Step(target, data.workOrders(), data.requests(), data.settlements().values(), level.getGameTime() + 12000L);
                data.setDirty();
                src.sendSuccess(() -> Component.literal("[Simulated LOD2] " + target.settlementId + " pop=" + target.population + " dev=" + target.developmentLevel), false);
            }
            default -> src.sendSuccess(() -> Component.literal("[Growth " + target.settlementId + "] dev=" + target.developmentLevel + " structures=" + target.structures.all().size() + " ruin=" + target.ruinState), false);
        }
        return 1;
    }
}
