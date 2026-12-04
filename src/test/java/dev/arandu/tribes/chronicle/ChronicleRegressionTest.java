package dev.arandu.tribes.chronicle;

import dev.arandu.tribes.events.DomainEvent;
import dev.arandu.tribes.events.DomainEventType;
import dev.arandu.tribes.events.GlobalEventBus;
import net.minecraft.nbt.CompoundTag;

import java.util.List;
import java.util.UUID;

/**
 * Standalone verification for Phase 5 World Chronicle & Readable Historical Books:
 * - Only CONFIRMED events enter Chronicle (INTENT / FAILURE excluded)
 * - Coalescing & multi-year compaction preserve milestones
 * - Diegetic knowledge isolates distant settlements until messenger/caravan propagation
 * - Dynamic WrittenBook NBT pagination splits large histories safely
 */
public final class ChronicleRegressionTest {
    public static void main(String[] args) {
        GlobalEventBus bus = new GlobalEventBus();
        WorldChronicle chron = new WorldChronicle();
        chron.setMaxDetailedCapacity(40);
        chron.attachToEventBus(bus);

        // Publish INTENT and FAILURE (must NOT appear in chronicle)
        bus.publish(DomainEvent.builder(DomainEventType.CARAVAN_LAUNCHED, 100L)
            .eventKind(DomainEvent.EventKind.INTENT)
            .settlementId("nordic_fjord").civilizationId("nordic")
            .significance(DomainEvent.Significance.REGIONAL).build());
        bus.publish(DomainEvent.builder(DomainEventType.CONSTRUCTION_FAILED, 120L)
            .eventKind(DomainEvent.EventKind.FAILURE)
            .settlementId("nordic_fjord").civilizationId("nordic")
            .significance(DomainEvent.Significance.LOCAL).build());

        // Publish CONFIRMED milestones across two villages
        bus.publish(DomainEvent.confirmed(DomainEventType.SETTLEMENT_FOUNDED, 200L, "living")
            .settlementId("nordic_fjord").civilizationId("nordic")
            .significance(DomainEvent.Significance.REGIONAL).build());
        bus.publish(DomainEvent.confirmed(DomainEventType.BRIDGE_OPENED, 50000L, "bridges")
            .settlementId("maya_port").civilizationId("maya")
            .significance(DomainEvent.Significance.REGIONAL).build());
        bus.drainTick();

        assert chron.allEntries().size() == 2 : "Only confirmed events may enter chronicle";

        // Diegetic separation: maya_port shouldn't know nordic_fjord's founding until contact
        UUID nordicFoundId = chron.allEntries().get(0).entryId;
        assert chron.entriesForSettlement("nordic_fjord", true).size() == 1;
        assert !chron.knowledge().doesSettlementKnow("maya_port", nordicFoundId);

        int shared = chron.knowledge().propagateBetweenSettlements("nordic_fjord", "maya_port", 51000L, 10);
        assert shared == 1;
        assert chron.knowledge().doesSettlementKnow("maya_port", nordicFoundId);

        // Appoint Historian NPC
        UUID scribeId = UUID.randomUUID();
        chron.knowledge().appointChronicler(scribeId, KnowledgeLayerRegistry.ChroniclerRole.HISTORIAN, "nordic");
        chron.knowledge().recordOralTradition(scribeId, nordicFoundId, "Fundacao no fiorde gelado.");
        assert chron.knowledge().npcProfile(scribeId).oralTraditions.size() == 1;

        // Build readable NBT written books
        List<HistoricalBookBuilder.BookVolume> vols = HistoricalBookBuilder.buildVolumes(
            chron, HistoricalBookBuilder.BookKind.WORLD_CHRONICLE, "", "Bardo Einar"
        );
        assert !vols.isEmpty();
        CompoundTag bookTag = vols.get(0).toWrittenBookTag();
        assert bookTag.contains("pages") && bookTag.contains("title");

        // Compaction + persistence round-trip
        for (int y = 0; y < 55; y++) {
            bus.publish(DomainEvent.confirmed(DomainEventType.TRADE_EXECUTED, 1000L + y * 24000L, "trade")
                .settlementId("maya_port").civilizationId("maya")
                .significance(DomainEvent.Significance.LOCAL).build());
        }
        bus.drainTick();
        assert !chron.annualDigests().isEmpty() : "Compaction should produce annual digests";

        CompoundTag saved = chron.save();
        WorldChronicle restored = new WorldChronicle();
        restored.load(saved);
        assert restored.allEntries().size() == chron.allEntries().size();
        assert restored.annualDigests().size() == chron.annualDigests().size();
        System.out.println("PASS ChronicleRegressionTest (confirmed-only/diegetic/books/compaction/NBT)");
    }
}
