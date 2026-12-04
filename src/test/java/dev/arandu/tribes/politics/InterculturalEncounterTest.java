package dev.arandu.tribes.politics;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

/**
 * Verifies all 30 pairwise intercultural traveler interactions, diplomatic stances,
 * and complete en_us / pt_br localization coverage.
 */
public final class InterculturalEncounterTest {
    static void check(boolean cond, String msg) {
        if (!cond) throw new AssertionError(msg);
    }

    public static void main(String[] args) throws Exception {
        List<String> cultures = new ArrayList<>(CultureCatalog.ids());
        check(cultures.size() == 6, "Expected 6 cultures");

        int pairCount = 0;
        var hostKeys = new HashSet<String>();
        var visitorKeys = new HashSet<String>();
        for (String v : cultures) {
            for (String h : cultures) {
                if (v.equals(h)) continue;
                pairCount++;
                for (var stance : CommunityLedger.Stance.values()) {
                    var script = InterculturalEncounterCatalog.resolve(v, h, stance, "welcome");
                    hostKeys.add(script.hostLineKey());
                    visitorKeys.add(script.visitorLineKey());
                    check(!script.hostLineKey().equals(script.visitorLineKey()), "Distinct host/visitor keys");
                }
            }
        }
        check(pairCount == 30, "Expected 30 ordered intercultural pairs");
        check(hostKeys.size() == 30 && visitorKeys.size() == 30, "Unique line key for every pair");

        List<String> expectedKeys = InterculturalEncounterCatalog.allExpectedLangKeys();
        String en = Files.readString(Path.of("src/main/resources/assets/tribesofmca/lang/en_us.json"));
        String pt = Files.readString(Path.of("src/main/resources/assets/tribesofmca/lang/pt_br.json"));
        for (String key : expectedKeys) {
            check(en.contains("\"" + key + "\""), "Missing key in en_us.json: " + key);
            check(pt.contains("\"" + key + "\""), "Missing key in pt_br.json: " + key);
        }
        check(en.contains("\"message.tribesofmca.encounter.line\"") && pt.contains("\"message.tribesofmca.encounter.line\""),
            "Missing encounter line wrapper key");

        System.out.println("InterculturalEncounterTest: 30 ordered pairs, 3 stances, and " + expectedKeys.size()
            + " localized dialogue keys OK");
    }
}
