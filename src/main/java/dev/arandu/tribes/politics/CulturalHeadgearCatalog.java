package dev.arandu.tribes.politics;

import java.util.*;

/** Six Forge ArmorItem helmets; distinct from MCA skin/clothing textures. */
public final class CulturalHeadgearCatalog {
    private CulturalHeadgearCatalog(){}
    public record Headgear(String culture,String itemId,String translationKey){
        public Headgear {
            CultureCatalog.require(culture);
            if(!itemId.matches("[a-z_]{3,48}") ||
               !translationKey.equals("item.tribesofmca."+itemId))
                throw new IllegalArgumentException("Invalid wearable asset");
        }
    }
    public static final List<Headgear> ALL=List.of(
        entry("nordic","nordic_hall_helm"),
        entry("guarani","guarani_ceremonial_headband"),
        entry("maya","maya_study_headdress"),
        entry("hausa","hausa_market_turban"),
        entry("haudenosaunee","haudenosaunee_council_band"),
        entry("pirates","pirates_naval_hat")
    );
    private static Headgear entry(String culture,String item){
        return new Headgear("tribesofmca:"+culture,item,"item.tribesofmca."+item);
    }
    static{
        if(ALL.size()!=6||ALL.stream().map(Headgear::culture).distinct().count()!=6||
           ALL.stream().map(Headgear::itemId).distinct().count()!=6)
            throw new IllegalStateException("Missing culture-specific headgear");
    }
    public static Optional<Headgear> forCulture(String culture){
        return ALL.stream().filter(x->x.culture().equals(culture)).findFirst();
    }
    public static boolean canEquip(String culture,boolean adultMca,boolean headEmpty,
                                   boolean alreadyClaimedByOther,boolean authorized){
        return authorized&&adultMca&&headEmpty&&!alreadyClaimedByOther&&forCulture(culture).isPresent();
    }
}
