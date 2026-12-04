package dev.arandu.tribes.adventures;

import dev.arandu.tribes.adventures.AdventureEnums.AdventureMissionState;
import dev.arandu.tribes.adventures.AdventureEnums.PlayerAdventureRole;
import dev.arandu.tribes.adventures.AdventureEnums.PlayerParticipationState;
import dev.arandu.tribes.naval.OptionalNavalIntegration;
import dev.arandu.tribes.naval.TribesNavalBridge;
import dev.arandu.tribes.politics.CommunityLedger;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import org.jetbrains.annotations.Nullable;

import java.util.*;

/**
 * Authoritative runtime coordinator for emergent adventures anchored in real naval missions,
 * discovery returns, organic conversations, and land fallbacks when Small Ships is absent.
 */
public final class AdventureManager {
    private final Map<UUID, AdventureRecord> adventures = new LinkedHashMap<>();
    private final Map<UUID, UUID> adventureByMissionId = new LinkedHashMap<>();
    private final List<String> discoveryLog = new ArrayList<>();
    private final SettlementConversationDirector conversationDirector = new SettlementConversationDirector();

    public Map<UUID, AdventureRecord> adventures() {
        return Collections.unmodifiableMap(adventures);
    }

    public List<String> discoveryLog() {
        return Collections.unmodifiableList(discoveryLog);
    }

    public SettlementConversationDirector conversations() {
        return conversationDirector;
    }

    public @Nullable AdventureRecord getAdventure(UUID adventureId) {
        return adventureId == null ? null : adventures.get(adventureId);
    }

    public @Nullable AdventureRecord findBestAdventureForSettlement(String settlementId) {
        for (AdventureRecord a : adventures.values()) {
            if (!a.missionState.terminal && settlementId.equals(a.originSettlementId)) {
                return a;
            }
        }
        return null;
    }

    public @Nullable AdventureRecord findNearestJoinable(BlockPos pos, double maxDist) {
        AdventureRecord best = null;
        double bestDistSq = maxDist * maxDist;
        for (AdventureRecord a : adventures.values()) {
            if (a.missionState.terminal || a.originPos == null) continue;
            double dSq = a.originPos.distSqr(pos);
            if (dSq <= bestDistSq) {
                bestDistSq = dSq;
                best = a;
            }
        }
        return best;
    }

    public AdventureRecord registerAdventure(AdventureRecord rec) {
        adventures.put(rec.adventureId, rec);
        adventureByMissionId.put(rec.missionId, rec.adventureId);
        return rec;
    }

    public void syncFromRuntime(ServerLevel level, @Nullable CommunityLedger ledger, long nowTick) {
        if (!OptionalNavalIntegration.capabilities().emergentAdventuresActive()) {
            return;
        }
        if (!OptionalNavalIntegration.isNavalSimulationActive()) {
            // Pause underway naval adventures cleanly without destroying state if Small Ships was disabled mid-save
            for (AdventureRecord rec : adventures.values()) {
                if (rec.shipId != null && !rec.missionState.terminal
                    && rec.missionState != AdventureMissionState.PAUSED_CAPABILITY_UNAVAILABLE) {
                    rec.missionState = AdventureMissionState.PAUSED_CAPABILITY_UNAVAILABLE;
                    rec.lastUpdatedTick = nowTick;
                }
            }
            return;
        }

        // 1. Drain genuine completed discoveries & turn them into facts + follow-up adventures
        List<TribesNavalBridge.DiscoverySnapshot> discoveries = TribesNavalBridge.drainCompletedDiscoveries(level);
        for (TribesNavalBridge.DiscoverySnapshot d : discoveries) {
            recordDiscoveryFact(d, ledger, nowTick);
        }

        // 2. Sync active real naval missions
        List<TribesNavalBridge.MissionSnapshot> liveMissions = TribesNavalBridge.queryActiveMissions(level);
        Set<UUID> seenMissions = new HashSet<>();
        for (TribesNavalBridge.MissionSnapshot m : liveMissions) {
            seenMissions.add(m.missionId());
            UUID existingAdvId = adventureByMissionId.get(m.missionId());
            AdventureRecord adv = existingAdvId != null ? adventures.get(existingAdvId) : null;
            if (adv == null) {
                adv = EmergentQuestProvider.fromNavalMission(m, nowTick);
                registerAdventure(adv);
            } else {
                boolean hasDiscoveryInfo = !adv.discoveredRegionKey.isEmpty();
                AdventureMissionState nextState = EmergentQuestProvider.mapOperationalState(m.operationalState(), hasDiscoveryInfo);
                if (nextState == AdventureMissionState.UNDERWAY && adv.missionState != AdventureMissionState.UNDERWAY) {
                    MissionParticipationService.onMissionDepartedWithoutPlayerTolerance(adv, nowTick);
                }
                adv.missionState = nextState;
                adv.lastUpdatedTick = nowTick;
                if (m.destinationPos() != null) {
                    adv.destinationPos = m.destinationPos();
                }
                adv.maxPassengerSlots = Math.max(1, m.passengerSeatsFree());
            }
        }

        // 3. Complete adventures whose missions finished cleanly since last sync
        for (AdventureRecord adv : adventures.values()) {
            if (adv.shipId != null && !adv.missionState.terminal
                && adv.missionState != AdventureMissionState.PAUSED_CAPABILITY_UNAVAILABLE
                && !seenMissions.contains(adv.missionId)) {
                adv.missionState = AdventureMissionState.COMPLETED;
                adv.lastUpdatedTick = nowTick;
                if (adv.outcomeSummary.isEmpty()) {
                    adv.outcomeSummary = "Embarcacao retornou ao porto e concluiu sua rota.";
                }
                MissionParticipationService.onMissionCompleted(adv, nowTick);
            }
        }

        // Prune very old terminal adventures beyond cap 64
        if (adventures.size() > 64) {
            Iterator<Map.Entry<UUID, AdventureRecord>> it = adventures.entrySet().iterator();
            while (adventures.size() > 48 && it.hasNext()) {
                AdventureRecord r = it.next().getValue();
                if (r.missionState.terminal) {
                    adventureByMissionId.remove(r.missionId);
                    it.remove();
                }
            }
        }
    }

    public void recordDiscoveryFact(
        TribesNavalBridge.DiscoverySnapshot d,
        @Nullable CommunityLedger ledger,
        long nowTick
    ) {
        String note = String.format(
            "[Descoberta tick=%d] %s (%s) explorou setor %s -> decisao=%s%s",
            d.discoveredTick(),
            d.originSettlementId(),
            d.originCultureId(),
            d.regionKey(),
            d.contextualDecision(),
            d.foundSettlementId().isEmpty() ? "" : (" (contato: " + d.foundSettlementId() + "/" + d.foundCultureId() + ")")
        );
        if (discoveryLog.size() >= 48) discoveryLog.remove(0);
        discoveryLog.add(note);

        // Attach discovery info to active voyage adventure & convert to RETURNING_WITH_INFORMATION
        for (AdventureRecord adv : adventures.values()) {
            if (d.shipId().equals(adv.shipId) && !adv.missionState.terminal) {
                adv.discoveredRegionKey = d.regionKey();
                adv.discoveredCultureId = d.foundCultureId();
                adv.outcomeSummary = d.contextualDecision();
                adv.missionState = AdventureMissionState.RETURNING_WITH_INFORMATION;
                adv.addJournalNote(note);
                break;
            }
        }

        // Create authentic follow-up opportunity based on contextual discovery
        if (OptionalNavalIntegration.capabilities().explorationDiscoveryActive()) {
            AdventureRecord followUp = EmergentQuestProvider.createFollowUpFromDiscovery(d, nowTick);
            if (!adventures.containsKey(followUp.adventureId)) {
                registerAdventure(followUp);
            }
        }

        // Share genuine maritime discovery into Tribes ledger rumor system if origin exists
        if (ledger != null) {
            for (CommunityLedger.Community c : ledger.communities()) {
                if (d.originCultureId().equalsIgnoreCase(c.culture) || c.id.toString().equals(d.originSettlementId())) {
                    ledger.record(c, "EXPLORATION_DISCOVERY", d.regionKey() + ":" + d.contextualDecision(), d.captainId(), null, nowTick, 2);
                    break;
                }
            }
        }
    }

    public MissionParticipationService.ActionResult applyPlayer(
        UUID adventureId,
        UUID playerId,
        PlayerAdventureRole role,
        int playerTrust,
        boolean hostile,
        long nowTick
    ) {
        AdventureRecord adv = adventures.get(adventureId);
        return MissionParticipationService.apply(adv, playerId, role, playerTrust, hostile, nowTick);
    }

    public MissionParticipationService.ActionResult boardPlayer(
        UUID adventureId,
        UUID playerId,
        long nowTick,
        @Nullable ServerLevel level,
        @Nullable Entity playerEntity
    ) {
        AdventureRecord adv = adventures.get(adventureId);
        return MissionParticipationService.board(adv, playerId, nowTick, level, playerEntity);
    }

    public MissionParticipationService.ActionResult leavePlayer(
        UUID adventureId,
        UUID playerId,
        boolean voluntaryAbandon,
        long nowTick,
        @Nullable ServerLevel level,
        @Nullable Entity playerEntity
    ) {
        AdventureRecord adv = adventures.get(adventureId);
        return MissionParticipationService.leaveOrAbandon(adv, playerId, voluntaryAbandon, nowTick, level, playerEntity);
    }

    public CompoundTag save() {
        CompoundTag t = new CompoundTag();
        ListTag list = new ListTag();
        for (AdventureRecord a : adventures.values()) {
            list.add(a.save());
        }
        t.put("Advs", list);
        ListTag logs = new ListTag();
        for (String l : discoveryLog) {
            CompoundTag lt = new CompoundTag();
            lt.putString("v", l);
            logs.add(lt);
        }
        t.put("Discs", logs);
        return t;
    }

    public void load(CompoundTag t) {
        adventures.clear();
        adventureByMissionId.clear();
        discoveryLog.clear();
        ListTag list = t.getList("Advs", Tag.TAG_COMPOUND);
        for (int i = 0; i < list.size(); i++) {
            AdventureRecord a = AdventureRecord.load(list.getCompound(i));
            registerAdventure(a);
        }
        ListTag logs = t.getList("Discs", Tag.TAG_COMPOUND);
        for (int i = 0; i < logs.size(); i++) {
            discoveryLog.add(logs.getCompound(i).getString("v"));
        }
    }
}
