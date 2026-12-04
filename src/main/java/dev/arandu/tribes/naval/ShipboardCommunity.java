package dev.arandu.tribes.naval;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import org.jetbrains.annotations.Nullable;

import java.util.*;

/**
 * Floating settlement entity representing an ocean-going ship, pirate vessel, or flagship longship
 * as a persistent community anchored to a moving ship entity rather than a single fixed block.
 * Preserves identities, reputation, history, and survivors even after shipwreck/relocation.
 */
public final class ShipboardCommunity {
    public enum StandingRank {
        HOSTILE(-100, false, false),
        EXPELLED(-100, false, false),
        UNKNOWN(0, false, false),
        SUSPICIOUS(5, false, false),
        TOLERATED_VISITOR(15, false, false),
        TRUSTED_ASSOCIATE(30, false, false),
        PASSENGER(40, true, false),
        RECRUIT_SAILOR(55, true, true),
        REGULAR_CREW(70, true, true),
        QUARTERMASTER_MATE(85, true, true),
        GUNNER_OFFICER(85, true, true),
        FIRST_MATE(95, true, true),
        CAPTAIN(110, true, true);

        public final int minScore;
        public final boolean maySailAboard;
        public final boolean memberOfCrew;

        StandingRank(int minScore, boolean maySailAboard, boolean memberOfCrew) {
            this.minScore = minScore;
            this.maySailAboard = maySailAboard;
            this.memberOfCrew = memberOfCrew;
        }
    }

    public enum VesselEquipmentTier {
        CIVILIAN(0),
        LIGHTLY_ARMED(2),
        ARMED(4),
        WARSHIP(6),
        FLAGSHIP(10);

        public final int defaultMaxCannons;

        VesselEquipmentTier(int defaultMaxCannons) {
            this.defaultMaxCannons = defaultMaxCannons;
        }
    }

    public static final class PlayerStanding {
        public final UUID playerId;
        public StandingRank rank;
        public int score;
        public int fulfilledRequests;
        public int completedVoyages;
        public int repairsAssisted;
        public long lastInteractionTick;
        public boolean permanentResidentOnboard;

        public PlayerStanding(UUID playerId, StandingRank initialRank, int initialScore, long tick) {
            this.playerId = Objects.requireNonNull(playerId);
            this.rank = initialRank;
            this.score = initialScore;
            this.lastInteractionTick = tick;
        }

        public CompoundTag save() {
            CompoundTag t = new CompoundTag();
            t.putUUID("Pl", playerId);
            t.putString("Rank", rank.name());
            t.putInt("Score", score);
            t.putInt("Reqs", fulfilledRequests);
            t.putInt("Voys", completedVoyages);
            t.putInt("Reps", repairsAssisted);
            t.putLong("Tick", lastInteractionTick);
            t.putBoolean("Res", permanentResidentOnboard);
            return t;
        }

        public static PlayerStanding load(CompoundTag t) {
            PlayerStanding p = new PlayerStanding(
                t.getUUID("Pl"),
                StandingRank.valueOf(t.getString("Rank")),
                t.getInt("Score"),
                t.getLong("Tick")
            );
            p.fulfilledRequests = t.getInt("Reqs");
            p.completedVoyages = t.getInt("Voys");
            p.repairsAssisted = t.getInt("Reps");
            p.permanentResidentOnboard = t.getBoolean("Res");
            return p;
        }
    }

    public static final class ShipboardRequest {
        public final UUID requestId;
        public final String itemId;
        public final int neededQuantity;
        public int deliveredQuantity;
        public final String reason;
        public final long createdTick;
        public boolean completed;

        public ShipboardRequest(UUID requestId, String itemId, int neededQuantity, String reason, long createdTick) {
            this.requestId = Objects.requireNonNull(requestId);
            this.itemId = Objects.requireNonNull(itemId);
            this.neededQuantity = Math.max(1, neededQuantity);
            this.reason = reason != null ? reason : "suprimento";
            this.createdTick = createdTick;
        }

        public int remaining() {
            return Math.max(0, neededQuantity - deliveredQuantity);
        }

        public CompoundTag save() {
            CompoundTag t = new CompoundTag();
            t.putUUID("Id", requestId);
            t.putString("Item", itemId);
            t.putInt("Need", neededQuantity);
            t.putInt("Del", deliveredQuantity);
            t.putString("Why", reason);
            t.putLong("Tick", createdTick);
            t.putBoolean("Done", completed);
            return t;
        }

        public static ShipboardRequest load(CompoundTag t) {
            ShipboardRequest r = new ShipboardRequest(
                t.getUUID("Id"),
                t.getString("Item"),
                t.getInt("Need"),
                t.getString("Why"),
                t.getLong("Tick")
            );
            r.deliveredQuantity = t.getInt("Del");
            r.completed = t.getBoolean("Done");
            return r;
        }
    }

    public final UUID communityId;
    public UUID shipId;
    public String shipTypeId;
    public String shipName;
    public String cultureId;
    public String homePortSettlementId;
    public VesselEquipmentTier equipmentTier = VesselEquipmentTier.CIVILIAN;
    public int maxCannons;
    public int installedCannons;
    public BlockPos currentPos;
    public float headingYaw;
    public boolean playerCaptain;
    public @Nullable UUID captainPlayerId;
    public @Nullable UUID npcCaptainId;
    public boolean delegatedAiEnabled;
    public String delegatedOrder = "";
    public @Nullable BlockPos delegatedTargetPos;
    public boolean wrecked;
    public String survivorRefugeSettlementId = "";
    public long createdTick;
    public long lastUpdatedTick;
    public final Map<UUID, PlayerStanding> playerStandings = new LinkedHashMap<>();
    public final List<ShipboardRequest> requests = new ArrayList<>();
    public final List<String> historyLog = new ArrayList<>();

    public ShipboardCommunity(
        UUID communityId,
        UUID shipId,
        String shipTypeId,
        String shipName,
        String cultureId,
        String homePortSettlementId,
        BlockPos currentPos,
        long createdTick
    ) {
        this.communityId = Objects.requireNonNull(communityId);
        this.shipId = Objects.requireNonNull(shipId);
        this.shipTypeId = shipTypeId != null ? shipTypeId : "";
        this.shipName = shipName != null ? shipName : "Navio";
        this.cultureId = cultureId != null ? cultureId : "pirates";
        this.homePortSettlementId = homePortSettlementId != null ? homePortSettlementId : "";
        this.currentPos = currentPos != null ? currentPos.immutable() : BlockPos.ZERO;
        this.createdTick = createdTick;
        this.lastUpdatedTick = createdTick;
    }

    public PlayerStanding getOrCreateStanding(UUID playerId, long nowTick) {
        return playerStandings.computeIfAbsent(playerId, id -> {
            boolean isPirate = "pirate".equalsIgnoreCase(cultureId) || "pirates".equalsIgnoreCase(cultureId);
            StandingRank initial = isPirate ? StandingRank.SUSPICIOUS : StandingRank.UNKNOWN;
            int score = isPirate ? 0 : 10;
            return new PlayerStanding(id, initial, score, nowTick);
        });
    }

    public void addHistory(String entry) {
        if (entry != null && !entry.isBlank()) {
            if (historyLog.size() >= 20) historyLog.remove(0);
            historyLog.add(entry);
        }
    }

    public CompoundTag save() {
        CompoundTag t = new CompoundTag();
        t.putUUID("ComId", communityId);
        t.putUUID("ShipId", shipId);
        t.putString("ShipType", shipTypeId);
        t.putString("Name", shipName);
        t.putString("Culture", cultureId);
        t.putString("Port", homePortSettlementId);
        t.putString("Tier", equipmentTier.name());
        t.putInt("MaxCan", maxCannons);
        t.putInt("InstCan", installedCannons);
        t.putInt("PX", currentPos.getX());
        t.putInt("PY", currentPos.getY());
        t.putInt("PZ", currentPos.getZ());
        t.putFloat("Yaw", headingYaw);
        t.putBoolean("PlCap", playerCaptain);
        if (captainPlayerId != null) t.putUUID("CapPl", captainPlayerId);
        if (npcCaptainId != null) t.putUUID("CapNpc", npcCaptainId);
        t.putBoolean("DelAi", delegatedAiEnabled);
        if (!delegatedOrder.isEmpty()) t.putString("DelOrd", delegatedOrder);
        if (delegatedTargetPos != null) {
            t.putInt("DTX", delegatedTargetPos.getX());
            t.putInt("DTY", delegatedTargetPos.getY());
            t.putInt("DTZ", delegatedTargetPos.getZ());
        }
        t.putBoolean("Wrecked", wrecked);
        if (!survivorRefugeSettlementId.isEmpty()) t.putString("Refuge", survivorRefugeSettlementId);
        t.putLong("CrT", createdTick);
        t.putLong("UpdT", lastUpdatedTick);

        ListTag ps = new ListTag();
        for (PlayerStanding p : playerStandings.values()) ps.add(p.save());
        t.put("Standings", ps);

        ListTag rl = new ListTag();
        for (ShipboardRequest r : requests) rl.add(r.save());
        t.put("Requests", rl);

        ListTag hl = new ListTag();
        for (String h : historyLog) {
            CompoundTag ht = new CompoundTag();
            ht.putString("v", h);
            hl.add(ht);
        }
        t.put("History", hl);
        return t;
    }

    public static ShipboardCommunity load(CompoundTag t) {
        ShipboardCommunity c = new ShipboardCommunity(
            t.getUUID("ComId"),
            t.getUUID("ShipId"),
            t.getString("ShipType"),
            t.getString("Name"),
            t.getString("Culture"),
            t.getString("Port"),
            new BlockPos(t.getInt("PX"), t.getInt("PY"), t.getInt("PZ")),
            t.getLong("CrT")
        );
        if (t.contains("Tier")) c.equipmentTier = VesselEquipmentTier.valueOf(t.getString("Tier"));
        c.maxCannons = t.getInt("MaxCan");
        c.installedCannons = t.getInt("InstCan");
        c.headingYaw = t.getFloat("Yaw");
        c.playerCaptain = t.getBoolean("PlCap");
        if (t.hasUUID("CapPl")) c.captainPlayerId = t.getUUID("CapPl");
        if (t.hasUUID("CapNpc")) c.npcCaptainId = t.getUUID("CapNpc");
        c.delegatedAiEnabled = t.getBoolean("DelAi");
        c.delegatedOrder = t.getString("DelOrd");
        if (t.contains("DTX")) {
            c.delegatedTargetPos = new BlockPos(t.getInt("DTX"), t.getInt("DTY"), t.getInt("DTZ"));
        }
        c.wrecked = t.getBoolean("Wrecked");
        c.survivorRefugeSettlementId = t.getString("Refuge");
        c.lastUpdatedTick = t.getLong("UpdT");

        ListTag ps = t.getList("Standings", Tag.TAG_COMPOUND);
        for (int i = 0; i < ps.size(); i++) {
            PlayerStanding st = PlayerStanding.load(ps.getCompound(i));
            c.playerStandings.put(st.playerId, st);
        }
        ListTag rl = t.getList("Requests", Tag.TAG_COMPOUND);
        for (int i = 0; i < rl.size(); i++) {
            c.requests.add(ShipboardRequest.load(rl.getCompound(i)));
        }
        ListTag hl = t.getList("History", Tag.TAG_COMPOUND);
        for (int i = 0; i < hl.size(); i++) {
            c.historyLog.add(hl.getCompound(i).getString("v"));
        }
        return c;
    }
}
