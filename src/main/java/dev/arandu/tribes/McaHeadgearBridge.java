package dev.arandu.tribes;

import dev.arandu.tribes.politics.CulturalHeadgearCatalog;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.ForgeRegistries;

/** Server-only, explicit owner-controlled MCA headgear placement. Doesn't touch
 * existing HEAD items or clothing locks. Other mods retain full ownership. */
final class McaHeadgearBridge {
    private McaHeadgearBridge(){}
    private static final String OWNED="tribes_headgear_owned";
    static boolean equip(Mob npc,String culture){
        if(npc==null||!McaCultureBridge.isAdultMca(npc)||!npc.getItemBySlot(EquipmentSlot.HEAD).isEmpty()||
           npc.getTags().contains(OWNED))return false;
        var mapping=CulturalHeadgearCatalog.forCulture(culture);
        if(mapping.isEmpty())return false;
        var registered=CulturalHeadgear.BY_ID.get(mapping.get().itemId());
        if(registered==null||!registered.isPresent())return false;
        ItemStack item=new ItemStack(registered.get());
        npc.setItemSlot(EquipmentSlot.HEAD,item);
        if(!ItemStack.isSameItemSameTags(npc.getItemBySlot(EquipmentSlot.HEAD),item))return false;
        npc.setDropChance(EquipmentSlot.HEAD,0.0f);
        npc.addTag(OWNED);
        return true;
    }
    static boolean unequip(Mob npc){
        if(npc==null||!McaCultureBridge.isAdultMca(npc)||!npc.getTags().contains(OWNED))return false;
        var stack=npc.getItemBySlot(EquipmentSlot.HEAD);
        var id=ForgeRegistries.ITEMS.getKey(stack.getItem());
        if(id==null||!id.getNamespace().equals("tribesofmca")||
            CulturalHeadgearCatalog.ALL.stream().noneMatch(h->h.itemId().equals(id.getPath())))return false;
        npc.setItemSlot(EquipmentSlot.HEAD,ItemStack.EMPTY);
        npc.removeTag(OWNED);
        return true;
    }
}
