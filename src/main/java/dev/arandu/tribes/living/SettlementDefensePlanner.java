package dev.arandu.tribes.living;

import dev.arandu.tribes.living.SettlementEnums.*;
import dev.arandu.tribes.living.SettlementIncidentMemory.DefenseIncident;
import dev.arandu.tribes.living.SettlementWallRegistry.WallSegment;
import net.minecraft.core.BlockPos;
import org.jetbrains.annotations.Nullable;

import java.util.*;

/**
 * Contextual territorial defense brain, hysteresis alert state machine, NPC individual response
 * modulation (bridging MCA personality + collective doctrine), and non-infinite adaptive learning.
 */
public final class SettlementDefensePlanner {
    public record ThreatObservation(
        UUID entityId,
        String entityTypeId,
        BlockPos pos,
        boolean peacefulOrAnimal,
        boolean neutralNotAttacking,
        boolean playerEntity,
        boolean hostileCapable,
        boolean climbingOrLeaping,
        boolean hordeSmasher,
        boolean insideProtectedCore,
        double distanceToBoundary,
        double confidence,
        long observedTick
    ) {}

    public record NpcIndividualContext(
        UUID npcId,
        boolean adult,
        boolean dedicatedGuard,
        boolean trainedMilitia,
        String mcaPersonalityId,
        double healthRatio,
        double fatigueRatio,
        double loyalty,
        double familyUnderThreat,
        double nearbyAlliesScore,
        double equipmentReadiness,
        double enemyThreatRatio,
        BlockPos npcPos,
        @Nullable BlockPos assignedPostPos
    ) {}

    public enum NpcDefenseResponse {
        IGNORE_OUTSIDE_THREAT,
        KEEP_ROUTINE_WATCHFUL,
        FLEE_TO_SHELTER,
        ASSIST_INJURED_OR_FAMILY,
        HOLD_DEFENSIVE_POST,
        ENGAGE_INTRUDER,
        EMERGENCY_MILITIA_DEFEND
    }

    public record IndividualDecision(NpcDefenseResponse response, double contextualAggression, boolean mayPursueBeyondWall) {}

    private static final long ALERT_HYSTERESIS_TICKS = 300L; // 15 seconds stability floor

    private SettlementDefensePlanner() {}

    /**
     * Mandatory strict territorial filters + contextual defensive aggression calculation.
     * Peaceful animals, non-hostile neutral mobs, players, and distant outside mobs never trigger pursuit.
     */
    public static IndividualDecision evaluateNpcResponse(
        SettlementRecord s,
        NpcIndividualContext npc,
        @Nullable ThreatObservation primaryThreat
    ) {
        if (primaryThreat == null || primaryThreat.peacefulOrAnimal() || primaryThreat.neutralNotAttacking() || primaryThreat.playerEntity()) {
            return new IndividualDecision(NpcDefenseResponse.IGNORE_OUTSIDE_THREAT, 0.0, false);
        }

        SettlementDoctrineCatalog.DoctrineSettings doc = SettlementDoctrineCatalog.forDoctrine(s.defenseDoctrine);
        boolean insideCore = primaryThreat.insideProtectedCore() || s.walls.isInsideActiveProtectedCore(primaryThreat.pos());
        double distFromCenter = Math.hypot(primaryThreat.pos().getX() - s.centerPos.getX(), primaryThreat.pos().getZ() - s.centerPos.getZ());
        boolean approachingGateOrWall = !insideCore && primaryThreat.distanceToBoundary() <= 14.0;
        boolean outsideAndFar = !insideCore && !approachingGateOrWall && distFromCenter > doc.observationRadius();

        // Mandatory rule: civilians never roam out hunting, and distant threats are ignored by guards
        if (!npc.dedicatedGuard() && !insideCore) {
            return new IndividualDecision(outsideAndFar ? NpcDefenseResponse.IGNORE_OUTSIDE_THREAT : NpcDefenseResponse.KEEP_ROUTINE_WATCHFUL, 0.0, false);
        }
        if (npc.dedicatedGuard() && outsideAndFar) {
            return new IndividualDecision(NpcDefenseResponse.IGNORE_OUTSIDE_THREAT, 0.0, false);
        }

        if (!npc.adult() || npc.healthRatio() < 0.25) {
            return new IndividualDecision(NpcDefenseResponse.FLEE_TO_SHELTER, 0.0, false);
        }

        PersonalityModifiers pm = personalityFromMca(npc.mcaPersonalityId());
        double threatLvl = Math.min(1.0, s.incidents.settlementThreatPressure(s.lastSimulatedTick) + (insideCore ? 0.35 : 0.15));
        double fear = npc.dedicatedGuard() ? Math.max(0.0, (1.0 - npc.healthRatio()) * 0.45) : Math.max(0.0, pm.prudence() * 0.55 - pm.courage() * 0.35);
        double injury = 1.0 - Math.max(0.0, Math.min(1.0, npc.healthRatio()));
        double training = npc.dedicatedGuard() ? 0.22 : (npc.trainedMilitia() ? 0.12 : 0.0);

        double raw = (s.personality.defensiveAggression() - 0.50) * 0.30
            + threatLvl * 0.25
            + pm.aggression() * 0.22
            + pm.courage() * 0.20
            + training
            + npc.loyalty() * 0.12
            + npc.equipmentReadiness() * 0.14
            + npc.nearbyAlliesScore() * 0.10
            + npc.familyUnderThreat() * 0.22
            - fear * 0.25
            - injury * 0.35
            - npc.fatigueRatio() * 0.12
            - npc.enemyThreatRatio() * 0.15;

        double agg = Math.max(0.0, Math.min(1.0, raw));

        if (npc.dedicatedGuard()) {
            // Disciplined guards hold critical posts against distant threats unless threat actually intrudes or nears gate
            if (!insideCore && pm.discipline() >= 0.70 && npc.assignedPostPos() != null
                && primaryThreat.pos().distSqr(npc.assignedPostPos()) > 10.0 * 10.0) {
                return new IndividualDecision(NpcDefenseResponse.HOLD_DEFENSIVE_POST, agg, false);
            }
            if (insideCore || approachingGateOrWall) {
                boolean assistEdgeCivilian = primaryThreat.distanceToBoundary() <= 8.0 && npc.familyUnderThreat() > 0.0;
                return new IndividualDecision(NpcDefenseResponse.ENGAGE_INTRUDER, agg, assistEdgeCivilian);
            }
            return new IndividualDecision(NpcDefenseResponse.HOLD_DEFENSIVE_POST, agg, false);
        }

        // Civilian reaction inside village walls during active breach/intrusion
        if (npc.familyUnderThreat() >= 0.5 && pm.altruism() >= 0.55 && agg >= 0.38) {
            return new IndividualDecision(NpcDefenseResponse.ASSIST_INJURED_OR_FAMILY, agg, false);
        }
        if (doc.civilianEmergencyDefense() && (npc.trainedMilitia() || (pm.courage() >= 0.65 && agg >= 0.58))
            && npc.npcPos().distSqr(primaryThreat.pos()) <= 10.0 * 10.0) {
            return new IndividualDecision(NpcDefenseResponse.EMERGENCY_MILITIA_DEFEND, agg, false);
        }
        return new IndividualDecision(NpcDefenseResponse.FLEE_TO_SHELTER, agg, false);
    }

    /** Guard patrol pursuit check: prevents endless chasing out into the wilderness. */
    public static boolean isTargetWithinGuardPursuitLimit(
        SettlementRecord s,
        BlockPos threatPos,
        @Nullable BlockPos guardPost,
        boolean protectingEdgeCivilian
    ) {
        SettlementDoctrineCatalog.DoctrineSettings doc = SettlementDoctrineCatalog.forDoctrine(s.defenseDoctrine);
        if (s.walls.isInsideActiveProtectedCore(threatPos)) return true;
        int limit = doc.guardPursuitLimitBlocks() + (protectingEdgeCivilian ? 8 : 0);
        BlockPos anchor = guardPost != null ? guardPost : s.centerPos;
        double distAnchor = Math.sqrt(anchor.distSqr(threatPos));
        double distCenter = Math.hypot(threatPos.getX() - s.centerPos.getX(), threatPos.getZ() - s.centerPos.getZ());
        return distAnchor <= limit && distCenter <= (s.administrativeRadius + limit);
    }

    /** Hysteresis-guarded collective alert state transition. */
    public static AlertState updateAlertState(
        SettlementRecord s,
        Collection<ThreatObservation> observations,
        long nowTick
    ) {
        boolean anyPhysicalBreach = s.walls.activeSegments().stream().anyMatch(WallSegment::hasPhysicalBreach);
        int insideHostiles = 0;
        int nearHostiles = 0;
        int outerHostiles = 0;

        for (ThreatObservation obs : observations) {
            if (obs.peacefulOrAnimal() || obs.neutralNotAttacking() || obs.playerEntity() || !obs.hostileCapable()) continue;
            if (obs.insideProtectedCore() || s.walls.isInsideActiveProtectedCore(obs.pos())) insideHostiles++;
            else if (obs.distanceToBoundary() <= 14.0) nearHostiles++;
            else outerHostiles++;
        }

        AlertState target;
        if (anyPhysicalBreach && (insideHostiles > 0 || nowTick - s.lastDefenseIncidentTick < 1200L)) {
            target = (insideHostiles >= 5 || s.guardCasualtiesRecent >= 2) ? AlertState.EMERGENCY : AlertState.BREACHED;
        } else if (insideHostiles >= 4 || s.guardCasualtiesRecent >= 2) {
            target = AlertState.EMERGENCY;
        } else if (insideHostiles > 0) {
            target = AlertState.UNDER_ATTACK;
        } else if (nearHostiles >= 3) {
            target = AlertState.DEFENSIVE;
        } else if (nearHostiles >= 1) {
            target = AlertState.ALERT;
        } else if (outerHostiles >= 1) {
            target = AlertState.WATCHFUL;
        } else if (s.alertState.severityRank >= 3 && nowTick - s.lastDefenseIncidentTick < 3600L) {
            target = AlertState.RECOVERY;
        } else {
            target = AlertState.PEACEFUL;
        }

        if (target.severityRank >= s.alertState.severityRank) {
            s.alertState = target;
            s.alertStateChangedTick = nowTick;
        } else if (nowTick - s.alertStateChangedTick >= ALERT_HYSTERESIS_TICKS) {
            s.alertState = target;
            s.alertStateChangedTick = nowTick;
        }
        return s.alertState;
    }

    /**
     * Evaluate historical evidence and enqueue non-duplicated defensive upgrades without vertical spam.
     */
    public static void evaluateAdaptiveDefenseLearning(
        SettlementRecord s,
        SettlementWorkOrderManager workOrders,
        long nowTick
    ) {
        SettlementDoctrineCatalog.DoctrineSettings doc = SettlementDoctrineCatalog.forDoctrine(s.defenseDoctrine);
        long fiveDays = 5L * 24000L;
        long sevenDays = 7L * 24000L;

        for (WallSegment seg : s.walls.activeSegments()) {
            seg.vulnerabilityScore = s.incidents.sectorVulnerabilityScore(seg.segmentId, nowTick);

            // 1. Confirmed breach -> urgent priority wall repair (preserve cultural block palette!)
            if (seg.hasPhysicalBreach()) {
                SettlementWorkOrder wo = new SettlementWorkOrder(
                    UUID.randomUUID(), s.settlementId, WorkOrderType.REPAIR_WALL,
                    "repair_wall:" + seg.segmentId, 95,
                    "Reparo urgente de brecha em " + seg.segmentId,
                    seg.midpoint(), new BlockPos(4, seg.expectedHeight, 4),
                    seg.expectedBlockId, 0, TraversalStrategy.LINEAR, nowTick
                );
                int missingBlocks = Math.max(1, seg.breachedColumns.size() * seg.expectedHeight);
                wo.requiredMaterials.put(seg.expectedBlockId, missingBlocks);
                wo.totalSteps = Math.max(1, seg.breachedColumns.size() * seg.expectedHeight);
                workOrders.enqueueIfAbsent(wo);
            }

            // 2. Repeated climbing/overtopping (>=3 confident events in 7 days) -> limited adaptive heightening / overhang
            if (doc.adaptiveWalls()
                && seg.expectedHeight < doc.maximumWallHeight()
                && seg.heightUpgradesApplied < 2
                && s.incidents.hadRepeatedClimbOrOvertopOnSegment(seg.segmentId, nowTick, sevenDays)) {
                int nextH = Math.min(doc.maximumWallHeight(), seg.expectedHeight + 2);
                SettlementWorkOrder wo = new SettlementWorkOrder(
                    UUID.randomUUID(), s.settlementId, WorkOrderType.HEIGHTEN_WALL,
                    "heighten_wall:" + seg.segmentId + ":h" + nextH, 76,
                    "Elevacao adaptativa de muralha apos escaladas confirmadas",
                    seg.midpoint(), new BlockPos(4, nextH, 4),
                    seg.expectedBlockId, 0, TraversalStrategy.LAYER_BASED, nowTick
                );
                int cols = Math.max(4, seg.columns.size());
                wo.requiredMaterials.put(seg.expectedBlockId, cols * (nextH - seg.expectedHeight));
                wo.totalSteps = cols;
                workOrders.enqueueIfAbsent(wo);
            }

            // 3. Repeated sector attacks (>=2 in 5 days) -> plan external/sector watchtower if none nearby
            int recentSector = s.incidents.countRecentOnSegment(seg.segmentId, null, nowTick, fiveDays);
            if (doc.externalWatchtowers() && recentSector >= 2 && s.watchtowers.size() < Math.max(2, s.population / 12)) {
                boolean hasNearbyTower = s.watchtowers.values().stream()
                    .anyMatch(wt -> wt.pos().distSqr(seg.midpoint()) <= 28.0 * 28.0);
                if (!hasNearbyTower) {
                    var towerSpec = CulturalBlueprintCatalog.selectForNeed(s.civilizationId, SettlementStructureRegistry.StructureCategory.DEFENSE, 1);
                    BlockPos pos = seg.midpoint().offset(0, 0, 2);
                    SettlementWorkOrder wtWo = new SettlementWorkOrder(
                        UUID.randomUUID(), s.settlementId, WorkOrderType.BUILD_WATCHTOWER,
                        "watchtower_sector:" + seg.segmentId, 74,
                        "Torre de vigia para cobrir setor com ataques recorrentes",
                        pos, new BlockPos(towerSpec.estimatedWidth(), towerSpec.estimatedHeight(), towerSpec.estimatedDepth()),
                        towerSpec.templateId(), 0, TraversalStrategy.LAYER_BASED, nowTick
                    );
                    wtWo.requiredMaterials.putAll(towerSpec.materialCost());
                    wtWo.totalSteps = 24;
                    workOrders.enqueueIfAbsent(wtWo);
                }
            }
        }
    }

    public record PersonalityModifiers(double aggression, double courage, double prudence, double discipline, double altruism) {}

    public static PersonalityModifiers personalityFromMca(String mcaPersonalityId) {
        if (mcaPersonalityId == null || mcaPersonalityId.isBlank()) {
            return new PersonalityModifiers(0.45, 0.50, 0.55, 0.55, 0.55);
        }
        String p = mcaPersonalityId.toLowerCase(Locale.ROOT);
        if (p.contains("athletic") || p.contains("confident") || p.contains("tough") || p.contains("brave")) {
            return new PersonalityModifiers(0.68, 0.80, 0.38, 0.72, 0.65);
        }
        if (p.contains("shy") || p.contains("fragile") || p.contains("timid") || p.contains("weak")) {
            return new PersonalityModifiers(0.18, 0.22, 0.85, 0.45, 0.48);
        }
        if (p.contains("greedy") || p.contains("selfish")) {
            return new PersonalityModifiers(0.42, 0.40, 0.70, 0.40, 0.20);
        }
        if (p.contains("friendly") || p.contains("peppy") || p.contains("generous")) {
            return new PersonalityModifiers(0.40, 0.55, 0.52, 0.60, 0.85);
        }
        return new PersonalityModifiers(0.48, 0.52, 0.55, 0.58, 0.58);
    }
}
