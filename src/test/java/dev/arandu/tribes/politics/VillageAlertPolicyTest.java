package dev.arandu.tribes.politics;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

/**
 * Verifies curfew watch timing, breach alert classification, player defense credit,
 * gate guard stance reactions, and en_us / pt_br localization keys.
 */
public final class VillageAlertPolicyTest {
    static void check(boolean cond, String msg) {
        if (!cond) throw new AssertionError(msg);
    }

    public static void main(String[] args) throws Exception {
        check(!VillageAlertPolicy.isNightCurfew(6000L), "Noon is not curfew");
        check(VillageAlertPolicy.isNightCurfew(13000L), "Night is curfew");
        check(VillageAlertPolicy.classifyThreat(true, 6000L) == VillageAlertPolicy.AlertKind.BREACH_ALERT,
            "Hostile inside wall triggers BREACH_ALERT");
        check(VillageAlertPolicy.classifyThreat(false, 12600L) == VillageAlertPolicy.AlertKind.CURFEW_WATCH,
            "Sunset without monsters triggers CURFEW_WATCH");
        check(VillageAlertPolicy.classifyThreat(false, 6000L) == VillageAlertPolicy.AlertKind.ALL_CLEAR,
            "Day without monsters is ALL_CLEAR");

        var d1 = VillageAlertPolicy.evaluateDefenseCredit(3, true);
        var d2 = VillageAlertPolicy.evaluateDefenseCredit(4, true);
        check(d1.newStanding() == 4 && !d1.milestoneReached(), "4th kill is normal defense");
        check(d2.newStanding() == 5 && d2.milestoneReached() && d2.trustBonus() == 5,
            "5th kill inside wall triggers milestone");

        CommunityLedger ledger = new CommunityLedger();
        UUID cap = UUID.randomUUID(), a1 = UUID.randomUUID(), a2 = UUID.randomUUID(), player = UUID.randomUUID();
        ledger.found(cap, List.of(a1, a2), "tribesofmca:nordic", 100L, false);
        check(ledger.recordDefenseAction(a1, player, d2.trustBonus(), 200L), "Defense action recorded");
        check(ledger.socialBond(a1, player).trust == d2.trustBonus(), "Villager trust increased");

        String en = Files.readString(Path.of("src/main/resources/assets/tribesofmca/lang/en_us.json"));
        String pt = Files.readString(Path.of("src/main/resources/assets/tribesofmca/lang/pt_br.json"));
        for (String c : List.of("haudenosaunee", "hausa", "nordic", "guarani")) {
            String key = VillageAlertPolicy.curfewMessageKey("tribesofmca:" + c);
            check(en.contains("\"" + key + "\"") && pt.contains("\"" + key + "\""), "Missing curfew key: " + key);
        }
        for (var st : CommunityLedger.Stance.values()) {
            for (boolean night : new boolean[]{false, true}) {
                String gkey = VillageAlertPolicy.gateReactionKey(st, night);
                check(en.contains("\"" + gkey + "\"") && pt.contains("\"" + gkey + "\""), "Missing gate key: " + gkey);
            }
        }
        for (String k : List.of("message.tribesofmca.village.breach_alert",
            "message.tribesofmca.village.defense_thanks",
            "message.tribesofmca.village.defense_hero")) {
            check(en.contains("\"" + k + "\"") && pt.contains("\"" + k + "\""), "Missing alert key: " + k);
        }

        System.out.println("VillageAlertPolicyTest: curfew, breach alerts, defense credit, gate watch and lang keys OK");
    }
}
