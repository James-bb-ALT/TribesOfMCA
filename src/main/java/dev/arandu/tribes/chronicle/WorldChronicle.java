package dev.arandu.tribes.chronicle;

import dev.arandu.tribes.events.DomainEvent;
import dev.arandu.tribes.events.DomainEventType;
import dev.arandu.tribes.events.GlobalEventBus;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import org.jetbrains.annotations.Nullable;

import java.nio.charset.StandardCharsets;
import java.util.*;

/**
 * Persistent World Chronicle consuming ONLY confirmed Global Event Bus events.
 * Performs relevance filtering, event coalescing, year compaction, diegetic knowledge layers,
 * and full NBT serialization.
 */
public final class WorldChronicle {
    public static final int MAX_DETAILED_ENTRIES = 1024;

    public record AnnualDigest(int worldYear, int eventCount, List<String> majorHeadlines) {
        public CompoundTag save() {
            CompoundTag t = new CompoundTag();
            t.putInt("Year", worldYear);
            t.putInt("Count", eventCount);
            ListTag h = new ListTag();
            for (String s : majorHeadlines) h.add(net.minecraft.nbt.StringTag.valueOf(s));
            t.put("Heads", h);
            return t;
        }
        public static AnnualDigest load(CompoundTag t) {
            ListTag h = t.getList("Heads", Tag.TAG_STRING);
            List<String> list = new ArrayList<>(h.size());
            for (int i = 0; i < h.size(); i++) list.add(h.getString(i));
            return new AnnualDigest(t.getInt("Year"), t.getInt("Count"), list);
        }
    }

    private final List<ChronicleEntry> entries = new ArrayList<>();
    private final Set<UUID> seenSourceEventIds = new HashSet<>();
    private final List<AnnualDigest> annualDigests = new ArrayList<>();
    private final KnowledgeLayerRegistry knowledge = new KnowledgeLayerRegistry();
    private int maxDetailedCapacity = MAX_DETAILED_ENTRIES;

    public WorldChronicle() {}

    public void attachToEventBus(GlobalEventBus bus) {
        if (bus == null) return;
        bus.subscribeConfirmed("world_chronicle", this::ingestConfirmedEvent);
    }

    public synchronized void setMaxDetailedCapacity(int cap) {
        this.maxDetailedCapacity = Math.max(32, cap);
    }

    public synchronized @Nullable ChronicleEntry ingestConfirmedEvent(DomainEvent event) {
        if (event == null || !event.isConfirmed()) return null;
        if (!shouldRecord(event)) return null;
        if (!seenSourceEventIds.add(event.eventId)) return null;

        int day = (int) (Math.max(0L, event.gameTime) / 24000L) + 1;
        // Coalesce repeated local construction/logging entries at the same settlement & day
        if (event.significance.rank <= DomainEvent.Significance.LOCAL.rank && !entries.isEmpty()) {
            ChronicleEntry tail = entries.get(entries.size() - 1);
            if (tail.eventType == event.eventType
                && tail.worldDay == day
                && Objects.equals(tail.settlementId, event.settlementId)) {
                tail.coalescedCount++;
                return tail;
            }
        }

        String headline = buildHeadline(event);
        String body = buildNarrative(event);
        UUID eid = UUID.nameUUIDFromBytes(("chronicle:" + event.eventId).getBytes(StandardCharsets.UTF_8));
        List<String> tags = List.of(
            event.eventType.name(),
            event.civilizationId != null ? event.civilizationId : "neutral",
            event.significance.name()
        );
        ChronicleEntry entry = new ChronicleEntry(
            eid, event.eventId, event.eventType, event.gameTime, event.significance,
            event.settlementId, event.civilizationId, headline, body, tags
        );
        entries.add(entry);
        if (event.settlementId != null) {
            knowledge.witnessAtSettlement(event.settlementId, entry.entryId);
        }
        compactIfNeeded();
        return entry;
    }

    private static boolean shouldRecord(DomainEvent ev) {
        if (ev.significance == DomainEvent.Significance.TRIVIAL) return false;
        if (ev.visibility == DomainEvent.Visibility.INTERNAL && ev.significance.rank < DomainEvent.Significance.REGIONAL.rank) {
            return false;
        }
        return true;
    }

    private void compactIfNeeded() {
        while (entries.size() > maxDetailedCapacity) {
            int earliestYear = entries.get(0).worldYear;
            List<ChronicleEntry> yearBatch = new ArrayList<>();
            for (ChronicleEntry ce : entries) {
                if (ce.worldYear == earliestYear) yearBatch.add(ce);
                else break;
            }
            if (yearBatch.isEmpty()) break;
            List<String> highlights = new ArrayList<>();
            for (ChronicleEntry ce : yearBatch) {
                if (ce.significance.rank >= DomainEvent.Significance.REGIONAL.rank && highlights.size() < 6) {
                    highlights.add(ce.formattedDate() + ": " + ce.headline);
                }
            }
            if (highlights.isEmpty()) highlights.add(yearBatch.get(0).headline);
            annualDigests.add(new AnnualDigest(earliestYear, yearBatch.size(), highlights));
            entries.removeAll(yearBatch);
        }
    }

    private static String buildHeadline(DomainEvent ev) {
        String s = ev.settlementId != null ? ev.settlementId : "Mundo";
        return switch (ev.eventType) {
            case SETTLEMENT_FOUNDED, SETTLEMENT_DISCOVERED -> "Fundacao / Descoberta de " + s;
            case SETTLEMENT_EXPANDED -> "Expansao urbana em " + s;
            case SETTLEMENT_ABANDONED -> "Abandono de " + s;
            case SETTLEMENT_DESTROYED -> "Ruina de " + s;
            case SETTLEMENT_REOCCUPIED -> "Reocupacao de " + s;
            case SETTLEMENT_REPAIRED -> "Reconstrucao em " + s;
            case SETTLEMENT_BECAME_MULTICULTURAL -> s + " torna-se multicultural";
            case CARAVAN_LAUNCHED -> "Caravana parte de " + s;
            case CARAVAN_ARRIVED -> "Caravana alcança destino em " + s;
            case TRADE_EXECUTED -> "Comercio firmado em " + s;
            case BRIDGE_PLANNED, BRIDGE_OPENED, BRIDGE_COMPLETED -> "Ponte cultural conectando rotas em " + s;
            case ROAD_ESTABLISHED, ROAD_UPGRADED -> "Estrada consolidada em " + s;
            case MIGRATION_COMPLETED -> "Migracao acolhida em " + s;
            case EXODUS_STARTED -> "Exodo populacional a partir de " + s;
            case RUIN_DISCOVERED -> "Ruinas historicas redescobertas em " + s;
            case WAR_DECLARED -> "Guerra declarada envolvendo " + s;
            case TREATY_SIGNED -> "Tratado assinado por " + s;
            case SHIP_LAUNCHED -> "Embarcacao lancada ao mar em " + s;
            default -> ev.eventType.name().replace('_', ' ') + " (" + s + ")";
        };
    }

    private static String buildNarrative(DomainEvent ev) {
        String civ = ev.civilizationId != null ? ev.civilizationId : "comunidade livre";
        String s = ev.settlementId != null ? ev.settlementId : "fronteira desconhecida";
        String cause = ev.payloadString("cause", "");
        String target = ev.payloadString("destination", ev.payloadString("targetSettlement", ""));
        StringBuilder sb = new StringBuilder();
        sb.append("Em ").append(s).append(" (").append(civ).append("), ocorreu ");
        sb.append(ev.eventType.name().toLowerCase(Locale.ROOT).replace('_', ' ')).append('.');
        if (!target.isBlank()) sb.append(" Destino: ").append(target).append('.');
        if (!cause.isBlank()) sb.append(" Motivo: ").append(cause).append('.');
        if (ev.hasPosition) {
            sb.append(" Local: [").append(ev.posX).append(", ").append(ev.posY).append(", ").append(ev.posZ).append("].");
        }
        return sb.toString();
    }

    public synchronized List<ChronicleEntry> allEntries() {
        return Collections.unmodifiableList(new ArrayList<>(entries));
    }

    public synchronized List<ChronicleEntry> entriesForSettlement(String settlementId, boolean diegeticOnly) {
        List<ChronicleEntry> out = new ArrayList<>();
        for (ChronicleEntry e : entries) {
            if (diegeticOnly) {
                if (knowledge.doesSettlementKnow(settlementId, e.entryId)) out.add(e);
            } else if (settlementId.equals(e.settlementId)) {
                out.add(e);
            }
        }
        return out;
    }

    public synchronized List<ChronicleEntry> entriesForCivilization(String civId) {
        List<ChronicleEntry> out = new ArrayList<>();
        for (ChronicleEntry e : entries) {
            if (civId.equalsIgnoreCase(e.civilizationId)) out.add(e);
        }
        return out;
    }

    public synchronized List<ChronicleEntry> entriesByTypes(Set<DomainEventType> types) {
        List<ChronicleEntry> out = new ArrayList<>();
        for (ChronicleEntry e : entries) {
            if (types.contains(e.eventType)) out.add(e);
        }
        return out;
    }

    public synchronized List<AnnualDigest> annualDigests() {
        return Collections.unmodifiableList(new ArrayList<>(annualDigests));
    }

    public KnowledgeLayerRegistry knowledge() {
        return knowledge;
    }

    public synchronized CompoundTag save() {
        CompoundTag tag = new CompoundTag();
        ListTag eTag = new ListTag();
        for (ChronicleEntry ce : entries) eTag.add(ce.save());
        tag.put("Entries", eTag);
        ListTag dTag = new ListTag();
        for (AnnualDigest ad : annualDigests) dTag.add(ad.save());
        tag.put("AnnualDigests", dTag);
        tag.put("Knowledge", knowledge.save());
        return tag;
    }

    public synchronized void load(CompoundTag tag) {
        entries.clear();
        seenSourceEventIds.clear();
        annualDigests.clear();
        if (tag == null) return;
        ListTag eTag = tag.getList("Entries", Tag.TAG_COMPOUND);
        for (int i = 0; i < eTag.size(); i++) {
            ChronicleEntry ce = ChronicleEntry.load(eTag.getCompound(i));
            if (ce != null) {
                entries.add(ce);
                seenSourceEventIds.add(ce.sourceEventId);
            }
        }
        ListTag dTag = tag.getList("AnnualDigests", Tag.TAG_COMPOUND);
        for (int i = 0; i < dTag.size(); i++) {
            annualDigests.add(AnnualDigest.load(dTag.getCompound(i)));
        }
        if (tag.contains("Knowledge")) {
            knowledge.load(tag.getCompound("Knowledge"));
        }
    }
}
