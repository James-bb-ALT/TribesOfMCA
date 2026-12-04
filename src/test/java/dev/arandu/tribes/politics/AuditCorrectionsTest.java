package dev.arandu.tribes.politics;

import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;

/** Regression tests for audit P1: cultural parity, consent, disaster recovery,
 * safety after deposition, murder-grudge, and MCA vote quorum. */
public final class AuditCorrectionsTest {
    private static int checks;
    private static void yes(boolean ok,String why){checks++;if(!ok)throw new AssertionError(why);}
    private static UUID id(String s){return UUID.nameUUIDFromBytes(("audit-061:"+s).getBytes(StandardCharsets.UTF_8));}
    private static void reject(Runnable action,String why){boolean thrown=false;try{action.run();}catch(IllegalArgumentException expected){thrown=true;}yes(thrown,why);}
    private static CommunityLedger.Community village(CommunityLedger l,String culture,String name){
        return Objects.requireNonNull(l.villageCrew("minecraft:overworld#"+name,culture,
           List.of(id(name+"1"),id(name+"2"),id(name+"3")),200));
    }
    public static void main(String[] args)throws Exception {
        Path dir=Files.createTempDirectory("tribes-audit-fixes");
        try{
            // An OP may assume *any* supported NPC community, never foreign culture/crew.
            CommunityLedger parity=new CommunityLedger();
            for(String culture:CultureCatalog.ids()){
                String code=culture.substring(culture.indexOf(':')+1);
                var npc=village(parity,culture,code);
                UUID person=id("admin-"+code);
                parity.forceClaimNpcCrew(person,npc.members.iterator().next(),300);
                yes(npc.playerCaptain,"force works for "+code);
                yes(person.equals(npc.captain),"correct captain for "+code);
                yes(npc.culture.equals(culture),"culture retained for "+code);
                reject(()->parity.forceClaimNpcCrew(id("second-"+code),npc.members.iterator().next(),400),"cannot steal player captain "+code);
            }
            parity.validate();yes(parity.communities().size()==6,"six separate communities");

            // Bilateral peace is a handshake with expiration and save compatibility.
            Path politics=dir.resolve("politics.properties");CommunityStore store=new CommunityStore(politics);
            CommunityLedger l=store.ledger();
            UUID playerA=id("a"),playerB=id("b");
            var a=l.found(playerA,List.of(id("a1"),id("a2"),id("a3")),"tribesofmca:nordic",50,false);
            var b=l.found(playerB,List.of(id("b1"),id("b2")),"tribesofmca:hausa",50,false);
            l.denounce(playerA,b.id,100);
            yes(l.existingRelation(a.id,b.id).stance()==CommunityLedger.Stance.RIVAL,"rivalry established");
            l.signPeace(playerA,b.id,200);
            yes(l.existingRelation(a.id,b.id).stance()==CommunityLedger.Stance.RIVAL,"offer alone doesn't change trust");
            final CommunityLedger pending=l;
            reject(()->pending.acceptPeace(playerA,b.id,201),"cannot accept own offer");
            store.save();l=new CommunityStore(politics).ledger();
            var peace=l.existingRelation(a.id,b.id);
            yes(peace.peaceOfferedBy.equals(a.id) && peace.peaceOfferedUntil==24200,"peace offer survives save");
            final CommunityLedger restored=l;
            reject(()->restored.acceptPeace(playerB,a.id,24200),"expired peace offer blocked");
            restored.signPeace(playerA,b.id,25000);
            restored.acceptPeace(playerB,a.id,25001);
            yes(restored.existingRelation(a.id,b.id).stance()==CommunityLedger.Stance.NEUTRAL,"mutual peace applied");
            yes(restored.community(a.id).events.stream().anyMatch(e->e.type.equals("PEACE_SIGNED")),"both parties record treaty");
            yes(restored.community(b.id).events.stream().anyMatch(e->e.type.equals("PEACE_SIGNED")),"other party records treaty");
            new CommunityStore(politics).ledger().validate(); // original valid on disk

            // NPC leadership can review a real offer, but not a fresh assault.
            var npcs=village(restored,"tribesofmca:maya","mayaNpc");
            restored.denounce(playerA,npcs.id,30000);
            restored.signPeace(playerA,npcs.id,30100);
            yes(restored.evaluateNpcPeace(31200)==1,"NPC accepts existing bilateral offer under cooldown policy");
            yes(restored.existingRelation(a.id,npcs.id).stance()==CommunityLedger.Stance.NEUTRAL,"NPC response updates treaty");
            restored.denounce(playerA,npcs.id,32000);
            restored.signPeace(playerA,npcs.id,32001);
            // A genuinely recorded attack invalidates proposal; use actual member UUIDs.
            var idsA=new ArrayList<>(restored.community(a.id).members);
            var idsNpc=new ArrayList<>(npcs.members);
            yes(restored.foreignAssault(idsA.get(0),idsNpc.get(0),32002),"hostile incident recorded");
            yes(restored.evaluateNpcPeace(33600)==0,"fresh aggression blocks NPC peace");

            // Typed proposals prevent a cultural invitation from becoming an alliance.
            var friendlyNpc=village(restored,"tribesofmca:maya","friendlyNpc");
            restored.offerCulturalExchange(playerA,friendlyNpc.id,35000);
            reject(()->restored.acceptAlliance(playerA,friendlyNpc.id,35001),"foreign offer cannot be accepted by its proposer");
            yes(restored.existingRelation(a.id,friendlyNpc.id).offerKind==CommunityLedger.OfferKind.CULTURAL_EXCHANGE,"exchange offer has strict type");
            yes(restored.evaluateNpcAgreements(35599)==0,"NPC waits before voting on cultural invitation");
            yes(restored.evaluateNpcAgreements(36200)==1,"NPC accepts player cultural invitation");
            yes(restored.existingRelation(a.id,friendlyNpc.id).trust==35,"NPC cultural trust is not an alliance");
            yes(restored.evaluateNpcAgreements(37400)==1,"NPC proposes treaty after positive prior contact");
            yes(restored.existingRelation(a.id,friendlyNpc.id).offerKind==CommunityLedger.OfferKind.ALLIANCE,"NPC offer is typed alliance");
            reject(()->restored.acceptCulturalExchange(playerA,friendlyNpc.id,37401),"cannot upgrade typed alliance to exchange or vice versa");
            restored.acceptAlliance(playerA,friendlyNpc.id,37402);
            yes(restored.existingRelation(a.id,friendlyNpc.id).stance()==CommunityLedger.Stance.ALLIED,"player accepts autonomous NPC invitation");

            // Explicit cross-type security regression: exchange cannot be accepted as alliance.
            restored.offerCulturalExchange(playerA,b.id,39000);
            reject(()->restored.acceptAlliance(playerB,a.id,39001),"exchange cannot be upgraded to alliance");
            restored.acceptCulturalExchange(playerB,a.id,39002);
            yes(restored.existingRelation(a.id,b.id).offerKind==CommunityLedger.OfferKind.NONE,"accepted exchange consumes typed offer");

            // NPC-NPC treaty negotiation only after both real captains resigned.
            CommunityLedger treaty=new CommunityLedger();
            UUID chief1=id("chief1"),chief2=id("chief2");
            var t1=treaty.found(chief1,List.of(id("t1a"),id("t1b")),"tribesofmca:nordic",100,false);
            var t2=treaty.found(chief2,List.of(id("t2a"),id("t2b")),"tribesofmca:guarani",100,false);
            treaty.offerCulturalExchange(chief1,t2.id,200);
            treaty.acceptCulturalExchange(chief2,t1.id,201);
            treaty.resign(chief1,500);treaty.resign(chief2,500);
            yes(!t1.playerCaptain && !t2.playerCaptain,"NPC-led after resignations");
            yes(treaty.evaluateNpcAgreements(1000)==0,"NPCs do not fake early treaty");
            treaty.evaluate(30000); // exit AFTERMATH cooldown before diplomacy
            yes(treaty.evaluateNpcAgreements(30000)==1,"NPC leader proposes alliance without player");
            yes(treaty.evaluateNpcAgreements(31200)==1,"other NPC leader accepts with positive trust");
            yes(treaty.existingRelation(t1.id,t2.id).stance()==CommunityLedger.Stance.ALLIED,"NPC autonomous treaty stable");
            yes(treaty.evaluateNpcAgreements(32400)==0,"no repeated diplomacy spam after agreement");

            // MCA absolute majority with absent voters; no fabricated hearts.
            CommunityLedger election=new CommunityLedger();
            var c=village(election,"tribesofmca:guarani","elect1");
            UUID voter=id("voter");
            List<UUID> all=new ArrayList<>(c.members);
            reject(()->election.claimWithQuorum(voter,c.id,Map.of(all.get(0),100),1000),"single voter insufficient");
            election.claimWithQuorum(voter,c.id,Map.of(all.get(0),42,all.get(1),55),1001);
            yes(c.playerCaptain&&voter.equals(c.captain),"majority of all living adults while one absent");
            var d=village(election,"tribesofmca:haudenosaunee","elect2");
            List<UUID> other=new ArrayList<>(d.members);
            reject(()->election.claimWithQuorum(id("bad"),d.id,Map.of(other.get(0),100,other.get(1),0),1002),"quorum without majority denied");
            reject(()->election.claimWithQuorum(id("bad"),d.id,Map.of(other.get(0),100,id("outsider"),100),1003),"outsider cannot vote");

            // Departing player is safe from prior crew for 1,200 ticks only.
            CommunityLedger departure=new CommunityLedger();
            UUID oldCaptain=id("departing"), member=id("old-crew");
            departure.found(oldCaptain,List.of(member,id("old-crew2")),"tribesofmca:nordic",40,false);
            departure.resign(oldCaptain,100);
            yes(departure.protectedDeparture(member,oldCaptain,1299),"protected until end of minute");
            yes(!departure.protectedDeparture(member,oldCaptain,1300),"protection expires exactly");
            yes(!departure.protectedDeparture(id("outside"),oldCaptain,101),"external aggressor not globally blocked");
            yes(!departure.protectedDeparture(member,id("other"),101),"other players not protected");

            // Murderer hatred persists as known social fact, never forced player hostility.
            CommunityLedger grudge=new CommunityLedger();
            UUID leader=id("murderLeader"),victim=id("murderVictim"),witness=id("murderWitness"),killer=id("murderer");
            var group=grudge.found(leader,List.of(victim,witness,id("third")),"tribesofmca:maya",100,false);
            grudge.death(victim,killer,500);
            yes(grudge.hasMurderGrudge(witness,killer),"witness remembers murderer");
            CommunityStore murderStore=new CommunityStore(dir.resolve("murder.properties"));
            var murderLedger=murderStore.ledger();
            murderLedger.found(leader,List.of(victim,witness,id("third")),"tribesofmca:maya",100,false);
            murderLedger.death(victim,killer,500);murderStore.save();
            yes(new CommunityStore(dir.resolve("murder.properties")).ledger().hasMurderGrudge(witness,killer),"murder grudge persists across restart");
            yes(!grudge.hasMurderGrudge(witness,id("innocent")),"no indiscriminate hostility");
            yes(group.events.stream().anyMatch(e->"MEMBER_DIED".equals(e.type)),"murder event recorded");

            // Player captain assassination creates real individual grudges for all six cultures.
            CommunityLedger assassination=new CommunityLedger();
            UUID ruler=id("ruler"),m1=id("subject1"),m2=id("subject2"),assassin=id("assassin");
            var ruled=assassination.found(ruler,List.of(m1,m2),"tribesofmca:hausa",1,false);
            assassination.playerCaptainDied(ruler,assassin,200);
            yes(assassination.hasMurderGrudge(m1,assassin),"player captain assassination remembered");
            yes(assassination.hasMurderGrudge(m2,assassin),"all other crew members remember assassin");
            yes(ruled.events.stream().anyMatch(e->e.type.equals("CAPTAIN_DIED") && e.cause.equals("PLAYER_MURDER")),"captain murder recorded with real offender");
            yes(!ruled.playerCaptain && ruled.captain!=null,"NPC succession after player murder");

            // Two-file crash recovery: both directions and dead-member idempotency.
            String k1=SeapostRegistry.key("minecraft:overworld",12,-42);
            String k2=SeapostRegistry.key("minecraft:overworld",10,20);
            String origin=SeapostReconciler.origin(k1);
            yes(origin.startsWith("SHIP_ORIGIN:minecraft:overworld#pmca_origin_fot_12_n42"),"valid origin derived from key");
            Path rpath=dir.resolve("posts.properties");
            SeapostRegistry reg=new SeapostRegistry(rpath);
            yes(reg.complete(k1),"simulate outpost committed but ledger missing");reg.save();
            var result=SeapostReconciler.reconcile(new CommunityLedger(),reg);
            yes(result.reopened()==1,"orphaned registry commitment reopened");
            yes(!reg.isComplete(k1),"retry scanning allowed after registry-only crash");reg.save();
            CommunityLedger ship=new CommunityLedger();
            String key=ShipOrigin.key("minecraft:overworld",List.of(SeapostRegistry.tag(12,-42)));
            var shipCrew=ship.shipCrew(key,List.of(id("pir1"),id("pir2"),id("pir3"),id("pir4")),100);
            yes(shipCrew!=null,"ship ledger committed");
            result=SeapostReconciler.reconcile(ship,reg);
            yes(result.committed()==1 && reg.isComplete(k1),"ledger-only crash repairs registry");
            ship.death(id("pir1"),id("killer"),102);
            result=SeapostReconciler.reconcile(ship,reg);
            yes(result.reopened()==0 && reg.isComplete(k1),"dead members do not trigger infinite respawns");
            yes(SeapostReconciler.reconcile(ship,reg).committed()==0,"idempotent reconciliation");
            reg.complete(k2);result=SeapostReconciler.reconcile(ship,reg);
            yes(result.reopened()==1 && !reg.isComplete(k2),"other orphaned post reopened without touching valid post");
            reg.save();yes(new SeapostRegistry(rpath).isComplete(k1),"recovery survives restart");
            reject(()->SeapostReconciler.origin("malformed"),"invalid post key refused");
            // The schema remains 1: 0.6.0 saves without the new fields must load.
            Path legacy=dir.resolve("pre_061.properties");
            List<String> oldLines=Files.readAllLines(politics).stream()
              .filter(line->!line.contains(".peaceOfferedBy")&&!line.contains(".peaceOfferedUntil")&&!line.contains(".grudgeAgainst")).toList();
            Files.write(legacy,oldLines);
            CommunityLedger prior=new CommunityStore(legacy).ledger();
            yes(prior.existingRelation(a.id,b.id).peaceOfferedBy==null,"legacy peace state defaults absent");
            yes(prior.member(id("a1")).grudgeAgainst==null,"legacy member grudge defaults absent");
            System.out.println("AuditCorrectionsTest: "+checks+" checks passed");
        }finally{
            try(var walk=Files.walk(dir)){walk.sorted(Comparator.reverseOrder()).forEach(p->{try{Files.deleteIfExists(p);}catch(Exception ignored){}});}
        }
    }
}
