package dev.arandu.tribes.inspector;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.arandu.tribes.living.SettlementRecord;
import dev.arandu.tribes.living.SettlementWorldSavedData;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;

import java.util.List;

/**
 * Administrative Simulation Inspector subcommands under /tribes inspector ...
 */
public final class InspectorCommands {
    private InspectorCommands() {}

    public static void registerSubcommands(LiteralArgumentBuilder<CommandSourceStack> root) {
        var insp = Commands.literal("inspector").requires(src -> src.hasPermission(2));

        insp.then(Commands.literal("settlement")
            .executes(ctx -> inspectNearest(ctx.getSource(), "overview"))
            .then(Commands.argument("tab", StringArgumentType.word())
                .executes(ctx -> inspectNearest(ctx.getSource(), StringArgumentType.getString(ctx, "tab")))
                .then(Commands.argument("settlementId", StringArgumentType.greedyString())
                    .executes(ctx -> inspectById(ctx.getSource(),
                        StringArgumentType.getString(ctx, "settlementId"),
                        StringArgumentType.getString(ctx, "tab"))))));

        insp.then(Commands.literal("performance")
            .executes(ctx -> {
                ServerLevel level = ctx.getSource().getLevel();
                SettlementWorldSavedData data = SettlementWorldSavedData.get(level);
                for (String line : data.inspector().buildPerformanceReport(data.eventBus())) {
                    ctx.getSource().sendSuccess(() -> Component.literal(line), false);
                }
                return 1;
            }));

        insp.then(Commands.literal("events")
            .executes(ctx -> {
                ServerLevel level = ctx.getSource().getLevel();
                SettlementWorldSavedData data = SettlementWorldSavedData.get(level);
                var recent = data.eventBus().recentHistory(12);
                ctx.getSource().sendSuccess(() -> Component.literal("=== GLOBAL EVENT BUS RECENT (" + recent.size() + ") ==="), false);
                for (var ev : recent) {
                    ctx.getSource().sendSuccess(() -> Component.literal(
                        "[t=" + ev.gameTime + "] " + ev.eventType + " [" + ev.eventKind + "/" + ev.significance + "]"
                            + (ev.settlementId != null ? " @" + ev.settlementId : "")
                    ), false);
                }
                return 1;
            }));

        insp.then(Commands.literal("overlay")
            .executes(ctx -> {
                ServerLevel level = ctx.getSource().getLevel();
                SettlementWorldSavedData data = SettlementWorldSavedData.get(level);
                var snap = SpatialOverlaySnapshot.captureSettlements(data.settlements().values(), level.getGameTime());
                ctx.getSource().sendSuccess(() -> Component.literal(
                    "SpatialOverlay tick=" + snap.capturedTick + " totalFeatures=" + snap.features.size()
                        + " territories=" + snap.byLayer(SpatialOverlaySnapshot.Layer.TERRITORY_AND_PERIMETER).size()
                        + " ruins=" + snap.byLayer(SpatialOverlaySnapshot.Layer.HISTORICAL_RUINS).size()
                        + " defense=" + snap.byLayer(SpatialOverlaySnapshot.Layer.DEFENSE_COVERAGE).size()
                ), false);
                return 1;
            }));

        root.then(insp);
    }

    private static int inspectNearest(CommandSourceStack src, String tab) {
        ServerLevel level = src.getLevel();
        SettlementWorldSavedData data = SettlementWorldSavedData.get(level);
        SettlementRecord target = null;
        if (src.getEntity() instanceof ServerPlayer player) {
            target = data.findByPosition(level.dimension().location().toString(), player.blockPosition());
        }
        if (target == null && !data.settlements().isEmpty()) {
            target = data.settlements().values().iterator().next();
        }
        return printSettlement(src, data, target, tab);
    }

    private static int inspectById(CommandSourceStack src, String settlementId, String tab) {
        ServerLevel level = src.getLevel();
        SettlementWorldSavedData data = SettlementWorldSavedData.get(level);
        return printSettlement(src, data, data.getSettlement(settlementId), tab);
    }

    private static int printSettlement(CommandSourceStack src, SettlementWorldSavedData data, SettlementRecord target, String tab) {
        List<String> lines = data.inspector().buildSettlementReport(target, data.workOrders(), data.requests(), data.eventBus(), tab);
        for (String line : lines) {
            src.sendSuccess(() -> Component.literal(line), false);
        }
        return target != null ? 1 : 0;
    }
}
