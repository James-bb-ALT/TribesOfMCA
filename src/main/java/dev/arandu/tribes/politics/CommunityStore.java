package dev.arandu.tribes.politics;

import java.io.*;
import java.nio.channels.FileChannel;
import java.nio.file.*;
import java.util.*;

/** Versioned and bounded world persistence. Unreadable input is never overwritten. */
public final class CommunityStore {
    private static final String SCHEMA="1";
    private final Path file;
    private final CommunityLedger ledger;
    public CommunityStore(Path file) throws IOException {
        this.file=Objects.requireNonNull(file).toAbsolutePath().normalize();
        this.ledger=Files.exists(file)?read(file):new CommunityLedger();
    }
    public CommunityLedger ledger(){return ledger;}
    private static String key(String prefix,UUID id,String suffix){return prefix+id+"."+suffix;}
    private static String val(Properties p,String k){String s=p.getProperty(k);if(s==null)throw new IllegalStateException("Campo faltante: "+k);return s;}
    private static boolean bool(Properties p,String k){
        String value=val(p,k);
        if("true".equals(value))return true;
        if("false".equals(value))return false;
        throw new IllegalStateException("Flag booleana invalida: "+k);
    }
    private static void unique(Collection<UUID> list,String label){
        if(list.size()!=new HashSet<>(list).size())
            throw new IllegalStateException("UUID duplicado em "+label);
    }
    private static int num(Properties p,String k){int v=Integer.parseInt(val(p,k));if(v<0||v>100)throw new IllegalStateException("Atributo fora de 0..100: "+k);return v;}
    private static long time(Properties p,String k){long n=Long.parseLong(val(p,k));if(n<0)throw new IllegalStateException("Tick negativo: "+k);return n;}
    private static String uuid(UUID value){return value==null?"":value.toString();}
    private static UUID id(String value){return value.isBlank()?null:UUID.fromString(value);}
    private static List<UUID> ids(String value){
        if(value.isBlank())return List.of();
        return Arrays.stream(value.split(",",-1)).map(UUID::fromString).toList();
    }
    private static String csv(Collection<UUID> ids){return String.join(",",ids.stream().map(UUID::toString).toList());}
    public static CommunityLedger read(Path file)throws IOException{
        if(Files.size(file)>8*1024*1024)throw new IOException("Dados politicos acima de 8 MiB, nao carregados: "+file);
        Properties p=new Properties();try(InputStream in=Files.newInputStream(file)){p.load(in);}
        if(!SCHEMA.equals(p.getProperty("schema")))throw new IOException("Schema politico nao suportado: "+p.getProperty("schema"));
        CommunityLedger ledger=new CommunityLedger();
        try{
            var crewIds=ids(val(p,"communities"));
            unique(crewIds,"communities");
            if(crewIds.size()>10000)throw new IllegalStateException("Numero excessivo de tripulacoes");
            for(UUID id:crewIds){
                String k="c."+id+".";
                var c=new CommunityLedger.Community(id,val(p,k+"culture"),val(p,k+"origin"));
                c.captain=id(val(p,k+"captain"));c.playerCaptain=bool(p,k+"playerCaptain");
                c.firstMate=id(val(p,k+"firstMate"));c.quartermaster=id(val(p,k+"quartermaster"));c.rebelLeader=id(val(p,k+"rebelLeader"));
                c.lastDeposedCaptain=id(val(p,k+"deposed"));c.phase=CommunityLedger.Phase.valueOf(val(p,k+"phase"));
                c.phaseSince=time(p,k+"phaseSince");c.cooldownUntil=time(p,k+"cooldown");c.safeDepartureUntil=time(p,k+"safeDeparture");
                var communityMembers=ids(val(p,k+"members"));
                unique(communityMembers,"membros da comunidade "+id);
                c.members.addAll(communityMembers);
                if(c.members.size()>1024)throw new IllegalStateException("Numero excessivo de membros: "+id);
                var es=val(p,k+"events");
                var eventIds=ids(es);
                unique(eventIds,"eventos da comunidade "+id);
                if(!es.isBlank())for(String s:es.split(",")){
                    String x=k+"e."+s+".";
                    c.events.addLast(new CommunityLedger.Event(UUID.fromString(s),val(p,x+"type"),val(p,x+"cause"),id(val(p,x+"actor")),id(val(p,x+"target")),time(p,x+"tick"),num(p,x+"severity")));
                }
                if(c.events.size()>64)throw new IllegalStateException("Historico maior que 64 eventos");
                ledger.putCommunity(c);
            }
            var memberIds=ids(val(p,"members"));
            unique(memberIds,"members");
            if(memberIds.size()>50000)throw new IllegalStateException("Numero excessivo de membros");
            for(UUID id:memberIds){
                String k="m."+id+".";
                var m=new CommunityLedger.Member(id,UUID.fromString(val(p,k+"community")));
                m.role=CommunityLedger.Role.valueOf(val(p,k+"role"));m.order=CommunityLedger.Order.valueOf(val(p,k+"order"));
                m.allegiance=CommunityLedger.Allegiance.valueOf(p.getProperty(k+"allegiance","NEUTRAL"));
                m.loyalty=num(p,k+"loyalty");m.resentment=num(p,k+"resentment");m.respect=num(p,k+"respect");m.ambition=num(p,k+"ambition");m.fear=num(p,k+"fear");m.morale=num(p,k+"morale");
                m.alive=bool(p,k+"alive");m.grudgeAgainst=id(p.getProperty(k+"grudgeAgainst",""));
                var knowledge=ids(val(p,k+"knowledge"));
                unique(knowledge,"memoria de "+id);
                m.knowledge.addAll(knowledge);
                m.socialCooldownUntil=Long.parseLong(p.getProperty(k+"socialCooldownUntil","0"));
                m.nextPlayerTalkAt=Long.parseLong(p.getProperty(k+"nextPlayerTalkAt","0"));
                if(m.nextPlayerTalkAt<0)throw new IllegalStateException("Cooldown de conversa negativo");
                if(m.socialCooldownUntil<0)throw new IllegalStateException("Social cooldown negativo");
                if(m.knowledge.size()>2048)throw new IllegalStateException("Memoria excessiva de NPC");
                ledger.putMember(m);
            }
            var relationIds=ids(p.getProperty("relations",""));
            unique(relationIds,"relacoes diplomaticas");
            if(relationIds.size()>50000)throw new IllegalStateException("Relacoes diplomaticas excessivas");
            for(UUID id:relationIds){
                String k="d."+id+".";
                var relation=new CommunityLedger.Relation(UUID.fromString(val(p,k+"first")),UUID.fromString(val(p,k+"second")));
                if(!relation.id.equals(id))throw new IllegalStateException("Diplomacia UUID inconsistente");
                relation.trust=Integer.parseInt(val(p,k+"trust"));
                relation.offeredBy=id(val(p,k+"offeredBy"));
                relation.offerKind=CommunityLedger.OfferKind.valueOf(p.getProperty(k+"offerKind","NONE"));
                relation.offeredUntil=Long.parseLong(val(p,k+"offeredUntil"));
                relation.lastIncidentBucket=Long.parseLong(val(p,k+"incidentBucket"));
                relation.peaceOfferedBy=id(p.getProperty(k+"peaceOfferedBy",""));
                relation.peaceOfferedUntil=Long.parseLong(p.getProperty(k+"peaceOfferedUntil","0"));
                ledger.restoreRelation(relation);
            }
            List<UUID> bondIds=ids(p.getProperty("socialBonds",""));
            unique(bondIds,"vinculos sociais");
            if(bondIds.size()>30000)throw new IllegalStateException("Quantidade excessiva de vinculos sociais");
            for(UUID id:bondIds){
                String k="s."+id+".";
                var bond=new CommunityLedger.SocialBond(UUID.fromString(val(p,k+"npc")),UUID.fromString(val(p,k+"player")));
                if(!id.equals(bond.id))throw new IllegalStateException("ID de vinculo social inconsistente");
                bond.trust=Integer.parseInt(val(p,k+"trust"));
                bond.availableAt=Long.parseLong(val(p,k+"availableAt"));
                bond.nativeAvailableAt=Long.parseLong(p.getProperty(k+"nativeAvailableAt","0"));
                if(bond.nativeAvailableAt<0)throw new IllegalStateException("Cooldown nativo negativo");
                bond.contacts=Integer.parseInt(val(p,k+"contacts"));
                bond.lastAttackBucket=Long.parseLong(p.getProperty(k+"lastAttackBucket","-1"));
                ledger.restoreSocialBond(bond);
            }
            // Optional in old 0.2.x-0.6.x saves; strictly validated when present.
            var civicIds=ids(p.getProperty("civicCommunities",""));
            unique(civicIds,"comunidades civicas");
            if(civicIds.size()>CivicDevelopment.MAX_COMMUNITIES)throw new IllegalStateException("Estados civicos excessivos");
            for(UUID communityId:civicIds){
                String prefix="cv."+communityId+".";
                var community=ledger.community(communityId);
                if(community==null)throw new IllegalStateException("Estado civico sem comunidade");
                var cs=new CivicDevelopment.State(communityId,val(p,prefix+"culture"),time(p,prefix+"lastCycle"));
                cs.food=Integer.parseInt(val(p,prefix+"food"));
                cs.materials=Integer.parseInt(val(p,prefix+"materials"));
                cs.knowledge=Integer.parseInt(val(p,prefix+"knowledge"));
                String current=val(p,prefix+"current");cs.current=current.isBlank()?null:current;
                String completed=val(p,prefix+"completed");
                if(!completed.isBlank())for(String item:completed.split(",",-1)){
                    if(!cs.completed.add(item))throw new IllegalStateException("Projeto civico concluido duplicado");
                }
                var assigned=ids(val(p,prefix+"assigned"));
                unique(assigned,"profissoes civicas");
                if(assigned.size()>CivicDevelopment.MAX_JOBS_PER_COMMUNITY)throw new IllegalStateException("Muitos trabalhos civicos");
                for(UUID npc:assigned)cs.jobs.put(npc,val(p,prefix+"job."+npc));
                ledger.civic().restore(cs);
            }
            // 0.8.0 world economy: same atomic save as civic/politics. Old saves
            // have no wd* fields and load with no world economy state.
            var worldIds=ids(p.getProperty("wdSettlements",""));
            unique(worldIds,"world settlements");
            if(worldIds.size()>WorldDynamics.MAX_COMMUNITIES)throw new IllegalStateException("Too many world settlements");
            for(UUID communityId:worldIds){
                String k="wd."+communityId+".";
                var state=new WorldDynamics.Settlement(communityId,time(p,k+"lastEventAt"));
                state.eventCount=Integer.parseInt(p.getProperty(k+"eventCount","0"));
                state.lastEventKind=p.getProperty(k+"lastEventKind","");
                String festivalEnabled=p.getProperty(k+"festivalEnabled","false");
                if(!festivalEnabled.equals("true")&&!festivalEnabled.equals("false"))
                    throw new IllegalStateException("Invalid festival consent");
                state.festivalEnabled=Boolean.parseBoolean(festivalEnabled);
                state.festivalStartedAt=Long.parseLong(p.getProperty(k+"festivalStartedAt","0"));
                state.festivalUntil=Long.parseLong(p.getProperty(k+"festivalUntil","0"));
                var guests=ids(p.getProperty(k+"festivalAttendees",""));
                unique(guests,"festival attendees");
                state.festivalAttendees.addAll(guests);
                String auto=p.getProperty(k+"autonomousTradeEnabled","false");
                if(!auto.equals("true")&&!auto.equals("false"))
                    throw new IllegalStateException("Invalid autonomous trade consent flag");
                state.autonomousTradeEnabled=Boolean.parseBoolean(auto);
                String produce=p.getProperty(k+"physicalProductionEnabled","false");
                String pendingCraft=p.getProperty(k+"pendingProduction","false");
                if(!(produce.equals("true")||produce.equals("false")) ||
                   !(pendingCraft.equals("true")||pendingCraft.equals("false")))
                    throw new IllegalStateException("Invalid production flag");
                state.physicalProductionEnabled=Boolean.parseBoolean(produce);
                state.pendingProduction=Boolean.parseBoolean(pendingCraft);
                state.pendingRecipe=p.getProperty(k+"pendingRecipe","");
                state.lastProductionAt=Long.parseLong(p.getProperty(k+"lastProductionAt","0"));
                String siteList=p.getProperty(k+"buildSites","");
                if(!siteList.isBlank())for(String project:siteList.split(",",-1)){
                    if(state.buildSites.containsKey(project))throw new IllegalStateException("Duplicate authorized site");
                    String sk=k+"site."+project+".";
                    var site=new WorldDynamics.BuildSite(project,val(p,sk+"dimension"),
                        Integer.parseInt(val(p,sk+"x")),Integer.parseInt(val(p,sk+"y")),Integer.parseInt(val(p,sk+"z")));
                    state.buildSites.put(project,site);
                }
                String entries=p.getProperty(k+"builds","");
                if(!entries.isBlank())for(String project:entries.split(",",-1)){
                    if(state.builds.containsKey(project))throw new IllegalStateException("Duplicate build");
                    String b=k+"build."+project+".";
                    var build=new WorldDynamics.Build(project,val(p,b+"dimension"),
                        Integer.parseInt(val(p,b+"x")),Integer.parseInt(val(p,b+"y")),
                        Integer.parseInt(val(p,b+"z")),WorldDynamics.Placement.valueOf(val(p,b+"phase")),
                        time(p,b+"requestedAt"));
                    state.builds.put(project,build);
                }
                String warehouseDimension=p.getProperty(k+"warehouse.dimension","");
                if(warehouseDimension.isBlank() && (p.containsKey(k+"warehouse.x") ||
                    p.containsKey(k+"warehouse.y") || p.containsKey(k+"warehouse.z")))
                    throw new IllegalStateException("Orphan warehouse coordinates");
                if(!warehouseDimension.isBlank())state.warehouse=new WorldDynamics.Warehouse(
                    warehouseDimension,Integer.parseInt(val(p,k+"warehouse.x")),
                    Integer.parseInt(val(p,k+"warehouse.y")),Integer.parseInt(val(p,k+"warehouse.z")));
                ledger.world().restoreSettlement(state);
            }
            var worldPairs=ids(p.getProperty("wdPairs",""));
            unique(worldPairs,"world trade pairs");
            if(worldPairs.size()>WorldDynamics.MAX_PAIRS)throw new IllegalStateException("Too many world pairs");
            for(UUID pairId:worldPairs){
                String k="wp."+pairId+".";
                var pair=new WorldDynamics.Pair(UUID.fromString(val(p,k+"first")),
                    UUID.fromString(val(p,k+"second")),time(p,k+"lastTradeAt"),
                    time(p,k+"lastContactAt"));
                pair.lastPhysicalTradeAt=Long.parseLong(p.getProperty(k+"lastPhysicalTradeAt","0"));
                String physicalPending=p.getProperty(k+"pendingPhysical","false");
                if(!physicalPending.equals("true") && !physicalPending.equals("false"))
                    throw new IllegalStateException("Invalid physical pending flag");
                pair.pendingPhysical=Boolean.parseBoolean(physicalPending);
                String route=p.getProperty(k+"corridor","false");
                if(!route.equals("true")&&!route.equals("false"))
                    throw new IllegalStateException("Invalid corridor flag");
                if(route.equals("false") && (p.containsKey(k+"corridorCourier")||p.containsKey(k+"corridorStep")||p.containsKey(k+"corridorStartedAt")))
                    throw new IllegalStateException("Orphan trade corridor metadata");
                if(route.equals("true")){
                    var from=ledger.world().settlement(pair.first);
                    var to=ledger.world().settlement(pair.second);
                    if(from==null||to==null||from.warehouse==null||to.warehouse==null)
                        throw new IllegalStateException("Corridor warehouse missing");
                    pair.corridor=new TradeCorridor.Route(from.warehouse,to.warehouse);
                    String courier=p.getProperty(k+"corridorCourier","");
                    pair.corridor.courier=courier.isBlank()?null:UUID.fromString(courier);
                    pair.corridor.nextStop=Integer.parseInt(p.getProperty(k+"corridorStep","0"));
                    pair.corridor.startedAt=Long.parseLong(p.getProperty(k+"corridorStartedAt","0"));
                }
                if(pair.lastPhysicalTradeAt<0)throw new IllegalStateException("Invalid physical trade tick");
                if(!pair.id.equals(pairId))throw new IllegalStateException("World pair ID mismatch");
                ledger.world().restorePair(pair);
            }
            ledger.validate();ledger.clearDirty();
            return ledger;
        }catch(RuntimeException bad){throw new IOException("Dados de tripulacao invalidos (originais preservados): "+file,bad);}
    }
    public void save()throws IOException{
        if(!ledger.isDirty())return;
        ledger.validate();
        Properties p=new Properties();p.setProperty("schema",SCHEMA);
        p.setProperty("communities",csv(ledger.communities().stream().map(c->c.id).toList()));
        p.setProperty("members",csv(ledger.members().stream().map(m->m.id).toList()));
        p.setProperty("relations",csv(ledger.relations().stream().map(r->r.id).toList()));
        p.setProperty("socialBonds",csv(ledger.socialBonds().stream().map(b->b.id).toList()));
        for(var bond:ledger.socialBonds()){
            String k="s."+bond.id+".";
            p.setProperty(k+"npc",uuid(bond.npc));p.setProperty(k+"player",uuid(bond.player));
            p.setProperty(k+"trust",Integer.toString(bond.trust));
            p.setProperty(k+"availableAt",Long.toString(bond.availableAt));
            p.setProperty(k+"nativeAvailableAt",Long.toString(bond.nativeAvailableAt));
            p.setProperty(k+"lastAttackBucket",Long.toString(bond.lastAttackBucket));
            p.setProperty(k+"contacts",Integer.toString(bond.contacts));
        }
        for(var r:ledger.relations()){
            String k="d."+r.id+".";
            p.setProperty(k+"first",uuid(r.first));p.setProperty(k+"second",uuid(r.second));
            p.setProperty(k+"trust",Integer.toString(r.trust));p.setProperty(k+"offeredBy",uuid(r.offeredBy));
            p.setProperty(k+"offerKind",r.offerKind.name());
            p.setProperty(k+"offeredUntil",Long.toString(r.offeredUntil));
            p.setProperty(k+"incidentBucket",Long.toString(r.lastIncidentBucket));
            p.setProperty(k+"peaceOfferedBy",uuid(r.peaceOfferedBy));p.setProperty(k+"peaceOfferedUntil",Long.toString(r.peaceOfferedUntil));
        }
        for(var c:ledger.communities()){
            String k="c."+c.id+".";
            p.setProperty(k+"culture",c.culture);p.setProperty(k+"origin",c.origin);
            p.setProperty(k+"captain",uuid(c.captain));p.setProperty(k+"playerCaptain",Boolean.toString(c.playerCaptain));
            p.setProperty(k+"firstMate",uuid(c.firstMate));p.setProperty(k+"quartermaster",uuid(c.quartermaster));p.setProperty(k+"rebelLeader",uuid(c.rebelLeader));p.setProperty(k+"deposed",uuid(c.lastDeposedCaptain));
            p.setProperty(k+"phase",c.phase.name());p.setProperty(k+"phaseSince",Long.toString(c.phaseSince));
            p.setProperty(k+"cooldown",Long.toString(c.cooldownUntil));p.setProperty(k+"safeDeparture",Long.toString(c.safeDepartureUntil));
            p.setProperty(k+"members",csv(c.members));
            p.setProperty(k+"events",csv(c.events.stream().map(e->e.id).toList()));
            for(var e:c.events){
                String x=k+"e."+e.id+".";
                p.setProperty(x+"type",e.type);p.setProperty(x+"cause",e.cause);p.setProperty(x+"actor",uuid(e.actor));p.setProperty(x+"target",uuid(e.target));
                p.setProperty(x+"tick",Long.toString(e.tick));p.setProperty(x+"severity",Integer.toString(e.severity));
            }
        }
        for(var m:ledger.members()){
            String k="m."+m.id+".";
            p.setProperty(k+"community",uuid(m.community));p.setProperty(k+"role",m.role.name());p.setProperty(k+"order",m.order.name());p.setProperty(k+"allegiance",m.allegiance.name());
            p.setProperty(k+"loyalty",Integer.toString(m.loyalty));p.setProperty(k+"resentment",Integer.toString(m.resentment));
            p.setProperty(k+"respect",Integer.toString(m.respect));p.setProperty(k+"ambition",Integer.toString(m.ambition));
            p.setProperty(k+"fear",Integer.toString(m.fear));p.setProperty(k+"morale",Integer.toString(m.morale));
            p.setProperty(k+"alive",Boolean.toString(m.alive));p.setProperty(k+"grudgeAgainst",uuid(m.grudgeAgainst));p.setProperty(k+"knowledge",csv(m.knowledge));
            p.setProperty(k+"socialCooldownUntil",Long.toString(m.socialCooldownUntil));
            p.setProperty(k+"nextPlayerTalkAt",Long.toString(m.nextPlayerTalkAt));
        }
        // Civic data is stored atomically alongside politics, not in a second
        // independently committed file (which could duplicate project rewards).
        p.setProperty("civicCommunities",csv(ledger.civic().states().stream().map(c->c.community).toList()));
        for(var cs:ledger.civic().states()){
            String prefix="cv."+cs.community+".";
            p.setProperty(prefix+"culture",cs.culture);
            p.setProperty(prefix+"lastCycle",Long.toString(cs.lastCycle));
            p.setProperty(prefix+"food",Integer.toString(cs.food));
            p.setProperty(prefix+"materials",Integer.toString(cs.materials));
            p.setProperty(prefix+"knowledge",Integer.toString(cs.knowledge));
            p.setProperty(prefix+"current",cs.current==null?"":cs.current);
            p.setProperty(prefix+"completed",String.join(",",cs.completed));
            p.setProperty(prefix+"assigned",csv(cs.jobs.keySet()));
            for(var job:cs.jobs.entrySet())p.setProperty(prefix+"job."+job.getKey(),job.getValue());
        }
        p.setProperty("wdSettlements",csv(ledger.world().settlements().stream().map(c->c.community).toList()));
        for(var state:ledger.world().settlements()){
            String k="wd."+state.community+".";
            p.setProperty(k+"lastEventAt",Long.toString(state.lastEventAt));
            p.setProperty(k+"eventCount",Integer.toString(state.eventCount));
            p.setProperty(k+"lastEventKind",state.lastEventKind);
            p.setProperty(k+"festivalEnabled",Boolean.toString(state.festivalEnabled));
            p.setProperty(k+"festivalStartedAt",Long.toString(state.festivalStartedAt));
            p.setProperty(k+"festivalUntil",Long.toString(state.festivalUntil));
            p.setProperty(k+"festivalAttendees",csv(state.festivalAttendees));
            p.setProperty(k+"autonomousTradeEnabled",Boolean.toString(state.autonomousTradeEnabled));
            p.setProperty(k+"physicalProductionEnabled",Boolean.toString(state.physicalProductionEnabled));
            p.setProperty(k+"pendingProduction",Boolean.toString(state.pendingProduction));
            p.setProperty(k+"pendingRecipe",state.pendingRecipe);
            p.setProperty(k+"lastProductionAt",Long.toString(state.lastProductionAt));
            p.setProperty(k+"buildSites",String.join(",",state.buildSites.keySet()));
            for(var site:state.buildSites.values()){
                String sk=k+"site."+site.project()+".";
                p.setProperty(sk+"dimension",site.dimension());
                p.setProperty(sk+"x",Integer.toString(site.x()));
                p.setProperty(sk+"y",Integer.toString(site.y()));
                p.setProperty(sk+"z",Integer.toString(site.z()));
            }
            p.setProperty(k+"builds",String.join(",",state.builds.keySet()));
            if(state.warehouse!=null){
                p.setProperty(k+"warehouse.dimension",state.warehouse.dimension());
                p.setProperty(k+"warehouse.x",Integer.toString(state.warehouse.x()));
                p.setProperty(k+"warehouse.y",Integer.toString(state.warehouse.y()));
                p.setProperty(k+"warehouse.z",Integer.toString(state.warehouse.z()));
            }
            for(var build:state.builds.values()){
                String b=k+"build."+build.project+".";
                p.setProperty(b+"dimension",build.dimension);
                p.setProperty(b+"x",Integer.toString(build.x));
                p.setProperty(b+"y",Integer.toString(build.y));
                p.setProperty(b+"z",Integer.toString(build.z));
                p.setProperty(b+"phase",build.placement.name());
                p.setProperty(b+"requestedAt",Long.toString(build.requestedAt));
            }
        }
        p.setProperty("wdPairs",csv(ledger.world().pairs().stream().map(r->r.id).toList()));
        for(var pair:ledger.world().pairs()){
            String k="wp."+pair.id+".";
            p.setProperty(k+"first",uuid(pair.first));p.setProperty(k+"second",uuid(pair.second));
            p.setProperty(k+"lastTradeAt",Long.toString(pair.lastTradeAt));
            p.setProperty(k+"lastContactAt",Long.toString(pair.lastContactAt));
            p.setProperty(k+"lastPhysicalTradeAt",Long.toString(pair.lastPhysicalTradeAt));
            p.setProperty(k+"pendingPhysical",Boolean.toString(pair.pendingPhysical));
            p.setProperty(k+"corridor",Boolean.toString(pair.corridor!=null));
            if(pair.corridor!=null){
                p.setProperty(k+"corridorCourier",uuid(pair.corridor.courier));
                p.setProperty(k+"corridorStep",Integer.toString(pair.corridor.nextStop));
                p.setProperty(k+"corridorStartedAt",Long.toString(pair.corridor.startedAt));
            }
        }
        Files.createDirectories(file.getParent());
        Path pending=file.resolveSibling(file.getFileName()+".tmp"), backup=file.resolveSibling(file.getFileName()+".bak");
        try{
            try(OutputStream out=Files.newOutputStream(pending,StandardOpenOption.CREATE,StandardOpenOption.TRUNCATE_EXISTING)){p.store(out,"Tribes of MCA politics v1");}
            try(FileChannel channel=FileChannel.open(pending,StandardOpenOption.READ)){channel.force(true);}
            if(Files.exists(file)) {
                // Valid original is never replaced with unvalidated data.
                read(file);Files.copy(file,backup,StandardCopyOption.REPLACE_EXISTING);
            }
            try{Files.move(pending,file,StandardCopyOption.REPLACE_EXISTING,StandardCopyOption.ATOMIC_MOVE);}
            catch(AtomicMoveNotSupportedException unsupported){Files.move(pending,file,StandardCopyOption.REPLACE_EXISTING);}
            ledger.clearDirty();
        }finally{Files.deleteIfExists(pending);}
    }
}
