package dev.arandu.tribes.politics;

import java.util.*;

/** Vanilla-recipe-bound warehouse processing, without minting virtual stocks.
 * Produces no items without real ingredients or an available barrel slot.
 * Forge inventory mutations must be simulated and reserved before commit.
 */
public final class PhysicalProduction {
    private PhysicalProduction(){}
    public record Recipe(CivicDevelopment.Resource work,String input,int used,String output,int made){
        public Recipe {
            Objects.requireNonNull(work);
            if(!input.matches("minecraft:[a-z_]+") || !output.matches("minecraft:[a-z_]+") ||
                    used<1 || used>64 || made<1 || made>64)
                throw new IllegalArgumentException("Invalid supported physical recipe");
        }
        public String receipt(){return input+" / "+used+" => "+output+" / "+made;}
    }
    public static final List<Recipe> RECIPES=List.of(
        new Recipe(CivicDevelopment.Resource.FOOD,"minecraft:wheat",3,"minecraft:bread",1),
        new Recipe(CivicDevelopment.Resource.MATERIALS,"minecraft:oak_log",1,"minecraft:oak_planks",4),
        new Recipe(CivicDevelopment.Resource.KNOWLEDGE,"minecraft:sugar_cane",3,"minecraft:paper",3)
    );
    public static Recipe recipe(CivicDevelopment.Resource resource,Map<String,Integer> available){
        if(resource==null || available==null)return null;
        for(Recipe recipe:RECIPES)if(recipe.work()==resource){
            int count=available.getOrDefault(recipe.input(),0);
            if(count<0 || count>100000)throw new IllegalArgumentException("Invalid physical stock");
            if(count>=recipe.used())return recipe;
        }
        return null;
    }
    /** At most one item recipe per community every five minutes of loaded game time. */
    public static final long COOLDOWN=6000;
}
