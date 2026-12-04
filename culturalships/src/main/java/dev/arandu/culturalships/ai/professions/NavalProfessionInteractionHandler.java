package dev.arandu.culturalships.ai.professions;

import dev.arandu.culturalships.CulturalShipsMod;
import dev.arandu.culturalships.ai.strategy.NavalSettlementRecord;
import dev.arandu.culturalships.ai.strategy.NavalVesselRecord;
import dev.arandu.culturalships.ai.world.NavalSimulationManager;
import dev.arandu.culturalships.ai.world.NavalSimulationSavedData;
import dev.arandu.culturalships.registry.CulturalShipCatalog;
import dev.arandu.culturalships.registry.CulturalShipDefinition;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Mob;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/**
 * Clean player inspection interface (Section 23):
 * Sneak+right-clicking a registered naval NPC displays a non-intrusive formatted career card
 * without cluttering the world with permanent floating nametags or hijacking MCA dialogs.
 */
public final class NavalProfessionInteractionHandler {
    private NavalProfessionInteractionHandler() {
    }

    @SubscribeEvent
    public static void onEntityInteract(PlayerInteractEvent.EntityInteract event) {
        if (event.getLevel().isClientSide() || !event.getEntity().isShiftKeyDown()) {
            return;
        }
        if (!(event.getTarget() instanceof Mob npc) || !(event.getLevel() instanceof ServerLevel level)) {
            return;
        }
        NavalSimulationSavedData data = NavalSimulationManager.data(level);
        NavalCareerProfile profile = data.professions().getProfile(npc.getUUID());
        if (profile == null) {
            return;
        }

        NavalVesselRecord vessel = profile.currentShipId() != null ? data.vessels().get(profile.currentShipId()) : null;
        if (vessel == null && profile.bondedVesselId() != null) {
            vessel = data.vessels().get(profile.bondedVesselId());
        }
        NavalSettlementRecord targetSet = vessel != null && !vessel.targetSettlementId().isEmpty()
            ? data.settlements().get(vessel.targetSettlementId())
            : null;

        String shipLabel = vessel != null ? displayVesselName(vessel.shipTypeId()) : "Nenhuma";
        String roleLabel = profile.currentTemporaryRole() != null ? profile.currentTemporaryRole().name() : "Em terra";
        String missionLabel = profile.currentMission() != null ? profile.currentMission().id() : "Nenhuma";
        String destLabel = targetSet != null ? targetSet.settlementId()
            : (profile.currentDestination() != null ? profile.currentDestination().toShortString() : "Porto local");

        NavalSkillComponent.Skill mainSkill = NavalSkillComponent.primarySkillFor(profile.permanentProfession());
        NavalSkillComponent.Rank rank = profile.skills().rank(mainSkill);

        String card = String.format(
            "§6[%s]§r Civ: %s | Profissao: %s | Espec.: %s | Exp: Nivel %d (%s) | Funcao: %s | Embarcacao: %s | Missao: %s | Destino: %s",
            npc.getDisplayName().getString(),
            profile.civilizationId(),
            profile.permanentProfession().displayNamePt(),
            profile.specialization().displayNamePt(),
            rank.level(),
            rank.titlePt(),
            roleLabel,
            shipLabel,
            missionLabel,
            destLabel
        );
        event.getEntity().sendSystemMessage(Component.literal(card).withStyle(ChatFormatting.AQUA));
        event.setCanceled(true);
        event.setCancellationResult(InteractionResult.SUCCESS);
    }

    private static String displayVesselName(String shipTypeId) {
        if (shipTypeId == null) {
            return "Embarcação";
        }
        String key = shipTypeId.contains(":") ? shipTypeId.substring(shipTypeId.indexOf(':') + 1) : shipTypeId;
        CulturalShipDefinition def = CulturalShipCatalog.get(key);
        return def != null ? def.displayName() : key;
    }
}
