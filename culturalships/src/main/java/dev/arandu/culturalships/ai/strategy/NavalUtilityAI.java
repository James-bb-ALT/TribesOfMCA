package dev.arandu.culturalships.ai.strategy;

import dev.arandu.culturalships.ai.model.CaptainPersonality;
import dev.arandu.culturalships.ai.model.NavalMissionType;
import dev.arandu.culturalships.ai.model.NavigabilityProfile;
import dev.arandu.culturalships.ai.model.NavigationClass;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Utility AI mission scorer with hard mandatory gatekeeping separated cleanly from
 * normalized preference evaluation and per-captain personality multipliers.
 */
public final class NavalUtilityAI {
    public record MissionContext(
        CulturalNavalProfile culturalProfile,
        NavigabilityProfile vesselProfile,
        CaptainPersonality captainPersonality,
        double shipCondition,
        boolean hasWaterAccess,
        int availableCrew,
        int minRequiredCrew,
        double settlementFoodUrgency,       // [0..1] (1 = hungry, needs fishing/food)
        double settlementTradeDemand,       // [0..1] (1 = high surplus/deficit trade opportunity)
        double knownThreatLevel,            // [0..1]
        boolean hasKnownTradePartner,
        boolean hasKnownFishingGround,
        boolean diplomacyAllowsTrade,
        boolean militaryAuthorized,
        boolean settlementHasWarriors,
        boolean hasActiveEscortNeed,
        boolean colonizationAuthorized,
        double estimatedDistanceBlocks,
        boolean destinationNavigable
    ) {
    }

    public record ScoredMission(
        NavalMissionType type,
        double score,
        String rejectionReason
    ) {
        public boolean eligible() {
            return this.rejectionReason.isEmpty() && this.score > 0.0;
        }
    }

    private NavalUtilityAI() {
    }

    public static List<ScoredMission> evaluateAll(MissionContext ctx) {
        List<ScoredMission> candidates = new ArrayList<>();
        for (NavalMissionType type : NavalMissionType.values()) {
            if (type == NavalMissionType.RETURN_HOME) {
                continue;
            }
            candidates.add(scoreMission(type, ctx));
        }
        candidates.sort(Comparator.comparingDouble(ScoredMission::score).reversed());
        return candidates;
    }

    public static ScoredMission scoreMission(NavalMissionType type, MissionContext ctx) {
        // 1. HARD MANDATORY REQUIREMENTS (never bypassed by high score!)
        if (!ctx.hasWaterAccess() || !ctx.destinationNavigable()) {
            return new ScoredMission(type, 0.0, "NO_NAVIGABLE_WATER");
        }
        if (ctx.availableCrew() < Math.max(1, ctx.minRequiredCrew())) {
            return new ScoredMission(type, 0.0, "INSUFFICIENT_CREW");
        }
        if (ctx.shipCondition() < 0.25 && type != NavalMissionType.REPAIR_AND_RESUPPLY) {
            return new ScoredMission(type, 0.0, "HULL_NEEDS_REPAIR");
        }

        switch (type) {
            case FISHING -> {
                if (ctx.vesselProfile().hullLength() > 11.5) {
                    return new ScoredMission(type, 0.0, "VESSEL_TOO_LARGE_FOR_FISHING");
                }
            }
            case RIVER_TRADE, RIVER_TRANSPORT -> {
                if (!ctx.culturalProfile().preferredNavigation().contains(NavigationClass.RIVER)
                    && !ctx.culturalProfile().preferredNavigation().contains(NavigationClass.SHALLOW_RIVER)) {
                    return new ScoredMission(type, 0.0, "CULTURE_AVOIDS_RIVER");
                }
                if (ctx.vesselProfile().navigationClass() == NavigationClass.OPEN_OCEAN) {
                    return new ScoredMission(type, 0.0, "OPEN_OCEAN_HULL_EXCLUDED_FROM_RIVER_TASK");
                }
                if (type == NavalMissionType.RIVER_TRADE && (!ctx.hasKnownTradePartner() || !ctx.diplomacyAllowsTrade())) {
                    return new ScoredMission(type, 0.0, "NO_AUTHORIZED_TRADE_PARTNER");
                }
            }
            case COASTAL_TRADE, OCEAN_TRADE -> {
                if (!ctx.hasKnownTradePartner() || !ctx.diplomacyAllowsTrade()) {
                    return new ScoredMission(type, 0.0, "NO_AUTHORIZED_TRADE_PARTNER");
                }
                if (type == NavalMissionType.OCEAN_TRADE && ctx.vesselProfile().navigationClass().tierRank() < NavigationClass.COASTAL.tierRank()) {
                    return new ScoredMission(type, 0.0, "CANOE_NOT_SEAWORTHY_FOR_OCEAN_TRADE");
                }
            }
            case PIRATE_CRUISE, NAVAL_INTERCEPTION -> {
                if (!ctx.culturalProfile().piracyEnabled()) {
                    return new ScoredMission(type, 0.0, "PIRACY_DISABLED_FOR_CULTURE");
                }
                if (ctx.vesselProfile().hullLength() < 6.0) {
                    return new ScoredMission(type, 0.0, "DINGHY_UNSUITABLE_FOR_PIRATE_CRUISE");
                }
            }
            case MILITARY_TRANSPORT, COASTAL_RAID -> {
                if (!ctx.militaryAuthorized() || !ctx.settlementHasWarriors()) {
                    return new ScoredMission(type, 0.0, "NO_POLITICAL_WAR_AUTHORIZATION_OR_WARRIORS");
                }
                if (ctx.vesselProfile().hullLength() < 6.2) {
                    return new ScoredMission(type, 0.0, "TOO_SMALL_FOR_WAR_PARTY");
                }
            }
            case SETTLEMENT_EXPEDITION -> {
                if (!ctx.colonizationAuthorized() || !ctx.culturalProfile().colonizationEnabled()) {
                    return new ScoredMission(type, 0.0, "COLONIZATION_DISABLED");
                }
                if (ctx.vesselProfile().navigationClass().tierRank() < NavigationClass.COASTAL.tierRank()) {
                    return new ScoredMission(type, 0.0, "NEEDS_SEAWORTHY_COLONIST_HULL");
                }
            }
            case CONVOY_ESCORT -> {
                if (!ctx.hasActiveEscortNeed() || !ctx.culturalProfile().merchantEscortEnabled()) {
                    return new ScoredMission(type, 0.0, "NO_ESCORT_DEMAND");
                }
            }
            case DIPLOMATIC_TRAVEL -> {
                if (!ctx.hasKnownTradePartner()) {
                    return new ScoredMission(type, 0.0, "NO_KNOWN_FOREIGN_SETTLEMENT");
                }
            }
            case REPAIR_AND_RESUPPLY -> {
                if (ctx.shipCondition() >= 0.85) {
                    return new ScoredMission(type, 0.0, "HULL_ALREADY_HEALTHY");
                }
            }
            default -> {
            }
        }

        double culturalPref = clamp01(ctx.culturalProfile().missionWeight(type) / 55.0);
        if (type == NavalMissionType.REPAIR_AND_RESUPPLY && ctx.shipCondition() < 0.65) {
            culturalPref = 1.0;
        } else if (culturalPref <= 0.0) {
            return new ScoredMission(type, 0.0, "ZERO_CULTURAL_WEIGHT");
        }

        // 2. NORMALIZED MULTIPLICATIVE SCORING VARIABLES [0..1]
        double demand = switch (type) {
            case FISHING -> clamp01(0.35 + ctx.settlementFoodUrgency() * 0.65);
            case RIVER_TRADE, COASTAL_TRADE, OCEAN_TRADE -> clamp01(0.30 + ctx.settlementTradeDemand() * 0.70);
            case DEFENSIVE_PATROL, CONVOY_ESCORT -> clamp01(0.25 + ctx.knownThreatLevel() * 0.75 + (ctx.hasActiveEscortNeed() ? 0.35 : 0.0));
            case REPAIR_AND_RESUPPLY -> clamp01(1.0 - ctx.shipCondition());
            case PIRATE_CRUISE, NAVAL_INTERCEPTION -> 0.85;
            case MILITARY_TRANSPORT, COASTAL_RAID -> 0.80;
            default -> 0.55;
        };

        double shipSuitability = computeShipSuitability(type, ctx.vesselProfile());
        double crewReadiness = clamp01((double) ctx.availableCrew() / Math.max(1, ctx.minRequiredCrew() + 2));
        double geoSuitability = ctx.culturalProfile().preferredNavigation().contains(ctx.vesselProfile().navigationClass()) ? 1.0 : 0.65;
        double dipPerm = (type == NavalMissionType.COASTAL_RAID && !ctx.militaryAuthorized()) ? 0.0 : 1.0;
        double expectedBenefit = computeExpectedBenefit(type, ctx.vesselProfile(), ctx.captainPersonality());

        double normDist = clamp01(ctx.estimatedDistanceBlocks() / 900.0);
        double travelCost = 0.08 + normDist * 0.28;
        double riskTolerance = ctx.captainPersonality() != null ? ctx.captainPersonality().riskTolerance() : 0.5;
        double threatCost = ctx.knownThreatLevel() * ctx.culturalProfile().riskAversionFactor() * (1.25 - 0.65 * riskTolerance) * 0.42;
        double opCost = ctx.vesselProfile().hullLength() > 11.0 ? 0.08 : 0.03;

        // Cautious merchant defers high-risk distant runs unless escorted or low risk
        if (type.isCargoMission() && ctx.knownThreatLevel() > 0.72 && riskTolerance < 0.45) {
            return new ScoredMission(type, 0.0, "TOO_DANGEROUS_FOR_CAUTIOUS_MERCHANT");
        }

        double positiveProduct = culturalPref * demand * shipSuitability * crewReadiness * geoSuitability * dipPerm * expectedBenefit;
        double costDamping = Math.max(0.15, 1.0 - (travelCost + threatCost + opCost));
        double utility = positiveProduct * costDamping;
        return new ScoredMission(type, Math.max(0.0, utility), "");
    }

    private static double computeShipSuitability(NavalMissionType type, NavigabilityProfile p) {
        return switch (type) {
            case FISHING -> p.hullLength() <= 5.5 ? 1.0 : (p.hullLength() <= 8.0 ? 0.72 : 0.40);
            case RIVER_TRADE, COASTAL_TRADE, OCEAN_TRADE, RESOURCE_TRANSPORT ->
                clamp01(0.45 + (p.hullWidth() / 4.2) * 0.55);
            case EXPLORATION, PASSENGER_TRANSPORT, DIPLOMATIC_TRAVEL ->
                clamp01(0.50 + (p.maximumSpeed() / 36.0) * 0.50);
            case PIRATE_CRUISE, NAVAL_INTERCEPTION, DEFENSIVE_PATROL, CONVOY_ESCORT ->
                clamp01(0.45 + (p.propulsionType().hasSails() ? 0.35 : 0.15) + (p.maximumSpeed() / 40.0) * 0.25);
            case MILITARY_TRANSPORT, COASTAL_RAID, SETTLEMENT_EXPEDITION ->
                clamp01(0.40 + (p.hullLength() / 14.0) * 0.60);
            default -> 0.75;
        };
    }

    private static double computeExpectedBenefit(NavalMissionType type, NavigabilityProfile p, CaptainPersonality pers) {
        double boost = 1.0;
        if (pers != null) {
            if (type.isCargoMission()) boost += 0.25 * pers.mercantileInterest();
            if (type == NavalMissionType.EXPLORATION) boost += 0.30 * pers.curiosity();
            if (type.isHostileMission()) boost += 0.25 * pers.courage() + 0.15 * pers.ambition();
            if (type == NavalMissionType.FISHING) boost += 0.20 * pers.experience();
        }
        return clamp01(0.65 * boost);
    }

    private static double clamp01(double v) {
        return Math.max(0.0, Math.min(1.0, v));
    }
}
