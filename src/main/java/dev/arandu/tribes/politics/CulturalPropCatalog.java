package dev.arandu.tribes.politics;

import java.util.*;

/** Fictional, non-weapon, visual props: modelled in 3-D when held/framed.
 * These are NOT MCA wearable armor or a replacement for existing outfits. */
public final class CulturalPropCatalog {
    private CulturalPropCatalog(){}
    public record Prop(String culture,String id){
        public Prop {
            CultureCatalog.require(culture);
            if(!id.matches("[a-z_]{3,40}"))throw new IllegalArgumentException("Invalid item ID");
        }
    }
    public static final List<Prop> PROPS=List.of(
        new Prop("tribesofmca:nordic","nordic_hall_clasp"),
        new Prop("tribesofmca:guarani","guarani_garden_pouch"),
        new Prop("tribesofmca:maya","maya_study_tablet"),
        new Prop("tribesofmca:hausa","hausa_market_satchel"),
        new Prop("tribesofmca:haudenosaunee","haudenosaunee_council_token"),
        new Prop("tribesofmca:pirates","pirates_naval_compass")
    );
    static {
        if(PROPS.size()!=6||PROPS.stream().map(Prop::culture).collect(java.util.stream.Collectors.toSet()).size()!=6||
           PROPS.stream().map(Prop::id).distinct().count()!=6)
            throw new IllegalStateException("All six cultures require exactly one display prop");
    }
    public static Optional<Prop> forCulture(String culture){return PROPS.stream().filter(x->x.culture().equals(culture)).findFirst();}
}
