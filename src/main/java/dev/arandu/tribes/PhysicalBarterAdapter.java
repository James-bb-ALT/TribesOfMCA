package dev.arandu.tribes;

import dev.arandu.tribes.politics.PhysicalBarter;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.Container;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BarrelBlockEntity;
import java.util.*;

/**
 * Operator-authorized, single-server-thread, barrel-only real-item exchange.
 * Two copied inventories are simulated in full BEFORE ANY actual slot writes.
 * Neither player inventories nor MCA inventories are modified. Vanilla-only,
 * untagged commodities are allowed; no item or currency is minted.
 */
public final class PhysicalBarterAdapter {
    private PhysicalBarterAdapter(){}

    public record Plan(PhysicalBarter.Quote quote,ItemStack[] leftBefore,ItemStack[] rightBefore,
                       ItemStack[] leftAfter,ItemStack[] rightAfter){}

    static ItemStack[] snapshot(Container barrel){
        ItemStack[] slots=new ItemStack[barrel.getContainerSize()];
        for(int i=0;i<slots.length;i++)slots[i]=barrel.getItem(i).copy();
        return slots;
    }
    static boolean matches(ItemStack stack,String id){
        return !stack.isEmpty() && !stack.hasTag() && !stack.hasCustomHoverName() &&
            BuiltInRegistries.ITEM.getKey(stack.getItem()).toString().equals(id);
    }
    private static Map<String,Integer> stock(ItemStack[] slots){
        Map<String,Integer> result=new HashMap<>();
        for(ItemStack item:slots){
            if(item.isEmpty()||item.hasTag()||item.hasCustomHoverName())continue;
            String id=BuiltInRegistries.ITEM.getKey(item.getItem()).toString();
            if(PhysicalBarter.GOODS.contains(id))result.merge(id,item.getCount(),Integer::sum);
        }
        return result;
    }
    static boolean remove(ItemStack[] slots,String id,int amount){
        for(int i=0;i<slots.length&&amount>0;i++){
            if(!matches(slots[i],id))continue;
            int moved=Math.min(amount,slots[i].getCount());
            slots[i].shrink(moved);
            if(slots[i].isEmpty())slots[i]=ItemStack.EMPTY;
            amount-=moved;
        }
        return amount==0;
    }
    static boolean insert(ItemStack[] slots,String id,int amount){
        var item=BuiltInRegistries.ITEM.get(new ResourceLocation(id));
        // Existing stacks first, then truly empty slots. Do not modify other goods.
        for(int i=0;i<slots.length&&amount>0;i++)if(matches(slots[i],id)){
            int moved=Math.min(amount,slots[i].getMaxStackSize()-slots[i].getCount());
            if(moved>0){slots[i].grow(moved);amount-=moved;}
        }
        for(int i=0;i<slots.length&&amount>0;i++)if(slots[i].isEmpty()){
            int moved=Math.min(amount,item.getMaxStackSize());
            slots[i]=new ItemStack(item,moved);amount-=moved;
        }
        return amount==0;
    }
    public static Plan plan(BarrelBlockEntity left,BarrelBlockEntity right){
        if(left==right)throw new IllegalArgumentException("Cannot barter within one barrel");
        ItemStack[] lb=snapshot(left),rb=snapshot(right);
        var quote=PhysicalBarter.quote(stock(lb),stock(rb));
        if(quote==null)return null;
        ItemStack[] la=snapshot(left),ra=snapshot(right);
        int q=quote.quantity();
        if(!remove(la,quote.firstGood(),q)||!remove(ra,quote.secondGood(),q)||
           !insert(la,quote.secondGood(),q)||!insert(ra,quote.firstGood(),q))return null;
        return new Plan(quote,lb,rb,la,ra);
    }
    static boolean unchanged(Container box,ItemStack[] expected){
        if(box.getContainerSize()!=expected.length)return false;
        for(int i=0;i<expected.length;i++)if(!ItemStack.matches(box.getItem(i),expected[i]))return false;
        return true;
    }
    static void write(Container box,ItemStack[] values){
        for(int i=0;i<values.length;i++)box.setItem(i,values[i].copy());
        box.setChanged();
    }
    /** Caller has already durably saved the PENDING transaction. */
    public static void apply(BarrelBlockEntity left,BarrelBlockEntity right,Plan plan){
        if(plan==null||!unchanged(left,plan.leftBefore())||!unchanged(right,plan.rightBefore()))
            throw new IllegalStateException("Barrel inventory changed after preflight; pending needs admin inspection");
        try{write(left,plan.leftAfter());write(right,plan.rightAfter());}
        catch(RuntimeException issue){
            try{write(left,plan.leftBefore());write(right,plan.rightBefore());}
            catch(RuntimeException rollbackFailure){issue.addSuppressed(rollbackFailure);}
            throw new IllegalStateException("Physical trade failed; inspect PENDING",issue);
        }
    }
}
