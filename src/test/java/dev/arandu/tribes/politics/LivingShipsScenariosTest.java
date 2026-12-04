package dev.arandu.tribes.politics;

import dev.arandu.tribes.adventures.*;
import dev.arandu.tribes.adventures.AdventureEnums.*;
import dev.arandu.tribes.naval.*;
import dev.arandu.tribes.naval.ShipReputationAdapter.ReputationEvent;
import dev.arandu.tribes.naval.ShipboardCommunity.*;
import dev.arandu.tribes.naval.ShipboardModuleRegistry.*;
import dev.arandu.tribes.naval.ShipboardPoiManager.*;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

import java.util.*;

/**
 * Automated verification of Living Ships, Mobile Settlements & Emergent Adventures
 * covering Scenarios A through P, optional Small Ships fallbacks, persistence & multiplayer isolation.
 */
public final class LivingShipsScenariosTest {
    private static void assertTrue(boolean cond, String msg) {
        if (!cond) throw new AssertionError(msg);
    }

    public static void main(String[] args) {
        try {
            // Configure deterministic full-capability environment first
            NavalCapabilityRegistry.setEnvironmentOverride(new NavalCapabilityRegistry.EnvironmentOverride(
                true, true, true, true, true, true, true
            ));
            LivingShipsConfig.setRuntimeOverride(LivingShipsConfig.Snapshot.defaults());
            TribesNavalBridge.registerRuntimeProvider(new StubFullProvider());

            testScenarioAGuaraniFishingAndDepartureTolerance();
            testScenariosBCNordicExplorationAndContextualDecision();
            testScenarioDMayaHausaHaudenosaunee();
            testScenariosEFPirateStandingAndRequests();
            testScenarioGCaptaincyAndControlModes();
            testScenarioHDeckNavigationAndModules();
            testScenarioIArmedVariantsAndHullCaps();
            testScenarioJPiratePortArtillerySafety();
            testScenarioKWreckContinuity();
            testScenariosLMNOptionalSmallShipsAndPartialFallback();
            testScenarioOPersistenceIdempotency();
            testScenarioPMultiplayerIsolation();

            System.out.println("PASS LivingShipsScenariosTest: Scenarios A-P, Optional SmallShips SPI, Modules, Artillery & Persistence verified.");
        } finally {
            TribesNavalBridge.registerRuntimeProvider(null);
            NavalCapabilityRegistry.setEnvironmentOverride(null);
            LivingShipsConfig.setRuntimeOverride(null);
        }
    }

    private static void testScenarioAGuaraniFishingAndDepartureTolerance() {
        AdventureManager mgr = new AdventureManager();
        UUID shipId = UUID.randomUUID();
        UUID missionId = UUID.randomUUID();
        TribesNavalBridge.MissionSnapshot snap = new TribesNavalBridge.MissionSnapshot(
            missionId, shipId, "culturalships:guarani_igara_medium", "guarani", "aldeia_rio", "",
            "fishing", "BOARDING", UUID.randomUUID(), new BlockPos(10, 63, 10), new BlockPos(40, 63, 40),
            10, 63, 10, 2, 2, 4.6, false, false, 0, 0, 100L
        );
        AdventureRecord adv = mgr.registerAdventure(EmergentQuestProvider.fromNavalMission(snap, 100L));
        assertTrue(adv.category == AdventureCategory.GUARANI_FISHING, "Guarani fishing category expected");

        // Multi-NPC conversation + cooldown enforcement
        SettlementConversationDirector dir = mgr.conversations();
        UUID npc1 = UUID.randomUUID(), npc2 = UUID.randomUUID(), pBoard = UUID.randomUUID(), pLate = UUID.randomUUID();
        var ex1 = dir.generateExpeditionExchange(adv, "Tupa", npc1, "Iara", npc2, pBoard, 0, "alegre", false, 120L);
        assertTrue(ex1 != null && ex1.invitesPlayerApplication() && !ex1.lines().isEmpty(), "Conversation should invite player");
        var exSpam = dir.generateExpeditionExchange(adv, "Tupa", npc1, "Iara", npc2, pBoard, 0, "alegre", false, 150L);
        assertTrue(exSpam == null, "Cooldown must prevent ambient banter spam");

        // Alert suppression
        dir.resetCooldowns();
        assertTrue(dir.generateExpeditionExchange(adv, "Tupa", npc1, "Iara", npc2, pBoard, 0, "alegre", true, 160L) == null,
            "Village under alert must suppress casual expedition banter");

        // Apply & board player 1; player 2 only applies & stays ashore
        var a1 = mgr.applyPlayer(adv.adventureId, pBoard, PlayerAdventureRole.ANGLER_MATE, 0, false, 200L);
        var a2 = mgr.applyPlayer(adv.adventureId, pLate, PlayerAdventureRole.PASSENGER, 0, false, 200L);
        assertTrue(a1.success() && a2.success(), "Both players should be approved before departure");

        var b1 = mgr.boardPlayer(adv.adventureId, pBoard, 210L, null, null);
        assertTrue(b1.success() && b1.state() == PlayerParticipationState.BOARDED, "Player 1 should board");

        // Ship departs on time WITHOUT waiting for pLate (non-blocking tolerance)
        adv.missionState = AdventureMissionState.UNDERWAY;
        MissionParticipationService.onMissionDepartedWithoutPlayerTolerance(adv, 300L);
        assertTrue(adv.participants.get(pBoard).state == PlayerParticipationState.ACTIVE_IN_MISSION, "Boarded player is active");
        assertTrue(adv.participants.get(pLate).state == PlayerParticipationState.LEFT_EARLY, "Tardy player misses departure cleanly");

        // Contribution + completion reward
        adv.participants.get(pBoard).contributedUnits = 6;
        adv.missionState = AdventureMissionState.COMPLETED;
        MissionParticipationService.onMissionCompleted(adv, 800L);
        var rewards = MissionParticipationService.buildRewardSpecs(adv, adv.participants.get(pBoard));
        assertTrue(!rewards.isEmpty() && "minecraft:cod".equals(rewards.get(0).itemId()) && rewards.get(0).count() >= 4,
            "Guarani fishing must pay genuine cod share");
    }

    private static void testScenariosBCNordicExplorationAndContextualDecision() {
        AdventureManager mgr = new AdventureManager();
        UUID shipId = UUID.randomUUID();
        TribesNavalBridge.MissionSnapshot expl = new TribesNavalBridge.MissionSnapshot(
            UUID.randomUUID(), shipId, "culturalships:nordic_longship", "nordic", "fjord_home", "",
            "exploration", "EXPLORING", UUID.randomUUID(), new BlockPos(0, 63, 0), new BlockPos(240, 63, 240),
            120, 63, 120, 6, 4, 22.0, true, false, 0, 0, 500L
        );
        AdventureRecord adv = mgr.registerAdventure(EmergentQuestProvider.fromNavalMission(expl, 500L));
        // Honest fog-of-war: must not reveal undiscovered village before exploration finishes
        assertTrue(!adv.plannedDestinationLabel.contains("maya"), "Undiscovered target must not spoil fog-of-war");

        // Explorer completes peaceful discovery -> follow-up contact/trade
        CommunityLedger ledger = new CommunityLedger();
        TribesNavalBridge.DiscoverySnapshot discPeace = new TribesNavalBridge.DiscoverySnapshot(
            "fjord_home", "nordic", shipId, UUID.randomUUID(), "15:15", "maya_bay", "maya",
            new BlockPos(240, 63, 240), "ESTABLISH_CONTACT_TRADE", 1200L
        );
        mgr.recordDiscoveryFact(discPeace, ledger, 1200L);
        assertTrue(adv.missionState == AdventureMissionState.RETURNING_WITH_INFORMATION, "Explorer enters RETURNING_WITH_INFORMATION");
        assertTrue(mgr.discoveryLog().size() == 1 && mgr.adventures().size() == 2, "Peaceful contact follow-up adventure generated");

        // Rival settlement discovery -> RAID follow-up branch
        TribesNavalBridge.DiscoverySnapshot discHostile = new TribesNavalBridge.DiscoverySnapshot(
            "fjord_home", "nordic", UUID.randomUUID(), UUID.randomUUID(), "-12:8", "rival_cove", "pirates",
            new BlockPos(-192, 63, 128), "COASTAL_RAID_SCENARIO", 1400L
        );
        mgr.recordDiscoveryFact(discHostile, ledger, 1400L);
        boolean foundRaid = mgr.adventures().values().stream()
            .anyMatch(a -> a.category == AdventureCategory.NORDIC_RAID_OR_DIPLOMACY && a.targetSettlementId.equals("rival_cove"));
        assertTrue(foundRaid, "Hostile discovery must branch to contextual raid scenario");
    }

    private static void testScenarioDMayaHausaHaudenosaunee() {
        for (String[] spec : new String[][]{
            {"maya", "coastal_trade", AdventureCategory.MAYA_COASTAL_VOYAGE.name()},
            {"hausa", "river_trade", AdventureCategory.HAUSA_RIVER_TRADE.name()},
            {"haudenosaunee", "river_transport", AdventureCategory.HAUDENOSAUNEE_RIVER_SCOUT.name()}
        }) {
            var snap = new TribesNavalBridge.MissionSnapshot(
                UUID.randomUUID(), UUID.randomUUID(), "culturalships:test", spec[0], "home", "dest",
                spec[1], "BOARDING", UUID.randomUUID(), BlockPos.ZERO, new BlockPos(50, 63, 0),
                0, 63, 0, 3, 2, 10.0, !"haudenosaunee".equals(spec[0]), false, 0, 0, 10L
            );
            AdventureRecord r = EmergentQuestProvider.fromNavalMission(snap, 10L);
            assertTrue(r.category.name().equals(spec[2]), "Category mismatch for " + spec[0]);
            var ex = new SettlementConversationDirector().generateExpeditionExchange(
                r, "N1", UUID.randomUUID(), "N2", UUID.randomUUID(), UUID.randomUUID(), 5, "calmo", false, 20L
            );
            assertTrue(ex != null && ex.invitesPlayerApplication(), "Expected welcoming dialogue for " + spec[0]);
        }
    }

    private static void testScenariosEFPirateStandingAndRequests() {
        UUID shipId = UUID.randomUUID();
        ShipboardCommunity pirate = new ShipboardCommunity(
            UUID.randomUUID(), shipId, "culturalships:pirate_galleon", "Black Fin", "pirates", "port_tortuga",
            new BlockPos(100, 63, 100), 100L
        );
        pirate.npcCaptainId = UUID.randomUUID();
        UUID player = UUID.randomUUID();

        // Starts SUSPICIOUS! Cannot instantly jump to captain!
        PlayerStanding st = pirate.getOrCreateStanding(player, 100L);
        assertTrue(st.rank == StandingRank.SUSPICIOUS, "Pirates must start SUSPICIOUS toward strangers");
        var earlyCap = CrewLeadershipManager.claimCaptaincy(pirate, player, null, 110L, false);
        assertTrue(!earlyCap.success(), "Stranger cannot skip straight to Pirate Captain");

        // Requests & earned progression
        CrewMembershipService.ensureSupplyRequest(pirate, "minecraft:bread", 8, "provisoes", 120L);
        CommunityLedger ledger = new CommunityLedger();
        ShipReputationAdapter.applyReputationEvent(pirate, player, ReputationEvent.GOOD_CONVERSATION, ledger, 130L);
        for (int i = 0; i < 4; i++) {
            ShipReputationAdapter.applyReputationEvent(pirate, player, ReputationEvent.FULFILLED_SUPPLY_REQUEST, ledger, 200L + i * 50L);
            ShipReputationAdapter.applyReputationEvent(pirate, player, ReputationEvent.COMPLETED_VOYAGE, ledger, 220L + i * 50L);
        }
        assertTrue(st.rank.memberOfCrew && (st.rank == StandingRank.FIRST_MATE || st.rank == StandingRank.CAPTAIN),
            "Earned service unlocks FIRST_MATE standing; got " + st.rank);
        assertTrue(CrewMembershipService.requestPermanentRecruitEnrollment(pirate, player, 500L),
            "Earned member can become permanent onboard crew resident");
    }

    private static void testScenarioGCaptaincyAndControlModes() {
        ShipboardCommunity com = new ShipboardCommunity(
            UUID.randomUUID(), UUID.randomUUID(), "culturalships:pirate_frigate", "Sea Wolf", "pirates", "cove",
            new BlockPos(0, 63, 0), 100L
        );
        UUID captainPlayer = UUID.randomUUID();
        UUID stranger = UUID.randomUUID();
        com.getOrCreateStanding(captainPlayer, 100L).score = StandingRank.CAPTAIN.minScore;
        com.getOrCreateStanding(captainPlayer, 100L).rank = StandingRank.FIRST_MATE;

        assertTrue(CrewLeadershipManager.claimCaptaincy(com, captainPlayer, null, 200L, false).success(), "First mate claims captaincy");
        assertTrue(!CrewLeadershipManager.setNavigationControlMode(com, stranger, true, "HOLD", null, null, null, 210L).success(),
            "Stranger must NOT command captain ship");

        var aiSail = CrewLeadershipManager.setNavigationControlMode(com, captainPlayer, true, "SAIL_TO", new BlockPos(300, 63, 150), null, null, 220L);
        assertTrue(aiSail.success() && com.delegatedAiEnabled && "SAIL_TO".equals(com.delegatedOrder), "Delegated AI sailing enabled");

        var manual = CrewLeadershipManager.setNavigationControlMode(com, captainPlayer, false, "MANUAL", null, null, null, 230L);
        assertTrue(manual.success() && !com.delegatedAiEnabled && com.delegatedOrder.isEmpty(), "Manual helm mode restored");
    }

    private static void testScenarioHDeckNavigationAndModules() {
        assertTrue(ShipboardPoiManager.resolveNavigationLevel("culturalships:pirate_galleon") == NavigationLevel.LEVEL_C_WALKABLE_DECK,
            "Galleon must support Level C walkable deck");
        assertTrue(ShipboardPoiManager.resolveNavigationLevel("culturalships:guarani_igara_small") == NavigationLevel.LEVEL_A_SEAT_ONLY,
            "Tiny canoe falls back cleanly to Level A");

        var graph = ShipboardPoiManager.buildDeckGraph("culturalships:pirate_frigate");
        var path = ShipboardPoiManager.findLocalPath(graph, ShipboardPoiType.HELM, ShipboardPoiType.SMOKER_STATION);
        assertTrue(path.size() >= 3 && path.get(0) == ShipboardPoiType.HELM && path.get(path.size() - 1) == ShipboardPoiType.SMOKER_STATION,
            "Deck graph connects helm -> main deck -> smoker cleanly");

        // Yaw rotation projection stays aboard moving ship
        var worldSouth = graph.get(ShipboardPoiType.LOOKOUT_BOW).toWorldPos(100, 64, 200, 0.0F);
        var worldWest = graph.get(ShipboardPoiType.LOOKOUT_BOW).toWorldPos(100, 64, 200, 90.0F);
        assertTrue(worldSouth.z > 204.0 && worldWest.x < 96.0, "POI projection rotates accurately with vessel heading");

        // Hull-constrained functional modules
        ShipboardModuleRegistry reg = new ShipboardModuleRegistry();
        UUID smallCanoe = UUID.randomUUID();
        assertTrue(reg.installModule(smallCanoe, "guarani_igara_small", ModuleKind.BARREL_STORAGE) != null, "1st slot ok");
        assertTrue(reg.installModule(smallCanoe, "guarani_igara_small", ModuleKind.FURNACE) == null, "2nd module blocked on small canoe");

        UUID galleon = UUID.randomUUID();
        InstalledModule furnace = reg.installModule(galleon, "pirate_galleon", ModuleKind.FURNACE);
        assertTrue(furnace != null && furnace.poi == ShipboardPoiType.FURNACE_STATION, "Galleon supports furnace at FURNACE_STATION");
    }

    private static void testScenarioIArmedVariantsAndHullCaps() {
        ShipboardCommunity canoe = new ShipboardCommunity(
            UUID.randomUUID(), UUID.randomUUID(), "guarani_igara_small", "Canoa", "guarani", "aldeia", BlockPos.ZERO, 1L
        );
        NavalArtilleryAdapter.equipShipVariant(null, canoe, VesselEquipmentTier.WARSHIP, 10);
        assertTrue(canoe.maxCannons == 0 && canoe.equipmentTier == VesselEquipmentTier.CIVILIAN, "Canoes cannot carry cannons");

        assertTrue(NavalArtilleryAdapter.maxCannonsForHull("pirate_sloop") == 2, "Sloop cap=2");
        assertTrue(NavalArtilleryAdapter.maxCannonsForHull("pirate_galleon") == 10, "Galleon cap=10");
    }

    private static void testScenarioJPiratePortArtillerySafety() {
        PortArtilleryManager ports = new PortArtilleryManager();
        ports.registerPiratePortBatteries("tortuga_1", new BlockPos(500, 64, 500), new BlockPos(520, 68, 510), new BlockPos(485, 65, 515));
        List<PortArtilleryManager.PortBattery> bats = ports.getBatteries("tortuga_1");
        assertTrue(bats.size() == 2 && ports.countFunctionalBatteries("tortuga_1") == 2, "2 functional port batteries registered");

        PortArtilleryManager.PortBattery b = bats.get(0);
        assertTrue(!ports.tryAuthorizeVolley(b, false, true, 100L), "Must never shoot peaceful animal or neutral mob");
        assertTrue(ports.tryAuthorizeVolley(b, true, false, 100L), "Should shoot hostile intruder");
        assertTrue(b.ammoRemaining == 15, "Volley consumes genuine cannonball ammo");
        assertTrue(!ports.tryAuthorizeVolley(b, true, false, 110L), "Respects reload cooldown");
    }

    private static void testScenarioKWreckContinuity() {
        MobileSettlementManager mm = new MobileSettlementManager();
        UUID oldShip = UUID.randomUUID();
        ShipboardCommunity com = new ShipboardCommunity(
            UUID.randomUUID(), oldShip, "culturalships:pirate_schooner", "Rocinante", "pirates", "nassau", new BlockPos(50, 63, 50), 100L
        );
        UUID p = UUID.randomUUID();
        com.getOrCreateStanding(p, 100L).score = 80;
        com.getOrCreateStanding(p, 100L).rank = StandingRank.REGULAR_CREW;
        mm.registerOrUpdate(com);

        CrewLeadershipManager.handleShipWrecked(com, "nassau", new BlockPos(77, 63, 88), 500L);
        assertTrue(com.wrecked && com.survivorRefugeSettlementId.equals("nassau"), "Wreck keeps community anchored to survivor refuge");
        assertTrue(com.getOrCreateStanding(p, 500L).rank == StandingRank.REGULAR_CREW, "Reputation & identity preserved after wreck");

        UUID replacement = UUID.randomUUID();
        mm.recommission(com, replacement, "culturalships:pirate_brigantine", new BlockPos(20, 63, 20), 600L);
        assertTrue(!com.wrecked && mm.getByShipId(replacement) == com && mm.getByShipId(oldShip) == null,
            "Crew continuity cleanly transfers to replacement ship");
    }

    private static void testScenariosLMNOptionalSmallShipsAndPartialFallback() {
        // L: No Small Ships mod loaded
        NavalCapabilityRegistry.setEnvironmentOverride(new NavalCapabilityRegistry.EnvironmentOverride(
            false, false, false, false, false, false, false
        ));
        var snapL = NavalCapabilityRegistry.resolve();
        assertTrue(!snapL.smallShipsLoaded() && !snapL.autonomousVesselsActive()
            && !snapL.shipCannonsActive() && !snapL.portCannonsActive()
            && snapL.emergentAdventuresActive(),
            "Scenario L: adventures & land systems stay alive without Small Ships");
        assertTrue(snapL.disableReasons().contains("mod_absent:smallships"), "Disable reason logged");
        AdventureRecord landAdv = EmergentQuestProvider.createLandFallbackPatrol("nassau", "pirates", BlockPos.ZERO, "escolta", 10L);
        assertTrue(landAdv.category == AdventureCategory.LAND_PATROL_FALLBACK && landAdv.shipId == null, "Land fallback clean");

        // M: Small Ships present, but disabled in config
        NavalCapabilityRegistry.setEnvironmentOverride(new NavalCapabilityRegistry.EnvironmentOverride(
            true, true, true, true, true, true, true
        ));
        LivingShipsConfig.setRuntimeOverride(new LivingShipsConfig.Snapshot(false, true, true, true, true, true, true, true, true, true));
        var snapM = NavalCapabilityRegistry.resolve();
        assertTrue(snapM.smallShipsLoaded() && !snapM.autonomousVesselsActive() && !snapM.portCannonsActive(),
            "Scenario M: config master switch cleanly disables naval features");
        assertTrue(snapM.disableReasons().contains("config_disabled:enableNavalIntegration"), "Config reason tracked");

        // N: Partial capabilities (no cannons available)
        LivingShipsConfig.setRuntimeOverride(LivingShipsConfig.Snapshot.defaults());
        NavalCapabilityRegistry.setEnvironmentOverride(new NavalCapabilityRegistry.EnvironmentOverride(
            true, true, false, false, true, true, true
        ));
        var snapN = NavalCapabilityRegistry.resolve();
        assertTrue(snapN.autonomousVesselsActive() && !snapN.shipCannonsActive() && !snapN.portCannonsActive(),
            "Scenario N: partial capability disables artillery while keeping voyages intact");

        // Restore full capabilities for remaining tests
        NavalCapabilityRegistry.setEnvironmentOverride(new NavalCapabilityRegistry.EnvironmentOverride(
            true, true, true, true, true, true, true
        ));
    }

    private static void testScenarioOPersistenceIdempotency() {
        LivingShipsSavedData data = new LivingShipsSavedData();
        AdventureRecord a = EmergentQuestProvider.createLandFallbackPatrol("porto_real", "maya", new BlockPos(1, 64, 2), "patrulha", 100L);
        data.adventures().registerAdventure(a);
        ShipboardCommunity com = new ShipboardCommunity(
            UUID.randomUUID(), UUID.randomUUID(), "pirate_galleon", "Santa Maria", "pirates", "porto_real", new BlockPos(5, 63, 6), 200L
        );
        data.mobileSettlements().registerOrUpdate(com);
        data.modules().installModule(com.shipId, com.shipTypeId, ModuleKind.SMOKER);
        data.portArtillery().registerPiratePortBatteries("porto_real", new BlockPos(5, 64, 6), null, null);

        CompoundTag saved = data.save(new CompoundTag());
        LivingShipsSavedData reloaded = LivingShipsSavedData.load(saved);
        assertTrue(reloaded.adventures().adventures().size() == 1, "Adventure roundtripped");
        assertTrue(reloaded.mobileSettlements().communities().size() == 1, "Community roundtripped");
        assertTrue(reloaded.modules().getModules(com.shipId).size() == 1, "Module roundtripped");
        assertTrue(reloaded.portArtillery().getBatteries("porto_real").size() == 2, "Port batteries roundtripped");

        CompoundTag savedTwice = reloaded.save(new CompoundTag());
        assertTrue(savedTwice.equals(saved), "Second save/load cycle must be idempotent");
    }

    private static void testScenarioPMultiplayerIsolation() {
        ShipboardCommunity com = new ShipboardCommunity(
            UUID.randomUUID(), UUID.randomUUID(), "pirate_brigantine", "Corsario", "pirates", "cove", BlockPos.ZERO, 10L
        );
        UUID alice = UUID.randomUUID(), bob = UUID.randomUUID();
        ShipReputationAdapter.applyReputationEvent(com, alice, ReputationEvent.COMPLETED_VOYAGE, null, 20L);
        ShipReputationAdapter.applyReputationEvent(com, bob, ReputationEvent.MISCONDUCT, null, 25L);
        assertTrue(com.getOrCreateStanding(alice, 30L).score > 0 && com.getOrCreateStanding(bob, 30L).score < 0,
            "Multiplayer ship standings must be cleanly isolated per player");
    }

    private static final class StubFullProvider implements TribesNavalBridge.NavalRuntimeProvider {
        public boolean supportsShipCannons() { return true; }
        public boolean supportsGroundCannons() { return true; }
        public boolean supportsContainerShip() { return true; }
        public boolean supportsWalkableDeck() { return true; }
        public boolean supportsDelegatedSteer() { return true; }
        public List<TribesNavalBridge.MissionSnapshot> queryActiveMissions(net.minecraft.server.level.ServerLevel l) { return List.of(); }
        public TribesNavalBridge.VesselSnapshot queryVessel(net.minecraft.server.level.ServerLevel l, UUID id) { return null; }
        public List<TribesNavalBridge.VesselSnapshot> queryAllVessels(net.minecraft.server.level.ServerLevel l) { return List.of(); }
        public List<TribesNavalBridge.DiscoverySnapshot> drainCompletedDiscoveries(net.minecraft.server.level.ServerLevel l) { return List.of(); }
        public boolean boardEntity(net.minecraft.server.level.ServerLevel l, UUID id, net.minecraft.world.entity.Entity e, boolean c, String r) { return true; }
        public boolean disembarkToSafeShore(net.minecraft.server.level.ServerLevel l, net.minecraft.world.entity.Entity e, UUID id) { return true; }
        public boolean setDelegatedAiCommand(net.minecraft.server.level.ServerLevel l, UUID id, String o, BlockPos p, UUID esc) { return true; }
        public int countShipCannons(net.minecraft.server.level.ServerLevel l, UUID id) { return 0; }
        public boolean installShipCannons(net.minecraft.server.level.ServerLevel l, UUID id, int n) { return true; }
        public boolean loadShipAmmo(net.minecraft.server.level.ServerLevel l, UUID id, int n) { return true; }
        public boolean spawnPortGroundCannon(net.minecraft.server.level.ServerLevel l, BlockPos p, float y, String s, int a) { return true; }
        public int transferShipCargo(net.minecraft.server.level.ServerLevel l, UUID id, String i, int d) { return d; }
        public boolean applyShipRepair(net.minecraft.server.level.ServerLevel l, UUID id, double h) { return true; }
        public TribesNavalBridge.PrepareDisableReport prepareDisableNavalIntegration(net.minecraft.server.MinecraftServer s) {
            return new TribesNavalBridge.PrepareDisableReport(0, 0, 0, "ok");
        }
    }
}
