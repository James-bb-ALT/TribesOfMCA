package dev.arandu.tribes.politics;

import java.nio.file.*;
import java.util.*;

/** Tests server-side defensive guard policy without Minecraft/Forge dependencies. */
public final class GuardDefenseTest {
    private static int assertions;
    private static void check(boolean trueCondition,String description) {
        assertions++;
        if(!trueCondition) throw new AssertionError(description);
    }
    private static UUID id() { return UUID.randomUUID(); }
    public static void main(String[] args) throws Exception {
        GuardThreatTracker threats=new GuardThreatTracker();
        UUID villageA=id(),villageB=id(),monsterA=id(),monsterB=id(),victim=id(),victim2=id();
        String overworld="minecraft:overworld",nether="minecraft:the_nether";
        check(threats.size()==0,"new tracker empty");
        check(threats.recentAttacker(villageA,overworld,100,u->true)==null,"no invented enemy");
        threats.report(villageA,monsterA,victim,overworld,100);
        check(threats.size()==1,"attack reported once");
        check(monsterA.equals(threats.recentAttacker(villageA,overworld,101,u->true)),"attack available to own crew");
        check(threats.recentAttacker(villageB,overworld,101,u->true)==null,"no different village leak");
        check(threats.recentAttacker(villageA,nether,101,u->true)==null,"no cross-dimensional attack");
        check(threats.recentAttacker(villageA,overworld,101,u->false)==null,"no unloaded monster target");
        check(monsterA.equals(threats.recentAttacker(villageA,overworld,101,monsterA::equals)),"loaded monster selected");
        threats.report(villageA,monsterB,victim2,overworld,110);
        check(monsterB.equals(threats.recentAttacker(villageA,overworld,111,u->true)),"newest threat takes priority");
        check(monsterA.equals(threats.recentAttacker(villageA,overworld,111,monsterA::equals)),"older loaded enemy fallback");
        threats.report(villageA,monsterA,victim,overworld,120);
        check(threats.size()==2,"repeated hit refreshes one key");
        check(monsterA.equals(threats.recentAttacker(villageA,overworld,121,u->true)),"refresh changes newest");
        check(threats.recentAttacker(villageA,overworld,321,u->true)==null,"expires after 200 ticks");
        check(threats.size()==0,"expired entries cleaned");
        threats.report(villageA,monsterA,monsterA,overworld,100);
        check(threats.size()==0,"self attack invalid");
        threats.report(null,monsterA,victim,overworld,100);
        threats.report(villageA,null,victim,overworld,100);
        threats.report(villageA,monsterA,victim,"",100);
        threats.report(villageA,monsterA,victim,overworld,-1);
        check(threats.size()==0,"invalid reports ignored");
        for(int x=0;x<600;x++)threats.report(villageA,id(),victim,overworld,100);
        check(threats.size()==GuardThreatTracker.MAX_RECORDED_THREATS,"memory bounded to 512");
        threats.reset();check(threats.size()==0,"new world resets threats");
        threats.report(villageA,monsterA,victim,overworld,Long.MAX_VALUE-3);
        check(monsterA.equals(threats.recentAttacker(villageA,overworld,Long.MAX_VALUE-2,u->true)),"no overflow near MAX_VALUE");
        threats.cleanup(0);check(threats.size()==0,"time reversal clears stale threats");

        // Guard role persists through schema 1 and does not steal captain or officer slots.
        Path path=Files.createTempDirectory("tribes-guard-qa").resolve("data/tribesofmca_politics_v1.properties");
        CommunityStore store=new CommunityStore(path);CommunityLedger l=store.ledger();
        UUID captain=id(),first=id(),second=id(),third=id();
        var playerCrew=l.found(captain,List.of(first,second,third),"tribesofmca:pirates",20,false);
        l.appoint(captain,second,CommunityLedger.Role.FIRST_MATE,30);
        l.appoint(captain,third,CommunityLedger.Role.GUARD,40);
        check(l.member(third).role==CommunityLedger.Role.GUARD,"player appoint guard");
        check(l.member(second).role==CommunityLedger.Role.FIRST_MATE,"first mate retained");
        check(playerCrew.firstMate.equals(second),"guard does not hijack first mate slot");
        l.appoint(captain,second,CommunityLedger.Role.GUARD,50);
        check(l.member(second).role==CommunityLedger.Role.GUARD,"officer converts to guard");
        check(playerCrew.firstMate==null,"ex-first mate slot released");
        store.save();
        var stored=new CommunityStore(path).ledger();
        check(stored.member(second).role==CommunityLedger.Role.GUARD,"role persists across reload");
        check(stored.member(third).role==CommunityLedger.Role.GUARD,"multiple guards supported");

        // Pirate NPC villages get exactly one automatic guard only when >=3 members.
        var auto=new CommunityLedger(); UUID va=id(),vb=id(),vc=id();
        var npcCrew=auto.villageCrew("minecraft:overworld#1001",List.of(va,vb),100);
        check(npcCrew!=null,"auto village with two members exists");
        check(auto.members().stream().noneMatch(m->m.role==CommunityLedger.Role.GUARD),"no guard for tiny village");
        auto.villageCrew("minecraft:overworld#1001",List.of(va,vb,vc),110);
        long guards=auto.members().stream().filter(m->m.role==CommunityLedger.Role.GUARD).count();
        check(guards==1,"exactly one automatic village guard");
        auto.villageCrew("minecraft:overworld#1001",List.of(va,vb,vc),120);
        check(auto.members().stream().filter(m->m.role==CommunityLedger.Role.GUARD).count()==1,"repeat scans do not add guards");
        check(npcCrew.captain.equals(va) || npcCrew.captain.equals(vb) || npcCrew.captain.equals(vc),"native NPC captain retained");
        System.out.println("PASS: "+assertions+" guard defense assertions");
    }
}
