package dev.arandu.tribes.politics;

import java.nio.file.*;
import java.util.*;

/** Minecraft-free regression for real, bounded, persistent player/pirate conversations. */
public final class SocialConversationTest {
    private static int assertions;
    private static void ok(boolean passed,String name){assertions++;if(!passed)throw new AssertionError(name);}
    private static void reject(Runnable action,String name){boolean rejected=false;try{action.run();}catch(IllegalArgumentException good){rejected=true;}ok(rejected,name);}
    private static UUID uuid(){return UUID.randomUUID();}
    public static void main(String[] args)throws Exception {
        Path root=Files.createTempDirectory("tribes-050-");
        Path file=root.resolve("data/tribesofmca_politics_v1.properties");
        CommunityStore store=new CommunityStore(file);
        CommunityLedger ledger=store.ledger();
        UUID alice=uuid(),bob=uuid(),a=uuid(),b=uuid(),c=uuid(),d=uuid(),foreigner=uuid();
        var crew=ledger.found(alice,List.of(a,b,c,d),"tribesofmca:pirates",100,false);
        var outsider=ledger.found(bob,List.of(foreigner,uuid()),"tribesofmca:pirates",100,false);
        ok(ledger.socialBonds().isEmpty(),"new worlds have no synthetic relationships");
        ok(ledger.socialBond(a,alice)==null,"bond getter never creates data");
        ok(ledger.knownRumors(a,5).isEmpty(),"no manufactured rumors in a new community");
        reject(()->ledger.talk(null,a,CommunityLedger.SocialAction.GREET,100,null,null),"null player rejected");
        reject(()->ledger.talk(alice,alice,CommunityLedger.SocialAction.GREET,100,null,null),"self interaction rejected");
        reject(()->ledger.talk(alice,uuid(),CommunityLedger.SocialAction.GREET,100,null,null),"unregistered NPC rejected");
        reject(()->ledger.talk(alice,a,null,100,null,null),"null action rejected");
        reject(()->ledger.talk(alice,a,CommunityLedger.SocialAction.GREET,-1,null,null),"negative time rejected");
        reject(()->ledger.talk(bob,a,CommunityLedger.SocialAction.PARLEY,100,99,null),"outsider cannot parley");
        reject(()->ledger.talk(bob,a,CommunityLedger.SocialAction.APOLOGIZE,100,99,null),"outsider cannot apologize");
        reject(()->ledger.talk(bob,a,CommunityLedger.SocialAction.THREATEN,100,99,null),"outsider cannot threaten");
        ok(ledger.socialBonds().isEmpty(),"all rejected operations leave no bonds");
        var greeting=ledger.talk(alice,a,CommunityLedger.SocialAction.GREET,100,null,"grumpy");
        ok("greet".equals(greeting.reaction()),"greeting result without fictitious MCA hearts");
        ok(greeting.trust()==1,"no-hearts greeting grants minimal rapport");
        ok(ledger.member(a).morale==56,"greeting slightly improves morale");
        ok(ledger.socialBonds().size()==1,"one player-NPC bond registered");
        ok(ledger.socialBond(a,alice).contacts==1,"contact count incremented");
        ok(ledger.socialBond(a,bob)==null,"other players do not inherit trust");
        ok(ledger.member(a).nextPlayerTalkAt==300,"per-NPC cooldown applies across players");
        reject(()->ledger.talk(bob,a,CommunityLedger.SocialAction.GREET,101,50,null),"other player cannot spam single NPC");
        reject(()->ledger.talk(alice,a,CommunityLedger.SocialAction.GREET,699,50,null),"pair cooldown enforced before exact expiry");
        var greeting2=ledger.talk(alice,a,CommunityLedger.SocialAction.GREET,700,50,"witty");
        ok(greeting2.trust()==4,"real MCA hearts increase greeting trust");
        reject(()->ledger.talk(alice,a,CommunityLedger.SocialAction.APOLOGIZE,1300,50,null),"apology with no grievance rejected");
        ok(ledger.socialBond(a,alice).contacts==2,"rejected action never counts as contact");
        ledger.assault(a,alice,List.of(b),1400);
        ok(ledger.member(a).resentment==22,"captain assault causes real grievance");
        ok(ledger.member(a).loyalty==36,"captain assault lowers loyalty");
        ok(ledger.knownRumors(a,5).size()==1,"assault witness knows event");
        ok(ledger.knownRumors(b,5).size()==1,"direct witness knows same event");
        ok(ledger.knownRumors(c,5).isEmpty(),"unwitnessed gossip is not fabricated");
        ok(ledger.knownRumors(a,5).get(0).type.equals("ASSAULT"),"rumor event type authenticated");
        var apology=ledger.talk(alice,a,CommunityLedger.SocialAction.APOLOGIZE,1401,50,"grumpy");
        ok("apology".equals(apology.reaction()),"apology accepted");
        ok(apology.resentment()==10,"apology reduces grievances by bounded amount");
        ok(apology.loyalty()==38,"apology helps loyalty moderately");
        ok(apology.trust()==10,"apology builds rapport");
        reject(()->ledger.talk(alice,a,CommunityLedger.SocialAction.THREATEN,1402,null,null),"no immediate apology-threat cycle");
        var threat=ledger.talk(alice,a,CommunityLedger.SocialAction.THREATEN,2001,null,null);
        ok("threat".equals(threat.reaction()),"captain intimidation available");
        ok(threat.resentment()==22,"threat creates resentment");
        ok(threat.loyalty()==32,"threat undermines loyalty");
        ok(threat.trust()==-5,"threat destroys rapport");
        ok(ledger.member(a).fear==16,"threat changes actual fear");
        ok(ledger.knownRumors(a,15).stream().noneMatch(e->e.type.equals("CAPTAIN_THREATENED")),"other events are not auto-known unless witnessed");
        ok(ledger.member(a).nextPlayerTalkAt==2201,"talk throttling persisted per NPC");
        ok(ledger.playerAttackedMember(alice,a,2100),"real player strike hurts trust");
        ok(ledger.socialBond(a,alice).trust==-25,"player assault rapport penalty");
        ok(!ledger.playerAttackedMember(alice,a,2101),"repeat damage within 1 sec ignored");
        ok(ledger.socialBond(a,alice).trust==-25,"deduped strike no double penalty");
        ok(ledger.playerAttackedMember(alice,a,2120),"new strike window counted");
        ok(ledger.socialBond(a,alice).trust==-45,"separate strike deducts trust");
        reject(()->ledger.talk(alice,a,CommunityLedger.SocialAction.GREET,2201,50,null),"after assault social recovery applies");
        ok(ledger.socialBond(a,alice).availableAt==2720,"assault cooldown controls diplomacy");
        ok(ledger.talk(alice,a,CommunityLedger.SocialAction.LISTEN,2720,null,null).trust()==-43,"listening improves trust without hearts");
        ok(ledger.member(a).resentment==20,"captain listening modestly reduces grievance");
        var bobGreet=ledger.talk(bob,a,CommunityLedger.SocialAction.GREET,2920,null,null);
        ok(bobGreet.trust()==1,"independent player rapport");
        ok(ledger.socialBonds().size()==2,"pair identities unique");
        ok(ledger.socialBond(a,alice).id.equals(ledger.socialBond(a,alice).id),"stable deterministic pair ID");
        reject(()->ledger.talk(alice,a,CommunityLedger.SocialAction.PARLEY,3520,99,null),"negotiation requires dissent phase");
        // Real planned mutiny; no 'admin' free success and hearts are mandatory.
        ledger.member(a).resentment=80;ledger.member(b).resentment=80;
        ledger.member(a).ambition=80;ledger.member(b).ambition=80;
        crew.phase=CommunityLedger.Phase.ULTIMATUM;crew.phaseSince=3500;
        reject(()->ledger.talk(alice,b,CommunityLedger.SocialAction.PARLEY,3520,null,null),"MCA hearts missing: fail closed");
        ok(ledger.socialBond(b,alice)==null,"unreadable hearts never create bond");
        var noTrust=ledger.talk(alice,a,CommunityLedger.SocialAction.PARLEY,3521,60,"grumpy");
        ok("parley_rejected".equals(noTrust.reaction()),"low trust blocks negotiations even with hearts");
        ok(ledger.member(a).resentment==83,"failed parley worsens resentment");
        var accepted=ledger.talk(alice,b,CommunityLedger.SocialAction.PARLEY,3522,40,"friendly");
        ok("parley_accepted".equals(accepted.reaction()),"40 MCA hearts and good trust suffice for ordinary pirate");
        ok(ledger.member(b).resentment==54,"parley reduces resentment 26 points");
        ok(ledger.member(b).loyalty==54,"parley boosts loyalty");
        ok(crew.phase==CommunityLedger.Phase.AFTERMATH,"ultimatum peacefully averted if not enough rebels");
        ok(crew.cooldownUntil==4722,"peaceful resolution creates 60s political cooldown");
        ok(crew.events.stream().anyMatch(e->"MUTINY_AVERTED".equals(e.type)),"actual mutiny resolution recorded");
        reject(()->ledger.talk(alice,b,CommunityLedger.SocialAction.PARLEY,3523,50,null),"cannot negotiate after resolution");
        ok(ledger.socialBond(b,alice).availableAt==5922,"successful parley 2 minute pair cooldown");
        // Person-specific threshold for sour temperament is read by adapter, not fabricated in core.
        crew.phase=CommunityLedger.Phase.DISCONTENT;crew.phaseSince=6000;
        ledger.member(c).resentment=70;
        var grumpy=ledger.talk(alice,c,CommunityLedger.SocialAction.PARLEY,6001,40,"grumpy");
        ok("parley_rejected".equals(grumpy.reaction()),"grumpy requires 50 hearts");
        var grumpyAccept=ledger.talk(alice,d,CommunityLedger.SocialAction.GREET,6010,51,"grumpy");
        ok(grumpyAccept.trust()==3,"MCA hearts still count normally for greeting");
        ok(ledger.socialBond(b,alice).contacts==1,"distinct bonds are isolated");
        ledger.validate();store.save();
        ok(Files.isRegularFile(file),"social state saved with political ledger");
        CommunityStore after=new CommunityStore(file);
        CommunityLedger reloaded=after.ledger();
        ok(reloaded.socialBonds().size()==5,"all social pairs persisted");
        ok(reloaded.socialBond(a,alice).trust==-45,"player rapport maintained after restart");
        ok(reloaded.socialBond(a,bob).trust==1,"separate player trust maintained after restart");
        ok(reloaded.socialBond(b,alice).availableAt==5922,"parley cooldown persists after restart");
        ok(reloaded.member(a).nextPlayerTalkAt==3721,"member talk cooldown persists after restart");
        ok(reloaded.knownRumors(b,5).size()==1,"real rumors survive restart");
        ok(reloaded.community(crew.id).phase==CommunityLedger.Phase.DISCONTENT,"world phase persists");
        ok(!reloaded.isDirty(),"loading does not dirty world");
        ok(reloaded.activeBrawlCount()==0,"combat cannot resume after reload");
        // 0.4.0 saves have none of the new keys: they must load without schema change.
        String legacy=Files.readString(file).replaceAll("(?m)^socialBonds=.*(?:\\r?\\n|$)","")
             .replaceAll("(?m)^s\\.[^\\n]*\\n","")
             .replaceAll("(?m)^m\\.[0-9a-f-]+\\.nextPlayerTalkAt=.*(?:\\r?\\n|$)","");
        Path old=root.resolve("v040.properties");Files.writeString(old,legacy);
        var oldLedger=new CommunityStore(old).ledger();
        ok(oldLedger.socialBonds().isEmpty(),"0.4.0 no bonds loads empty");
        ok(oldLedger.member(a).nextPlayerTalkAt==0,"0.4.0 no talk cooldown defaults to zero");
        ok(oldLedger.communities().size()==2,"old saves preserve community roster");
        // Mutated trust/identity must reject, preserving the original bytes.
        Path damaged=root.resolve("social-corrupt.properties");
        String damagedText=Files.readString(file).replaceFirst("(?m)^s\\.[0-9a-f-]+\\.trust=.*$","s."+reloaded.socialBond(a,alice).id+".trust=900");
        Files.writeString(damaged,damagedText);
        boolean invalid=false;try{new CommunityStore(damaged);}catch(java.io.IOException correct){invalid=true;}
        ok(invalid,"corrupt social trust rejected");
        ok(Files.exists(damaged),"corrupt file untouched after read failure");
        ok(ledger.membership(foreigner).id.equals(outsider.id),"other community was not changed by diplomacy");
        System.out.println("SocialConversationTest: "+assertions+" assertions OK");
    }
}
