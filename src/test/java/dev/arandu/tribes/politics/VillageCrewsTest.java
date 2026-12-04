package dev.arandu.tribes.politics;

import java.nio.file.*;
import java.util.*;

/** Offline regression for real-MCA-village crews and officer slot repair. */
public final class VillageCrewsTest {
    private static int checks;
    private static void check(boolean condition,String explanation){ checks++; if(!condition)throw new AssertionError(explanation); }
    private static UUID id(){return UUID.randomUUID();}
    public static void main(String[] args)throws Exception {
        Path file=Files.createTempDirectory("tribes028").resolve("data/politics.properties");
        CommunityStore store=new CommunityStore(file);CommunityLedger model=store.ledger();
        UUID pirateA=id(),pirateB=id(),pirateC=id(),pirateD=id();
        String village="minecraft:overworld#42";
        check(model.villageCrew(village,List.of(pirateA),100)==null,"solo summon does not get captaincy");
        check(model.communities().isEmpty(),"no phantom solo captain");
        var crew=model.villageCrew(village,List.of(pirateA,pirateB),120);
        check(crew!=null&&crew.members.size()==2,"two pirates create crew");
        check(!crew.playerCaptain,"village captain NPC");
        check(crew.captain!=null&&crew.members.contains(crew.captain),"captain must be a crew member");
        check(model.member(crew.captain).role==CommunityLedger.Role.CAPTAIN,"captain role assigned");
        check(model.villageCrew(village,List.of(pirateA,pirateB),150)==crew,"idempotent settlement discover");
        check(model.members().size()==2,"doesn't duplicate members");
        check(model.villageCrew(village,List.of(pirateC,pirateD),180)==crew,"existing settlement expanded");
        check(model.members().size()==4,"two additional crew members");
        check(model.villageCrew("minecraft:overworld#43",List.of(pirateA,pirateB),200)==null,"cannot steal occupied NPCs");
        check(model.villageCrew("minecraft:the_nether#42",List.of(id(),id()),220)!=crew,"dimension disambiguation");
        store.save();
        var reloaded=new CommunityStore(file).ledger();
        check(reloaded.membership(pirateA)!=null,"membership survives reload");
        check(reloaded.membership(pirateA).id.equals(crew.id),"stable crew id after restart");
        check(reloaded.villageCrew(village,List.of(pirateC,pirateD),250).id.equals(crew.id),"reloading does not create another captain");
        check(model.free(id()),"unknown pirated remains free");
        // No officer may hold both roles. Changing job must remove prior officer slot.
        CommunityLedger newModel=new CommunityLedger(); UUID player=id(),x=id(),y=id();
        var playerCrew=newModel.found(player,List.of(x,y),"tribesofmca:pirates",10,false);
        newModel.appoint(player,x,CommunityLedger.Role.FIRST_MATE,11);
        newModel.appoint(player,x,CommunityLedger.Role.QUARTERMASTER,12);
        check(playerCrew.firstMate==null,"first mate cleared on role swap");
        check(x.equals(playerCrew.quartermaster),"quartermaster assigned to same NPC");
        newModel.validate();
        newModel.appoint(player,y,CommunityLedger.Role.QUARTERMASTER,14);
        check(newModel.member(x).role==CommunityLedger.Role.CREW,"old quartermaster demoted");
        check(y.equals(playerCrew.quartermaster),"new quartermaster promoted");
        newModel.appoint(player,y,CommunityLedger.Role.CREW,15);
        check(playerCrew.quartermaster==null,"officer resign cleans slot");
        // Make sure no NPC can occupy two crews during the next scan.
        UUID player2=id(); UUID memberOnly=id();
        newModel.found(player2,List.of(memberOnly,id()),"tribesofmca:pirates",16,false);
        check(newModel.villageCrew("minecraft:overworld#44",List.of(memberOnly,id()),17)==null,"player crew excluded from auto NPC crew");
        // OP force takeover is explicit; unlike social voting it does not use hearts.
        UUID moderator=id();UUID priorCaptain=crew.captain;
        reloaded.forceClaimNpcCrew(moderator,pirateA,270);
        check(reloaded.ledBy(moderator)!=null,"OP can take existing NPC crew without new pirates");
        check(reloaded.member(priorCaptain).role==CommunityLedger.Role.CREW,"old NPC captain demoted");
        check(reloaded.ledBy(moderator).origin.equals("MCA_VILLAGE:"+village),"existing village identity preserved");
        check(reloaded.ledBy(moderator).members.size()==4,"no forced merger of crews");
        System.out.println("PASS: "+checks+" village & officer checks");
    }
}
