package dev.arandu.culturalships.ai.world;

import dev.arandu.culturalships.ai.strategy.CulturalNavalProfile;
import dev.arandu.culturalships.ai.strategy.NavalSettlementRecord;
import org.jetbrains.annotations.Nullable;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * Bridges TribesOfMCA diplomacy (`ALLIED`, `NEUTRAL`, `RIVAL`) and maintains fallback faction trust.
 * Explicitly separates accidental bumping incidents from intentional piracy/warfare.
 */
public final class NavalDiplomacyAdapter {
    public enum NavalStance {
        ALLIED,
        FRIENDLY,
        NEUTRAL,
        SUSPICIOUS,
        HOSTILE,
        AT_WAR
    }

    private final Map<String, Integer> localTrustMatrix = new HashMap<>();
    private final Map<String, Integer> collisionBumpCounts = new HashMap<>();
    private static volatile boolean bridgeChecked;
    private static volatile Method trustMethod;
    private static volatile Method militaryAuthMethod;

    public int getTrust(NavalSettlementRecord a, NavalSettlementRecord b) {
        if (a == null || b == null) {
            return 0;
        }
        if (a.settlementId().equals(b.settlementId())) {
            return 100;
        }
        if (a.communityUuid() != null && b.communityUuid() != null) {
            Integer tribesTrust = queryTribesTrust(a.communityUuid(), b.communityUuid());
            if (tribesTrust != null) {
                return tribesTrust;
            }
        }
        String pair = pairKey(a.civilizationId(), b.civilizationId());
        return this.localTrustMatrix.getOrDefault(pair, defaultPairTrust(a.civilizationId(), b.civilizationId()));
    }

    public NavalStance stanceBetween(NavalSettlementRecord a, NavalSettlementRecord b) {
        if (a == null || b == null) {
            return NavalStance.NEUTRAL;
        }
        if (a.civilizationId().equals(b.civilizationId()) && !"pirate".equals(a.civilizationId())) {
            return NavalStance.ALLIED;
        }
        if ("pirate".equals(b.civilizationId()) && !"pirate".equals(a.civilizationId())) {
            return getTrust(a, b) <= -30 ? NavalStance.HOSTILE : NavalStance.SUSPICIOUS;
        }
        int trust = getTrust(a, b);
        if (trust >= 50) return NavalStance.ALLIED;
        if (trust >= 15) return NavalStance.FRIENDLY;
        if (trust > -20) return NavalStance.NEUTRAL;
        if (trust > -50) return NavalStance.SUSPICIOUS;
        if (trust > -80) return NavalStance.HOSTILE;
        return NavalStance.AT_WAR;
    }

    public boolean allowsTrade(NavalSettlementRecord a, NavalSettlementRecord b) {
        NavalStance st = stanceBetween(a, b);
        return st == NavalStance.ALLIED || st == NavalStance.FRIENDLY || st == NavalStance.NEUTRAL;
    }

    public boolean isHostileTarget(String attackerCiv, @Nullable NavalSettlementRecord attackerHome, @Nullable NavalSettlementRecord victimHome, String victimCiv) {
        String normAtk = CulturalNavalProfile.normalizeCultureKey(attackerCiv);
        String normVic = CulturalNavalProfile.normalizeCultureKey(victimCiv);
        if ("pirate".equals(normAtk) && !"pirate".equals(normVic)) {
            return true;
        }
        if (attackerHome != null && victimHome != null) {
            NavalStance st = stanceBetween(attackerHome, victimHome);
            return st == NavalStance.HOSTILE || st == NavalStance.AT_WAR;
        }
        return false;
    }

    public boolean isMilitaryExpeditionAuthorized(NavalSettlementRecord attacker, NavalSettlementRecord target) {
        if (attacker == null || target == null || attacker.settlementId().equals(target.settlementId())) {
            return false;
        }
        if (attacker.communityUuid() != null && target.communityUuid() != null) {
            Boolean tribesAuth = queryTribesMilitaryAuth(attacker.communityUuid(), target.communityUuid());
            if (Boolean.TRUE.equals(tribesAuth)) {
                return true;
            }
        }
        NavalStance st = stanceBetween(attacker, target);
        return st == NavalStance.HOSTILE || st == NavalStance.AT_WAR;
    }

    /**
     * Record a minor navigation bump without instantly triggering war; only repeated intentional aggression escalates.
     */
    public void recordMinorBump(NavalSettlementRecord a, NavalSettlementRecord b) {
        if (a == null || b == null) {
            return;
        }
        String k = pairKey(a.settlementId(), b.settlementId());
        int bumps = this.collisionBumpCounts.merge(k, 1, Integer::sum);
        if (bumps >= 4) {
            adjustTrust(a, b, -5);
            this.collisionBumpCounts.put(k, 0);
        }
    }

    public void recordIntentionalAttackOrPiracy(NavalSettlementRecord victim, @Nullable NavalSettlementRecord aggressor, int trustDelta, long tick) {
        if (victim == null || aggressor == null) {
            return;
        }
        adjustTrust(victim, aggressor, -Math.abs(trustDelta));
        victim.triggerAlert(tick);
        if (victim.communityUuid() != null) {
            NavalEconomyAdapter.reportToTribes(
                victim.communityUuid(), victim.civilizationId(), "NAVAL_PIRATE_ATTACK",
                "aggressor=" + aggressor.civilizationId(), aggressor.communityUuid(), tick, Math.min(100, Math.abs(trustDelta) * 2)
            );
        }
    }

    public void adjustTrust(NavalSettlementRecord a, NavalSettlementRecord b, int delta) {
        String key = pairKey(a.civilizationId(), b.civilizationId());
        int cur = this.localTrustMatrix.getOrDefault(key, defaultPairTrust(a.civilizationId(), b.civilizationId()));
        this.localTrustMatrix.put(key, Math.max(-100, Math.min(100, cur + delta)));
    }

    public void clearLocalState() {
        this.localTrustMatrix.clear();
        this.collisionBumpCounts.clear();
    }

    private static int defaultPairTrust(String civA, String civB) {
        if (civA.equals(civB)) return 60;
        if ("pirate".equals(civA) || "pirate".equals(civB)) return -45;
        return 10;
    }

    private static String pairKey(String a, String b) {
        return a.compareTo(b) <= 0 ? a + "|" + b : b + "|" + a;
    }

    private static @Nullable Integer queryTribesTrust(UUID a, UUID b) {
        try {
            ensureBridge();
            if (trustMethod != null) {
                Object res = trustMethod.invoke(null, a, b);
                if (res instanceof Integer val) {
                    return val;
                }
            }
        } catch (ReflectiveOperationException | LinkageError ignored) {
        }
        return null;
    }

    private static @Nullable Boolean queryTribesMilitaryAuth(UUID a, UUID b) {
        try {
            ensureBridge();
            if (militaryAuthMethod != null) {
                Object res = militaryAuthMethod.invoke(null, a, b);
                if (res instanceof Boolean bVal) {
                    return bVal;
                }
            }
        } catch (ReflectiveOperationException | LinkageError ignored) {
        }
        return null;
    }

    private static void ensureBridge() throws ClassNotFoundException, NoSuchMethodException {
        if (!bridgeChecked) {
            bridgeChecked = true;
            Class<?> bridge = Class.forName("dev.arandu.tribes.naval.TribesNavalBridge");
            trustMethod = bridge.getMethod("diplomaticTrust", UUID.class, UUID.class);
            militaryAuthMethod = bridge.getMethod("isMilitaryAuthorized", UUID.class, UUID.class);
        }
    }
}
