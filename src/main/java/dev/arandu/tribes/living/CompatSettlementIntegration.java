package dev.arandu.tribes.living;

import dev.arandu.tribes.events.DomainEvent;
import dev.arandu.tribes.events.DomainEventType;
import dev.arandu.tribes.events.GlobalEventBus;
import dev.arandu.tribes.living.CompatStructureRegistry.CompatEntry;
import dev.arandu.tribes.living.CompatStructureRegistry.FunctionalRole;
import net.minecraft.core.BlockPos;

/**
 * Connects Cultural Compatibility Structures with Tribes' Domain Event Bus,
 * separated Vampirism supernatural affiliation (never erasing cultural identity),
 * and Living Settlements autonomous construction needs.
 */
public final class CompatSettlementIntegration {
    public enum SupernaturalAffiliation {
        NONE,
        HUNTER,
        VAMPIRE
    }

    private CompatSettlementIntegration() {}

    public static CompatEntry selectAutonomousExpansionForNeed(
        SettlementRecord settlement,
        SettlementStructureRegistry.StructureCategory needCategory,
        CompatCompositionPlanner.ModAvailability mods,
        boolean vampirismThreat,
        boolean honeyDemandHigh
    ) {
        if (settlement == null) return null;
        String culture = settlement.civilizationId;
        ListCandidate: {
            FunctionalRole targetRole = switch (needCategory) {
                case AGRICULTURAL -> honeyDemandHigh ? FunctionalRole.APIARY : FunctionalRole.CROP_PLANTATION;
                case PRODUCTION -> settlement.population >= 20 ? FunctionalRole.CHEF_KITCHEN : FunctionalRole.COOK_KITCHEN;
                case DEFENSE -> vampirismThreat ? FunctionalRole.HUNTER_RESIDENCE : null;
                case CIVIC -> vampirismThreat ? FunctionalRole.PURIFICATION_SANCTUARY : FunctionalRole.BOUNTY_POST;
                default -> null;
            };
            if (targetRole == null) break ListCandidate;
            CompatEntry entry = CompatStructureRegistry.byCultureAndRole(culture, targetRole);
            if (entry == null) break ListCandidate;
            if (!entry.supportsAutonomousConstruction()) break ListCandidate;
            if (settlement.population < entry.minimumPopulation() || settlement.developmentLevel < entry.minimumDevelopment()) {
                break ListCandidate;
            }
            for (String reqMod : entry.requiredMods()) {
                if (!mods.isLoaded(reqMod)) break ListCandidate;
            }
            return entry;
        }
        return null;
    }

    public static void publishPlanned(GlobalEventBus bus, SettlementRecord settlement, CompatEntry entry,
                                      BlockPos pos, long tick) {
        if (bus == null || settlement == null || entry == null) return;
        bus.publish(DomainEvent.builder(DomainEventType.COMPAT_STRUCTURE_PLANNED, tick)
            .eventKind(DomainEvent.EventKind.ORDER)
            .sourceSystem("compat_planner")
            .settlementId(settlement.settlementId)
            .civilizationId(entry.civilizationId())
            .position(pos)
            .put("structureId", entry.structureId())
            .put("templateId", entry.templateId())
            .put("compatibilityMod", entry.compatibilityMod())
            .idempotencyKey("compat_planned:" + settlement.settlementId + ":" + entry.structureId() + ":" + tick)
            .build());
    }

    public static void publishConstructed(GlobalEventBus bus, SettlementRecord settlement, CompatEntry entry,
                                          BlockPos pos, long tick) {
        if (bus == null || settlement == null || entry == null) return;
        bus.publish(DomainEvent.confirmed(DomainEventType.COMPAT_STRUCTURE_CONSTRUCTED, tick, "compat_integration")
            .settlementId(settlement.settlementId)
            .civilizationId(entry.civilizationId())
            .position(pos)
            .put("structureId", entry.structureId())
            .put("templateId", entry.templateId())
            .put("compatibilityMod", entry.compatibilityMod())
            .idempotencyKey("compat_constructed:" + settlement.settlementId + ":" + entry.structureId() + ":" + tick)
            .build());
        DomainEventType milestone = switch (entry.functionalRole()) {
            case TELEPORT_MONUMENT -> DomainEventType.WAYSTONE_REGISTERED;
            case BOUNTY_POST -> DomainEventType.BOUNTY_POST_ESTABLISHED;
            case TERRITORIAL_TOTEM -> DomainEventType.VAMPIRE_TOTEM_REGISTERED;
            case COPPER_WORKSHOP -> DomainEventType.COPPER_WORKSHOP_ESTABLISHED;
            case APIARY -> DomainEventType.APIARY_ESTABLISHED;
            case CROP_PLANTATION -> DomainEventType.CROP_VARIETY_INTRODUCED;
            case FRUIT_ORCHARD -> DomainEventType.ORCHARD_ESTABLISHED;
            case COOK_KITCHEN, CHEF_KITCHEN -> DomainEventType.CULINARY_PRODUCTION_EXPANDED;
            default -> null;
        };
        if (milestone != null) {
            bus.publish(DomainEvent.confirmed(milestone, tick, "compat_integration")
                .settlementId(settlement.settlementId)
                .civilizationId(entry.civilizationId())
                .position(pos)
                .put("structureId", entry.structureId())
                .put("templateId", entry.templateId())
                .idempotencyKey("compat_milestone:" + settlement.settlementId + ":" + milestone.name() + ":" + tick)
                .build());
        }
    }

    public static void publishSupernaturalChange(GlobalEventBus bus, SettlementRecord settlement,
                                                 SupernaturalAffiliation from, SupernaturalAffiliation to,
                                                 BlockPos pos, long tick) {
        if (bus == null || settlement == null || from == to) return;
        bus.publish(DomainEvent.confirmed(DomainEventType.SETTLEMENT_SUPERNATURAL_AFFILIATION_CHANGED, tick, "compat_integration")
            .settlementId(settlement.settlementId)
            .civilizationId(settlement.civilizationId)
            .position(pos)
            .put("from", from.name())
            .put("to", to.name())
            .idempotencyKey("supernatural:" + settlement.settlementId + ":" + to.name() + ":" + tick)
            .build());
    }

    public static void publishCopperGolemCreated(GlobalEventBus bus, String settlementId, String culture,
                                               BlockPos pos, long tick) {
        if (bus == null) return;
        bus.publish(DomainEvent.confirmed(DomainEventType.COPPER_GOLEM_CREATED, tick, "compat_integration")
            .settlementId(settlementId)
            .civilizationId(culture)
            .position(pos)
            .put("entityType", "friendsandfoes:copper_golem")
            .idempotencyKey("copper_golem:" + settlementId + ":" + (pos != null ? pos.asLong() : tick))
            .build());
    }
}
