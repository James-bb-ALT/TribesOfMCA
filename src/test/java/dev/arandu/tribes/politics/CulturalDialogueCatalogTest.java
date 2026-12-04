package dev.arandu.tribes.politics;
import java.util.*;
public final class CulturalDialogueCatalogTest {
    private static int checks;
    private static void yes(boolean ok,String message){checks++;if(!ok)throw new AssertionError(message);}
    public static void main(String[] args){
        yes(CulturalDialogueCatalog.cultures().equals(CultureCatalog.ids()),"six cultures");
        Set<String> all=new HashSet<>();
        for(var culture:CultureCatalog.ids()){
            var topics=CulturalDialogueCatalog.topics(culture);
            yes(topics.size()==9,"nine topics "+culture);
            yes(topics.stream().map(CulturalDialogueCatalog.Topic::id).distinct().count()==9,"unique topics");
            for(var topic:topics){
                var actual=CulturalDialogueCatalog.resolve(culture,topic.id()).orElseThrow();
                yes(actual.action()==topic.action(),"same conversation mapping");
                yes(CulturalDialogueCatalog.key(culture,topic.id()).startsWith("message.tribesofmca.cultural."),"unique translation prefix");
                yes(actual.action()==CommunityLedger.SocialAction.GREET||actual.action()==CommunityLedger.SocialAction.LISTEN,"only consensual greetings and listening");
                all.add(CulturalDialogueCatalog.key(culture,topic.id()));
            }
        }
        yes(all.size()==54,"54 localized prompts");
        yes(CulturalDialogueCatalog.topics("tribesofmca:invalid").isEmpty(),"unknown culture fails closed");
        yes(CulturalDialogueCatalog.resolve("tribesofmca:nordic","unknown").isEmpty(),"unknown topic fails closed");
        boolean throwsError=false;try{CulturalDialogueCatalog.key("tribesofmca:pirates","unknown");}
        catch(IllegalArgumentException expected){throwsError=true;}
        yes(throwsError,"no fabricated fallback dialogue");
        System.out.println("CulturalDialogueCatalogTest: "+checks+" checks OK; 54 topics / 6 cultures");
    }
}
