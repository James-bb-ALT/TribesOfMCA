package dev.arandu.tribes.events;

import dev.arandu.tribes.living.SettlementWorldSavedData;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.StringTag;
import net.minecraft.nbt.Tag;
import net.minecraft.server.level.ServerLevel;
import org.jetbrains.annotations.Nullable;

import java.util.*;
import java.util.function.Consumer;
import java.util.function.Predicate;

/**
 * Deterministic Tribes internal domain event bus.
 * Features FIFO per-tick bounded dispatch, transactional outbox, idempotency deduplication,
 * recursion/cycle protection, subscriber isolation, history ring-buffer, and NBT persistence.
 */
public final class GlobalEventBus {
    public static final int DEFAULT_MAX_QUEUE_DEPTH = 4096;
    public static final int DEFAULT_MAX_EVENTS_PER_TICK = 128;
    public static final int DEFAULT_MAX_HISTORY = 2048;
    public static final int MAX_RECENT_DEDUP_KEYS = 8192;
    public static final int MAX_DISPATCH_DEPTH = 6;

    public enum SubscriberMode {
        ALL,
        CONFIRMED_ONLY
    }

    public static final class Subscription {
        public final String subscriberId;
        public final SubscriberMode mode;
        public final Predicate<DomainEvent> filter;
        public final Consumer<DomainEvent> consumer;

        Subscription(String subscriberId, SubscriberMode mode, Predicate<DomainEvent> filter, Consumer<DomainEvent> consumer) {
            this.subscriberId = Objects.requireNonNull(subscriberId);
            this.mode = Objects.requireNonNull(mode);
            this.filter = filter != null ? filter : ev -> true;
            this.consumer = Objects.requireNonNull(consumer);
        }
    }

    public record MetricsSnapshot(
        long publishedCount,
        long dispatchedCount,
        long deduplicatedCount,
        long droppedCount,
        long cycleBlockedCount,
        long subscriberErrorCount,
        int queueSize,
        int historySize,
        int outboxPending,
        long outboxDispatched
    ) {}

    private final ArrayDeque<DomainEvent> queue = new ArrayDeque<>();
    private final ArrayDeque<DomainEvent> history = new ArrayDeque<>();
    private final ArrayDeque<String> dedupOrder = new ArrayDeque<>();
    private final Set<String> dedupKeys = new HashSet<>();
    private final EventOutbox outbox = new EventOutbox();
    private final Map<String, Subscription> subscribers = new LinkedHashMap<>();

    private final Set<UUID> activeDispatchIds = new HashSet<>();
    private int dispatchDepth = 0;

    private long publishedCount = 0L;
    private long dispatchedCount = 0L;
    private long deduplicatedCount = 0L;
    private long droppedCount = 0L;
    private long cycleBlockedCount = 0L;
    private long subscriberErrorCount = 0L;
    private @Nullable String lastSubscriberError;

    private int maxQueueDepth = DEFAULT_MAX_QUEUE_DEPTH;
    private int maxHistory = DEFAULT_MAX_HISTORY;

    public GlobalEventBus() {}

    public static GlobalEventBus of(ServerLevel level) {
        return SettlementWorldSavedData.get(level).eventBus();
    }

    public synchronized void configureLimits(int maxQueueDepth, int maxHistory) {
        this.maxQueueDepth = Math.max(16, maxQueueDepth);
        this.maxHistory = Math.max(32, maxHistory);
    }

    public synchronized void subscribe(
        String subscriberId,
        SubscriberMode mode,
        @Nullable Predicate<DomainEvent> filter,
        Consumer<DomainEvent> consumer
    ) {
        subscribers.put(subscriberId, new Subscription(subscriberId, mode, filter, consumer));
    }

    public synchronized void subscribeConfirmed(String subscriberId, Consumer<DomainEvent> consumer) {
        subscribe(subscriberId, SubscriberMode.CONFIRMED_ONLY, ev -> true, consumer);
    }

    public synchronized void unsubscribe(String subscriberId) {
        subscribers.remove(subscriberId);
    }

    public synchronized boolean publish(DomainEvent event) {
        if (event == null) return false;

        if (dispatchDepth >= MAX_DISPATCH_DEPTH) {
            cycleBlockedCount++;
            return false;
        }
        if (event.causationId != null && activeDispatchIds.contains(event.causationId) && dispatchDepth >= 3) {
            cycleBlockedCount++;
            return false;
        }

        String dedupKey = dedupToken(event);
        if (dedupKeys.contains(dedupKey)) {
            deduplicatedCount++;
            return false;
        }

        if (queue.size() >= maxQueueDepth) {
            if (!shedLowPriorityEvent()) {
                droppedCount++;
                return false;
            }
        }

        rememberDedup(dedupKey);
        queue.addLast(event);
        publishedCount++;
        return true;
    }

    /**
     * Stages a persistent transactional confirmed event into the Outbox AND queues it when not duplicated.
     */
    public synchronized boolean publishTransactional(String outboxKey, DomainEvent event) {
        if (event == null || !event.isConfirmed()) return false;
        if (!outbox.stage(outboxKey, event.gameTime, event)) {
            deduplicatedCount++;
            return false;
        }
        return publish(event);
    }

    /**
     * Convenience wrapper to drain pending transactional outbox + queued events in deterministic FIFO order.
     */
    public int drainTick() {
        return drainUpTo(DEFAULT_MAX_EVENTS_PER_TICK);
    }

    public int drainUpTo(int maxEvents) {
        if (maxEvents <= 0) return 0;

        // First re-queue any uncommitted outbox entries (e.g. recovered after server restart)
        List<EventOutbox.Entry> recoveredOutbox;
        synchronized (this) {
            recoveredOutbox = outbox.drainPending(maxEvents);
        }
        for (EventOutbox.Entry entry : recoveredOutbox) {
            synchronized (this) {
                if (!queue.contains(entry.event) && !dedupKeys.contains(dedupToken(entry.event))) {
                    rememberDedup(dedupToken(entry.event));
                    queue.addFirst(entry.event);
                }
            }
        }

        int processed = 0;
        while (processed < maxEvents) {
            DomainEvent next;
            List<Subscription> snapshot;
            synchronized (this) {
                next = queue.pollFirst();
                if (next == null) break;
                snapshot = new ArrayList<>(subscribers.values());
                dispatchDepth++;
                activeDispatchIds.add(next.eventId);
                recordHistory(next);
            }

            try {
                boolean hadFailure = false;
                for (Subscription sub : snapshot) {
                    if (sub.mode == SubscriberMode.CONFIRMED_ONLY && !next.isConfirmed()) {
                        continue;
                    }
                    try {
                        if (sub.filter.test(next)) {
                            sub.consumer.accept(next);
                        }
                    } catch (Throwable t) {
                        hadFailure = true;
                        synchronized (this) {
                            subscriberErrorCount++;
                            lastSubscriberError = sub.subscriberId + ": " + t.getClass().getSimpleName() + " " + t.getMessage();
                        }
                    }
                }
                if (next.idempotencyKey != null) {
                    if (hadFailure) {
                        outbox.markFailed(next.idempotencyKey, lastSubscriberError == null ? "subscriber_error" : lastSubscriberError);
                    } else {
                        outbox.markDispatched(next.idempotencyKey);
                    }
                }
                synchronized (this) {
                    dispatchedCount++;
                }
                processed++;
            } finally {
                synchronized (this) {
                    dispatchDepth = Math.max(0, dispatchDepth - 1);
                    activeDispatchIds.remove(next.eventId);
                }
            }
        }
        return processed;
    }

    private boolean shedLowPriorityEvent() {
        Iterator<DomainEvent> it = queue.iterator();
        while (it.hasNext()) {
            DomainEvent candidate = it.next();
            if (candidate.significance == DomainEvent.Significance.TRIVIAL
                || candidate.visibility == DomainEvent.Visibility.INTERNAL) {
                it.remove();
                droppedCount++;
                return true;
            }
        }
        return false;
    }

    private static String dedupToken(DomainEvent event) {
        if (event.idempotencyKey != null) {
            return "K:" + event.idempotencyKey;
        }
        return "E:" + event.eventId;
    }

    private void rememberDedup(String key) {
        if (dedupKeys.add(key)) {
            dedupOrder.addLast(key);
            while (dedupOrder.size() > MAX_RECENT_DEDUP_KEYS) {
                String oldest = dedupOrder.pollFirst();
                if (oldest != null) dedupKeys.remove(oldest);
            }
        }
    }

    private void recordHistory(DomainEvent event) {
        history.addLast(event);
        while (history.size() > maxHistory) {
            history.pollFirst();
        }
    }

    public synchronized List<DomainEvent> recentHistory(int limit) {
        if (limit <= 0 || history.isEmpty()) return List.of();
        List<DomainEvent> list = new ArrayList<>(history);
        int from = Math.max(0, list.size() - limit);
        return Collections.unmodifiableList(list.subList(from, list.size()));
    }

    public synchronized List<DomainEvent> historyForSettlement(String settlementId, int limit) {
        if (settlementId == null || limit <= 0) return List.of();
        List<DomainEvent> matches = new ArrayList<>();
        for (DomainEvent ev : history) {
            if (settlementId.equals(ev.settlementId)) {
                matches.add(ev);
            }
        }
        int from = Math.max(0, matches.size() - limit);
        return Collections.unmodifiableList(matches.subList(from, matches.size()));
    }

    public synchronized List<DomainEvent> queuedSnapshot() {
        return Collections.unmodifiableList(new ArrayList<>(queue));
    }

    public EventOutbox outbox() {
        return outbox;
    }

    public synchronized MetricsSnapshot metrics() {
        return new MetricsSnapshot(
            publishedCount,
            dispatchedCount,
            deduplicatedCount + outbox.deduplicatedCount(),
            droppedCount,
            cycleBlockedCount,
            subscriberErrorCount,
            queue.size(),
            history.size(),
            outbox.pendingCount(),
            outbox.dispatchedCount()
        );
    }

    public synchronized @Nullable String lastSubscriberError() {
        return lastSubscriberError;
    }

    public synchronized CompoundTag save() {
        CompoundTag tag = new CompoundTag();
        ListTag qTag = new ListTag();
        for (DomainEvent ev : queue) qTag.add(ev.save());
        tag.put("Queue", qTag);

        ListTag hTag = new ListTag();
        for (DomainEvent ev : history) hTag.add(ev.save());
        tag.put("History", hTag);

        ListTag dTag = new ListTag();
        for (String k : dedupOrder) dTag.add(StringTag.valueOf(k));
        tag.put("DedupKeys", dTag);

        tag.put("Outbox", outbox.save());
        tag.putLong("PublishedCount", publishedCount);
        tag.putLong("DispatchedCount", dispatchedCount);
        tag.putLong("DeduplicatedCount", deduplicatedCount);
        tag.putLong("DroppedCount", droppedCount);
        tag.putLong("CycleBlockedCount", cycleBlockedCount);
        tag.putLong("SubscriberErrorCount", subscriberErrorCount);
        if (lastSubscriberError != null) tag.putString("LastSubscriberError", lastSubscriberError);
        return tag;
    }

    public synchronized void load(CompoundTag tag) {
        queue.clear();
        history.clear();
        dedupOrder.clear();
        dedupKeys.clear();
        if (tag == null) return;

        ListTag qTag = tag.getList("Queue", Tag.TAG_COMPOUND);
        for (int i = 0; i < qTag.size(); i++) {
            DomainEvent ev = DomainEvent.load(qTag.getCompound(i));
            if (ev != null) queue.addLast(ev);
        }
        ListTag hTag = tag.getList("History", Tag.TAG_COMPOUND);
        for (int i = 0; i < hTag.size(); i++) {
            DomainEvent ev = DomainEvent.load(hTag.getCompound(i));
            if (ev != null) recordHistory(ev);
        }
        ListTag dTag = tag.getList("DedupKeys", Tag.TAG_STRING);
        for (int i = 0; i < dTag.size(); i++) {
            rememberDedup(dTag.getString(i));
        }
        if (tag.contains("Outbox")) {
            outbox.load(tag.getCompound("Outbox"));
        }
        publishedCount = tag.getLong("PublishedCount");
        dispatchedCount = tag.getLong("DispatchedCount");
        deduplicatedCount = tag.getLong("DeduplicatedCount");
        droppedCount = tag.getLong("DroppedCount");
        cycleBlockedCount = tag.getLong("CycleBlockedCount");
        subscriberErrorCount = tag.getLong("SubscriberErrorCount");
        lastSubscriberError = tag.contains("LastSubscriberError") ? tag.getString("LastSubscriberError") : null;
    }
}
