package dev.arandu.tribes.politics;

import java.nio.file.*;
import java.util.*;

public final class CommunityLedgerTest {
    private static int checks;
    private static void check(boolean yes,String info){checks++;if(!yes)throw new AssertionError(info);}
    private static UUID id(){return UUID.randomUUID();}
    private static void fail(Runnable call,String reason){boolean failed=false;try{call.run();}catch(IllegalArgumentException expected){failed=true;}check(failed,reason);}
    public static void main(String[] args) throws Exception {
        Path tmp=Files.createTempDirectory("tribes-forge-test").resolve("data/tribes_community_v1.properties");
        CommunityStore s=new CommunityStore(tmp);CommunityLedger l=s.ledger();
        UUID player=id(),pirateA=id(),pirateB=id(),pirateC=id();
        fail(()->l.found(player,List.of(pirateA),"tribesofmca:pirates",20,false),"Min 2 for non-admin");
        var c=l.found(player,List.of(pirateA,pirateB),"tribesofmca:pirates",21,false);
        check(c.playerCaptain&&c.captain.equals(player),"Player captain");
        check(l.membership(pirateA)==c,"Membership A");
        check(l.membership(pirateB)==c,"Membership B");
        fail(()->l.found(id(),List.of(pirateA,pirateC),"tribesofmca:pirates",22,false),"No stealing existing member");
        fail(()->l.found(player,List.of(id(),id()),"tribesofmca:pirates",22,false),"No double captain");
        l.recruit(player,pirateC,30);check(c.members.size()==3,"Recruit free");
        l.order(player,CommunityLedger.Order.FOLLOW,40);check(l.member(pirateC).order==CommunityLedger.Order.FOLLOW,"Orders apply");
        l.appoint(player,pirateB,CommunityLedger.Role.FIRST_MATE,50);check(c.firstMate.equals(pirateB),"Officer");
        l.assault(pirateA,player,List.of(pirateB,pirateC),100);
        int resentment=l.member(pirateA).resentment;check(resentment>0,"Captain assault resentment");
        l.assault(pirateA,player,List.of(pirateB),100);check(l.member(pirateA).resentment==resentment,"Idempotent assault");
        l.member(pirateA).resentment=90;l.member(pirateB).resentment=80;
        l.member(pirateA).ambition=80;l.member(pirateB).ambition=90;
        l.evaluate(200);check(c.phase==CommunityLedger.Phase.CONSPIRACY,"Dissent conspiracy transition");
        l.evaluate(1401);check(c.phase==CommunityLedger.Phase.ULTIMATUM,"Ultimatum after 1200 ticks");
        l.settle(player,false,1410);check(c.phase==CommunityLedger.Phase.AFTERMATH,"Mutiny resolution");
        long cooldown=c.cooldownUntil;check(cooldown>1410,"Cooldown");
        l.evaluate(1411);check(c.phase==CommunityLedger.Phase.AFTERMATH,"Cooldown does not clear early");
        s.save();check(Files.exists(tmp),"Atomic store exists");
        CommunityStore reopened=new CommunityStore(tmp);var e=reopened.ledger();
        check(e.community(c.id)!=null,"Community roundtrip");check(e.member(pirateC)!=null,"Member roundtrip");
        check(e.community(c.id).phase==CommunityLedger.Phase.AFTERMATH,"Phase persisted");
        check(e.member(pirateA).knowledge.size()==1,"Witness event persisted");
        check(e.community(c.id).events.size()==c.events.size(),"Events roundtrip");
        check(!e.isDirty(),"Loaded store not dirty");
        check(e.community(c.id).cooldownUntil==cooldown,"Cooldown persisted");
        e.evaluate(cooldown+1);check(e.community(c.id).phase!=CommunityLedger.Phase.AFTERMATH,"Cooldown ended, grievances may resume");
        e.resign(player,cooldown+10);check(!e.community(c.id).playerCaptain,"Captain resigned");
        check(e.community(c.id).captain.equals(pirateB),"First mate successor");
        reopened.save();
        // Reject corrupt data WITHOUT replacing it or creating a blank store.
        var invalid=Files.createTempFile("tribes-bad-schema", ".properties");Files.writeString(invalid,"schema=999\n");
        boolean rejected=false;try{new CommunityStore(invalid);}catch(java.io.IOException expected){rejected=true;}
        check(rejected,"Unsupported schema must fail closed");check(Files.readString(invalid).contains("999"),"Original not overwritten");
        System.out.println("PASS: "+checks+" assertions on membership, mutiny, events, succession, data durability, rejection");
    }
}
