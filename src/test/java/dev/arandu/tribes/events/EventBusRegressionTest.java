package dev.arandu.tribes.events;

import net.minecraft.nbt.CompoundTag;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Standalone verification for Phase 2 Global Event Bus:
 * - Deterministic FIFO ordering
 * - Intent vs Confirmed separation
 * - Idempotency & deduplication + Transactional Outbox
 * - Recursion/cycle depth protection
 * - Subscriber exception isolation
 * - NBT save/load persistence across world reloads
 */
public final class EventBusRegressionTest {
    public static void main(String[] args) {
        testDeterministicOrderAndConfirmationSplit();
        testIdempotencyAndTransactionalOutbox();
        testCycleAndRecursionGuard();
        testSubscriberExceptionIsolation();
        testQueueOverflowShedding();
        testNbtPersistenceRoundTrip();
        System.out.println("PASS EventBusRegressionTest (6 scenarios)");
    }

    private static void testDeterministicOrderAndConfirmationSplit() {
        GlobalEventBus bus = new GlobalEventBus();
        List<DomainEventType> confirmedOnly = new ArrayList<>();
        List<DomainEventType> allSeen = new ArrayList<>();

        bus.subscribeConfirmed("chronicle_like", ev -> confirmedOnly.add(ev.eventType));
        bus.subscribe("telemetry_like", GlobalEventBus.SubscriberMode.ALL, ev -> true, ev -> allSeen.add(ev.eventType));

        UUID corr = UUID.randomUUID();
        bus.publish(DomainEvent.builder(DomainEventType.CARAVAN_LAUNCHED, 100L)
            .eventKind(DomainEvent.EventKind.INTENT)
            .correlationId(corr)
            .settlementId("s1")
            .build());
        bus.publish(DomainEvent.confirmed(DomainEventType.CARAVAN_LAUNCHED, 105L, "caravans")
            .correlationId(corr)
            .settlementId("s1")
            .build());
        bus.publish(DomainEvent.confirmed(DomainEventType.TRADE_EXECUTED, 110L, "trade")
            .correlationId(corr)
            .settlementId("s1")
            .build());

        int processed = bus.drainTick();
        assert processed == 3 : "Expected 3 events processed, got " + processed;
        assert allSeen.size() == 3;
        assert confirmedOnly.equals(List.of(DomainEventType.CARAVAN_LAUNCHED, DomainEventType.TRADE_EXECUTED))
            : "Expected only confirmed events in confirmedOnly subscriber, got " + confirmedOnly;
    }

    private static void testIdempotencyAndTransactionalOutbox() {
        GlobalEventBus bus = new GlobalEventBus();
        AtomicInteger deliveries = new AtomicInteger();
        bus.subscribeConfirmed("economy", ev -> deliveries.incrementAndGet());

        DomainEvent trade = DomainEvent.confirmed(DomainEventType.TRADE_EXECUTED, 500L, "trade")
            .settlementId("hausa_1")
            .put("emeralds", 12)
            .idempotencyKey("trade:c1:trip1")
            .build();

        assert bus.publishTransactional("trade:c1:trip1", trade);
        assert !bus.publishTransactional("trade:c1:trip1", trade) : "Duplicate outbox key must be rejected";
        bus.drainTick();

        assert deliveries.get() == 1 : "Expected exactly 1 delivery, got " + deliveries.get();
        assert bus.outbox().pendingCount() == 0;
        assert bus.outbox().dispatchedCount() == 1;
        assert bus.metrics().deduplicatedCount() >= 1;
    }

    private static void testCycleAndRecursionGuard() {
        GlobalEventBus bus = new GlobalEventBus();
        AtomicInteger count = new AtomicInteger();

        bus.subscribeConfirmed("looper", ev -> {
            count.incrementAndGet();
            // Simulate listener publishing cascading caused events within drain
            bus.publish(DomainEvent.confirmed(DomainEventType.ROAD_UPGRADED, ev.gameTime + 1, "roads")
                .causationId(ev.eventId)
                .build());
        });

        bus.publish(DomainEvent.confirmed(DomainEventType.ROAD_DISCOVERED, 10L, "cartography").build());
        bus.drainUpTo(32);
        // Should execute initial + allowed causal cascade without crashing; if dispatched recursively it stops cleanly
        assert count.get() >= 1;

        // Explicitly force deep nested re-entrant dispatch via manual nested drain check
        GlobalEventBus deep = new GlobalEventBus();
        AtomicInteger nestedBlockedCheck = new AtomicInteger();
        deep.subscribeConfirmed("reentrant", ev -> {
            nestedBlockedCheck.incrementAndGet();
            for (int i = 0; i < 12; i++) {
                deep.publish(DomainEvent.confirmed(DomainEventType.CONSTRUCTION_STARTED, 10L + i, "test").build());
                deep.drainUpTo(1);
            }
        });
        deep.publish(DomainEvent.confirmed(DomainEventType.CONSTRUCTION_STARTED, 1L, "test").build());
        deep.drainUpTo(1);
        assert deep.metrics().cycleBlockedCount() > 0 : "Deep recursion must be blocked cleanly";
    }

    private static void testSubscriberExceptionIsolation() {
        GlobalEventBus bus = new GlobalEventBus();
        AtomicInteger healthyCount = new AtomicInteger();

        bus.subscribeConfirmed("broken", ev -> {
            throw new IllegalStateException("simulated subscriber failure");
        });
        bus.subscribeConfirmed("healthy", ev -> healthyCount.incrementAndGet());

        bus.publish(DomainEvent.confirmed(DomainEventType.SETTLEMENT_FOUNDED, 1L, "living").settlementId("s1").build());
        bus.drainTick();

        assert healthyCount.get() == 1 : "Healthy subscriber must still receive event";
        assert bus.metrics().subscriberErrorCount() == 1;
        assert bus.lastSubscriberError() != null;
    }

    private static void testQueueOverflowShedding() {
        GlobalEventBus bus = new GlobalEventBus();
        bus.configureLimits(16, 32);

        for (int i = 0; i < 16; i++) {
            bus.publish(DomainEvent.builder(DomainEventType.TREE_FELLING_STARTED, i)
                .significance(DomainEvent.Significance.TRIVIAL)
                .visibility(DomainEvent.Visibility.INTERNAL)
                .build());
        }
        boolean acceptedImportant = bus.publish(DomainEvent.confirmed(DomainEventType.WAR_DECLARED, 99L, "politics")
            .significance(DomainEvent.Significance.WORLD)
            .visibility(DomainEvent.Visibility.GLOBAL)
            .build());
        assert acceptedImportant : "High-significance event should shed trivial queue item";
        assert bus.metrics().droppedCount() == 1;
    }

    private static void testNbtPersistenceRoundTrip() {
        GlobalEventBus bus = new GlobalEventBus();
        DomainEvent queued = DomainEvent.confirmed(DomainEventType.CARAVAN_ARRIVED, 2400L, "caravans")
            .settlementId("maya_port")
            .civilizationId("maya")
            .position(120, 65, -80)
            .addInvolvedEntity("caravan_7")
            .put("profit", 44)
            .idempotencyKey("arrived:caravan_7:2400")
            .build();
        bus.publishTransactional("arrived:caravan_7:2400", queued);

        CompoundTag saved = bus.save();
        GlobalEventBus restored = new GlobalEventBus();
        restored.load(saved);

        List<DomainEventType> replayed = new ArrayList<>();
        restored.subscribeConfirmed("verifier", ev -> replayed.add(ev.eventType));
        restored.drainTick();

        assert replayed.equals(List.of(DomainEventType.CARAVAN_ARRIVED));
        assert restored.outbox().hasSeen("arrived:caravan_7:2400");
        assert restored.metrics().historySize() == 1;

        // Re-publishing same idempotencyKey after load must be deduplicated
        assert !restored.publishTransactional("arrived:caravan_7:2400", queued);
    }
}
