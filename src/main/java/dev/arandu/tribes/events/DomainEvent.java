package dev.arandu.tribes.events;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.StringTag;
import net.minecraft.nbt.Tag;
import org.jetbrains.annotations.Nullable;

import java.nio.charset.StandardCharsets;
import java.util.*;

/**
 * Immutable domain event with full causality, correlation, idempotency, schema versioning,
 * spatial coordinates, visibility, and NBT serialization.
 */
public final class DomainEvent {
    public static final int CURRENT_SCHEMA_VERSION = 1;

    public enum EventKind {
        INTENT,
        ORDER,
        REQUEST,
        CONFIRMED,
        RESULT,
        FAILURE
    }

    public enum Significance {
        TRIVIAL(0),
        LOCAL(1),
        REGIONAL(2),
        CIVILIZATIONAL(3),
        WORLD(4);

        public final int rank;

        Significance(int rank) {
            this.rank = rank;
        }
    }

    public enum Visibility {
        INTERNAL,
        SETTLEMENT,
        REGIONAL,
        FACTION,
        GLOBAL,
        PLAYER_VISIBLE
    }

    public final UUID eventId;
    public final DomainEventType eventType;
    public final EventKind eventKind;
    public final int schemaVersion;
    public final long gameTime;
    public final String dimension;
    public final @Nullable String settlementId;
    public final @Nullable String civilizationId;
    public final @Nullable String factionId;
    public final boolean hasPosition;
    public final int posX;
    public final int posY;
    public final int posZ;
    public final List<String> involvedEntityIds;
    public final List<UUID> relatedEventIds;
    public final @Nullable UUID correlationId;
    public final @Nullable UUID causationId;
    public final String sourceSystem;
    public final Map<String, String> payload;
    public final Significance significance;
    public final Visibility visibility;
    public final @Nullable String idempotencyKey;

    private DomainEvent(Builder b) {
        this.eventId = b.eventId != null ? b.eventId : UUID.nameUUIDFromBytes(
            (b.eventType + "|" + b.gameTime + "|" + b.sourceSystem + "|" + (b.idempotencyKey == null ? UUID.randomUUID() : b.idempotencyKey))
                .getBytes(StandardCharsets.UTF_8)
        );
        this.eventType = Objects.requireNonNull(b.eventType, "eventType");
        this.eventKind = Objects.requireNonNull(b.eventKind, "eventKind");
        this.schemaVersion = Math.max(1, b.schemaVersion);
        this.gameTime = b.gameTime;
        this.dimension = b.dimension != null && !b.dimension.isBlank() ? b.dimension : "minecraft:overworld";
        this.settlementId = emptyToNull(b.settlementId);
        this.civilizationId = emptyToNull(b.civilizationId);
        this.factionId = emptyToNull(b.factionId);
        this.hasPosition = b.hasPosition;
        this.posX = b.posX;
        this.posY = b.posY;
        this.posZ = b.posZ;
        this.involvedEntityIds = Collections.unmodifiableList(new ArrayList<>(b.involvedEntityIds));
        this.relatedEventIds = Collections.unmodifiableList(new ArrayList<>(b.relatedEventIds));
        this.correlationId = b.correlationId;
        this.causationId = b.causationId;
        this.sourceSystem = b.sourceSystem != null && !b.sourceSystem.isBlank() ? b.sourceSystem : "tribes";
        this.payload = Collections.unmodifiableMap(new LinkedHashMap<>(b.payload));
        this.significance = Objects.requireNonNull(b.significance, "significance");
        this.visibility = Objects.requireNonNull(b.visibility, "visibility");
        this.idempotencyKey = emptyToNull(b.idempotencyKey);
    }

    private static @Nullable String emptyToNull(@Nullable String s) {
        return (s == null || s.isBlank()) ? null : s;
    }

    public boolean isConfirmed() {
        return eventKind == EventKind.CONFIRMED || eventKind == EventKind.RESULT;
    }

    public @Nullable BlockPos blockPos() {
        return hasPosition ? new BlockPos(posX, posY, posZ) : null;
    }

    public @Nullable String payloadString(String key) {
        return payload.get(key);
    }

    public String payloadString(String key, String fallback) {
        return payload.getOrDefault(key, fallback);
    }

    public int payloadInt(String key, int fallback) {
        String val = payload.get(key);
        if (val == null) return fallback;
        try {
            return Integer.parseInt(val);
        } catch (NumberFormatException ignored) {
            return fallback;
        }
    }

    public CompoundTag save() {
        CompoundTag tag = new CompoundTag();
        tag.putString("EventId", eventId.toString());
        tag.putString("EventType", eventType.name());
        tag.putString("EventKind", eventKind.name());
        tag.putInt("SchemaVersion", schemaVersion);
        tag.putLong("GameTime", gameTime);
        tag.putString("Dimension", dimension);
        if (settlementId != null) tag.putString("SettlementId", settlementId);
        if (civilizationId != null) tag.putString("CivilizationId", civilizationId);
        if (factionId != null) tag.putString("FactionId", factionId);
        tag.putBoolean("HasPos", hasPosition);
        if (hasPosition) {
            tag.putInt("PosX", posX);
            tag.putInt("PosY", posY);
            tag.putInt("PosZ", posZ);
        }
        ListTag entities = new ListTag();
        for (String e : involvedEntityIds) entities.add(StringTag.valueOf(e));
        tag.put("InvolvedEntities", entities);
        ListTag related = new ListTag();
        for (UUID u : relatedEventIds) related.add(StringTag.valueOf(u.toString()));
        tag.put("RelatedEvents", related);
        if (correlationId != null) tag.putString("CorrelationId", correlationId.toString());
        if (causationId != null) tag.putString("CausationId", causationId.toString());
        tag.putString("SourceSystem", sourceSystem);
        CompoundTag payloadTag = new CompoundTag();
        for (var e : payload.entrySet()) {
            if (e.getKey() != null && e.getValue() != null) {
                payloadTag.putString(e.getKey(), e.getValue());
            }
        }
        tag.put("Payload", payloadTag);
        tag.putString("Significance", significance.name());
        tag.putString("Visibility", visibility.name());
        if (idempotencyKey != null) tag.putString("IdempotencyKey", idempotencyKey);
        return tag;
    }

    public static @Nullable DomainEvent load(CompoundTag tag) {
        if (tag == null || !tag.contains("EventType")) return null;
        try {
            DomainEventType type = DomainEventType.valueOf(tag.getString("EventType"));
            Builder b = builder(type, tag.getLong("GameTime"));
            if (tag.contains("EventId")) b.eventId(UUID.fromString(tag.getString("EventId")));
            if (tag.contains("EventKind")) b.eventKind(EventKind.valueOf(tag.getString("EventKind")));
            if (tag.contains("SchemaVersion")) b.schemaVersion(tag.getInt("SchemaVersion"));
            if (tag.contains("Dimension")) b.dimension(tag.getString("Dimension"));
            if (tag.contains("SettlementId")) b.settlementId(tag.getString("SettlementId"));
            if (tag.contains("CivilizationId")) b.civilizationId(tag.getString("CivilizationId"));
            if (tag.contains("FactionId")) b.factionId(tag.getString("FactionId"));
            if (tag.getBoolean("HasPos")) {
                b.position(tag.getInt("PosX"), tag.getInt("PosY"), tag.getInt("PosZ"));
            }
            ListTag entities = tag.getList("InvolvedEntities", Tag.TAG_STRING);
            for (int i = 0; i < entities.size(); i++) b.addInvolvedEntity(entities.getString(i));
            ListTag related = tag.getList("RelatedEvents", Tag.TAG_STRING);
            for (int i = 0; i < related.size(); i++) b.addRelatedEvent(UUID.fromString(related.getString(i)));
            if (tag.contains("CorrelationId")) b.correlationId(UUID.fromString(tag.getString("CorrelationId")));
            if (tag.contains("CausationId")) b.causationId(UUID.fromString(tag.getString("CausationId")));
            if (tag.contains("SourceSystem")) b.sourceSystem(tag.getString("SourceSystem"));
            if (tag.contains("Payload")) {
                CompoundTag pt = tag.getCompound("Payload");
                for (String k : pt.getAllKeys()) {
                    b.put(k, pt.getString(k));
                }
            }
            if (tag.contains("Significance")) b.significance(Significance.valueOf(tag.getString("Significance")));
            if (tag.contains("Visibility")) b.visibility(Visibility.valueOf(tag.getString("Visibility")));
            if (tag.contains("IdempotencyKey")) b.idempotencyKey(tag.getString("IdempotencyKey"));
            return b.build();
        } catch (Exception ignored) {
            return null;
        }
    }

    public static Builder builder(DomainEventType type, long gameTime) {
        return new Builder(type, gameTime);
    }

    public static Builder confirmed(DomainEventType type, long gameTime, String sourceSystem) {
        return new Builder(type, gameTime).eventKind(EventKind.CONFIRMED).sourceSystem(sourceSystem);
    }

    public static final class Builder {
        private @Nullable UUID eventId;
        private final DomainEventType eventType;
        private EventKind eventKind = EventKind.CONFIRMED;
        private int schemaVersion = CURRENT_SCHEMA_VERSION;
        private final long gameTime;
        private String dimension = "minecraft:overworld";
        private @Nullable String settlementId;
        private @Nullable String civilizationId;
        private @Nullable String factionId;
        private boolean hasPosition;
        private int posX;
        private int posY;
        private int posZ;
        private final List<String> involvedEntityIds = new ArrayList<>();
        private final List<UUID> relatedEventIds = new ArrayList<>();
        private @Nullable UUID correlationId;
        private @Nullable UUID causationId;
        private String sourceSystem = "tribes";
        private final Map<String, String> payload = new LinkedHashMap<>();
        private Significance significance = Significance.LOCAL;
        private Visibility visibility = Visibility.SETTLEMENT;
        private @Nullable String idempotencyKey;

        private Builder(DomainEventType eventType, long gameTime) {
            this.eventType = Objects.requireNonNull(eventType, "eventType");
            this.gameTime = gameTime;
        }

        public Builder eventId(UUID id) { this.eventId = id; return this; }
        public Builder eventKind(EventKind kind) { this.eventKind = kind; return this; }
        public Builder schemaVersion(int v) { this.schemaVersion = v; return this; }
        public Builder dimension(String dim) { if (dim != null) this.dimension = dim; return this; }
        public Builder settlementId(@Nullable String id) { this.settlementId = id; return this; }
        public Builder civilizationId(@Nullable String id) { this.civilizationId = id; return this; }
        public Builder factionId(@Nullable String id) { this.factionId = id; return this; }

        public Builder position(int x, int y, int z) {
            this.hasPosition = true;
            this.posX = x;
            this.posY = y;
            this.posZ = z;
            return this;
        }

        public Builder position(@Nullable BlockPos pos) {
            if (pos != null) {
                position(pos.getX(), pos.getY(), pos.getZ());
            }
            return this;
        }

        public Builder addInvolvedEntity(@Nullable String id) {
            if (id != null && !id.isBlank() && !involvedEntityIds.contains(id)) {
                involvedEntityIds.add(id);
            }
            return this;
        }

        public Builder addRelatedEvent(@Nullable UUID id) {
            if (id != null && !relatedEventIds.contains(id)) {
                relatedEventIds.add(id);
            }
            return this;
        }

        public Builder correlationId(@Nullable UUID id) { this.correlationId = id; return this; }
        public Builder causationId(@Nullable UUID id) { this.causationId = id; return this; }
        public Builder sourceSystem(String src) { if (src != null) this.sourceSystem = src; return this; }

        public Builder put(String key, @Nullable Object value) {
            if (key != null && !key.isBlank() && value != null) {
                this.payload.put(key, String.valueOf(value));
            }
            return this;
        }

        public Builder significance(Significance sig) { this.significance = sig; return this; }
        public Builder visibility(Visibility vis) { this.visibility = vis; return this; }
        public Builder idempotencyKey(@Nullable String key) { this.idempotencyKey = key; return this; }

        public DomainEvent build() {
            return new DomainEvent(this);
        }
    }
}
