package dev.arandu.tribes.politics;

import java.nio.file.*;
import java.util.*;

/** Bilateral cross-culture contacts with no government ownership mutations. */
public final class InterculturalGovernanceTest {
    private static int checks;
    private static void ok(boolean yes,String message){checks++;if(!yes)throw new AssertionError(message);}
    private static void reject(Runnable task,String label){boolean failed=false;try{task.run();}catch(IllegalArgumentException expected){failed=true;}ok(failed,label);}
    private static UUID id(){return UUID.randomUUID();}
    public static void main(String[] args)throws Exception {
        Path target=Files.createTempDirectory("tribes-060-diplomacy-").resolve("data/politics.properties");
        CommunityStore store=new CommunityStore(target);var l=store.ledger();
        UUID a=id(),b=id(),c=id(),d=id();
        var n=l.found(a,List.of(id(),id(),id()),"tribesofmca:nordic",100,false);
        var g=l.found(b,List.of(id(),id(),id()),"tribesofmca:guarani",100,false);
        var m=l.found(c,List.of(id(),id()),"tribesofmca:maya",100,false);
        var otherNordic=l.found(d,List.of(id(),id()),"tribesofmca:nordic",100,false);
        ok(!l.hasInterculturalContact(n.id,g.id),"no synthetic contact");
        reject(()->l.offerCulturalExchange(a,n.id,110),"self offer rejected");
        reject(()->l.offerCulturalExchange(a,otherNordic.id,110),"same culture rejected");
        reject(()->l.offerCulturalExchange(a,id(),110),"unknown community rejected");
        l.offerCulturalExchange(a,g.id,100);
        ok(l.existingRelation(n.id,g.id).offeredBy.equals(n.id),"offer recorded");
        reject(()->l.acceptCulturalExchange(a,g.id,101),"offerer cannot accept");
        reject(()->l.acceptCulturalExchange(b,n.id,24100),"expired offer rejected");
        ok(!l.hasInterculturalContact(n.id,g.id),"expired proposal never changes trust");
        l.offerCulturalExchange(a,g.id,25000);
        l.acceptCulturalExchange(b,n.id,25001);
        ok(l.hasInterculturalContact(n.id,g.id),"two captains establish cultural contact");
        ok(l.existingRelation(n.id,g.id).trust==35,"trust threshold fixed");
        ok(l.existingRelation(n.id,g.id).stance()==CommunityLedger.Stance.NEUTRAL,"exchange is not alliance");
        ok(!l.hasInterculturalContact(n.id,m.id),"unrelated culture remains independent");
        var events=n.events.stream().filter(e->"CULTURAL_EXCHANGE_ACCEPTED".equals(e.type)).count();
        ok(events==1,"accepted agreement recorded once for first group");
        ok(g.events.stream().anyMatch(e->"CULTURAL_EXCHANGE_ACCEPTED".equals(e.type)),"reciprocal event recorded");
        reject(()->l.denounce(a,id(),29999),"unknown diplomatic target rejected instead of orphaning save");
        ok(l.relations().size()==1,"invalid denounce creates no orphan relations");
        l.denounce(a,m.id,30000);
        reject(()->l.offerCulturalExchange(a,m.id,30001),"rivalry forbids easy reconciliation");
        l.signPeace(a,m.id,31000);
        ok(l.existingRelation(n.id,m.id).stance()==CommunityLedger.Stance.RIVAL,"peace offer alone does not change rivalry");
        reject(()->l.acceptPeace(a,m.id,31001),"offerer cannot accept own peace");
        l.acceptPeace(c,n.id,31002);
        ok(l.existingRelation(n.id,m.id).stance()==CommunityLedger.Stance.NEUTRAL,"second leader accepts peace");
        l.offerCulturalExchange(a,m.id,32000);
        l.acceptCulturalExchange(c,n.id,32001);
        ok(l.hasInterculturalContact(n.id,m.id),"peace followed by cultural exchange");
        store.save();var restored=new CommunityStore(target).ledger();
        ok(restored.hasInterculturalContact(n.id,g.id),"contact survives save");
        ok(restored.hasInterculturalContact(n.id,m.id),"second cultural contact survives save");
        ok(restored.existingRelation(n.id,g.id).trust==35,"trust persists");
        ok(restored.community(n.id).culture.equals(n.culture),"culture persists");
        ok(restored.community(g.id).culture.equals(g.culture),"foreign culture persists");
        System.out.println("PASS: "+checks+" intercultural governance checks");
    }
}
