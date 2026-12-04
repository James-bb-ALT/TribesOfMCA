package dev.arandu.tribes.chronicle;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.StringTag;
import net.minecraft.nbt.Tag;
import org.jetbrains.annotations.Nullable;

import java.util.*;

/**
 * Diegetic epistemic separation layer: tracks what each Settlement, Historian NPC, and Player
 * legitimately knows via direct witness or physical messengers/caravans/cartographers.
 */
public final class KnowledgeLayerRegistry {
    public enum ChroniclerRole {
        NONE,
        LOCAL_SCRIBE,
        HISTORIAN,
        ORAL_STORYTELLER
    }

    public static final class SettlementKnowledge {
        public final String settlementId;
        public final Set<UUID> knownEntryIds = new LinkedHashSet<>();
        public final Set<String> knownSettlementIds = new LinkedHashSet<>();
        public final Map<String, Long> lastContactTick = new LinkedHashMap<>();

        SettlementKnowledge(String settlementId) {
            this.settlementId = Objects.requireNonNull(settlementId);
            this.knownSettlementIds.add(settlementId);
        }

        public CompoundTag save() {
            CompoundTag t = new CompoundTag();
            t.putString("Sid", settlementId);
            ListTag evs = new ListTag();
            for (UUID u : knownEntryIds) evs.add(StringTag.valueOf(u.toString()));
            t.put("Entries", evs);
            ListTag knownSets = new ListTag();
            for (String s : knownSettlementIds) knownSets.add(StringTag.valueOf(s));
            t.put("Sets", knownSets);
            CompoundTag contacts = new CompoundTag();
            lastContactTick.forEach(contacts::putLong);
            t.put("Contacts", contacts);
            return t;
        }

        public static SettlementKnowledge load(CompoundTag t) {
            SettlementKnowledge sk = new SettlementKnowledge(t.getString("Sid"));
            ListTag evs = t.getList("Entries", Tag.TAG_STRING);
            for (int i = 0; i < evs.size(); i++) {
                try { sk.knownEntryIds.add(UUID.fromString(evs.getString(i))); } catch (Exception ignored) {}
            }
            ListTag sets = t.getList("Sets", Tag.TAG_STRING);
            for (int i = 0; i < sets.size(); i++) sk.knownSettlementIds.add(sets.getString(i));
            CompoundTag contacts = t.getCompound("Contacts");
            for (String k : contacts.getAllKeys()) sk.lastContactTick.put(k, contacts.getLong(k));
            return sk;
        }
    }

    public static final class NpcMemoryProfile {
        public final UUID npcId;
        public ChroniclerRole role = ChroniclerRole.NONE;
        public String cultureId = "guarani";
        public final List<UUID> rememberedEntryIds = new ArrayList<>();
        public final Set<String> oralTraditions = new LinkedHashSet<>();

        public NpcMemoryProfile(UUID npcId) {
            this.npcId = Objects.requireNonNull(npcId);
        }

        public CompoundTag save() {
            CompoundTag t = new CompoundTag();
            t.putUUID("Npc", npcId);
            t.putString("Role", role.name());
            t.putString("Civ", cultureId);
            ListTag ids = new ListTag();
            for (UUID u : rememberedEntryIds) ids.add(StringTag.valueOf(u.toString()));
            t.put("Mem", ids);
            ListTag oral = new ListTag();
            for (String o : oralTraditions) oral.add(StringTag.valueOf(o));
            t.put("Oral", oral);
            return t;
        }

        public static NpcMemoryProfile load(CompoundTag t) {
            NpcMemoryProfile p = new NpcMemoryProfile(t.getUUID("Npc"));
            try { p.role = ChroniclerRole.valueOf(t.getString("Role")); } catch (Exception ignored) {}
            if (t.contains("Civ")) p.cultureId = t.getString("Civ");
            ListTag ids = t.getList("Mem", Tag.TAG_STRING);
            for (int i = 0; i < ids.size(); i++) {
                try { p.rememberedEntryIds.add(UUID.fromString(ids.getString(i))); } catch (Exception ignored) {}
            }
            ListTag oral = t.getList("Oral", Tag.TAG_STRING);
            for (int i = 0; i < oral.size(); i++) p.oralTraditions.add(oral.getString(i));
            return p;
        }
    }

    public static final class PlayerKnowledge {
        public final UUID playerId;
        public final Set<String> discoveredSettlementIds = new LinkedHashSet<>();
        public final Set<UUID> readChronicleEntries = new LinkedHashSet<>();

        public PlayerKnowledge(UUID playerId) {
            this.playerId = Objects.requireNonNull(playerId);
        }

        public CompoundTag save() {
            CompoundTag t = new CompoundTag();
            t.putUUID("Pl", playerId);
            ListTag sets = new ListTag();
            for (String s : discoveredSettlementIds) sets.add(StringTag.valueOf(s));
            t.put("Sets", sets);
            ListTag entries = new ListTag();
            for (UUID u : readChronicleEntries) entries.add(StringTag.valueOf(u.toString()));
            t.put("Entries", entries);
            return t;
        }

        public static PlayerKnowledge load(CompoundTag t) {
            PlayerKnowledge pk = new PlayerKnowledge(t.getUUID("Pl"));
            ListTag sets = t.getList("Sets", Tag.TAG_STRING);
            for (int i = 0; i < sets.size(); i++) pk.discoveredSettlementIds.add(sets.getString(i));
            ListTag entries = t.getList("Entries", Tag.TAG_STRING);
            for (int i = 0; i < entries.size(); i++) {
                try { pk.readChronicleEntries.add(UUID.fromString(entries.getString(i))); } catch (Exception ignored) {}
            }
            return pk;
        }
    }

    private final Map<String, SettlementKnowledge> settlementKnowledge = new LinkedHashMap<>();
    private final Map<UUID, NpcMemoryProfile> npcMemories = new LinkedHashMap<>();
    private final Map<UUID, PlayerKnowledge> playerKnowledge = new LinkedHashMap<>();

    public synchronized void witnessAtSettlement(String settlementId, UUID entryId) {
        if (settlementId == null || settlementId.isBlank() || entryId == null) return;
        settlementKnowledge.computeIfAbsent(settlementId, SettlementKnowledge::new).knownEntryIds.add(entryId);
    }

    /**
     * Diegetic rumor/messenger propagation: physically arrived caravans, cartographers, or migrants
     * transfer historical knowledge and settlement awareness between settlements.
     */
    public synchronized int propagateBetweenSettlements(
        String fromSettlementId,
        String toSettlementId,
        long nowTick,
        int maxEntriesToShare
    ) {
        if (fromSettlementId == null || toSettlementId == null || fromSettlementId.equals(toSettlementId)) return 0;
        SettlementKnowledge src = settlementKnowledge.computeIfAbsent(fromSettlementId, SettlementKnowledge::new);
        SettlementKnowledge dst = settlementKnowledge.computeIfAbsent(toSettlementId, SettlementKnowledge::new);
        dst.knownSettlementIds.add(fromSettlementId);
        dst.knownSettlementIds.addAll(src.knownSettlementIds);
        dst.lastContactTick.put(fromSettlementId, nowTick);
        src.knownSettlementIds.add(toSettlementId);
        src.lastContactTick.put(toSettlementId, nowTick);

        int shared = 0;
        for (UUID entryId : src.knownEntryIds) {
            if (dst.knownEntryIds.add(entryId)) {
                shared++;
                if (shared >= Math.max(1, maxEntriesToShare)) break;
            }
        }
        return shared;
    }

    public synchronized boolean doesSettlementKnow(String settlementId, UUID entryId) {
        SettlementKnowledge sk = settlementKnowledge.get(settlementId);
        return sk != null && sk.knownEntryIds.contains(entryId);
    }

    public synchronized boolean doesSettlementKnowOther(String settlementId, String otherSettlementId) {
        SettlementKnowledge sk = settlementKnowledge.get(settlementId);
        return sk != null && sk.knownSettlementIds.contains(otherSettlementId);
    }

    public synchronized NpcMemoryProfile appointChronicler(UUID npcId, ChroniclerRole role, String cultureId) {
        NpcMemoryProfile prof = npcMemories.computeIfAbsent(npcId, NpcMemoryProfile::new);
        prof.role = role != null ? role : ChroniclerRole.LOCAL_SCRIBE;
        if (cultureId != null && !cultureId.isBlank()) prof.cultureId = cultureId;
        return prof;
    }

    public synchronized void recordOralTradition(UUID npcId, @Nullable UUID entryId, String summary) {
        NpcMemoryProfile prof = npcMemories.computeIfAbsent(npcId, NpcMemoryProfile::new);
        if (entryId != null && !prof.rememberedEntryIds.contains(entryId)) {
            prof.rememberedEntryIds.add(entryId);
        }
        if (summary != null && !summary.isBlank()) {
            prof.oralTraditions.add(summary);
        }
    }

    public synchronized PlayerKnowledge forPlayer(UUID playerId) {
        return playerKnowledge.computeIfAbsent(playerId, PlayerKnowledge::new);
    }

    public synchronized @Nullable NpcMemoryProfile npcProfile(UUID npcId) {
        return npcMemories.get(npcId);
    }

    public synchronized CompoundTag save() {
        CompoundTag tag = new CompoundTag();
        ListTag sList = new ListTag();
        for (var sk : settlementKnowledge.values()) sList.add(sk.save());
        tag.put("Settlements", sList);
        ListTag nList = new ListTag();
        for (var np : npcMemories.values()) nList.add(np.save());
        tag.put("Npcs", nList);
        ListTag pList = new ListTag();
        for (var pk : playerKnowledge.values()) pList.add(pk.save());
        tag.put("Players", pList);
        return tag;
    }

    public synchronized void load(CompoundTag tag) {
        settlementKnowledge.clear();
        npcMemories.clear();
        playerKnowledge.clear();
        if (tag == null) return;
        ListTag sList = tag.getList("Settlements", Tag.TAG_COMPOUND);
        for (int i = 0; i < sList.size(); i++) {
            SettlementKnowledge sk = SettlementKnowledge.load(sList.getCompound(i));
            settlementKnowledge.put(sk.settlementId, sk);
        }
        ListTag nList = tag.getList("Npcs", Tag.TAG_COMPOUND);
        for (int i = 0; i < nList.size(); i++) {
            NpcMemoryProfile np = NpcMemoryProfile.load(nList.getCompound(i));
            npcMemories.put(np.npcId, np);
        }
        ListTag pList = tag.getList("Players", Tag.TAG_COMPOUND);
        for (int i = 0; i < pList.size(); i++) {
            PlayerKnowledge pk = PlayerKnowledge.load(pList.getCompound(i));
            playerKnowledge.put(pk.playerId, pk);
        }
    }
}
