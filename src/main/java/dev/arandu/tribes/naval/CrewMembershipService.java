package dev.arandu.tribes.naval;

import dev.arandu.tribes.naval.ShipReputationAdapter.ReputationEvent;
import dev.arandu.tribes.naval.ShipboardCommunity.PlayerStanding;
import dev.arandu.tribes.naval.ShipboardCommunity.ShipboardRequest;
import dev.arandu.tribes.naval.ShipboardCommunity.StandingRank;
import dev.arandu.tribes.politics.CommunityLedger;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

/**
 * Manages shipboard crew recruitment, request creation & real inventory fulfillment,
 * earned rank promotions, and permanent on-board residence eligibility.
 */
public final class CrewMembershipService {
    public record FulfillmentResult(boolean success, String message, int delivered, StandingRank newRank) {}

    private CrewMembershipService() {}

    public static ShipboardRequest ensureSupplyRequest(
        ShipboardCommunity com,
        String itemId,
        int neededQuantity,
        String reason,
        long nowTick
    ) {
        for (ShipboardRequest r : com.requests) {
            if (!r.completed && itemId.equals(r.itemId)) {
                return r;
            }
        }
        ShipboardRequest created = new ShipboardRequest(UUID.randomUUID(), itemId, neededQuantity, reason, nowTick);
        com.requests.add(created);
        return created;
    }

    /**
     * Fulfills an active shipboard supply request from the player's real inventory, placing items into the ship
     * cargo hold (when ContainerShip is available) and crediting genuine reputation/service progression.
     */
    public static FulfillmentResult fulfillRequestFromPlayer(
        ShipboardCommunity com,
        ServerPlayer player,
        @Nullable UUID requestId,
        @Nullable CommunityLedger ledger,
        long nowTick
    ) {
        ShipboardRequest target = null;
        for (ShipboardRequest r : com.requests) {
            if (r.completed) continue;
            if (requestId == null || requestId.equals(r.requestId)) {
                target = r;
                break;
            }
        }
        if (target == null) {
            PlayerStanding st = com.getOrCreateStanding(player.getUUID(), nowTick);
            return new FulfillmentResult(false, "Nao ha pedido de suprimentos pendente neste navio.", 0, st.rank);
        }

        Item neededItem = BuiltInRegistries.ITEM.get(new ResourceLocation(target.itemId));
        if (neededItem == Items.AIR) {
            PlayerStanding st = com.getOrCreateStanding(player.getUUID(), nowTick);
            return new FulfillmentResult(false, "Item do pedido invalido: " + target.itemId, 0, st.rank);
        }

        int need = target.remaining();
        Inventory inv = player.getInventory();
        int moved = 0;
        for (int i = 0; i < inv.getContainerSize() && moved < need; i++) {
            ItemStack s = inv.getItem(i);
            if (!s.isEmpty() && s.is(neededItem)) {
                int take = Math.min(need - moved, s.getCount());
                s.shrink(take);
                if (s.isEmpty()) inv.setItem(i, ItemStack.EMPTY);
                moved += take;
            }
        }
        if (moved <= 0) {
            PlayerStanding st = com.getOrCreateStanding(player.getUUID(), nowTick);
            return new FulfillmentResult(false, "Voce precisa carregar '" + target.itemId + "' (" + need + "x) para atender ao pedido.", 0, st.rank);
        }

        // Transfer actually withdrawn items into the real Small Ships cargo container if active
        if (!com.wrecked && OptionalNavalIntegration.isNavalSimulationActive()) {
            TribesNavalBridge.transferShipCargo(player.serverLevel(), com.shipId, target.itemId, moved);
        }
        target.deliveredQuantity += moved;
        if (target.remaining() == 0) {
            target.completed = true;
            com.addHistory("Pedido cumprido por " + player.getName().getString() + ": " + target.itemId + " x" + target.neededQuantity);
        }

        StandingRank newRank = ShipReputationAdapter.applyReputationEvent(
            com, player.getUUID(), ReputationEvent.FULFILLED_SUPPLY_REQUEST, ledger, nowTick
        );
        return new FulfillmentResult(
            true,
            "Entregou " + moved + "x " + target.itemId + ". Nova patente a bordo: " + newRank.name(),
            moved,
            newRank
        );
    }

    public static FulfillmentResult applyRepairFromPlayer(
        ShipboardCommunity com,
        ServerPlayer player,
        int planksToUse,
        @Nullable CommunityLedger ledger,
        long nowTick
    ) {
        if (com.wrecked) {
            PlayerStanding st = com.getOrCreateStanding(player.getUUID(), nowTick);
            return new FulfillmentResult(false, "Esta embarcacao ja naufragou.", 0, st.rank);
        }
        int used = 0;
        Inventory inv = player.getInventory();
        for (int i = 0; i < inv.getContainerSize() && used < planksToUse; i++) {
            ItemStack s = inv.getItem(i);
            if (!s.isEmpty() && s.is(net.minecraft.tags.ItemTags.PLANKS)) {
                int take = Math.min(planksToUse - used, s.getCount());
                s.shrink(take);
                if (s.isEmpty()) inv.setItem(i, ItemStack.EMPTY);
                used += take;
            }
        }
        if (used <= 0) {
            PlayerStanding st = com.getOrCreateStanding(player.getUUID(), nowTick);
            return new FulfillmentResult(false, "Leve tabuas de madeira no inventario para reparar o casco.", 0, st.rank);
        }

        ServerLevel level = player.serverLevel();
        TribesNavalBridge.applyShipRepair(level, com.shipId, used * 6.0);
        StandingRank newRank = ShipReputationAdapter.applyReputationEvent(
            com, player.getUUID(), ReputationEvent.REPAIRED_HULL, ledger, nowTick
        );
        com.addHistory(player.getName().getString() + " reparou o casco com " + used + " tabuas.");
        return new FulfillmentResult(true, "Casco reparado (" + used + " tabuas). Patente: " + newRank.name(), used, newRank);
    }

    public static boolean requestPermanentRecruitEnrollment(
        ShipboardCommunity com,
        UUID playerId,
        long nowTick
    ) {
        PlayerStanding ps = com.getOrCreateStanding(playerId, nowTick);
        if (ps.rank == StandingRank.HOSTILE || ps.rank == StandingRank.EXPELLED) {
            return false;
        }
        if (ps.rank.minScore < StandingRank.TRUSTED_ASSOCIATE.minScore && ps.score < StandingRank.RECRUIT_SAILOR.minScore) {
            return false;
        }
        if (!ps.rank.memberOfCrew && ps.score >= StandingRank.RECRUIT_SAILOR.minScore) {
            ps.rank = StandingRank.RECRUIT_SAILOR;
        }
        if (ps.rank.memberOfCrew) {
            ps.permanentResidentOnboard = true;
            com.addHistory("Novo tripulante permanente integrado: " + playerId.toString().substring(0, 8));
            return true;
        }
        return false;
    }
}
