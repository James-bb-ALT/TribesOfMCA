package dev.arandu.tribes.chronicle;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.arandu.tribes.living.SettlementWorldSavedData;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

import java.util.List;
import java.util.Locale;

/**
 * In-game chronicle query and readable written-book issuing commands under /tribes chronicle ...
 */
public final class ChronicleCommands {
    private ChronicleCommands() {}

    public static void registerSubcommands(LiteralArgumentBuilder<CommandSourceStack> root) {
        var chron = Commands.literal("chronicle");

        chron.then(Commands.literal("view")
            .executes(ctx -> showView(ctx.getSource(), "world", ""))
            .then(Commands.argument("scope", StringArgumentType.word())
                .executes(ctx -> showView(ctx.getSource(), StringArgumentType.getString(ctx, "scope"), ""))
                .then(Commands.argument("targetId", StringArgumentType.greedyString())
                    .executes(ctx -> showView(ctx.getSource(),
                        StringArgumentType.getString(ctx, "scope"),
                        StringArgumentType.getString(ctx, "targetId"))))));

        chron.then(Commands.literal("book")
            .then(Commands.argument("kind", StringArgumentType.word())
                .executes(ctx -> giveBook(ctx.getSource(), StringArgumentType.getString(ctx, "kind"), ""))
                .then(Commands.argument("targetId", StringArgumentType.greedyString())
                    .executes(ctx -> giveBook(ctx.getSource(),
                        StringArgumentType.getString(ctx, "kind"),
                        StringArgumentType.getString(ctx, "targetId"))))));

        root.then(chron);
    }

    private static int showView(CommandSourceStack src, String scope, String targetId) {
        ServerLevel level = src.getLevel();
        WorldChronicle chron = SettlementWorldSavedData.get(level).chronicle();
        List<ChronicleEntry> list = switch (scope.toLowerCase(Locale.ROOT)) {
            case "settlement" -> chron.entriesForSettlement(targetId, true);
            case "civ", "culture" -> chron.entriesForCivilization(targetId);
            default -> chron.allEntries();
        };
        src.sendSuccess(() -> Component.literal("=== WORLD CHRONICLE (" + list.size() + " entries) ==="), false);
        int from = Math.max(0, list.size() - 10);
        for (int i = from; i < list.size(); i++) {
            ChronicleEntry e = list.get(i);
            src.sendSuccess(() -> Component.literal("[" + e.formattedDate() + "] " + e.headline), false);
        }
        return 1;
    }

    private static int giveBook(CommandSourceStack src, String kindRaw, String targetId) {
        if (!(src.getEntity() instanceof ServerPlayer player)) {
            src.sendFailure(Component.literal("Este comando requer um jogador para receber o livro."));
            return 0;
        }
        HistoricalBookBuilder.BookKind kind = switch (kindRaw.toLowerCase(Locale.ROOT)) {
            case "settlement" -> HistoricalBookBuilder.BookKind.SETTLEMENT_ANNALS;
            case "culture", "civ" -> HistoricalBookBuilder.BookKind.CULTURAL_HISTORY;
            case "routes", "atlas" -> HistoricalBookBuilder.BookKind.ROUTE_ATLAS;
            case "ruins" -> HistoricalBookBuilder.BookKind.RUINS_AND_DISCOVERIES;
            case "cartography", "cartographer" -> HistoricalBookBuilder.BookKind.CARTOGRAPHER_JOURNAL;
            case "personal", "adventure" -> HistoricalBookBuilder.BookKind.PERSONAL_ADVENTURE_LOG;
            default -> HistoricalBookBuilder.BookKind.WORLD_CHRONICLE;
        };
        WorldChronicle chron = SettlementWorldSavedData.get(src.getLevel()).chronicle();
        var volumes = HistoricalBookBuilder.buildVolumes(chron, kind, targetId, player.getName().getString());
        for (var vol : volumes) {
            ItemStack book = new ItemStack(Items.WRITTEN_BOOK);
            book.setTag(vol.toWrittenBookTag());
            if (!player.getInventory().add(book)) {
                player.drop(book, false);
            }
        }
        src.sendSuccess(() -> Component.literal("Entregue " + volumes.size() + " volume(s) de '" + kind.defaultTitle + "'."), false);
        return volumes.size();
    }
}
