package dev.arandu.tribes.chronicle;

import dev.arandu.tribes.events.DomainEvent;
import dev.arandu.tribes.events.DomainEventType;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.StringTag;
import net.minecraft.nbt.Tag;
import org.jetbrains.annotations.Nullable;

import java.util.*;

/**
 * Immutable canonical historical record produced from confirmed DomainEvents.
 */
public final class ChronicleEntry {
    public final UUID entryId;
    public final UUID sourceEventId;
    public final DomainEventType eventType;
    public final long gameTime;
    public final int worldDay;
    public final int worldYear;
    public final DomainEvent.Significance significance;
    public final @Nullable String settlementId;
    public final @Nullable String civilizationId;
    public final String headline;
    public final String narrativeText;
    public final List<String> tags;
    public int coalescedCount = 1;

    public ChronicleEntry(
        UUID entryId,
        UUID sourceEventId,
        DomainEventType eventType,
        long gameTime,
        DomainEvent.Significance significance,
        @Nullable String settlementId,
        @Nullable String civilizationId,
        String headline,
        String narrativeText,
        List<String> tags
    ) {
        this.entryId = Objects.requireNonNull(entryId);
        this.sourceEventId = Objects.requireNonNull(sourceEventId);
        this.eventType = Objects.requireNonNull(eventType);
        this.gameTime = gameTime;
        this.worldDay = (int) (Math.max(0L, gameTime) / 24000L) + 1;
        this.worldYear = ((this.worldDay - 1) / 365) + 1;
        this.significance = Objects.requireNonNull(significance);
        this.settlementId = settlementId;
        this.civilizationId = civilizationId;
        this.headline = headline != null ? headline : eventType.name();
        this.narrativeText = narrativeText != null ? narrativeText : "";
        this.tags = Collections.unmodifiableList(new ArrayList<>(tags));
    }

    public String formattedDate() {
        int dayOfYear = ((worldDay - 1) % 365) + 1;
        return "Ano " + worldYear + ", Dia " + dayOfYear;
    }

    public CompoundTag save() {
        CompoundTag t = new CompoundTag();
        t.putUUID("Id", entryId);
        t.putUUID("SrcEv", sourceEventId);
        t.putString("Type", eventType.name());
        t.putLong("Time", gameTime);
        t.putString("Sig", significance.name());
        if (settlementId != null) t.putString("Set", settlementId);
        if (civilizationId != null) t.putString("Civ", civilizationId);
        t.putString("Head", headline);
        t.putString("Text", narrativeText);
        t.putInt("Coalesced", coalescedCount);
        ListTag tagList = new ListTag();
        for (String tg : tags) tagList.add(StringTag.valueOf(tg));
        t.put("Tags", tagList);
        return t;
    }

    public static @Nullable ChronicleEntry load(CompoundTag t) {
        if (t == null || !t.contains("Type") || !t.hasUUID("Id")) return null;
        try {
            ListTag tagList = t.getList("Tags", Tag.TAG_STRING);
            List<String> parsedTags = new ArrayList<>(tagList.size());
            for (int i = 0; i < tagList.size(); i++) parsedTags.add(tagList.getString(i));
            ChronicleEntry entry = new ChronicleEntry(
                t.getUUID("Id"),
                t.hasUUID("SrcEv") ? t.getUUID("SrcEv") : UUID.randomUUID(),
                DomainEventType.valueOf(t.getString("Type")),
                t.getLong("Time"),
                DomainEvent.Significance.valueOf(t.getString("Sig")),
                t.contains("Set") ? t.getString("Set") : null,
                t.contains("Civ") ? t.getString("Civ") : null,
                t.getString("Head"),
                t.getString("Text"),
                parsedTags
            );
            entry.coalescedCount = Math.max(1, t.getInt("Coalesced"));
            return entry;
        } catch (Exception ignored) {
            return null;
        }
    }
}
