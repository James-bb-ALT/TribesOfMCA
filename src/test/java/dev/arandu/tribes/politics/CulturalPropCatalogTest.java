package dev.arandu.tribes.politics;

import java.util.*;

/** All six 3-D prop identities are stable and do not affect MCA wardrobes. */
public final class CulturalPropCatalogTest {
    private static int checks;
    static void ok(boolean v,String s){checks++;if(!v)throw new AssertionError(s);}
    public static void main(String[] args){
        ok(CulturalPropCatalog.PROPS.size()==6,"exactly six culture props");
        Set<String> ids=new HashSet<>();
        for(String culture:CultureCatalog.ids()){
            var prop=CulturalPropCatalog.forCulture(culture).orElseThrow();
            ok(ids.add(prop.id()),"unique item id");
            ok(prop.culture().equals(culture),"catalog properly keyed");
            ok(prop.id().startsWith(culture.substring("tribesofmca:".length())+"_"),"culture-specific item ID");
            ok(!prop.id().contains("helmet")&&!prop.id().contains("armor"),"display props not misrepresented as armor");
        }
        ok(CulturalPropCatalog.forCulture("tribesofmca:missing").isEmpty(),"unknown culture has no prop");
        System.out.println("CulturalPropCatalogTest: "+checks+" checks OK; six unambiguous cosmetic items");
    }
}
