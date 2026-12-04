package dev.arandu.culturalships.ai.world;

import com.talhanation.smallships.world.entity.ship.ContainerShip;
import com.talhanation.smallships.world.entity.ship.Ship;
import dev.arandu.culturalships.ai.control.ShipControlAdapter;
import dev.arandu.culturalships.ai.model.CargoManifest;
import dev.arandu.culturalships.ai.strategy.CulturalNavalProfile;
import dev.arandu.culturalships.ai.strategy.NavalSettlementRecord;
import dev.arandu.culturalships.ai.strategy.NavalVesselRecord;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.Container;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.jetbrains.annotations.Nullable;

import java.lang.reflect.Method;
import java.util.*;

/**
 * Transactional maritime & river trade executor against real warehouse Containers (barrels/chests)
 * and ContainerShip slots. Goods never materialize from thin air for trade, and vessel destruction
 * results in authentic economic losses.
 */
public final class NavalEconomyAdapter {
    private static volatile boolean tribesChecked;
    private static volatile Method reportMethod;

    private NavalEconomyAdapter() {
    }

    public static @Nullable Container findWarehouseContainer(ServerLevel level, @Nullable NavalSettlementRecord settlement) {
        if (level == null || settlement == null || settlement.warehouseBarrelPos() == null) {
            return null;
        }
        BlockPos pos = settlement.warehouseBarrelPos();
        if (!level.isLoaded(pos)) {
            return null;
        }
        BlockEntity be = level.getBlockEntity(pos);
        return be instanceof Container c ? c : null;
    }

    /**
     * Reserve & physically withdraw genuine surplus items from origin warehouse into the ship.
     * Returns true only when real surplus items were loaded and recorded on CargoManifest.
     */
    public static boolean loadOutwardTradeCargo(
        ServerLevel level,
        NavalVesselRecord vesselRec,
        @Nullable Ship loadedShip,
        NavalSettlementRecord origin,
        NavalSettlementRecord target,
        CulturalNavalProfile profile
    ) {
        if (vesselRec.cargoManifest().isCommitted() && !vesselRec.cargoManifest().entries().isEmpty()) {
            return true;
        }
        Container originBox = findWarehouseContainer(level, origin);
        Container targetBox = findWarehouseContainer(level, target);
        if (originBox == null) {
            return false;
        }

        // Compare real stock levels to pick genuine surplus -> deficit items
        Map<String, Integer> originCounts = snapshotContainer(originBox);
        Map<String, Integer> targetCounts = targetBox != null ? snapshotContainer(targetBox) : Map.of();

        CargoManifest manifest = vesselRec.cargoManifest();
        manifest.clear();
        manifest.setSourceWarehouseKey(origin.settlementId());
        manifest.setTargetSettlementId(target != null ? target.settlementId() : "");

        int loadedStacks = 0;
        for (String itemId : profile.preferredTradeGoods()) {
            if (loadedStacks >= 3) {
                break;
            }
            int have = originCounts.getOrDefault(itemId, 0);
            int targetHas = targetCounts.getOrDefault(itemId, 0);
            if (have >= 8 && (targetBox == null || have >= targetHas + 4)) {
                int toTake = Math.min(32, Math.max(8, have / 2));
                Item item = BuiltInRegistries.ITEM.get(new ResourceLocation(itemId));
                if (item != null && item != Items.AIR) {
                    int withdrawn = withdrawFromContainer(originBox, item, toTake);
                    if (withdrawn > 0) {
                        if (loadedShip != null) {
                            ShipControlAdapter.addCargoToShip(loadedShip, new ItemStack(item, withdrawn));
                        }
                        manifest.addEntry(itemId, withdrawn, origin.settlementId());
                        loadedStacks++;
                    }
                }
            }
        }

        // Also accept any general vanilla stack surplus >= 8 if cultural preferred goods are empty
        if (loadedStacks == 0) {
            for (var entry : originCounts.entrySet()) {
                if (entry.getValue() >= 8) {
                    Item item = BuiltInRegistries.ITEM.get(new ResourceLocation(entry.getKey()));
                    if (item != null && item != Items.AIR) {
                        int withdrawn = withdrawFromContainer(originBox, item, Math.min(24, entry.getValue() / 2));
                        if (withdrawn > 0) {
                            if (loadedShip != null) {
                                ShipControlAdapter.addCargoToShip(loadedShip, new ItemStack(item, withdrawn));
                            }
                            manifest.addEntry(entry.getKey(), withdrawn, origin.settlementId());
                            loadedStacks++;
                            break;
                        }
                    }
                }
            }
        }

        if (loadedStacks > 0) {
            manifest.markCommitted();
            return true;
        }
        return false;
    }

    /**
     * Settle delivered trade cargo or fishing catch into destination warehouse idempotently.
     */
    public static int deliverCargoToSettlement(
        ServerLevel level,
        NavalVesselRecord vesselRec,
        @Nullable Ship loadedShip,
        NavalSettlementRecord recipient,
        boolean exchangeReturnGoods
    ) {
        Container box = findWarehouseContainer(level, recipient);
        if (box == null) {
            return 0;
        }
        CargoManifest manifest = vesselRec.cargoManifest();
        if (!manifest.tryMarkSettled()) {
            return 0; // Idempotent guard: already settled
        }

        int totalDelivered = 0;
        if (loadedShip instanceof ContainerShip shipInv) {
            for (int i = 0; i < shipInv.getContainerSize(); i++) {
                ItemStack stack = shipInv.getItem(i);
                if (stack.isEmpty() || isAmmoReserve(stack)) {
                    continue;
                }
                int moved = depositIntoContainer(box, stack.copy());
                if (moved > 0) {
                    stack.shrink(moved);
                    shipInv.setItem(i, stack.isEmpty() ? ItemStack.EMPTY : stack);
                    totalDelivered += moved;
                }
            }
            shipInv.setChanged();
        } else {
            // Level 2 abstract settlement delivery using manifest entries directly
            for (CargoManifest.Entry e : manifest.entries()) {
                Item item = BuiltInRegistries.ITEM.get(new ResourceLocation(e.itemId()));
                if (item != null && item != Items.AIR) {
                    totalDelivered += depositIntoContainer(box, new ItemStack(item, e.count()));
                }
            }
        }

        // Optional barter payment / return cargo when foreign buyer holds surplus
        if (exchangeReturnGoods && totalDelivered > 0) {
            Map<String, Integer> sellerGoods = snapshotContainer(box);
            for (var e : sellerGoods.entrySet()) {
                if (e.getValue() >= 12) {
                    Item retItem = BuiltInRegistries.ITEM.get(new ResourceLocation(e.getKey()));
                    if (retItem != null && retItem != Items.AIR) {
                        int retQty = Math.min(16, e.getValue() / 3);
                        int took = withdrawFromContainer(box, retItem, retQty);
                        if (took > 0) {
                            manifest.clear();
                            if (loadedShip != null) {
                                ShipControlAdapter.addCargoToShip(loadedShip, new ItemStack(retItem, took));
                            }
                            manifest.addEntry(e.getKey(), took, recipient.settlementId());
                            manifest.markCommitted();
                            break;
                        }
                    }
                }
            }
        } else {
            manifest.clear();
        }

        if (totalDelivered > 0) {
            var profMgr = NavalSimulationManager.data(level).professions();
            String receiptKey = (vesselRec.currentMissionId() != null ? vesselRec.currentMissionId().toString() : vesselRec.shipId().toString())
                + ":trade:" + recipient.settlementId();
            long nowTick = level.getGameTime();
            for (var entry : vesselRec.crewIds().entrySet()) {
                if (entry.getValue() != null && entry.getValue().countsAsWorkingCrew()) {
                    var cp = profMgr.getProfile(entry.getKey());
                    if (cp != null) {
                        dev.arandu.culturalships.ai.professions.NavalExperienceTracker.awardAction(
                            cp,
                            dev.arandu.culturalships.ai.professions.NavalExperienceTracker.ActionOutcome.TRADE_COMPLETED,
                            vesselRec,
                            recipient.maxWaterwayClass(),
                            receiptKey + ":" + cp.npcId(),
                            totalDelivered,
                            nowTick
                        );
                    }
                }
            }
        }

        if (totalDelivered > 0 && recipient.communityUuid() != null) {
            reportToTribes(recipient.communityUuid(), recipient.civilizationId(), "NAVAL_CARGO_DELIVERED",
                "vessel=" + vesselRec.shipTypeId() + " units=" + totalDelivered, null, level.getGameTime(), 0);
        }
        return totalDelivered;
    }

    /**
     * Deposit fishing catch from ship inventory into home village warehouse without requiring manifest commit.
     */
    public static int unloadCatchOrSalvage(ServerLevel level, NavalVesselRecord vesselRec, @Nullable Ship loadedShip, NavalSettlementRecord home) {
        Container box = findWarehouseContainer(level, home);
        if (box == null) {
            return 0;
        }
        int total = 0;
        if (loadedShip instanceof ContainerShip shipInv) {
            for (int i = 0; i < shipInv.getContainerSize(); i++) {
                ItemStack s = shipInv.getItem(i);
                if (s.isEmpty() || isAmmoReserve(s)) {
                    continue;
                }
                int moved = depositIntoContainer(box, s.copy());
                if (moved > 0) {
                    s.shrink(moved);
                    shipInv.setItem(i, s.isEmpty() ? ItemStack.EMPTY : s);
                    total += moved;
                }
            }
            shipInv.setChanged();
        }
        if (total == 0 && !vesselRec.cargoManifest().entries().isEmpty()) {
            for (CargoManifest.Entry e : vesselRec.cargoManifest().entries()) {
                Item item = BuiltInRegistries.ITEM.get(new ResourceLocation(e.itemId()));
                if (item != null && item != Items.AIR && e.count() > 0) {
                    total += depositIntoContainer(box, new ItemStack(item, e.count()));
                }
            }
        }
        vesselRec.cargoManifest().clear();
        if (total > 0 && home.communityUuid() != null) {
            reportToTribes(home.communityUuid(), home.civilizationId(), "NAVAL_HARVEST_RETURNED",
                "vessel=" + vesselRec.shipTypeId() + " fish_units=" + total, null, level.getGameTime(), 0);
        }
        return total;
    }

    public static void recordVesselLoss(ServerLevel level, @Nullable NavalSettlementRecord home, NavalVesselRecord lost, @Nullable UUID aggressorCommunity) {
        if (home == null) {
            return;
        }
        home.recordEconomicLoss();
        home.triggerAlert(level.getGameTime());
        if (home.communityUuid() != null) {
            int lostCargo = lost.cargoManifest().totalUnits();
            reportToTribes(
                home.communityUuid(),
                home.civilizationId(),
                "NAVAL_VESSEL_LOST",
                "vessel=" + lost.shipTypeId() + " lost_cargo=" + lostCargo,
                aggressorCommunity,
                level.getGameTime(),
                Math.min(100, 35 + lostCargo)
            );
        }
    }

    private static boolean isAmmoReserve(ItemStack stack) {
        ResourceLocation id = BuiltInRegistries.ITEM.getKey(stack.getItem());
        return id != null && "smallships".equals(id.getNamespace())
            && (id.getPath().contains("cannon") || id.getPath().contains("powder"));
    }

    public static Map<String, Integer> snapshotContainer(Container c) {
        Map<String, Integer> map = new LinkedHashMap<>();
        for (int i = 0; i < c.getContainerSize(); i++) {
            ItemStack s = c.getItem(i);
            if (!s.isEmpty()) {
                ResourceLocation rl = BuiltInRegistries.ITEM.getKey(s.getItem());
                if (rl != null) {
                    map.merge(rl.toString(), s.getCount(), Integer::sum);
                }
            }
        }
        return map;
    }

    public static int withdrawFromContainer(Container c, Item item, int amount) {
        int remaining = amount;
        for (int i = 0; i < c.getContainerSize() && remaining > 0; i++) {
            ItemStack s = c.getItem(i);
            if (!s.isEmpty() && s.is(item)) {
                int take = Math.min(remaining, s.getCount());
                s.shrink(take);
                c.setItem(i, s.isEmpty() ? ItemStack.EMPTY : s);
                remaining -= take;
            }
        }
        if (remaining != amount) {
            c.setChanged();
        }
        return amount - remaining;
    }

    public static int depositIntoContainer(Container c, ItemStack stack) {
        if (stack.isEmpty()) {
            return 0;
        }
        int remaining = stack.getCount();
        for (int i = 0; i < c.getContainerSize() && remaining > 0; i++) {
            ItemStack s = c.getItem(i);
            if (!s.isEmpty() && ItemStack.isSameItemSameTags(s, stack)) {
                int space = Math.min(s.getMaxStackSize(), c.getMaxStackSize()) - s.getCount();
                if (space > 0) {
                    int add = Math.min(remaining, space);
                    s.grow(add);
                    c.setItem(i, s);
                    remaining -= add;
                }
            }
        }
        for (int i = 0; i < c.getContainerSize() && remaining > 0; i++) {
            if (c.getItem(i).isEmpty()) {
                int add = Math.min(remaining, Math.min(stack.getMaxStackSize(), c.getMaxStackSize()));
                ItemStack put = stack.copy();
                put.setCount(add);
                c.setItem(i, put);
                remaining -= add;
            }
        }
        if (remaining != stack.getCount()) {
            c.setChanged();
        }
        return stack.getCount() - remaining;
    }

    public static void reportToTribes(UUID settlementUuid, String culture, String eventType, String detail, @Nullable UUID targetUuid, long tick, int severity) {
        if (settlementUuid == null) {
            return;
        }
        try {
            if (!tribesChecked) {
                tribesChecked = true;
                Class<?> bridge = Class.forName("dev.arandu.tribes.naval.TribesNavalBridge");
                reportMethod = bridge.getMethod("reportMaritimeIncident",
                    UUID.class, String.class, String.class, String.class, UUID.class, long.class, int.class);
            }
            if (reportMethod != null) {
                reportMethod.invoke(null, settlementUuid, culture, eventType, detail, targetUuid, tick, severity);
            }
        } catch (ReflectiveOperationException | LinkageError ignored) {
            // Running standalone without TribesOfMCA
        }
    }
}
