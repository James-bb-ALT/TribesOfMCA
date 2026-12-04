package dev.arandu.tribes.politics;

import java.util.*;

/** Validates catalog parity; asset existence is checked separately by Verificar-Recursos.py. */
public final class WardrobeRegressionTest {
    private static int checks;
    private static void yes(boolean condition,String message){checks++;if(!condition)throw new AssertionError(message);}
    private static void reject(Runnable r){boolean failed=false;try{r.run();}catch(IllegalArgumentException expected){failed=true;}yes(failed,"invalid wardrobe selection accepted");}
    public static void main(String[] args){
        Set<String> names=new LinkedHashSet<>();
        for(String culture:CultureCatalog.ids()){
            if(culture.equals("tribesofmca:pirates"))continue;
            for(var variant:WardrobeCatalog.Variant.values()){
                String path=WardrobeCatalog.culturalOutfit(culture,variant);
                yes(path.endsWith("/"+variant.name().toLowerCase()+".png"),"bad variant");
                yes(names.add(path),"duplicate culture outfit");
                yes(path.startsWith("tribesofmca:skins/clothing/normal/neutral/"),"wrong namespace");
            }
        }
        yes(names.size()==10,"expected five land cultures x two outfits");
        yes(WardrobeCatalog.allLandOutfits().size()==250,"complete land catalog");
        for(String culture:CultureCatalog.ids()) {
            Set<String> variants=new HashSet<>();
            for(int i=0;i<50;i++)variants.add(culture.endsWith(":pirates")
                ? WardrobeCatalog.pirateCivilian(WardrobeCatalog.Gender.MALE,i)
                : WardrobeCatalog.culturalOutfit(culture,i));
            yes(variants.size()==50,"50 unique civilian outfits per culture");
            yes(!variants.contains(WardrobeCatalog.leaderOutfit(culture,WardrobeCatalog.Gender.MALE)),"leader outfit excluded from civilians");
        }
        for(var gender:WardrobeCatalog.Gender.values())for(var role:CommunityLedger.Role.values()){
            var name=WardrobeCatalog.pirateOutfit(gender,role);
            yes(name.contains("/"+gender.name().toLowerCase()+"/pirates/"),"pirate outfit wrong gender");
            yes(names.add(name),"duplicate pirate role outfit");
        }
        yes(names.size()==20,"10 land and 10 pirate role presets");
        reject(()->WardrobeCatalog.culturalOutfit("tribesofmca:pirates",WardrobeCatalog.Variant.A));
        reject(()->WardrobeCatalog.culturalOutfit("minecraft:unknown",WardrobeCatalog.Variant.A));
        System.out.println("WardrobeRegressionTest: "+checks+" checks passed");
    }
}
