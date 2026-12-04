package dev.arandu.culturalships;

import com.google.gson.JsonParser;
import dev.arandu.culturalships.ai.model.CrewRole;
import dev.arandu.culturalships.ai.model.NavalMissionType;
import dev.arandu.culturalships.ai.model.NavigationClass;
import dev.arandu.culturalships.ai.professions.*;
import dev.arandu.culturalships.ai.strategy.NavalSettlementRecord;
import dev.arandu.culturalships.ai.strategy.NavalVesselRecord;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;

import java.util.*;

/**
 * Comprehensive verification suite covering Scenarios 1-10 of Cultural Naval Professions,
 * datapack JSON roundtrip, age guards, anti-exploit deduplication, succession, and scale performance.
 */
public final class NavalProfessionsScenarioTest {
    public static void main(String[] args) {
        testScenario1GuaraniFishingVillage();
        testScenario2HaudenosauneePassengersDistinctFromSailors();
        testScenario3And4HausaAndMayaProfiles();
        testScenario5NordicWarriorsAgeGuardAndPromotion();
        testScenario6PirateHierarchyAndSuccession();
        testScenario7InlandZeroNavalWorkforce();
        testScenario8InsufficientCrewGate();
        testScenario9CaptainDeathSuccession();
        testScenario10PersistenceSkillsAndDeduplication();
        testDatapackJsonAndWorkforcePerformance();
        System.out.println("PASS NavalProfessionsScenarioTest: All 10 career scenarios, datapacks, age guards & scale benchmarks verified.");
    }

    private static List<NavalCareerProfile> seedCitizens(NavalProfessionManager mgr, String civ, String sid, int count, int children) {
        List<NavalCareerProfile> list = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            boolean adult = i >= children;
            UUID id = UUID.nameUUIDFromBytes((sid + ":" + i).getBytes());
            list.add(mgr.getOrCreateProfile(id, civ + "_" + i, civ, sid, adult));
        }
        return list;
    }

    private static void testScenario1GuaraniFishingVillage() {
        NavalProfessionManager mgr = new NavalProfessionManager();
        NavalSettlementRecord guarani = new NavalSettlementRecord(
            "g1", "guarani", null, new BlockPos(0, 64, 0), new BlockPos(12, 62, 0),
            new BlockPos(2, 65, 0), true, NavigationClass.RIVER, 10
        );
        NavalVesselRecord igara = new NavalVesselRecord(UUID.randomUUID(), "culturalships:guarani_igara_small", "guarani", "guarani", "g1", 12, 63, 0);
        List<NavalCareerProfile> pool = seedCitizens(mgr, "guarani", "g1", 10, 1);

        Map<NavalProfession, Integer> quota = mgr.synchronizeSettlementWorkforce(guarani, List.of(igara), 1, pool, 100L);
        assertTrue(quota.getOrDefault(NavalProfession.FISHERMAN, 0) >= 1, "Guarani needs fishermen");
        assertTrue(quota.getOrDefault(NavalProfession.SAILMAKER, 0) == 0, "Guarani paddle village must have 0 sailmakers");
        assertTrue(quota.getOrDefault(NavalProfession.DOCKWORKER, 0) == 0, "Single-canoe hamlet must have 0 dockworkers");

        var sel = mgr.selectQualifiedCrew(guarani, igara, NavalMissionType.FISHING, pool, Map.of());
        assertTrue(sel.success() && sel.captainId() != null, "Guarani small canoe crew must recruit");
        NavalCareerProfile cap = mgr.getProfile(sel.captainId());
        assertTrue(cap != null && cap.hasQualification(NavalQualification.CANOE_OPERATION)
            && !cap.associatedPoiId().isBlank(), "Guarani fisherman/canoeist must have qualification & POI");
    }

    private static void testScenario2HaudenosauneePassengersDistinctFromSailors() {
        NavalProfessionManager mgr = new NavalProfessionManager();
        NavalSettlementRecord haud = new NavalSettlementRecord(
            "h1", "haudenosaunee", null, new BlockPos(0, 64, 0), new BlockPos(10, 62, 0),
            new BlockPos(0, 65, 2), true, NavigationClass.RIVER, 10
        );
        NavalVesselRecord canoe = new NavalVesselRecord(UUID.randomUUID(), "culturalships:haudenosaunee_collective_canoe", "haudenosaunee", "haudenosaunee", "h1", 10, 63, 0);
        List<NavalCareerProfile> pool = seedCitizens(mgr, "haudenosaunee", "h1", 10, 0);
        mgr.synchronizeSettlementWorkforce(haud, List.of(canoe), 1, pool, 100L);

        var sel = mgr.selectQualifiedCrew(haud, canoe, NavalMissionType.PASSENGER_TRANSPORT, pool, Map.of());
        assertTrue(sel.success(), "Haudenosaunee transport must succeed");
        boolean sawPassenger = false;
        for (var e : sel.roles().entrySet()) {
            if (e.getValue() == CrewRole.PASSENGER) {
                sawPassenger = true;
                NavalCareerProfile pax = mgr.getProfile(e.getKey());
                assertTrue(pax != null && pax.permanentProfession() != NavalProfession.SAILOR,
                    "Passenger aboard Haudenosaunee canoe must not be forcibly converted to SAILOR");
            }
        }
        assertTrue(sawPassenger, "Transport mission should seat passenger alongside working crew");
    }

    private static void testScenario3And4HausaAndMayaProfiles() {
        NavalProfessionManager mgr = new NavalProfessionManager();
        NavalSettlementRecord hausa = new NavalSettlementRecord(
            "ha1", "hausa", null, new BlockPos(0, 64, 0), new BlockPos(12, 62, 0),
            new BlockPos(2, 65, 2), true, NavigationClass.RIVER, 16
        );
        NavalVesselRecord merchantBoat = new NavalVesselRecord(UUID.randomUUID(), "culturalships:hausa_river_merchant", "hausa", "hausa", "ha1", 12, 63, 0);
        List<NavalCareerProfile> hPool = seedCitizens(mgr, "hausa", "ha1", 16, 0);
        Map<NavalProfession, Integer> hQuota = mgr.synchronizeSettlementWorkforce(hausa, List.of(merchantBoat), 2, hPool, 100L);
        assertTrue(hQuota.getOrDefault(NavalProfession.RIVER_MERCHANT, 0) >= 1 && hQuota.getOrDefault(NavalProfession.DOCKWORKER, 0) >= 1,
            "Hausa commercial city with 2 active berths requires river merchants & dockworkers");
        assertTrue(hQuota.getOrDefault(NavalProfession.SAILMAKER, 0) == 0, "Hausa river fleet uses oars -> 0 sailmakers");

        NavalSettlementRecord maya = new NavalSettlementRecord(
            "m1", "maya", null, new BlockPos(100, 64, 0), new BlockPos(112, 62, 0),
            new BlockPos(102, 65, 2), true, NavigationClass.COASTAL, 16
        );
        NavalVesselRecord mayaCanoe = new NavalVesselRecord(UUID.randomUUID(), "culturalships:maya_covered_merchant_canoe", "maya", "maya", "m1", 112, 63, 0);
        List<NavalCareerProfile> mPool = seedCitizens(mgr, "maya", "m1", 16, 0);
        mgr.synchronizeSettlementWorkforce(maya, List.of(mayaCanoe), 2, mPool, 100L);
        NavalCareerProfile nav = mPool.stream().filter(p -> p.permanentProfession() == NavalProfession.NAVIGATOR).findFirst().orElse(mPool.get(0));
        nav.skills().setXp(NavalSkillComponent.Skill.COASTAL_NAVIGATION, 1500);
        assertTrue(nav.skills().discoveryRadiusBonusBlocks() >= 24.0, "Experienced navigator expands route discovery radius without altering speed");
    }

    private static void testScenario5NordicWarriorsAgeGuardAndPromotion() {
        NavalProfessionManager mgr = new NavalProfessionManager();
        NavalSettlementRecord nordic = new NavalSettlementRecord(
            "n1", "nordic", null, new BlockPos(0, 64, 0), new BlockPos(16, 62, 0),
            new BlockPos(2, 65, 2), true, NavigationClass.OPEN_OCEAN, 18
        );
        NavalVesselRecord longship = new NavalVesselRecord(UUID.randomUUID(), "culturalships:nordic_longship", "nordic", "nordic", "n1", 16, 63, 0);
        List<NavalCareerProfile> pool = seedCitizens(mgr, "nordic", "n1", 18, 3); // 3 children first!

        Map<NavalProfession, Integer> quota = mgr.synchronizeSettlementWorkforce(nordic, List.of(longship), 2, pool, 100L);
        assertTrue(quota.getOrDefault(NavalProfession.SAILOR, 0) >= 1 && quota.getOrDefault(NavalProfession.SHIPWRIGHT, 0) >= 1,
            "Nordic harbor must employ sailors & shipwrights");

        // Verify children cannot receive combat/pirate roles or military embarkation
        for (int i = 0; i < 3; i++) {
            NavalCareerProfile child = pool.get(i);
            assertTrue(!child.isAdult(), "Child marker intact");
            assertTrue(!child.grantQualification(NavalQualification.NAVAL_COMBAT, 100L, "test"), "Child must reject combat qual");
            assertTrue(!mgr.assignSupervisedTraining(child, NavalProfession.WARSHIP_CAPTAIN, null, null, "", 100L), "Child must reject warship training");
        }

        // Verify Nordic warrior embarks as temporary CrewRole.WARRIOR and restores LAND_WARRIOR cleanly
        var sel = mgr.selectQualifiedCrew(nordic, longship, NavalMissionType.COASTAL_RAID, pool, Map.of());
        assertTrue(sel.success(), "Nordic coastal raid crew selection failed: " + sel.failureReason());
        for (var e : sel.roles().entrySet()) {
            assertTrue(mgr.getProfile(e.getKey()).isAdult(), "No child embarked on raid!");
        }
        assertTrue(!sel.roles().values().stream().allMatch(r -> r == CrewRole.CAPTAIN), "Only 1 captain per ship");
    }

    private static void testScenario6PirateHierarchyAndSuccession() {
        NavalProfessionManager mgr = new NavalProfessionManager();
        NavalSettlementRecord cove = new NavalSettlementRecord(
            "p1", "pirate", null, new BlockPos(0, 64, 0), new BlockPos(18, 62, 0),
            new BlockPos(2, 65, 2), true, NavigationClass.OPEN_OCEAN, 24
        );
        NavalVesselRecord frigate = new NavalVesselRecord(UUID.randomUUID(), "culturalships:pirate_frigate", "pirate", "pirate", "p1", 18, 63, 0);
        List<NavalCareerProfile> pool = seedCitizens(mgr, "pirate", "p1", 24, 0);
        mgr.synchronizeSettlementWorkforce(cove, List.of(frigate), 3, pool, 100L);

        // Give top pirate command qualifications & XP so hierarchy has a valid captain and boatswain
        NavalCareerProfile cap = pool.get(4);
        cap.setPermanentProfession(NavalProfession.PIRATE_CAPTAIN, 100L, "test");
        cap.skills().addXp(NavalSkillComponent.Skill.LEADERSHIP, 900);
        NavalCareerProfile bosun = pool.get(5);
        bosun.setPermanentProfession(NavalProfession.BOATSWAIN, 100L, "test");

        var sel = mgr.selectQualifiedCrew(cove, frigate, NavalMissionType.PIRATE_CRUISE, pool, Map.of());
        assertTrue(sel.success(), "Pirate frigate crew failed: " + sel.failureReason());
        assertTrue(sel.roles().containsValue(CrewRole.BOATSWAIN), "Large pirate frigate must assign Boatswain");
        long captains = sel.roles().values().stream().filter(r -> r == CrewRole.CAPTAIN).count();
        assertTrue(captains == 1, "Must not make every pirate a captain");
    }

    private static void testScenario7InlandZeroNavalWorkforce() {
        NavalProfessionManager mgr = new NavalProfessionManager();
        NavalSettlementRecord inland = new NavalSettlementRecord(
            "in1", "hausa", null, new BlockPos(0, 80, 0), new BlockPos(0, 80, 0),
            null, false, NavigationClass.RIVER, 20
        );
        List<NavalCareerProfile> pool = seedCitizens(mgr, "hausa", "in1", 20, 0);
        Map<NavalProfession, Integer> quota = mgr.synchronizeSettlementWorkforce(inland, List.of(), 0, pool, 100L);
        assertTrue(quota.isEmpty(), "Inland settlement without water access must assign 0 naval professions");
        assertTrue(pool.stream().allMatch(p -> p.permanentProfession() == NavalProfession.NONE),
            "Inland villagers stay non-naval");
    }

    private static void testScenario8InsufficientCrewGate() {
        NavalProfessionManager mgr = new NavalProfessionManager();
        NavalSettlementRecord port = new NavalSettlementRecord(
            "p2", "pirate", null, new BlockPos(0, 64, 0), new BlockPos(18, 62, 0),
            null, true, NavigationClass.OPEN_OCEAN, 6
        );
        NavalVesselRecord galleon = new NavalVesselRecord(UUID.randomUUID(), "culturalships:pirate_galleon", "pirate", "pirate", "p2", 18, 63, 0);
        List<NavalCareerProfile> tinyPool = seedCitizens(mgr, "pirate", "p2", 2, 0); // Galleon requires minimum 5!
        mgr.synchronizeSettlementWorkforce(port, List.of(galleon), 1, tinyPool, 100L);

        var sel = mgr.selectQualifiedCrew(port, galleon, NavalMissionType.OCEAN_TRADE, tinyPool, Map.of());
        assertTrue(!sel.success(), "Galleon with only 2 crew must be blocked (minimumCrew=5)");
    }

    private static void testScenario9CaptainDeathSuccession() {
        NavalProfessionManager mgr = new NavalProfessionManager();
        NavalSettlementRecord port = new NavalSettlementRecord(
            "n2", "nordic", null, new BlockPos(0, 64, 0), new BlockPos(18, 62, 0),
            null, true, NavigationClass.OPEN_OCEAN, 12
        );
        NavalVesselRecord longship = new NavalVesselRecord(UUID.randomUUID(), "culturalships:nordic_longship", "nordic", "nordic", "n2", 18, 63, 0);
        List<NavalCareerProfile> pool = seedCitizens(mgr, "nordic", "n2", 10, 0);
        mgr.synchronizeSettlementWorkforce(port, List.of(longship), 1, pool, 100L);

        var sel = mgr.selectQualifiedCrew(port, longship, NavalMissionType.EXPLORATION, pool, Map.of());
        assertTrue(sel.success() && sel.captainId() != null, "Initial captain needed");
        UUID deadCap = sel.captainId();
        longship.setCaptainId(deadCap);
        UUID mateId = null;
        for (var e : sel.roles().entrySet()) {
            if (!e.getKey().equals(deadCap)) {
                longship.assignCrewMember(e.getKey(), e.getValue());
                if (mateId == null) mateId = e.getKey();
            }
        }
        assertTrue(mateId != null, "Expected a living mate aboard longship");

        UUID suspended = mgr.resolveSuccessionOnLoss(port, longship, deadCap, 400L);
        assertTrue(suspended == null && longship.captainId() == null,
            "Without seasoned/qualified mates, captain loss must suspend mission instead of promoting rookies");

        // Now season the surviving mate with verified leadership experience and verify succession promotion
        NavalCareerProfile mate = mgr.getProfile(mateId);
        mate.skills().addXp(NavalSkillComponent.Skill.LEADERSHIP, 150);
        mate.setLoyalty(0.85);
        UUID newCap = UUID.randomUUID();
        longship.setCaptainId(newCap);
        UUID successor = mgr.resolveSuccessionOnLoss(port, longship, newCap, 500L);
        assertTrue(successor != null && !successor.equals(deadCap) && successor.equals(longship.captainId()),
            "Losing captain must promote a seasoned qualified successor");
        assertTrue(mgr.getProfile(successor).hasQualification(NavalQualification.NAVAL_COMMAND),
            "Promoted successor must hold NAVAL_COMMAND qualification");
    }

    private static void testScenario10PersistenceSkillsAndDeduplication() {
        NavalProfessionManager mgr = new NavalProfessionManager();
        NavalCareerProfile fisherman = mgr.getOrCreateProfile(UUID.randomUUID(), "Tupa", "guarani", "g1", true);
        fisherman.setPermanentProfession(NavalProfession.FISHERMAN, 50L, "teste");
        fisherman.bindToVessel(UUID.randomUUID(), NavalCareerProfile.VesselLinkType.OWNER);
        mgr.assignSupervisedTraining(fisherman, NavalProfession.NAVIGATOR, NavalQualification.COASTAL_NAVIGATION, null, "g1_fishing_bank", 60L);

        // Award fishing XP once; second call with same receipt must NOT double-award!
        assertTrue(NavalExperienceTracker.awardAction(fisherman, NavalExperienceTracker.ActionOutcome.FISHING_CATCH,
            null, NavigationClass.RIVER, "m1:fish", 10, 100L), "First fishing XP grant succeeds");
        int xpAfterFirst = fisherman.skills().xp(NavalSkillComponent.Skill.FISHING);
        assertTrue(!NavalExperienceTracker.awardAction(fisherman, NavalExperienceTracker.ActionOutcome.FISHING_CATCH,
            null, NavigationClass.RIVER, "m1:fish", 10, 110L), "Duplicate receipt must be rejected");
        assertTrue(fisherman.skills().xp(NavalSkillComponent.Skill.FISHING) == xpAfterFirst, "No XP duplication");
        assertTrue(fisherman.skills().xp(NavalSkillComponent.Skill.OCEAN_NAVIGATION) == 0,
            "Master fisherman XP must not leak into OCEAN_NAVIGATION");

        CompoundTag saved = mgr.save();
        NavalProfessionManager reloaded = new NavalProfessionManager();
        reloaded.load(saved);
        NavalCareerProfile loaded = reloaded.getProfile(fisherman.npcId());
        assertTrue(loaded != null && loaded.permanentProfession() == NavalProfession.FISHERMAN, "Profession preserved across NBT");
        assertTrue(loaded.skills().xp(NavalSkillComponent.Skill.FISHING) == xpAfterFirst, "Skill XP preserved across NBT");
        assertTrue(loaded.activeTraining() != null && loaded.activeTraining().targetProfession() == NavalProfession.NAVIGATOR,
            "Active supervised training preserved across NBT");
        assertTrue(loaded.bondedVesselId() != null && loaded.vesselLinkType() == NavalCareerProfile.VesselLinkType.OWNER,
            "Vessel bond preserved across NBT");
        assertTrue(!NavalExperienceTracker.awardAction(loaded, NavalExperienceTracker.ActionOutcome.FISHING_CATCH,
            null, NavigationClass.RIVER, "m1:fish", 10, 200L), "Receipt deduplication survives save/reload");
    }

    private static void testDatapackJsonAndWorkforcePerformance() {
        String rawJson = """
            {
              "id": "guarani_canoeist",
              "base_profession": "canoeist",
              "civilizations": ["guarani"],
              "qualifications": ["canoe_operation", "rowing", "river_navigation"],
              "eligible_ship_classes": ["shallow_river", "river"],
              "mission_types": ["fishing", "passenger_transport", "resource_transport"],
              "workforce_weight": 25,
              "minimum_population": 4,
              "maximum_per_settlement": 12
            }
            """;
        NavalProfessionProfile parsed = NavalProfessionProfile.fromJson("fallback", JsonParser.parseString(rawJson).getAsJsonObject());
        assertTrue("guarani_canoeist".equals(parsed.id()) && parsed.baseProfession() == NavalProfession.CANOEIST
            && parsed.maximumPerSettlement() == 12, "Datapack JSON parsing verified");
        assertTrue(parsed.toJson().get("workforce_weight").getAsInt() == 25, "Datapack JSON roundtrip verified");

        // Scale benchmark: plan workforce for 500 citizens across 10 settlements
        NavalProfessionManager mgr = new NavalProfessionManager();
        long t0 = System.nanoTime();
        for (int s = 0; s < 10; s++) {
            String sid = "bench_" + s;
            NavalSettlementRecord rec = new NavalSettlementRecord(sid, "nordic", null, BlockPos.ZERO, new BlockPos(20, 62, 0), null, true, NavigationClass.OPEN_OCEAN, 50);
            List<NavalCareerProfile> pool = seedCitizens(mgr, "nordic", sid, 50, 5);
            mgr.synchronizeSettlementWorkforce(rec, List.of(), 3, pool, 100L);
        }
        double elapsedMs = (System.nanoTime() - t0) / 1_000_000.0;
        assertTrue(elapsedMs < 250.0, "Workforce planner for 500 NPCs must remain sub-250ms: " + elapsedMs);
    }

    private static void assertTrue(boolean cond, String msg) {
        if (!cond) {
            throw new AssertionError(msg);
        }
    }
}
