package dev.arandu.tribes.politics;

import java.nio.file.*;
import java.util.*;

/** No Minecraft classes required: real Java 17 persistence / idempotency regression. */
public final class SeapostIntegrationTest {
    private static int assertions;
    private static void yes(boolean value){assertions++;if(!value)throw new AssertionError("Seapost assertion "+assertions);}
    private static UUID id(String suffix){return UUID.nameUUIDFromBytes(("seapost-tests:"+suffix).getBytes(java.nio.charset.StandardCharsets.UTF_8));}
    private static void invalid(Runnable runnable){boolean thrown=false;try{runnable.run();}catch(RuntimeException expected){thrown=true;}yes(thrown);}
    public static void main(String[] args) throws Exception {
        Path dir=Files.createTempDirectory("tribes-seapost-test-");
        try{
            Path file=dir.resolve("posts.properties");
            SeapostRegistry r=new SeapostRegistry(file);
            yes(r.enabled());yes(!r.dirty());yes(r.count()==0);
            String a=SeapostRegistry.key("minecraft:overworld",12,-42);
            String b=SeapostRegistry.key("minecraft:the_nether",12,-42);
            String c=SeapostRegistry.key("minecraft:overworld",-100,200);
            yes(a.equals("minecraft:overworld#12:-42"));yes(!a.equals(b));yes(!a.equals(c));
            invalid(()->SeapostRegistry.key("../bad",1,2));
            invalid(()->SeapostRegistry.key("",1,2));
            invalid(()->SeapostRegistry.key(null,1,2));
            yes(SeapostRegistry.tag(12,-42).equals("pmca_origin_fot_12_n42"));
            yes(SeapostRegistry.tag(Integer.MIN_VALUE,Integer.MAX_VALUE).equals("pmca_origin_fot_n2147483648_2147483647"));
            yes(ShipOrigin.key("minecraft:overworld",List.of(SeapostRegistry.tag(12,-42)))!=null);
            yes(r.complete(a));yes(!r.complete(a));yes(r.count()==1);yes(r.isComplete(a));yes(!r.isComplete(b));
            yes(r.complete(b));yes(r.complete(c));yes(r.count()==3);yes(r.dirty());
            r.save();yes(!r.dirty());yes(Files.exists(file));
            SeapostRegistry restored=new SeapostRegistry(file);
            yes(restored.count()==3);yes(restored.isComplete(a));yes(restored.isComplete(b));yes(restored.isComplete(c));yes(restored.enabled());
            restored.enabled(false);yes(!restored.enabled());yes(restored.dirty());restored.save();
            restored=new SeapostRegistry(file);yes(!restored.enabled());yes(restored.count()==3);
            restored.enabled(true);restored.save();yes(Files.exists(file.resolveSibling("posts.properties.bak")));
            yes(new SeapostRegistry(file).enabled());
            String current=Files.readString(file);
            Files.writeString(file,"schema=2\ncount=0\nenabled=true\n");
            boolean failed=false;try{new SeapostRegistry(file);}catch(java.io.IOException expected){failed=true;}
            yes(failed);yes(Files.readString(file).contains("schema=2"));
            Files.writeString(file,current);
            yes(new SeapostRegistry(file).count()==3);
            invalid(()->r.complete("invalid"));
            // Autonomous FOT officers (never promoted in player-led crews).
            CommunityLedger l=new CommunityLedger();
            String ship=ShipOrigin.key("minecraft:overworld",List.of(SeapostRegistry.tag(12,-42)));
            UUID m1=id("1"),m2=id("2"),m3=id("3"),m4=id("4");
            var crew=l.shipCrew(ship,List.of(m1,m2,m3,m4),10);
            yes(crew!=null);yes(crew.members.size()==4);yes(!crew.playerCaptain);
            yes(crew.members.stream().filter(x->l.member(x).role==CommunityLedger.Role.GUARD).count()==1);
            l.assignNpcOutpostOfficers(crew.id,20);
            yes(crew.firstMate!=null);yes(crew.quartermaster!=null);
            yes(!crew.firstMate.equals(crew.quartermaster));
            yes(!crew.firstMate.equals(crew.captain));
            yes(!crew.quartermaster.equals(crew.captain));
            yes(l.member(crew.firstMate).role==CommunityLedger.Role.FIRST_MATE);
            yes(l.member(crew.quartermaster).role==CommunityLedger.Role.QUARTERMASTER);
            yes(crew.members.stream().filter(x->l.member(x).role==CommunityLedger.Role.GUARD).count()==1);
            UUID first=crew.firstMate,quarter=crew.quartermaster;
            l.assignNpcOutpostOfficers(crew.id,21);
            yes(first.equals(crew.firstMate));yes(quarter.equals(crew.quartermaster));
            yes(l.shipCrew(ship,List.of(m1,m2,m3,m4),30).id.equals(crew.id));
            yes(l.members().size()==4);l.validate();
            l.forceClaimNpcCrew(id("player"),m1,30);
            yes(crew.playerCaptain);l.assignNpcOutpostOfficers(crew.id,40);
            yes(first.equals(crew.firstMate));yes(quarter.equals(crew.quartermaster));
            l.validate();
            Path persisted=dir.resolve("politics.properties");
            new CommunityStore(persisted); // empty default is safe
            // Persistence of an NPC crew with new officers, no schema bump.
            CommunityLedger l2=new CommunityLedger();
            var crew2=l2.shipCrew(ship,List.of(m1,m2,m3,m4),5);
            l2.assignNpcOutpostOfficers(crew2.id,6);
            // Can't inject l2 into CommunityStore; verify officer invariants instead.
            yes(crew2.firstMate!=null&&crew2.quartermaster!=null);l2.validate();
            System.out.println("SeapostIntegrationTest: "+assertions+" assertions OK");
        }finally{
            try(var files=Files.walk(dir)){files.sorted(Comparator.reverseOrder()).forEach(p->{try{Files.deleteIfExists(p);}catch(Exception ignored){}});}
        }
    }
}
