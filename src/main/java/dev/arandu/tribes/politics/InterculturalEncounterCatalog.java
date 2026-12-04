package dev.arandu.tribes.politics;

import java.util.*;

/**
 * Pairwise (visitor X in host Y) intercultural encounter scripts, traveler roles,
 * diplomatic stance lines, and special dialogue keys for all six civilizations.
 */
public final class InterculturalEncounterCatalog {
    public record Script(
        String visitorCulture,
        String hostCulture,
        String stance,
        String reaction,
        String visitorShort,
        String hostShort,
        String roleKey,
        String hostLineKey,
        String visitorLineKey,
        String stanceLineKey,
        String actionLineKey
    ) {}

    private InterculturalEncounterCatalog() {}

    public static String shortName(String cultureId) {
        if (cultureId == null) return "guarani";
        int idx = cultureId.indexOf(':');
        return idx >= 0 ? cultureId.substring(idx + 1) : cultureId;
    }

    public static String normalizeStance(CommunityLedger.Stance stance) {
        if (stance == null) return "neutral";
        return switch (stance) {
            case ALLIED -> "ally";
            case RIVAL -> "rival";
            default -> "neutral";
        };
    }

    public static Script resolve(String visitorCulture, String hostCulture,
                                 CommunityLedger.Stance stance, String visitReaction) {
        if (!CultureCatalog.supports(visitorCulture) || !CultureCatalog.supports(hostCulture)
            || visitorCulture.equals(hostCulture)) {
            throw new IllegalArgumentException("Intercultural encounter requires two distinct supported cultures");
        }
        String v = shortName(visitorCulture);
        String h = shortName(hostCulture);
        String s = normalizeStance(stance);
        String r = (visitReaction == null || visitReaction.isBlank()) ? "welcome" : visitReaction;
        return new Script(
            visitorCulture,
            hostCulture,
            s,
            r,
            v,
            h,
            "message.tribesofmca.encounter.role." + v,
            "message.tribesofmca.encounter.pair." + v + "_to_" + h + ".host",
            "message.tribesofmca.encounter.pair." + v + "_to_" + h + ".visitor",
            "message.tribesofmca.encounter.stance." + h + "." + s,
            "message.tribesofmca.encounter.action." + v + "." + r
        );
    }

    public static List<String> allExpectedLangKeys() {
        List<String> keys = new ArrayList<>();
        List<String> cultures = new ArrayList<>(CultureCatalog.ids());
        for (String c : cultures) {
            String s = shortName(c);
            keys.add("message.tribesofmca.encounter.role." + s);
            for (String stance : List.of("ally", "neutral", "rival")) {
                keys.add("message.tribesofmca.encounter.stance." + s + "." + stance);
            }
            for (String react : List.of("welcome", "stories", "trade_invitation", "cautious")) {
                keys.add("message.tribesofmca.encounter.action." + s + "." + react);
            }
        }
        for (String v : cultures) {
            for (String h : cultures) {
                if (v.equals(h)) continue;
                String vs = shortName(v);
                String hs = shortName(h);
                keys.add("message.tribesofmca.encounter.pair." + vs + "_to_" + hs + ".host");
                keys.add("message.tribesofmca.encounter.pair." + vs + "_to_" + hs + ".visitor");
            }
        }
        return Collections.unmodifiableList(keys);
    }
}
