package dev.arandu.tribes.adventures;

import dev.arandu.tribes.adventures.AdventureEnums.AdventureCategory;
import dev.arandu.tribes.adventures.AdventureEnums.AdventureMissionState;
import dev.arandu.tribes.naval.TribesNavalBridge;
import net.minecraft.core.BlockPos;
import org.jetbrains.annotations.Nullable;

import java.util.Locale;
import java.util.UUID;

/**
 * Translates genuine autonomous missions from `TribesNavalBridge` (or land fallback patrols when
 * Small Ships is unavailable) into player-joinable emergent adventures without inventing fake quests.
 */
public final class EmergentQuestProvider {
    private EmergentQuestProvider() {}

    public static AdventureRecord fromNavalMission(TribesNavalBridge.MissionSnapshot m, long nowTick) {
        String civ = m.civilizationId() == null ? "neutral" : m.civilizationId().toLowerCase(Locale.ROOT);
        String mt = m.missionTypeId() == null ? "fishing" : m.missionTypeId().toLowerCase(Locale.ROOT);
        AdventureCategory cat = resolveCategory(civ, mt);

        String targetLabel = (!m.targetSettlementId().isBlank() && !"exploration".equals(mt))
            ? m.targetSettlementId()
            : switch (cat) {
                case GUARANI_FISHING -> "banco de pesca do rio";
                case NORDIC_EXPLORATION -> "aguas desconhecidas alem do horizonte";
                case PIRATE_CRUISE -> "rota maritima aberta";
                default -> "proximo porto";
            };

        String title = buildTitle(cat, m.shipTypeId());
        String summary = buildSummary(cat, targetLabel);
        long boardingDeadline = nowTick + 1200L; // 60 seconds window to join cleanly before launch

        AdventureRecord rec = new AdventureRecord(
            UUID.nameUUIDFromBytes(("adv:" + m.missionId()).getBytes()),
            m.missionId(),
            m.shipId(),
            m.shipTypeId(),
            civ,
            m.homeSettlementId(),
            m.targetSettlementId(),
            cat,
            title,
            summary,
            targetLabel,
            nowTick,
            boardingDeadline
        );
        rec.originPos = m.originPos();
        rec.destinationPos = m.destinationPos();
        rec.oceanCapable = m.oceanCapable();
        rec.maxPassengerSlots = Math.max(1, m.passengerSeatsFree());
        rec.minTrustRequired = minTrustForCulture(civ, mt);
        rec.missionState = mapOperationalState(m.operationalState(), false);
        return rec;
    }

    public static AdventureRecord createFollowUpFromDiscovery(
        TribesNavalBridge.DiscoverySnapshot d,
        long nowTick
    ) {
        boolean peaceful = "ESTABLISH_CONTACT_TRADE".equals(d.contextualDecision());
        boolean raid = "COASTAL_RAID_SCENARIO".equals(d.contextualDecision());
        String target = d.foundSettlementId().isBlank() ? ("setor " + d.regionKey()) : d.foundSettlementId();
        String title = peaceful
            ? "Missao de Contato e Comercio com " + target
            : (raid ? "Expedicao Armada contra " + target : "Reconhecimento da Costa em " + d.regionKey());
        String summary = peaceful
            ? "Exploradores retornaram indicando povos dispostos ao intercambio em " + target + "."
            : (raid
                ? "Batedores confirmaram assentamento rival em " + target + ". Frota pode organizar incursao ou patrulha."
                : "Costa promissora mapeada no setor " + d.regionKey() + " para futuro entreposto.");
        UUID syntheticMissionId = UUID.nameUUIDFromBytes(("discovery:" + d.originSettlementId() + ":" + d.regionKey() + ":" + d.discoveredTick()).getBytes());
        AdventureRecord rec = new AdventureRecord(
            UUID.nameUUIDFromBytes(("adv:" + syntheticMissionId).getBytes()),
            syntheticMissionId,
            d.shipId(),
            "discovery_followup",
            d.originCultureId(),
            d.originSettlementId(),
            d.foundSettlementId(),
            AdventureCategory.NORDIC_RAID_OR_DIPLOMACY,
            title,
            summary,
            target,
            nowTick,
            nowTick + 3600L
        );
        rec.discoveredRegionKey = d.regionKey();
        rec.discoveredCultureId = d.foundCultureId();
        rec.destinationPos = d.location();
        rec.oceanCapable = true;
        rec.maxPassengerSlots = 4;
        rec.minTrustRequired = peaceful ? 0 : 10;
        rec.missionState = AdventureMissionState.ANNOUNCED;
        return rec;
    }

    public static AdventureRecord createLandFallbackPatrol(
        String settlementId,
        String cultureId,
        BlockPos originPos,
        String objective,
        long nowTick
    ) {
        UUID missionId = UUID.nameUUIDFromBytes(("land:" + settlementId + ":" + (nowTick / 1200L)).getBytes());
        AdventureRecord rec = new AdventureRecord(
            UUID.nameUUIDFromBytes(("adv:" + missionId).getBytes()),
            missionId,
            null,
            "land_caravan",
            cultureId,
            settlementId,
            "",
            AdventureCategory.LAND_PATROL_FALLBACK,
            "Escolta Terrestre de " + settlementId,
            objective,
            "perimetro e trilhas vizinhas",
            nowTick,
            nowTick + 1800L
        );
        rec.originPos = originPos;
        rec.oceanCapable = false;
        rec.maxPassengerSlots = 4;
        rec.minTrustRequired = "pirates".equalsIgnoreCase(cultureId) ? 20 : 0;
        rec.missionState = AdventureMissionState.BOARDING_WINDOW;
        return rec;
    }

    public static AdventureMissionState mapOperationalState(String opState, boolean hasDiscoveryReady) {
        if (opState == null) return AdventureMissionState.ANNOUNCED;
        return switch (opState) {
            case "ASSIGNING_MISSION", "RECRUITING_CREW", "LOADING_CARGO", "DOCKED", "IDLE" -> AdventureMissionState.ANNOUNCED;
            case "BOARDING" -> AdventureMissionState.BOARDING_WINDOW;
            case "DEPARTING", "NAVIGATING", "ESCORTING", "PATROLLING" -> AdventureMissionState.UNDERWAY;
            case "EXPLORING", "FISHING", "TRADING", "LANDING_PARTY", "NAVAL_ENCOUNTER", "PURSUING" -> AdventureMissionState.IN_MISSION;
            case "RETURNING_HOME", "UNLOADING_CARGO", "APPROACHING_DESTINATION", "DOCKING" ->
                hasDiscoveryReady ? AdventureMissionState.RETURNING_WITH_INFORMATION : AdventureMissionState.UNDERWAY;
            case "DESTROYED", "ABANDONED", "STRANDED" -> AdventureMissionState.FAILED;
            default -> AdventureMissionState.UNDERWAY;
        };
    }

    private static AdventureCategory resolveCategory(String civ, String mt) {
        if ("guarani".equals(civ) || "fishing".equals(mt)) return AdventureCategory.GUARANI_FISHING;
        if ("haudenosaunee".equals(civ)) return AdventureCategory.HAUDENOSAUNEE_RIVER_SCOUT;
        if ("hausa".equals(civ)) return AdventureCategory.HAUSA_RIVER_TRADE;
        if ("maya".equals(civ)) return AdventureCategory.MAYA_COASTAL_VOYAGE;
        if ("nordic".equals(civ) || "norse".equals(civ)) {
            return "exploration".equals(mt) ? AdventureCategory.NORDIC_EXPLORATION : AdventureCategory.NORDIC_RAID_OR_DIPLOMACY;
        }
        if ("pirate".equals(civ) || "pirates".equals(civ)) return AdventureCategory.PIRATE_CRUISE;
        return AdventureCategory.MAYA_COASTAL_VOYAGE;
    }

    private static String buildTitle(AdventureCategory cat, @Nullable String shipTypeId) {
        String vesselShort = (shipTypeId == null || shipTypeId.isBlank()) ? "embarcacao" : shipTypeId.replace('_', ' ');
        return cat.displayNamePt + " (" + vesselShort + ")";
    }

    private static String buildSummary(AdventureCategory cat, String targetLabel) {
        return switch (cat) {
            case GUARANI_FISHING -> "Pescaria coletiva guarani ate " + targetLabel + " com divisao justa da captura.";
            case HAUDENOSAUNEE_RIVER_SCOUT -> "Canoagem fluvial haudenosaunee rumo a " + targetLabel + " levando recados e trocas.";
            case HAUSA_RIVER_TRADE -> "Comboio mercante hauca com carga real de armazem rumo a " + targetLabel + ".";
            case MAYA_COASTAL_VOYAGE -> "Navegacao costeira maia levando provisoes e comercio para " + targetLabel + ".";
            case NORDIC_EXPLORATION -> "Expedicao de reconhecimento para mapear " + targetLabel + " e relatar novidades.";
            case NORDIC_RAID_OR_DIPLOMACY -> "Viagem nordica armada com rumo definido apos reconhecimento.";
            case PIRATE_CRUISE -> "Saida de navio pirata para " + targetLabel + "; exige reputacao a bordo.";
            case LAND_PATROL_FALLBACK -> "Patrulha e escolta terrestre junto aos defensores locais.";
        };
    }

    private static int minTrustForCulture(String civ, String mt) {
        if ("pirate".equals(civ) || "pirates".equals(civ)) return 15;
        if ("coastal_raid".equals(mt) || "naval_interception".equals(mt)) return 10;
        if ("maya".equals(civ) || "hausa".equals(civ)) return 0;
        return -5; // Guarani & Haudenosaunee accept peaceful strangers below hostility
    }
}
