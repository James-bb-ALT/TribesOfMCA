package dev.arandu.tribes.politics;

import java.util.*;

/** 0.6.0: Same gameplay guarantees for all 6 cultures. No cultural stereotypes or
 * invented historical authority: roles below are gameplay labels, not historic claims.
 * Only Townstead's exact registered culture IDs are accepted. */
public final class CultureCatalog {
    private CultureCatalog() { }
    public record Profile(String id,String display,String head,String deputy,String steward,String defender) { }
    private static final Map<String,Profile> PROFILES;
    static {
        Map<String,Profile> p=new LinkedHashMap<>();
        register(p,"nordic","Nórdicos","líder","adjunto","responsável por recursos","guarda");
        register(p,"guarani","Guarani Mbya","líder","representante","responsável por recursos","protetor");
        register(p,"maya","Maias","líder","representante","responsável por recursos","guarda");
        register(p,"hausa","Hausa","líder","representante","responsável por recursos","guarda");
        register(p,"haudenosaunee","Haudenosaunee","líder","representante","responsável por recursos","protetor");
        register(p,"pirates","Piratas","capitão","imediato","contramestre","guarda");
        PROFILES=Collections.unmodifiableMap(p);
    }
    private static void register(Map<String,Profile> p,String key,String label,String head,String deputy,String steward,String defender){
        String id="tribesofmca:"+key;
        p.put(id,new Profile(id,label,head,deputy,steward,defender));
    }
    public static Set<String> ids(){ return PROFILES.keySet(); }
    public static boolean supports(String id){return id!=null&&PROFILES.containsKey(id);}
    public static String normalize(String id){return supports(id)?id:null;}
    public static Profile require(String id){
        Profile value=PROFILES.get(id);
        if(value==null)throw new IllegalArgumentException("Cultura nao registrada em Tribes of MCA: "+id);
        return value;
    }
    public static String role(String id,CommunityLedger.Role role){
        Profile p=require(id);
        return switch(role){
            case CAPTAIN -> p.head();
            case FIRST_MATE -> p.deputy();
            case QUARTERMASTER -> p.steward();
            case GUARD -> p.defender();
            case CREW -> "morador";
        };
    }
    /** Shared Townstead village ID can contain multiple cultures. Preserve the old
     * exact pirate save origin; append culture to NON-pirate origins only. */
    public static String villageOrigin(String villageKey,String culture){
        require(culture);
        if(villageKey==null||villageKey.isBlank()||villageKey.length()>160)throw new IllegalArgumentException("Vila invalida");
        return "MCA_VILLAGE:"+villageKey+("tribesofmca:pirates".equals(culture)?"":"|"+culture);
    }
}
