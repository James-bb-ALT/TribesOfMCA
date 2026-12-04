package dev.arandu.culturalships.ai.world;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.talhanation.smallships.api.ShipRegistry;
import com.talhanation.smallships.api.ShipType;
import com.talhanation.smallships.world.entity.ship.Ship;
import dev.arandu.culturalships.CulturalShipsMod;
import dev.arandu.culturalships.ai.control.ShipControlAdapter;
import dev.arandu.culturalships.ai.model.NavalMissionType;
import dev.arandu.culturalships.ai.model.NavigationClass;
import dev.arandu.culturalships.ai.professions.NavalCareerProfile;
import dev.arandu.culturalships.ai.professions.NavalProfession;
import dev.arandu.culturalships.ai.professions.NavalQualification;
import dev.arandu.culturalships.ai.professions.NavalSkillComponent;
import dev.arandu.culturalships.ai.professions.NavalWorkforcePlanner;
import dev.arandu.culturalships.ai.professions.VesselCrewRequirements;
import dev.arandu.culturalships.ai.strategy.CulturalNavalProfile;
import dev.arandu.culturalships.ai.strategy.NavalCrewManager;
import dev.arandu.culturalships.ai.strategy.NavalSettlementRecord;
import dev.arandu.culturalships.ai.strategy.NavalVesselRecord;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.entity.vehicle.Boat;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;

/**
 * Operational `/naval` administrative & debug CLI command suite (Section 34).
 */
public final class NavalCommands {
    private NavalCommands() {
    }

    @SubscribeEvent
    public static void onRegisterCommands(RegisterCommandsEvent event) {
        register(event.getDispatcher());
    }

    private static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(
            Commands.literal("naval")
                .requires(src -> src.hasPermission(2))
                .then(Commands.literal("debug")
                    .then(Commands.literal("on").executes(ctx -> toggleDebug(ctx.getSource(), true)))
                    .then(Commands.literal("off").executes(ctx -> toggleDebug(ctx.getSource(), false)))
                    .executes(ctx -> toggleDebug(ctx.getSource(), !NavalSimulationManager.isDebugEnabled())))
                .then(Commands.literal("stats").executes(ctx -> showStats(ctx.getSource())))
                .then(Commands.literal("missions").executes(ctx -> listMissions(ctx.getSource())))
                .then(Commands.literal("fleets").executes(ctx -> listFleets(ctx.getSource())))
                .then(Commands.literal("inspect")
                    .then(Commands.argument("uuid", StringArgumentType.word())
                        .executes(ctx -> inspectVessel(ctx.getSource(), StringArgumentType.getString(ctx, "uuid"))))
                    .executes(ctx -> inspectNearest(ctx.getSource())))
                .then(Commands.literal("spawn_test")
                    .then(Commands.argument("civilization", StringArgumentType.word())
                        .executes(ctx -> spawnTestVessel(ctx.getSource(), StringArgumentType.getString(ctx, "civilization")))))
                .then(Commands.literal("assign_mission")
                    .then(Commands.argument("mission", StringArgumentType.word())
                        .executes(ctx -> assignNearestMission(ctx.getSource(), StringArgumentType.getString(ctx, "mission")))))
                .then(Commands.literal("route_preview").executes(ctx -> routePreview(ctx.getSource())))
                .then(Commands.literal("simulate")
                    .then(Commands.argument("ticks", IntegerArgumentType.integer(1, 5000))
                        .executes(ctx -> simulateTicks(ctx.getSource(), IntegerArgumentType.getInteger(ctx, "ticks")))))
                .then(Commands.literal("professions").executes(ctx -> listProfessions(ctx.getSource())))
                .then(Commands.literal("workforce")
                    .then(Commands.argument("settlement_id", StringArgumentType.word())
                        .executes(ctx -> inspectWorkforce(ctx.getSource(), StringArgumentType.getString(ctx, "settlement_id"))))
                    .executes(ctx -> inspectWorkforce(ctx.getSource(), "")))
                .then(Commands.literal("crew")
                    .then(Commands.literal("inspect").executes(ctx -> inspectCrew(ctx.getSource()))))
                .then(Commands.literal("profession")
                    .then(Commands.literal("stats").executes(ctx -> professionStats(ctx.getSource())))
                    .then(Commands.literal("assign")
                        .then(Commands.argument("profession", StringArgumentType.word())
                            .executes(ctx -> assignNearestProfession(ctx.getSource(), StringArgumentType.getString(ctx, "profession"), "")))))
                .then(Commands.literal("skill")
                    .then(Commands.literal("inspect").executes(ctx -> inspectNearestSkill(ctx.getSource()))))
                .then(Commands.literal("qualification")
                    .then(Commands.literal("inspect").executes(ctx -> inspectNearestQualifications(ctx.getSource()))))
                .then(Commands.literal("training").executes(ctx -> startOrInspectTraining(ctx.getSource())))
                .then(Commands.literal("promotion").executes(ctx -> promoteNearest(ctx.getSource())))
        );
    }

    private static int toggleDebug(CommandSourceStack src, boolean enabled) {
        NavalSimulationManager.setDebugEnabled(enabled);
        src.sendSuccess(() -> Component.literal("Cultural Naval AI debug overlays = " + enabled), false);
        return 1;
    }

    private static int showStats(CommandSourceStack src) {
        ServerLevel level = src.getLevel();
        NavalSimulationSavedData data = NavalSimulationManager.data(level);
        int l0 = 0, l1 = 0, l2 = 0;
        for (NavalVesselRecord v : data.vessels().values()) {
            switch (v.simulationLevel()) {
                case 0 -> l0++;
                case 1 -> l1++;
                default -> l2++;
            }
        }
        final int fl0 = l0, fl1 = l1, fl2 = l2;
        src.sendSuccess(() -> Component.literal(String.format(
            "NavalAI Stats | vessels=%d (L0=%d L1=%d L2=%d) | settlements=%d | berths=%d | fishingPools=%d | completed=%d | cancelled=%d | pathSearches=%d | tickNs=%d",
            data.vessels().size(), fl0, fl1, fl2, data.settlements().size(), data.docking().allBerths().size(),
            data.fishing().poolCount(), NavalSimulationManager.completedMissionsCount(),
            NavalSimulationManager.cancelledMissionsCount(), NavalSimulationManager.totalPathSearches(),
            NavalSimulationManager.lastTickCostNanos()
        )), false);
        return 1;
    }

    private static int listMissions(CommandSourceStack src) {
        NavalSimulationSavedData data = NavalSimulationManager.data(src.getLevel());
        src.sendSuccess(() -> Component.literal("=== Active Naval Vessels (" + data.vessels().size() + ") ==="), false);
        for (NavalVesselRecord v : data.vessels().values()) {
            src.sendSuccess(() -> Component.literal(String.format(
                "%s [%s] civ=%s state=%s mission=%s lod=%d cargo=%d",
                v.shipId().toString().substring(0, 8), v.shipTypeId(), v.civilizationId(),
                v.operationalStatus(), v.missionType(), v.simulationLevel(), v.cargoManifest().totalUnits()
            )), false);
        }
        return data.vessels().size();
    }

    private static int listFleets(CommandSourceStack src) {
        NavalSimulationSavedData data = NavalSimulationManager.data(src.getLevel());
        src.sendSuccess(() -> Component.literal("Naval Fleets active: " + data.fleets().allFleets().size()), false);
        for (var fm : data.fleets().allFleets()) {
            src.sendSuccess(() -> Component.literal("Fleet " + fm.fleetId.toString().substring(0, 8)
                + " civ=" + fm.civilizationId + " formation=" + fm.formation + " ships=" + fm.memberShipIds.size()), false);
        }
        return 1;
    }

    private static int inspectVessel(CommandSourceStack src, String idPrefix) {
        NavalSimulationSavedData data = NavalSimulationManager.data(src.getLevel());
        for (NavalVesselRecord v : data.vessels().values()) {
            if (v.shipId().toString().startsWith(idPrefix)) {
                printInspection(src, v);
                return 1;
            }
        }
        src.sendFailure(Component.literal("No vessel matching UUID prefix: " + idPrefix));
        return 0;
    }

    private static int inspectNearest(CommandSourceStack src) {
        Vec3 pos = src.getPosition();
        NavalSimulationSavedData data = NavalSimulationManager.data(src.getLevel());
        NavalVesselRecord nearest = null;
        double best = Double.MAX_VALUE;
        for (NavalVesselRecord v : data.vessels().values()) {
            double d = Math.hypot(v.logicalX() - pos.x, v.logicalZ() - pos.z);
            if (d < best) {
                best = d;
                nearest = v;
            }
        }
        if (nearest == null) {
            src.sendFailure(Component.literal("No managed naval vessels registered."));
            return 0;
        }
        printInspection(src, nearest);
        return 1;
    }

    private static void printInspection(CommandSourceStack src, NavalVesselRecord v) {
        src.sendSuccess(() -> Component.literal(String.format(
            "Vessel %s (%s) | civ=%s home=%s -> target=%s | state=%s | mission=%s | crew=%d | cond=%.2f | lod=%d | berth=%s",
            v.shipId(), v.shipTypeId(), v.civilizationId(), v.homeSettlementId(), v.targetSettlementId(),
            v.operationalStatus(), v.missionType(), v.crewIds().size(), v.shipCondition(), v.simulationLevel(), v.reservedBerthId()
        )), false);
    }

    private static int spawnTestVessel(CommandSourceStack src, String rawCiv) {
        ServerLevel level = src.getLevel();
        String civ = CulturalNavalProfile.normalizeCultureKey(rawCiv);
        String shipId = switch (civ) {
            case "guarani" -> "culturalships:guarani_igara_small";
            case "haudenosaunee" -> "culturalships:haudenosaunee_travel_canoe";
            case "hausa" -> "culturalships:hausa_river_merchant";
            case "maya" -> "culturalships:maya_covered_merchant_canoe";
            case "nordic" -> "culturalships:nordic_longship";
            default -> "culturalships:pirate_sloop";
        };
        ShipType type = ShipRegistry.get(new ResourceLocation(shipId));
        if (type == null) {
            src.sendFailure(Component.literal("Unknown ship type " + shipId));
            return 0;
        }
        Vec3 pos = src.getPosition();
        Ship ship = type.summon(level, pos.x + 3.0, pos.y, pos.z);
        if (ship == null) {
            return 0;
        }
        ship.setVariant(Boat.Type.OAK);
        ShipControlAdapter.markManagedByAi(ship, true);
        level.addFreshEntity(ship);

        NavalSimulationSavedData data = NavalSimulationManager.data(level);
        String settlementId = "test_" + civ + "_" + (int) pos.x;
        BlockPos bp = BlockPos.containing(pos);
        NavalSettlementRecord s = new NavalSettlementRecord(settlementId, civ, null, bp, bp.offset(4, 0, 0), null, true, NavigationClass.OPEN_OCEAN, 12);
        data.registerSettlement(s);

        NavalVesselRecord rec = new NavalVesselRecord(ship.getUUID(), shipId, civ, civ, settlementId, ship.getX(), ship.getY(), ship.getZ());
        for (int i = 0; i < 3; i++) {
            Villager v = EntityType.VILLAGER.create(level);
            if (v != null) {
                v.moveTo(ship.getX() - 1.0 + i * 0.5, ship.getY() + 0.5, ship.getZ());
                level.addFreshEntity(v);
            }
        }
        data.registerVessel(rec);
        src.sendSuccess(() -> Component.literal("Spawned AI test ship " + shipId + " (" + ship.getUUID() + ")"), false);
        return 1;
    }

    private static int assignNearestMission(CommandSourceStack src, String missionStr) {
        NavalMissionType type;
        try {
            type = NavalMissionType.valueOf(missionStr.toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException bad) {
            src.sendFailure(Component.literal("Unknown mission: " + missionStr));
            return 0;
        }
        ServerLevel level = src.getLevel();
        NavalSimulationSavedData data = NavalSimulationManager.data(level);
        Vec3 pos = src.getPosition();
        for (NavalVesselRecord v : data.vessels().values()) {
            if (Math.hypot(v.logicalX() - pos.x, v.logicalZ() - pos.z) <= 80.0) {
                NavalSettlementRecord home = data.settlements().get(v.homeSettlementId());
                if (home != null) {
                    boolean ok = NavalSimulationManager.startMissionForVessel(
                        level, data, NavalSimulationManager.graph(level), v,
                        level.getEntity(v.shipId()) instanceof Ship s ? s : null,
                        home, type, null, level.getGameTime()
                    );
                    src.sendSuccess(() -> Component.literal("Mission " + type + " assigned=" + ok), false);
                    return ok ? 1 : 0;
                }
            }
        }
        src.sendFailure(Component.literal("No vessel found within 80 blocks."));
        return 0;
    }

    private static int routePreview(CommandSourceStack src) {
        NavalSimulationManager.setDebugEnabled(true);
        return listMissions(src);
    }

    private static int simulateTicks(CommandSourceStack src, int ticks) {
        ServerLevel level = src.getLevel();
        long startTick = level.getGameTime();
        for (int i = 0; i < ticks; i++) {
            NavalSimulationManager.stepSimulation(level, startTick + i, false);
        }
        return showStats(src);
    }

    private static int listProfessions(CommandSourceStack src) {
        NavalSimulationSavedData data = NavalSimulationManager.data(src.getLevel());
        Map<NavalProfession, Integer> counts = new EnumMap<>(NavalProfession.class);
        for (NavalCareerProfile p : data.professions().allProfiles()) {
            counts.merge(p.permanentProfession(), 1, Integer::sum);
        }
        src.sendSuccess(() -> Component.literal("=== Naval Professions (total=" + data.professions().allProfiles().size() + ") ==="), false);
        for (var e : counts.entrySet()) {
            src.sendSuccess(() -> Component.literal(" - " + e.getKey().id() + " (" + e.getKey().displayNamePt() + "): " + e.getValue()), false);
        }
        return counts.size();
    }

    private static int inspectWorkforce(CommandSourceStack src, String settlementId) {
        NavalSimulationSavedData data = NavalSimulationManager.data(src.getLevel());
        NavalSettlementRecord target = settlementId != null && !settlementId.isBlank()
            ? data.settlements().get(settlementId)
            : data.settlements().values().stream().findFirst().orElse(null);
        if (target == null) {
            src.sendFailure(Component.literal("No settlement found for workforce inspection."));
            return 0;
        }
        List<NavalVesselRecord> vessels = new ArrayList<>();
        for (NavalVesselRecord v : data.vessels().values()) {
            if (target.settlementId().equals(v.homeSettlementId()) && !v.operationalStatus().isTerminal()) {
                vessels.add(v);
            }
        }
        int berths = data.docking().berthsForSettlement(target.settlementId()).size();
        Map<NavalProfession, Integer> demand = NavalWorkforcePlanner.computeDesiredDemand(target, vessels, berths);
        List<NavalCareerProfile> staff = data.professions().profilesInSettlement(target.settlementId());
        long embarked = staff.stream().filter(p -> p.currentShipId() != null).count();
        long training = staff.stream().filter(p -> p.activeTraining() != null).count();
        src.sendSuccess(() -> Component.literal(String.format(
            "Workforce [%s | civ=%s pop=%d water=%s] staff=%d embarked=%d training=%d pois=%d demand=%s",
            target.settlementId(), target.civilizationId(), target.population(), target.hasWaterAccess(),
            staff.size(), embarked, training, data.professions().pois().forSettlement(target.settlementId()).size(), demand
        )), false);
        return 1;
    }

    private static int inspectCrew(CommandSourceStack src) {
        NavalSimulationSavedData data = NavalSimulationManager.data(src.getLevel());
        Vec3 pos = src.getPosition();
        NavalVesselRecord nearest = data.vessels().values().stream()
            .min(Comparator.comparingDouble(v -> Math.hypot(v.logicalX() - pos.x, v.logicalZ() - pos.z)))
            .orElse(null);
        if (nearest == null) {
            src.sendFailure(Component.literal("No vessels registered."));
            return 0;
        }
        var req = VesselCrewRequirements.forShipType(nearest.shipTypeId(), nearest.missionType());
        src.sendSuccess(() -> Component.literal(String.format(
            "Crew [%s] min=%d rec=%d maxPax=%d captain=%s crew=%s",
            nearest.shipTypeId(), req.minimumCrew(), req.recommendedCrew(), req.maxPassengers(),
            nearest.captainId(), nearest.crewIds()
        )), false);
        return 1;
    }

    private static int professionStats(CommandSourceStack src) {
        NavalSimulationSavedData data = NavalSimulationManager.data(src.getLevel());
        var profiles = data.professions().allProfiles();
        long embarked = profiles.stream().filter(p -> p.currentShipId() != null).count();
        long inTraining = profiles.stream().filter(p -> p.activeTraining() != null).count();
        long noCaptainShips = data.vessels().values().stream().filter(v -> v.captainId() == null).count();
        long occupiedPois = profiles.stream().map(NavalCareerProfile::associatedPoiId).filter(s -> !s.isBlank()).distinct().count();
        long totalPois = data.professions().pois().all().size();
        src.sendSuccess(() -> Component.literal(String.format(
            "NavalProfessionStats | npcs=%d embarked=%d idle=%d training=%d orders=%d shipsNoCap=%d pois=%d/%d",
            profiles.size(), embarked, profiles.size() - embarked, inTraining,
            data.professions().buildOrders().size(), noCaptainShips, occupiedPois, totalPois
        )), false);
        return 1;
    }

    private static int assignNearestProfession(CommandSourceStack src, String profId, String settlementId) {
        NavalProfession prof = NavalProfession.fromId(profId);
        if (prof == NavalProfession.NONE) {
            src.sendFailure(Component.literal("Unknown naval profession: " + profId));
            return 0;
        }
        ServerLevel level = src.getLevel();
        Mob mob = findNearestEligibleMob(level, src.getPosition());
        if (mob == null) {
            src.sendFailure(Component.literal("No NPC found within 24 blocks."));
            return 0;
        }
        NavalSimulationSavedData data = NavalSimulationManager.data(level);
        NavalSettlementRecord s = data.settlements().values().stream().findFirst().orElse(null);
        String sid = !settlementId.isBlank() ? settlementId : (s != null ? s.settlementId() : "manual");
        String civ = s != null ? s.civilizationId() : "guarani";
        NavalCareerProfile cp = data.professions().getOrCreateProfile(
            mob.getUUID(), mob.getDisplayName().getString(), civ, sid, NavalCrewManager.isNpcAdult(mob)
        );
        cp.setPermanentProfession(prof, level.getGameTime(), "admin_cmd");
        data.setDirty();
        src.sendSuccess(() -> Component.literal("Assigned " + prof.id() + " to " + cp.npcName()), false);
        return 1;
    }

    private static int inspectNearestSkill(CommandSourceStack src) {
        ServerLevel level = src.getLevel();
        Mob mob = findNearestEligibleMob(level, src.getPosition());
        if (mob == null) {
            src.sendFailure(Component.literal("No NPC nearby."));
            return 0;
        }
        NavalCareerProfile cp = NavalSimulationManager.data(level).professions().getProfile(mob.getUUID());
        if (cp == null) {
            src.sendFailure(Component.literal("NPC has no registered naval profile."));
            return 0;
        }
        src.sendSuccess(() -> Component.literal("Skills [" + cp.npcName() + " | " + cp.permanentProfession().id() + "]: " + cp.skills().snapshot()), false);
        return 1;
    }

    private static int inspectNearestQualifications(CommandSourceStack src) {
        ServerLevel level = src.getLevel();
        Mob mob = findNearestEligibleMob(level, src.getPosition());
        if (mob == null) {
            src.sendFailure(Component.literal("No NPC nearby."));
            return 0;
        }
        NavalCareerProfile cp = NavalSimulationManager.data(level).professions().getProfile(mob.getUUID());
        if (cp == null) {
            src.sendFailure(Component.literal("NPC has no registered naval profile."));
            return 0;
        }
        src.sendSuccess(() -> Component.literal("Quals [" + cp.npcName() + "] bond=" + cp.vesselLinkType().displayPt()
            + " vessel=" + cp.bondedVesselId() + " quals=" + cp.qualifications()), false);
        return 1;
    }

    private static int startOrInspectTraining(CommandSourceStack src) {
        ServerLevel level = src.getLevel();
        Mob mob = findNearestEligibleMob(level, src.getPosition());
        if (mob == null) {
            src.sendFailure(Component.literal("No NPC nearby."));
            return 0;
        }
        NavalSimulationSavedData data = NavalSimulationManager.data(level);
        NavalCareerProfile cp = data.professions().getOrCreateProfile(
            mob.getUUID(), mob.getDisplayName().getString(), "nordic", "manual", NavalCrewManager.isNpcAdult(mob)
        );
        if (cp.activeTraining() == null) {
            data.professions().assignSupervisedTraining(
                cp, NavalProfession.SAILOR, NavalQualification.SAIL_OPERATION, null, cp.associatedPoiId(), level.getGameTime()
            );
            data.setDirty();
            src.sendSuccess(() -> Component.literal("Started supervised training for " + cp.npcName()), false);
        } else {
            var tr = cp.activeTraining();
            src.sendSuccess(() -> Component.literal("Training [" + cp.npcName() + "] -> " + tr.targetProfession().id()
                + " (" + tr.progressTicks() + "/" + tr.requiredTicks() + ")"), false);
        }
        return 1;
    }

    private static int promoteNearest(CommandSourceStack src) {
        ServerLevel level = src.getLevel();
        Mob mob = findNearestEligibleMob(level, src.getPosition());
        if (mob == null) {
            src.sendFailure(Component.literal("No NPC nearby."));
            return 0;
        }
        NavalCareerProfile cp = NavalSimulationManager.data(level).professions().getProfile(mob.getUUID());
        if (cp == null) {
            src.sendFailure(Component.literal("NPC has no registered naval profile."));
            return 0;
        }
        boolean ok = NavalWorkforcePlanner.eligibleForCaptainPromotion(cp, cp.civilizationId());
        if (ok) {
            cp.setPermanentProfession(
                "pirate".equals(cp.civilizationId()) ? NavalProfession.PIRATE_CAPTAIN : NavalProfession.MERCHANT_CAPTAIN,
                level.getGameTime(), "promo_cmd"
            );
            NavalSimulationManager.data(level).setDirty();
        }
        src.sendSuccess(() -> Component.literal("Promotion eligible=" + ok + " -> " + cp.permanentProfession().id()), false);
        return ok ? 1 : 0;
    }

    private static Mob findNearestEligibleMob(ServerLevel level, Vec3 pos) {
        AABB box = new AABB(BlockPos.containing(pos)).inflate(24.0);
        return level.getEntitiesOfClass(Mob.class, box).stream()
            .filter(m -> m instanceof Villager || m.getClass().getName().contains("VillagerEntityMCA"))
            .min(Comparator.comparingDouble(m -> m.distanceToSqr(pos.x, pos.y, pos.z)))
            .orElse(null);
    }
}
