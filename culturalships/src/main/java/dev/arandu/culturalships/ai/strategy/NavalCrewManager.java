package dev.arandu.culturalships.ai.strategy;

import com.talhanation.smallships.world.entity.ship.Ship;
import dev.arandu.culturalships.ai.control.NavalNpcTags;
import dev.arandu.culturalships.ai.control.ShipControlAdapter;
import dev.arandu.culturalships.ai.model.CrewRole;
import dev.arandu.culturalships.ai.model.NavalMissionType;
import dev.arandu.culturalships.ai.professions.NavalCareerProfile;
import dev.arandu.culturalships.ai.professions.NavalProfession;
import dev.arandu.culturalships.ai.professions.NavalProfessionAppearanceManager;
import dev.arandu.culturalships.ai.professions.NavalProfessionEconomyAdapter;
import dev.arandu.culturalships.ai.professions.NavalProfessionManager;
import dev.arandu.culturalships.ai.world.NavalSimulationManager;
import dev.arandu.culturalships.ai.world.NavalSimulationSavedData;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.phys.AABB;
import org.jetbrains.annotations.Nullable;

import java.lang.reflect.Method;
import java.util.*;

/**
 * Recruits existing settlement NPCs through persistent NavalCareerProfile & qualification rules
 * without cloning entities, preserving village keeper floors and restoring land duties on return.
 */
public final class NavalCrewManager {
    private static volatile boolean tribesAdultChecked;
    private static volatile Method tribesAdultMethod;

    private NavalCrewManager() {
    }

    public static boolean isNpcAdult(Mob mob) {
        if (mob == null || !mob.isAlive()) {
            return false;
        }
        if (mob instanceof Villager v && v.isBaby()) {
            return false;
        }
        if (mob.getClass().getName().contains("VillagerEntityMCA")) {
            try {
                if (!tribesAdultChecked) {
                    tribesAdultChecked = true;
                    Class<?> bridge = Class.forName("dev.arandu.tribes.naval.TribesNavalBridge");
                    tribesAdultMethod = bridge.getMethod("isNpcAdultForNaval", Entity.class);
                }
                if (tribesAdultMethod != null) {
                    Object res = tribesAdultMethod.invoke(null, mob);
                    if (res instanceof Boolean b) {
                        return b;
                    }
                }
            } catch (ReflectiveOperationException | LinkageError ignored) {
            }
        }
        return true;
    }

    public static List<Mob> findAvailableCrewCandidates(
        ServerLevel level,
        NavalSettlementRecord settlement,
        CulturalNavalProfile profile,
        int searchRadius
    ) {
        if (level == null || settlement == null) {
            return List.of();
        }
        NavalSimulationSavedData data = NavalSimulationManager.data(level);
        BlockPos c = settlement.centerPos();
        AABB box = new AABB(c).inflate(searchRadius, 16.0, searchRadius);
        List<Mob> pool = new ArrayList<>();
        for (Mob mob : level.getEntitiesOfClass(Mob.class, box)) {
            if (!mob.isAlive() || mob.isPassenger() || !isNpcAdult(mob)) {
                continue;
            }
            if (mob.getTags().contains(NavalNpcTags.CAPTAIN_TAG) || mob.getTags().contains(NavalNpcTags.CREW_TAG)) {
                continue;
            }
            String assignedHome = mob.getPersistentData().getString(NavalNpcTags.HOME_SETTLEMENT_KEY);
            if (!assignedHome.isEmpty() && !assignedHome.equals(settlement.settlementId())) {
                continue;
            }
            if (assignedHome.isEmpty() && isCloserToAnotherSettlement(data, settlement, mob)) {
                continue;
            }
            String className = mob.getClass().getName();
            boolean eligibleNpc = (mob instanceof Villager)
                || className.contains("VillagerEntityMCA")
                || className.contains("Pillager")
                || className.contains("Vindicator");
            if (eligibleNpc) {
                pool.add(mob);
            }
        }
        // Recruit trained naval captains/sailors nearest to harbor first, keeping shore artisans & land keepers for floor
        pool.sort(Comparator
            .comparingInt((Mob m) -> candidatePriorityBucket(data, m))
            .thenComparingDouble(m -> m.distanceToSqr(c.getX() + 0.5, c.getY(), c.getZ() + 0.5)));
        // Protect minimum keeper floor in small settlements!
        int floor = profile.minVillageKeeperFloor();
        if (pool.size() <= floor) {
            return List.of();
        }
        return pool.subList(0, pool.size() - floor);
    }

    private static int candidatePriorityBucket(NavalSimulationSavedData data, Mob mob) {
        NavalCareerProfile prof = data.professions().getProfile(mob.getUUID());
        if (prof == null || prof.permanentProfession() == NavalProfession.NONE) {
            return 4;
        }
        if (prof.permanentProfession().isCaptainProfession()) {
            return 0;
        }
        if (prof.isShoreArtisan()) {
            return 3;
        }
        return 1;
    }

    /**
     * Synchronize career profiles, POIs, and visual props for alive resident NPCs around a water settlement.
     */
    public static List<NavalCareerProfile> synchronizeSettlementCareers(
        ServerLevel level,
        NavalSettlementRecord settlement,
        NavalSimulationSavedData data,
        long nowTick
    ) {
        if (level == null || settlement == null || data == null) {
            return List.of();
        }
        BlockPos c = settlement.centerPos();
        AABB box = new AABB(c).inflate(48.0, 16.0, 48.0);
        List<Mob> residentMobs = new ArrayList<>();
        List<NavalCareerProfile> profiles = new ArrayList<>();

        for (Mob mob : level.getEntitiesOfClass(Mob.class, box)) {
            if (!mob.isAlive()) {
                continue;
            }
            String assignedHome = mob.getPersistentData().getString(NavalNpcTags.HOME_SETTLEMENT_KEY);
            if (!assignedHome.isEmpty() && !assignedHome.equals(settlement.settlementId())) {
                continue;
            }
            if (assignedHome.isEmpty() && isCloserToAnotherSettlement(data, settlement, mob)) {
                continue;
            }
            String className = mob.getClass().getName();
            boolean eligible = (mob instanceof Villager)
                || className.contains("VillagerEntityMCA")
                || className.contains("Pillager")
                || className.contains("Vindicator");
            if (!eligible) {
                continue;
            }
            boolean adult = isNpcAdult(mob);
            residentMobs.add(mob);
        }
        residentMobs.sort(Comparator.comparingDouble(m -> m.distanceToSqr(c.getX() + 0.5, c.getY(), c.getZ() + 0.5)));
        for (Mob mob : residentMobs) {
            NavalCareerProfile prof = data.professions().getOrCreateProfile(
                mob.getUUID(), mob.getDisplayName().getString(), settlement.civilizationId(), settlement.settlementId(), isNpcAdult(mob)
            );
            prof.setHealthRatio(mob.getHealth() / Math.max(1.0F, mob.getMaxHealth()));
            profiles.add(prof);
        }

        List<NavalVesselRecord> settlementVessels = new ArrayList<>();
        for (NavalVesselRecord v : data.vessels().values()) {
            if (settlement.settlementId().equals(v.homeSettlementId()) && !v.operationalStatus().isTerminal()) {
                settlementVessels.add(v);
            }
        }
        int berths = data.docking().berthsForSettlement(settlement.settlementId()).size();
        data.professions().synchronizeSettlementWorkforce(settlement, settlementVessels, berths, profiles, nowTick);

        for (Mob mob : residentMobs) {
            NavalCareerProfile prof = data.professions().getProfile(mob.getUUID());
            if (prof != null) {
                NavalProfessionAppearanceManager.syncAppearance(mob, prof);
                NavalProfessionEconomyAdapter.synchronizeShorePos(level, prof, mob, nowTick);
            }
        }
        return profiles;
    }

    public static boolean recruitAndAssignCrew(
        ServerLevel level,
        NavalVesselRecord vesselRec,
        @Nullable Ship ship,
        NavalSettlementRecord settlement,
        CulturalNavalProfile profile,
        NavalMissionType missionType,
        int desiredCrewSize
    ) {
        validateLivingCrew(level, vesselRec);
        if (vesselRec.captainId() != null && vesselRec.crewIds().size() >= desiredCrewSize) {
            return true;
        }

        List<Mob> candidates = findAvailableCrewCandidates(level, settlement, profile, 22);
        if (candidates.isEmpty()) {
            candidates = findAvailableCrewCandidates(level, settlement, profile, 40);
        }
        if (candidates.isEmpty() && vesselRec.captainId() == null) {
            return false;
        }

        NavalSimulationSavedData data = NavalSimulationManager.data(level);
        long nowTick = level.getGameTime();
        // Ensure workforce assignments & qualifications are initialized before selection
        synchronizeSettlementCareers(level, settlement, data, nowTick);

        List<NavalCareerProfile> candProfiles = new ArrayList<>(candidates.size());
        Map<UUID, Mob> mobById = new HashMap<>();
        Map<UUID, Double> distMap = new HashMap<>();
        for (Mob mob : candidates) {
            mobById.put(mob.getUUID(), mob);
            distMap.put(mob.getUUID(), Math.sqrt(mob.distanceToSqr(settlement.centerPos().getX() + 0.5, settlement.centerPos().getY(), settlement.centerPos().getZ() + 0.5)));
            candProfiles.add(data.professions().getOrCreateProfile(
                mob.getUUID(), mob.getDisplayName().getString(), settlement.civilizationId(), settlement.settlementId(), isNpcAdult(mob)
            ));
        }

        NavalProfessionManager.CrewSelectionResult sel = data.professions().selectQualifiedCrew(
            settlement, vesselRec, missionType, candProfiles, distMap
        );
        if (!sel.success() || sel.captainId() == null) {
            dev.arandu.culturalships.CulturalShipsMod.LOGGER.debug(
                "[NavalCrewManager] Crew selection deferred vessel={} settlement={} mission={} candidates={} reason={}",
                vesselRec.shipTypeId(), settlement.settlementId(), missionType, candProfiles.size(), sel.failureReason());
            return false;
        }

        for (var entry : sel.roles().entrySet()) {
            UUID npcId = entry.getKey();
            CrewRole role = entry.getValue();
            Mob npc = mobById.get(npcId);
            if (npc == null) {
                continue;
            }
            if (role == CrewRole.CAPTAIN) {
                vesselRec.setCaptainId(npcId);
                NavalNpcTags.markCaptain(npc, vesselRec.shipId());
            } else {
                vesselRec.assignCrewMember(npcId, role);
                if (role == CrewRole.PASSENGER) {
                    NavalNpcTags.markPassenger(npc, vesselRec.shipId());
                } else {
                    NavalNpcTags.markCrew(npc, vesselRec.shipId());
                }
            }
            npc.getPersistentData().putString(NavalNpcTags.HOME_SETTLEMENT_KEY, settlement.settlementId());
            NavalCareerProfile cp = data.professions().getProfile(npcId);
            if (cp != null) {
                cp.assignTemporaryMissionDuty(vesselRec.shipId(), role, missionType, vesselRec.currentDestination(), nowTick);
                for (UUID mateId : sel.roles().keySet()) {
                    if (!mateId.equals(npcId) && role.countsAsWorkingCrew()) {
                        cp.recordCrewmate(mateId);
                    }
                }
                NavalProfessionAppearanceManager.syncAppearance(npc, cp);
            }
            if (ship != null) {
                double maxRange = ShipControlAdapter.boardingRangeBlocks(ship);
                if (npc.distanceToSqr(ship) <= maxRange * maxRange) {
                    ShipControlAdapter.tryBoardNpc(ship, npc, role.isDriverSeat());
                }
            }
        }
        return vesselRec.captainId() != null;
    }

    private static boolean isCloserToAnotherSettlement(NavalSimulationSavedData data, NavalSettlementRecord settlement, Mob mob) {
        if (data == null || settlement == null || mob == null) {
            return false;
        }
        double ownDistSq = mob.distanceToSqr(settlement.centerPos().getX() + 0.5, settlement.centerPos().getY(), settlement.centerPos().getZ() + 0.5);
        for (NavalSettlementRecord other : data.settlements().values()) {
            if (other.settlementId().equals(settlement.settlementId())) {
                continue;
            }
            double otherDistSq = mob.distanceToSqr(other.centerPos().getX() + 0.5, other.centerPos().getY(), other.centerPos().getZ() + 0.5);
            if (otherDistSq + 1.0 < ownDistSq) {
                return true;
            }
        }
        return false;
    }

    public static void validateLivingCrew(ServerLevel level, NavalVesselRecord rec) {
        if (level == null || rec == null) {
            return;
        }
        List<UUID> dead = new ArrayList<>();
        for (UUID npcId : rec.crewIds().keySet()) {
            Entity e = level.getEntity(npcId);
            if (e != null && !e.isAlive()) {
                dead.add(npcId);
            }
        }
        for (UUID d : dead) {
            rec.removeCrewMember(d);
        }
    }

    public static void releaseCrewToLand(ServerLevel level, NavalVesselRecord rec, @Nullable Ship ship, @Nullable BlockPos disembarkSpot) {
        long now = level.getGameTime();
        NavalProfessionManager profMgr = NavalSimulationManager.data(level).professions();
        for (UUID npcId : new ArrayList<>(rec.crewIds().keySet())) {
            Entity e = level.getEntity(npcId);
            NavalCareerProfile cp = profMgr.getProfile(npcId);
            if (cp != null) {
                if (cp.currentTemporaryRole() == CrewRole.WARRIOR && cp.originalLandProfession() == NavalProfession.LAND_WARRIOR) {
                    cp.setPermanentProfession(NavalProfession.LAND_WARRIOR, now, "retorno_expedicao");
                }
                cp.clearTemporaryDuty(now);
            }
            if (e instanceof Mob mob) {
                if (ship != null && mob.getVehicle() == ship) {
                    ShipControlAdapter.disembarkNpc(ship, mob, disembarkSpot);
                } else {
                    NavalNpcTags.clearNavalAssignment(mob, now, 120L);
                }
                if (cp != null) {
                    NavalProfessionAppearanceManager.syncAppearance(mob, cp);
                }
            }
        }
        rec.clearCrew();
    }

    /**
     * Disembark non-captain warriors/passengers onto a beachhead while keeping their crew membership
     * intact on NavalVesselRecord so they can re-embark after completing a landing raid or transfer.
     */
    public static int disembarkLandingParty(ServerLevel level, NavalVesselRecord rec, @Nullable Ship ship, @Nullable BlockPos beachSpot) {
        if (level == null || rec == null || ship == null) {
            return 0;
        }
        int disembarked = 0;
        for (var entry : new ArrayList<>(rec.crewIds().entrySet())) {
            if (entry.getValue() == CrewRole.CAPTAIN || entry.getKey().equals(rec.captainId())) {
                continue;
            }
            Entity e = level.getEntity(entry.getKey());
            if (e instanceof Mob mob && mob.isAlive()) {
                if (mob.getVehicle() == ship) {
                    mob.stopRiding();
                    if (beachSpot != null) {
                        mob.moveTo(beachSpot.getX() + 0.5, beachSpot.getY() + 0.2, beachSpot.getZ() + 0.5, mob.getYRot(), mob.getXRot());
                    }
                    disembarked++;
                }
                if (beachSpot != null) {
                    mob.getNavigation().moveTo(beachSpot.getX() + 0.5, beachSpot.getY(), beachSpot.getZ() + 0.5, 1.05);
                }
            }
        }
        return disembarked;
    }

    /**
     * Call disembarked crew back aboard the waiting vessel before departure.
     */
    public static boolean reembarkLandingParty(ServerLevel level, NavalVesselRecord rec, Ship ship) {
        if (level == null || rec == null || ship == null) {
            return true;
        }
        boolean allBack = true;
        for (UUID npcId : new ArrayList<>(rec.crewIds().keySet())) {
            Entity e = level.getEntity(npcId);
            if (!(e instanceof Mob mob) || !mob.isAlive()) {
                continue;
            }
            if (mob.getVehicle() == ship) {
                continue;
            }
            mob.getNavigation().moveTo(ship, 1.15);
            if (mob.distanceToSqr(ship) <= 42.0) {
                ShipControlAdapter.tryBoardNpc(ship, mob, npcId.equals(rec.captainId()));
            } else {
                allBack = false;
            }
        }
        return allBack;
    }

    private static CrewRole chooseRole(boolean needsCaptain, NavalMissionType mission, int currentIdx) {
        if (needsCaptain) {
            return CrewRole.CAPTAIN;
        }
        return switch (mission) {
            case FISHING -> CrewRole.FISHERMAN;
            case RIVER_TRADE, COASTAL_TRADE, OCEAN_TRADE -> currentIdx == 1 ? CrewRole.MERCHANT : CrewRole.SAILOR;
            case EXPLORATION -> CrewRole.EXPLORER;
            case MILITARY_TRANSPORT, COASTAL_RAID -> CrewRole.WARRIOR;
            case DEFENSIVE_PATROL, CONVOY_ESCORT, PIRATE_CRUISE, NAVAL_INTERCEPTION -> CrewRole.GUARD;
            case REPAIR_AND_RESUPPLY -> CrewRole.REPAIRER;
            default -> CrewRole.ROWER;
        };
    }
}
