package dev.arandu.tribes.living;

import dev.arandu.tribes.living.SettlementEnums.AlertState;

/**
 * Composite settlement security index driven strictly by real physical perimeter state,
 * guard sector coverage, gate readiness, watchtower detection, and recent incident outcomes.
 * Never grants artificial invulnerability.
 */
public final class SettlementSecurityIndex {
    private SettlementSecurityIndex() {}

    public static double compute(SettlementRecord s, long nowTick) {
        SettlementDoctrineCatalog.DoctrineSettings doc = SettlementDoctrineCatalog.forDoctrine(s.defenseDoctrine);
        double wallIntegrity = s.walls.activePerimeter() != null ? s.walls.averageWallIntegrity() : 0.45;
        int desiredGuards = Math.max(1, SettlementNeedsEvaluator.desiredGuardCount(s, doc));
        double guardCoverage = Math.min(1.0, s.activeGuardIds.size() / (double) desiredGuards);
        if (!s.defensivePosts.isEmpty()) {
            long coveredPosts = s.defensivePosts.values().stream().filter(p -> p.assignedGuardId() != null).count();
            guardCoverage = guardCoverage * 0.6 + (coveredPosts / (double) s.defensivePosts.size()) * 0.4;
        }
        double gateSecurity = s.gateNodes.isEmpty()
            ? (s.walls.activePerimeter() != null ? 0.70 : 0.50)
            : Math.min(1.0, 0.50 + 0.50 * (s.defensivePosts.values().stream().filter(SettlementRecord.DefensivePostRecord::gatePost).count() > 0 ? 1.0 : 0.3));
        double threatDetection = Math.min(1.0, 0.35 + s.watchtowers.size() * 0.18 + (s.activeGuardIds.isEmpty() ? 0.0 : 0.20));
        double threatPressure = s.incidents.settlementThreatPressure(nowTick);
        double recentDefenseSuccess = Math.max(0.0, 1.0 - threatPressure * 0.85 - s.guardCasualtiesRecent * 0.15);
        double emergencyReadiness = s.alertState == AlertState.BREACHED || s.alertState == AlertState.EMERGENCY ? 0.35 : 0.85;

        double raw = wallIntegrity * 0.25
            + guardCoverage * 0.25
            + gateSecurity * 0.15
            + threatDetection * 0.10
            + recentDefenseSuccess * 0.15
            + emergencyReadiness * 0.10;
        return Math.max(0.0, Math.min(1.0, raw));
    }
}
