package dev.arandu.culturalships.ai.professions;

import dev.arandu.culturalships.ai.model.NavigationClass;
import dev.arandu.culturalships.ai.strategy.CulturalNavalProfile;
import dev.arandu.culturalships.ai.strategy.NavalSettlementRecord;
import dev.arandu.culturalships.ai.strategy.NavalVesselRecord;

import java.util.*;

/**
 * Computes realistic cultural naval workforce quotas driven strictly by geography (water access),
 * settlement population, active vessels, berths, and cultural maritime vs overland focus (Sections 15-17).
 * Inland settlements receive 0 naval professions; small villages do not spawn unnecessary dockworkers or sailmakers.
 */
public final class NavalWorkforcePlanner {
    private NavalWorkforcePlanner() {
    }

    public static Map<NavalProfession, Integer> computeDesiredDemand(
        NavalSettlementRecord settlement,
        Collection<NavalVesselRecord> settlementVessels,
        int activeBerths
    ) {
        if (settlement == null || !settlement.hasWaterAccess() || settlement.population() <= 1) {
            return Map.of(); // Inland settlement or tiny outpost -> zero naval workforce demand
        }

        String civ = CulturalNavalProfile.normalizeCultureKey(settlement.civilizationId());
        CulturalNavalProfile cul = CulturalNavalProfile.builtInDefaults().getOrDefault(civ, CulturalNavalProfile.builtInDefaults().get("guarani"));
        int pop = settlement.population();
        int vessels = settlementVessels != null ? settlementVessels.size() : settlement.activeVesselCount();
        int canoes = 0;
        int largeShips = 0;
        int sailedShips = 0;

        if (settlementVessels != null) {
            for (NavalVesselRecord v : settlementVessels) {
                if (v.operationalStatus().isTerminal()) continue;
                VesselCrewRequirements req = VesselCrewRequirements.forShipType(v.shipTypeId(), v.missionType());
                boolean sailed = req.captainQualifications().contains(NavalQualification.SAIL_OPERATION);
                if (sailed) {
                    sailedShips++;
                } else {
                    canoes++;
                }
                if (req.minimumCrew() >= 2 && (req.requiresBoatswain() || sailed)) {
                    largeShips++;
                }
            }
        }
        if (vessels == 0 && settlement.activeVesselCount() > 0) {
            canoes = settlement.activeVesselCount();
        }

        boolean cultureUsesSails = "nordic".equals(civ) || "pirate".equals(civ)
            || cul.preferredNavigation().contains(NavigationClass.OPEN_OCEAN)
            || sailedShips > 0;
        boolean coastalOrOcean = settlement.maxWaterwayClass().tierRank() >= NavigationClass.COASTAL.tierRank();

        // Cap total settlement naval ratio respecting overland/village keeper floor
        int keeperFloor = Math.min(Math.max(1, pop / 4), cul.minVillageKeeperFloor());
        int maxMaritimeWorkers = Math.max(0, pop - keeperFloor);
        if (maxMaritimeWorkers == 0) {
            return Map.of();
        }

        EnumMap<NavalProfession, Integer> quota = new EnumMap<>(NavalProfession.class);
        List<NavalProfessionProfile> profiles = NavalProfessionRegistry.forCulture(civ);

        // Compute normalized target pool across eligible professions for this settlement
        int vesselDemand = Math.max(vessels * 2 + 1, canoes * 2 + largeShips * 3);
        int targetPool = Math.min(maxMaritimeWorkers, Math.max(vesselDemand, (int) Math.ceil(pop * 0.48)));
        if (vessels == 0 && activeBerths == 0) {
            // Waterfront settlement with no built boats yet: just starter fishermen / builder / canoeist
            targetPool = Math.min(maxMaritimeWorkers, Math.max(1, pop / 4));
        }

        int totalWeight = 0;
        List<NavalProfessionProfile> eligible = new ArrayList<>();
        for (NavalProfessionProfile p : profiles) {
            if (pop < p.minimumPopulation()) {
                continue;
            }
            if (p.requiresSailedVessels() && !cultureUsesSails) {
                continue; // Never assign SAILMAKER / SAILOR / MARITIME_MERCHANT to strictly paddle-only cultures
            }
            if (p.baseProfession() == NavalProfession.DOCKWORKER && activeBerths < 2 && largeShips == 0 && canoes < 3) {
                continue; // Small single-canoe village needs zero specialized dockworkers (Section 6.11)
            }
            if (p.baseProfession() == NavalProfession.SAILMAKER && sailedShips < 1 && pop < 12) {
                continue;
            }
            if (p.baseProfession() == NavalProfession.MARITIME_MERCHANT && !coastalOrOcean && !cultureUsesSails) {
                continue;
            }
            if (!p.eligibleShipClasses().contains(settlement.maxWaterwayClass())
                && p.baseProfession() == NavalProfession.SHIPWRIGHT && !cultureUsesSails) {
                continue;
            }
            eligible.add(p);
            totalWeight += Math.max(1, p.workforceWeight());
        }

        if (eligible.isEmpty() || totalWeight <= 0) {
            return Map.of();
        }

        int allocated = 0;
        for (NavalProfessionProfile prof : eligible) {
            if (allocated >= targetPool) {
                break;
            }
            int raw = (int) Math.floor((double) targetPool * prof.workforceWeight() / totalWeight);
            // Guarantee baseline artisan/role presence when thresholds explicitly trigger
            if (raw == 0 && allocated < targetPool) {
                if (prof.baseProfession() == NavalProfession.FISHERMAN && pop >= 4) raw = 1;
                else if (prof.baseProfession() == NavalProfession.CANOEIST && canoes > 0) raw = 1;
                else if (prof.baseProfession() == NavalProfession.SHIPWRIGHT && (largeShips >= 1 || sailedShips >= 1) && pop >= 6) raw = 1;
                else if (prof.baseProfession() == NavalProfession.CANOE_BUILDER && canoes >= 2 && pop >= 6) raw = 1;
                else if (prof.baseProfession() == NavalProfession.RIVER_MERCHANT && vessels >= 1 && ("hausa".equals(civ) || "haudenosaunee".equals(civ))) raw = 1;
            }
            int capped = Math.min(prof.maximumPerSettlement(), Math.min(targetPool - allocated, raw));
            if (capped > 0) {
                quota.merge(prof.baseProfession(), capped, Integer::sum);
                allocated += capped;
            }
        }

        // Fill remaining target slots proportionally by top cultural weight
        int safety = 0;
        while (allocated < targetPool && safety++ < 32) {
            boolean added = false;
            for (NavalProfessionProfile prof : eligible) {
                if (allocated >= targetPool) break;
                int cur = quota.getOrDefault(prof.baseProfession(), 0);
                if (cur < prof.maximumPerSettlement()) {
                    quota.put(prof.baseProfession(), cur + 1);
                    allocated++;
                    added = true;
                }
            }
            if (!added) break;
        }
        return Collections.unmodifiableMap(quota);
    }

    /**
     * Evaluate whether a citizen can be safely promoted to captain or boatswain based on experience & hierarchy,
     * rather than converting every sailor or pirate indiscriminately.
     */
    public static boolean eligibleForCaptainPromotion(NavalCareerProfile profile, String civId) {
        if (profile == null || !profile.isAdult()) {
            return false;
        }
        if (profile.permanentProfession().isCaptainProfession()) {
            return true;
        }
        int navLvl = Math.max(
            profile.skills().level(NavalSkillComponent.Skill.RIVER_NAVIGATION),
            Math.max(profile.skills().level(NavalSkillComponent.Skill.COASTAL_NAVIGATION), profile.skills().level(NavalSkillComponent.Skill.OCEAN_NAVIGATION))
        );
        int leadLvl = profile.skills().level(NavalSkillComponent.Skill.LEADERSHIP);
        int sailOrRow = Math.max(profile.skills().level(NavalSkillComponent.Skill.SAIL_OPERATION), profile.skills().level(NavalSkillComponent.Skill.ROWING));
        if ("pirate".equals(CulturalNavalProfile.normalizeCultureKey(civId))) {
            return (leadLvl >= 2 || navLvl >= 3) && profile.loyalty() >= 0.55 && profile.hasQualification(NavalQualification.NAVAL_COMBAT);
        }
        return (leadLvl >= 2 || navLvl >= 3 || sailOrRow >= 3) && profile.loyalty() >= 0.50;
    }

    public static boolean isSailedVesselId(String id) {
        if (id == null) {
            return false;
        }
        return id.contains("sloop") || id.contains("schooner") || id.contains("brig")
            || id.contains("frigate") || id.contains("galleon") || id.contains("knarr")
            || id.contains("longship") || id.contains("karvi") || id.contains("snekkja")
            || id.contains("drakkar") || id.contains("cog") || id.contains("caravel")
            || id.contains("dhow");
    }
}
