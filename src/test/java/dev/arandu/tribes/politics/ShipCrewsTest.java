package dev.arandu.tribes.politics;

import java.nio.file.*;
import java.util.*;

/** Java 17 tests: explicit ship origins, isolation, idempotency, and legacy compatibility. */
public final class ShipCrewsTest {
    private static int assertions;
    private static void check(boolean success,String description){
        assertions++;if(!success)throw new AssertionError(description);
    }
    private static UUID id(){return UUID.randomUUID();}
    private static void invalid(String input){
        boolean failed=false;
        try{ShipOrigin.newTag(input);}catch(IllegalArgumentException expected){failed=true;}
        check(failed,"invalid ship id rejected: "+input);
    }
    public static void main(String[] args)throws Exception {
        check(ShipOrigin.tag(Set.of("pmca_seapost"))==null,"seapost alone has no origin");
        check(ShipOrigin.tag(List.of("pmca_origin_brave" )).equals("pmca_origin_brave"),"origin tag detected");
        check(ShipOrigin.tag(List.of("pmca_origin_brave","pmca_seapost")).equals("pmca_origin_brave"),"seapost mixed");
        check(ShipOrigin.tag(List.of("pmca_origin_BRAVE")).equals("pmca_origin_brave"),"origin case normalized");
        check(ShipOrigin.tag(List.of("pmca_origin_a","pmca_origin_b"))==null,"conflicting tags rejected");
        check(ShipOrigin.tag(List.of("pmca_origin_a","pmca_origin_a"))!=null,"duplicate identical tags accepted");
        check(ShipOrigin.tag(List.of("pmca_origin_"))==null,"empty origin not accepted");
        check(ShipOrigin.tag(List.of("pmca_origin_bad string"))==null,"invalid tag not accepted");
        check(ShipOrigin.tag(List.of("harmless_other_tag","pmca_origin_ship-2"))!=null,"unknown tags ignored");
        check(ShipOrigin.tag(null)==null,"null tag list ignored");
        check(ShipOrigin.key("minecraft:overworld",List.of("pmca_origin_ship-1")).equals("minecraft:overworld#pmca_origin_ship-1"),"qualified stable ship origin");
        check(ShipOrigin.key("minecraft:the_nether",List.of("pmca_origin_ship-1")).equals("minecraft:the_nether#pmca_origin_ship-1"),"dimension isolation");
        check(ShipOrigin.key("modded:custom/sea",List.of("pmca_origin_ship-1"))!=null,"mod dimensions supported");
        check(ShipOrigin.key("invalid_dimension",List.of("pmca_origin_ship-1"))==null,"invalid dimension refused");
        check(ShipOrigin.key(null,List.of("pmca_origin_ship-1"))==null,"null dimension refused");
        check(ShipOrigin.key("minecraft:overworld",List.of("pmca_seapost"))==null,"no automatic ship from just seapost");
        check(ShipOrigin.newTag("black_pearl-02").equals("pmca_origin_black_pearl-02"),"admin ship tag encoding");
        invalid(""); invalid("_"); invalid("two ships"); invalid("\n"); invalid("a".repeat(49)); invalid("A!B");
        check(ShipOrigin.newTag("Z").equals("pmca_origin_z"),"admin uppercase normalizes");
        check(ShipOrigin.newTag("x".repeat(48)).length()==48+ShipOrigin.PREFIX.length(),"id max length");

        Path file=Files.createTempDirectory("tribes-ships").resolve("data/tribesofmca_politics_v1.properties");
        CommunityStore store=new CommunityStore(file);CommunityLedger l=store.ledger();
        UUID a=id(),b=id(),c=id(),d=id(),e=id(),f=id();
        String sea1="minecraft:overworld#pmca_origin_pearl";
        String sea2="minecraft:overworld#pmca_origin_whale";
        check(l.shipCrew(sea1,List.of(a),20)==null,"solo ships remain free");
        check(l.communities().isEmpty(),"no phantom solo captain");
        var pearl=l.shipCrew(sea1,List.of(a,b),30);
        check(pearl!=null&&pearl.members.size()==2,"two sailors create a ship crew");
        check(pearl.origin.equals("SHIP_ORIGIN:"+sea1),"explicit origin retained");
        check(pearl.captain!=null&&pearl.members.contains(pearl.captain),"NPC captain created");
        check(l.shipCrew(sea1,List.of(a,b),50)==pearl,"idempotent discovery");
        check(l.shipCrew(sea1,List.of(a,b,c),60)==pearl,"existing ship expands with one free sailor");
        check(pearl.members.size()==3,"new sailor joined same ship");
        check(l.member(c).role==CommunityLedger.Role.GUARD||l.member(a).role==CommunityLedger.Role.GUARD||l.member(b).role==CommunityLedger.Role.GUARD,"guard auto assigned on 3 members");
        check(l.shipCrew(sea2,List.of(a,b),70)==null,"cannot steal crew members of another ship");
        var whale=l.shipCrew(sea2,List.of(d,e),75);
        check(whale!=null && !whale.id.equals(pearl.id),"second ship has separate crew and captain");
        check(l.shipCrew("minecraft:the_nether#pmca_origin_pearl",List.of(id(),id()),80)!=pearl,"same id in other dimension stays separate");
        check(l.villageCrew("minecraft:overworld#42",List.of(a,c),90)==null,"existing ship sailors cannot be stolen by MCA village");
        check(l.shipCrew("fake#pmca_origin_badd",List.of(id(),id()),100)==null,"invalid world key not admitted");
        check(l.shipCrew("minecraft:overworld#pmca_origin_",List.of(id(),id()),100)==null,"empty ID rejected by ledger");
        check(l.shipCrew("minecraft:overworld#pmca_origin_a#b",List.of(id(),id()),100)==null,"invalid key with multiple hash marks refused");
        check(l.shipCrew("minecraft:overworld#pmca_origin_pearl",List.of(a,b,f),110).members.contains(f),"ship expansion after different ship exists");
        int numCrews=l.communities().size();
        store.save();
        var restored=new CommunityStore(file).ledger();
        check(restored.communities().size()==numCrews,"all crews persisted");
        check(restored.shipCrew(sea1,List.of(a,b,c,f),120).id.equals(pearl.id),"stable ship UUID across restart");
        check(restored.shipCrew(sea2,List.of(d,e),130).id.equals(whale.id),"second ship UUID across restart");
        check(restored.membership(a).id.equals(pearl.id),"membership preserved");
        check(restored.member(pearl.captain).role==CommunityLedger.Role.CAPTAIN,"captain role preserved");
        check(restored.membership(d).id.equals(whale.id),"second ship member retained");
        UUID outsider=id();
        var mcaVillage=restored.villageCrew("minecraft:overworld#42",List.of(outsider,id()),150);
        check(mcaVillage!=null && !mcaVillage.id.equals(pearl.id),"MCA village keyspace separate from ship");
        check(restored.villageCrew("minecraft:overworld#42",List.of(outsider),160)==mcaVillage,"legacy village identity untouched");
        UUID op=id();restored.forceClaimNpcCrew(op,a,170);
        check(restored.ledBy(op)==restored.membership(a),"OP takeover reuses ship crew");
        check(restored.ledBy(op).origin.equals("SHIP_ORIGIN:"+sea1),"OP takeover preserves ship association");
        check(restored.shipCrew(sea1,List.of(id(),id()),180).id.equals(pearl.id),"ship continues recruiting under player captain");
        System.out.println("PASS: "+assertions+" tagged ship crew assertions");
    }
}
