package dev.arandu.tribes.naval;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.arandu.tribes.adventures.AdventureEnums.PlayerAdventureRole;
import dev.arandu.tribes.adventures.AdventureRecord;
import dev.arandu.tribes.adventures.MissionParticipationService;
import dev.arandu.tribes.naval.ShipboardCommunity.ShipboardRequest;
import dev.arandu.tribes.naval.ShipboardCommunity.VesselEquipmentTier;
import dev.arandu.tribes.naval.ShipboardModuleRegistry.InstalledModule;
import dev.arandu.tribes.naval.ShipboardModuleRegistry.ModuleKind;
import dev.arandu.tribes.politics.CommunityLedger;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;

import java.util.List;
import java.util.Locale;

/**
 * Unified `/tribes adventure` and `/tribes naval` command suite hooked directly onto `/tribes`.
 */
public final class LivingShipsCommands {
    private LivingShipsCommands() {}

    public static void registerSubcommands(LiteralArgumentBuilder<CommandSourceStack> root) {
        LiteralArgumentBuilder<CommandSourceStack> adv = Commands.literal("adventure")
            .then(Commands.literal("list").executes(ctx -> listAdventures(ctx.getSource())))
            .then(Commands.literal("discoveries").executes(ctx -> listDiscoveries(ctx.getSource())))
            .then(Commands.literal("inspect").executes(ctx -> inspectNearestAdventure(ctx.getSource())))
            .then(Commands.literal("apply")
                .then(Commands.argument("role", StringArgumentType.word())
                    .executes(ctx -> applyAdventure(ctx.getSource(), StringArgumentType.getString(ctx, "role"))))
                .executes(ctx -> applyAdventure(ctx.getSource(), "passenger")))
            .then(Commands.literal("board").executes(ctx -> boardAdventure(ctx.getSource())))
            .then(Commands.literal("leave").executes(ctx -> leaveAdventure(ctx.getSource(), false)))
            .then(Commands.literal("abandon").executes(ctx -> leaveAdventure(ctx.getSource(), true)))
            .then(Commands.literal("reward").executes(ctx -> claimRewards(ctx.getSource())));

        LiteralArgumentBuilder<CommandSourceStack> naval = Commands.literal("naval")
            .then(Commands.literal("capabilities").executes(ctx -> showCapabilities(ctx.getSource())))
            .then(Commands.literal("integration_status").executes(ctx -> showCapabilities(ctx.getSource())))
            .then(Commands.literal("prepare_disable").requires(s -> s.hasPermission(2)).executes(ctx -> prepareDisable(ctx.getSource())))
            .then(Commands.literal("fleet_communities").executes(ctx -> listCommunities(ctx.getSource())))
            .then(Commands.literal("reputation").executes(ctx -> inspectReputation(ctx.getSource())))
            .then(Commands.literal("requests").executes(ctx -> listRequests(ctx.getSource())))
            .then(Commands.literal("fulfill").executes(ctx -> fulfillRequest(ctx.getSource())))
            .then(Commands.literal("repair").executes(ctx -> repairShip(ctx.getSource())))
            .then(Commands.literal("recruit").executes(ctx -> recruitOnShip(ctx.getSource())))
            .then(Commands.literal("claim_captain").executes(ctx -> claimCaptain(ctx.getSource())))
            .then(Commands.literal("order")
                .then(Commands.literal("manual").executes(ctx -> setOrder(ctx.getSource(), false, "MANUAL", null)))
                .then(Commands.literal("hold").executes(ctx -> setOrder(ctx.getSource(), true, "HOLD", null)))
                .then(Commands.literal("return_home").executes(ctx -> setOrder(ctx.getSource(), true, "RETURN_HOME", null)))
                .then(Commands.literal("sail_to")
                    .then(Commands.argument("x", IntegerArgumentType.integer())
                        .then(Commands.argument("y", IntegerArgumentType.integer())
                            .then(Commands.argument("z", IntegerArgumentType.integer())
                                .executes(ctx -> setOrder(ctx.getSource(), true, "SAIL_TO",
                                    new BlockPos(
                                        IntegerArgumentType.getInteger(ctx, "x"),
                                        IntegerArgumentType.getInteger(ctx, "y"),
                                        IntegerArgumentType.getInteger(ctx, "z")))))))))
            .then(Commands.literal("module")
                .then(Commands.literal("list").executes(ctx -> listModules(ctx.getSource())))
                .then(Commands.literal("install")
                    .then(Commands.argument("kind", StringArgumentType.word())
                        .executes(ctx -> installModule(ctx.getSource(), StringArgumentType.getString(ctx, "kind")))))
                .then(Commands.literal("open")
                    .then(Commands.argument("kind", StringArgumentType.word())
                        .executes(ctx -> openModule(ctx.getSource(), StringArgumentType.getString(ctx, "kind"))))))
            .then(Commands.literal("arm")
                .then(Commands.argument("tier", StringArgumentType.word())
                    .executes(ctx -> armShip(ctx.getSource(), StringArgumentType.getString(ctx, "tier")))))
            .then(Commands.literal("port_cannons").executes(ctx -> listPortCannons(ctx.getSource())));

        root.then(adv);
        root.then(naval);
    }

    private static int showCapabilities(CommandSourceStack src) {
        for (String line : OptionalNavalIntegration.formatStatusLines()) {
            src.sendSuccess(() -> Component.literal("[Tribes Naval] " + line), false);
        }
        return 1;
    }

    private static int prepareDisable(CommandSourceStack src) {
        var rep = OptionalNavalIntegration.prepareDisable(src.getServer());
        src.sendSuccess(() -> Component.literal("[Tribes Naval] " + rep.message()), true);
        return 1;
    }

    private static int listAdventures(CommandSourceStack src) {
        LivingShipsSavedData data = LivingShipsSavedData.get(src.getLevel());
        if (data.adventures().adventures().isEmpty()) {
            src.sendSuccess(() -> Component.literal("[Tribes Aventura] Nenhuma aventura ativa no momento."), false);
            return 1;
        }
        for (AdventureRecord a : data.adventures().adventures().values()) {
            src.sendSuccess(() -> Component.literal(String.format(
                "[Aventura] %s | civ=%s | estado=%s | destino=%s | minTrust=%d",
                a.title, a.cultureId, a.missionState.name(), a.plannedDestinationLabel, a.minTrustRequired
            )), false);
        }
        return 1;
    }

    private static int listDiscoveries(CommandSourceStack src) {
        LivingShipsSavedData data = LivingShipsSavedData.get(src.getLevel());
        if (data.adventures().discoveryLog().isEmpty()) {
            src.sendSuccess(() -> Component.literal("[Tribes Aventura] Nenhuma descoberta maritima registrada ainda."), false);
            return 1;
        }
        for (String d : data.adventures().discoveryLog()) {
            src.sendSuccess(() -> Component.literal(d), false);
        }
        return 1;
    }

    private static int inspectNearestAdventure(CommandSourceStack src) {
        if (!(src.getEntity() instanceof ServerPlayer player)) return 0;
        LivingShipsSavedData data = LivingShipsSavedData.get(src.getLevel());
        AdventureRecord adv = data.adventures().findNearestJoinable(player.blockPosition(), 256.0);
        if (adv == null) {
            src.sendFailure(Component.literal("Nenhuma aventura emergente encontrada em ate 256 blocos."));
            return 0;
        }
        var part = adv.participants.get(player.getUUID());
        src.sendSuccess(() -> Component.literal(String.format(
            "[Aventura] %s | missao=%s | suaParticipacao=%s | notas=%d",
            adv.title, adv.missionState.name(), part != null ? part.state.name() : "NONE", adv.journalNotes.size()
        )), false);
        return 1;
    }

    private static int applyAdventure(CommandSourceStack src, String roleRaw) {
        if (!(src.getEntity() instanceof ServerPlayer player)) return 0;
        LivingShipsSavedData data = LivingShipsSavedData.get(src.getLevel());
        AdventureRecord adv = data.adventures().findNearestJoinable(player.blockPosition(), 256.0);
        if (adv == null) {
            src.sendFailure(Component.literal("Nenhuma aventura próxima para se candidatar."));
            return 0;
        }
        PlayerAdventureRole role;
        try {
            role = PlayerAdventureRole.valueOf(roleRaw.toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException e) {
            role = PlayerAdventureRole.PASSENGER;
        }
        int trust = 5;
        CommunityLedger ledger = LivingShipsEngine.currentLedger();
        if (ledger != null) {
            for (var c : ledger.communities()) {
                if (adv.cultureId.equalsIgnoreCase(c.culture)) {
                    for (var sb : ledger.socialBonds()) {
                        if (player.getUUID().equals(sb.player)) {
                            trust = Math.max(trust, sb.trust);
                        }
                    }
                }
            }
        }
        var res = data.adventures().applyPlayer(adv.adventureId, player.getUUID(), role, trust, false, player.serverLevel().getGameTime());
        data.setDirty();
        src.sendSuccess(() -> Component.literal("[Aventura] " + res.message()), false);
        return res.success() ? 1 : 0;
    }

    private static int boardAdventure(CommandSourceStack src) {
        if (!(src.getEntity() instanceof ServerPlayer player)) return 0;
        LivingShipsSavedData data = LivingShipsSavedData.get(src.getLevel());
        AdventureRecord adv = data.adventures().findNearestJoinable(player.blockPosition(), 256.0);
        if (adv == null) {
            src.sendFailure(Component.literal("Nenhuma aventura próxima para embarcar."));
            return 0;
        }
        var res = data.adventures().boardPlayer(adv.adventureId, player.getUUID(), player.serverLevel().getGameTime(), player.serverLevel(), player);
        data.setDirty();
        src.sendSuccess(() -> Component.literal("[Aventura] " + res.message()), false);
        return res.success() ? 1 : 0;
    }

    private static int leaveAdventure(CommandSourceStack src, boolean voluntaryAbandon) {
        if (!(src.getEntity() instanceof ServerPlayer player)) return 0;
        LivingShipsSavedData data = LivingShipsSavedData.get(src.getLevel());
        AdventureRecord adv = data.adventures().findNearestJoinable(player.blockPosition(), 512.0);
        if (adv == null) {
            src.sendFailure(Component.literal("Nenhuma aventura ativa próxima."));
            return 0;
        }
        var res = data.adventures().leavePlayer(adv.adventureId, player.getUUID(), voluntaryAbandon, player.serverLevel().getGameTime(), player.serverLevel(), player);
        data.setDirty();
        src.sendSuccess(() -> Component.literal("[Aventura] " + res.message()), false);
        return res.success() ? 1 : 0;
    }

    private static int claimRewards(CommandSourceStack src) {
        if (!(src.getEntity() instanceof ServerPlayer player)) return 0;
        LivingShipsSavedData data = LivingShipsSavedData.get(src.getLevel());
        int given = 0;
        for (AdventureRecord adv : data.adventures().adventures().values()) {
            var part = adv.participants.get(player.getUUID());
            if (part != null && !part.rewardClaimed) {
                List<ItemStack> stacks = MissionParticipationService.buildEarnedRewards(adv, part);
                for (ItemStack st : stacks) {
                    player.getInventory().add(st);
                    given += st.getCount();
                }
                if (!stacks.isEmpty()) part.rewardClaimed = true;
            }
        }
        data.setDirty();
        int finalGiven = given;
        src.sendSuccess(() -> Component.literal("[Aventura] Recompensas coletadas: " + finalGiven + " item(ns)."), false);
        return 1;
    }

    private static int listCommunities(CommandSourceStack src) {
        LivingShipsSavedData data = LivingShipsSavedData.get(src.getLevel());
        if (data.mobileSettlements().communities().isEmpty()) {
            src.sendSuccess(() -> Component.literal("[Tribes Naval] Nenhuma comunidade flutuante registrada."), false);
            return 1;
        }
        for (ShipboardCommunity c : data.mobileSettlements().communities()) {
            src.sendSuccess(() -> Component.literal(String.format(
                "[Navio-Comunidade] %s (%s) | tier=%s | canhoes=%d/%d | pos=%s | naufragio=%s | capPlayer=%s | pilotoIA=%s(%s)",
                c.shipName, c.cultureId, c.equipmentTier.name(), c.installedCannons, c.maxCannons,
                c.currentPos.toShortString(), c.wrecked, c.playerCaptain, c.delegatedAiEnabled, c.delegatedOrder
            )), false);
        }
        return 1;
    }

    private static ShipboardCommunity nearestCom(ServerPlayer player) {
        return LivingShipsSavedData.get(player.serverLevel()).mobileSettlements().findNearest(player.blockPosition(), 160.0);
    }

    private static int inspectReputation(CommandSourceStack src) {
        if (!(src.getEntity() instanceof ServerPlayer player)) return 0;
        ShipboardCommunity com = nearestCom(player);
        if (com == null) {
            src.sendFailure(Component.literal("Nenhum navio-comunidade proximo (160 blocos)."));
            return 0;
        }
        var ps = com.getOrCreateStanding(player.getUUID(), player.serverLevel().getGameTime());
        src.sendSuccess(() -> Component.literal(String.format(
            "[Bordo %s] Patente=%s | score=%d | pedidos=%d | viagens=%d | residente=%s",
            com.shipName, ps.rank.name(), ps.score, ps.fulfilledRequests, ps.completedVoyages, ps.permanentResidentOnboard
        )), false);
        return 1;
    }

    private static int listRequests(CommandSourceStack src) {
        if (!(src.getEntity() instanceof ServerPlayer player)) return 0;
        ShipboardCommunity com = nearestCom(player);
        if (com == null) {
            src.sendFailure(Component.literal("Nenhum navio-comunidade proximo."));
            return 0;
        }
        for (ShipboardRequest r : com.requests) {
            if (!r.completed) {
                src.sendSuccess(() -> Component.literal(
                    "[Pedido " + com.shipName + "] " + r.itemId + " faltando=" + r.remaining() + " (" + r.reason + ")"
                ), false);
            }
        }
        return 1;
    }

    private static int fulfillRequest(CommandSourceStack src) {
        if (!(src.getEntity() instanceof ServerPlayer player)) return 0;
        ShipboardCommunity com = nearestCom(player);
        if (com == null) {
            src.sendFailure(Component.literal("Nenhum navio-comunidade proximo."));
            return 0;
        }
        var res = CrewMembershipService.fulfillRequestFromPlayer(
            com, player, null, LivingShipsEngine.currentLedger(), player.serverLevel().getGameTime()
        );
        LivingShipsSavedData.get(player.serverLevel()).setDirty();
        src.sendSuccess(() -> Component.literal("[Navio] " + res.message()), false);
        return res.success() ? 1 : 0;
    }

    private static int repairShip(CommandSourceStack src) {
        if (!(src.getEntity() instanceof ServerPlayer player)) return 0;
        ShipboardCommunity com = nearestCom(player);
        if (com == null) {
            src.sendFailure(Component.literal("Nenhum navio-comunidade proximo."));
            return 0;
        }
        var res = CrewMembershipService.applyRepairFromPlayer(
            com, player, 4, LivingShipsEngine.currentLedger(), player.serverLevel().getGameTime()
        );
        LivingShipsSavedData.get(player.serverLevel()).setDirty();
        src.sendSuccess(() -> Component.literal("[Navio] " + res.message()), false);
        return res.success() ? 1 : 0;
    }

    private static int recruitOnShip(CommandSourceStack src) {
        if (!(src.getEntity() instanceof ServerPlayer player)) return 0;
        ShipboardCommunity com = nearestCom(player);
        if (com == null) return 0;
        boolean ok = CrewMembershipService.requestPermanentRecruitEnrollment(com, player.getUUID(), player.serverLevel().getGameTime());
        LivingShipsSavedData.get(player.serverLevel()).setDirty();
        src.sendSuccess(() -> Component.literal(ok
            ? "[Navio] Integrado permanentemente a tripulacao de " + com.shipName + "!"
            : "[Navio] Conquiste mais confianca antes do alistamento permanente."), false);
        return ok ? 1 : 0;
    }

    private static int claimCaptain(CommandSourceStack src) {
        if (!(src.getEntity() instanceof ServerPlayer player)) return 0;
        ShipboardCommunity com = nearestCom(player);
        if (com == null) return 0;
        var out = CrewLeadershipManager.claimCaptaincy(
            com, player.getUUID(), LivingShipsEngine.currentLedger(), player.serverLevel().getGameTime(), player.hasPermissions(2)
        );
        LivingShipsSavedData.get(player.serverLevel()).setDirty();
        src.sendSuccess(() -> Component.literal("[Navio] " + out.message()), false);
        return out.success() ? 1 : 0;
    }

    private static int setOrder(CommandSourceStack src, boolean delegatedAi, String orderType, BlockPos targetPos) {
        if (!(src.getEntity() instanceof ServerPlayer player)) return 0;
        ShipboardCommunity com = nearestCom(player);
        if (com == null) {
            src.sendFailure(Component.literal("Nenhum navio-comunidade proximo."));
            return 0;
        }
        var out = CrewLeadershipManager.setNavigationControlMode(
            com, player.getUUID(), delegatedAi, orderType, targetPos, null, player.serverLevel(), player.serverLevel().getGameTime()
        );
        LivingShipsSavedData.get(player.serverLevel()).setDirty();
        src.sendSuccess(() -> Component.literal("[Leme] " + out.message()), false);
        return out.success() ? 1 : 0;
    }

    private static int listModules(CommandSourceStack src) {
        if (!(src.getEntity() instanceof ServerPlayer player)) return 0;
        ShipboardCommunity com = nearestCom(player);
        if (com == null) return 0;
        var mods = LivingShipsSavedData.get(player.serverLevel()).modules().getModules(com.shipId);
        for (InstalledModule m : mods) {
            src.sendSuccess(() -> Component.literal("[Modulo] " + m.kind.name() + " (" + m.kind.displayPt + ") | POI=" + m.poi.id), false);
        }
        return 1;
    }

    private static int installModule(CommandSourceStack src, String kindRaw) {
        if (!(src.getEntity() instanceof ServerPlayer player)) return 0;
        ShipboardCommunity com = nearestCom(player);
        if (com == null) return 0;
        ModuleKind kind;
        try {
            kind = ModuleKind.valueOf(kindRaw.toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException e) {
            src.sendFailure(Component.literal("Modulo invalido: " + kindRaw));
            return 0;
        }
        InstalledModule m = LivingShipsSavedData.get(player.serverLevel()).modules().installModule(com.shipId, com.shipTypeId, kind);
        LivingShipsSavedData.get(player.serverLevel()).setDirty();
        src.sendSuccess(() -> Component.literal(m != null
            ? "[Modulo] Instalado " + m.kind.displayPt + " a bordo!"
            : "[Modulo] Limite estrutural do casco atingido."), false);
        return m != null ? 1 : 0;
    }

    private static int openModule(CommandSourceStack src, String kindRaw) {
        if (!(src.getEntity() instanceof ServerPlayer player)) return 0;
        ShipboardCommunity com = nearestCom(player);
        if (com == null) return 0;
        ModuleKind kind;
        try {
            kind = ModuleKind.valueOf(kindRaw.toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException e) {
            src.sendFailure(Component.literal("Modulo invalido: " + kindRaw));
            return 0;
        }
        boolean opened = LivingShipsSavedData.get(player.serverLevel()).modules().openModuleMenu(player, com, kind);
        if (!opened) src.sendFailure(Component.literal("Modulo nao instalado ou navio distante."));
        return opened ? 1 : 0;
    }

    private static int armShip(CommandSourceStack src, String tierRaw) {
        if (!(src.getEntity() instanceof ServerPlayer player)) return 0;
        ShipboardCommunity com = nearestCom(player);
        if (com == null) return 0;
        VesselEquipmentTier tier;
        try {
            tier = VesselEquipmentTier.valueOf(tierRaw.toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException e) {
            src.sendFailure(Component.literal("Variante invalida (use civilian|lightly_armed|armed|warship|flagship)."));
            return 0;
        }
        boolean ok = NavalArtilleryAdapter.equipShipVariant(player.serverLevel(), com, tier, 16);
        LivingShipsSavedData.get(player.serverLevel()).setDirty();
        src.sendSuccess(() -> Component.literal("[Artilharia] Variante=" + com.equipmentTier.name()
            + " | canhoes=" + com.installedCannons + "/" + com.maxCannons + " | ativo=" + ok), false);
        return 1;
    }

    private static int listPortCannons(CommandSourceStack src) {
        ServerLevel level = src.getLevel();
        LivingShipsSavedData data = LivingShipsSavedData.get(level);
        if (src.getEntity() instanceof ServerPlayer player) {
            var set = dev.arandu.tribes.living.SettlementWorldSavedData.get(level)
                .findByPosition(level.dimension().location().toString(), player.blockPosition());
            if (set != null) {
                var list = data.portArtillery().getBatteries(set.settlementId);
                src.sendSuccess(() -> Component.literal("[Porto " + set.settlementId + "] Baterias=" + list.size()
                    + " | portCannonsAtivo=" + OptionalNavalIntegration.capabilities().portCannonsActive()), false);
                for (var b : list) {
                    src.sendSuccess(() -> Component.literal(" - " + b.pos.toShortString() + " func=" + b.functionalBattery
                        + " spawned=" + b.spawnedEntity + " ammo=" + b.ammoRemaining), false);
                }
                return 1;
            }
        }
        src.sendSuccess(() -> Component.literal("[Porto] Aproxime-se de um assentamento pirata costeiro."), false);
        return 1;
    }
}
