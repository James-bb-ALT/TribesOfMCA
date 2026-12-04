package dev.arandu.tribes.politics;

import java.nio.file.*;
import java.util.*;

public final class ClaimRumorsTest {
    static int assertions;
    static void check(boolean ok,String reason){assertions++;if(!ok)throw new AssertionError(reason);}
    static void reject(Runnable r,String reason){boolean failed=false;try{r.run();}catch(IllegalArgumentException ok){failed=true;}check(failed,reason);}
    public static void main(String[] args)throws Exception{
        CommunityLedger l=new CommunityLedger();UUID p=UUID.randomUUID(),a=UUID.randomUUID(),b=UUID.randomUUID(),c=UUID.randomUUID();
        var crew=l.found(p,List.of(a,b,c),"tribesofmca:pirates",10,false);
        l.assault(a,p,List.of(),20);
        var original=crew.events.stream().filter(e->"ASSAULT".equals(e.type)).findFirst().orElseThrow();
        check(l.member(a).knowledge.contains(original.id),"victim knows original event");
        check(!l.member(b).knowledge.contains(original.id),"listener initially not informed");
        int oldResentment=l.member(b).resentment;
        check(l.shareRumor(a,b,original.id,40),"first rumor accepted");
        check(l.member(b).resentment==oldResentment+6,"rumor grows captain resentment");
        check(!l.shareRumor(a,b,original.id,60),"same rumor only once");
        check(l.member(b).resentment==oldResentment+6,"no rumor spam stacking");
        check(l.shareRumor(b,c,original.id,80),"secondhand rumor may spread");
        check(!l.shareRumor(UUID.randomUUID(),c,original.id,100),"outsider cannot invent a rumor");
        check(!l.shareRumor(a,c,UUID.randomUUID(),110),"nonexistent event ignored");
        Path file=Files.createTempDirectory("rumors").resolve("crew.properties");
        CommunityStore store=new CommunityStore(file);
        var stored=store.ledger();
        var copied=stored.found(p,List.of(a,b,c),"tribesofmca:pirates",10,false);
        stored.assault(a,p,List.of(),20);
        var event=copied.events.stream().filter(e->"ASSAULT".equals(e.type)).findFirst().orElseThrow();
        stored.shareRumor(a,b,event.id,40);
        store.save();
        var restored=new CommunityStore(file).ledger();
        check(restored.member(b).knowledge.contains(event.id),"rumor knowledge persisted");
        check(!restored.shareRumor(a,b,event.id,70),"rumor remains deduplicated after reload");

        CommunityLedger vote=new CommunityLedger();UUID captain=UUID.randomUUID(), d=UUID.randomUUID(),e=UUID.randomUUID(),f=UUID.randomUUID();
        var npcCrew=vote.villageCrew("minecraft:overworld#77",List.of(captain,d,e,f),100);
        check(npcCrew!=null && !npcCrew.playerCaptain,"NPC crew created");
        UUID oldCaptain=npcCrew.captain;
        UUID claimant=UUID.randomUUID();
        reject(()->vote.claim(claimant,npcCrew.id,Map.of(captain,41,d,41),200),"partial hearts map forbidden");
        Map<UUID,Integer> rejection=Map.of(captain,39,d,39,e,39,f,40);
        reject(()->vote.claim(claimant,npcCrew.id,rejection,200),"less than half supporting rejected");
        Map<UUID,Integer> accepted=Map.of(captain,40,d,40,e,0,f,0);
        vote.claim(claimant,npcCrew.id,accepted,200);
        check(npcCrew.playerCaptain && claimant.equals(npcCrew.captain),"captaincy passes after majority");
        check(vote.member(oldCaptain).role==CommunityLedger.Role.CREW,"previous captain demoted");
        check(claimant.equals(vote.ledBy(claimant).captain),"claim reflected in player lookup");
        reject(()->vote.claim(UUID.randomUUID(),npcCrew.id,accepted,250),"no claim from existing player captain");
        check(npcCrew.lastDeposedCaptain.equals(oldCaptain),"former captain recorded");
        System.out.println("PASS: "+assertions+" claim/rumor checks");
    }
}
