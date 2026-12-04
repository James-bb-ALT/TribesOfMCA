package dev.arandu.tribes;

import dev.arandu.tribes.politics.CulturalHeadgearCatalog;
import java.util.*;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterials;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

/** Real HEAD-slot ArmorItem: Minecraft/MCA's existing humanoid armor layer renders
 * its geometry. These six textures are NOT bespoke animated 3-D head models. */
public final class CulturalHeadgear {
    private CulturalHeadgear(){}
    public static final DeferredRegister<Item> ITEMS=DeferredRegister.create(ForgeRegistries.ITEMS,"tribesofmca");
    public static final Map<String,RegistryObject<Item>> BY_ID;
    static {
        Map<String,RegistryObject<Item>> values=new LinkedHashMap<>();
        for(var entry:CulturalHeadgearCatalog.ALL){
            String culture=entry.culture().substring("tribesofmca:".length());
            values.put(entry.itemId(),ITEMS.register(entry.itemId(),()->new CultureHelmet(culture)));
        }
        BY_ID=Collections.unmodifiableMap(values);
    }
    private static final class CultureHelmet extends ArmorItem {
        private final String culture;
        private CultureHelmet(String culture){
            // Vanilla material and geometry; avoids brittle client mixins into MCA.
            super(ArmorMaterials.LEATHER,ArmorItem.Type.HELMET,new Item.Properties().stacksTo(1));
            this.culture=culture;
        }
        @Override public String getArmorTexture(ItemStack item,Entity entity,EquipmentSlot slot,String layer){
            return "tribesofmca:textures/models/armor/"+culture+"_layer_1.png";
        }
    }
}
