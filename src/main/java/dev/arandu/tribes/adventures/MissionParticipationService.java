package dev.arandu.tribes.adventures;

import dev.arandu.tribes.adventures.AdventureEnums.AdventureCategory;
import dev.arandu.tribes.adventures.AdventureEnums.AdventureMissionState;
import dev.arandu.tribes.adventures.AdventureEnums.PlayerAdventureRole;
import dev.arandu.tribes.adventures.AdventureEnums.PlayerParticipationState;
import dev.arandu.tribes.naval.TribesNavalBridge;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * Manages player-side application, approval, boarding, active contributions,
 * voluntary abandonment, non-blocking departure tolerance, and grounded economic rewards.
 */
public final class MissionParticipationService {
    public record ActionResult(boolean success, String message, PlayerParticipationState state) {}
    public record RewardSpec(String itemId, int count) {}

    private MissionParticipationService() {}

    public static ActionResult apply(
        AdventureRecord adv,
        UUID playerId,
        PlayerAdventureRole role,
        int playerTrust,
        boolean hostileToOrigin,
        long nowTick
    ) {
        if (adv == null || playerId == null) {
            return new ActionResult(false, "Aventura invalida.", PlayerParticipationState.REJECTED);
        }
        if (adv.missionState.terminal) {
            return new ActionResult(false, "Esta expedicao ja encerrou.", PlayerParticipationState.REJECTED);
        }
        if (hostileToOrigin) {
            AdventureRecord.PlayerParticipation part = adv.getOrCreateParticipant(playerId, nowTick);
            part.state = PlayerParticipationState.REJECTED;
            part.note = "hostile_standing";
            return new ActionResult(false, "O assentamento considera voce hostil.", PlayerParticipationState.REJECTED);
        }
        if (playerTrust < adv.minTrustRequired) {
            AdventureRecord.PlayerParticipation part = adv.getOrCreateParticipant(playerId, nowTick);
            part.state = PlayerParticipationState.REJECTED;
            part.note = "trust_below_" + adv.minTrustRequired;
            return new ActionResult(false, "Confianca insuficiente (exige " + adv.minTrustRequired + ", atual " + playerTrust + ").", PlayerParticipationState.REJECTED);
        }
        if (adv.countActiveOnboardPlayers() >= adv.maxPassengerSlots) {
            return new ActionResult(false, "Sem vagas disponíveis a bordo.", PlayerParticipationState.REJECTED);
        }
        if (adv.missionState == AdventureMissionState.UNDERWAY || adv.missionState == AdventureMissionState.IN_MISSION) {
            return new ActionResult(false, "A embarcacao ja zarpou; aguarde a proxima viagem.", PlayerParticipationState.LEFT_EARLY);
        }

        AdventureRecord.PlayerParticipation part = adv.getOrCreateParticipant(playerId, nowTick);
        part.role = role != null ? role : PlayerAdventureRole.PASSENGER;
        part.state = PlayerParticipationState.APPROVED;
        part.updatedTick = nowTick;
        part.note = "approved_before_departure";
        return new ActionResult(true, "Vaga confirmada como " + part.role.displayPt + " em '" + adv.title + "'.", part.state);
    }

    public static ActionResult board(
        AdventureRecord adv,
        UUID playerId,
        long nowTick,
        @Nullable ServerLevel level,
        @Nullable Entity playerEntity
    ) {
        if (adv == null || playerId == null) {
            return new ActionResult(false, "Aventura invalida.", PlayerParticipationState.REJECTED);
        }
        if (adv.missionState.terminal) {
            return new ActionResult(false, "Esta expedicao ja foi encerrada.", PlayerParticipationState.REJECTED);
        }
        AdventureRecord.PlayerParticipation part = adv.getOrCreateParticipant(playerId, nowTick);
        if (part.state == PlayerParticipationState.REJECTED) {
            return new ActionResult(false, "Sua solicitacao foi recusada nesta viagem.", PlayerParticipationState.REJECTED);
        }
        if (part.state != PlayerParticipationState.APPROVED
            && part.state != PlayerParticipationState.BOARDED
            && part.state != PlayerParticipationState.ACTIVE_IN_MISSION) {
            return new ActionResult(false, "Solicite aprovacao da tripulacao antes de embarcar.", part.state);
        }
        if (adv.shipId != null && level != null && playerEntity != null) {
            boolean boarded = TribesNavalBridge.boardEntity(
                level, adv.shipId, playerEntity,
                part.role != PlayerAdventureRole.PASSENGER,
                part.role.name()
            );
            if (!boarded) {
                return new ActionResult(false, "Aproxime-se da embarcacao no cais para embarcar.", part.state);
            }
        }
        part.state = (adv.missionState == AdventureMissionState.UNDERWAY || adv.missionState == AdventureMissionState.IN_MISSION)
            ? PlayerParticipationState.ACTIVE_IN_MISSION
            : PlayerParticipationState.BOARDED;
        part.updatedTick = nowTick;
        adv.addJournalNote("Jogador embarcou como " + part.role.displayPt);
        return new ActionResult(true, "Embarque realizado (" + part.role.displayPt + ").", part.state);
    }

    public static ActionResult leaveOrAbandon(
        AdventureRecord adv,
        UUID playerId,
        boolean voluntaryAbandon,
        long nowTick,
        @Nullable ServerLevel level,
        @Nullable Entity playerEntity
    ) {
        if (adv == null || playerId == null) {
            return new ActionResult(false, "Aventura invalida.", PlayerParticipationState.LEFT_EARLY);
        }
        AdventureRecord.PlayerParticipation part = adv.participants.get(playerId);
        if (part == null) {
            return new ActionResult(false, "Voce nao participa desta aventura.", PlayerParticipationState.LEFT_EARLY);
        }
        if (level != null && playerEntity != null) {
            TribesNavalBridge.disembarkToSafeShore(level, playerEntity, adv.shipId);
        }
        part.state = voluntaryAbandon ? PlayerParticipationState.ABANDONED : PlayerParticipationState.LEFT_EARLY;
        part.updatedTick = nowTick;
        part.note = voluntaryAbandon ? "voluntary_abandon" : "disembarked_early";
        return new ActionResult(true, "Voce deixou a expedicao sem impedir que a tripulacao siga viagem.", part.state);
    }

    public static void onMissionDepartedWithoutPlayerTolerance(AdventureRecord adv, long nowTick) {
        for (AdventureRecord.PlayerParticipation p : adv.participants.values()) {
            if (p.state == PlayerParticipationState.BOARDED) {
                p.state = PlayerParticipationState.ACTIVE_IN_MISSION;
                p.updatedTick = nowTick;
            } else if (p.state == PlayerParticipationState.DISCOVERED
                || p.state == PlayerParticipationState.APPLIED
                || p.state == PlayerParticipationState.APPROVED) {
                // Departure is NEVER blocked waiting for a tardy player!
                p.state = PlayerParticipationState.LEFT_EARLY;
                p.note = "missed_departure";
                p.updatedTick = nowTick;
            }
        }
    }

    public static void onMissionCompleted(AdventureRecord adv, long nowTick) {
        for (AdventureRecord.PlayerParticipation p : adv.participants.values()) {
            if (p.state == PlayerParticipationState.BOARDED
                || p.state == PlayerParticipationState.ACTIVE_IN_MISSION
                || p.state == PlayerParticipationState.COMPLETED_ONBOARD) {
                p.state = PlayerParticipationState.COMPLETED;
                p.updatedTick = nowTick;
                int baseUnits = Math.max(1, p.contributedUnits);
                p.earnedShareItems = Math.max(1, (int) Math.round(baseUnits * p.role.rewardWeight));
            }
        }
    }

    public static List<RewardSpec> buildRewardSpecs(AdventureRecord adv, AdventureRecord.PlayerParticipation part) {
        if (part == null || part.rewardClaimed || part.state != PlayerParticipationState.COMPLETED) {
            return List.of();
        }
        List<RewardSpec> specs = new ArrayList<>();
        int count = Math.max(1, Math.min(16, part.earnedShareItems));
        if (adv.category == AdventureCategory.GUARANI_FISHING) {
            specs.add(new RewardSpec("minecraft:cod", count));
        } else if (adv.category == AdventureCategory.HAUSA_RIVER_TRADE || adv.category == AdventureCategory.MAYA_COASTAL_VOYAGE) {
            specs.add(new RewardSpec("minecraft:emerald", Math.max(1, count / 2)));
        } else if (adv.category == AdventureCategory.NORDIC_EXPLORATION || adv.category == AdventureCategory.NORDIC_RAID_OR_DIPLOMACY) {
            specs.add(new RewardSpec("minecraft:compass", 1));
            specs.add(new RewardSpec("minecraft:emerald", Math.max(1, count / 2)));
        } else if (adv.category == AdventureCategory.PIRATE_CRUISE) {
            specs.add(new RewardSpec("minecraft:gold_nugget", Math.max(2, count * 2)));
        } else {
            specs.add(new RewardSpec("minecraft:bread", Math.max(1, count)));
        }
        return specs;
    }

    public static List<ItemStack> buildEarnedRewards(AdventureRecord adv, AdventureRecord.PlayerParticipation part) {
        List<RewardSpec> specs = buildRewardSpecs(adv, part);
        if (specs.isEmpty()) return List.of();
        List<ItemStack> rewards = new ArrayList<>();
        for (RewardSpec sp : specs) {
            Item it = BuiltInRegistries.ITEM.get(new ResourceLocation(sp.itemId()));
            if (it != null && it != Items.AIR) {
                rewards.add(new ItemStack(it, sp.count()));
            }
        }
        return rewards;
    }
}
