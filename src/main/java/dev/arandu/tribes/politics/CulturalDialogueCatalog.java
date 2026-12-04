package dev.arandu.tribes.politics;

import java.util.*;

/** Fifty-four culture-aware social prompts that re-use Tribes' authenticated
 * dialogue/rapport path. No MCA hearts, foreign memory or political title writes.
 * Distinctions reflect fictional gameplay activities, not innate traits.
 */
public final class CulturalDialogueCatalog {
    private CulturalDialogueCatalog() {}
    public record Topic(String id,CommunityLedger.SocialAction action){
        public Topic {
            if(id==null||!id.matches("[a-z_]{2,32}")||
               !(action==CommunityLedger.SocialAction.GREET||action==CommunityLedger.SocialAction.LISTEN))
                throw new IllegalArgumentException("Invalid social topic");
        }
    }
    private static final Map<String,List<Topic>> CATALOG;
    static {
        Map<String,List<Topic>> m=new LinkedHashMap<>();
        m.put("tribesofmca:nordic",List.of(new Topic("community_hall",CommunityLedger.SocialAction.GREET),
            new Topic("shipyard",CommunityLedger.SocialAction.LISTEN),new Topic("provisions",CommunityLedger.SocialAction.LISTEN),new Topic("routes",CommunityLedger.SocialAction.LISTEN),new Topic("guests",CommunityLedger.SocialAction.LISTEN),new Topic("local_law",CommunityLedger.SocialAction.LISTEN),new Topic("settlement_story",CommunityLedger.SocialAction.LISTEN),new Topic("exchange",CommunityLedger.SocialAction.LISTEN),new Topic("lodging",CommunityLedger.SocialAction.LISTEN)));
        m.put("tribesofmca:guarani",List.of(new Topic("community_garden",CommunityLedger.SocialAction.GREET),
            new Topic("crafts",CommunityLedger.SocialAction.LISTEN),new Topic("gathering",CommunityLedger.SocialAction.LISTEN),new Topic("routes",CommunityLedger.SocialAction.LISTEN),new Topic("guests",CommunityLedger.SocialAction.LISTEN),new Topic("local_law",CommunityLedger.SocialAction.LISTEN),new Topic("settlement_story",CommunityLedger.SocialAction.LISTEN),new Topic("exchange",CommunityLedger.SocialAction.LISTEN),new Topic("lodging",CommunityLedger.SocialAction.LISTEN)));
        m.put("tribesofmca:maya",List.of(new Topic("market",CommunityLedger.SocialAction.GREET),
            new Topic("study_space",CommunityLedger.SocialAction.LISTEN),new Topic("plaza",CommunityLedger.SocialAction.LISTEN),new Topic("routes",CommunityLedger.SocialAction.LISTEN),new Topic("guests",CommunityLedger.SocialAction.LISTEN),new Topic("local_law",CommunityLedger.SocialAction.LISTEN),new Topic("settlement_story",CommunityLedger.SocialAction.LISTEN),new Topic("exchange",CommunityLedger.SocialAction.LISTEN),new Topic("lodging",CommunityLedger.SocialAction.LISTEN)));
        m.put("tribesofmca:hausa",List.of(new Topic("market",CommunityLedger.SocialAction.GREET),
            new Topic("textiles",CommunityLedger.SocialAction.LISTEN),new Topic("courtyard",CommunityLedger.SocialAction.LISTEN),new Topic("routes",CommunityLedger.SocialAction.LISTEN),new Topic("guests",CommunityLedger.SocialAction.LISTEN),new Topic("local_law",CommunityLedger.SocialAction.LISTEN),new Topic("settlement_story",CommunityLedger.SocialAction.LISTEN),new Topic("exchange",CommunityLedger.SocialAction.LISTEN),new Topic("lodging",CommunityLedger.SocialAction.LISTEN)));
        m.put("tribesofmca:haudenosaunee",List.of(new Topic("council",CommunityLedger.SocialAction.GREET),
            new Topic("garden",CommunityLedger.SocialAction.LISTEN),new Topic("crafts",CommunityLedger.SocialAction.LISTEN),new Topic("routes",CommunityLedger.SocialAction.LISTEN),new Topic("guests",CommunityLedger.SocialAction.LISTEN),new Topic("local_law",CommunityLedger.SocialAction.LISTEN),new Topic("settlement_story",CommunityLedger.SocialAction.LISTEN),new Topic("exchange",CommunityLedger.SocialAction.LISTEN),new Topic("lodging",CommunityLedger.SocialAction.LISTEN)));
        m.put("tribesofmca:pirates",List.of(new Topic("dock",CommunityLedger.SocialAction.GREET),
            new Topic("supplies",CommunityLedger.SocialAction.LISTEN),new Topic("watch",CommunityLedger.SocialAction.LISTEN),new Topic("routes",CommunityLedger.SocialAction.LISTEN),new Topic("guests",CommunityLedger.SocialAction.LISTEN),new Topic("local_law",CommunityLedger.SocialAction.LISTEN),new Topic("settlement_story",CommunityLedger.SocialAction.LISTEN),new Topic("exchange",CommunityLedger.SocialAction.LISTEN),new Topic("lodging",CommunityLedger.SocialAction.LISTEN)));
        CATALOG=Collections.unmodifiableMap(m);
        if(!CATALOG.keySet().equals(CultureCatalog.ids()))throw new IllegalStateException("Missing cultural dialogue profile");
        for(var list:m.values())if(list.size()!=9||list.stream().map(Topic::id).distinct().count()!=9)
            throw new IllegalStateException("Expected nine distinct topics per culture");
    }
    public static Set<String> cultures(){return CATALOG.keySet();}
    public static List<Topic> topics(String culture){return CATALOG.getOrDefault(culture,List.of());}
    /** Existing optional native preview contains only the original three choices. */
    public static List<Topic> nativePreviewTopics(String culture){return topics(culture).stream().limit(3).toList();}
    public static Optional<Topic> resolve(String culture,String topic){
        return topics(culture).stream().filter(t->t.id().equals(topic)).findFirst();
    }
    public static String key(String culture,String topic){
        Topic selected=resolve(culture,topic).orElseThrow(()->new IllegalArgumentException("Unknown topic"));
        return "message.tribesofmca.cultural."+culture.substring("tribesofmca:".length())+"."+selected.id();
    }
}
