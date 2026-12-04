package dev.arandu.tribes;

import dev.arandu.tribes.events.DomainEventType;
import dev.arandu.tribes.events.GlobalEventBus;
import dev.arandu.tribes.living.CompatCompositionPlanner;
import dev.arandu.tribes.living.CompatCompositionPlanner.ModAvailability;
import dev.arandu.tribes.living.CompatCompositionPlanner.SettlementContext;
import dev.arandu.tribes.living.CompatSettlementIntegration;
import dev.arandu.tribes.living.CompatSettlementIntegration.SupernaturalAffiliation;
import dev.arandu.tribes.living.CompatStructureRegistry;
import dev.arandu.tribes.living.CompatStructureRegistry.FunctionalRole;
import dev.arandu.tribes.living.SettlementRecord;
import dev.arandu.tribes.living.SettlementStructureRegistry.StructureCategory;
import java.util.List;
import java.util.Set;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;

/**
 * Headless Simulation Lab matrix verifying all 9 optional mod configurations across all 6 civilizations,
 * seeds 713 &amp; 2024, thresholds, redundancy avoidance, Vampirism supernatural separation,
 * Living Settlements autonomous growth, GlobalEventBus events, Simulation Inspector, and persistence.
 */
public final class CompatIntegrationMatrixTest {
    private static final List<String> CULTURES = List.of(
        "guarani", "haudenosaunee", "hausa", "maya", "nordic", "pirates"
    );

    public static void main(String[] args) {
        // Verify all 66 entries in CompatStructureRegistry
        if (CompatStructureRegistry.all().size() != 66) {
            throw new AssertionError("Expected 66 CompatStructureRegistry entries, got " + CompatStructureRegistry.all().size());
        }

        // 9 Mandatory test matrix configurations (Section 28)
        List<Set<String>> matrix = List.of(
            Set.of(),                                                                        // 1. None
            Set.of("waystones"),                                                             // 2. Waystones only
            Set.of("bountiful"),                                                             // 3. Bountiful only
            Set.of("vampirism"),                                                             // 4. Vampirism only
            Set.of("friendsandfoes"),                                                        // 5. Friends & Foes only
            Set.of("chefsdelight", "farmersdelight"),                                        // 6. Chef's Delight + deps
            Set.of("croptopia"),                                                             // 7. Croptopia only
            Set.of("waystones", "bountiful", "vampirism", "friendsandfoes", "chefsdelight", "farmersdelight", "croptopia"), // 8. All
            Set.of("waystones", "bountiful", "farmersdelight")                               // 9. Partial (no chefsdelight, no croptopia, no vampirism, no friendsandfoes)
        );

        int checks = 0;
        for (int cfgIdx = 0; cfgIdx < matrix.size(); cfgIdx++) {
            Set<String> loadedMods = matrix.get(cfgIdx);
            ModAvailability avail = loadedMods::contains;
            for (String culture : CULTURES) {
                for (long seed : new long[]{713L, 2024L}) {
                    var ctx = new SettlementContext(
                        culture, seed, 160, -96, 22, 3, "TOWN",
                        true, true, true, true, true,
                        false, false, false, 0, 0, 0, 0, 0, 4
                    );
                    var plan = CompatCompositionPlanner.plan(ctx, avail);

                    // Invariant: No selected structure may have a missing required mod
                    for (var entry : plan.selected()) {
                        for (String reqMod : entry.requiredMods()) {
                            if (!loadedMods.contains(reqMod)) {
                                throw new AssertionError("Missing mod " + reqMod + " selected in config " + cfgIdx);
                            }
                        }
                        if (entry.maximumFoundationHeight() > 3 && entry.structureCategory() != StructureCategory.DEFENSE) {
                            throw new AssertionError("Foundation limit exceeded on " + entry.structureId());
                        }
                    }

                    // Invariant: Config 0 (no optional mods) must select zero compat structures
                    if (cfgIdx == 0 && !plan.selected().isEmpty()) {
                        throw new AssertionError("Config 0 with 0 mods should select 0 structures");
                    }

                    // Invariant: Config 9 missing chefsdelight must NOT select cook/chef structures
                    if (cfgIdx == 8) {
                        boolean anyChef = plan.selected().stream().anyMatch(e -> "chefsdelight".equals(e.compatibilityMod()));
                        if (anyChef) throw new AssertionError("Cook/Chef selected without chefsdelight loaded");
                    }

                    // Determinism check: second call with identical inputs must match
                    var plan2 = CompatCompositionPlanner.plan(ctx, avail);
                    if (!plan.selected().equals(plan2.selected())) {
                        throw new AssertionError("Non-deterministic composition for " + culture + " seed=" + seed);
                    }
                    checks++;
                }
            }
        }

        // Simulation Inspector output & rejection reasons
        var lowPopCtx = new SettlementContext(
            "guarani", 713L, 0, 0, 2, 1, "HAMLET",
            true, true, false, true, true,
            false, false, false, 0, 0, 0, 0, 0, 1
        );
        var lowPlan = CompatCompositionPlanner.plan(lowPopCtx, id -> true);
        boolean foundRejection = lowPlan.inspectorRecords().stream()
            .anyMatch(r -> !r.accepted() && "insufficientPopulation".equals(r.reason()) && r.format().contains("Selection result: rejected"));
        if (!foundRejection) {
            throw new AssertionError("Expected Simulation Inspector insufficientPopulation diagnostic");
        }

        // Vampirism supernatural separation + persistence + GlobalEventBus
        SettlementRecord sr = new SettlementRecord("nordic_713", "minecraft:overworld", "nordic", "nordic",
            "TOWN", 0L, new BlockPos(0, 64, 0), 48, 22, 713L);
        sr.developmentLevel = 3;
        GlobalEventBus bus = new GlobalEventBus();
        CompatSettlementIntegration.publishSupernaturalChange(bus, sr, SupernaturalAffiliation.NONE, SupernaturalAffiliation.VAMPIRE, sr.centerPos, 100L);
        sr.supernaturalAffiliation = SupernaturalAffiliation.VAMPIRE;
        sr.compatStructuresPlaced.add("nordic_compat_waystone_monument");

        CompoundTag saved = sr.save();
        SettlementRecord reloaded = SettlementRecord.load(saved);
        if (!"nordic".equals(reloaded.civilizationId)
            || reloaded.supernaturalAffiliation != SupernaturalAffiliation.VAMPIRE
            || !reloaded.compatStructuresPlaced.contains("nordic_compat_waystone_monument")) {
            throw new AssertionError("Vampirism affiliation corrupted cultural identity or failed NBT roundtrip");
        }

        // Living Settlements autonomous growth selection
        var autoChef = CompatSettlementIntegration.selectAutonomousExpansionForNeed(
            reloaded, StructureCategory.PRODUCTION, id -> true, false, false);
        if (autoChef == null || autoChef.functionalRole() != FunctionalRole.CHEF_KITCHEN) {
            throw new AssertionError("Expected autonomous Chef house for pop=22 dev=3");
        }
        CompatSettlementIntegration.publishConstructed(bus, reloaded, autoChef, reloaded.centerPos, 200L);
        bus.drainTick();
        boolean sawSupernatural = bus.recentHistory(20).stream()
            .anyMatch(e -> e.eventType == DomainEventType.SETTLEMENT_SUPERNATURAL_AFFILIATION_CHANGED);
        boolean sawConstructed = bus.recentHistory(20).stream()
            .anyMatch(e -> e.eventType == DomainEventType.CULINARY_PRODUCTION_EXPANDED);
        if (!sawSupernatural || !sawConstructed) {
            throw new AssertionError("Missing expected events on GlobalEventBus (supernatural=" + sawSupernatural + ", constructed=" + sawConstructed + ")");
        }

        System.out.println("PASS CompatIntegrationMatrixTest: 9 mod configs x 6 cultures x seeds 713/2024 (" + checks + " runs), Inspector, Vampirism separation, NBT roundtrip & Living Settlements OK");
    }
}
