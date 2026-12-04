package dev.arandu.tribes.adventures;

import dev.arandu.tribes.adventures.AdventureEnums.*;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import org.jetbrains.annotations.Nullable;

import java.util.*;

/**
 * Persistent emergent adventure anchored to a real expedition, fishing trip, or trade voyage.
 * Separates mission progression from individual player participation states cleanly.
 */
public final class AdventureRecord {
    public static final class PlayerParticipation {
        public final UUID playerId;
        public PlayerParticipationState state = PlayerParticipationState.DISCOVERED;
        public PlayerAdventureRole role = PlayerAdventureRole.PASSENGER;
        public long updatedTick;
        public int contributedUnits;
        public int earnedShareItems;
        public boolean rewardClaimed;
        public String note = "";

        public PlayerParticipation(UUID playerId, long updatedTick) {
            this.playerId = Objects.requireNonNull(playerId);
            this.updatedTick = updatedTick;
        }

        public CompoundTag save() {
            CompoundTag t = new CompoundTag();
            t.putUUID("Pl", playerId);
            t.putString("St", state.name());
            t.putString("Rl", role.name());
            t.putLong("Upd", updatedTick);
            t.putInt("Contrib", contributedUnits);
            t.putInt("Share", earnedShareItems);
            t.putBoolean("Claimed", rewardClaimed);
            if (!note.isEmpty()) t.putString("Note", note);
            return t;
        }

        public static PlayerParticipation load(CompoundTag t) {
            PlayerParticipation p = new PlayerParticipation(t.getUUID("Pl"), t.getLong("Upd"));
            p.state = PlayerParticipationState.valueOf(t.getString("St"));
            p.role = PlayerAdventureRole.valueOf(t.getString("Rl"));
            p.contributedUnits = t.getInt("Contrib");
            p.earnedShareItems = t.getInt("Share");
            p.rewardClaimed = t.getBoolean("Claimed");
            p.note = t.getString("Note");
            return p;
        }
    }

    public final UUID adventureId;
    public final UUID missionId;
    public final @Nullable UUID shipId;
    public String shipTypeId;
    public String cultureId;
    public String originSettlementId;
    public String targetSettlementId;
    public AdventureCategory category;
    public AdventureMissionState missionState = AdventureMissionState.ANNOUNCED;
    public String title;
    public String objectiveSummary;
    public String plannedDestinationLabel;
    public @Nullable BlockPos originPos;
    public @Nullable BlockPos destinationPos;
    public boolean oceanCapable;
    public int minTrustRequired;
    public int maxPassengerSlots;
    public long createdTick;
    public long departureDeadlineTick;
    public long lastUpdatedTick;
    public String outcomeSummary = "";
    public String discoveredRegionKey = "";
    public String discoveredCultureId = "";
    public final Map<UUID, PlayerParticipation> participants = new LinkedHashMap<>();
    public final List<String> journalNotes = new ArrayList<>();

    public AdventureRecord(
        UUID adventureId,
        UUID missionId,
        @Nullable UUID shipId,
        String shipTypeId,
        String cultureId,
        String originSettlementId,
        String targetSettlementId,
        AdventureCategory category,
        String title,
        String objectiveSummary,
        String plannedDestinationLabel,
        long createdTick,
        long departureDeadlineTick
    ) {
        this.adventureId = Objects.requireNonNull(adventureId);
        this.missionId = Objects.requireNonNull(missionId);
        this.shipId = shipId;
        this.shipTypeId = shipTypeId != null ? shipTypeId : "";
        this.cultureId = cultureId != null ? cultureId : "neutral";
        this.originSettlementId = originSettlementId != null ? originSettlementId : "";
        this.targetSettlementId = targetSettlementId != null ? targetSettlementId : "";
        this.category = category;
        this.title = title;
        this.objectiveSummary = objectiveSummary;
        this.plannedDestinationLabel = plannedDestinationLabel;
        this.createdTick = createdTick;
        this.departureDeadlineTick = departureDeadlineTick;
        this.lastUpdatedTick = createdTick;
    }

    public PlayerParticipation getOrCreateParticipant(UUID playerId, long nowTick) {
        return participants.computeIfAbsent(playerId, id -> new PlayerParticipation(id, nowTick));
    }

    public void addJournalNote(String note) {
        if (note != null && !note.isBlank() && !journalNotes.contains(note)) {
            if (journalNotes.size() >= 12) journalNotes.remove(0);
            journalNotes.add(note);
        }
    }

    public int countActiveOnboardPlayers() {
        int c = 0;
        for (PlayerParticipation p : participants.values()) {
            if (p.state == PlayerParticipationState.BOARDED || p.state == PlayerParticipationState.ACTIVE_IN_MISSION) {
                c++;
            }
        }
        return c;
    }

    public CompoundTag save() {
        CompoundTag t = new CompoundTag();
        t.putUUID("AdvId", adventureId);
        t.putUUID("MisId", missionId);
        if (shipId != null) t.putUUID("ShipId", shipId);
        t.putString("ShipType", shipTypeId);
        t.putString("Culture", cultureId);
        t.putString("Origin", originSettlementId);
        t.putString("Target", targetSettlementId);
        t.putString("Cat", category.name());
        t.putString("State", missionState.name());
        t.putString("Title", title);
        t.putString("Obj", objectiveSummary);
        t.putString("DestLbl", plannedDestinationLabel);
        if (originPos != null) {
            t.putInt("OX", originPos.getX());
            t.putInt("OY", originPos.getY());
            t.putInt("OZ", originPos.getZ());
        }
        if (destinationPos != null) {
            t.putInt("DX", destinationPos.getX());
            t.putInt("DY", destinationPos.getY());
            t.putInt("DZ", destinationPos.getZ());
        }
        t.putBoolean("Ocean", oceanCapable);
        t.putInt("MinTrust", minTrustRequired);
        t.putInt("MaxPass", maxPassengerSlots);
        t.putLong("CrT", createdTick);
        t.putLong("DepT", departureDeadlineTick);
        t.putLong("UpdT", lastUpdatedTick);
        t.putString("Outcome", outcomeSummary);
        t.putString("DiscReg", discoveredRegionKey);
        t.putString("DiscCul", discoveredCultureId);
        ListTag plist = new ListTag();
        for (PlayerParticipation p : participants.values()) {
            plist.add(p.save());
        }
        t.put("Parts", plist);
        ListTag notes = new ListTag();
        for (String n : journalNotes) {
            CompoundTag nt = new CompoundTag();
            nt.putString("v", n);
            notes.add(nt);
        }
        t.put("Notes", notes);
        return t;
    }

    public static AdventureRecord load(CompoundTag t) {
        AdventureRecord r = new AdventureRecord(
            t.getUUID("AdvId"),
            t.getUUID("MisId"),
            t.hasUUID("ShipId") ? t.getUUID("ShipId") : null,
            t.getString("ShipType"),
            t.getString("Culture"),
            t.getString("Origin"),
            t.getString("Target"),
            AdventureCategory.valueOf(t.getString("Cat")),
            t.getString("Title"),
            t.getString("Obj"),
            t.getString("DestLbl"),
            t.getLong("CrT"),
            t.getLong("DepT")
        );
        r.missionState = AdventureMissionState.valueOf(t.getString("State"));
        if (t.contains("OX")) r.originPos = new BlockPos(t.getInt("OX"), t.getInt("OY"), t.getInt("OZ"));
        if (t.contains("DX")) r.destinationPos = new BlockPos(t.getInt("DX"), t.getInt("DY"), t.getInt("DZ"));
        r.oceanCapable = t.getBoolean("Ocean");
        r.minTrustRequired = t.getInt("MinTrust");
        r.maxPassengerSlots = t.getInt("MaxPass");
        r.lastUpdatedTick = t.getLong("UpdT");
        r.outcomeSummary = t.getString("Outcome");
        r.discoveredRegionKey = t.getString("DiscReg");
        r.discoveredCultureId = t.getString("DiscCul");
        ListTag plist = t.getList("Parts", Tag.TAG_COMPOUND);
        for (int i = 0; i < plist.size(); i++) {
            PlayerParticipation p = PlayerParticipation.load(plist.getCompound(i));
            r.participants.put(p.playerId, p);
        }
        ListTag notes = t.getList("Notes", Tag.TAG_COMPOUND);
        for (int i = 0; i < notes.size(); i++) {
            r.journalNotes.add(notes.getCompound(i).getString("v"));
        }
        return r;
    }
}
