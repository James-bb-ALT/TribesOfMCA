package dev.arandu.tribes.events;

import dev.arandu.tribes.living.SettlementEnums;
import dev.arandu.tribes.living.SettlementRecord;
import net.minecraft.core.BlockPos;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

/**
 * Shared domain event publisher helpers for Living Settlements, Living Ships,
 * and Living World engines.
 */
public final class LivingEventPublishers {
    private LivingEventPublishers() {}

    public static void publishSettlementDiscovered(GlobalEventBus bus, SettlementRecord s, long nowTick) {
        if (bus == null || s == null) return;
        bus.publish(DomainEvent.confirmed(DomainEventType.SETTLEMENT_DISCOVERED, nowTick, "living_settlements")
            .dimension(s.dimensionId)
            .settlementId(s.settlementId)
            .civilizationId(s.civilizationId)
            .factionId(s.factionId)
            .position(s.centerPos)
            .put("archetype", s.archetype)
            .put("population", s.population)
            .significance(DomainEvent.Significance.LOCAL)
            .visibility(DomainEvent.Visibility.REGIONAL)
            .idempotencyKey("discovered:" + s.settlementId)
            .build());
    }

    public static void publishOrderCompleted(
        GlobalEventBus bus,
        SettlementRecord s,
        SettlementEnums.WorkOrderType orderType,
        UUID orderId,
        BlockPos pos,
        long nowTick
    ) {
        if (bus == null || s == null || orderType == null) return;
        DomainEventType evType = DomainEventType.CONSTRUCTION_COMPLETED;
        DomainEvent.Significance sig = DomainEvent.Significance.LOCAL;
        if (orderType == SettlementEnums.WorkOrderType.REPAIR_STRUCTURE
            || orderType == SettlementEnums.WorkOrderType.REBUILD_STRUCTURE
            || orderType == SettlementEnums.WorkOrderType.REPAIR_WALL
            || orderType == SettlementEnums.WorkOrderType.REPAIR_GATE) {
            evType = DomainEventType.SETTLEMENT_REPAIRED;
        }
        bus.publish(DomainEvent.confirmed(evType, nowTick, "construction")
            .dimension(s.dimensionId)
            .settlementId(s.settlementId)
            .civilizationId(s.civilizationId)
            .factionId(s.factionId)
            .position(pos)
            .put("orderId", orderId != null ? orderId.toString() : "")
            .put("workOrderType", orderType.name())
            .significance(sig)
            .visibility(DomainEvent.Visibility.SETTLEMENT)
            .idempotencyKey("wo_done:" + s.settlementId + ":" + orderId + ":" + nowTick)
            .build());
    }

    public static void publishCitizenOrGuardDeath(
        GlobalEventBus bus,
        SettlementRecord s,
        boolean wasGuard,
        @Nullable String entityUuid,
        BlockPos pos,
        long nowTick
    ) {
        if (bus == null || s == null) return;
        bus.publish(DomainEvent.confirmed(DomainEventType.CITIZEN_DIED, nowTick, "living_settlements")
            .dimension(s.dimensionId)
            .settlementId(s.settlementId)
            .civilizationId(s.civilizationId)
            .factionId(s.factionId)
            .position(pos)
            .addInvolvedEntity(entityUuid)
            .put("wasGuard", wasGuard)
            .significance(wasGuard ? DomainEvent.Significance.REGIONAL : DomainEvent.Significance.LOCAL)
            .visibility(DomainEvent.Visibility.SETTLEMENT)
            .idempotencyKey("death:" + s.settlementId + ":" + entityUuid + ":" + nowTick)
            .build());
    }

    public static void publishShipLaunched(
        GlobalEventBus bus,
        String dimensionId,
        String settlementId,
        String civilizationId,
        String shipId,
        String shipType,
        BlockPos pos,
        long nowTick
    ) {
        if (bus == null) return;
        bus.publish(DomainEvent.confirmed(DomainEventType.SHIP_LAUNCHED, nowTick, "living_ships")
            .dimension(dimensionId)
            .settlementId(settlementId)
            .civilizationId(civilizationId)
            .position(pos)
            .addInvolvedEntity(shipId)
            .put("shipType", shipType)
            .significance(DomainEvent.Significance.LOCAL)
            .visibility(DomainEvent.Visibility.REGIONAL)
            .idempotencyKey("ship_launch:" + shipId)
            .build());
    }
}
