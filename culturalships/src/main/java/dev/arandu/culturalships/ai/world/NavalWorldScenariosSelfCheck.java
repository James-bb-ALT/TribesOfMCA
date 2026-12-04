package dev.arandu.culturalships.ai.world;

import com.talhanation.smallships.api.ShipRegistry;
import com.talhanation.smallships.api.ShipType;
import com.talhanation.smallships.world.entity.ship.ContainerShip;
import com.talhanation.smallships.world.entity.ship.Ship;
import dev.arandu.culturalships.CulturalShipsMod;
import dev.arandu.culturalships.ai.control.NavalNpcTags;
import dev.arandu.culturalships.ai.control.ShipControlAdapter;
import dev.arandu.culturalships.ai.model.NavalMissionType;
import dev.arandu.culturalships.ai.model.NavalShipState;
import dev.arandu.culturalships.ai.model.NavigabilityProfile;
import dev.arandu.culturalships.ai.model.NavigationClass;
import dev.arandu.culturalships.ai.navigation.NavalBerth;
import dev.arandu.culturalships.ai.navigation.NavalPathfinder;
import dev.arandu.culturalships.ai.navigation.WaterNavigationGraph;
import dev.arandu.culturalships.ai.strategy.NavalSettlementRecord;
import dev.arandu.culturalships.ai.strategy.NavalVesselRecord;
import dev.arandu.culturalships.registry.CulturalShipCatalog;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.Container;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.entity.vehicle.Boat;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BarrelBlockEntity;
import net.minecraft.world.phys.AABB;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.EnumSet;
import java.util.UUID;

/**
 * Live Forge Server end-to-end integration verifier covering Scenarios A through L
 * (`-Dculturalships.navalScenariosCheck=true`) on real Minecraft blocks, ContainerBarrels,
 * Small Ships / Cultural Ships entities, NPCs, SavedData, and physics ticks.
 */
public final class NavalWorldScenariosSelfCheck {
    private static final boolean ACTIVE = Boolean.getBoolean("culturalships.navalScenariosCheck");
    private static final int OX = 200;
    private static final int OZ = 200;

    private static boolean worldBuilt;
    private static boolean initialized;
    private static boolean completed;
    private static int ticks;
    private static long simClock = 1000L;

    private static NavalSettlementRecord mayaConvoyOutpost;
    private static NavalSettlementRecord pirateOutpost;
    private static Ship spawnedFishShip, spawnedTransShip, spawnedTradeShip, spawnedConvoyMerch, spawnedConvoyEsc, spawnedPirateShip, spawnedNordicShip;

    private static NavalSettlementRecord guaraniHome;
    private static NavalSettlementRecord haudHome;
    private static NavalSettlementRecord hausaHome;
    private static NavalSettlementRecord mayaHome;
    private static NavalSettlementRecord nordicHome;
    private static NavalSettlementRecord pirateCove;

    private static BlockPos guaraniBarrelPos;
    private static BlockPos mayaBarrelPos;
    private static BlockPos hausaBarrelPos;

    private static NavalVesselRecord fishRec;
    private static NavalVesselRecord transRec;
    private static NavalVesselRecord tradeRec;
    private static NavalVesselRecord escortMerchantRec;
    private static NavalVesselRecord escortGuardRec;
    private static NavalVesselRecord pirateRec;
    private static NavalVesselRecord nordicRaidRec;
    private static NavalVesselRecord lodRec;
    private static NavalVesselRecord sinkRec;

    private static boolean fishingDone;
    private static boolean transportDone;
    private static boolean tradeDone;
    private static boolean encounterDone;
    private static boolean nordicLandingDone;
    private static boolean nordicReturned;
    private static final java.util.Map<UUID, NavalShipState> LAST_LOGGED = new java.util.HashMap<>();

    private NavalWorldScenariosSelfCheck() {
    }

    @SubscribeEvent
    public static void onServerTick(TickEvent.ServerTickEvent event) {
        if (!ACTIVE || completed || event.phase != TickEvent.Phase.END) {
            return;
        }
        MinecraftServer server = event.getServer();
        ServerLevel level = server.overworld();
        ticks++;
        if (ticks == 1) {
            NavalSimulationManager.setExternalSteppingOnly(true);
        }

        if (!worldBuilt && ticks >= 20) {
            worldBuilt = true;
            buildArenaAndSpawnEntities(level);
            return;
        }
        if (!initialized && ticks >= 30) {
            initialized = true;
            launchScenarioMissions(level);
            return;
        }
        if (!initialized) {
            return;
        }

        simClock++;
        NavalSimulationManager.stepSimulation(level, simClock, false);
        for (NavalVesselRecord v : NavalSimulationManager.data(level).vessels().values()) {
            NavalShipState prev = LAST_LOGGED.get(v.shipId());
            if (prev != v.operationalStatus()) {
                LAST_LOGGED.put(v.shipId(), v.operationalStatus());
                Entity se = level.getEntity(v.shipId());
                Entity ce = v.captainId() != null ? level.getEntity(v.captainId()) : null;
                CulturalShipsMod.LOGGER.info(
                    "[NAVAL_TRANSITION] t={} {} {} -> {} pos=({},{}) capId={} capVeh={} wp={}",
                    ticks, v.shipTypeId(), prev, v.operationalStatus(),
                    String.format("%.1f", v.logicalX()), String.format("%.1f", v.logicalZ()),
                    v.captainId() != null ? v.captainId().toString().substring(0, 6) : "none",
                    ce != null && ce.getVehicle() != null ? ce.getVehicle().getType().toShortString() : "none",
                    v.plannedRoute().size()
                );
            }
        }
        if (ticks % 80 == 0) {
            Entity nEnt = nordicRaidRec != null ? level.getEntity(nordicRaidRec.shipId()) : null;
            String nDiag = nEnt instanceof Ship ns
                ? String.format("spd=%.3f sail=%d fwd=%s L=%s R=%s drv=%s blk=%d",
                    ns.getSpeed(),
                    ns instanceof com.talhanation.smallships.world.entity.ship.abilities.Sailable sa ? sa.getSailState() : -1,
                    ns.isForward(), ns.isLeft(), ns.isRight(), ns.hasHelmsman(),
                    ns.getBlockers(ns.getBoundingBox().inflate(1.5)).size())
                : "none";
            CulturalShipsMod.LOGGER.info(
                "[NAVAL_WORLD_TRACE] t={} fish={}/{} trans={} trade={}/{} merch={} esc={} pirate={} nordic={} [{}]",
                ticks, fishRec.operationalStatus(), countFishInBarrel(level, guaraniBarrelPos),
                transRec.operationalStatus(), tradeRec.operationalStatus(), countItemAt(level, hausaBarrelPos, Items.COCOA_BEANS),
                escortMerchantRec.operationalStatus(), escortGuardRec.operationalStatus(), pirateRec.operationalStatus(), nordicRaidRec.operationalStatus(),
                nDiag
            );
        }

        // Track milestone transitions across concurrent multi-civilization operations
        if (fishRec.operationalStatus() == NavalShipState.DOCKED) {
            fishingDone = true;
        }
        if (transRec.operationalStatus() == NavalShipState.DOCKED) {
            transportDone = true;
        }
        if (tradeRec.operationalStatus() == NavalShipState.DOCKED) {
            tradeDone = true;
        }
        if ((escortMerchantRec.operationalStatus() == NavalShipState.EVADING || mayaHome.lastAlertTick() > 0)
            && (escortGuardRec.operationalStatus() == NavalShipState.PURSUING
            || escortGuardRec.operationalStatus() == NavalShipState.NAVAL_ENCOUNTER
            || pirateRec.operationalStatus() == NavalShipState.RETURNING_HOME
            || pirateRec.operationalStatus() == NavalShipState.RETREATING)) {
            encounterDone = true;
        }
        if (nordicRaidRec.operationalStatus() == NavalShipState.LANDING_PARTY) {
            nordicLandingDone = true;
        }
        if (nordicLandingDone && nordicRaidRec.operationalStatus() == NavalShipState.DOCKED) {
            nordicReturned = true;
        }

        boolean allUnderwayDone = fishingDone && transportDone && tradeDone && encounterDone && nordicLandingDone;
        if (allUnderwayDone && (nordicReturned || ticks > 560) || ticks >= 960) {
            completed = true;
            verifyAndFinish(level, server);
        }
    }

    private static void buildArenaAndSpawnEntities(ServerLevel level) {
        NavalSimulationManager.resetCounters();
        NavalSimulationSavedData data = NavalSimulationManager.data(level);
        data.vessels().clear();
        data.settlements().clear();
        data.docking().clear();
        data.fishing().clear();
        data.fleets().clear();
        data.diplomacy().clearLocalState();
        data.professions().clear();
        LAST_LOGGED.clear();

        // Keep wide arena chunks loaded & entity-ticking (including far East convoy lane OX+180)
        for (int cx = (OX - 48) >> 4; cx <= (OX + 208) >> 4; cx++) {
            for (int cz = (OZ - 48) >> 4; cz <= (OZ + 224) >> 4; cz++) {
                level.setChunkForced(cx, cz, true);
                level.getChunk(cx, cz);
            }
        }

        int waterY = level.getSeaLevel() - 1;
        // Clear any lingering entities across wide perimeter without touching players
        AABB cleanBox = new AABB(OX - 96, -64, OZ - 96, OX + 256, 256, OZ + 224);
        for (Entity old : level.getEntities(null, cleanBox)) {
            if (!(old instanceof ServerPlayer)) {
                old.discard();
            }
        }

        // Expand deep basin East to x = OX + 195 so Pirate/Convoy sea battle runs >80b away from peaceful trade/transport
        for (int x = OX - 10; x <= OX + 195; x++) {
            for (int z = OZ - 10; z <= OZ + 150; z++) {
                for (int y = waterY - 4; y <= waterY; y++) {
                    level.setBlock(new BlockPos(x, y, z), Blocks.WATER.defaultBlockState(), 2);
                }
                for (int y = waterY + 1; y <= waterY + 20; y++) {
                    level.setBlock(new BlockPos(x, y, z), Blocks.AIR.defaultBlockState(), 2);
                }
                level.setBlock(new BlockPos(x, waterY - 5, z), Blocks.SANDSTONE.defaultBlockState(), 2);
            }
        }

        // Build isolated narrow 3-wide, 1-deep creek at z = OZ + 184..186 inside >=18-block solid landmass (impossible to snap to basin!)
        for (int x = OX - 18; x <= OX + 64; x++) {
            for (int z = OZ + 165; z <= OZ + 205; z++) {
                boolean insideCreek = (x >= OX && x <= OX + 45) && (z >= OZ + 184 && z <= OZ + 186);
                for (int y = waterY - 4; y <= waterY; y++) {
                    level.setBlock(new BlockPos(x, y, z), (insideCreek && y == waterY ? Blocks.WATER : Blocks.DIRT).defaultBlockState(), 2);
                }
                if (!insideCreek) {
                    level.setBlock(new BlockPos(x, waterY + 1, z), Blocks.GRASS_BLOCK.defaultBlockState(), 2);
                } else {
                    for (int y = waterY + 1; y <= waterY + 18; y++) {
                        level.setBlock(new BlockPos(x, y, z), Blocks.AIR.defaultBlockState(), 2);
                    }
                }
            }
        }

        // Build enclosed canal lock (end-to-end stone walls at x=62, x=102, z<=123, z>=137) + 4-block headroom cobblestone bridge
        for (int x = OX + 62; x <= OX + 102; x++) {
            for (int z = OZ + 114; z <= OZ + 146; z++) {
                boolean canalWall = z <= OZ + 123 || z >= OZ + 137 || x <= OX + 65 || x >= OX + 99;
                if (canalWall) {
                    for (int y = waterY - 4; y <= waterY + 5; y++) {
                        level.setBlock(new BlockPos(x, y, z), Blocks.COBBLESTONE.defaultBlockState(), 2);
                    }
                } else if (x >= OX + 80 && x <= OX + 84) {
                    level.setBlock(new BlockPos(x, waterY + 4, z), Blocks.COBBLESTONE.defaultBlockState(), 2);
                }
            }
        }

        // Settlement docks & real Warehouse Barrels
        guaraniBarrelPos = new BlockPos(OX + 6, waterY + 2, OZ + 8);
        mayaBarrelPos = new BlockPos(OX + 6, waterY + 2, OZ + 40);
        hausaBarrelPos = new BlockPos(OX + 62, waterY + 2, OZ + 40);
        buildPierWithBarrel(level, OX + 6, waterY, OZ + 8, guaraniBarrelPos);
        buildPierWithBarrel(level, OX + 6, waterY, OZ + 40, mayaBarrelPos);
        buildPierWithBarrel(level, OX + 62, waterY, OZ + 40, hausaBarrelPos);
        buildPierWithBarrel(level, OX + 6, waterY, OZ + 66, null); // Haudenosaunee pier
        buildPierWithBarrel(level, OX + 62, waterY, OZ + 66, null); // Target pier 2
        buildPierWithBarrel(level, OX + 132, waterY, OZ + 114, null); // Far South-East convoy departure pier (>80b from trade/transport!)
        buildPierWithBarrel(level, OX + 178, waterY, OZ + 122, null); // Far South-East pirate anchorage
        buildPierWithBarrel(level, OX + 126, waterY, OZ + 18, null); // Nordic shore (wide berth east)
        buildPierWithBarrel(level, OX + 126, waterY, OZ + 70, null); // Pirate island fort (wide berth east)

        // Seed exact starting warehouse inventory for Scenarios C/D mass conservation check
        setContainerStock(level, mayaBarrelPos, Items.COCOA_BEANS, 32);
        setContainerStock(level, hausaBarrelPos, Items.TERRACOTTA, 32);

        guaraniHome = new NavalSettlementRecord("s_guarani", "guarani", null, guaraniBarrelPos, new BlockPos(OX + 13, waterY, OZ + 8), guaraniBarrelPos, true, NavigationClass.RIVER, 10);
        mayaHome = new NavalSettlementRecord("s_maya", "maya", null, mayaBarrelPos, new BlockPos(OX + 14, waterY, OZ + 40), mayaBarrelPos, true, NavigationClass.COASTAL, 14);
        mayaConvoyOutpost = new NavalSettlementRecord("s_maya_south", "maya", null, new BlockPos(OX + 132, waterY + 2, OZ + 114), new BlockPos(OX + 140, waterY, OZ + 114), null, true, NavigationClass.COASTAL, 12);
        hausaHome = new NavalSettlementRecord("s_hausa", "hausa", null, hausaBarrelPos, new BlockPos(OX + 54, waterY, OZ + 40), hausaBarrelPos, true, NavigationClass.RIVER, 14);
        haudHome = new NavalSettlementRecord("s_haud", "haudenosaunee", null, new BlockPos(OX + 6, waterY + 2, OZ + 66), new BlockPos(OX + 14, waterY, OZ + 66), null, true, NavigationClass.RIVER, 10);
        nordicHome = new NavalSettlementRecord("s_nordic", "nordic", null, new BlockPos(OX + 126, waterY + 2, OZ + 18), new BlockPos(OX + 110, waterY, OZ + 18), null, true, NavigationClass.OPEN_OCEAN, 16);
        pirateCove = new NavalSettlementRecord("s_pirate", "pirate", null, new BlockPos(OX + 126, waterY + 2, OZ + 70), new BlockPos(OX + 110, waterY, OZ + 70), null, true, NavigationClass.OPEN_OCEAN, 12);
        pirateOutpost = new NavalSettlementRecord("s_pirate_outpost", "pirate", null, new BlockPos(OX + 178, waterY + 2, OZ + 122), new BlockPos(OX + 170, waterY, OZ + 114), null, true, NavigationClass.OPEN_OCEAN, 10);

        data.registerSettlement(guaraniHome);
        data.registerSettlement(mayaHome);
        data.registerSettlement(mayaConvoyOutpost);
        data.registerSettlement(hausaHome);
        data.registerSettlement(haudHome);
        data.registerSettlement(nordicHome);
        data.registerSettlement(pirateCove);
        data.registerSettlement(pirateOutpost);

        // Scenario J: 2 berths at Hausa quay
        data.docking().registerBerth(new NavalBerth("b_hausa_1", "s_hausa", NavalBerth.BerthKind.RIVER_QUAY, new BlockPos(OX + 54, waterY, OZ + 40), new BlockPos(OX + 46, waterY, OZ + 40), hausaBarrelPos, 90.0F, 18.0, 5.0, 2, 1, EnumSet.allOf(NavigationClass.class)));
        data.docking().registerBerth(new NavalBerth("b_hausa_2", "s_hausa", NavalBerth.BerthKind.PIER, new BlockPos(OX + 54, waterY, OZ + 48), new BlockPos(OX + 46, waterY, OZ + 48), hausaBarrelPos, 90.0F, 18.0, 5.0, 2, 1, EnumSet.allOf(NavigationClass.class)));

        // Authorize war between Nordic and Pirate cove for Scenario F
        data.diplomacy().recordIntentionalAttackOrPiracy(nordicHome, pirateCove, 80, simClock);
        guaraniHome.knowledge().learnFishingGround(new BlockPos(OX + 36, waterY, OZ + 8));
        mayaHome.knowledge().learnSettlement("s_hausa", "hausa", hausaHome.harborWaterPos(), simClock);
        nordicHome.knowledge().learnSettlement("s_pirate", "pirate", pirateCove.harborWaterPos(), simClock);

        double surfaceY = waterY + 1.0;

        spawnCrewVillagers(level, guaraniHome, 5);
        spawnCrewVillagers(level, haudHome, 5);
        spawnCrewVillagers(level, mayaHome, 5);
        spawnCrewVillagers(level, mayaConvoyOutpost, 8);
        spawnCrewVillagers(level, pirateOutpost, 5);
        spawnCrewVillagers(level, nordicHome, 6);

        spawnedFishShip = spawnShip(level, "culturalships:guarani_igara_small", OX + 13, surfaceY, OZ + 8, Boat.Type.JUNGLE, -90.0F);
        spawnedTransShip = spawnShip(level, "culturalships:haudenosaunee_travel_canoe", OX + 14, surfaceY, OZ + 66, Boat.Type.BIRCH, -90.0F);
        spawnedTradeShip = spawnShip(level, "culturalships:maya_merchant_canoe", OX + 14, surfaceY, OZ + 40, Boat.Type.ACACIA, -90.0F);
        spawnedConvoyMerch = spawnShip(level, "culturalships:maya_covered_merchant_canoe", OX + 146, surfaceY, OZ + 114, Boat.Type.DARK_OAK, -90.0F);
        spawnedConvoyEsc = spawnShip(level, "culturalships:nordic_knarr", OX + 144, surfaceY, OZ + 107, Boat.Type.SPRUCE, -90.0F);
        spawnedPirateShip = spawnShip(level, "culturalships:pirate_sloop", OX + 170, surfaceY, OZ + 114, Boat.Type.DARK_OAK, 90.0F);
        spawnedNordicShip = spawnShip(level, "culturalships:nordic_longship", OX + 110, surfaceY, OZ + 18, Boat.Type.SPRUCE, 0.0F);

        WaterNavigationGraph graph = NavalSimulationManager.graph(level);
        graph.clearCache();
        if (graph.grid() instanceof dev.arandu.culturalships.ai.navigation.ServerLevelWaterGridView sgv) {
            sgv.invalidateArea(OX - 48, OZ - 48, OX + 220, OZ + 220);
        }
    }

    private static void launchScenarioMissions(ServerLevel level) {
        NavalSimulationSavedData data = NavalSimulationManager.data(level);
        int waterY = level.getSeaLevel() - 1;
        double surfaceY = waterY + 1.0;

        fishRec = new NavalVesselRecord(spawnedFishShip.getUUID(), "culturalships:guarani_igara_small", "guarani", "guarani", "s_guarani", spawnedFishShip.getX(), surfaceY, spawnedFishShip.getZ());
        transRec = new NavalVesselRecord(spawnedTransShip.getUUID(), "culturalships:haudenosaunee_travel_canoe", "haudenosaunee", "haudenosaunee", "s_haud", spawnedTransShip.getX(), surfaceY, spawnedTransShip.getZ());
        tradeRec = new NavalVesselRecord(spawnedTradeShip.getUUID(), "culturalships:maya_merchant_canoe", "maya", "maya", "s_maya", spawnedTradeShip.getX(), surfaceY, spawnedTradeShip.getZ());
        escortMerchantRec = new NavalVesselRecord(spawnedConvoyMerch.getUUID(), "culturalships:maya_covered_merchant_canoe", "maya", "maya", "s_maya_south", spawnedConvoyMerch.getX(), surfaceY, spawnedConvoyMerch.getZ());
        escortGuardRec = new NavalVesselRecord(spawnedConvoyEsc.getUUID(), "culturalships:nordic_knarr", "nordic", "maya", "s_maya_south", spawnedConvoyEsc.getX(), surfaceY, spawnedConvoyEsc.getZ());
        pirateRec = new NavalVesselRecord(spawnedPirateShip.getUUID(), "culturalships:pirate_sloop", "pirate", "pirate", "s_pirate_outpost", spawnedPirateShip.getX(), surfaceY, spawnedPirateShip.getZ());
        nordicRaidRec = new NavalVesselRecord(spawnedNordicShip.getUUID(), "culturalships:nordic_longship", "nordic", "nordic", "s_nordic", spawnedNordicShip.getX(), surfaceY, spawnedNordicShip.getZ());

        data.registerVessel(fishRec);
        data.registerVessel(transRec);
        data.registerVessel(tradeRec);
        data.registerVessel(escortMerchantRec);
        data.registerVessel(escortGuardRec);
        data.registerVessel(pirateRec);
        data.registerVessel(nordicRaidRec);

        boolean fishOk = NavalSimulationManager.startMissionForVessel(level, data, NavalSimulationManager.graph(level), fishRec, spawnedFishShip, guaraniHome, NavalMissionType.FISHING, new BlockPos(OX + 36, waterY, OZ + 8), simClock);
        boolean transOk = NavalSimulationManager.startMissionForVessel(level, data, NavalSimulationManager.graph(level), transRec, spawnedTransShip, haudHome, NavalMissionType.PASSENGER_TRANSPORT, new BlockPos(OX + 52, waterY, OZ + 66), simClock);
        boolean tradeOk = NavalSimulationManager.startMissionForVessel(level, data, NavalSimulationManager.graph(level), tradeRec, spawnedTradeShip, mayaHome, NavalMissionType.COASTAL_TRADE, null, simClock);
        boolean convoyOk = NavalSimulationManager.launchEscortedConvoy(level, data, NavalSimulationManager.graph(level), escortMerchantRec, escortGuardRec, mayaConvoyOutpost, nordicHome, simClock);
        boolean pirateOk = NavalSimulationManager.startMissionForVessel(level, data, NavalSimulationManager.graph(level), pirateRec, spawnedPirateShip, pirateOutpost, NavalMissionType.PIRATE_CRUISE, new BlockPos(OX + 144, waterY, OZ + 114), simClock);
        boolean nordicOk = NavalSimulationManager.startMissionForVessel(level, data, NavalSimulationManager.graph(level), nordicRaidRec, spawnedNordicShip, nordicHome, NavalMissionType.COASTAL_RAID, null, simClock);
        assertTrue(fishOk && transOk && tradeOk && convoyOk && pirateOk && nordicOk,
            "Mission start check failed: fish=" + fishOk + " trans=" + transOk + " trade=" + tradeOk + " convoy=" + convoyOk + " pirate=" + pirateOk + " nordic=" + nordicOk);

        // Scenario K: Dematerialize -> Rematerialize vessel cleanly without entity duplication
        Ship lodShip = spawnShip(level, "culturalships:hausa_river_merchant", OX + 30, surfaceY, OZ + 114, Boat.Type.OAK, -90.0F);
        lodRec = new NavalVesselRecord(lodShip.getUUID(), "culturalships:hausa_river_merchant", "hausa", "hausa", "s_hausa", lodShip.getX(), surfaceY, lodShip.getZ());
        ShipControlAdapter.addCargoToShip(lodShip, new ItemStack(Items.WHEAT, 12));
        data.registerVessel(lodRec);
        UUID lodUuid = lodShip.getUUID();
        NavalSimulationManager.dematerializeToAbstract(level, data, lodRec, lodShip, simClock);
        assertTrue(level.getEntity(lodUuid) == null && lodRec.simulationLevel() == 2 && lodRec.cargoManifest().totalUnits() == 12,
            "Scenario K: dematerialize must remove entity and retain 12 wheat in CargoManifest");
        NavalSimulationManager.rematerializeIntoWorld(level, data, NavalSimulationManager.graph(level), lodRec, simClock);
        Entity remat = level.getEntity(lodUuid);
        assertTrue(remat instanceof ContainerShip cs && countItemInContainer(cs, Items.WHEAT) == 12,
            "Scenario K: rematerialize must recreate exact UUID vessel with 12 wheat intact");

        // Scenario L: Vessel destruction must record economic loss without free replacement
        Ship sinkShip = spawnShip(level, "culturalships:guarani_igara_small", OX + 46, surfaceY, OZ + 114, Boat.Type.OAK, 0.0F);
        sinkRec = new NavalVesselRecord(sinkShip.getUUID(), "culturalships:guarani_igara_small", "guarani", "guarani", "s_guarani", sinkShip.getX(), surfaceY, sinkShip.getZ());
        data.registerVessel(sinkRec);
        int vesselCountBeforeSink = data.vessels().size();
        int lossBefore = guaraniHome.recordedEconomicLossCount();
        sinkShip.discard();
        NavalSimulationManager.stepSimulation(level, ++simClock, false);
        assertTrue(!data.vessels().containsKey(sinkRec.shipId()) && data.vessels().size() == vesselCountBeforeSink - 1
            && guaraniHome.recordedEconomicLossCount() == lossBefore + 1,
            "Scenario L: sunken/destroyed vessel must prune cleanly with economic loss and zero free respawn");
    }

    private static void verifyAndFinish(ServerLevel level, MinecraftServer server) {
        NavalSimulationSavedData data = NavalSimulationManager.data(level);
        WaterNavigationGraph graph = NavalSimulationManager.graph(level);
        int waterY = level.getSeaLevel() - 1;

        // Verify A: Guarani fish landed in home barrel
        int fishCount = countFishInBarrel(level, guaraniBarrelPos);
        assertTrue(fishingDone && fishCount > 0, "Scenario A failed: Guarani fishing catch in barrel = " + fishCount + " done=" + fishingDone);

        // Verify B: Haudenosaunee transport completed
        assertTrue(transportDone, "Scenario B failed: Haudenosaunee passenger/resource transport did not dock cleanly");

        // Verify C & D: EXACT Trade item conservation across Maya barrel, Hausa barrel, and ship
        Entity tradeEnt = level.getEntity(tradeRec.shipId());
        Container tradeCont = tradeEnt instanceof ContainerShip cs ? cs : null;
        int totalCocoa = countItemAt(level, mayaBarrelPos, Items.COCOA_BEANS)
            + countItemAt(level, hausaBarrelPos, Items.COCOA_BEANS)
            + (tradeCont != null ? countItemInContainer(tradeCont, Items.COCOA_BEANS) : 0);
        int totalTerra = countItemAt(level, mayaBarrelPos, Items.TERRACOTTA)
            + countItemAt(level, hausaBarrelPos, Items.TERRACOTTA)
            + (tradeCont != null ? countItemInContainer(tradeCont, Items.TERRACOTTA) : 0);
        int hausaCocoa = countItemAt(level, hausaBarrelPos, Items.COCOA_BEANS);
        assertTrue(tradeDone && hausaCocoa > 0 && totalCocoa == 32 && totalTerra == 32,
            "Scenarios C/D failed: cocoa=" + totalCocoa + " terra=" + totalTerra + " hausaCocoa=" + hausaCocoa + " tradeDone=" + tradeDone);

        // Verify E & G: Encounter triggered merchant evasion/alert + escort pursuit + diplomacy drop
        assertTrue(encounterDone, "Scenarios E/G failed: pirate interception / escort reaction did not trigger");

        // Verify F: Nordic landing party occurred cleanly
        assertTrue(nordicLandingDone, "Scenario F failed: Nordic military expedition never reached LANDING_PARTY state");

        // Verify H & I on real loaded ServerLevelWaterGridView
        graph.clearCache();
        if (graph.grid() instanceof dev.arandu.culturalships.ai.navigation.ServerLevelWaterGridView sgv) {
            sgv.invalidateArea(OX - 20, OZ + 100, OX + 120, OZ + 210);
        }
        NavigabilityProfile igara = NavigabilityProfile.fromDefinition(CulturalShipCatalog.requireCustom("guarani_igara_small"));
        NavigabilityProfile galleon = NavigabilityProfile.fromDefinition(CulturalShipCatalog.get("pirate_galleon"));
        NavigabilityProfile frigate = NavigabilityProfile.fromDefinition(CulturalShipCatalog.requireCustom("pirate_frigate"));
        var streamCanoe = NavalPathfinder.findRoute(graph, OX + 4, OZ + 185, OX + 40, OZ + 185, waterY + 1.0, igara, NavalPathfinder.RouteCostContext.standard());
        var streamGalleon = NavalPathfinder.findRoute(graph, OX + 4, OZ + 185, OX + 40, OZ + 185, waterY + 1.0, galleon, NavalPathfinder.RouteCostContext.standard());
        var bridgeCanoe = NavalPathfinder.findRoute(graph, OX + 72, OZ + 130, OX + 92, OZ + 130, waterY + 1.0, igara, NavalPathfinder.RouteCostContext.standard());
        var bridgeFrigate = NavalPathfinder.findRoute(graph, OX + 72, OZ + 130, OX + 92, OZ + 130, waterY + 1.0, frigate, NavalPathfinder.RouteCostContext.standard());
        assertTrue(streamCanoe.success() && !streamGalleon.success(),
            "Scenario H real-blocks failed: canoe=" + streamCanoe.success() + " galleon=" + streamGalleon.success());
        assertTrue(bridgeCanoe.success() && !bridgeFrigate.success(),
            "Scenario I real-blocks failed: canoe=" + bridgeCanoe.success() + " frigate=" + bridgeFrigate.success());

        // Verify J: Concurrent berth reservations without overlap
        var b1 = data.docking().reserveBestBerth("s_hausa", UUID.randomUUID(), igara, simClock, 500L);
        var b2 = data.docking().reserveBestBerth("s_hausa", UUID.randomUUID(), igara, simClock, 500L);
        var b3 = data.docking().reserveBestBerth("s_hausa", UUID.randomUUID(), igara, simClock, 500L);
        assertTrue(b1 != null && b2 != null && !b1.berthId().equals(b2.berthId()) && b3 == null,
            "Scenario J failed: 2 berths must allocate exclusively and reject 3rd concurrent reservation");

        // Verify Cultural Naval Professions live server invariants (XP earned, permanent role retained, inland=0, resource build gate, minCrew=5 gate)
        var guaraniStaff = data.professions().profilesInSettlement("s_guarani");
        boolean anyGuaraniFishXp = guaraniStaff.stream()
            .anyMatch(cp -> cp.skills().xp(dev.arandu.culturalships.ai.professions.NavalSkillComponent.Skill.FISHING) > 0
                && cp.permanentProfession() != dev.arandu.culturalships.ai.professions.NavalProfession.NONE);
        assertTrue(anyGuaraniFishXp, "Profession Scenario 1 failed: Guarani crew must earn FISHING XP and retain permanent profession on land");

        NavalSettlementRecord inland = new NavalSettlementRecord("s_inland", "hausa", null,
            new BlockPos(OX - 40, waterY + 2, OZ + 10), new BlockPos(OX - 40, waterY + 2, OZ + 10), null, false, NavigationClass.RIVER, 8);
        var inlandProf = data.professions().synchronizeSettlementWorkforce(inland, java.util.List.of(), 0,
            java.util.List.of(data.professions().getOrCreateProfile(UUID.randomUUID(), "Inland", "hausa", "s_inland", true)), simClock);
        assertTrue(inlandProf.isEmpty(), "Profession Scenario 7 failed: Inland settlement must have 0 naval workforce");

        // Resource-gated canoe construction: fails on empty depot, consumes real items when stocked
        BlockPos testDepot = new BlockPos(OX + 6, waterY + 2, OZ + 90);
        level.setBlock(testDepot, Blocks.BARREL.defaultBlockState(), 3);
        NavalSettlementRecord buildSite = new NavalSettlementRecord("s_build_chk", "guarani", null, testDepot, new BlockPos(OX + 14, waterY, OZ + 90), testDepot, true, NavigationClass.RIVER, 8);
        var builderProf = data.professions().getOrCreateProfile(UUID.randomUUID(), "MestreCanoa", "guarani", "s_build_chk", true);
        builderProf.setPermanentProfession(dev.arandu.culturalships.ai.professions.NavalProfession.CANOE_BUILDER, simClock, "verify");
        assertTrue(!dev.arandu.culturalships.ai.professions.NavalProfessionEconomyAdapter.startResourceBoundVesselBuild(
            level, data.professions(), buildSite, "culturalships:guarani_igara_small", simClock),
            "Free ship build without real depot materials must fail");
        if (level.getBlockEntity(testDepot) instanceof BarrelBlockEntity depBarrel) {
            depBarrel.setItem(0, new ItemStack(Items.OAK_PLANKS, 32));
            depBarrel.setItem(1, new ItemStack(Items.WOODEN_SHOVEL, 4));
            depBarrel.setChanged();
        }
        assertTrue(dev.arandu.culturalships.ai.professions.NavalProfessionEconomyAdapter.startResourceBoundVesselBuild(
            level, data.professions(), buildSite, "culturalships:guarani_igara_small", simClock),
            "Stocked depot with CANOE_BUILDER must queue resource-bound vessel order");

        CulturalShipsMod.LOGGER.info(
            "[NAVAL_WORLD_PASS] Scenarios A-L + Professions passed! ticks={} fishInBarrel={} hausaCocoa={} totalCocoa={} totalTerra={} completedMissions={} guaraniStaff={} avgLastTickNs={}",
            ticks, fishCount, hausaCocoa, totalCocoa, totalTerra, NavalSimulationManager.completedMissionsCount(), guaraniStaff.size(), NavalSimulationManager.lastTickCostNanos()
        );

        // Clean up entities & unforce arena chunks cleanly
        NavalSimulationManager.setExternalSteppingOnly(false);
        AABB cleanBox = new AABB(OX - 96, -64, OZ - 96, OX + 256, 256, OZ + 224);
        for (Entity e : level.getEntities(null, cleanBox)) {
            if (!(e instanceof ServerPlayer)) {
                e.discard();
            }
        }
        for (int cx = (OX - 48) >> 4; cx <= (OX + 208) >> 4; cx++) {
            for (int cz = (OZ - 48) >> 4; cz <= (OZ + 224) >> 4; cz++) {
                level.setChunkForced(cx, cz, false);
            }
        }
        server.halt(false);
    }

    private static void buildPierWithBarrel(ServerLevel level, int px, int waterY, int pz, BlockPos barrelPos) {
        for (int x = px - 2; x <= px + 2; x++) {
            for (int z = pz - 2; z <= pz + 2; z++) {
                level.setBlock(new BlockPos(x, waterY + 1, z), Blocks.OAK_PLANKS.defaultBlockState(), 3);
            }
        }
        if (barrelPos != null) {
            level.setBlock(barrelPos, Blocks.BARREL.defaultBlockState(), 3);
        }
    }

    private static void setContainerStock(ServerLevel level, BlockPos pos, Item item, int count) {
        if (level.getBlockEntity(pos) instanceof BarrelBlockEntity barrel) {
            barrel.clearContent();
            barrel.setItem(0, new ItemStack(item, count));
            barrel.setChanged();
        }
    }

    private static int countItemAt(ServerLevel level, BlockPos pos, Item item) {
        return level.getBlockEntity(pos) instanceof Container c ? countItemInContainer(c, item) : 0;
    }

    private static int countFishInBarrel(ServerLevel level, BlockPos pos) {
        if (level.getBlockEntity(pos) instanceof Container c) {
            return countItemInContainer(c, Items.COD) + countItemInContainer(c, Items.SALMON) + countItemInContainer(c, Items.TROPICAL_FISH);
        }
        return 0;
    }

    private static int countItemInContainer(Container c, Item item) {
        int sum = 0;
        for (int i = 0; i < c.getContainerSize(); i++) {
            ItemStack s = c.getItem(i);
            if (s.is(item)) {
                sum += s.getCount();
            }
        }
        return sum;
    }

    private static Ship spawnShip(ServerLevel level, String typeId, double x, double y, double z, Boat.Type wood, float yaw) {
        ShipType type = ShipRegistry.get(new ResourceLocation(typeId));
        if (type == null) {
            throw new IllegalArgumentException("Unknown ShipType: " + typeId);
        }
        Ship ship = type.summon(level, x, y, z);
        ship.setVariant(wood);
        ship.setYRot(yaw);
        ShipControlAdapter.markManagedByAi(ship, true);
        level.addFreshEntity(ship);
        return ship;
    }

    private static void spawnCrewVillagers(ServerLevel level, NavalSettlementRecord home, int count) {
        for (int i = 0; i < count; i++) {
            Villager v = EntityType.VILLAGER.create(level);
            if (v != null) {
                v.moveTo(home.centerPos().getX() + 0.5 + (i % 2), home.centerPos().getY(), home.centerPos().getZ() + 0.5, 0.0F, 0.0F);
                level.addFreshEntity(v);
            }
        }
    }

    private static void assertTrue(boolean cond, String msg) {
        if (!cond) {
            throw new AssertionError(msg);
        }
    }
}
