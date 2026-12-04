package dev.arandu.tribes.politics;

import java.util.*;

/**
 * Interactive community diplomacy helpers: cultural emissary gift delivery
 * using CulturalPropCatalog items and readable community/diplomacy chronicles.
 */
public final class DiplomacyChronicle {
    public record EmissaryOutcome(
        boolean delivered,
        String donorCulture,
        String hostCulture,
        int trust,
        CommunityLedger.Stance stance,
        String feedbackKey
    ) {}

    public record Snapshot(
        int communityCount,
        int relationCount,
        int alliedCount,
        int rivalCount,
        List<String> communityLines,
        List<String> relationLines,
        List<String> eventLines
    ) {}

    private DiplomacyChronicle() {}

    public static Optional<String> cultureForPropItem(String itemPathOrId) {
        if (itemPathOrId == null || itemPathOrId.isBlank()) return Optional.empty();
        String path = itemPathOrId.contains(":") ? itemPathOrId.substring(itemPathOrId.indexOf(':') + 1) : itemPathOrId;
        for (var prop : CulturalPropCatalog.PROPS) {
            if (prop.id().equals(path)) return Optional.of(prop.culture());
        }
        return Optional.empty();
    }

    public static EmissaryOutcome deliverPropGift(CommunityLedger ledger, UUID playerId,
                                                  UUID hostCommunityId, String itemId, long tick) {
        if (ledger == null || playerId == null || hostCommunityId == null) {
            return new EmissaryOutcome(false, "", "", 0, CommunityLedger.Stance.NEUTRAL,
                "message.tribesofmca.diplomacy.emissary.no_community");
        }
        var propCultureOpt = cultureForPropItem(itemId);
        if (propCultureOpt.isEmpty()) {
            return new EmissaryOutcome(false, "", "", 0, CommunityLedger.Stance.NEUTRAL,
                "message.tribesofmca.diplomacy.emissary.invalid_item");
        }
        CommunityLedger.Community host = ledger.community(hostCommunityId);
        if (host == null) {
            return new EmissaryOutcome(false, propCultureOpt.get(), "", 0, CommunityLedger.Stance.NEUTRAL,
                "message.tribesofmca.diplomacy.emissary.no_community");
        }
        String donorCulture = propCultureOpt.get();
        if (donorCulture.equals(host.culture)) {
            return new EmissaryOutcome(false, donorCulture, host.culture, 0, CommunityLedger.Stance.NEUTRAL,
                "message.tribesofmca.diplomacy.emissary.same_culture");
        }

        // Prefer a community led by the player or belonging to the donor culture.
        CommunityLedger.Community donor = null;
        CommunityLedger.Community playerCrew = ledger.ledBy(playerId);
        if (playerCrew != null && !playerCrew.id.equals(host.id) && playerCrew.culture.equals(donorCulture)) {
            donor = playerCrew;
        }
        if (donor == null) {
            for (var c : ledger.communities()) {
                if (!c.id.equals(host.id) && c.culture.equals(donorCulture)) {
                    donor = c;
                    break;
                }
            }
        }
        if (donor == null) {
            return new EmissaryOutcome(false, donorCulture, host.culture, 0, CommunityLedger.Stance.NEUTRAL,
                "message.tribesofmca.diplomacy.emissary.no_donor");
        }

        int trust = ledger.recordEmissaryGift(donor.id, host.id, playerId, itemId, tick);
        var rel = ledger.existingRelation(donor.id, host.id);
        var stance = rel != null ? rel.stance() : CommunityLedger.Stance.NEUTRAL;
        return new EmissaryOutcome(true, donorCulture, host.culture, trust, stance,
            "message.tribesofmca.diplomacy.emissary.accepted");
    }

    public static Snapshot summarize(CommunityLedger ledger, int maxLines) {
        if (ledger == null) {
            return new Snapshot(0, 0, 0, 0, List.of(), List.of(), List.of());
        }
        int limit = Math.max(1, maxLines);
        List<String> communityLines = new ArrayList<>();
        List<CommunityLedger.Event> diplomaticEvents = new ArrayList<>();
        for (var c : ledger.communities()) {
            if (communityLines.size() < limit) {
                String label = CultureCatalog.supports(c.culture)
                    ? CultureCatalog.require(c.culture).display() : c.culture;
                communityLines.add(label + " [" + shortId(c.id) + "] | membros=" + c.members.size()
                    + " | fase=" + c.phase + (c.playerCaptain ? " | lider=jogador" : " | lider=NPC"));
            }
            for (var ev : c.events) {
                if ("EMISSARY_GIFT".equals(ev.type) || "TRAVELER_VISIT".equals(ev.type)
                    || "ALLIANCE_ACCEPTED".equals(ev.type) || "PEACE_SIGNED".equals(ev.type)
                    || "RIVALRY_DECLARED".equals(ev.type) || "CULTURAL_EXCHANGE_ACCEPTED".equals(ev.type)) {
                    diplomaticEvents.add(ev);
                }
            }
        }

        int allied = 0, rival = 0;
        List<String> relationLines = new ArrayList<>();
        for (var r : ledger.relations()) {
            var stance = r.stance();
            if (stance == CommunityLedger.Stance.ALLIED) allied++;
            else if (stance == CommunityLedger.Stance.RIVAL) rival++;
            if (relationLines.size() < limit) {
                var a = ledger.community(r.first);
                var b = ledger.community(r.second);
                String nameA = a != null && CultureCatalog.supports(a.culture)
                    ? CultureCatalog.require(a.culture).display() : shortId(r.first);
                String nameB = b != null && CultureCatalog.supports(b.culture)
                    ? CultureCatalog.require(b.culture).display() : shortId(r.second);
                relationLines.add(nameA + " <-> " + nameB + " | " + stance + " | confianca=" + r.trust);
            }
        }

        diplomaticEvents.sort(Comparator.comparingLong((CommunityLedger.Event e) -> e.tick).reversed());
        List<String> eventLines = new ArrayList<>();
        for (var ev : diplomaticEvents) {
            if (eventLines.size() >= limit) break;
            eventLines.add("[tick " + ev.tick + "] " + ev.type + " (" + ev.cause + ")");
        }

        return new Snapshot(ledger.communities().size(), ledger.relations().size(), allied, rival,
            List.copyOf(communityLines), List.copyOf(relationLines), List.copyOf(eventLines));
    }

    private static String shortId(UUID id) {
        return id == null ? "-" : id.toString().substring(0, 8);
    }
}
