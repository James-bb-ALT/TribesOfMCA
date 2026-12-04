package dev.arandu.tribes.living;

import dev.arandu.tribes.living.SettlementEnums.NeedType;

import java.util.*;

/**
 * Hysteresis-enabled continuous need evaluator based on configurable cultural thresholds.
 * Prevents flip-flopping projects near boundary ratios (e.g. 85% trigger / 70% release).
 */
public final class SettlementNeedsEvaluator {
    public record NeedAssessment(
        NeedType need,
        boolean triggered,
        double severity,
        String summary
    ) {}

    private SettlementNeedsEvaluator() {}

    public static Map<NeedType, NeedAssessment> evaluateAll(SettlementRecord s) {
        SettlementDoctrineCatalog.CultureConfig cfg = SettlementDoctrineCatalog.forCulture(s.civilizationId);
        SettlementDoctrineCatalog.GrowthThresholds th = cfg.thresholds();
        SettlementDoctrineCatalog.DoctrineSettings doc = SettlementDoctrineCatalog.forDoctrine(s.defenseDoctrine);

        Map<NeedType, NeedAssessment> out = new EnumMap<>(NeedType.class);

        // 1. Housing & urgent housing with hysteresis (85% start / 70% release; 95% urgent)
        double occ = s.population / (double) Math.max(1, s.residentialCapacity());
        boolean wasHousing = s.activeHysteresisNeeds.contains(NeedType.HOUSING);
        boolean housingActive = wasHousing ? occ >= th.housingReleaseRatio() : occ >= th.housingTriggerRatio();
        updateHysteresis(s, NeedType.HOUSING, housingActive);
        double housingSev = clamp01((occ - th.housingReleaseRatio()) / 0.35);
        out.put(NeedType.HOUSING, new NeedAssessment(NeedType.HOUSING, housingActive, housingSev,
            String.format(Locale.ROOT, "Ocupacao %.0f%% (%d/%d)", occ * 100.0, s.population, s.residentialCapacity())));

        boolean urgentHousing = occ >= th.housingUrgentRatio();
        out.put(NeedType.HOUSING_URGENT, new NeedAssessment(NeedType.HOUSING_URGENT, urgentHousing,
            urgentHousing ? clamp01((occ - 0.88) / 0.25) : 0.0, "Superlotacao " + s.population + "/" + s.residentialCapacity()));

        // 2. Food reserve (3 days trigger, 5 days release)
        boolean wasFood = s.activeHysteresisNeeds.contains(NeedType.FOOD);
        boolean foodActive = wasFood ? s.foodDaysEstimate < th.foodDaysRelease() : s.foodDaysEstimate < th.foodDaysTrigger();
        updateHysteresis(s, NeedType.FOOD, foodActive);
        double foodSev = foodActive ? clamp01((th.foodDaysRelease() - s.foodDaysEstimate) / (double) Math.max(1, th.foodDaysRelease())) : 0.0;
        out.put(NeedType.FOOD, new NeedAssessment(NeedType.FOOD, foodActive, foodSev, "Reserva dias=" + s.foodDaysEstimate));

        // 3. Storage utilization (80% trigger / 65% release)
        double storOcc = s.totalStoredUnits() / (double) Math.max(64, s.structures.totalStorageCapacity());
        boolean wasStor = s.activeHysteresisNeeds.contains(NeedType.STORAGE);
        boolean storActive = wasStor ? storOcc >= th.storageReleaseRatio() : storOcc >= th.storageTriggerRatio();
        updateHysteresis(s, NeedType.STORAGE, storActive);
        out.put(NeedType.STORAGE, new NeedAssessment(NeedType.STORAGE, storActive, clamp01(storOcc), "Armazenamento=" + Math.round(storOcc * 100) + "%"));

        // 4. Production workshops when population & materials grow relative to existing workshops
        long workshops = s.structures.countByCategory(SettlementStructureRegistry.StructureCategory.PRODUCTION);
        double desiredWorkshops = Math.max(1.0, s.population / 10.0);
        boolean prodActive = workshops < desiredWorkshops;
        out.put(NeedType.PRODUCTION, new NeedAssessment(NeedType.PRODUCTION, prodActive,
            prodActive ? clamp01((desiredWorkshops - workshops) / desiredWorkshops) : 0.0, "Oficinas=" + workshops));

        // 5. Infrastructure / roads & lighting
        boolean infraActive = s.roadDefectScore > 0.20 || s.darkSpotRatio > 0.25;
        out.put(NeedType.INFRASTRUCTURE, new NeedAssessment(NeedType.INFRASTRUCTURE, infraActive,
            clamp01(Math.max(s.roadDefectScore, s.darkSpotRatio)), "Infra defeitos=" + s.roadDefectScore));

        // 6. Cultural landscaping
        boolean landActive = s.landscapingDensity < th.landscapingTargetDensity() * 0.85;
        out.put(NeedType.LANDSCAPING, new NeedAssessment(NeedType.LANDSCAPING, landActive,
            landActive ? clamp01((th.landscapingTargetDensity() - s.landscapingDensity) / th.landscapingTargetDensity()) : 0.0,
            "Paisagismo=" + Math.round(s.landscapingDensity * 100) + "%"));

        // 7. Guards & security
        int desiredGuards = desiredGuardCount(s, doc);
        boolean guardsNeed = s.activeGuardIds.size() < desiredGuards || s.guardCasualtiesRecent > 0;
        double guardDeficit = Math.max(0.0, desiredGuards - s.activeGuardIds.size()) / (double) Math.max(1, desiredGuards);
        out.put(NeedType.GUARDS, new NeedAssessment(NeedType.GUARDS, guardsNeed, clamp01(guardDeficit + s.guardCasualtiesRecent * 0.25),
            "Guardas=" + s.activeGuardIds.size() + "/" + desiredGuards));

        double secNeedSev = clamp01((1.0 - s.securityIndex) * 0.7 + s.incidents.settlementThreatPressure(s.lastSimulatedTick) * 0.5);
        boolean secActive = s.securityIndex < 0.65 || s.alertState.severityRank >= 2;
        out.put(NeedType.SECURITY, new NeedAssessment(NeedType.SECURITY, secActive, secNeedSev, "Seguranca=" + String.format(Locale.ROOT, "%.2f", s.securityIndex)));

        // 8. Trade & Naval infrastructure
        boolean tradeActive = s.totalStoredUnits() > 36 || s.personality.commercialInterest() > 0.72;
        out.put(NeedType.TRADE, new NeedAssessment(NeedType.TRADE, tradeActive, tradeActive ? s.personality.commercialInterest() * 0.6 : 0.1, "Comercio"));

        boolean navalActive = s.hasWaterAccess && (s.orphanedShipsCount > 0 || (s.coastal && s.structures.countByCategory(SettlementStructureRegistry.StructureCategory.NAVAL) < 1));
        out.put(NeedType.NAVAL_INFRASTRUCTURE, new NeedAssessment(NeedType.NAVAL_INFRASTRUCTURE, navalActive,
            navalActive ? Math.min(1.0, 0.35 + s.orphanedShipsCount * 0.25) : 0.0, "Naval"));

        // 9. Expansion when growth is requested & inner perimeter lacks available room
        boolean expNeed = housingActive && s.walls.activePerimeter() != null && occ >= 0.85;
        out.put(NeedType.EXPANSION, new NeedAssessment(NeedType.EXPANSION, expNeed, expNeed ? 0.65 : 0.0, "Expansao"));

        return Collections.unmodifiableMap(out);
    }

    public static int desiredGuardCount(SettlementRecord s, SettlementDoctrineCatalog.DoctrineSettings doc) {
        if (s.population <= 2) return 0;
        int popDemand = (int) Math.floor(s.population * doc.guardRatioPerResident());
        int perimDemand = Math.max(0, s.walls.totalPerimeterLength() / 64);
        int gateDemand = Math.max(0, s.gateNodes.size() / 4);
        int towerDemand = s.watchtowers.size();
        int threatDemand = s.incidents.settlementThreatPressure(s.lastSimulatedTick) >= 0.40 ? 1 : 0;
        int raw = popDemand + Math.min(2, perimDemand) + Math.min(2, gateDemand) + Math.min(3, towerDemand) + threatDemand;
        // Preserve civil workforce floor: never convert more than maxGuardFractionOfAdults (~35-45% cap, >= 2 civilians left)
        int maxAllowed = Math.max(1, Math.min((int) Math.floor(s.population * doc.maxGuardFractionOfAdults()), s.population - 2));
        return Math.max(0, Math.min(maxAllowed, raw));
    }

    private static void updateHysteresis(SettlementRecord s, NeedType type, boolean active) {
        if (active) s.activeHysteresisNeeds.add(type);
        else s.activeHysteresisNeeds.remove(type);
    }

    private static double clamp01(double v) {
        return Math.max(0.0, Math.min(1.0, v));
    }
}
