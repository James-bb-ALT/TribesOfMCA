package dev.arandu.tribes.politics;

import java.util.*;

/**
 * Deterministic 0.8.2 quote engine for real, unmodified vanilla commodities.
 * Its output is a proposal, not an inventory mutation. Forge must simulate both
 * barrel updates and commit the entire exchange on the server thread.
 */
public final class PhysicalBarter {
    private PhysicalBarter(){}
    public static final int QUANTITY=8;
    public static final List<String> GOODS=List.of("minecraft:wheat","minecraft:cobblestone","minecraft:paper");
    public record Quote(String firstGood,String secondGood,int quantity){
        public Quote {
            if(!GOODS.contains(firstGood)||!GOODS.contains(secondGood)||firstGood.equals(secondGood)||quantity!=QUANTITY)
                throw new IllegalArgumentException("Invalid barter quote");
        }
        public String receipt(){return firstGood+" / "+secondGood+" / "+quantity;}
    }
    public static Quote quote(Map<String,Integer> left,Map<String,Integer> right){
        if(left==null||right==null)return null;
        // Prefer mutual surpluses and determinism. Both sides must export an item
        // that the other side possesses at least 8 fewer units of.
        for(String a:GOODS){
            int la=count(left,a),ra=count(right,a);
            if(la<QUANTITY||la<ra+QUANTITY)continue;
            for(String b:GOODS){
                if(a.equals(b))continue;
                int rb=count(right,b),lb=count(left,b);
                if(rb>=QUANTITY && rb>=lb+QUANTITY)
                    return new Quote(a,b,QUANTITY);
            }
        }
        return null;
    }
    private static int count(Map<String,Integer> inventory,String item){
        int value=inventory.getOrDefault(item,0);
        if(value<0||value>100000)throw new IllegalArgumentException("Invalid inventory quantity");
        return value;
    }
}
