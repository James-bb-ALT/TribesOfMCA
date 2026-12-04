package dev.arandu.tribes.politics;

/**
 * Pure rules for walled-village curfew timing, perimeter breach alerts,
 * gate guard stance checks, and player defense credit.
 */
public final class VillageAlertPolicy {
    public enum AlertKind { ALL_CLEAR, CURFEW_WATCH, BREACH_ALERT }

    public record DefenseOutcome(int newStanding, boolean milestoneReached, int trustBonus) {}

    private VillageAlertPolicy() {}

    /** Dusk/night curfew runs from 12500 (sunset) to 23500 (dawn). */
    public static boolean isNightCurfew(long dayTime) {
        long mod = Math.floorMod(dayTime, 24000L);
        return mod >= 12500L && mod < 23500L;
    }

    public static boolean isCurfewStartWindow(long dayTime) {
        long mod = Math.floorMod(dayTime, 24000L);
        return mod >= 12500L && mod <= 13000L;
    }

    public static AlertKind classifyThreat(boolean hasHostileInsideWall, long dayTime) {
        if (hasHostileInsideWall) return AlertKind.BREACH_ALERT;
        if (isCurfewStartWindow(dayTime)) return AlertKind.CURFEW_WATCH;
        return AlertKind.ALL_CLEAR;
    }

    public static DefenseOutcome evaluateDefenseCredit(int previousKills, boolean insideWallBounds) {
        int next = Math.max(0, previousKills) + 1;
        boolean milestone = next % 5 == 0;
        int trustGain = insideWallBounds ? 3 : 2;
        if (milestone) trustGain += 2;
        return new DefenseOutcome(next, milestone, trustGain);
    }

    public static String curfewMessageKey(String cultureId) {
        String shortName = InterculturalEncounterCatalog.shortName(cultureId);
        return switch (shortName) {
            case "haudenosaunee", "hausa", "nordic" -> "message.tribesofmca.village.curfew." + shortName;
            default -> "message.tribesofmca.village.curfew.default";
        };
    }

    public static String gateReactionKey(CommunityLedger.Stance stance, boolean isNight) {
        if (stance == CommunityLedger.Stance.ALLIED) {
            return isNight ? "message.tribesofmca.village.gate.ally_night" : "message.tribesofmca.village.gate.ally_day";
        }
        if (stance == CommunityLedger.Stance.RIVAL) {
            return isNight ? "message.tribesofmca.village.gate.rival_night" : "message.tribesofmca.village.gate.rival_day";
        }
        return isNight ? "message.tribesofmca.village.gate.neutral_night" : "message.tribesofmca.village.gate.neutral_day";
    }
}
