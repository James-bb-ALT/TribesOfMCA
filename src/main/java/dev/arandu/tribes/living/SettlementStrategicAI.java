package dev.arandu.tribes.living;

import dev.arandu.tribes.living.SettlementEnums.*;

import java.util.*;

/**
 * Utility AI deciding settlement strategic priorities with mandatory prerequisite checks,
 * emergency freezes, cultural/personality weighting, and cost sensitivity.
 */
public final class SettlementStrategicAI {
    public record DecisionCandidate(
        WorkOrderType orderType,
        NeedType sourceNeed,
        double utilityScore,
        boolean allowedByPrerequisites,
        String reason
    ) {}

    private SettlementStrategicAI() {}

    public static List<DecisionCandidate> rankActions(
        SettlementRecord s,
        Map<NeedType, SettlementNeedsEvaluator.NeedAssessment> needs
    ) {
        SettlementDoctrineCatalog.CultureConfig cfg = SettlementDoctrineCatalog.forCulture(s.civilizationId);
        List<DecisionCandidate> list = new ArrayList<>();

        boolean starving = needs.get(NeedType.FOOD).triggered() && s.foodDaysEstimate <= 1;
        boolean underThreatFreeze = s.alertState.freezesCosmeticProjects();
        boolean breached = s.alertState == AlertState.BREACHED || s.walls.activeSegments().stream().anyMatch(SettlementWallRegistry.WallSegment::hasPhysicalBreach);

        // 1. Breached wall repair (strict emergency priority)
        if (breached) {
            list.add(new DecisionCandidate(WorkOrderType.REPAIR_WALL, NeedType.SECURITY,
                140.0 + (underThreatFreeze ? 40.0 : 0.0), true, "Brecha fisica detectada no perimetro"));
        }

        // 2. Structure repairs when any structure damaged
        boolean anyDamagedStructure = s.structures.all().stream().anyMatch(st -> !st.damagedBlocks.isEmpty());
        if (anyDamagedStructure) {
            list.add(new DecisionCandidate(WorkOrderType.REPAIR_STRUCTURE, NeedType.SECURITY,
                88.0 * s.personality.prudence(), true, "Estrutura danificada requer reparo por blueprint"));
        }

        // 3. Guard recruitment / equipping
        var guardNeed = needs.get(NeedType.GUARDS);
        if (guardNeed.triggered()) {
            double util = score(guardNeed.severity(), cfg.doctrineSettings().guardRatioPerResident() * 3.0,
                1.2, s.personality.militarization(), 85.0, s.ruinState ? 30.0 : 10.0);
            list.add(new DecisionCandidate(WorkOrderType.RECRUIT_GUARD, NeedType.GUARDS,
                util, s.population > 3, guardNeed.summary()));
        }

        // 4. Urgent food production / farm before prestige buildings
        var foodNeed = needs.get(NeedType.FOOD);
        if (foodNeed.triggered() && !underThreatFreeze) {
            double util = score(Math.max(0.45, foodNeed.severity()), 1.15, 1.35, s.personality.prudence(), 95.0, 12.0);
            list.add(new DecisionCandidate(WorkOrderType.BUILD_STRUCTURE, NeedType.FOOD,
                util, true, "Seguranca alimentar insuficiente: " + foodNeed.summary()));
        }

        // 5. Housing & perimeter expansion (blocked while starving or actively breached)
        var housing = needs.get(NeedType.HOUSING);
        var urgentHousing = needs.get(NeedType.HOUSING_URGENT);
        if ((housing.triggered() || urgentHousing.triggered()) && !underThreatFreeze && !s.ruinState) {
            double sev = urgentHousing.triggered() ? 0.95 : Math.max(0.40, housing.severity());
            double util = score(sev, cfg.growthWeight(), 1.15, s.personality.communityPriority(), 82.0, starving ? 45.0 : 14.0);
            boolean prereqOk = !starving;
            list.add(new DecisionCandidate(WorkOrderType.BUILD_STRUCTURE, NeedType.HOUSING,
                util, prereqOk, "Demanda habitacional: " + housing.summary()));
        }

        // 6. Storage / Warehouse expansion
        var storage = needs.get(NeedType.STORAGE);
        if (storage.triggered() && !underThreatFreeze && !starving && !s.ruinState) {
            double util = score(storage.severity(), cfg.tradeWeight(), 1.0, s.personality.economicDevelopment(), 72.0, 15.0);
            list.add(new DecisionCandidate(WorkOrderType.BUILD_STRUCTURE, NeedType.STORAGE,
                util, true, "Armazem acima do limiar: " + storage.summary()));
        }

        // 7. Production workshop
        var prod = needs.get(NeedType.PRODUCTION);
        if (prod.triggered() && !underThreatFreeze && !starving && !s.ruinState) {
            double util = score(prod.severity(), cfg.growthWeight(), 0.95, s.personality.economicDevelopment(), 68.0, 16.0);
            list.add(new DecisionCandidate(WorkOrderType.BUILD_STRUCTURE, NeedType.PRODUCTION,
                util, true, "Demanda produtiva: " + prod.summary()));
        }

        // 8. Road / Lighting infrastructure maintenance
        var infra = needs.get(NeedType.INFRASTRUCTURE);
        if (infra.triggered() && !underThreatFreeze) {
            double util = score(infra.severity(), 0.85, 0.90, s.personality.discipline(), 58.0, 8.0);
            list.add(new DecisionCandidate(s.roadDefectScore >= s.darkSpotRatio ? WorkOrderType.REPAIR_ROAD : WorkOrderType.INSTALL_LIGHTING,
                NeedType.INFRASTRUCTURE, util, !starving, infra.summary()));
        }

        // 9. Landscaping (frozen under attack/emergency/starvation)
        var land = needs.get(NeedType.LANDSCAPING);
        if (land.triggered() && !underThreatFreeze && !starving && !s.ruinState) {
            double util = score(land.severity(), cfg.landscapePreservation(), 0.75, s.personality.environmentalPreservation(), 54.0, 6.0);
            list.add(new DecisionCandidate(WorkOrderType.PLANT_TREE, NeedType.LANDSCAPING,
                util, true, land.summary()));
        }

        // 10. Adaptive wall elevation / watchtowers
        var sec = needs.get(NeedType.SECURITY);
        if (sec.triggered() && s.incidents.settlementThreatPressure(s.lastSimulatedTick) >= 0.45) {
            double util = score(sec.severity(), cfg.doctrineSettings().towerInvestmentWeight(), 1.15,
                s.personality.prudence(), 78.0, 18.0);
            list.add(new DecisionCandidate(WorkOrderType.BUILD_WATCHTOWER, NeedType.SECURITY,
                util, !s.ruinState, "Reforco defensivo por setor vulneravel"));
        }

        // 11. Naval dock expansion when harbor is saturated
        var naval = needs.get(NeedType.NAVAL_INFRASTRUCTURE);
        if (naval.triggered() && !underThreatFreeze && !starving && !s.ruinState) {
            double util = score(naval.severity(), cfg.tradeWeight(), 0.95, s.personality.commercialInterest(), 66.0, 14.0);
            list.add(new DecisionCandidate(WorkOrderType.BUILD_DOCK, NeedType.NAVAL_INFRASTRUCTURE,
                util, s.hasWaterAccess, "Infraestrutura portuaria insuficiente"));
        }

        list.sort(Comparator.comparingDouble(DecisionCandidate::utilityScore).reversed());
        return list;
    }

    private static double score(
        double severity,
        double culturalPref,
        double strategicImp,
        double personalityMod,
        double expectedBenefit,
        double costPenalty
    ) {
        return severity * Math.max(0.2, culturalPref) * strategicImp * (0.55 + personalityMod * 0.65) * expectedBenefit - costPenalty;
    }
}
