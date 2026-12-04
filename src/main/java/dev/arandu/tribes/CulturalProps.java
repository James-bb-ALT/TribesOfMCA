package dev.arandu.tribes;

import dev.arandu.tribes.politics.CulturalPropCatalog;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import java.util.LinkedHashMap;
import java.util.Map;

/** Cosmetic-only 3-D rendered hand/frame objects with normal Forge registration.
 * Do NOT equip MCA villagers or change armor/appearance locks automatically. */
public final class CulturalProps {
    private CulturalProps(){}
    public static final DeferredRegister<Item> ITEMS=DeferredRegister.create(ForgeRegistries.ITEMS,"tribesofmca");
    public static final Map<String,RegistryObject<Item>> BY_ID;
    static {
        var entries=new LinkedHashMap<String,RegistryObject<Item>>();
        for(var prop:CulturalPropCatalog.PROPS){
            entries.put(prop.id(),ITEMS.register(prop.id(),()->new Item(new Item.Properties().stacksTo(1))));
        }
        BY_ID=Map.copyOf(entries);
    }
}
