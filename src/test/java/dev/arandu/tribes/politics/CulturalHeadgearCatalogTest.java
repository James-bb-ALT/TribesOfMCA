package dev.arandu.tribes.politics;

import java.util.*;
public final class CulturalHeadgearCatalogTest {
    static int n;
    static void ok(boolean v,String message){n++;if(!v)throw new AssertionError(message);}
    public static void main(String[] args){
        ok(CulturalHeadgearCatalog.ALL.size()==6,"six independent head slots");
        for(var culture:CultureCatalog.ids()){
            var gear=CulturalHeadgearCatalog.forCulture(culture).orElseThrow();
            ok(gear.itemId().endsWith("_hat")||gear.itemId().endsWith("_band")||gear.itemId().endsWith("_helm")||
                gear.itemId().endsWith("_headdress")||gear.itemId().endsWith("_headband")||gear.itemId().endsWith("_turban"),"unique wearable ID");
            ok(gear.translationKey().equals("item.tribesofmca."+gear.itemId()),"translation");
            ok(CulturalHeadgearCatalog.canEquip(culture,true,true,false,true),"authorized adult, empty slot");
            ok(!CulturalHeadgearCatalog.canEquip(culture,false,true,false,true),"children blocked");
            ok(!CulturalHeadgearCatalog.canEquip(culture,true,false,false,true),"existing armor untouched");
            ok(!CulturalHeadgearCatalog.canEquip(culture,true,true,true,true),"foreign ownership untouched");
            ok(!CulturalHeadgearCatalog.canEquip(culture,true,true,false,false),"no passive equip");
        }
        ok(CulturalHeadgearCatalog.forCulture("unknown").isEmpty(),"reject unsupported culture");
        System.out.println("CulturalHeadgearCatalogTest: "+n+" checks OK");
    }
}
