package dev.arandu.culturalships.ai.professions;

import dev.arandu.culturalships.ai.model.CrewRole;
import dev.arandu.culturalships.ai.model.NavalMissionType;
import dev.arandu.culturalships.ai.model.NavigationClass;
import dev.arandu.culturalships.ai.strategy.NavalVesselRecord;

/**
 * Grants persistent experience strictly for completed authentic actions with mission/receipt deduplication.
 * Sitting idle aboard a vessel never awards passive experience.
 */
public final class NavalExperienceTracker {
    private NavalExperienceTracker() {
    }

    public enum ActionOutcome {
        FISHING_CATCH,
        VOYAGE_COMPLETED,
        DOCKING_MANEUVER,
        TRADE_COMPLETED,
        PASSENGER_TRANSPORT_COMPLETED,
        ROUTE_DISCOVERED,
        VESSEL_REPAIRED,
        VESSEL_CONSTRUCTED,
        NAVAL_ENGAGEMENT,
        MISSION_COMMANDED
    }

    public static boolean awardAction(
        NavalCareerProfile profile,
        ActionOutcome outcome,
        @org.jetbrains.annotations.Nullable NavalVesselRecord vessel,
        NavigationClass waterway,
        String uniqueReceiptKey,
        int units,
        long nowTick
    ) {
        if (profile == null || outcome == null || units <= 0) {
            return false;
        }
        if (!profile.markReceiptIfNew(uniqueReceiptKey)) {
            return false;
        }

        NavalSkillComponent skills = profile.skills();
        boolean isSailed = vessel != null && (vessel.shipTypeId().contains("sloop") || vessel.shipTypeId().contains("schooner")
            || vessel.shipTypeId().contains("brig") || vessel.shipTypeId().contains("frigate") || vessel.shipTypeId().contains("galleon")
            || vessel.shipTypeId().contains("knarr") || vessel.shipTypeId().contains("longship") || vessel.shipTypeId().contains("karvi")
            || vessel.shipTypeId().contains("snekkja") || vessel.shipTypeId().contains("drakkar") || vessel.shipTypeId().contains("cog")
            || vessel.shipTypeId().contains("caravel") || vessel.shipTypeId().contains("dhow"));

        switch (outcome) {
            case FISHING_CATCH -> {
                skills.addXp(NavalSkillComponent.Skill.FISHING, Math.min(80, 18 + units * 4));
                skills.addXp(NavalSkillComponent.Skill.ROWING, isSailed ? 4 : 10);
                if (skills.level(NavalSkillComponent.Skill.FISHING) >= 2) {
                    profile.grantQualification(NavalQualification.FISHING, nowTick, "pesca");
                }
            }
            case VOYAGE_COMPLETED -> {
                NavalSkillComponent.Skill navSkill = switch (waterway != null ? waterway : NavigationClass.RIVER) {
                    case OPEN_OCEAN -> NavalSkillComponent.Skill.OCEAN_NAVIGATION;
                    case COASTAL -> NavalSkillComponent.Skill.COASTAL_NAVIGATION;
                    default -> NavalSkillComponent.Skill.RIVER_NAVIGATION;
                };
                int base = Math.min(75, 16 + units);
                skills.addXp(navSkill, base);
                skills.addXp(isSailed ? NavalSkillComponent.Skill.SAIL_OPERATION : NavalSkillComponent.Skill.ROWING, Math.max(8, base / 2));
                if (isSailed && skills.level(NavalSkillComponent.Skill.SAIL_OPERATION) >= 2) {
                    profile.grantQualification(NavalQualification.SAIL_OPERATION, nowTick, "viagem_vela");
                }
                if (skills.level(NavalSkillComponent.Skill.COASTAL_NAVIGATION) >= 2) {
                    profile.grantQualification(NavalQualification.COASTAL_NAVIGATION, nowTick, "viagem_costeira");
                }
                if (skills.level(NavalSkillComponent.Skill.OCEAN_NAVIGATION) >= 3) {
                    profile.grantQualification(NavalQualification.OCEAN_NAVIGATION, nowTick, "viagem_oceanica");
                }
            }
            case DOCKING_MANEUVER -> {
                skills.addXp(NavalSkillComponent.Skill.LEADERSHIP, 12);
                skills.addXp(isSailed ? NavalSkillComponent.Skill.SAIL_OPERATION : NavalSkillComponent.Skill.ROWING, 12);
            }
            case TRADE_COMPLETED -> {
                int xp = Math.min(85, 22 + units * 2);
                skills.addXp(NavalSkillComponent.Skill.CARGO_HANDLING, xp);
                skills.addXp(NavalSkillComponent.Skill.RIVER_NAVIGATION, xp / 3);
                if (skills.level(NavalSkillComponent.Skill.CARGO_HANDLING) >= 2) {
                    profile.grantQualification(NavalQualification.NAVAL_TRADE, nowTick, "comercio");
                    profile.grantQualification(NavalQualification.CARGO_HANDLING, nowTick, "comercio");
                }
            }
            case PASSENGER_TRANSPORT_COMPLETED -> {
                skills.addXp(NavalSkillComponent.Skill.ROWING, 20);
                skills.addXp(NavalSkillComponent.Skill.RIVER_NAVIGATION, 18);
                profile.grantQualification(NavalQualification.CANOE_OPERATION, nowTick, "transporte");
            }
            case ROUTE_DISCOVERED -> {
                skills.addXp(NavalSkillComponent.Skill.COASTAL_NAVIGATION, 28);
                skills.addXp(NavalSkillComponent.Skill.OCEAN_NAVIGATION, 18);
                if (skills.level(NavalSkillComponent.Skill.COASTAL_NAVIGATION) >= 2) {
                    profile.grantQualification(NavalQualification.COASTAL_NAVIGATION, nowTick, "exploracao");
                }
            }
            case VESSEL_REPAIRED -> {
                int xp = Math.min(70, 15 + units * 2);
                skills.addXp(NavalSkillComponent.Skill.SHIPBUILDING, xp);
                profile.grantQualification(NavalQualification.SHIP_REPAIR, nowTick, "reparo");
            }
            case VESSEL_CONSTRUCTED -> {
                skills.addXp(NavalSkillComponent.Skill.SHIPBUILDING, Math.min(120, 45 + units * 5));
                if (skills.level(NavalSkillComponent.Skill.SHIPBUILDING) >= 2) {
                    profile.grantQualification(NavalQualification.SHIP_CONSTRUCTION, nowTick, "estaleiro");
                }
            }
            case NAVAL_ENGAGEMENT -> {
                if (profile.isAdult()) {
                    skills.addXp(NavalSkillComponent.Skill.NAVAL_COMBAT, 26 + Math.min(30, units * 4));
                    profile.grantQualification(NavalQualification.NAVAL_COMBAT, nowTick, "combate_naval");
                }
            }
            case MISSION_COMMANDED -> {
                skills.addXp(NavalSkillComponent.Skill.LEADERSHIP, 22 + Math.min(25, units * 3));
                if (profile.isAdult() && skills.level(NavalSkillComponent.Skill.LEADERSHIP) >= 3) {
                    profile.grantQualification(NavalQualification.NAVAL_COMMAND, nowTick, "comando");
                }
                if (profile.isAdult() && skills.level(NavalSkillComponent.Skill.LEADERSHIP) >= 4) {
                    profile.grantQualification(NavalQualification.FLEET_COMMAND, nowTick, "frota");
                }
            }
        }
        profile.setLastActivityTick(nowTick);
        return true;
    }

    public static void awardMissionCompletionForCrew(
        NavalProfessionManager manager,
        NavalVesselRecord vessel,
        NavigationClass waterway,
        long nowTick
    ) {
        if (manager == null || vessel == null || vessel.missionType() == null) {
            return;
        }
        String missionId = vessel.currentMissionId() != null ? vessel.currentMissionId().toString() : "m@" + vessel.stateEnteredTick();
        int routeUnits = Math.max(8, (int) Math.round(vessel.totalRouteBlocks() * 0.25));
        NavalMissionType mt = vessel.missionType();

        for (var entry : vessel.crewIds().entrySet()) {
            CrewRole role = entry.getValue();
            if (role == null || !role.countsAsWorkingCrew()) {
                continue; // Passengers never farm sailor XP merely sitting aboard
            }
            NavalCareerProfile prof = manager.getProfile(entry.getKey());
            if (prof == null) {
                continue;
            }
            awardAction(prof, ActionOutcome.VOYAGE_COMPLETED, vessel, waterway, missionId + ":voyage:" + prof.npcId(), routeUnits, nowTick);
            if (role.isDriverSeat()) {
                awardAction(prof, ActionOutcome.DOCKING_MANEUVER, vessel, waterway, missionId + ":dock:" + prof.npcId(), 1, nowTick);
                awardAction(prof, ActionOutcome.MISSION_COMMANDED, vessel, waterway, missionId + ":cmd:" + prof.npcId(), Math.max(1, vessel.crewIds().size()), nowTick);
            }
            if (mt == NavalMissionType.PASSENGER_TRANSPORT && role != CrewRole.PASSENGER) {
                awardAction(prof, ActionOutcome.PASSENGER_TRANSPORT_COMPLETED, vessel, waterway, missionId + ":pax:" + prof.npcId(), 1, nowTick);
            }
            if (mt == NavalMissionType.EXPLORATION && (role == CrewRole.EXPLORER || role == CrewRole.NAVIGATOR || role.isDriverSeat())) {
                awardAction(prof, ActionOutcome.ROUTE_DISCOVERED, vessel, waterway, missionId + ":expl:" + prof.npcId(), 1, nowTick);
            }
            // Also grant supervised training progress on live voyage completion
            manager.progressTrainingFromPractice(prof, nowTick, 180);
        }
    }
}
