package dev.arandu.tribes.livingworld;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.arandu.tribes.landtravel.transport.TransportCapabilityRegistry;
import dev.arandu.tribes.living.SettlementWorldSavedData;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;

/**
 * Unified command family under /tribes for Living World systems:
 * /tribes world, caravans, cartographers, roads, bridges, reserves, migrations, ruins.
 */
public final class LivingWorldCommands {
    private LivingWorldCommands() {}

    public static void registerSubcommands(LiteralArgumentBuilder<CommandSourceStack> root) {
        root.then(Commands.literal("world").executes(ctx -> {
            ServerLevel level = ctx.getSource().getLevel();
            SettlementWorldSavedData s = SettlementWorldSavedData.get(level);
            LivingWorldSavedData lw = LivingWorldSavedData.get(level);
            ctx.getSource().sendSuccess(() -> Component.literal(
                "=== TRIBES LIVING WORLD === Settlements=" + s.settlements().size()
                    + " Chronicle=" + s.chronicle().allEntries().size()
                    + " ActiveCaravans=" + lw.caravans().activeCount()
                    + " CompletedCaravans=" + lw.caravans().completedTripsCount()
                    + " Roads=" + lw.roads().allRoads().size()
                    + " Bridges=" + lw.bridges().openBridgesCount() + "/" + lw.bridges().allBridges().size()
                    + " Migrations=" + lw.migrations().completedMigrationsCount()
                    + " Reserves=" + lw.reserves().allReserves().size()
                    + " | " + TransportCapabilityRegistry.summaryLine()
            ), false);
            return 1;
        }));

        root.then(Commands.literal("caravan").executes(ctx -> {
            LivingWorldSavedData lw = LivingWorldSavedData.get(ctx.getSource().getLevel());
            ctx.getSource().sendSuccess(() -> Component.literal(
                "Caravans active=" + lw.caravans().activeCount()
                    + " completed=" + lw.caravans().completedTripsCount()
                    + " cargoMoved=" + lw.caravans().totalTradeUnitsMoved()
            ), false);
            return 1;
        }));

        root.then(Commands.literal("road").executes(ctx -> {
            LivingWorldSavedData lw = LivingWorldSavedData.get(ctx.getSource().getLevel());
            ctx.getSource().sendSuccess(() -> Component.literal(
                "Roads tracked=" + lw.roads().allRoads().size()
            ), false);
            for (var r : lw.roads().allRoads()) {
                ctx.getSource().sendSuccess(() -> Component.literal(
                    "  " + r.corridorId + " stage=" + r.stage + " uses=" + r.totalTraversals
                ), false);
            }
            return 1;
        }));

        root.then(Commands.literal("bridge").executes(ctx -> {
            LivingWorldSavedData lw = LivingWorldSavedData.get(ctx.getSource().getLevel());
            ctx.getSource().sendSuccess(() -> Component.literal(
                "Bridges total=" + lw.bridges().allBridges().size() + " open=" + lw.bridges().openBridgesCount()
            ), false);
            for (var b : lw.bridges().allBridges()) {
                ctx.getSource().sendSuccess(() -> Component.literal(
                    "  " + b.bridgeId + " (" + b.profile.name() + ") state=" + b.state
                        + " modules=" + b.completedModules + "/" + b.totalModules
                ), false);
            }
            return 1;
        }));

        root.then(Commands.literal("ruin").executes(ctx -> {
            SettlementWorldSavedData s = SettlementWorldSavedData.get(ctx.getSource().getLevel());
            LivingWorldSavedData lw = LivingWorldSavedData.get(ctx.getSource().getLevel());
            long ruined = s.settlements().values().stream().filter(r -> r.ruinState).count();
            ctx.getSource().sendSuccess(() -> Component.literal(
                "Ruined settlements=" + ruined + " | historical records tracked=" + s.settlements().size()
            ), false);
            for (var r : s.settlements().values()) {
                var h = lw.ruins().getOrCreateHistory(r);
                ctx.getSource().sendSuccess(() -> Component.literal(
                    "  " + r.settlementId + " state=" + h.lifecycleState + " decay=" + String.format("%.1f", r.decayScore)
                ), false);
            }
            return 1;
        }));
    }
}
