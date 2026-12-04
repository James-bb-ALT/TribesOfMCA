package dev.arandu.tribes.politics;

import java.nio.file.*;
import java.util.*;

/** Executes without Minecraft, Forge or Fabric. */
public final class MutinyRebellionTest {
    private static int checks;
    private static void check(boolean yes,String msg){checks++;if(!yes)throw new AssertionError(msg);}
    private static UUID id(){return UUID.randomUUID();}

    public static void main(String[] args) throws Exception {
        Path file=Files.createTempDirectory("tribes-027-").resolve("data/politics.properties");
        CommunityStore store=new CommunityStore(file);CommunityLedger l=store.ledger();
        UUID player=id(),a=id(),b=id(),c=id();
        var community=l.found(player,List.of(a,b,c),"tribesofmca:pirates",100,false);
        l.appoint(player,c,CommunityLedger.Role.QUARTERMASTER,120);
        l.member(a).resentment=90;l.member(a).ambition=90;l.member(b).resentment=88;l.member(b).ambition=80;
        l.evaluate(200);
        check(community.phase==CommunityLedger.Phase.CONSPIRACY,"conspiracy starts with two rebels");
        l.evaluate(1400);
        check(community.phase==CommunityLedger.Phase.ULTIMATUM,"ultimatum before rebellion");
        l.evaluate(2599);
        check(community.phase==CommunityLedger.Phase.ULTIMATUM,"ultimatum 1200 ticks protected window");
        l.evaluate(2600);
        check(community.phase==CommunityLedger.Phase.REBELLION,"rebellion after ultimatum");
        check(l.isRebel(a) && l.isRebel(b) && !l.isRebel(c),"rebels marked, officer stays loyal");
        check(l.member(c).allegiance==CommunityLedger.Allegiance.LOYALIST,"loyalist state");
        check(l.isRebelAttackingCaptain(a,player),"player captain recognized as rebel target");
        check(l.internalConflict(a,player) && l.internalConflict(player,c),"intra-crew conflict");
        check(!l.internalConflict(id(),player) && !l.internalConflict(a,id()),"outsider combat untouched");
        check(CommunityLedger.nonlethalDamage(100,100,12)==12,"normal damage not affected by floor");
        check(CommunityLedger.nonlethalDamage(30,100,40)==5,"at 25 percent floor limit damage");
        check(CommunityLedger.nonlethalDamage(25,100,1)==0,"damage cancelled when at floor");
        store.save();
        CommunityStore loaded=new CommunityStore(file);CommunityLedger restored=loaded.ledger();
        check(restored.isRebel(a),"rebellion allegiance persists");
        check(restored.community(community.id).phase==CommunityLedger.Phase.REBELLION,"rebellion phase persists");
        restored.captainDefeated(player,2601);
        var elected=restored.community(community.id);
        check(!elected.playerCaptain && !Objects.equals(player,elected.captain),"deposed player lost command");
        check(elected.captain.equals(community.rebelLeader),"rebel organizer elected as new captain");
        check(elected.phase==CommunityLedger.Phase.AFTERMATH,"deposed enters aftermath");
        check(elected.safeDepartureUntil==3801,"deposed captain protected from immediate re-attack");
        check(elected.lastDeposedCaptain.equals(player),"former player captain stored");
        check(!restored.isRebel(a) && restored.member(b).allegiance==CommunityLedger.Allegiance.NEUTRAL,"postmutiny targets cleared");
        loaded.save();
        check(new CommunityStore(file).ledger().community(community.id).captain.equals(elected.captain),"successor persisted");

        // Backward-compatibility: 0.2.6-alpha.1 stores have no allegiance keys.
        String legacy=Files.readString(file).replaceAll("(?m)^m\\.[0-9a-f-]+\\.allegiance=.*(?:\\r?\\n|$)","");
        Path legacyPath=file.resolveSibling("legacy.properties");Files.writeString(legacyPath,legacy);
        CommunityLedger oldState=new CommunityStore(legacyPath).ledger();
        check(oldState.member(a).allegiance==CommunityLedger.Allegiance.NEUTRAL,"old stores read without allegiance");

        // A conspiracy can be averted before the ultimatum expires.
        CommunityLedger l2=new CommunityLedger();UUID player2=id(),p=id(),q=id();
        var other=l2.found(player2,List.of(p,q),"tribesofmca:pirates",10,false);
        for(var uid:List.of(p,q)){var m=l2.member(uid);m.resentment=85;m.ambition=80;}
        l2.evaluate(50);l2.evaluate(1250);
        check(other.phase==CommunityLedger.Phase.ULTIMATUM,"separate ultimatum started");
        l2.member(q).resentment=10;l2.evaluate(2450);
        check(other.phase==CommunityLedger.Phase.CALM,"no automatic rebellion without two agitators");
        check(other.rebelLeader==null,"averted rebellion clears leader");

        // A player captain's death to normal damage must still trigger NPC succession.
        CommunityLedger l3=new CommunityLedger();UUID player3=id(),x=id(),y=id();
        var third=l3.found(player3,List.of(x,y),"tribesofmca:pirates",1,false);
        l3.appoint(player3,y,CommunityLedger.Role.FIRST_MATE,2);
        l3.playerCaptainDied(player3,5);
        check(!third.playerCaptain && third.captain.equals(y),"player death causes first mate succession");

        // Yield resolves the rebellion and elects an NPC captain, without needing to damage the player.
        CommunityLedger l4=new CommunityLedger();UUID player4=id(),r=id(),t=id();
        var fourth=l4.found(player4,List.of(r,t),"tribesofmca:pirates",1,false);
        for(var uid:List.of(r,t)){var m=l4.member(uid);m.resentment=85;m.ambition=80;}
        l4.evaluate(100);l4.evaluate(1300);l4.yield(player4,1310);
        check(fourth.phase==CommunityLedger.Phase.AFTERMATH && !fourth.playerCaptain,"peaceful yield during ultimatum");

        // 600 separate social events remain within the bounded memory budget and can be saved.
        CommunityLedger l5=new CommunityLedger();UUID player5=id(),v=id(),w=id();
        l5.found(player5,List.of(v,w),"tribesofmca:pirates",1,false);
        for(int n=0;n<600;n++)l5.assault(v,player5,List.of(w),20L*n+100);
        check(l5.member(v).knowledge.size()==512 && l5.member(w).knowledge.size()==512,"observed events bounded to 512");
        Path budget=Files.createTempDirectory("tribes-memory").resolve("politics.properties");
        // Use an integrated store for save/load rather than testing a private ledger write API.
        CommunityStore budgetStore=new CommunityStore(budget);CommunityLedger bl=budgetStore.ledger();
        UUID bp=id(),bv=id(),bw=id();bl.found(bp,List.of(bv,bw),"tribesofmca:pirates",1,false);
        for(int n=0;n<600;n++)bl.assault(bv,bp,List.of(bw),20L*n+100);
        budgetStore.save();
        check(new CommunityStore(budget).ledger().member(bv).knowledge.size()==512,"bounded event memory survives reload");
        System.out.println("PASS: "+checks+" mutiny/rebellion tests");
    }
}
