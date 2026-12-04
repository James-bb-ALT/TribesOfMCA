package dev.arandu.tribes;

import dev.arandu.tribes.politics.CommunityLedger;
import dev.arandu.tribes.politics.CultureCatalog;
import dev.arandu.tribes.politics.VillageAlertPolicy;
import dev.arandu.tribes.politics.WalledVillageZone;
import it.unimi.dsi.fastutil.longs.LongSet;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Supplier;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.animal.IronGolem;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.chunk.ChunkStatus;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureStart;
import net.minecraft.world.phys.AABB;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.EntityJoinLevelEvent;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.living.MobSpawnEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.registries.ForgeRegistries;

/**
 * Prevents monster spawns inside walled villages, caps internal golems/guards,
 * drives gate/curfew alerts and breach alarms, and rewards players for village defense.
 */
public final class WalledVillageProtection {
    private final Supplier<CommunityLedger> ledger;
    private final Map<Long, Long> lastBreachAlertByVillage = new ConcurrentHashMap<>();
    private final Map<Long, Long> lastCurfewDayByVillage = new ConcurrentHashMap<>();

    WalledVillageProtection() {
        this(() -> null);
    }

    WalledVillageProtection(Supplier<CommunityLedger> ledger) {
        this.ledger = ledger;
    }

    @SubscribeEvent
    public void onMonsterPositionCheck(MobSpawnEvent.PositionCheck event) {
        if (!(event.getLevel() instanceof ServerLevel level)) return;
        if (!(event.getEntity() instanceof Enemy)) return;
        if (!isBlockedSpawnType(event.getSpawnType())) return;
        BlockPos pos = event.getEntity().blockPosition();
        if (findWallBounds(level, pos).isPresent()
            || dev.arandu.tribes.living.LivingSettlementEngine.isInsideActiveProtectedCore(level, pos)) {
            event.setResult(Event.Result.DENY);
        }
    }

    @SubscribeEvent
    public void onFinalizeSpawn(MobSpawnEvent.FinalizeSpawn event) {
        if (!(event.getLevel() instanceof ServerLevel level)) return;
        Mob mob = event.getEntity();
        BlockPos pos = mob.blockPosition();
        if (mob instanceof Enemy && isBlockedSpawnType(event.getSpawnType())) {
            if (findWallBounds(level, pos).isPresent()
                || dev.arandu.tribes.living.LivingSettlementEngine.isInsideActiveProtectedCore(level, pos)) {
                event.setSpawnCancelled(true);
                return;
            }
        }
        if (mob instanceof IronGolem) {
            Optional<BoundingBox> bounds = findWallBounds(level, pos);
            if (bounds.isPresent()) {
                int existing = level.getEntitiesOfClass(IronGolem.class, AABB.of(bounds.get()), IronGolem::isAlive).size();
                if (!WalledVillageZone.shouldAllowGolemSpawn(existing)) {
                    event.setSpawnCancelled(true);
                }
            }
        }
    }

    @SubscribeEvent
    public void onEntityJoin(EntityJoinLevelEvent event) {
        if (event.loadedFromDisk() || !(event.getLevel() instanceof ServerLevel level)) return;
        if (event.getEntity() instanceof IronGolem golem) {
            Optional<BoundingBox> bounds = findWallBounds(level, golem.blockPosition());
            if (bounds.isPresent()) {
                int existing = level.getEntitiesOfClass(IronGolem.class, AABB.of(bounds.get()),
                    other -> other.isAlive() && !other.getUUID().equals(golem.getUUID())).size();
                if (!WalledVillageZone.shouldAllowGolemSpawn(existing)) {
                    event.setCanceled(true);
                }
            }
            return;
        }
        if (event.getEntity() instanceof Mob mob && isGuard(mob)) {
            MobSpawnType spawnType = mob.getSpawnType();
            boolean playerOrExplicit = spawnType == MobSpawnType.SPAWN_EGG
                || spawnType == MobSpawnType.COMMAND
                || spawnType == MobSpawnType.MOB_SUMMONED
                || spawnType == MobSpawnType.EVENT;
            if (!playerOrExplicit) {
                Optional<BoundingBox> bounds = findWallBounds(level, mob.blockPosition());
                if (bounds.isPresent()) {
                    int existing = level.getEntitiesOfClass(Mob.class, AABB.of(bounds.get()),
                        other -> other.isAlive() && !other.getUUID().equals(mob.getUUID()) && isGuard(other)).size();
                    if (!WalledVillageZone.shouldAllowGuardSpawn(existing)) {
                        event.setCanceled(true);
                        return;
                    }
                }
            }
            mob.targetSelector.addGoal(1, new NearestAttackableTargetGoal<>(mob, Mob.class, 10, true, false,
                target -> target instanceof Mob targetMob && targetMob.isAlive() && !isGuard(targetMob)
                    && (targetMob instanceof Enemy || targetMob.getType().getCategory() == MobCategory.MONSTER)));
            return;
        }
        if (event.getEntity() instanceof Mob mob && !(mob instanceof Villager)
            && (mob instanceof Enemy || mob.getType().getCategory() == MobCategory.MONSTER)) {
            mob.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(mob, Villager.class, true));
        }
    }

    /** Periodic curfew watch & wall-breach alarm for loaded walled settlements with nearby players. */
    @SubscribeEvent
    public void onLevelTick(TickEvent.LevelTickEvent event) {
        if (event.phase != TickEvent.Phase.END || !(event.level instanceof ServerLevel level)) return;
        long now = level.getGameTime();
        if (now % 20 != 0 || level.players().isEmpty()) return;

        for (ServerPlayer player : level.players()) {
            Optional<BoundingBox> boundsOpt = findSettlementBounds(level, player.blockPosition());
            if (boundsOpt.isEmpty()) continue;
            BoundingBox bounds = boundsOpt.get();
            long villageKey = ((long) bounds.minX() << 32) ^ (bounds.minZ() & 0xffffffffL);

            var area = AABB.of(bounds);
            var enemies = level.getEntitiesOfClass(Mob.class, area,
                WalledVillageProtection::isSurfaceThreat);
            if (!enemies.isEmpty()) {
                Mob threat = enemies.get(0);
                var civilians = level.getEntitiesOfClass(Mob.class, area,
                    m -> m.isAlive() && !(m instanceof Enemy) && !isGuard(m)
                        && McaCultureBridge.isMca(m) && m.getTarget() == null);
                for (Mob civilian : civilians) {
                    double distance = civilian.distanceToSqr(threat);
                    if (distance < 18.0 * 18.0) {
                        double dx = civilian.getX() - threat.getX();
                        double dz = civilian.getZ() - threat.getZ();
                        double len = Math.max(0.001, Math.sqrt(dx * dx + dz * dz));
                        double rx = civilian.getX() - threat.getX();
                        double rz = civilian.getZ() - threat.getZ();
                        // Civilian safe point lies beyond the village perimeter, so fleeing
                        // does not strand the villager beside the attacker inside the village.
                        double cx = (bounds.minX() + bounds.maxX()) * 0.5;
                        double cz = (bounds.minZ() + bounds.maxZ()) * 0.5;
                        double nx = rx / Math.max(1.0, (bounds.maxX() - bounds.minX()) * 0.5 - 4.0);
                        double nz = rz / Math.max(1.0, (bounds.maxZ() - bounds.minZ()) * 0.5 - 4.0);
                        double norm = Math.max(0.001, Math.sqrt(nx * nx + nz * nz));
                        double fleeX = cx + nx / norm * ((bounds.maxX() - bounds.minX()) * 0.5 + 8.0);
                        double fleeZ = cz + nz / norm * ((bounds.maxZ() - bounds.minZ()) * 0.5 + 8.0);
                        civilian.getNavigation().moveTo(fleeX, civilian.getY(), fleeZ, 1.25);
                    }
                }
            }
            var alert = VillageAlertPolicy.classifyThreat(!enemies.isEmpty(), level.getDayTime());

            if (now % 20 == 0 && !enemies.isEmpty()) {
                for (Mob guard : level.getEntitiesOfClass(Mob.class, area,
                    m -> m.isAlive() && isGuard(m) && (m.getTarget() == null || !m.getTarget().isAlive()))) {
                    Mob nearest = null;
                    double bestDist = 48.0 * 48.0;
                    for (Mob enemy : enemies) {
                        double d = guard.distanceToSqr(enemy);
                        if (d < bestDist) {
                            bestDist = d;
                            nearest = enemy;
                        }
                    }
                    if (nearest != null) {
                        guard.setTarget(nearest);
                    }
                }
            }

            if (now % 100 == 0 && alert == VillageAlertPolicy.AlertKind.BREACH_ALERT) {
                long prevAlert = lastBreachAlertByVillage.getOrDefault(villageKey, -1000L);
                if (now - prevAlert >= 2400L) {
                    lastBreachAlertByVillage.put(villageKey, now);
                    Mob firstEnemy = enemies.get(0);
                    level.playSound(null, player.blockPosition(), SoundEvents.BELL_RESONATE,
                        SoundSource.NEUTRAL, 0.55F, 1.0F);
                    player.sendSystemMessage(Component.translatable("message.tribesofmca.village.breach_alert",
                        firstEnemy.getName()));
                }
            } else if (now % 100 == 0 && alert == VillageAlertPolicy.AlertKind.CURFEW_WATCH) {
                long day = level.getDayTime() / 24000L;
                if (lastCurfewDayByVillage.getOrDefault(villageKey, -1L) < day) {
                    lastCurfewDayByVillage.put(villageKey, day);
                    String culture = RegionalCultures.at(level, player.getBlockX(), player.getBlockZ());
                    level.playSound(null, player.blockPosition(), SoundEvents.BELL_BLOCK,
                        SoundSource.NEUTRAL, 0.50F, 0.95F);
                    player.sendSystemMessage(Component.translatable(VillageAlertPolicy.curfewMessageKey(culture)));
                }
            }
        }
    }

    /** Includes modded hostile mobs that do not implement vanilla's Enemy marker. */
    private static boolean isSurfaceThreat(Mob mob) {
        if (!mob.isAlive()) return false;
        boolean targetsVillager = mob.getTarget() instanceof Villager
            || dev.arandu.tribes.McaCultureBridge.isMca(mob.getTarget());
        if (!isDangerousMob(mob instanceof Enemy, mob.getType().getCategory(), targetsVillager)) return false;
        int surfaceY = mob.level().getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
            mob.blockPosition().getX(), mob.blockPosition().getZ());
        return isAtSurface(mob.blockPosition().getY(), surfaceY);
    }

    static boolean isDangerousMob(boolean enemyMarker, MobCategory category, boolean targetsVillager) {
        return enemyMarker || category == MobCategory.MONSTER || targetsVillager;
    }

    static boolean isAtSurface(int mobY, int surfaceY) {
        return mobY >= surfaceY;
    }

    /** Awards village defense credit & local villager rapport when a player defeats monsters inside/at a village. */
    @SubscribeEvent
    public void onHostileSlain(LivingDeathEvent event) {
        if (!(event.getEntity() instanceof Mob mob) || !(mob instanceof Enemy)) return;
        if (!(mob.level() instanceof ServerLevel level)) return;
        if (!(event.getSource().getEntity() instanceof ServerPlayer player)) return;

        BlockPos pos = mob.blockPosition();
        boolean insideWall = findWallBounds(level, pos).isPresent();
        boolean insideVillage = insideWall || !level.structureManager()
            .startsForStructure(new ChunkPos(pos), s -> s instanceof CulturalVillageStructure).isEmpty();
        if (!insideVillage) return;

        var pData = player.getPersistentData();
        int prev = pData.getInt("tribes_village_defenses");
        var outcome = VillageAlertPolicy.evaluateDefenseCredit(prev, insideWall);
        pData.putInt("tribes_village_defenses", outcome.newStanding());

        CommunityLedger l = ledger.get();
        if (l != null) {
            long tick = level.getGameTime();
            int credited = 0;
            for (Mob villager : level.getEntitiesOfClass(Mob.class, mob.getBoundingBox().inflate(24),
                m -> m.isAlive() && McaCultureBridge.isMca(m) && McaCultureBridge.isAdultMca(m))) {
                if (l.recordDefenseAction(villager.getUUID(), player.getUUID(), outcome.trustBonus(), tick)) {
                    if (++credited >= 6) break;
                }
            }
        }

        String culture = RegionalCultures.at(level, pos.getX(), pos.getZ());
        String cultureDisplay = CultureCatalog.supports(culture) ? CultureCatalog.require(culture).display() : "Village";
        if (outcome.milestoneReached()) {
            player.sendSystemMessage(Component.translatable("message.tribesofmca.village.defense_hero",
                cultureDisplay, outcome.newStanding()));
        } else {
            player.sendSystemMessage(Component.translatable("message.tribesofmca.village.defense_thanks",
                cultureDisplay, outcome.newStanding()));
        }
    }

    public static boolean shouldBlockSpawnForLiving(ServerLevel level, MobSpawnType type, BlockPos pos) {
        if (!isBlockedSpawnType(type)) return false;
        return findWallBounds(level, pos).isPresent()
            || dev.arandu.tribes.living.LivingSettlementEngine.isInsideActiveProtectedCore(level, pos);
    }

    private static boolean isBlockedSpawnType(MobSpawnType type) {
        return type == MobSpawnType.NATURAL
            || type == MobSpawnType.CHUNK_GENERATION
            || type == MobSpawnType.PATROL;
    }

    private static boolean isGuard(Mob mob) {
        if (mob instanceof Villager villager) {
            var key = ForgeRegistries.VILLAGER_PROFESSIONS.getKey(villager.getVillagerData().getProfession());
            if (key != null && "guard".equals(key.getPath())) return true;
        }
        var typeKey = ForgeRegistries.ENTITY_TYPES.getKey(mob.getType());
        return typeKey != null && "guard".equals(typeKey.getPath());
    }

    static Optional<BoundingBox> findWallBounds(ServerLevel level, BlockPos pos) {
        Map<Structure, LongSet> structures = level.structureManager().getAllStructuresAt(pos);
        if (structures.isEmpty()) return Optional.empty();
        for (var entry : structures.entrySet()) {
            long[] packedStarts = entry.getValue().toLongArray();
            for (long packed : packedStarts) {
                int chunkX = ChunkPos.getX(packed);
                int chunkZ = ChunkPos.getZ(packed);
                var chunk = level.getChunk(chunkX, chunkZ, ChunkStatus.STRUCTURE_STARTS, false);
                if (chunk == null) continue;
                StructureStart start = chunk.getStartForStructure(entry.getKey());
                if (start == null || !start.isValid()) continue;
                for (var piece : start.getPieces()) {
                    if (piece instanceof WalledPerimeterPiece wall && wall.containsInsideWall(pos)) {
                        return Optional.of(wall.wallProtectionBounds());
                    }
                }
            }
        }
        return Optional.empty();
    }

    /** Finds a wall enclosure first, then the bounds of any cultural village structure. */
    private static Optional<BoundingBox> findSettlementBounds(ServerLevel level, BlockPos pos) {
        Optional<BoundingBox> wallBounds = findWallBounds(level, pos);
        if (wallBounds.isPresent()) return wallBounds;
        Map<Structure, LongSet> structures = level.structureManager().getAllStructuresAt(pos);
        for (var entry : structures.entrySet()) {
            if (!(entry.getKey() instanceof CulturalVillageStructure)) continue;
            for (long packed : entry.getValue().toLongArray()) {
                int chunkX = ChunkPos.getX(packed);
                int chunkZ = ChunkPos.getZ(packed);
                var chunk = level.getChunk(chunkX, chunkZ, ChunkStatus.STRUCTURE_STARTS, false);
                if (chunk == null) continue;
                StructureStart start = chunk.getStartForStructure(entry.getKey());
                if (start != null && start.isValid() && start.getBoundingBox().isInside(pos)) {
                    return Optional.of(start.getBoundingBox());
                }
            }
        }
        return Optional.empty();
    }
}
