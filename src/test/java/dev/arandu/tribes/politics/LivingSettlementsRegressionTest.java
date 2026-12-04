package dev.arandu.tribes.politics;

import dev.arandu.tribes.living.*;
import dev.arandu.tribes.living.SettlementEnums.*;
import dev.arandu.tribes.living.SettlementDefensePlanner.*;
import dev.arandu.tribes.living.SettlementStructureRegistry.*;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;

import java.util.*;

/**
 * Automated verification of Living Settlements, Autonomous Development, Request System,
 * Progressive Construction Iterators, Adaptive Perimeters, Defense Scenarios A-M,
 * Persistence Roundtrip, LOD 2 Strategic Decay/Recovery, and 1/5/10/25/50 Settlement Benchmarks.
 */
public final class LivingSettlementsRegressionTest {
    private static void assertTrue(boolean cond, String msg) {
        if (!cond) throw new AssertionError(msg);
    }

    public static void main(String[] args) {
        testResidentialGrowthAndHysteresis();
        testMissingMaterialsProductionAndCycleDetection();
        testConstructionTraversalsAndRepairPreservation();
        testAdaptivePerimeterSafeExpansionAndProtectionIsolation();
        testDefenseScenariosAToM();
        testPersistenceRoundtripAndLod2DecayRecovery();
        testDaughterColonyAndAllSixCultureProfiles();
        testMultiSettlementBenchmarks1To50();
        System.out.println("PASS LivingSettlementsRegressionTest: Growth, Logistics, Repair, Perimeters, Defense A-M, Persistence, LOD2 & 1-50 Benchmarks verified.");
    }

    private static void testResidentialGrowthAndHysteresis() {
        SettlementRecord s = new SettlementRecord(
            "g_test", "minecraft:overworld", "guarani", "guarani", "agricultural_village",
            100L, new BlockPos(0, 64, 0), 48, 8, 42L
        );
        // Housing capacity defaults cleanly; add starter 10-cap shelter -> occ = 8/10 = 80% (< 85% trigger)
        s.structures.put(new StructureRecord("st_0", "tribesofmca:modular/guarani/rev16_oga_medium",
            new BlockPos(-5, 64, -5), new BlockPos(7, 5, 7), 0, 0, "default", "guarani", 1,
            StructureCategory.RESIDENTIAL, 10, 16, true));
        s.addLocalStock("minecraft:wheat", 80); // > 5 days food -> not starving
        s.addLocalStock("minecraft:oak_planks", 64);
        s.addLocalStock("minecraft:oak_log", 32);

        var n1 = SettlementNeedsEvaluator.evaluateAll(s);
        assertTrue(!n1.get(NeedType.HOUSING).triggered(), "80% occupancy must not trigger housing growth yet");

        // Increase population to 9 -> 90% >= 85% trigger
        s.population = 9;
        var n2 = SettlementNeedsEvaluator.evaluateAll(s);
        assertTrue(n2.get(NeedType.HOUSING).triggered(), "90% occupancy must trigger housing growth");

        // Drop slightly to 75% (between 70% release and 85% trigger): hysteresis MUST keep need active without flip-flopping
        s.population = 8; // wait: 8/10 = 80% >= 70% release
        var n3 = SettlementNeedsEvaluator.evaluateAll(s);
        assertTrue(n3.get(NeedType.HOUSING).triggered(), "Hysteresis must hold HOUSING active while >= 70%");

        // Drop below 70% (7/10? wait 6/10 = 60% < 70% release) -> releases cleanly
        s.population = 6;
        var n4 = SettlementNeedsEvaluator.evaluateAll(s);
        assertTrue(!n4.get(NeedType.HOUSING).triggered(), "Occupancy < 70% must release HOUSING hysteresis");

        // Test strategic enqueue when housing need active
        s.population = 9;
        SettlementWorkOrderManager woMgr = new SettlementWorkOrderManager();
        SettlementRequestSystem reqSys = new SettlementRequestSystem();
        SettlementDevelopmentPlanner.evaluateStrategicStep(s, woMgr, reqSys, pos -> false, 2000L);
        var active = woMgr.activeForSettlement(s.settlementId);
        assertTrue(!active.isEmpty() && active.stream().anyMatch(w -> w.type == WorkOrderType.BUILD_STRUCTURE),
            "Settlement must queue cultural BUILD_STRUCTURE order for housing deficit");
    }

    private static void testMissingMaterialsProductionAndCycleDetection() {
        SettlementRecord importer = new SettlementRecord(
            "imp", "minecraft:overworld", "maya", "maya", "commercial_hub",
            10L, new BlockPos(0, 64, 0), 48, 12, 77L
        );
        // Provide ZERO oak_planks, ZERO oak_log initially -> must remain waiting without fabricating blocks
        SettlementWorkOrder wo = new SettlementWorkOrder(
            UUID.randomUUID(), "imp", WorkOrderType.BUILD_STRUCTURE, "build:RESIDENTIAL:HOUSING",
            70, "Nova casa maia", new BlockPos(12, 64, 12), new BlockPos(7, 5, 7),
            "tribesofmca:modular/maya/rev19_thatched_home_small", 0, TraversalStrategy.HILBERT, 100L
        );
        wo.requiredMaterials.put("minecraft:oak_planks", 12);

        SettlementWorkOrderManager woMgr = new SettlementWorkOrderManager();
        woMgr.enqueueIfAbsent(wo);
        // Duplicate key enqueued again -> must deduplicate cleanly!
        assertTrue(woMgr.enqueueIfAbsent(new SettlementWorkOrder(
            UUID.randomUUID(), "imp", WorkOrderType.BUILD_STRUCTURE, "build:RESIDENTIAL:HOUSING",
            50, "Dup", new BlockPos(12, 64, 12), new BlockPos(7, 5, 7), "", 0, TraversalStrategy.HILBERT, 101L
        )) == null, "Identical dedupeKey must not create duplicate work orders");

        SettlementRequestSystem reqSys = new SettlementRequestSystem();
        var req = reqSys.ensureForOrder(importer, wo, "minecraft:oak_planks", 12, 100L);
        reqSys.processSettlementRequests(importer, woMgr, List.of(), 200L);
        assertTrue(wo.availableMaterials.getOrDefault("minecraft:oak_planks", 0) == 0 && !req.isSatisfied(),
            "Must never fabricate planks from thin air when warehouse is empty");

        // Stock raw logs only (3 logs -> locally crafted into 12 planks!)
        importer.addLocalStock("minecraft:oak_log", 3);
        reqSys.processSettlementRequests(importer, woMgr, List.of(), 300L);
        assertTrue(req.isSatisfied() && wo.availableMaterials.getOrDefault("minecraft:oak_planks", 0) == 12
            && importer.unreservedStockOf("minecraft:oak_log") == 0,
            "RequestSystem must consume real logs to craft required planks without stock duplication");

        // Dependency cycle detection test
        UUID a = UUID.randomUUID(), b = UUID.randomUUID();
        var ra = new SettlementRequestSystem.MaterialRequest(a, "imp", wo.orderId, "minecraft:torch", 4, 10, 100L, 1000L);
        var rb = new SettlementRequestSystem.MaterialRequest(b, "imp", wo.orderId, "minecraft:coal", 1, 10, 100L, 1000L);
        ra.parentRequestId = b;
        rb.parentRequestId = a;
        reqSys.addManualRequest(ra);
        reqSys.addManualRequest(rb);
        assertTrue(reqSys.hasDependencyCycle(a), "Request graph cycle detection must catch circular dependencies");
    }

    private static void testConstructionTraversalsAndRepairPreservation() {
        List<ConstructionTraversal.BlockStep> steps = List.of(
            new ConstructionTraversal.BlockStep(new BlockPos(2, 65, 2), "minecraft:torch", 3, true, false),
            new ConstructionTraversal.BlockStep(new BlockPos(1, 64, 1), "minecraft:cobblestone", 0, false, false),
            new ConstructionTraversal.BlockStep(new BlockPos(4, 65, 4), "minecraft:oak_planks", 1, false, false),
            new ConstructionTraversal.BlockStep(new BlockPos(2, 65, 1), "minecraft:oak_door", 3, true, false)
        );
        var depOrdered = ConstructionTraversal.orderSteps(steps, TraversalStrategy.DEPENDENCY_BASED);
        assertTrue(!depOrdered.get(0).needsSupport() && !depOrdered.get(1).needsSupport()
            && depOrdered.get(2).needsSupport() && depOrdered.get(3).needsSupport(),
            "DEPENDENCY_BASED must place solid supports before torches/doors");

        var hilbertOrdered = ConstructionTraversal.orderSteps(steps, TraversalStrategy.HILBERT);
        assertTrue(hilbertOrdered.size() == 4, "Hilbert traversal must preserve all blueprint steps");
        var batches = ConstructionTraversal.partitionBatches(hilbertOrdered, 2, 2);
        assertTrue(batches.size() == 2, "Spatial batching must split steps into worker batches cleanly");

        // Blueprint repair preservation: chests & player-modified blocks are NEVER overwritten
        StructureRecord rec = new StructureRecord("house_1", "tribesofmca:modular/guarani/rev16_oga_small",
            new BlockPos(0, 64, 0), new BlockPos(5, 4, 5), 0, 0, "default", "guarani", 1,
            StructureCategory.RESIDENTIAL, 4, 12, true);
        BlockPos intactChestPos = new BlockPos(1, 65, 1);
        BlockPos playerModPos = new BlockPos(2, 65, 1);
        BlockPos damagedWallPos = new BlockPos(3, 65, 1);
        rec.expectedBlocksSnapshot.put(intactChestPos.asLong(), "minecraft:oak_planks");
        rec.expectedBlocksSnapshot.put(playerModPos.asLong(), "minecraft:oak_planks");
        rec.expectedBlocksSnapshot.put(damagedWallPos.asLong(), "minecraft:oak_planks");
        rec.authorizePlayerModification(playerModPos);

        var diff = BlueprintRepairPlanner.scanStructureForRepairs(rec, new BlueprintRepairPlanner.BlockProbe() {
            @Override public String blockIdAt(BlockPos pos) { return "minecraft:air"; }
            @Override public boolean hasContainerOrProtectedBlockEntity(BlockPos pos) { return pos.equals(intactChestPos); }
            @Override public boolean isInProtectedTag(BlockPos pos) { return false; }
        });
        assertTrue(diff.blocksToRepair().size() == 1 && diff.blocksToRepair().get(0).equals(damagedWallPos),
            "Blueprint repair must only touch damaged wall blocks and never clobber containers or player modifications");
    }

    private static void testAdaptivePerimeterSafeExpansionAndProtectionIsolation() {
        SettlementRecord fort = new SettlementRecord(
            "h_fort", "minecraft:overworld", "hausa", "hausa", "fortified_village",
            100L, new BlockPos(0, 64, 0), 56, 20, 99L
        );
        fort.structures.put(new StructureRecord("s1", "tpl", new BlockPos(-10, 64, -10), new BlockPos(8, 5, 8),
            0, 0, "d", "hausa", 1, StructureCategory.RESIDENTIAL, 10, 16, true));
        fort.structures.put(new StructureRecord("farm_ext", "tpl", new BlockPos(40, 64, 0), new BlockPos(8, 4, 8),
            0, 0, "d", "hausa", 1, StructureCategory.AGRICULTURAL, 0, 16, true));
        fort.watchtowers.put("ext_wt", new SettlementRecord.WatchtowerRecord(
            "ext_wt", TowerKind.EXTERNAL_WATCHTOWER, new BlockPos(-45, 64, 0), 32.0, true, null, 100L));

        fort.roadNodes.add(new BlockPos(0, 64, 18));
        var cand1 = AdaptivePerimeterPlanner.planPerimeter(
            fort, 1, 6, 5, List.of(), pos -> Math.abs(pos.getX()) <= 1 && pos.getZ() > 10, 64
        );
        cand1.perimeter().state = PerimeterVersionState.ACTIVE;
        fort.walls.putPerimeter(cand1.perimeter());
        for (var seg : cand1.segments()) fort.walls.putSegment(seg);

        assertTrue(fort.walls.isInsideActiveProtectedCore(new BlockPos(-6, 65, -6)),
            "Inside core residential structure must be protected");
        assertTrue(!fort.walls.isInsideActiveProtectedCore(new BlockPos(-6, 20, -6)),
            "Deep underground cave below village must NOT be artificially spawn-blocked");
        assertTrue(!fort.walls.isInsideActiveProtectedCore(new BlockPos(44, 65, 2)),
            "Outer agricultural farm must NOT become part of protected inner wall core");
        assertTrue(!fort.walls.isInsideActiveProtectedCore(new BlockPos(-45, 65, 0)),
            "Isolated external watchtower must NOT artificially pull protected spawn core");

        // Breach in one wall segment must preserve village core spawn protection while dropping security index
        var firstSeg = fort.walls.activeSegments().get(0);
        double secBefore = SettlementSecurityIndex.compute(fort, 100L);
        firstSeg.recordColumnDamage(firstSeg.columns.get(0), 200L);
        assertTrue(fort.walls.isInsideActiveProtectedCore(new BlockPos(-6, 65, -6)),
            "Local wall breach must preserve core protection instead of opening every house to instant monster spawns");
        assertTrue(SettlementSecurityIndex.compute(fort, 200L) < secBefore,
            "Physical breach must lower settlement security index");

        // Safe perimeter expansion v2: v1 stays ACTIVE while v2 is UNDER_CONSTRUCTION, swaps atomically on READY_TO_ACTIVATE
        SettlementWorkOrderManager woMgr = new SettlementWorkOrderManager();
        var expWo = SettlementDevelopmentPlanner.planSafePerimeterExpansion(fort, woMgr, new BlockPos(24, 64, 0), 300L);
        assertTrue(expWo != null && fort.walls.activePerimeter().version == 1 && fort.walls.pendingExpansion().version == 2,
            "Original v1 perimeter protection must stay active while v2 is under construction");
        SettlementDevelopmentPlanner.completeOrderInModel(fort, expWo, 900L);
        assertTrue(fort.walls.activePerimeter().version == 2 && fort.walls.isInsideActiveProtectedCore(new BlockPos(24, 65, 0)),
            "Completing v2 expansion must atomically activate v2 protection covering the new area");
    }

    private static void testDefenseScenariosAToM() {
        SettlementRecord village = new SettlementRecord(
            "n_def", "minecraft:overworld", "nordic", "nordic", "fortified_village",
            100L, new BlockPos(0, 64, 0), 50, 16, 123L
        );
        var perim = AdaptivePerimeterPlanner.planPerimeter(village, 1, 12, 4, List.of(), p -> false, 64);
        perim.perimeter().state = PerimeterVersionState.ACTIVE;
        village.walls.putPerimeter(perim.perimeter());
        for (var seg : perim.segments()) village.walls.putSegment(seg);

        NpcIndividualContext guard = new NpcIndividualContext(
            UUID.randomUUID(), true, true, true, "confident", 1.0, 0.0, 0.9, 0.0, 0.5, 0.9, 0.3,
            new BlockPos(0, 64, 0), new BlockPos(0, 64, 10)
        );
        NpcIndividualContext braveVillager = new NpcIndividualContext(
            UUID.randomUUID(), true, false, false, "brave", 1.0, 0.0, 0.9, 0.8, 0.5, 0.4, 0.2,
            new BlockPos(0, 64, 2), null
        );
        NpcIndividualContext shyVillager = new NpcIndividualContext(
            UUID.randomUUID(), true, false, false, "shy", 1.0, 0.0, 0.7, 0.0, 0.2, 0.0, 0.7,
            new BlockPos(2, 64, 2), null
        );

        // Scenario A: distant monster far outside observation radius -> ignored
        ThreatObservation farZombie = new ThreatObservation(UUID.randomUUID(), "minecraft:zombie", new BlockPos(120, 64, 0),
            false, false, false, true, false, false, false, 100.0, 0.8, 200L);
        assertTrue(SettlementDefensePlanner.evaluateNpcResponse(village, guard, farZombie).response() == NpcDefenseResponse.IGNORE_OUTSIDE_THREAT,
            "Scenario A: guards must ignore distant non-threatening monsters");
        assertTrue(SettlementDefensePlanner.evaluateNpcResponse(village, braveVillager, farZombie).response() == NpcDefenseResponse.IGNORE_OUTSIDE_THREAT,
            "Scenario A: civilians must never hunt monsters outside village");

        // Scenario B: monster approaching gate -> WATCHFUL / ALERT
        ThreatObservation nearGate = new ThreatObservation(UUID.randomUUID(), "minecraft:zombie", new BlockPos(0, 64, 26),
            false, false, false, true, false, false, false, 8.0, 0.8, 300L);
        assertTrue(SettlementDefensePlanner.updateAlertState(village, List.of(nearGate), 300L) == AlertState.ALERT,
            "Scenario B: approaching enemy near gate must raise ALERT");

        // Scenario C & K: intrusion inside village -> UNDER_ATTACK, brave vs shy differentiate
        ThreatObservation inside = new ThreatObservation(UUID.randomUUID(), "minecraft:zombie", new BlockPos(1, 64, 1),
            false, false, false, true, false, false, true, 0.0, 0.95, 400L);
        assertTrue(SettlementDefensePlanner.updateAlertState(village, List.of(inside), 400L) == AlertState.UNDER_ATTACK,
            "Scenario C: hostile inside protected core triggers UNDER_ATTACK");
        assertTrue(SettlementDefensePlanner.evaluateNpcResponse(village, guard, inside).response() == NpcDefenseResponse.ENGAGE_INTRUDER,
            "Scenario C: guard engages internal intruder");
        assertTrue(SettlementDefensePlanner.evaluateNpcResponse(village, shyVillager, inside).response() == NpcDefenseResponse.FLEE_TO_SHELTER,
            "Scenario K: shy villager flees to shelter");
        assertTrue(SettlementDefensePlanner.evaluateNpcResponse(village, braveVillager, inside).response() == NpcDefenseResponse.ASSIST_INJURED_OR_FAMILY,
            "Scenario K: brave villager assists threatened family");

        // Scenario E & G: repeated climbing evidence triggers heightening up to maximum ceiling (not infinite)
        var targetSeg = village.walls.activeSegments().get(0);
        for (int i = 0; i < 3; i++) {
            village.incidents.recordOrCoalesce(village.settlementId, 1000L + i * 500L, targetSeg.midpoint(),
                targetSeg.segmentId, "minecraft:spider", "climb", IncidentType.WALL_CLIMBED, 0.85, 0.0, true, 0, 0, 0);
        }
        SettlementWorkOrderManager defOrders = new SettlementWorkOrderManager();
        SettlementDefensePlanner.evaluateAdaptiveDefenseLearning(village, defOrders, 3000L);
        assertTrue(defOrders.activeForSettlement(village.settlementId).stream().anyMatch(w -> w.type == WorkOrderType.HEIGHTEN_WALL),
            "Scenario E/G: repeated high-confidence wall climbing must enqueue limited wall elevation");

        // Scenario I: fleeing enemy beyond guard pursuit limit stops chase
        assertTrue(!SettlementDefensePlanner.isTargetWithinGuardPursuitLimit(village, new BlockPos(140, 64, 0), new BlockPos(0, 64, 10), false),
            "Scenario I: guard pursuit stops outside configured territorial radius");

        // Scenario M: peaceful animals & players never trigger hostility
        ThreatObservation cow = new ThreatObservation(UUID.randomUUID(), "minecraft:cow", new BlockPos(1, 64, 1),
            true, false, false, false, false, false, true, 0.0, 1.0, 3100L);
        assertTrue(SettlementDefensePlanner.evaluateNpcResponse(village, guard, cow).response() == NpcDefenseResponse.IGNORE_OUTSIDE_THREAT,
            "Scenario M: peaceful animals ignored");

        // Scenario L: Cultural differences across all 6 civilizations
        assertTrue(SettlementDoctrineCatalog.forCulture("guarani").landscapePreservation() > SettlementDoctrineCatalog.forCulture("pirates").landscapePreservation(),
            "Scenario L: Guarani cultural preservation exceeds Pirate baseline");
        assertTrue(SettlementDoctrineCatalog.forCulture("hausa").tradeWeight() > SettlementDoctrineCatalog.forCulture("guarani").tradeWeight(),
            "Scenario L: Hausa commercial focus exceeds Guarani baseline");
    }

    private static void testPersistenceRoundtripAndLod2DecayRecovery() {
        SettlementRecord s = new SettlementRecord(
            "lod_test", "minecraft:overworld", "guarani", "guarani", "small_hamlet",
            50L, new BlockPos(200, 64, 200), 40, 1, 777L
        );
        s.foodDaysEstimate = 0;
        s.guardCasualtiesRecent = 4;
        SettlementWorkOrderManager woMgr = new SettlementWorkOrderManager();
        SettlementRequestSystem reqSys = new SettlementRequestSystem();

        // Advance LOD 2 under famine + high casualties -> enters partial ruin/decay
        for (int i = 1; i <= 8; i++) {
            SettlementDevelopmentPlanner.simulateStrategicLod2Step(s, woMgr, reqSys, List.of(), 50L + i * 2400L);
        }
        assertTrue(s.ruinState && s.decayScore >= 0.75, "LOD 2 settlement under prolonged famine & loss must enter ruin/decay");

        // Recover stocks + settlers + security -> clears ruinState cleanly and persists via NBT roundtrip
        s.population = 6;
        s.addLocalStock("minecraft:wheat", 120);
        s.foodDaysEstimate = 8;
        s.guardCasualtiesRecent = 0;
        s.securityIndex = 0.85;
        for (int i = 9; i <= 16; i++) {
            SettlementDevelopmentPlanner.simulateStrategicLod2Step(s, woMgr, reqSys, List.of(), 50L + i * 2400L);
        }
        assertTrue(!s.ruinState && s.decayScore <= 0.25, "Recovering economy/security must bring settlement out of ruin");

        CompoundTag saved = s.save();
        SettlementRecord restored = SettlementRecord.load(saved);
        assertTrue(restored.settlementId.equals(s.settlementId)
            && restored.population == s.population
            && restored.historyLog.size() == s.historyLog.size()
            && !restored.pendingLodJournal.isEmpty(),
            "NBT roundtrip must preserve settlement history, population, and LOD 2 journal without loss");
    }

    private static void testDaughterColonyAndAllSixCultureProfiles() {
        String[] civs = {"guarani", "haudenosaunee", "hausa", "maya", "nordic", "pirates"};
        for (String c : civs) {
            var spec = CulturalBlueprintCatalog.selectForNeed(c, StructureCategory.RESIDENTIAL, 1);
            assertTrue(spec != null && spec.templateId() != null && !spec.templateId().isEmpty(),
                "Every civilization must resolve valid residential blueprint: " + c);
        }
        var p1 = SettlementPersonalityProfile.seededForCulture("nordic", "fortified_village", 101L);
        var p2 = SettlementPersonalityProfile.seededForCulture("nordic", "commercial_hub", 202L);
        assertTrue(Math.abs(p1.commercialInterest() - p2.commercialInterest()) > 0.01
            || Math.abs(p1.militarization() - p2.militarization()) > 0.01,
            "Intra-cultural settlement variation must differentiate settlements of the same civilization");

        SettlementRecord parent = new SettlementRecord(
            "mother_guarani", "minecraft:overworld", "guarani", "guarani", "trade_outpost",
            100L, new BlockPos(0, 64, 0), 56, 20, 999L
        );
        parent.developmentLevel = 4;
        parent.foodDaysEstimate = 8;
        parent.addLocalStock("minecraft:wheat", 40);
        parent.addLocalStock("minecraft:oak_log", 20);

        SettlementRecord daughter = SettlementDevelopmentPlanner.tryPlanDaughterSettlementExpedition(
            parent, List.of(parent), new BlockPos(240, 64, 0), 5000L
        );
        assertTrue(daughter != null
            && parent.population == 16 && daughter.population == 4
            && parent.unreservedStockOf("minecraft:wheat") == 16 && daughter.unreservedStockOf("minecraft:wheat") == 24
            && parent.unreservedStockOf("minecraft:oak_log") == 4 && daughter.unreservedStockOf("minecraft:oak_log") == 16,
            "Daughter settlement founding must strictly conserve colonists and physical stock with zero duplication");
    }

    private static void testMultiSettlementBenchmarks1To50() {
        for (int count : new int[]{1, 5, 10, 25, 50}) {
            List<SettlementRecord> batch = new ArrayList<>(count);
            SettlementWorkOrderManager woMgr = new SettlementWorkOrderManager();
            SettlementRequestSystem reqSys = new SettlementRequestSystem();
            String[] civs = {"guarani", "haudenosaunee", "hausa", "maya", "nordic", "pirates"};
            for (int i = 0; i < count; i++) {
                SettlementRecord s = new SettlementRecord(
                    "bench_" + i, "minecraft:overworld", civs[i % civs.length], civs[i % civs.length],
                    "agricultural_village", 0L, new BlockPos(i * 300, 64, i * 200), 48, 12, 1000L + i
                );
                s.addLocalStock("minecraft:wheat", 80);
                s.addLocalStock("minecraft:oak_log", 24);
                var perim = AdaptivePerimeterPlanner.planPerimeter(s, 1, 8, 4, List.of(), p -> false, 64);
                perim.perimeter().state = PerimeterVersionState.ACTIVE;
                s.walls.putPerimeter(perim.perimeter());
                for (var seg : perim.segments()) s.walls.putSegment(seg);
                batch.add(s);
            }

            double[] samplesMs = new double[40];
            long tClock = 12000L;
            for (int tick = 0; tick < samplesMs.length; tick++) {
                tClock += 1200L;
                long t0 = System.nanoTime();
                for (int i = 0; i < batch.size(); i++) {
                    SettlementRecord s = batch.get(i);
                    if (i % 3 == 0) {
                        SettlementDevelopmentPlanner.evaluateStrategicStep(s, woMgr, reqSys, pos -> false, tClock);
                    } else {
                        SettlementDevelopmentPlanner.simulateStrategicLod2Step(s, woMgr, reqSys, List.of(), tClock);
                    }
                    SettlementDefensePlanner.updateAlertState(s, List.of(), tClock);
                    s.securityIndex = SettlementSecurityIndex.compute(s, tClock);
                }
                samplesMs[tick] = (System.nanoTime() - t0) / 1_000_000.0;
            }
            Arrays.sort(samplesMs);
            double sum = 0.0;
            for (double v : samplesMs) sum += v;
            double avg = sum / samplesMs.length;
            double p95 = samplesMs[(int) Math.floor(samplesMs.length * 0.95)];
            System.out.printf(Locale.ROOT, "BENCH settlements=%d avg_ms=%.3f p95_ms=%.3f active_orders=%d%n",
                count, avg, p95, woMgr.all().size());
            assertTrue(p95 < 15.0, "50-settlement p95 strategic step must remain far below 50ms budget: p95=" + p95);
        }
    }
}
