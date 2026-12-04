package dev.arandu.tribes.naval;

import dev.arandu.tribes.naval.ShipboardCommunity.PlayerStanding;
import dev.arandu.tribes.naval.ShipboardCommunity.StandingRank;
import dev.arandu.tribes.politics.CommunityLedger;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

/**
 * Handles earned captaincy progression, succession, shipwreck continuity,
 * and clean arbitration between Manual Player Helm vs Delegated AI Navigation.
 */
public final class CrewLeadershipManager {
    public record CommandOutcome(boolean success, String message) {}

    private CrewLeadershipManager() {}

    public static CommandOutcome claimCaptaincy(
        ShipboardCommunity com,
        UUID playerId,
        @Nullable CommunityLedger ledger,
        long nowTick,
        boolean adminOverride
    ) {
        if (com == null || playerId == null) {
            return new CommandOutcome(false, "Comunidade de bordo invalida.");
        }
        PlayerStanding ps = com.getOrCreateStanding(playerId, nowTick);
        if (!adminOverride) {
            boolean captainVacant = !com.playerCaptain && com.npcCaptainId == null;
            boolean qualified = ps.rank == StandingRank.FIRST_MATE
                || ps.rank == StandingRank.CAPTAIN
                || (ps.score >= StandingRank.CAPTAIN.minScore)
                || (captainVacant && ps.rank.memberOfCrew);
            if (!qualified) {
                return new CommandOutcome(
                    false,
                    "Exige patente Imediato ou pontuacao de servico >= " + StandingRank.CAPTAIN.minScore
                        + " (atual: " + ps.rank.name() + ", score=" + ps.score + ")."
                );
            }
        }
        com.playerCaptain = true;
        com.captainPlayerId = playerId;
        ps.rank = StandingRank.CAPTAIN;
        ps.permanentResidentOnboard = true;
        ps.score = Math.max(ps.score, StandingRank.CAPTAIN.minScore);
        ps.lastInteractionTick = nowTick;
        com.addHistory("Novo capitao assumiu o leme: " + playerId.toString().substring(0, 8));

        if (ledger != null) {
            CommunityLedger.Community lc = ledger.community(com.communityId);
            if (lc != null) {
                lc.playerCaptain = true;
                lc.captain = playerId;
                ledger.record(lc, "SHIP_CAPTAIN_CLAIMED", "player=" + playerId, playerId, null, nowTick, 2);
            }
        }
        return new CommandOutcome(true, "Voce assumiu o comando como Capitao de '" + com.shipName + "'.");
    }

    public static CommandOutcome setNavigationControlMode(
        ShipboardCommunity com,
        UUID playerId,
        boolean delegatedAi,
        @Nullable String orderType,
        @Nullable BlockPos targetPos,
        @Nullable UUID escortShipId,
        @Nullable ServerLevel level,
        long nowTick
    ) {
        if (com == null || playerId == null) {
            return new CommandOutcome(false, "Navio invalido.");
        }
        if (com.wrecked) {
            return new CommandOutcome(false, "Este navio naufragou; reencaminhe os sobreviventes a uma nova embarcacao.");
        }
        if (!com.playerCaptain || !playerId.equals(com.captainPlayerId)) {
            return new CommandOutcome(false, "Somente o capitao desta embarcacao pode alternar entre leme manual e piloto imediato.");
        }

        if (!delegatedAi) {
            com.delegatedAiEnabled = false;
            com.delegatedOrder = "";
            com.delegatedTargetPos = null;
            com.lastUpdatedTick = nowTick;
            if (level != null) {
                TribesNavalBridge.setDelegatedAiCommand(level, com.shipId, "MANUAL", null, null);
            }
            return new CommandOutcome(true, "Controle manual do leme ativado para '" + com.shipName + "'.");
        }

        if (!OptionalNavalIntegration.capabilities().delegatedSteerSupported()) {
            return new CommandOutcome(false, "Piloto imediato indisponivel sem Small Ships / Cultural Ships ativo.");
        }

        String effOrder = (orderType == null || orderType.isBlank()) ? "HOLD" : orderType.toUpperCase();
        com.delegatedAiEnabled = true;
        com.delegatedOrder = effOrder;
        com.delegatedTargetPos = targetPos != null ? targetPos.immutable() : com.delegatedTargetPos;
        com.lastUpdatedTick = nowTick;

        boolean applied = level == null || TribesNavalBridge.setDelegatedAiCommand(level, com.shipId, effOrder, targetPos, escortShipId);
        if (!applied) {
            return new CommandOutcome(false, "Nao foi possivel aplicar ordem delegada ao navio no mundo.");
        }
        com.addHistory("Ordem delegada ao imediato: " + effOrder + (targetPos != null ? " @" + targetPos.toShortString() : ""));
        return new CommandOutcome(true, "Navegacao delegada ao imediato: " + effOrder + ".");
    }

    public static void handleShipWrecked(
        ShipboardCommunity com,
        String refugeSettlementId,
        @Nullable BlockPos wreckPos,
        long nowTick
    ) {
        if (com == null || com.wrecked) {
            return;
        }
        com.wrecked = true;
        com.delegatedAiEnabled = false;
        com.delegatedOrder = "";
        com.survivorRefugeSettlementId = refugeSettlementId != null ? refugeSettlementId : com.homePortSettlementId;
        if (wreckPos != null) {
            com.currentPos = wreckPos.immutable();
        }
        com.lastUpdatedTick = nowTick;
        com.addHistory("Naufragio em " + com.currentPos.toShortString() + "; sobreviventes agrupados em " + com.survivorRefugeSettlementId);
    }

    public static void recommissionCommunityShip(
        ShipboardCommunity com,
        UUID newShipId,
        String newShipTypeId,
        BlockPos harborPos,
        long nowTick
    ) {
        if (com == null || newShipId == null) {
            return;
        }
        com.shipId = newShipId;
        if (newShipTypeId != null && !newShipTypeId.isBlank()) {
            com.shipTypeId = newShipTypeId;
        }
        com.wrecked = false;
        com.survivorRefugeSettlementId = "";
        com.currentPos = harborPos != null ? harborPos.immutable() : com.currentPos;
        com.lastUpdatedTick = nowTick;
        com.addHistory("Tripulacao sobrevivente recomissionou nova embarcacao (" + newShipTypeId + ").");
    }
}
