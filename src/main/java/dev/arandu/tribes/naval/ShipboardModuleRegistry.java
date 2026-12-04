package dev.arandu.tribes.naval;

import dev.arandu.tribes.naval.ShipboardPoiManager.ShipboardPoiType;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.CraftingMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.AbstractCookingRecipe;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraftforge.common.ForgeHooks;
import net.minecraftforge.network.NetworkHooks;
import org.jetbrains.annotations.Nullable;

import java.util.*;

/**
 * Persistent entity-bound functional shipboard modules (storage chests/barrels, crafting table,
 * vanilla-recipe furnace & smoker, hammocks/beds, repair bench, chart table).
 * Executes real vanilla recipes and real inventories without placing moving blocks each tick.
 */
public final class ShipboardModuleRegistry {
    public enum ModuleKind {
        CHEST_STORAGE("Bau de Navio", 27, ShipboardPoiType.CARGO_HOLD),
        BARREL_STORAGE("Barril de Provisoes", 27, ShipboardPoiType.CARGO_HOLD),
        CRAFTING_TABLE("Bancada de Bordo", 0, ShipboardPoiType.CRAFTING_STATION),
        FURNACE("Fornalha de Bordo", 3, ShipboardPoiType.FURNACE_STATION),
        SMOKER("Defumador de Cozinha", 3, ShipboardPoiType.SMOKER_STATION),
        HAMMOCK("Rede de Descanso", 0, ShipboardPoiType.HAMMOCK_BERTH),
        CAPTAIN_BED("Beliche do Capitao", 0, ShipboardPoiType.CAPTAIN_QUARTERS),
        REPAIR_BENCH("Oficina Naval", 9, ShipboardPoiType.REPAIR_BENCH),
        MAP_TABLE("Mesa Cartografica", 0, ShipboardPoiType.CAPTAIN_QUARTERS);

        public final String displayPt;
        public final int inventorySlots;
        public final ShipboardPoiType defaultPoi;

        ModuleKind(String displayPt, int inventorySlots, ShipboardPoiType defaultPoi) {
            this.displayPt = displayPt;
            this.inventorySlots = inventorySlots;
            this.defaultPoi = defaultPoi;
        }
    }

    public static final class InstalledModule {
        public final UUID moduleId;
        public final UUID shipId;
        public final ModuleKind kind;
        public final ShipboardPoiType poi;
        private @Nullable SimpleContainer container;
        private final @Nullable ListTag serializedItemsFallback = new ListTag();
        public int cookProgress;
        public int cookTimeTotal = 200;
        public int fuelBurnRemaining;
        public int fuelBurnTotal;
        public @Nullable UUID ownerPlayerId;
        public long lastUsedTick;

        public InstalledModule(UUID moduleId, UUID shipId, ModuleKind kind) {
            this.moduleId = Objects.requireNonNull(moduleId);
            this.shipId = Objects.requireNonNull(shipId);
            this.kind = Objects.requireNonNull(kind);
            this.poi = kind.defaultPoi;
        }

        public SimpleContainer container() {
            if (container == null) {
                container = new SimpleContainer(Math.max(1, kind.inventorySlots));
            }
            return container;
        }

        public CompoundTag save() {
            CompoundTag t = new CompoundTag();
            t.putUUID("MId", moduleId);
            t.putUUID("SId", shipId);
            t.putString("Kind", kind.name());
            t.putInt("CookP", cookProgress);
            t.putInt("CookT", cookTimeTotal);
            t.putInt("FuelR", fuelBurnRemaining);
            t.putInt("FuelT", fuelBurnTotal);
            if (ownerPlayerId != null) t.putUUID("Own", ownerPlayerId);
            t.putLong("Tick", lastUsedTick);

            ListTag items = new ListTag();
            if (container != null) {
                for (int i = 0; i < container.getContainerSize(); i++) {
                    ItemStack s = container.getItem(i);
                    if (!s.isEmpty()) {
                        CompoundTag it = new CompoundTag();
                        it.putInt("Slot", i);
                        s.save(it);
                        items.add(it);
                    }
                }
            }
            t.put("Items", items);
            return t;
        }

        public static InstalledModule load(CompoundTag t) {
            InstalledModule m = new InstalledModule(
                t.getUUID("MId"),
                t.getUUID("SId"),
                ModuleKind.valueOf(t.getString("Kind"))
            );
            m.cookProgress = t.getInt("CookP");
            m.cookTimeTotal = Math.max(20, t.getInt("CookT"));
            m.fuelBurnRemaining = t.getInt("FuelR");
            m.fuelBurnTotal = t.getInt("FuelT");
            if (t.hasUUID("Own")) m.ownerPlayerId = t.getUUID("Own");
            m.lastUsedTick = t.getLong("Tick");

            ListTag items = t.getList("Items", Tag.TAG_COMPOUND);
            if (!items.isEmpty()) {
                SimpleContainer c = m.container();
                for (int i = 0; i < items.size(); i++) {
                    CompoundTag it = items.getCompound(i);
                    int slot = it.getInt("Slot");
                    if (slot >= 0 && slot < c.getContainerSize()) {
                        c.setItem(slot, ItemStack.of(it));
                    }
                }
            }
            return m;
        }
    }

    private final Map<UUID, List<InstalledModule>> modulesByShip = new LinkedHashMap<>();

    public static int maxModulesForShip(String shipTypeId) {
        String t = shipTypeId == null ? "" : shipTypeId.toLowerCase(Locale.ROOT);
        if (t.contains("galleon") || t.contains("drakkar")) return 10;
        if (t.contains("frigate") || t.contains("brigantine") || t.contains("longship")) return 7;
        if (t.contains("schooner") || t.contains("snekkja") || t.contains("maya_covered")) return 5;
        if (t.contains("sloop") || t.contains("knarr") || t.contains("hausa_river_merchant")) return 4;
        if (t.contains("medium") || t.contains("large") || t.contains("collective")) return 2;
        return 1;
    }

    public List<InstalledModule> getModules(UUID shipId) {
        List<InstalledModule> list = modulesByShip.get(shipId);
        return list == null ? List.of() : Collections.unmodifiableList(list);
    }

    public @Nullable InstalledModule findModule(UUID shipId, ModuleKind kind) {
        for (InstalledModule m : getModules(shipId)) {
            if (m.kind == kind) return m;
        }
        return null;
    }

    public void ensureDefaultModulesForCommunity(ShipboardCommunity com) {
        if (com == null || com.wrecked || !OptionalNavalIntegration.capabilities().shipboardModulesActive()) {
            return;
        }
        List<InstalledModule> existing = modulesByShip.get(com.shipId);
        if (existing != null && !existing.isEmpty()) {
            return;
        }
        installModule(com.shipId, com.shipTypeId, ModuleKind.BARREL_STORAGE);
        int cap = maxModulesForShip(com.shipTypeId);
        if (cap >= 4) {
            installModule(com.shipId, com.shipTypeId, ModuleKind.CRAFTING_TABLE);
            installModule(com.shipId, com.shipTypeId, ModuleKind.SMOKER);
            installModule(com.shipId, com.shipTypeId, ModuleKind.HAMMOCK);
        }
        if (cap >= 5) {
            installModule(com.shipId, com.shipTypeId, ModuleKind.FURNACE);
        }
        if (cap >= 7) {
            installModule(com.shipId, com.shipTypeId, ModuleKind.REPAIR_BENCH);
            installModule(com.shipId, com.shipTypeId, ModuleKind.MAP_TABLE);
        }
    }

    public @Nullable InstalledModule installModule(UUID shipId, String shipTypeId, ModuleKind kind) {
        if (shipId == null || kind == null) return null;
        List<InstalledModule> list = modulesByShip.computeIfAbsent(shipId, id -> new ArrayList<>());
        for (InstalledModule m : list) {
            if (m.kind == kind) return m;
        }
        if (list.size() >= maxModulesForShip(shipTypeId)) {
            return null;
        }
        InstalledModule created = new InstalledModule(UUID.randomUUID(), shipId, kind);
        list.add(created);
        return created;
    }

    public void tickAll(ServerLevel level, MobileSettlementManager mobileManager, long nowTick) {
        if (!OptionalNavalIntegration.capabilities().shipboardModulesActive()) {
            return;
        }
        for (ShipboardCommunity com : mobileManager.communities()) {
            if (com.wrecked) continue;
            List<InstalledModule> mods = modulesByShip.get(com.shipId);
            if (mods == null) continue;
            for (InstalledModule m : mods) {
                if (m.kind == ModuleKind.FURNACE) {
                    tickSmeltingModule(level, m, RecipeType.SMELTING);
                } else if (m.kind == ModuleKind.SMOKER) {
                    tickSmeltingModule(level, m, RecipeType.SMOKING);
                } else if (m.kind == ModuleKind.REPAIR_BENCH && nowTick % 100L == 0L) {
                    tryAutoCrewRepairFromModule(level, com, m);
                }
            }
        }
    }

    public <T extends AbstractCookingRecipe> void tickSmeltingModule(
        ServerLevel level,
        InstalledModule m,
        RecipeType<T> recipeType
    ) {
        if (m.fuelBurnRemaining > 0) {
            m.fuelBurnRemaining--;
        }
        ItemStack input = m.container().getItem(0);
        ItemStack fuel = m.container().getItem(1);
        ItemStack output = m.container().getItem(2);

        if (input.isEmpty()) {
            m.cookProgress = 0;
            return;
        }
        SimpleContainer single = new SimpleContainer(input);
        Optional<T> opt = level.getRecipeManager().getRecipeFor(recipeType, single, level);
        if (opt.isEmpty()) {
            m.cookProgress = 0;
            return;
        }
        T recipe = opt.get();
        ItemStack result = recipe.assemble(single, level.registryAccess());
        if (result.isEmpty()) {
            m.cookProgress = 0;
            return;
        }
        if (!output.isEmpty() && (!ItemStack.isSameItemSameTags(output, result) || output.getCount() + result.getCount() > output.getMaxStackSize())) {
            return;
        }

        if (m.fuelBurnRemaining <= 0 && !fuel.isEmpty()) {
            int burn = ForgeHooks.getBurnTime(fuel, recipeType);
            if (burn > 0) {
                m.fuelBurnTotal = burn;
                m.fuelBurnRemaining = burn;
                fuel.shrink(1);
                m.container().setItem(1, fuel.isEmpty() ? ItemStack.EMPTY : fuel);
            }
        }

        if (m.fuelBurnRemaining > 0) {
            m.cookTimeTotal = Math.max(20, recipe.getCookingTime());
            m.cookProgress++;
            if (m.cookProgress >= m.cookTimeTotal) {
                input.shrink(1);
                m.container().setItem(0, input.isEmpty() ? ItemStack.EMPTY : input);
                if (output.isEmpty()) {
                    m.container().setItem(2, result.copy());
                } else {
                    output.grow(result.getCount());
                    m.container().setItem(2, output);
                }
                m.cookProgress = 0;
                m.container().setChanged();
            }
        } else if (m.cookProgress > 0) {
            m.cookProgress = Math.max(0, m.cookProgress - 2);
        }
    }

    private void tryAutoCrewRepairFromModule(ServerLevel level, ShipboardCommunity com, InstalledModule m) {
        TribesNavalBridge.VesselSnapshot snap = TribesNavalBridge.queryVessel(level, com.shipId);
        if (snap == null || snap.healthRatio() >= 0.92) {
            return;
        }
        SimpleContainer c = m.container();
        for (int i = 0; i < c.getContainerSize(); i++) {
            ItemStack s = c.getItem(i);
            if (!s.isEmpty() && s.is(net.minecraft.tags.ItemTags.PLANKS)) {
                s.shrink(1);
                c.setItem(i, s.isEmpty() ? ItemStack.EMPTY : s);
                TribesNavalBridge.applyShipRepair(level, com.shipId, 6.0);
                c.setChanged();
                return;
            }
        }
    }

    public boolean openModuleMenu(ServerPlayer player, ShipboardCommunity com, ModuleKind kind) {
        if (player == null || com == null || com.wrecked) return false;
        InstalledModule m = findModule(com.shipId, kind);
        if (m == null) return false;
        ServerLevel level = player.serverLevel();
        Entity shipEntity = level.getEntity(com.shipId);
        if (shipEntity == null || player.distanceToSqr(shipEntity) > 144.0) {
            return false;
        }
        m.lastUsedTick = level.getGameTime();
        if (kind == ModuleKind.CRAFTING_TABLE) {
            ContainerLevelAccess access = new ContainerLevelAccess() {
                @Override
                public <R> Optional<R> evaluate(java.util.function.BiFunction<net.minecraft.world.level.Level, BlockPos, R> func) {
                    return Optional.of(func.apply(shipEntity.level(), shipEntity.blockPosition()));
                }
            };
            NetworkHooks.openScreen(player, new SimpleMenuProvider(
                (syncId, inv, p) -> new CraftingMenu(syncId, inv, access) {
                    @Override
                    public boolean stillValid(Player pl) {
                        return shipEntity.isAlive() && pl.distanceToSqr(shipEntity) <= 144.0;
                    }
                },
                Component.literal(kind.displayPt + " - " + com.shipName)
            ));
            return true;
        }
        if (kind == ModuleKind.CHEST_STORAGE || kind == ModuleKind.BARREL_STORAGE || kind == ModuleKind.REPAIR_BENCH || kind == ModuleKind.FURNACE || kind == ModuleKind.SMOKER) {
            Container c = m.container();
            int rows = Math.max(1, c.getContainerSize() / 9);
            NetworkHooks.openScreen(player, new SimpleMenuProvider(
                (syncId, inv, p) -> new ChestMenu(
                    rows == 1 ? net.minecraft.world.inventory.MenuType.GENERIC_9x1 : net.minecraft.world.inventory.MenuType.GENERIC_9x3,
                    syncId, inv, c, rows
                ) {
                    @Override
                    public boolean stillValid(Player pl) {
                        return shipEntity.isAlive() && pl.distanceToSqr(shipEntity) <= 144.0;
                    }
                },
                Component.literal(kind.displayPt + " - " + com.shipName)
            ));
            return true;
        }
        if (kind == ModuleKind.HAMMOCK || kind == ModuleKind.CAPTAIN_BED) {
            m.ownerPlayerId = player.getUUID();
            player.heal(Math.max(4.0F, player.getMaxHealth() * 0.4F));
            player.sendSystemMessage(Component.literal("Voce descansou no beliche de '" + com.shipName + "' e firmou moradia a bordo."));
            return true;
        }
        return false;
    }

    public CompoundTag save() {
        CompoundTag t = new CompoundTag();
        ListTag list = new ListTag();
        for (List<InstalledModule> mods : modulesByShip.values()) {
            for (InstalledModule m : mods) {
                list.add(m.save());
            }
        }
        t.put("Modules", list);
        return t;
    }

    public void load(CompoundTag t) {
        modulesByShip.clear();
        ListTag list = t.getList("Modules", Tag.TAG_COMPOUND);
        for (int i = 0; i < list.size(); i++) {
            InstalledModule m = InstalledModule.load(list.getCompound(i));
            modulesByShip.computeIfAbsent(m.shipId, id -> new ArrayList<>()).add(m);
        }
    }
}
