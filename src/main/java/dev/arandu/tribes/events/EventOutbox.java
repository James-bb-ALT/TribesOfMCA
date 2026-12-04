package dev.arandu.tribes.events;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.StringTag;
import net.minecraft.nbt.Tag;
import org.jetbrains.annotations.Nullable;

import java.util.*;

/**
 * Persistent transactional outbox for confirmed state changes whose side effects
 * (economic ledger updates, cargo transfers, migrations, chronicle records) must apply
 * cleanly once even across crashes or world reloads.
 */
public final class EventOutbox {
    public static final int MAX_COMMITTED_KEYS = 8192;

    public enum Status {
        PENDING,
        DISPATCHED,
        FAILED
    }

    public static final class Entry {
        public final String outboxKey;
        public final long createdTick;
        public final DomainEvent event;
        public Status status = Status.PENDING;
        public int attempts = 0;
        public @Nullable String lastError;

        public Entry(String outboxKey, long createdTick, DomainEvent event) {
            this.outboxKey = Objects.requireNonNull(outboxKey);
            this.createdTick = createdTick;
            this.event = Objects.requireNonNull(event);
        }

        public CompoundTag save() {
            CompoundTag t = new CompoundTag();
            t.putString("OutboxKey", outboxKey);
            t.putLong("CreatedTick", createdTick);
            t.putString("Status", status.name());
            t.putInt("Attempts", attempts);
            if (lastError != null) t.putString("LastError", lastError);
            t.put("Event", event.save());
            return t;
        }

        public static @Nullable Entry load(CompoundTag t) {
            if (t == null || !t.contains("OutboxKey") || !t.contains("Event")) return null;
            DomainEvent ev = DomainEvent.load(t.getCompound("Event"));
            if (ev == null) return null;
            Entry e = new Entry(t.getString("OutboxKey"), t.getLong("CreatedTick"), ev);
            if (t.contains("Status")) {
                try { e.status = Status.valueOf(t.getString("Status")); } catch (IllegalArgumentException ignored) {}
            }
            e.attempts = t.getInt("Attempts");
            if (t.contains("LastError")) e.lastError = t.getString("LastError");
            return e;
        }
    }

    private final Map<String, Entry> pending = new LinkedHashMap<>();
    private final ArrayDeque<String> committedOrder = new ArrayDeque<>();
    private final Set<String> committedKeys = new HashSet<>();
    private long stagedCount = 0L;
    private long dispatchedCount = 0L;
    private long deduplicatedCount = 0L;

    public synchronized boolean stage(String outboxKey, long tick, DomainEvent event) {
        if (outboxKey == null || outboxKey.isBlank() || event == null) return false;
        if (committedKeys.contains(outboxKey) || pending.containsKey(outboxKey)) {
            deduplicatedCount++;
            return false;
        }
        pending.put(outboxKey, new Entry(outboxKey, tick, event));
        stagedCount++;
        return true;
    }

    public synchronized List<Entry> drainPending(int limit) {
        if (limit <= 0 || pending.isEmpty()) return List.of();
        List<Entry> out = new ArrayList<>(Math.min(limit, pending.size()));
        for (Entry e : pending.values()) {
            if (e.status == Status.PENDING) {
                out.add(e);
                if (out.size() >= limit) break;
            }
        }
        return out;
    }

    public synchronized void markDispatched(String outboxKey) {
        Entry removed = pending.remove(outboxKey);
        if (removed != null) {
            removed.status = Status.DISPATCHED;
            recordCommittedKey(outboxKey);
            dispatchedCount++;
        }
    }

    public synchronized void markFailed(String outboxKey, String error) {
        Entry e = pending.get(outboxKey);
        if (e != null) {
            e.attempts++;
            e.lastError = error;
            if (e.attempts >= 5) {
                e.status = Status.FAILED;
                pending.remove(outboxKey);
            }
        }
    }

    public synchronized boolean hasSeen(String outboxKey) {
        return outboxKey != null && (committedKeys.contains(outboxKey) || pending.containsKey(outboxKey));
    }

    private void recordCommittedKey(String key) {
        if (committedKeys.add(key)) {
            committedOrder.addLast(key);
            while (committedOrder.size() > MAX_COMMITTED_KEYS) {
                String oldest = committedOrder.pollFirst();
                if (oldest != null) committedKeys.remove(oldest);
            }
        }
    }

    public synchronized int pendingCount() {
        return pending.size();
    }

    public synchronized long stagedCount() { return stagedCount; }
    public synchronized long dispatchedCount() { return dispatchedCount; }
    public synchronized long deduplicatedCount() { return deduplicatedCount; }

    public synchronized CompoundTag save() {
        CompoundTag tag = new CompoundTag();
        ListTag pendingTag = new ListTag();
        for (Entry e : pending.values()) {
            pendingTag.add(e.save());
        }
        tag.put("Pending", pendingTag);
        ListTag committedTag = new ListTag();
        for (String k : committedOrder) {
            committedTag.add(StringTag.valueOf(k));
        }
        tag.put("CommittedKeys", committedTag);
        tag.putLong("StagedCount", stagedCount);
        tag.putLong("DispatchedCount", dispatchedCount);
        tag.putLong("DeduplicatedCount", deduplicatedCount);
        return tag;
    }

    public synchronized void load(CompoundTag tag) {
        pending.clear();
        committedOrder.clear();
        committedKeys.clear();
        if (tag == null) return;
        ListTag pendingTag = tag.getList("Pending", Tag.TAG_COMPOUND);
        for (int i = 0; i < pendingTag.size(); i++) {
            Entry e = Entry.load(pendingTag.getCompound(i));
            if (e != null) {
                pending.put(e.outboxKey, e);
            }
        }
        ListTag committedTag = tag.getList("CommittedKeys", Tag.TAG_STRING);
        for (int i = 0; i < committedTag.size(); i++) {
            recordCommittedKey(committedTag.getString(i));
        }
        stagedCount = tag.getLong("StagedCount");
        dispatchedCount = tag.getLong("DispatchedCount");
        deduplicatedCount = tag.getLong("DeduplicatedCount");
    }
}
