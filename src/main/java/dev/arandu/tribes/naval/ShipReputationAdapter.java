package dev.arandu.tribes.naval;

import dev.arandu.tribes.naval.ShipboardCommunity.PlayerStanding;
import dev.arandu.tribes.naval.ShipboardCommunity.StandingRank;
import dev.arandu.tribes.politics.CommunityLedger;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

/**
 * Unifies shipboard social standing with `CommunityLedger` trust/relations without creating a separate
 * isolated reputation currency. Reads MCA/Tribes trust and enforces earned rank gates.
 */
public final class ShipReputationAdapter {
    public enum ReputationEvent {
        GOOD_CONVERSATION(5, false),
        FULFILLED_SUPPLY_REQUEST(14, false),
        COMPLETED_VOYAGE(18, false),
        DEFENDED_SHIP(20, false),
        REPAIRED_HULL(12, false),
        MISCONDUCT(-18, true),
        BETRAYAL_OR_PIRACY_AGAINST_CREW(-60, true);

        public final int scoreDelta;
        public final boolean punitive;

        ReputationEvent(int scoreDelta, boolean punitive) {
            this.scoreDelta = scoreDelta;
            this.punitive = punitive;
        }
    }

    private ShipReputationAdapter() {}

    public static int effectiveTrustScore(
        ShipboardCommunity com,
        UUID playerId,
        @Nullable CommunityLedger ledger
    ) {
        PlayerStanding ps = com.getOrCreateStanding(playerId, com.lastUpdatedTick);
        int base = ps.score;
        if (ledger != null && com.npcCaptainId != null) {
            CommunityLedger.SocialBond bond = ledger.socialBond(com.npcCaptainId, playerId);
            if (bond != null) {
                base = Math.max(base, bond.trust);
            }
        }
        return base;
    }

    public static StandingRank applyReputationEvent(
        ShipboardCommunity com,
        UUID playerId,
        ReputationEvent event,
        @Nullable CommunityLedger ledger,
        long nowTick
    ) {
        PlayerStanding ps = com.getOrCreateStanding(playerId, nowTick);
        ps.score = Math.max(-100, Math.min(130, ps.score + event.scoreDelta));
        ps.lastInteractionTick = nowTick;
        if (event == ReputationEvent.FULFILLED_SUPPLY_REQUEST) ps.fulfilledRequests++;
        if (event == ReputationEvent.COMPLETED_VOYAGE) ps.completedVoyages++;
        if (event == ReputationEvent.REPAIRED_HULL) ps.repairsAssisted++;

        recomputeRank(com, ps);

        if (ledger != null && com.npcCaptainId != null) {
            CommunityLedger.Community shipLedgerCom = ledger.membership(com.npcCaptainId);
            if (shipLedgerCom != null) {
                ledger.record(shipLedgerCom, "SHIPBOARD_REP_" + event.name(),
                    "player=" + playerId + " rank=" + ps.rank.name(), com.npcCaptainId, playerId, nowTick, event.punitive ? 5 : 1);
            }
        }
        return ps.rank;
    }

    /**
     * Recompute rank from earned score AND concrete service milestones so strangers cannot jump
     * straight from Suspicious -> Captain without proving value aboard.
     */
    public static void recomputeRank(ShipboardCommunity com, PlayerStanding ps) {
        if (ps.score <= -40) {
            ps.rank = StandingRank.HOSTILE;
            return;
        }
        if (com.playerCaptain && ps.playerId.equals(com.captainPlayerId)) {
            ps.rank = StandingRank.CAPTAIN;
            return;
        }
        if (ps.score >= StandingRank.FIRST_MATE.minScore && (ps.completedVoyages >= 2 || ps.fulfilledRequests >= 3)) {
            ps.rank = StandingRank.FIRST_MATE;
        } else if (ps.score >= StandingRank.QUARTERMASTER_MATE.minScore && ps.fulfilledRequests >= 2) {
            ps.rank = StandingRank.QUARTERMASTER_MATE;
        } else if (ps.score >= StandingRank.REGULAR_CREW.minScore && (ps.completedVoyages >= 1 || ps.fulfilledRequests >= 1)) {
            ps.rank = StandingRank.REGULAR_CREW;
        } else if (ps.score >= StandingRank.RECRUIT_SAILOR.minScore) {
            ps.rank = StandingRank.RECRUIT_SAILOR;
        } else if (ps.score >= StandingRank.PASSENGER.minScore) {
            ps.rank = StandingRank.PASSENGER;
        } else if (ps.score >= StandingRank.TRUSTED_ASSOCIATE.minScore) {
            ps.rank = StandingRank.TRUSTED_ASSOCIATE;
        } else if (ps.score >= StandingRank.TOLERATED_VISITOR.minScore) {
            ps.rank = StandingRank.TOLERATED_VISITOR;
        } else if (ps.score >= 0) {
            boolean isPirate = "pirate".equalsIgnoreCase(com.cultureId) || "pirates".equalsIgnoreCase(com.cultureId);
            ps.rank = isPirate ? StandingRank.SUSPICIOUS : StandingRank.UNKNOWN;
        } else {
            ps.rank = StandingRank.SUSPICIOUS;
        }
    }
}
