package dev.arandu.culturalships.ai.world;

import com.talhanation.smallships.api.ShipRegistry;
import com.talhanation.smallships.api.ShipType;
import com.talhanation.smallships.world.entity.ship.ContainerShip;
import com.talhanation.smallships.world.entity.ship.Ship;
import dev.arandu.culturalships.CulturalShipsMod;
import dev.arandu.culturalships.ai.control.NavalCaptainController;
import dev.arandu.culturalships.ai.control.NavalNpcTags;
import dev.arandu.culturalships.ai.control.NavalSteeringController;
import dev.arandu.culturalships.ai.control.ShipControlAdapter;
import dev.arandu.culturalships.ai.model.*;
import dev.arandu.culturalships.ai.navigation.*;
import dev.arandu.culturalships.ai.strategy.*;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.server.ServerStartingEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.jetbrains.annotations.Nullable;

import java.util.*;

/**
 * Central 3-level LOD maritime & fluvial simulation manager:
 * - Level 0 (<112b of player): full Small Ships physics + PD steering + RVO collision avoidance + animations
 * - Level 1 (loaded chunks distant): throttled perception & navigation updates
 * - Level 2 (unloaded chunks): abstract strategic travel progression + coherent rematerialization
 * Staggers path queries across a shared per-tick budget to preserve 20 TPS at scale.
 */
public final class NavalSimulationManager {
    public record DiscoveryEntry(
        String originSettlementId,
        String originCultureId,
        UUID shipId,
        @Nullable UUID captainId,
        String regionKey,
        String foundSettlementId,
        String foundCultureId,
        BlockPos location,
        String contextualDecision,
        long discoveredTick
    ) {}

    private static final double LEVEL0_RANGE_SQ = 112.0 * 112.0;
    private static final double LEVEL2_DEMATERIALIZE_SQ = 152.0 * 152.0;
    private static final int MAX_PATH_SOLVES_PER_TICK = 3;

    private static final Map<UUID, NavalCaptainController> CONTROLLERS = new HashMap<>();
    private static final List<DiscoveryEntry> PENDING_DISCOVERIES = Collections.synchronizedList(new ArrayList<>());
    private static ServerLevelWaterGridView sharedWaterGrid;
    private static WaterNavigationGraph sharedNavGraph;
    private static boolean debugEnabled = false;
    private static boolean externalSteppingOnly = false;
    private static NavalEncounterManager.PlayerProtectionPolicy playerPolicy = NavalEncounterManager.PlayerProtectionPolicy.safeDefault();

    // Telemetry metrics
    private static long completedMissionsCount;
    private static long cancelledMissionsCount;
    private static long totalPathSearches;
    private static long lastTickCostNanos;
    private static int pathSolvesThisTick;

    private NavalSimulationManager() {
    }

    public static void setDebugEnabled(boolean enabled) {
        debugEnabled = enabled;
    }

    public static void setExternalSteppingOnly(boolean enabled) {
        externalSteppingOnly = enabled;
    }

    public static boolean isDebugEnabled() {
        return debugEnabled;
    }

    public static long completedMissionsCount() {
        return completedMissionsCount;
    }

    public static long cancelledMissionsCount() {
        return cancelledMissionsCount;
    }

    public static long totalPathSearches() {
        return totalPathSearches;
    }

    public static long lastTickCostNanos() {
        return lastTickCostNanos;
    }

    public static void resetCounters() {
        CONTROLLERS.clear();
        PENDING_DISCOVERIES.clear();
        sharedWaterGrid = null;
        sharedNavGraph = null;
        completedMissionsCount = 0;
        cancelledMissionsCount = 0;
        totalPathSearches = 0;
        lastTickCostNanos = 0;
    }

    public static List<DiscoveryEntry> drainDiscoveries() {
        synchronized (PENDING_DISCOVERIES) {
            if (PENDING_DISCOVERIES.isEmpty()) {
                return List.of();
            }
            List<DiscoveryEntry> copy = List.copyOf(PENDING_DISCOVERIES);
            PENDING_DISCOVERIES.clear();
            return copy;
        }
    }

    public static void assignDelegatedCommand(
        ServerLevel level,
        NavalVesselRecord rec,
        @Nullable String orderType,
        @Nullable BlockPos targetPos,
        @Nullable UUID escortShipId
    ) {
        if (rec == null || level == null) {
            return;
        }
        long nowTick = level.getGameTime();
        if (orderType == null || orderType.isBlank() || "MANUAL".equalsIgnoreCase(orderType)) {
            rec.setDelegatedCommand("", null);
            rec.setEscortedShipId(null);
            NavalCaptainController ctrl = CONTROLLERS.get(rec.shipId());
            if (ctrl != null) {
                ctrl.setRoute(List.of(), NavalSteeringController.SpeedRegime.CRUISE);
            }
            if (level.getEntity(rec.shipId()) instanceof Ship s) {
                ShipControlAdapter.releaseAllControls(s);
            }
            rec.transitionState(NavalShipState.IDLE, nowTick);
            data(level).setDirty();
            return;
        }

        String norm = orderType.toUpperCase(Locale.ROOT);
        rec.setDelegatedCommand(norm, targetPos);
        if ("HOLD".equals(norm)) {
            NavalCaptainController ctrl = CONTROLLERS.get(rec.shipId());
            if (ctrl != null) ctrl.setRoute(List.of(), NavalSteeringController.SpeedRegime.CRUISE);
            if (level.getEntity(rec.shipId()) instanceof Ship s) {
                ShipControlAdapter.releaseAllControls(s);
            }
            rec.transitionState(NavalShipState.DOCKED, nowTick);
        } else if ("ESCORT".equals(norm) && escortShipId != null) {
            rec.setEscortedShipId(escortShipId);
            rec.transitionState(NavalShipState.ESCORTING, nowTick);
        } else if ("RETURN_HOME".equals(norm)) {
            rec.setEscortedShipId(null);
            NavalSettlementRecord home = data(level).settlements().get(rec.homeSettlementId());
            BlockPos dest = targetPos != null ? targetPos : (home != null ? home.harborWaterPos() : null);
            if (dest != null) {
                rec.setCurrentDestination(dest);
                NavalCaptainController ctrl = CONTROLLERS.computeIfAbsent(rec.shipId(), id -> new NavalCaptainController());
                ctrl.setRoute(List.of(Vec3.atCenterOf(dest)), NavalSteeringController.SpeedRegime.CRUISE);
                rec.transitionState(NavalShipState.RETURNING_HOME, nowTick);
            }
        } else if (targetPos != null) {
            rec.setEscortedShipId(null);
            rec.setCurrentDestination(targetPos);
            WaterNavigationGraph navGraph = graph(level);
            NavigabilityProfile prof = level.getEntity(rec.shipId()) instanceof Ship s
                ? ShipControlAdapter.profileOf(s)
                : NavigabilityProfile.forNativeEntityId(rec.shipTypeId(), 3.0);
            NavalCaptainController ctrl = CONTROLLERS.computeIfAbsent(rec.shipId(), id -> new NavalCaptainController());
            var res = NavalPathfinder.findRoute(navGraph, rec.logicalX(), rec.logicalZ(),
                targetPos.getX() + 0.5, targetPos.getZ() + 0.5, rec.logicalY(), prof, NavalPathfinder.RouteCostContext.standard());
            if (res.success()) {
                rec.plannedRoute().clear();
                rec.plannedRoute().addAll(res.waypoints());
                ctrl.setRoute(res.waypoints(), NavalSteeringController.SpeedRegime.CRUISE);
            } else {
                ctrl.setRoute(List.of(Vec3.atCenterOf(targetPos)), NavalSteeringController.SpeedRegime.CRUISE);
            }
            rec.transitionState("PATROL".equals(norm) ? NavalShipState.PATROLLING : NavalShipState.NAVIGATING, nowTick);
        }
        data(level).setDirty();
    }

    public static NavalSimulationSavedData data(ServerLevel level) {
        return NavalSimulationSavedData.get(level);
    }

    public static WaterNavigationGraph graph(ServerLevel level) {
        if (sharedWaterGrid == null || sharedWaterGrid.level() != level) {
            sharedWaterGrid = new ServerLevelWaterGridView(level, level.getSeaLevel() - 1);
            sharedNavGraph = new WaterNavigationGraph(sharedWaterGrid);
        }
        return sharedNavGraph;
    }

    @SubscribeEvent
    public static void onServerStarting(ServerStartingEvent event) {
        resetCounters();
        NavalNpcTags.ensureNativeShipDriverSupport();
    }

    @SubscribeEvent
    public static void onEntityDeath(LivingDeathEvent event) {
        if (event.getEntity().level() instanceof ServerLevel level) {
            UUID deadId = event.getEntity().getUUID();
            NavalSimulationSavedData data = data(level);
            long nowTick = level.getGameTime();
            NavalVesselRecord affected = null;
            for (NavalVesselRecord v : data.vessels().values()) {
                if (v.crewIds().containsKey(deadId)) {
                    boolean wasCaptain = deadId.equals(v.captainId());
                    v.removeCrewMember(deadId);
                    if (wasCaptain) {
                        affected = v;
                    }
                    data.setDirty();
                }
            }
            NavalSettlementRecord home = affected != null
                ? data.settlements().get(affected.homeSettlementId())
                : null;
            if (home == null) {
                var cp = data.professions().getProfile(deadId);
                if (cp != null) {
                    home = data.settlements().get(cp.homeSettlementId());
                }
            }
            if (home != null || affected != null) {
                data.professions().resolveSuccessionOnLoss(home, affected, deadId, nowTick);
                data.setDirty();
            }
        }
    }

    @SubscribeEvent
    public static void onServerTick(TickEvent.ServerTickEvent event) {
        if (event.phase != TickEvent.Phase.END || externalSteppingOnly) {
            return;
        }
        ServerLevel level = event.getServer().overworld();
        if (level == null) {
            return;
        }
        stepSimulation(level, level.getGameTime(), true);
    }

    /**
     * Advance simulation by one tick (can be called explicitly by `/naval simulate <ticks>`).
     */
    public static void stepSimulation(ServerLevel level, long nowTick, boolean respectRateCadence) {
        long t0 = System.nanoTime();
        pathSolvesThisTick = 0;
        NavalSimulationSavedData data = data(level);
        WaterNavigationGraph navGraph = graph(level);

        // Expire stale berth leases every 40 ticks
        if (!respectRateCadence || nowTick % 40L == 0) {
            data.docking().expireAll(nowTick);
        }

        // Clean destroyed / sunken physical ships without free replacement
        List<UUID> removedShips = new ArrayList<>();
        for (NavalVesselRecord rec : data.vessels().values()) {
            if (rec.operationalStatus().isTerminal()) {
                removedShips.add(rec.shipId());
                continue;
            }
            Entity loaded = level.getEntity(rec.shipId());
            if (loaded instanceof Ship ship) {
                rec.setLogicalPose(ship.getX(), ship.getY(), ship.getZ(), ship.getYRot());
                rec.setShipCondition(Math.max(0.0, 1.0 - ship.getDamage() / 100.0));
                ShipControlAdapter.enforceSeatDiscipline(ship);

                if (ship.isRemoved() || ship.isSunken() || ship.isSinking()) {
                    NavalSettlementRecord home = data.settlements().get(rec.homeSettlementId());
                    NavalEconomyAdapter.recordVesselLoss(level, home, rec, null);
                    NavalCrewManager.releaseCrewToLand(level, rec, null, null);
                    rec.transitionState(NavalShipState.DESTROYED, nowTick);
                    removedShips.add(rec.shipId());
                    continue;
                }

                // Evaluate simulation LOD vs nearest online player (never discard loaded ships simply because 0 players are online)
                double minPlayerDistSq = nearestPlayerDistSq(level, ship.getX(), ship.getZ());
                int newLod = (!respectRateCadence || minPlayerDistSq <= LEVEL0_RANGE_SQ) ? 0 : 1;
                rec.setSimulationLevel(newLod);

                // Optional safe dematerialization when underway far from all online players
                if (respectRateCadence && !level.players().isEmpty()
                    && minPlayerDistSq > LEVEL2_DEMATERIALIZE_SQ
                    && rec.operationalStatus().isUnderway() && rec.missionType() != null) {
                    dematerializeToAbstract(level, data, rec, ship, nowTick);
                    continue;
                }

                // Step physical vessel controller at L0 (up to 20Hz) or L1 (every 4 ticks)
                if (!respectRateCadence || newLod == 0 || (nowTick + Math.abs(rec.shipId().hashCode())) % 4L == 0) {
                    tickActiveVessel(level, data, navGraph, rec, ship, nowTick);
                }

                if (debugEnabled && nowTick % 10L == 0) {
                    emitDebugParticles(level, rec);
                }
            } else {
                BlockPos lastPos = BlockPos.containing(rec.logicalX(), rec.logicalY(), rec.logicalZ());
                boolean chunkLoaded = level.isLoaded(lastPos);
                if (rec.simulationLevel() < 2 && chunkLoaded) {
                    // Ship was active in a loaded chunk and vanished without legitimate dematerialization -> destroyed/sunk!
                    NavalSettlementRecord home = data.settlements().get(rec.homeSettlementId());
                    NavalEconomyAdapter.recordVesselLoss(level, home, rec, null);
                    NavalCrewManager.releaseCrewToLand(level, rec, null, null);
                    rec.transitionState(NavalShipState.DESTROYED, nowTick);
                    removedShips.add(rec.shipId());
                    continue;
                }
                // Entity genuinely unloaded into distant chunks: Level 2 abstract strategic simulation
                rec.setSimulationLevel(2);
                double minPlayerDistSq = nearestPlayerDistSq(level, rec.logicalX(), rec.logicalZ());
                if (minPlayerDistSq <= LEVEL0_RANGE_SQ && chunkLoaded) {
                    rematerializeIntoWorld(level, data, navGraph, rec, nowTick);
                } else if (!respectRateCadence || (nowTick + Math.abs(rec.shipId().hashCode())) % 20L == 0) {
                    tickAbstractVessel(level, data, navGraph, rec, nowTick);
                }
            }
        }

        for (UUID dead : removedShips) {
            CONTROLLERS.remove(dead);
            data.removeVessel(dead);
        }

        // Periodic settlement workforce/artisan sync, strategic mission director & TribesOfMCA bridge sync
        if (nowTick % 100L == 0) {
            syncTribesSettlements(level, data, nowTick);
            for (NavalSettlementRecord s : data.settlements().values()) {
                if (s.hasWaterAccess() && level.isLoaded(s.centerPos())) {
                    NavalCrewManager.synchronizeSettlementCareers(level, s, data, nowTick);
                }
            }
            dev.arandu.culturalships.ai.professions.NavalProfessionEconomyAdapter.tickArtisansAndShipyard(level, data, data.professions(), nowTick);
            assignIdleSettlementMissions(level, data, navGraph, nowTick);
        }
        lastTickCostNanos = System.nanoTime() - t0;
    }

    private static void tickActiveVessel(
        ServerLevel level,
        NavalSimulationSavedData data,
        WaterNavigationGraph navGraph,
        NavalVesselRecord rec,
        Ship ship,
        long nowTick
    ) {
        NavalSettlementRecord home = data.settlements().get(rec.homeSettlementId());
        CulturalNavalProfile profile = NavalProfileRegistry.get(rec.civilizationId());
        NavigabilityProfile vesselProfile = ShipControlAdapter.profileOf(ship);
        NavalCaptainController ctrl = CONTROLLERS.computeIfAbsent(rec.shipId(), id -> new NavalCaptainController());

        // Timeout & safety recovery
        long timeout = rec.operationalStatus().defaultTimeoutTicks();
        if (timeout > 0 && rec.ticksInCurrentState(nowTick) > timeout && rec.operationalStatus() != NavalShipState.DOCKED && rec.operationalStatus() != NavalShipState.IDLE) {
            recoverFromTimeout(level, data, navGraph, rec, ship, home, nowTick);
            return;
        }

        // Local perception every 4 ticks when underway
        NavalCollisionAvoidance.AvoidanceResult perception = NavalCollisionAvoidance.AvoidanceResult.CLEAR;
        if (rec.operationalStatus().isUnderway() && (nowTick % 4L == 0)) {
            perception = NavalPerceptionSystem.scanLocalEnvironment(ship, navGraph.grid(), vesselProfile, rec.factionId(), 48.0);
            NavalEncounterManager.evaluateEncounterPerception(
                level, rec, ship, perception.nearbyVessels(), data.vessels(), data.settlements(),
                data.fleets(), data.diplomacy(), playerPolicy, nowTick
            );
        }

        switch (rec.operationalStatus()) {
            case IDLE, DOCKED -> ShipControlAdapter.releaseAllControls(ship);
            case BOARDING -> {
                boolean ready = NavalCrewManager.recruitAndAssignCrew(level, rec, ship, home, profile,
                    rec.missionType() != null ? rec.missionType() : NavalMissionType.FISHING, 2);
                Mob captain = resolveMob(level, rec.captainId());
                double maxBoard = ShipControlAdapter.boardingRangeBlocks(ship);
                double boardDistSq = maxBoard * maxBoard;
                for (UUID cid : rec.crewIds().keySet()) {
                    Mob cm = resolveMob(level, cid);
                    if (cm != null && cm.getVehicle() != ship) {
                        cm.getNavigation().moveTo(ship, 1.05);
                        if (cm.distanceToSqr(ship) <= boardDistSq) {
                            ShipControlAdapter.tryBoardNpc(ship, cm, cid.equals(rec.captainId()));
                        }
                    }
                }
                if (ready && captain != null && captain.getVehicle() == ship) {
                    if (ctrl.waypoints().isEmpty()) {
                        assignPlannedRoute(navGraph, rec, vesselProfile, ctrl, rec.logicalY());
                    }
                    rec.transitionState(NavalShipState.NAVIGATING, nowTick);
                }
            }
            case NAVIGATING, EXPLORING, PATROLLING, ESCORTING, RETURNING_HOME, EVADING, RETREATING, PURSUING -> {
                if (ship.getDriverAnySide() instanceof Player && !rec.isDelegatedAiActive()) {
                    // Manual Player Captain owns the helm: AI yields steering while crew perform aboard tasks.
                    break;
                }
                Mob captain = resolveMob(level, rec.captainId());
                if (captain == null) {
                    if (rec.isDelegatedAiActive()) {
                        // Delegated helmsman check: use first live crew member or run helm orders cleanly
                        for (UUID cid : rec.crewIds().keySet()) {
                            Mob alt = resolveMob(level, cid);
                            if (alt != null && alt.isAlive()) {
                                captain = alt;
                                break;
                            }
                        }
                    }
                    if (captain == null && !rec.isDelegatedAiActive()) {
                        ShipControlAdapter.releaseAllControls(ship);
                        rec.transitionState(NavalShipState.ABANDONED, nowTick);
                        return;
                    }
                }

                // Escort tracks its guarded merchant dynamically while maintaining speed & station
                if (rec.operationalStatus() == NavalShipState.ESCORTING && rec.escortedShipId() != null) {
                    NavalVesselRecord guarded = data.vessels().get(rec.escortedShipId());
                    if (guarded != null && !guarded.operationalStatus().isTerminal()) {
                        int chW = NavigabilityValidator.estimateChannelWidth(navGraph.grid(), (int) ship.getX(), (int) ship.getZ(), 14, vesselProfile);
                        Vec3 slotPt = NavalFleetManager.computeFormationTarget(
                            guarded.logicalX(), guarded.logicalY(), guarded.logicalZ(),
                            guarded.logicalYaw(), NavalFleetManager.FleetFormation.ESCORT, 1, chW
                        );
                        ctrl.setRoute(List.of(slotPt), NavalSteeringController.SpeedRegime.CRUISE);
                        if (guarded.operationalStatus() == NavalShipState.IDLE || guarded.operationalStatus() == NavalShipState.DOCKED) {
                            rec.setEscortedShipId(null);
                            rec.transitionState(NavalShipState.RETURNING_HOME, nowTick);
                        }
                    } else {
                        rec.setEscortedShipId(null);
                        rec.transitionState(NavalShipState.RETURNING_HOME, nowTick);
                    }
                } else if (rec.operationalStatus() == NavalShipState.PURSUING && rec.encounterTargetShipId() != null) {
                    NavalVesselRecord tgt = data.vessels().get(rec.encounterTargetShipId());
                    Entity tgtEnt = level.getEntity(rec.encounterTargetShipId());
                    if (tgt != null && !tgt.operationalStatus().isTerminal()) {
                        double dxT = tgt.logicalX() - ship.getX();
                        double dzT = tgt.logicalZ() - ship.getZ();
                        double distT = Math.hypot(dxT, dzT);
                        Vec3 chasePt;
                        NavalSteeringController.SpeedRegime pursueRegime;
                        if (distT < 16.0) {
                            double nx = distT > 0.1 ? dxT / distT : 1.0;
                            double nz = distT > 0.1 ? dzT / distT : 0.0;
                            // Maintain ~10.5b broadside standoff orbit instead of nose-to-hull ramming
                            double perpX = -nz;
                            double perpZ = nx;
                            double standoff = distT < 9.5 ? -8.0 : 0.0;
                            chasePt = new Vec3(tgt.logicalX() + perpX * 10.5 + nx * standoff, ship.getY(), tgt.logicalZ() + perpZ * 10.5 + nz * standoff);
                            pursueRegime = NavalSteeringController.SpeedRegime.COASTAL_APPROACH;
                        } else {
                            chasePt = new Vec3(tgt.logicalX(), ship.getY(), tgt.logicalZ());
                            pursueRegime = NavalSteeringController.SpeedRegime.PURSUIT;
                        }
                        ctrl.setRoute(List.of(chasePt), pursueRegime);
                        boolean finished = NavalEncounterManager.tickEncounterCombat(
                            level, rec, ship, tgt, tgtEnt instanceof Ship ts ? ts : null,
                            data.settlements(), data.diplomacy(), nowTick
                        );
                        if (finished) return;
                    } else {
                        rec.setEncounterTargetShipId(null);
                        if (rec.escortedShipId() != null) {
                            NavalVesselRecord g = data.vessels().get(rec.escortedShipId());
                            if (g != null && !g.operationalStatus().isTerminal() && g.operationalStatus().isUnderway()) {
                                rec.transitionState(NavalShipState.ESCORTING, nowTick);
                                return;
                            }
                        }
                        rec.transitionState(NavalShipState.RETURNING_HOME, nowTick);
                    }
                } else if (rec.operationalStatus() == NavalShipState.EVADING && home != null) {
                    if (!home.harborWaterPos().equals(rec.currentDestination()) || !ctrl.hasActiveRoute()) {
                        rec.setCurrentDestination(home.harborWaterPos());
                        ctrl.setRoute(List.of(Vec3.atCenterOf(home.harborWaterPos())), NavalSteeringController.SpeedRegime.EVASION);
                    }
                }

                Vec3 avoid = perception.avoidanceVector();
                if (perception.yieldInChannel()) {
                    ShipControlAdapter.releaseAllControls(ship);
                    return;
                }

                if (ctrl.isStuckSeverely()) {
                    rec.transitionState(NavalShipState.STRANDED, nowTick);
                    return;
                }

                double arrivalTol = Math.max(4.5, vesselProfile.hullLength() * 0.45);
                boolean arrived = ctrl.tickNavigation(ship, captain, vesselProfile, avoid, arrivalTol, nowTick);
                if (arrived) {
                    onRouteArrived(level, data, navGraph, rec, ship, home, ctrl, nowTick);
                }
            }
            case FISHING -> {
                ShipControlAdapter.releaseAllControls(ship);
                rec.addFishingTicks(1L);
                if (nowTick % 20L == 0 && !level.getEntitiesOfClass(ServerPlayer.class, ship.getBoundingBox().inflate(48.0)).isEmpty()) {
                    level.sendParticles(ParticleTypes.SPLASH, ship.getX(), ship.getY() + 0.5, ship.getZ(), 4, 1.4, 0.2, 1.4, 0.02);
                }
                if (rec.fishingTicksAccumulated() >= 220L) {
                    boolean warm = level.getBiome(ship.blockPosition()).is(Biomes.WARM_OCEAN)
                        || level.getBiome(ship.blockPosition()).is(Biomes.JUNGLE);
                    int fishermen = Math.max(1, rec.crewIds().size());
                    double skillEff = 1.0;
                    if (rec.captainId() != null) {
                        var capProf = data.professions().getProfile(rec.captainId());
                        if (capProf != null) {
                            skillEff = capProf.skills().fishingYieldMultiplier();
                        }
                    }
                    List<ItemStack> harvest = data.fishing().harvest(
                        ship.getBlockX(), ship.getBlockZ(), fishermen,
                        Math.max(1.0, (vesselProfile.hullLength() / 4.0) * skillEff), warm, nowTick
                    );
                    int fishUnits = 0;
                    for (ItemStack s : harvest) {
                        ShipControlAdapter.addCargoToShip(ship, s);
                        rec.cargoManifest().addEntry("minecraft:cod", s.getCount(), "fishing_ground");
                        fishUnits += s.getCount();
                    }
                    if (fishUnits > 0) {
                        String fishReceipt = (rec.currentMissionId() != null ? rec.currentMissionId().toString() : rec.shipId().toString())
                            + ":fish:" + rec.stateEnteredTick();
                        for (var ce : rec.crewIds().entrySet()) {
                            if (ce.getValue() != null && ce.getValue().countsAsWorkingCrew()) {
                                var cp = data.professions().getProfile(ce.getKey());
                                if (cp != null) {
                                    dev.arandu.culturalships.ai.professions.NavalExperienceTracker.awardAction(
                                        cp,
                                        dev.arandu.culturalships.ai.professions.NavalExperienceTracker.ActionOutcome.FISHING_CATCH,
                                        rec,
                                        home != null ? home.maxWaterwayClass() : NavigationClass.RIVER,
                                        fishReceipt + ":" + cp.npcId(),
                                        fishUnits,
                                        nowTick
                                    );
                                }
                            }
                        }
                    }
                    if (home != null) {
                        home.knowledge().learnFishingGround(ship.blockPosition());
                    }
                    rec.resetFishingTicks();
                    planReturnHome(level, data, navGraph, rec, ship, home, ctrl, vesselProfile, nowTick);
                }
            }
            case TRADING, UNLOADING_CARGO -> {
                ShipControlAdapter.releaseAllControls(ship);
                NavalSettlementRecord targetSet = data.settlements().get(rec.targetSettlementId());
                if (rec.missionType() != null && rec.missionType().isCargoMission() && targetSet != null && rec.operationalStatus() == NavalShipState.TRADING) {
                    NavalEconomyAdapter.deliverCargoToSettlement(level, rec, ship, targetSet, true);
                    planReturnHome(level, data, navGraph, rec, ship, home, ctrl, vesselProfile, nowTick);
                } else {
                    if (home != null) {
                        NavalEconomyAdapter.unloadCatchOrSalvage(level, rec, ship, home);
                    }
                    dev.arandu.culturalships.ai.professions.NavalExperienceTracker.awardMissionCompletionForCrew(
                        data.professions(), rec, home != null ? home.maxWaterwayClass() : NavigationClass.RIVER, nowTick
                    );
                    NavalBerth berth = !rec.reservedBerthId().isEmpty() ? data.docking().get(rec.reservedBerthId()) : null;
                    NavalCrewManager.releaseCrewToLand(level, rec, ship, berth != null ? berth.disembarkPosition() : null);
                    data.docking().releaseShipReservations(rec.shipId());
                    rec.resetMissionState(nowTick);
                    rec.transitionState(NavalShipState.DOCKED, nowTick);
                    completedMissionsCount++;
                }
            }
            case LANDING_PARTY -> {
                ShipControlAdapter.releaseAllControls(ship);
                long elapsed = rec.ticksInCurrentState(nowTick);
                if (elapsed >= 80L) {
                    boolean allBoarded = NavalCrewManager.reembarkLandingParty(level, rec, ship);
                    if (allBoarded || elapsed >= 150L) {
                        planReturnHome(level, data, navGraph, rec, ship, home, ctrl, vesselProfile, nowTick);
                    }
                }
            }
            case STRANDED -> recoverFromTimeout(level, data, navGraph, rec, ship, home, nowTick);
            default -> {
            }
        }
    }

    private static void onRouteArrived(
        ServerLevel level,
        NavalSimulationSavedData data,
        WaterNavigationGraph navGraph,
        NavalVesselRecord rec,
        Ship ship,
        @Nullable NavalSettlementRecord home,
        NavalCaptainController ctrl,
        long nowTick
    ) {
        if (rec.operationalStatus() == NavalShipState.RETURNING_HOME || rec.operationalStatus() == NavalShipState.RETREATING || rec.operationalStatus() == NavalShipState.EVADING) {
            rec.transitionState(NavalShipState.UNLOADING_CARGO, nowTick);
            return;
        }
        if (rec.missionType() == NavalMissionType.FISHING) {
            rec.transitionState(NavalShipState.FISHING, nowTick);
            return;
        }
        if (rec.missionType() == NavalMissionType.MILITARY_TRANSPORT || rec.missionType() == NavalMissionType.COASTAL_RAID) {
            rec.transitionState(NavalShipState.LANDING_PARTY, nowTick);
            NavalSettlementRecord targetSet = data.settlements().get(rec.targetSettlementId());
            BlockPos beach = targetSet != null ? targetSet.centerPos() : ship.blockPosition().offset(4, 1, 0);
            NavalCrewManager.disembarkLandingParty(level, rec, ship, beach);
            if (targetSet != null && home != null) {
                data.diplomacy().recordIntentionalAttackOrPiracy(targetSet, home, 30, nowTick);
                if (rec.missionType() == NavalMissionType.COASTAL_RAID) {
                    NavalEconomyAdapter.loadOutwardTradeCargo(level, rec, ship, targetSet, home, NavalProfileRegistry.get(rec.civilizationId()));
                }
                NavalEconomyAdapter.reportToTribes(
                    targetSet.communityUuid(), targetSet.civilizationId(), "NAVAL_COASTAL_RAID",
                    "raider=" + rec.civilizationId(), home.communityUuid(), nowTick, 60
                );
            }
            return;
        }
        if (rec.missionType() != null && rec.missionType().isCargoMission()) {
            rec.transitionState(NavalShipState.TRADING, nowTick);
            return;
        }
        if (rec.missionType() == NavalMissionType.EXPLORATION && home != null) {
            BlockPos pos = ship.blockPosition();
            int sectorX = pos.getX() >> 4;
            int sectorZ = pos.getZ() >> 4;
            home.knowledge().markSectorExplored(sectorX, sectorZ);
            double bonusRadius = 0.0;
            for (UUID memberId : rec.crewIds().keySet()) {
                var cp = data.professions().getProfile(memberId);
                if (cp != null) {
                    bonusRadius = Math.max(bonusRadius, cp.skills().discoveryRadiusBonusBlocks());
                }
            }
            double discoverRange = 72.0 + bonusRadius;
            String foundSettlementId = "";
            String foundCultureId = "";
            String decision = "OUTPOST_SURVEY";
            // Discover any other settlement near explored point (navigator extends charting radius without changing vessel speed)
            for (NavalSettlementRecord other : data.settlements().values()) {
                if (!other.settlementId().equals(home.settlementId())
                    && other.harborWaterPos().closerThan(pos, discoverRange)) {
                    home.knowledge().learnSettlement(other.settlementId(), other.civilizationId(), other.harborWaterPos(), nowTick);
                    if (foundSettlementId.isEmpty()) {
                        foundSettlementId = other.settlementId();
                        foundCultureId = other.civilizationId();
                        NavalDiplomacyAdapter.NavalStance stance = data.diplomacy().stanceBetween(home, other);
                        decision = (stance == NavalDiplomacyAdapter.NavalStance.HOSTILE || stance == NavalDiplomacyAdapter.NavalStance.AT_WAR)
                            ? "COASTAL_RAID_SCENARIO"
                            : "ESTABLISH_CONTACT_TRADE";
                    }
                }
            }
            String regionKey = sectorX + ":" + sectorZ;
            rec.setLastDiscoverySummary(decision + ":" + regionKey + (foundSettlementId.isEmpty() ? "" : ":" + foundSettlementId));
            PENDING_DISCOVERIES.add(new DiscoveryEntry(
                home.settlementId(), home.civilizationId(), rec.shipId(), rec.captainId(),
                regionKey, foundSettlementId, foundCultureId, pos.immutable(), decision, nowTick
            ));
            planReturnHome(level, data, navGraph, rec, ship, home, ctrl, ShipControlAdapter.profileOf(ship), nowTick);
            return;
        }
        // Any other mission (transport, raid, patrol, diplomacy): head home cleanly
        planReturnHome(level, data, navGraph, rec, ship, home, ctrl, ShipControlAdapter.profileOf(ship), nowTick);
    }

    private static void planReturnHome(
        ServerLevel level,
        NavalSimulationSavedData data,
        WaterNavigationGraph navGraph,
        NavalVesselRecord rec,
        Ship ship,
        @Nullable NavalSettlementRecord home,
        NavalCaptainController ctrl,
        NavigabilityProfile profile,
        long nowTick
    ) {
        if (home == null) {
            rec.transitionState(NavalShipState.IDLE, nowTick);
            return;
        }
        NavalBerth homeBerth = data.docking().reserveBestBerth(home.settlementId(), rec.shipId(), profile, nowTick, 2400L);
        BlockPos target = homeBerth != null ? homeBerth.position() : home.harborWaterPos();
        if (homeBerth != null) {
            rec.setReservedBerthId(homeBerth.berthId());
        }
        var res = NavalPathfinder.findRoute(navGraph, ship.getX(), ship.getZ(), target.getX() + 0.5, target.getZ() + 0.5,
            ship.getY(), profile, NavalPathfinder.RouteCostContext.standard());
        totalPathSearches++;
        if (res.success()) {
            rec.plannedRoute().clear();
            rec.plannedRoute().addAll(res.waypoints());
            ctrl.setRoute(res.waypoints(), NavalSteeringController.SpeedRegime.CRUISE);
        } else {
            ctrl.setRoute(List.of(Vec3.atCenterOf(target)), NavalSteeringController.SpeedRegime.COASTAL_APPROACH);
        }
        rec.setCurrentDestination(target);
        rec.transitionState(NavalShipState.RETURNING_HOME, nowTick);
    }

    private static void recoverFromTimeout(
        ServerLevel level,
        NavalSimulationSavedData data,
        WaterNavigationGraph navGraph,
        NavalVesselRecord rec,
        Ship ship,
        @Nullable NavalSettlementRecord home,
        long nowTick
    ) {
        NavalCaptainController ctrl = CONTROLLERS.computeIfAbsent(rec.shipId(), id -> new NavalCaptainController());
        ctrl.resetStuck();
        rec.incrementFailures();
        data.docking().releaseShipReservations(rec.shipId());

        if (rec.missionFailures() >= 3) {
            NavalCrewManager.releaseCrewToLand(level, rec, ship, null);
            rec.resetMissionState(nowTick);
            cancelledMissionsCount++;
            return;
        }

        if (home != null && rec.operationalStatus() != NavalShipState.RETURNING_HOME) {
            planReturnHome(level, data, navGraph, rec, ship, home, ctrl, ShipControlAdapter.profileOf(ship), nowTick);
        } else {
            NavalCrewManager.releaseCrewToLand(level, rec, ship, null);
            rec.resetMissionState(nowTick);
            cancelledMissionsCount++;
        }
    }

    private static void assignPlannedRoute(WaterNavigationGraph navGraph, NavalVesselRecord rec, NavigabilityProfile profile, NavalCaptainController ctrl, double seaY) {
        if (!rec.plannedRoute().isEmpty()) {
            ctrl.setRoute(rec.plannedRoute(), NavalSteeringController.SpeedRegime.CRUISE);
        } else if (rec.currentDestination() != null && pathSolvesThisTick < MAX_PATH_SOLVES_PER_TICK) {
            pathSolvesThisTick++;
            totalPathSearches++;
            var res = NavalPathfinder.findRoute(navGraph, rec.logicalX(), rec.logicalZ(),
                rec.currentDestination().getX() + 0.5, rec.currentDestination().getZ() + 0.5, seaY, profile, NavalPathfinder.RouteCostContext.standard());
            if (res.success()) {
                rec.plannedRoute().clear();
                rec.plannedRoute().addAll(res.waypoints());
                ctrl.setRoute(res.waypoints(), NavalSteeringController.SpeedRegime.CRUISE);
            } else {
                ctrl.setRoute(List.of(Vec3.atCenterOf(rec.currentDestination())), NavalSteeringController.SpeedRegime.CRUISE);
            }
        }
    }

    private static void tickAbstractVessel(
        ServerLevel level,
        NavalSimulationSavedData data,
        WaterNavigationGraph navGraph,
        NavalVesselRecord rec,
        long nowTick
    ) {
        if (!rec.operationalStatus().isUnderway() || rec.currentDestination() == null) {
            return;
        }
        double dist = Math.hypot(rec.currentDestination().getX() - rec.logicalX(), rec.currentDestination().getZ() - rec.logicalZ());
        if (dist <= 6.0) {
            if (rec.operationalStatus() == NavalShipState.RETURNING_HOME) {
                NavalSettlementRecord home = data.settlements().get(rec.homeSettlementId());
                if (home != null) {
                    if (rec.missionType() != null && rec.missionType().isCargoMission()) {
                        NavalEconomyAdapter.deliverCargoToSettlement(level, rec, null, home, false);
                    } else {
                        NavalEconomyAdapter.unloadCatchOrSalvage(level, rec, null, home);
                    }
                }
                dev.arandu.culturalships.ai.professions.NavalExperienceTracker.awardMissionCompletionForCrew(
                    data.professions(), rec, home != null ? home.maxWaterwayClass() : NavigationClass.RIVER, nowTick
                );
                rec.resetMissionState(nowTick);
                rec.transitionState(NavalShipState.DOCKED, nowTick);
                completedMissionsCount++;
            } else if (rec.missionType() == NavalMissionType.FISHING) {
                int fishermen = Math.max(1, rec.crewIds().size());
                List<ItemStack> harvest = data.fishing().harvest(
                    (int) rec.logicalX(), (int) rec.logicalZ(), fishermen, 1.0, false, nowTick
                );
                for (ItemStack s : harvest) {
                    String id = BuiltInRegistries.ITEM.getKey(s.getItem()).toString();
                    rec.cargoManifest().addEntry(id, s.getCount(), "fishing_ground");
                }
                NavalSettlementRecord home = data.settlements().get(rec.homeSettlementId());
                if (home != null) {
                    rec.setCurrentDestination(home.harborWaterPos());
                    rec.transitionState(NavalShipState.RETURNING_HOME, nowTick);
                }
            } else if (rec.missionType() != null && rec.missionType().isCargoMission()) {
                NavalSettlementRecord tgt = data.settlements().get(rec.targetSettlementId());
                NavalSettlementRecord home = data.settlements().get(rec.homeSettlementId());
                if (tgt != null) {
                    NavalEconomyAdapter.deliverCargoToSettlement(level, rec, null, tgt, true);
                }
                if (home != null) {
                    rec.setCurrentDestination(home.harborWaterPos());
                    rec.transitionState(NavalShipState.RETURNING_HOME, nowTick);
                }
            } else {
                NavalSettlementRecord home = data.settlements().get(rec.homeSettlementId());
                if (home != null) {
                    rec.setCurrentDestination(home.harborWaterPos());
                    rec.transitionState(NavalShipState.RETURNING_HOME, nowTick);
                } else {
                    rec.resetMissionState(nowTick);
                    completedMissionsCount++;
                }
            }
            return;
        }

        // Advance logical pose along heading vector smoothly (~6.5 blocks/sec abstract cruise)
        double stepBlocks = 5.5;
        double dx = rec.currentDestination().getX() - rec.logicalX();
        double dz = rec.currentDestination().getZ() - rec.logicalZ();
        double len = Math.max(1.0, Math.hypot(dx, dz));
        double move = Math.min(len, stepBlocks);
        double nx = rec.logicalX() + (dx / len) * move;
        double nz = rec.logicalZ() + (dz / len) * move;
        float yaw = NavalSteeringController.headingTo(dx, dz);
        rec.setLogicalPose(nx, rec.logicalY(), nz, yaw);
        if (rec.totalRouteBlocks() > 1.0) {
            rec.setProgressFraction(1.0 - Math.max(0.0, (len - move) / rec.totalRouteBlocks()));
        }
        data.setDirty();
    }

    static void dematerializeToAbstract(ServerLevel level, NavalSimulationSavedData data, NavalVesselRecord rec, Ship ship, long nowTick) {
        rec.setLogicalPose(ship.getX(), ship.getY(), ship.getZ(), ship.getYRot());
        rec.setSimulationLevel(2);
        // Snapshot physical ContainerShip cargo into CargoManifest cleanly (zero duplication)
        if (ship instanceof ContainerShip containerShip) {
            rec.cargoManifest().clear();
            for (int i = 0; i < containerShip.getContainerSize(); i++) {
                ItemStack s = containerShip.getItem(i);
                if (!s.isEmpty()) {
                    String itemId = BuiltInRegistries.ITEM.getKey(s.getItem()).toString();
                    rec.cargoManifest().addEntry(itemId, s.getCount(), rec.homeSettlementId());
                    containerShip.setItem(i, ItemStack.EMPTY);
                }
            }
            containerShip.setChanged();
        }
        // Despawn physical NPC passengers & ship without loss (exact UUID & CargoManifest preserved in SavedData!)
        for (Entity p : new ArrayList<>(ship.getPassengers())) {
            if (!(p instanceof Player)) {
                p.discard();
            }
        }
        ship.discard();
        CONTROLLERS.remove(rec.shipId());
        data.setDirty();
    }

    static void rematerializeIntoWorld(
        ServerLevel level,
        NavalSimulationSavedData data,
        WaterNavigationGraph navGraph,
        NavalVesselRecord rec,
        long nowTick
    ) {
        if (level.getEntity(rec.shipId()) != null) {
            return; // Already loaded: strict mutual exclusion
        }
        ShipType type = ShipRegistry.get(new ResourceLocation(rec.shipTypeId()));
        if (type == null) {
            return;
        }
        double x = rec.logicalX();
        double z = rec.logicalZ();
        double y = level.getSeaLevel() - 1.0;

        // Avoid spawning inside another vessel's AABB
        AABB check = new AABB(x - 4, y - 2, z - 4, x + 4, y + 4, z + 4);
        if (!level.getEntitiesOfClass(Ship.class, check).isEmpty()) {
            x += 8.0;
        }
        Ship ship = type.summon(level, x, y, z);
        if (ship == null) {
            return;
        }
        ship.setUUID(rec.shipId());
        ship.setYRot(rec.logicalYaw());
        ShipControlAdapter.markManagedByAi(ship, true);
        ship.getPersistentData().putString("cultural_faction_id", rec.factionId());
        if (ship instanceof ContainerShip && !rec.cargoManifest().entries().isEmpty()) {
            for (CargoManifest.Entry e : rec.cargoManifest().entries()) {
                Item item = BuiltInRegistries.ITEM.get(new ResourceLocation(e.itemId()));
                if (item != null && item != Items.AIR && e.count() > 0) {
                    int remaining = e.count();
                    while (remaining > 0) {
                        int batch = Math.min(item.getMaxStackSize(), remaining);
                        ShipControlAdapter.addCargoToShip(ship, new ItemStack(item, batch));
                        remaining -= batch;
                    }
                }
            }
        }
        level.addFreshEntity(ship);
        rec.setSimulationLevel(0);
        data.setDirty();
    }

    private static void assignIdleSettlementMissions(ServerLevel level, NavalSimulationSavedData data, WaterNavigationGraph navGraph, long nowTick) {
        for (NavalVesselRecord rec : data.vessels().values()) {
            if (pathSolvesThisTick >= MAX_PATH_SOLVES_PER_TICK) {
                break;
            }
            if (rec.operationalStatus() != NavalShipState.IDLE && rec.operationalStatus() != NavalShipState.DOCKED) {
                continue;
            }
            NavalSettlementRecord home = data.settlements().get(rec.homeSettlementId());
            if (home == null || !home.hasWaterAccess()) {
                continue;
            }
            CulturalNavalProfile profile = NavalProfileRegistry.get(rec.civilizationId());
            if (nowTick - home.lastMissionAssignedTick() < profile.cooldownTicksBetweenMissions()) {
                continue;
            }

            Entity loaded = level.getEntity(rec.shipId());
            NavigabilityProfile vesselProfile = loaded instanceof Ship s
                ? ShipControlAdapter.profileOf(s)
                : NavigabilityProfile.forNativeEntityId(rec.shipTypeId(), 2.0);

            int availCrew = NavalCrewManager.findAvailableCrewCandidates(level, home, profile, 48).size();
            var crewReq = dev.arandu.culturalships.ai.professions.VesselCrewRequirements.forShipType(rec.shipTypeId(), null);
            boolean hasTradePartner = !home.knowledge().knownSettlements().isEmpty();

            var ctx = new NavalUtilityAI.MissionContext(
                profile, vesselProfile,
                CaptainPersonality.seeded(rec.shipId()),
                rec.shipCondition(),
                home.hasWaterAccess(),
                availCrew, crewReq.minimumCrew(),
                0.55, 0.55,
                home.knowledge().hazards(nowTick).isEmpty() ? 0.05 : 0.45,
                hasTradePartner, true, true,
                false, availCrew >= 3,
                false, false, 96.0, true
            );

            var scored = NavalUtilityAI.evaluateAll(ctx);
            for (var cand : scored) {
                if (!cand.eligible()) {
                    continue;
                }
                if (startMissionForVessel(level, data, navGraph, rec, loaded instanceof Ship s ? s : null, home, cand.type(), null, nowTick)) {
                    home.setLastMissionAssignedTick(nowTick);
                    break;
                }
            }
        }
    }

    public static boolean startMissionForVessel(
        ServerLevel level,
        NavalSimulationSavedData data,
        WaterNavigationGraph navGraph,
        NavalVesselRecord rec,
        @Nullable Ship ship,
        NavalSettlementRecord home,
        NavalMissionType type,
        @Nullable BlockPos explicitDestination,
        long nowTick
    ) {
        CulturalNavalProfile profile = NavalProfileRegistry.get(rec.civilizationId());
        NavigabilityProfile vesselProfile = ship != null
            ? ShipControlAdapter.profileOf(ship)
            : NavigabilityProfile.forNativeEntityId(rec.shipTypeId(), 2.0);

        if (ship != null) {
            ShipControlAdapter.markManagedByAi(ship, true);
            ship.getPersistentData().putString("cultural_faction_id", rec.factionId());
        }

        if (!NavalCrewManager.recruitAndAssignCrew(level, rec, ship, home, profile, type, type.isCombatCapable() ? 3 : 2)) {
            return false;
        }

        BlockPos dest = explicitDestination;
        String targetSettlementId = "";
        if (dest == null) {
            switch (type) {
                case FISHING -> {
                    dest = home.harborWaterPos().offset(42, 0, 12);
                    if (!home.knowledge().knownFishingGrounds().isEmpty()) {
                        dest = home.knowledge().knownFishingGrounds().get(0);
                    }
                }
                case RIVER_TRADE, COASTAL_TRADE, OCEAN_TRADE, DIPLOMATIC_TRAVEL, RESOURCE_TRANSPORT, PASSENGER_TRANSPORT -> {
                    for (var ks : home.knowledge().knownSettlements().values()) {
                        NavalSettlementRecord other = data.settlements().get(ks.settlementId());
                        if (other != null && data.diplomacy().allowsTrade(home, other)) {
                            NavalBerth berth = data.docking().reserveBestBerth(other.settlementId(), rec.shipId(), vesselProfile, nowTick, 3600L);
                            dest = berth != null ? berth.position() : other.harborWaterPos();
                            targetSettlementId = other.settlementId();
                            if (berth != null) rec.setReservedBerthId(berth.berthId());
                            break;
                        }
                    }
                }
                case MILITARY_TRANSPORT, COASTAL_RAID -> {
                    for (var ks : home.knowledge().knownSettlements().values()) {
                        NavalSettlementRecord other = data.settlements().get(ks.settlementId());
                        if (other != null && data.diplomacy().isMilitaryExpeditionAuthorized(home, other)) {
                            NavalBerth berth = data.docking().reserveBestBerth(other.settlementId(), rec.shipId(), vesselProfile, nowTick, 3600L);
                            dest = berth != null ? berth.position() : other.harborWaterPos();
                            targetSettlementId = other.settlementId();
                            if (berth != null) rec.setReservedBerthId(berth.berthId());
                            break;
                        }
                    }
                    if (targetSettlementId.isEmpty() && explicitDestination == null) {
                        return false;
                    }
                }
                case PIRATE_CRUISE, EXPLORATION, DEFENSIVE_PATROL -> dest = home.harborWaterPos().offset(64, 0, -48);
                default -> dest = home.harborWaterPos().offset(48, 0, 24);
            }
        }
        if (dest == null) {
            return false;
        }

        if (type.isCargoMission() && !targetSettlementId.isEmpty()) {
            NavalSettlementRecord target = data.settlements().get(targetSettlementId);
            if (!NavalEconomyAdapter.loadOutwardTradeCargo(level, rec, ship, home, target, profile)) {
                return false;
            }
        }

        pathSolvesThisTick++;
        totalPathSearches++;
        var res = NavalPathfinder.findRoute(
            navGraph, rec.logicalX(), rec.logicalZ(), dest.getX() + 0.5, dest.getZ() + 0.5,
            rec.logicalY(), vesselProfile, NavalPathfinder.RouteCostContext.standard()
        );
        if (!res.success()) {
            return false;
        }

        rec.setCurrentMissionId(UUID.randomUUID());
        rec.setMissionType(type);
        rec.setTargetSettlementId(targetSettlementId);
        rec.setCurrentDestination(dest);
        rec.setPiracyAggressor(type == NavalMissionType.PIRATE_CRUISE || type == NavalMissionType.NAVAL_INTERCEPTION);
        rec.plannedRoute().clear();
        rec.plannedRoute().addAll(res.waypoints());
        rec.setTotalRouteBlocks(Math.max(1.0, Math.hypot(dest.getX() - rec.logicalX(), dest.getZ() - rec.logicalZ())));
        rec.transitionState(NavalShipState.BOARDING, nowTick);

        NavalCaptainController ctrl = CONTROLLERS.computeIfAbsent(rec.shipId(), id -> new NavalCaptainController());
        ctrl.setRoute(res.waypoints(), type == NavalMissionType.EXPLORATION
            ? NavalSteeringController.SpeedRegime.EXPLORE : NavalSteeringController.SpeedRegime.CRUISE);

        if (type == NavalMissionType.COASTAL_TRADE || type == NavalMissionType.OCEAN_TRADE) {
            if (rec.fleetId() == null && !targetSettlementId.isEmpty()) {
                tryPairIdleEscort(level, data, navGraph, rec, home, dest, nowTick);
            }
        }
        home.setLastMissionAssignedTick(nowTick);
        data.setDirty();
        return true;
    }

    /**
     * Launch an explicit merchant + escort convoy pair using NavalFleetManager.createEscortPair.
     */
    public static boolean launchEscortedConvoy(
        ServerLevel level,
        NavalSimulationSavedData data,
        WaterNavigationGraph navGraph,
        NavalVesselRecord merchant,
        NavalVesselRecord escort,
        NavalSettlementRecord home,
        NavalSettlementRecord targetSettlement,
        long nowTick
    ) {
        Ship mShip = level.getEntity(merchant.shipId()) instanceof Ship s ? s : null;
        Ship eShip = level.getEntity(escort.shipId()) instanceof Ship s ? s : null;
        data.fleets().createEscortPair(merchant, escort);
        NavalMissionType merchantType = NavalMissionType.COASTAL_TRADE;
        boolean mOk = startMissionForVessel(level, data, navGraph, merchant, mShip, home, merchantType, targetSettlement.harborWaterPos(), nowTick);
        if (!mOk) {
            return false;
        }
        CulturalNavalProfile escProf = NavalProfileRegistry.get(escort.civilizationId());
        if (eShip != null) {
            ShipControlAdapter.markManagedByAi(eShip, true);
            eShip.getPersistentData().putString("cultural_faction_id", escort.factionId());
        }
        if (!NavalCrewManager.recruitAndAssignCrew(level, escort, eShip, home, escProf, NavalMissionType.CONVOY_ESCORT, 2)) {
            return false;
        }
        escort.setCurrentMissionId(UUID.randomUUID());
        escort.setMissionType(NavalMissionType.CONVOY_ESCORT);
        escort.setEscortedShipId(merchant.shipId());
        escort.setTargetSettlementId(targetSettlement.settlementId());
        escort.setCurrentDestination(targetSettlement.harborWaterPos());
        escort.transitionState(NavalShipState.ESCORTING, nowTick);
        data.setDirty();
        return true;
    }

    private static void tryPairIdleEscort(
        ServerLevel level,
        NavalSimulationSavedData data,
        WaterNavigationGraph navGraph,
        NavalVesselRecord merchant,
        NavalSettlementRecord home,
        BlockPos dest,
        long nowTick
    ) {
        for (NavalVesselRecord candidate : data.vessels().values()) {
            if (candidate.shipId().equals(merchant.shipId())) {
                continue;
            }
            if (!candidate.homeSettlementId().equals(home.settlementId())) {
                continue;
            }
            if (candidate.operationalStatus() != NavalShipState.IDLE && candidate.operationalStatus() != NavalShipState.DOCKED) {
                continue;
            }
            if (candidate.fleetId() != null) {
                continue;
            }
            Entity ent = level.getEntity(candidate.shipId());
            NavigabilityProfile eProf = ent instanceof Ship s
                ? ShipControlAdapter.profileOf(s)
                : NavigabilityProfile.forNativeEntityId(candidate.shipTypeId(), 2.0);
            if (eProf.hullLength() < 7.0) {
                continue;
            }
            CulturalNavalProfile cProf = NavalProfileRegistry.get(candidate.civilizationId());
            if (!NavalCrewManager.recruitAndAssignCrew(level, candidate, ent instanceof Ship s ? s : null, home, cProf, NavalMissionType.CONVOY_ESCORT, 2)) {
                continue;
            }
            data.fleets().createEscortPair(merchant, candidate);
            candidate.setCurrentMissionId(UUID.randomUUID());
            candidate.setMissionType(NavalMissionType.CONVOY_ESCORT);
            candidate.setEscortedShipId(merchant.shipId());
            candidate.setCurrentDestination(dest);
            if (ent instanceof Ship es) {
                ShipControlAdapter.markManagedByAi(es, true);
                es.getPersistentData().putString("cultural_faction_id", candidate.factionId());
            }
            candidate.transitionState(NavalShipState.ESCORTING, nowTick);
            break;
        }
    }

    /**
     * Soft reflection bridge from TribesOfMCA active CommunityLedger snapshots -> NavalSettlementRecord.
     */
    private static void syncTribesSettlements(ServerLevel level, NavalSimulationSavedData data, long nowTick) {
        try {
            Class<?> bridge = Class.forName("dev.arandu.tribes.naval.TribesNavalBridge");
            boolean active = (boolean) bridge.getMethod("isTribesLedgerActive").invoke(null);
            if (!active) {
                return;
            }
            @SuppressWarnings("unchecked")
            List<Object> snapshots = (List<Object>) bridge.getMethod("snapshotSettlements").invoke(null);
            for (Object snap : snapshots) {
                UUID cid = (UUID) snap.getClass().getMethod("communityId").invoke(snap);
                String culture = CulturalNavalProfile.normalizeCultureKey((String) snap.getClass().getMethod("cultureId").invoke(snap));
                int pop = (int) snap.getClass().getMethod("memberCount").invoke(snap);
                Object wh = snap.getClass().getMethod("warehouse").invoke(snap);
                if (cid == null || wh == null) {
                    continue;
                }
                int wx = (int) wh.getClass().getMethod("x").invoke(wh);
                int wy = (int) wh.getClass().getMethod("y").invoke(wh);
                int wz = (int) wh.getClass().getMethod("z").invoke(wh);
                String id = "tribes_" + cid;
                NavalSettlementRecord existing = data.settlements().get(id);
                if (existing == null) {
                    BlockPos center = new BlockPos(wx, wy, wz);
                    BlockPos harbor = findNearestNavigableHarborWater(level, center, 32);
                    boolean waterAccess = harbor != null;
                    NavalSettlementRecord rec = new NavalSettlementRecord(
                        id, culture, cid, center,
                        harbor != null ? harbor : center, center,
                        waterAccess, waterAccess ? NavigationClass.COASTAL : NavigationClass.SHALLOW_RIVER, pop
                    );
                    data.registerSettlement(rec);
                } else {
                    existing.setPopulation(pop);
                    existing.setWarehouseBarrelPos(new BlockPos(wx, wy, wz));
                }
            }
        } catch (Throwable ignored) {
            // Standalone Cultural Ships run without TribesOfMCA present is valid.
        }
    }

    private static @Nullable BlockPos findNearestNavigableHarborWater(ServerLevel level, BlockPos center, int radius) {
        int seaY = level.getSeaLevel() - 1;
        WaterGridView grid = graph(level).grid();
        BlockPos best = null;
        double bestDistSq = Double.MAX_VALUE;
        for (int dx = -radius; dx <= radius; dx += 4) {
            for (int dz = -radius; dz <= radius; dz += 4) {
                BlockPos probe = new BlockPos(center.getX() + dx, seaY, center.getZ() + dz);
                if (!level.isLoaded(probe)) {
                    continue;
                }
                WaterCellInfo info = grid.sample(probe.getX(), probe.getZ());
                if (info.supports(2, 4.0)) {
                    double d2 = probe.distSqr(center);
                    if (d2 < bestDistSq) {
                        bestDistSq = d2;
                        best = probe;
                    }
                }
            }
        }
        return best;
    }

    private static double nearestPlayerDistSq(ServerLevel level, double x, double z) {
        double best = Double.MAX_VALUE;
        for (ServerPlayer p : level.players()) {
            double dx = p.getX() - x;
            double dz = p.getZ() - z;
            best = Math.min(best, dx * dx + dz * dz);
        }
        return best;
    }

    private static @Nullable Mob resolveMob(ServerLevel level, @Nullable UUID uuid) {
        if (uuid == null) return null;
        return level.getEntity(uuid) instanceof Mob mob && mob.isAlive() ? mob : null;
    }

    private static void emitDebugParticles(ServerLevel level, NavalVesselRecord rec) {
        NavalCaptainController ctrl = CONTROLLERS.get(rec.shipId());
        if (ctrl == null) return;
        for (Vec3 wp : ctrl.waypoints()) {
            level.sendParticles(ParticleTypes.HAPPY_VILLAGER, wp.x, wp.y + 1.2, wp.z, 1, 0.0, 0.0, 0.0, 0.0);
        }
    }
}
