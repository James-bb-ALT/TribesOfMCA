package dev.arandu.tribes;

import dev.arandu.tribes.politics.CivicDevelopment;
import dev.arandu.tribes.politics.PhysicalProduction;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BarrelBlockEntity;
import net.minecraft.core.registries.BuiltInRegistries;
import java.util.*;

/** Barrel-only, recipe-accurate physical crafting. Does not alter MCA inventories.
 * All slot modifications are simulated and snapshotted before a durable PENDING.
 */
public final class PhysicalProductionAdapter {
    private PhysicalProductionAdapter(){}
    public record Plan(PhysicalProduction.Recipe recipe,ItemStack[] before,ItemStack[] after){}
    public static Plan plan(BarrelBlockEntity barrel,CivicDevelopment.Resource specialty){
        ItemStack[] before=PhysicalBarterAdapter.snapshot(barrel);
        Map<String,Integer> quantities=new HashMap<>();
        for(ItemStack stack:before){
            if(stack.isEmpty()||stack.hasTag()||stack.hasCustomHoverName())continue;
            quantities.merge(BuiltInRegistries.ITEM.getKey(stack.getItem()).toString(),stack.getCount(),Integer::sum);
        }
        var recipe=PhysicalProduction.recipe(specialty,quantities);
        if(recipe==null)return null;
        ItemStack[] after=PhysicalBarterAdapter.snapshot(barrel);
        if(!PhysicalBarterAdapter.remove(after,recipe.input(),recipe.used()) ||
           !PhysicalBarterAdapter.insert(after,recipe.output(),recipe.made()))return null;
        return new Plan(recipe,before,after);
    }
    /** Only call once the PENDING craft was saved successfully. */
    public static void apply(BarrelBlockEntity barrel,Plan plan){
        if(plan==null||!PhysicalBarterAdapter.unchanged(barrel,plan.before()))
            throw new IllegalStateException("Warehouse changed after craft preflight; inspect PENDING");
        try{PhysicalBarterAdapter.write(barrel,plan.after());}
        catch(RuntimeException bad){
            try{PhysicalBarterAdapter.write(barrel,plan.before());}
            catch(RuntimeException rollback){bad.addSuppressed(rollback);}
            throw new IllegalStateException("Craft failed, PENDING must be inspected",bad);
        }
    }
}
