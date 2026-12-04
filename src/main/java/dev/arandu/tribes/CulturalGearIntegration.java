package dev.arandu.tribes;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraftforge.event.LootTableLoadEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.registries.ForgeRegistries;

/**
 * Optional mod-integration hub for cultural guard equipment, Better Combat weapon compatibility,
 * and safe runtime loot injection (Simple Musket, Spartan Weaponry/Shields, RPG Series, Vampirism,
 * Iron's Spells 'n Spellbooks, Relics, Book of Dragons).
 */
public final class CulturalGearIntegration {
    private CulturalGearIntegration() {}

    public static void equipGuardGear(Mob guard, String culture) {
        if (guard == null || culture == null) return;
        String shortCulture = culture.contains(":") ? culture.substring(culture.indexOf(':') + 1) : culture;
        int variant = Math.abs(guard.getUUID().hashCode()) % 100;

        ItemStack mainHand = pickWeapon(shortCulture, variant);
        if (!mainHand.isEmpty()) {
            guard.setItemSlot(EquipmentSlot.MAINHAND, mainHand);
        }

        // Two-handed muskets don't pair with an offhand shield
        ResourceLocation mainId = ForgeRegistries.ITEMS.getKey(mainHand.getItem());
        boolean twoHanded = mainId != null && "simplemusket".equals(mainId.getNamespace());
        if (!twoHanded) {
            ItemStack offHand = pickOffhand(shortCulture, variant);
            if (!offHand.isEmpty()) {
                guard.setItemSlot(EquipmentSlot.OFFHAND, offHand);
            }
        }
    }

    private static ItemStack pickWeapon(String culture, int variant) {
        switch (culture) {
            case "pirates" -> {
                if (ModList.get().isLoaded("simplemusket") && variant < 40) {
                    ItemStack musket = tryItem("simplemusket", variant < 15 ? "musket_bayonet" : "musket");
                    if (!musket.isEmpty()) return musket;
                }
                if (ModList.get().isLoaded("spartanweaponry")) {
                    ItemStack sw = tryItem("spartanweaponry", variant % 2 == 0 ? "iron_dagger" : "iron_sword");
                    if (!sw.isEmpty()) return sw;
                }
                return new ItemStack(Items.IRON_SWORD);
            }
            case "nordic" -> {
                if (ModList.get().isLoaded("berserker_rpg") && variant < 45) {
                    ItemStack axe = tryItem("berserker_rpg", "flint_berserker_axe");
                    if (!axe.isEmpty()) return axe;
                }
                if (ModList.get().isLoaded("spartanweaponry")) {
                    ItemStack sw = tryItem("spartanweaponry", variant % 2 == 0 ? "iron_battleaxe" : "iron_greatsword");
                    if (!sw.isEmpty()) return sw;
                }
                return new ItemStack(Items.IRON_AXE);
            }
            case "guarani", "haudenosaunee" -> {
                if (ModList.get().isLoaded("spartanweaponry") && variant < 50) {
                    ItemStack sw = tryItem("spartanweaponry", "iron_glaive");
                    if (!sw.isEmpty()) return sw;
                }
                return new ItemStack(variant % 2 == 0 ? Items.BOW : Items.IRON_AXE);
            }
            case "maya" -> {
                if (ModList.get().isLoaded("wizards") && variant < 25) {
                    ItemStack staff = tryItem("wizards", "aether_wizard_staff");
                    if (!staff.isEmpty()) return staff;
                }
                if (ModList.get().isLoaded("spartanweaponry")) {
                    ItemStack sw = tryItem("spartanweaponry", "iron_glaive");
                    if (!sw.isEmpty()) return sw;
                }
                return new ItemStack(Items.IRON_SWORD);
            }
            case "hausa" -> {
                if (ModList.get().isLoaded("rogues") && variant < 35) {
                    ItemStack rogue = tryItem("rogues", "iron_glaive");
                    if (!rogue.isEmpty()) return rogue;
                }
                if (ModList.get().isLoaded("spartanweaponry")) {
                    ItemStack sw = tryItem("spartanweaponry", variant % 2 == 0 ? "iron_flanged_mace" : "iron_glaive");
                    if (!sw.isEmpty()) return sw;
                }
                return new ItemStack(Items.IRON_SWORD);
            }
            default -> {
                return new ItemStack(Items.IRON_SWORD);
            }
        }
    }

    private static ItemStack pickOffhand(String culture, int variant) {
        if (ModList.get().isLoaded("vampirism") && variant < 20) {
            ItemStack stake = tryItem("vampirism", "stake");
            if (!stake.isEmpty()) return stake;
        }
        if (ModList.get().isLoaded("spartanshields")) {
            String shieldId = "nordic".equals(culture) ? "wooden_tower_shield" : "wooden_basic_shield";
            ItemStack shield = tryItem("spartanshields", shieldId);
            if (!shield.isEmpty()) return shield;
        }
        if ("nordic".equals(culture) || "hausa".equals(culture) || "pirates".equals(culture)) {
            return new ItemStack(Items.SHIELD);
        }
        return ItemStack.EMPTY;
    }

    private static ItemStack tryItem(String modid, String path) {
        Item item = ForgeRegistries.ITEMS.getValue(new ResourceLocation(modid, path));
        return item != null && item != Items.AIR ? new ItemStack(item) : ItemStack.EMPTY;
    }

    public static final class LootEvents {
        @SubscribeEvent
        public void onLootTableLoad(LootTableLoadEvent event) {
            if (!"tribesofmca".equals(event.getName().getNamespace())) return;
            if (!event.getName().getPath().startsWith("chests/")) return;

            var pool = net.minecraft.world.level.storage.loot.LootPool.lootPool()
                .setRolls(net.minecraft.world.level.storage.loot.providers.number.UniformGenerator.between(0, 1));
            boolean added = false;

            added |= addOptional(pool, "simplemusket", "cartridge", 6, 4);
            added |= addOptional(pool, "relics", "amphibian_boot", 1, 1);
            added |= addOptional(pool, "irons_spellbooks", "arcane_essence", 4, 3);
            added |= addOptional(pool, "bookofdragons", "book_of_dragons", 1, 1);
            added |= addOptional(pool, "bards_rpg", "music_sheet", 1, 1);
            added |= addOptional(pool, "supplementaries", "antique_ink", 2, 2);

            if (added) {
                event.getTable().addPool(pool.build());
            }
        }

        private static boolean addOptional(net.minecraft.world.level.storage.loot.LootPool.Builder pool,
                                           String modid, String itemId, int weight, int maxCount) {
            if (!ModList.get().isLoaded(modid)) return false;
            Item item = ForgeRegistries.ITEMS.getValue(new ResourceLocation(modid, itemId));
            if (item == null || item == Items.AIR) return false;
            pool.add(net.minecraft.world.level.storage.loot.entries.LootItem.lootTableItem(item)
                .setWeight(weight)
                .apply(net.minecraft.world.level.storage.loot.functions.SetItemCountFunction.setCount(
                    net.minecraft.world.level.storage.loot.providers.number.UniformGenerator.between(1, maxCount))));
            return true;
        }
    }
}
