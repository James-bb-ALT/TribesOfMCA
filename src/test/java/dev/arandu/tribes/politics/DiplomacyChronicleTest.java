package dev.arandu.tribes.politics;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

/**
 * Verifies interactive emissary gift delivery, bilateral alliance ceiling preservation,
 * traveler visit chronicle logging, and en_us / pt_br localization keys.
 */
public final class DiplomacyChronicleTest {
    static void check(boolean cond, String msg) {
        if (!cond) throw new AssertionError(msg);
    }

    public static void main(String[] args) throws Exception {
        CommunityLedger ledger = new CommunityLedger();
        UUID capA = UUID.randomUUID(), capB = UUID.randomUUID();
        UUID a1 = UUID.randomUUID(), a2 = UUID.randomUUID();
        UUID b1 = UUID.randomUUID(), b2 = UUID.randomUUID();
        var comA = ledger.found(capA, List.of(a1, a2), "tribesofmca:guarani", 100L, false);
        var comB = ledger.found(capB, List.of(b1, b2), "tribesofmca:hausa", 100L, false);

        // Emissary gift of a Guarani prop to a Hausa community raises trust without bypassing treaty consent.
        var outcome = DiplomacyChronicle.deliverPropGift(ledger, capA, comB.id, "guarani_garden_pouch", 200L);
        check(outcome.delivered(), "Valid cultural prop gift should be delivered");
        check("tribesofmca:guarani".equals(outcome.donorCulture()), "Prop culture resolved to guarani");
        check(outcome.trust() == 15 && outcome.stance() == CommunityLedger.Stance.NEUTRAL,
            "First gift raises trust to 15 NEUTRAL");

        // Repeated gifts cap at 45 (below 50 ALLIED threshold) until bilateral offer/acceptance occurs.
        for (int i = 0; i < 4; i++) {
            outcome = DiplomacyChronicle.deliverPropGift(ledger, capA, comB.id, "guarani_garden_pouch", 300L + i * 20L);
        }
        check(outcome.trust() == 45 && outcome.stance() == CommunityLedger.Stance.NEUTRAL,
            "Gifts must never unilaterally forge ALLIED stance without bilateral treaty");

        // Same-culture gift is rejected cleanly.
        var same = DiplomacyChronicle.deliverPropGift(ledger, capA, comB.id, "hausa_market_satchel", 500L);
        check(!same.delivered(), "Same-culture prop must not deliver");

        // Traveler visit logging + chronicle summary.
        check(ledger.recordTravelerVisit(comA.id, comB.id, a1, b1, 600L), "Traveler visit recorded");
        var snap = DiplomacyChronicle.summarize(ledger, 10);
        check(snap.communityCount() == 2 && snap.relationCount() >= 1, "Chronicle summarizes communities and relations");
        check(!snap.eventLines().isEmpty(), "Chronicle includes diplomatic & traveler events");

        String en = Files.readString(Path.of("src/main/resources/assets/tribesofmca/lang/en_us.json"));
        String pt = Files.readString(Path.of("src/main/resources/assets/tribesofmca/lang/pt_br.json"));
        for (String key : List.of(
            "message.tribesofmca.diplomacy.emissary.accepted",
            "message.tribesofmca.diplomacy.emissary.same_culture",
            "message.tribesofmca.diplomacy.emissary.no_donor",
            "message.tribesofmca.diplomacy.emissary.no_community",
            "message.tribesofmca.chronicle.header"
        )) {
            check(en.contains("\"" + key + "\"") && pt.contains("\"" + key + "\""), "Missing lang key: " + key);
        }
        System.out.println("DiplomacyChronicleTest: emissary gifts, bilateral cap, chronicle summary and lang keys OK");
    }
}
