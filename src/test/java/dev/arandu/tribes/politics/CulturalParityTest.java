package dev.arandu.tribes.politics;

import java.nio.file.*;
import java.util.*;

/** 0.6 regression: real parity across all six registered cultures (not five + pirates). */
public final class CulturalParityTest {
    private static int assertions;
    private static void ok(boolean condition,String reason){ assertions++; if(!condition)throw new AssertionError(reason); }
    private static void reject(Runnable r,String reason){boolean failed=false;try{r.run();}catch(IllegalArgumentException expected){failed=true;}ok(failed,reason);}
    private static UUID id(){return UUID.randomUUID();}
    public static void main(String[] argv)throws Exception {
        Path tmp=Files.createTempDirectory("tribes-060-parity-").resolve("data/politics.properties");
        CommunityStore store=new CommunityStore(tmp);CommunityLedger ledger=store.ledger();
        ok(CultureCatalog.ids().size()==6,"six cultures registered");
        for(String culture:CultureCatalog.ids()) {
            var policy=CultureCatalog.require(culture);
            ok(policy.id().equals(culture),"canonical ID: "+culture);
            ok(!policy.head().isBlank()&&!policy.defender().isBlank(),"role labels: "+culture);
            ok(CultureCatalog.role(culture,CommunityLedger.Role.CAPTAIN).equals(policy.head()),"leader title");
            UUID captain=id(),a=id(),b=id(),c=id(),d=id();
            String village="minecraft:overworld#"+Math.abs(culture.hashCode());
            var group=ledger.villageCrew(village,culture,List.of(a,b,c,d),100);
            ok(group!=null,"automatic community formed: "+culture);
            ok(group.culture.equals(culture),"culture preserved");
            ok(group.origin.equals(CultureCatalog.villageOrigin(village,culture)),"village origin isolated");
            ok(group.members.size()==4 && group.captain!=null,"four residents and a leader");
            ok(group.members.stream().map(ledger::member).filter(m->m.role==CommunityLedger.Role.GUARD).count()==1,"guard parity");
            ok(group.members.stream().map(ledger::member).filter(m->m.role==CommunityLedger.Role.CAPTAIN).count()==1,"NPC leader parity");
            var greeting=ledger.talk(captain,group.captain,CommunityLedger.SocialAction.GREET,200,null,null);
            ok("greet".equals(greeting.reaction()),"greetings work for "+culture);
            ok(ledger.socialBond(group.captain,captain)!=null,"bond persisted in ledger");
            ok(ledger.playerAttackedMember(captain,group.captain,400),"assault social consequences");
            ok(ledger.knownRumors(group.captain,2).isEmpty(),"never invent rumors");
            ok(ledger.villageCrew(village,culture,List.of(a,b,c,d),300)==group,"repeated village scan idempotent");
            var second=ledger.villageCrew(village,culture,List.of(id()),400);
            ok(second==group&&group.members.size()==5,"incremental newcomer joins existing group");
            UUID player=id(),x=id(),y=id();
            var playerLed=ledger.found(player,List.of(x,y),culture,500,false);
            ok(playerLed.culture.equals(culture)&&playerLed.playerCaptain,"player-founded community");
            var dialogue=ledger.talk(player,x,CommunityLedger.SocialAction.LISTEN,700,20,"grumpy");
            ok("listen".equals(dialogue.reaction()),"leader listens in all cultures");
            var foreignCulture=CultureCatalog.ids().stream().filter(cid->!cid.equals(culture)).findFirst().orElseThrow();
            reject(()->ledger.recruit(player,id(),foreignCulture,800),"no silent cross-cultural recruitment");
            UUID recruited=id();ledger.recruit(player,recruited,culture,800);
            ok(ledger.membership(recruited)==playerLed,"matching-culture recruit");
            ledger.appoint(player,recruited,CommunityLedger.Role.FIRST_MATE,850);
            ok(playerLed.firstMate.equals(recruited),"deputy appointment");
            ledger.appoint(player,recruited,CommunityLedger.Role.GUARD,860);
            ok(playerLed.firstMate==null,"no duplicate offices on reassignment");
            ledger.order(player,CommunityLedger.Order.GUARD,900);
            ok(ledger.member(recruited).order==CommunityLedger.Order.GUARD,"orders operate for culture");
            var unknown=CultureCatalog.normalize("foreign:unknown");
            ok(unknown==null,"foreign cultures fail closed");
        }
        // Same MCA village can contain different Townstead cultures without merging.
        String shared="minecraft:overworld#777";
        var north=ledger.villageCrew(shared,"tribesofmca:nordic",List.of(id(),id(),id()),1000);
        var south=ledger.villageCrew(shared,"tribesofmca:hausa",List.of(id(),id(),id()),1000);
        ok(!north.id.equals(south.id)&&!north.origin.equals(south.origin),"mixed villages isolated by culture");
        var pirates=ledger.villageCrew(shared,List.of(id(),id()),1000);
        ok(pirates.culture.equals("tribesofmca:pirates"),"legacy pirate API still works");
        ok(pirates.origin.equals("MCA_VILLAGE:"+shared),"legacy pirate origin unchanged");
        // Offline durability across a world restart.
        ledger.validate();store.save();CommunityLedger reloaded=new CommunityStore(tmp).ledger();
        ok(reloaded.communities().size()==ledger.communities().size(),"all communities restored");
        ok(reloaded.members().size()==ledger.members().size(),"all members restored");
        ok(reloaded.socialBonds().size()==ledger.socialBonds().size(),"all per-player bonds restored");
        for(var group:reloaded.communities())ok(CultureCatalog.supports(group.culture),"reloaded culture remains registered");
        reject(()->ledger.found(id(),List.of(id(),id()),"unknown:tribe",1050,false),"unknown founding rejected");
        reject(()->CultureCatalog.require("tribesofmca:missing"),"invalid catalog rejected");
        ok(reloaded.activeBrawlCount()==0,"temporary brawls never persist");
        System.out.println("PASS: "+assertions+" cultural parity checks across all six cultures");
    }
}
