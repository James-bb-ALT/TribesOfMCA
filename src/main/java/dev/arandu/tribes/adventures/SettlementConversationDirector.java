package dev.arandu.tribes.adventures;

import dev.arandu.tribes.adventures.AdventureEnums.AdventureMissionState;
import org.jetbrains.annotations.Nullable;

import java.util.*;

/**
 * Coordinates natural multi-NPC expedition dialogue inside settlements and aboard harbors:
 * - Gated by calm/alert state, knowledge authenticity (never spoils undiscovered regions),
 *   player trust / standing, and anti-spam global + per-NPC cooldowns.
 * - Integrates seamlessly with CulturalDialogueCatalog and Tribes social trust.
 */
public final class SettlementConversationDirector {
    public record DialogueExchange(
        String settlementId,
        String cultureId,
        UUID adventureId,
        String primarySpeakerName,
        String partnerSpeakerName,
        List<String> lines,
        boolean invitesPlayerApplication
    ) {}

    public static final long SETTLEMENT_AMBIENT_COOLDOWN_TICKS = 600L; // 30s per village
    public static final long NPC_COOLDOWN_TICKS = 400L;
    public static final long PLAYER_COOLDOWN_TICKS = 200L;

    private final Map<String, Long> settlementCooldownUntil = new HashMap<>();
    private final Map<UUID, Long> npcCooldownUntil = new HashMap<>();
    private final Map<UUID, Long> playerCooldownUntil = new HashMap<>();

    public void resetCooldowns() {
        settlementCooldownUntil.clear();
        npcCooldownUntil.clear();
        playerCooldownUntil.clear();
    }

    public boolean canTriggerConversation(
        String settlementId,
        UUID primaryNpcId,
        @Nullable UUID playerId,
        boolean settlementUnderAlert,
        long nowTick
    ) {
        if (settlementUnderAlert || settlementId == null || primaryNpcId == null) {
            return false;
        }
        if (nowTick < settlementCooldownUntil.getOrDefault(settlementId, 0L)) {
            return false;
        }
        if (nowTick < npcCooldownUntil.getOrDefault(primaryNpcId, 0L)) {
            return false;
        }
        if (playerId != null && nowTick < playerCooldownUntil.getOrDefault(playerId, 0L)) {
            return false;
        }
        return true;
    }

    public @Nullable DialogueExchange generateExpeditionExchange(
        AdventureRecord adv,
        String primarySpeakerName,
        UUID primarySpeakerId,
        String partnerSpeakerName,
        @Nullable UUID partnerSpeakerId,
        @Nullable UUID playerId,
        int playerTrustScore,
        String personalityTrait,
        boolean settlementUnderAlert,
        long nowTick
    ) {
        if (adv == null || adv.missionState.terminal) {
            return null;
        }
        if (adv.missionState != AdventureMissionState.ANNOUNCED && adv.missionState != AdventureMissionState.BOARDING_WINDOW) {
            return null;
        }
        if (!canTriggerConversation(adv.originSettlementId, primarySpeakerId, playerId, settlementUnderAlert, nowTick)) {
            return null;
        }
        if (partnerSpeakerId != null && nowTick < npcCooldownUntil.getOrDefault(partnerSpeakerId, 0L)) {
            return null;
        }

        // Gate sensitive or pirate missions behind trust/standing cleanly
        boolean playerTrustedEnough = playerTrustScore >= adv.minTrustRequired;
        String culture = adv.cultureId.toLowerCase(Locale.ROOT);
        String traitNote = (personalityTrait == null || personalityTrait.isBlank()) ? "prudente" : personalityTrait.toLowerCase(Locale.ROOT);

        List<String> lines = buildCulturalDialogueLines(adv, primarySpeakerName, partnerSpeakerName, culture, traitNote, playerTrustedEnough);

        settlementCooldownUntil.put(adv.originSettlementId, nowTick + SETTLEMENT_AMBIENT_COOLDOWN_TICKS);
        npcCooldownUntil.put(primarySpeakerId, nowTick + NPC_COOLDOWN_TICKS);
        if (partnerSpeakerId != null) {
            npcCooldownUntil.put(partnerSpeakerId, nowTick + NPC_COOLDOWN_TICKS);
        }
        if (playerId != null) {
            playerCooldownUntil.put(playerId, nowTick + PLAYER_COOLDOWN_TICKS);
        }

        return new DialogueExchange(
            adv.originSettlementId,
            adv.cultureId,
            adv.adventureId,
            primarySpeakerName,
            partnerSpeakerName,
            lines,
            playerTrustedEnough
        );
    }

    private static List<String> buildCulturalDialogueLines(
        AdventureRecord adv,
        String primary,
        String partner,
        String culture,
        String personalityTrait,
        boolean playerTrustedEnough
    ) {
        // Strictly honest information: before return/discovery, never state undiscovered coordinates/peoples as known fact!
        String dest = adv.plannedDestinationLabel == null || adv.plannedDestinationLabel.isBlank()
            ? "aguas abertas"
            : adv.plannedDestinationLabel;

        return switch (culture) {
            case "guarani" -> List.of(
                primary + ": \"O rio esta sereno hoje, " + partner + ". Preparo a igara para pescar em " + dest + ".\"",
                partner + ": \"Se o vento ajudar, trazemos curimbatas frescas antes do entardecer. Ainda cabe mais um remador.\"",
                playerTrustedEnough
                    ? primary + " (olhar " + personalityTrait + "): \"Forasteiro amigo, se quiser pegar na linha conosco, ha lugar no banco antes de soltar as amarras.\""
                    : primary + ": \"Respeite as aguas do rio primeiro e logo confiaremos um remo a voce.\""
            );
            case "haudenosaunee" -> List.of(
                primary + ": \"A canoa de casca leve segue rio abaixo rumo a " + dest + ", " + partner + ".\"",
                partner + ": \"Levaremos recados e provisoes em reciprocidade. Quem rema conosco divide o esforco e o respeito da viagem.\"",
                playerTrustedEnough
                    ? primary + ": \"Voce demonstrou boa fe junto ao conselho; embarque como enviado ou escolta fluvial.\""
                    : primary + ": \"Prove serenidade no cais antes de acompanharmos juntos a rota fluvial.\""
            );
            case "hausa" -> List.of(
                primary + ": \"O carregamento da abara esta conferido, " + partner + ": seguimos em comercio para " + dest + ".\"",
                partner + ": \"Precisamos de olhos atentos na margem caso surjam saqueadores pelo canal.\"",
                playerTrustedEnough
                    ? primary + ": \"Negociante esperto nao recusa reforco confiavel. Aceita vaga como escolta ou supercargo nesta travessia?\""
                    : primary + ": \"Negocios serios exigem confianca comprovada no porto antes de embarcar.\""
            );
            case "maya" -> List.of(
                primary + ": \"As estrelas e as correntes apontam rota firme pela costa ate " + dest + ".\"",
                partner + ": \"Nossa grande canoa mercante leva fardos registrados pelo armazem; falta um vigia de rota.\"",
                playerTrustedEnough
                    ? primary + ": \"Ha lugar designado no conves para um viajante disciplinado. Deseja se apresentar ao embarque?\""
                    : primary + ": \"Conquiste o respeito dos oficiais do porto antes de integrar a viagem costeira.\""
            );
            case "nordic", "norse" -> List.of(
                primary + " (tom " + personalityTrait + "): \"Os remos batem no casco, " + partner + "! Partiremos em busca de terras alem de " + dest + ".\"",
                partner + ": \"Nao sabemos que povos ou costas existem la fora, mas o drakkar voltara com mapas, comercio ou gloria!\"",
                playerTrustedEnough
                    ? primary + ": \"Se tiver coragem de enfrentar o mar aberto e partilhar descobertas, embarque antes que levantemos a vela.\""
                    : primary + ": \"O mar nao aceita desconhecidos sem palavra; ganhe nome no porto primeiro.\""
            );
            case "pirate", "pirates" -> List.of(
                primary + ": \"Mantenha a voz baixa no cais, " + partner + ". Zarparamos em breve rumo a " + dest + ".\"",
                partner + ": \"Canhoes conferidos e paiol contado. Nao queremos curiosos metendo o nariz onde nao devem.\"",
                playerTrustedEnough
                    ? primary + ": \"Voce ja provou que nao entrega o ouro. Quer tentar vaga no conves e mostrar servico?\""
                    : primary + ": \"Afaste-se da prancha, estranho. So quem ganha confianca pisa neste navio.\""
            );
            default -> List.of(
                primary + ": \"Estamos organizando uma expedicao em direcao a " + dest + ".\"",
                partner + ": \"Se quiser saber mais sobre a partida, converse com a lideranca antes que sigam viagem.\""
            );
        };
    }
}
