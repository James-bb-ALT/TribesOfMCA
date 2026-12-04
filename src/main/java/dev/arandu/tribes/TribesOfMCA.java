package dev.arandu.tribes;

import dev.arandu.tribes.politics.McaCrimeBridge;
import dev.arandu.tribes.politics.McaSocialAddons;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.arguments.StringArgumentType;
import dev.arandu.tribes.politics.CommunityLedger;
import dev.arandu.tribes.politics.CommunityStore;
import dev.arandu.tribes.politics.GuardThreatTracker;
import dev.arandu.tribes.politics.CultureCatalog;
import dev.arandu.tribes.politics.CivicDevelopment;
import dev.arandu.tribes.politics.CivicProfessionAlignment;
import dev.arandu.tribes.politics.WorldDynamics;
import dev.arandu.tribes.politics.PhysicalProduction;
import dev.arandu.tribes.politics.TradeCorridor;
import dev.arandu.tribes.politics.WorksitePolicy;
import dev.arandu.tribes.politics.FestivalPolicy;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import dev.arandu.tribes.politics.CapitalJurisdictionReader;
import dev.arandu.tribes.politics.JurisdictionPolicy;
import dev.arandu.tribes.politics.CulturalDialogueCatalog;
import dev.arandu.tribes.politics.KingdomsCivicActionBridge;
import dev.arandu.tribes.politics.KingdomsPoliticalOperations;
import dev.arandu.tribes.politics.NativeDialogueResourceProbe;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import dev.arandu.tribes.politics.ShipOrigin;
import dev.arandu.tribes.politics.SeapostRegistry;
import dev.arandu.tribes.politics.SeapostReconciler;
import dev.arandu.tribes.politics.WardrobeCatalog;
import dev.arandu.tribes.politics.SocialTargetPolicy;
import dev.arandu.tribes.politics.ReleaseDoctor;
import dev.arandu.tribes.politics.OptionalConversationGuard;
import dev.arandu.tribes.politics.NativeConversationReader;
import dev.arandu.tribes.politics.NativeConversationPolicy;
import dev.arandu.tribes.politics.TownsteadWorkerBridge;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.ClickEvent;
import java.io.IOException;
import java.util.*;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.storage.LevelResource;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.living.LivingDamageEvent;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.event.level.LevelEvent;
import net.minecraftforge.event.server.ServerStartingEvent;
import net.minecraftforge.event.server.ServerStoppingEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/** Forge 1.20.1 entrypoint. Does not replace Townstead/Kingdoms/Capitals politics. */
@Mod("tribesofmca")
public final class TribesOfMCA {
    private final DwarfIntegration dwarves=new DwarfIntegration(this::ledger);
    private CommunityStore store;
    private SeapostRegistry seaposts;
    private boolean seapostFailed;
    private long lastSeapostFailure;
    private int lastSeapostScanned;
    private long lastAutomationFailure;
    private boolean unavailable;
    private long lastSaveFailure;
    // The only mob targets we clear are targets assigned by this addon, not MCA/other mod AI.
    private final Map<UUID, UUID> ourTargets = new HashMap<>();
    private final Set<UUID> pendingNonlethalDefeats = new HashSet<>();
    private final Map<UUID,CommunityLedger.Phase> phaseNotifications = new HashMap<>();
    // Non-persistent guard alerts: never carry a hostile target across worlds/restarts.
    private final GuardThreatTracker guardThreats = new GuardThreatTracker();
    private final NativeConversationPolicy nativeConversations = new NativeConversationPolicy();
    public TribesOfMCA(){
        net.minecraftforge.fml.ModLoadingContext.get().registerConfig(net.minecraftforge.fml.config.ModConfig.Type.COMMON,NewVillagerCultures.SPEC);
        dev.arandu.tribes.naval.LivingShipsConfig.register();
        net.minecraftforge.fml.ModLoadingContext.get().registerConfig(
            net.minecraftforge.fml.config.ModConfig.Type.COMMON,
            dev.arandu.tribes.config.LivingWorldConfig.SPEC,
            "tribesofmca-livingworld.toml"
        );
        dev.arandu.tribes.naval.LivingShipsEngine.bindLedgerSupplier(this::ledger);
        OriginSyncChannel.init();
        MinecraftForge.EVENT_BUS.register(new OriginSyncChannel());
        MinecraftForge.EVENT_BUS.register(new VillageSecuritySavedData.ThreatEvents());
        MinecraftForge.EVENT_BUS.register(new CulturalGearIntegration.LootEvents());
        MinecraftForge.EVENT_BUS.register(new NewVillagerCultures());
        MinecraftForge.EVENT_BUS.register(new VillageStarterAssignments());
        MinecraftForge.EVENT_BUS.register(new GuaraniVegetationCleanup());
        MinecraftForge.EVENT_BUS.register(new RegionalEncounters(this::ledger));
        MinecraftForge.EVENT_BUS.register(new WalledVillageProtection(this::ledger));
        CulturalVillageStructure.TYPES.register(FMLJavaModLoadingContext.get().getModEventBus());
        ArchitecturalBlocks.BLOCKS.register(FMLJavaModLoadingContext.get().getModEventBus());
        ArchitecturalBlocks.ITEMS.register(FMLJavaModLoadingContext.get().getModEventBus());
        ArchitecturalBlocks.CREATIVE_TABS.register(FMLJavaModLoadingContext.get().getModEventBus());
        ArchitecturalBlocks.BLOCK_ENTITIES.register(FMLJavaModLoadingContext.get().getModEventBus());
        ArchitecturalBlocks.ENTITIES.register(FMLJavaModLoadingContext.get().getModEventBus());
        FMLJavaModLoadingContext.get().getModEventBus().addListener(ArchitecturalBlocks::creative);
        FMLJavaModLoadingContext.get().getModEventBus().addListener(TribesOfMCA::ensureMcaVillagerAttackDamage);
        GuaraniSettlement.PIECES.register(FMLJavaModLoadingContext.get().getModEventBus());
        HaudenosauneeSettlement.PIECES.register(FMLJavaModLoadingContext.get().getModEventBus());
        HausaSettlement.PIECES.register(FMLJavaModLoadingContext.get().getModEventBus());
        MayaSettlement.PIECES.register(FMLJavaModLoadingContext.get().getModEventBus());
        NordicSettlement.PIECES.register(FMLJavaModLoadingContext.get().getModEventBus());
        PirateSettlement.PIECES.register(FMLJavaModLoadingContext.get().getModEventBus());
        MinecraftForge.EVENT_BUS.register(dwarves);
        MinecraftForge.EVENT_BUS.register(new DwarfTyrannyMcaBridge());
        CulturalProps.ITEMS.register(FMLJavaModLoadingContext.get().getModEventBus());
        CulturalHeadgear.ITEMS.register(FMLJavaModLoadingContext.get().getModEventBus());
        MinecraftForge.EVENT_BUS.register(this);
        MinecraftForge.EVENT_BUS.addListener((net.minecraftforge.event.AddReloadListenerEvent event) ->
            event.addListener((net.minecraft.server.packs.resources.ResourceManagerReloadListener) rm ->
                dev.arandu.tribes.living.CompatStructureRegistry.loadDatapackOverrides(rm)));
    }
    private static void ensureMcaVillagerAttackDamage(net.minecraftforge.event.entity.EntityAttributeModificationEvent event) {
        for (net.minecraft.world.entity.EntityType<? extends net.minecraft.world.entity.LivingEntity> type : event.getTypes()) {
            net.minecraft.resources.ResourceLocation id = net.minecraftforge.registries.ForgeRegistries.ENTITY_TYPES.getKey(type);
            if (id != null && "mca".equals(id.getNamespace())
                && !event.has(type, net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE)) {
                event.add(type, net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE, 2.0D);
            }
        }
    }

    private CommunityLedger ledger(){return store==null?null:store.ledger();}
    private long now(MinecraftServer server){return server.overworld().getGameTime();}

    /** Loaded managed villagers only: reflect native profession without changing it. */
    @SubscribeEvent public void onWardrobeTick(net.minecraftforge.event.entity.living.LivingEvent.LivingTickEvent event) {
        if(!(event.getEntity() instanceof Mob npc) || !(npc.level() instanceof ServerLevel)
            || npc.tickCount%200!=0 || !npc.isAlive() || npc.getTags().contains("tribes_fot_autospawn")
            || npc.getPersistentData().getString("tribes_owned_outfit").isEmpty())return;
        CommunityLedger l=ledger();if(l==null)return;
        var member=l.member(npc.getUUID());
        var community=l.membership(npc.getUUID());
        boolean leader=member!=null && member.alive && member.role==CommunityLedger.Role.CAPTAIN;
        String culture=community!=null?community.culture:npc.getPersistentData().getString("tribes_birth_culture");
        var snapshot=TownsteadWorkerBridge.inspect(npc);
        String profession=snapshot.known()?snapshot.profession():null;
        if(profession==null && !net.minecraftforge.fml.ModList.get().isLoaded("townstead")
            && npc instanceof net.minecraft.world.entity.npc.Villager villager) {
            var key=net.minecraftforge.registries.ForgeRegistries.VILLAGER_PROFESSIONS.getKey(villager.getVillagerData().getProfession());
            if(key!=null)profession=key.toString();
        }
        McaOutfitBridge.syncWardrobe(npc,culture,leader,profession);
    }

    @SubscribeEvent public void onStart(ServerStartingEvent event){
        VillagePopulationEnsurer.reset();
        store=null;seaposts=null;seapostFailed=false;unavailable=false;ourTargets.clear();pendingNonlethalDefeats.clear();phaseNotifications.clear();guardThreats.reset();nativeConversations.reset();
        try{
            var path=event.getServer().getWorldPath(LevelResource.ROOT).resolve("data").resolve("tribesofmca_politics_v1.properties");
            store=new CommunityStore(path);
            try {
                seaposts=new SeapostRegistry(path.resolveSibling("tribesofmca_seaposts_v1.properties"));
                // Repair partial two-file commits before any fresh FOT scan.
                // A community with deceased members still counts as committed.
                var repaired=SeapostReconciler.reconcile(store.ledger(),seaposts);
                if(repaired.reopened()!=0 || repaired.committed()!=0){
                    System.out.println("[TribesOfMCA] Seapost save recovery: reopened="+repaired.reopened()+" matched="+repaired.committed());
                    flush();
                }
            } catch(Exception brokenSeapostData) {
                // Fail closed: never overwrite corrupt outpost state or create duplicate NPCs.
                seapostFailed=true;seaposts=null;
                System.err.println("[TribesOfMCA] FOT seapost auto-integration disabled; file untouched: "+brokenSeapostData);
            }
            System.out.println("[TribesOfMCA] Politics loaded (Forge 1.20.1, data isolated from other addons)");
            dev.arandu.tribes.naval.TribesNavalBridge.bindLedger(store.ledger());
        }catch(Exception problem){unavailable=true;System.err.println("[TribesOfMCA] Politics disabled to preserve world: "+problem);}
    }
    @SubscribeEvent public void onStop(ServerStoppingEvent event){dev.arandu.tribes.naval.TribesNavalBridge.unbindLedger();flush();store=null;seaposts=null;unavailable=false;ourTargets.clear();pendingNonlethalDefeats.clear();phaseNotifications.clear();guardThreats.reset();nativeConversations.reset();}
    @SubscribeEvent public void onSave(LevelEvent.Save event){if(ledger()!=null)flush();}
    private void flush(){
        if(store==null)return;
        try{
            store.save();
            if(seaposts!=null)seaposts.save();
            lastSaveFailure=0;
        }catch(IOException | RuntimeException exception){
            if(System.currentTimeMillis()-lastSaveFailure>30000){System.err.println("[TribesOfMCA] Failed writing politics; retained dirty state: "+exception);lastSaveFailure=System.currentTimeMillis();}
        }
    }
    @SubscribeEvent public void onTick(TickEvent.ServerTickEvent event){
        if(event.phase!=TickEvent.Phase.END||store==null)return;
        MinecraftServer server=event.getServer();
        var l=store.ledger();long tick=now(server);
        // Pending final-damage confirmation runs every tick, not every 20 ticks.

        // Confirm actual health on the next server tick after final LivingDamageEvent.
        // This avoids premature deposition from armor/absorption/mixin interference.
        for(UUID captainId:new HashSet<>(pendingNonlethalDefeats)){
            pendingNonlethalDefeats.remove(captainId);
            for(ServerLevel level:server.getAllLevels()){
                Entity candidate=level.getEntity(captainId);
                if(candidate instanceof LivingEntity captain && captain.isAlive()){
                    if(captain.getHealth()<=Math.max(1,captain.getMaxHealth()*0.25f)+0.001f){
                        l.captainDefeated(captainId,tick);
                        if(captain instanceof ServerPlayer player)
                            player.sendSystemMessage(Component.literal("[Tribes] Voce foi deposto pelos amotinados. A tripulacao elegeu novo capitao."));
                    }
                    break;
                }
            }
        }
        if(server.getTickCount()%20!=0)return;
        observeNativeConversations(server,tick);
        l.evaluate(tick);
        if(server.getTickCount()%1200==0){l.evaluateNpcPeace(tick);l.evaluateNpcAgreements(tick);}
        guardThreats.cleanup(tick);
        // Explicit ship origins take precedence over an MCA village. A ship tag
        // is required; proximity or a lone `pmca_seapost` marker is insufficient.
        // The same ship ID in another dimension identifies a different crew.
        if(server.getTickCount()%100==0){
            dev.arandu.tribes.naval.TribesNavalBridge.flushReportsIntoLedger(l);
            // Fish of Thieves 1.20.1 seaposts generate two VANILLA traders, not MCA pirates.
            // A verified structure key plus existing merchants is mandatory for auto-crew.
            // Never replace/trade/mutate those merchants. The registry records one-time population.
            if(seaposts!=null && seaposts.enabled() && FishOfThievesSeapostBridge.dependencyLoaded()) {
                try {
                    int populated=0;
                    for(ServerPlayer observer:server.getPlayerList().getPlayers()){
                        populated+=FishOfThievesSeapostBridge.scan(observer,l,seaposts,tick);
                        if(populated>=4)break; // bounded per sweep
                    }
                    lastSeapostScanned=populated;
                    if(populated>0)flush();
                }catch(RuntimeException trouble){
                    if(System.currentTimeMillis()-lastSeapostFailure>30000){
                        System.err.println("[TribesOfMCA] FOT seapost scan skipped: "+trouble);
                        lastSeapostFailure=System.currentTimeMillis();
                    }
                }
            }
            Map<String,Set<UUID>> byShip=new LinkedHashMap<>();
            Map<String,Map<String,Set<UUID>>> byVillage=new LinkedHashMap<>();
            Set<UUID> discovered=new HashSet<>();
            for(ServerPlayer observer:server.getPlayerList().getPlayers()){
                VillagePopulationEnsurer.ensureNearPlayer(observer);
                RealShipSpawner.tickPatrolShips(observer.serverLevel());
                LivingWorldSimulateCommands.tickTravelers(observer.serverLevel());
                ServerLevel world=observer.serverLevel();
                for(Mob npc:world.getEntitiesOfClass(Mob.class,observer.getBoundingBox().inflate(48.0),
                      mob->mob.isAlive() && l.free(mob.getUUID()) && McaCultureBridge.isAdultMca(mob)
                           && McaCultureBridge.isSupported(world,mob))){
                    if(!discovered.add(npc.getUUID()))continue;
                    String culture=McaCultureBridge.supportedCulture(world,npc);
                    if(culture==null)continue;
                    String ship="tribesofmca:pirates".equals(culture)?McaCultureBridge.shipKey(world,npc):null;
                    if(ship!=null)byShip.computeIfAbsent(ship,k->new LinkedHashSet<>()).add(npc.getUUID());
                    else {
                        String village=McaCultureBridge.villageKey(world,npc);
                        if(village!=null)byVillage.computeIfAbsent(village,k->new LinkedHashMap<>())
                            .computeIfAbsent(culture,k->new LinkedHashSet<>()).add(npc.getUUID());
                    }
                }
            }
            for(var entry:byShip.entrySet())l.shipCrew(entry.getKey(),entry.getValue(),tick);
            for(var village:byVillage.entrySet())for(var group:village.getValue().entrySet())
                l.villageCrew(village.getKey(),group.getKey(),group.getValue(),tick);
        }
        // One phase notification per transition, to the actual player captain only.
        for(var crew:l.communities()){
            var previous=phaseNotifications.put(crew.id,crew.phase);
            if(previous!=null && previous!=crew.phase && crew.playerCaptain && crew.captain!=null){
                ServerPlayer captain=server.getPlayerList().getPlayer(crew.captain);
                if(captain!=null && (crew.phase==CommunityLedger.Phase.ULTIMATUM||crew.phase==CommunityLedger.Phase.REBELLION))
                    captain.sendSystemMessage(Component.literal("[Tribes] Motim: "+crew.phase+" | /tribes mutiny status | /tribes mutiny yield"));
            }
        }
        Map<UUID,Set<UUID>> loadedCivicWorkers=new LinkedHashMap<>();
        Map<UUID,Map<UUID,CivicDevelopment.Resource>> nativeJobPreferences=new LinkedHashMap<>();
        Map<UUID,Mob> civicWitnesses=new LinkedHashMap<>();
        // Only loaded, alive, idle adult MCA workers; max 24 NPCs per community.
        Map<UUID,List<Mob>> activeWorkerEntities=new LinkedHashMap<>();
        // A courier already assigned to an authorized route must not be recalled
        // to its warehouse by the ordinary civic worksite AI on the same tick.
        Set<UUID> travellingCouriers=new HashSet<>();
        for(var routePair:l.world().pairs())if(routePair.corridor!=null &&
           routePair.corridor.courier!=null && !routePair.corridor.ready())
            travellingCouriers.add(routePair.corridor.courier);
        Set<UUID> visited=new HashSet<>();
        for(ServerPlayer watcher:server.getPlayerList().getPlayers()){
            ServerLevel world=watcher.serverLevel();
            // Work only with loaded members near a player. Never modify NPCs outside our ledger.
            for(Mob npc:world.getEntitiesOfClass(Mob.class,watcher.getBoundingBox().inflate(54.0),
                     mob->l.member(mob.getUUID())!=null && mob.isAlive())){
                if(!visited.add(npc.getUUID())||McaCrimeBridge.custody(server,npc.getUUID()).blocked())continue;
                var member=l.member(npc.getUUID());var crew=l.membership(npc.getUUID());
                if(crew==null)continue;
                var townstead=TownsteadWorkerBridge.inspect(npc);
                if(member.alive && member.role==CommunityLedger.Role.CREW &&
                   member.allegiance!=CommunityLedger.Allegiance.REBEL &&
                   npc.getTarget()==null && McaCultureBridge.isAdultMca(npc) &&
                   townstead.civicWorkAllowed()){
                    loadedCivicWorkers.computeIfAbsent(crew.id,k->new LinkedHashSet<>()).add(npc.getUUID());
                    civicWitnesses.putIfAbsent(crew.id,npc);
                    CivicProfessionAlignment.specialty(townstead.profession()).ifPresent(resource ->
                        nativeJobPreferences.computeIfAbsent(crew.id,k->new LinkedHashMap<>())
                            .put(npc.getUUID(),resource));
                    var workers=activeWorkerEntities.computeIfAbsent(crew.id,k->new ArrayList<>());
                    if(workers.size()<24)workers.add(npc);
                    // 0.8.2 optional observable civic activity: an idle worker with a
                    // voluntarily bound local barrel may visit that worksite. Never
                    // override MCA navigation, player orders, guards, combat or chunks.
                    if(!travellingCouriers.contains(npc.getUUID()) && townstead.visitWorksiteAllowed() &&
                       server.getTickCount()%200==0){
                        var civicState=l.civic().state(crew.id);
                        var settlement=l.world().settlement(crew.id);
                        var wh=settlement==null?null:settlement.warehouse;
                        if(wh!=null && civicState!=null && civicState.jobs.containsKey(npc.getUUID())){
                            BlockPos workPos=new BlockPos(wh.x(),wh.y(),wh.z());
                            boolean same=world.dimension().location().toString().equals(wh.dimension());
                            boolean loaded=same&&world.hasChunkAt(workPos)&&
                                world.getBlockEntity(workPos) instanceof net.minecraft.world.level.block.entity.BarrelBlockEntity;
                            if(WorksitePolicy.shouldVisit(true,true,npc.getNavigation().isDone(),npc.getTarget()!=null,
                                member.order!=CommunityLedger.Order.NONE,same,loaded,
                                npc.distanceToSqr(workPos.getX()+0.5,workPos.getY()+0.5,workPos.getZ()+0.5))){
                                npc.getNavigation().moveTo(workPos.getX()+0.5,workPos.getY(),workPos.getZ()+0.5,0.65);
                            }
                        }
                    }
                }
                if(npc.getTags().contains("tribes_fot_outfit_pending") ||
                   (server.getTickCount()%100==0 && npc.getTags().contains("tribes_fot_outfit_applied")))
                    McaOutfitBridge.apply(npc,member.role);
                Entity captainEntity=crew.captain==null?null:world.getEntity(crew.captain);
                LivingEntity captain=captainEntity instanceof LivingEntity living && living.isAlive()?living:null;
                var sparring=l.brawl(npc.getUUID());
                Entity sparTarget=sparring==null?null:world.getEntity(sparring.other(npc.getUUID()));
                boolean validSparring=sparTarget instanceof LivingEntity living && living.isAlive()
                       && l.membership(npc.getUUID())==l.membership(sparTarget.getUUID());
                if(crew.phase==CommunityLedger.Phase.REBELLION && l.isRebel(npc.getUUID()) && captain!=null && captain!=npc){
                    double dist=npc.distanceToSqr(captain);
                    if(dist<=18*18 && (npc.getTarget()==null||
                            (captain.getUUID().equals(ourTargets.get(npc.getUUID()))&&npc.getTarget()==captain))){
                        // Preserve hostile targets chosen by other mods; do not forcibly replace them.
                        if(npc.getTarget()==null){npc.setTarget(captain);ourTargets.put(npc.getUUID(),captain.getUUID());}
                        // MCA civilians do not necessarily have a melee goal. A restrained,
                        // server-side attack ensures actual rebellion only when in melee range.
                        if(dist>3.2*3.2)npc.getNavigation().moveTo(captain,1.05);
                        else if(server.getTickCount()%40==0 && npc.getSensing().hasLineOfSight(captain))
                            npc.doHurtTarget(captain); // LivingDamageEvent clamps final damage nonlethally.
                    }
                } else if(validSparring && crew.phase!=CommunityLedger.Phase.REBELLION) {
                    LivingEntity victim=(LivingEntity)sparTarget;
                    double distance=npc.distanceToSqr(victim);
                    UUID tracked=ourTargets.get(npc.getUUID());
                    if(distance<12*12 && (npc.getTarget()==null || (victim.getUUID().equals(tracked)&&npc.getTarget()==victim))){
                        if(npc.getTarget()==null){npc.setTarget(victim);ourTargets.put(npc.getUUID(),victim.getUUID());}
                        if(distance>3.2*3.2)npc.getNavigation().moveTo(victim,1.0);
                        else if(server.getTickCount()%40==0 && npc.getSensing().hasLineOfSight(victim))
                            npc.doHurtTarget(victim);
                    }
                } else if(crew.phase!=CommunityLedger.Phase.REBELLION &&
                         (member.role==CommunityLedger.Role.GUARD || member.order==CommunityLedger.Order.GUARD) &&
                         !validSparring && defendCrew(world,npc,crew,tick)) {
                    // Guard had a confirmed, loaded recent monster attacker; chase or counterattack.
                } else {
                    UUID tracked=ourTargets.remove(npc.getUUID());
                    if(tracked!=null && npc.getTarget()!=null && tracked.equals(npc.getTarget().getUUID()))
                        npc.setTarget(null);
                    if(crew.playerCaptain && captain instanceof ServerPlayer player && member.allegiance!=CommunityLedger.Allegiance.REBEL){
                        double dist=npc.distanceToSqr(captain);
                        if(member.order==CommunityLedger.Order.FOLLOW && dist>36 && dist<2500)
                            npc.getNavigation().moveTo(player,1.05);
                        else if(member.order==CommunityLedger.Order.GUARD && dist>100 && dist<2500)
                            npc.getNavigation().moveTo(player,1.1);
                        else if(member.order==CommunityLedger.Order.HOLD) npc.getNavigation().stop();
                        else if(member.order==CommunityLedger.Order.RETREAT){
                            if(dist>64 && dist<2500)npc.getNavigation().moveTo(player,1.25);
                            else if(dist<=64)npc.getNavigation().stop();
                        }
                    }
                }
            }
        }
        // 0.7.0: civic work uses ONLY live, loaded adult MCA civilians near players.
        // At most one 1200-tick production cycle per active community; no offline
        // catch-up, no physical item duplication or automatic block placement.
        for(var civicEntry:loadedCivicWorkers.entrySet()){
            l.civicAutoAssign(civicEntry.getKey(),civicEntry.getValue(),
                nativeJobPreferences.getOrDefault(civicEntry.getKey(),Map.of()),tick);
            CivicDevelopment.Project completed=l.civicWork(civicEntry.getKey(),civicEntry.getValue(),tick);
            // Only actively loaded communities participate; one event per in-game day.
            var happening=l.world().event(l,civicEntry.getKey(),tick,true);
            if(happening!=null){
                var village=l.community(civicEntry.getKey());
                if(village!=null && village.playerCaptain && village.captain!=null){
                    var leader=server.getPlayerList().getPlayer(village.captain);
                    if(leader!=null)leader.sendSystemMessage(Component.literal(
                        "[Tribes] Evento " + happening.event() + " | +" + happening.quantity() +
                        " " + happening.resource() + " (pontos civicos)"));
                }
            }
            if(completed!=null){
                var city=l.community(civicEntry.getKey());
                if(city!=null && city.playerCaptain && city.captain!=null){
                    ServerPlayer chief=server.getPlayerList().getPlayer(city.captain);
                    if(chief!=null)chief.sendSystemMessage(Component.literal(
                       "[Tribes] Projeto civico concluido: "+completed.label()+
                       " | a construcao fisica pode ser colocada por /place template (OP)."));
                }
            }
        }
        // 0.9.5: public festival gatherings are opt-in and use ONLY already
        // loaded, idle adult MCA workers. No changed NPC professions, spawns,
        // vanilla inventories or independent chunk loading.
        if(server.getTickCount()%200==0)processFestivalGatherings(l,activeWorkerEntities,tick);
        // 0.8.0 proximity-gated world economy. Neither chunks nor NPCs are spawned here.
        // NPC contact never grants a treaty; actual stock exchange requires a prior
        // bilateral cultural exchange/positive relation. Bounded to eight pairs.
        if(server.getTickCount()%1200==0 && civicWitnesses.size()>1){
            // Hard cap for servers with many active NPC communities.
            List<Map.Entry<UUID,Mob>> present=civicWitnesses.entrySet().stream().limit(48).toList();
            int pairs=0;
            for(int i=0;i<present.size() && pairs<8;i++)for(int j=i+1;j<present.size() && pairs<8;j++){
                var first=present.get(i);
                var second=present.get(j);
                if(first.getValue().level()!=second.getValue().level() ||
                   first.getValue().distanceToSqr(second.getValue())>24*24)continue;
                pairs++;
                l.world().contact(l,first.getKey(),second.getKey(),tick);
                l.world().trade(l,first.getKey(),second.getKey(),tick);
            }
        }
        // 0.9.0: two opt-in, bounded automation passes. Neither forces chunks nor
        // modifies inventories/governments without explicit operator authorization.
        // 0.9.4: a courier follows loaded checkpoints, without teleportation,
        // chunk tickets, or transferring items during the journey.
        if(server.getTickCount()%200==0 && !activeWorkerEntities.isEmpty())
            runCorridorNavigation(activeWorkerEntities,tick);
        if(server.getTickCount()%1200==0 && !activeWorkerEntities.isEmpty()){
            try{
                runWarehouseProduction(activeWorkerEntities,tick);
                runAutonomousPhysicalBarter(activeWorkerEntities,tick);
                runApprovedCivicConstruction(activeWorkerEntities,tick);
            }catch(RuntimeException | IOException error){
                if(System.currentTimeMillis()-lastAutomationFailure>30000){
                    System.err.println("[TribesOfMCA] Autonomous operation stopped; inspect PENDING records before retry: "+error);
                    lastAutomationFailure=System.currentTimeMillis();
                }
            }
        }
        // Rumor transport: only loaded, visible crew members within 6 blocks,
        // and only authentic ledger event UUIDs. One transfer per pair per five seconds.
        if(server.getTickCount()%100==0){
            Map<String, List<Mob>> nearby=new HashMap<>();
            Set<UUID> observed=new HashSet<>();
            for(ServerPlayer watcher:server.getPlayerList().getPlayers()){
                ServerLevel world=watcher.serverLevel();
                for(Mob npc:world.getEntitiesOfClass(Mob.class,watcher.getBoundingBox().inflate(32),
                    e->e.isAlive() && l.member(e.getUUID())!=null && McaCultureBridge.isMca(e))){
                    if(!observed.add(npc.getUUID()))continue;
                    var community=l.membership(npc.getUUID());
                    if(community!=null)nearby.computeIfAbsent(world.dimension().location()+"/"+community.id,k->new ArrayList<>()).add(npc);
                }
            }
            for(var pair:nearby.entrySet()){
                List<Mob> group=pair.getValue().stream().limit(16).toList();
                if(group.isEmpty())continue;
                var community=l.membership(group.get(0).getUUID());
                if(community==null)continue;
                int transmissions=0;
                for(int i=0;i<group.size() && transmissions<16;i++){
                    Mob speaker=group.get(i);
                    var knows=l.member(speaker.getUUID());
                    if(knows==null || knows.knowledge.isEmpty())continue;
                    for(int j=0;j<group.size() && transmissions<16;j++){
                        if(i==j || speaker.level()!=group.get(j).level() || speaker.distanceToSqr(group.get(j))>36)continue;
                        for(UUID eventId:knows.knowledge){
                            if(l.shareRumor(speaker.getUUID(),group.get(j).getUUID(),eventId,tick)){
                                transmissions++;break;
                            }
                        }
                    }
                }
                // Eligible adult crew members may provoke once per 120-second social cooldown.
                // Four attempted meetings max per loaded community per 5-second sweep.
                if(community.phase!=CommunityLedger.Phase.REBELLION && community.phase!=CommunityLedger.Phase.ULTIMATUM){
                    int meetings=0;
                    for(int i=0;i<group.size() && meetings<4;i++){
                        Mob initiator=group.get(i);
                        if(!McaCultureBridge.isAdultMca(initiator)||initiator.getTarget()!=null)continue;
                        for(int j=i+1;j<group.size() && meetings<4;j++){
                            Mob other=group.get(j);
                            if(!McaCultureBridge.isAdultMca(other)||other.getTarget()!=null||initiator.level()!=other.level()
                               ||initiator.distanceToSqr(other)>4*4||!initiator.getSensing().hasLineOfSight(other))continue;
                            var a=l.member(initiator.getUUID());var b=l.member(other.getUUID());
                            if(a==null||b==null||tick<a.socialCooldownUntil||tick<b.socialCooldownUntil)continue;
                            if(l.brawl(a.id)!=null||l.brawl(b.id)!=null)continue;
                            l.tryProvocation(a.id,b.id,tick,java.util.concurrent.ThreadLocalRandom.current().nextDouble());
                            meetings++;
                        }
                    }
                }
            }
        }
        if(server.getTickCount()%200==0 && l.isDirty())flush();
    }
    /** Defensive orders are reactive only: guard pirates attack a live nearby monster
     * observed harming their own community. Player and neutral NPC targets are excluded.
     * This does not override target goals owned by other mods.
     */
    private boolean defendCrew(ServerLevel world, Mob guard, CommunityLedger.Community crew,long tick){
        if(guard.getTarget()!=null && !Objects.equals(ourTargets.get(guard.getUUID()),guard.getTarget().getUUID()))
            return false;
        UUID attackerId=guardThreats.recentAttacker(crew.id,world.dimension().location().toString(),tick,
            id->{Entity e=world.getEntity(id);return e instanceof Monster m && m.isAlive()
                 && guard.distanceToSqr(m)<=16*16;});
        if(attackerId==null)return false;
        Entity threat=world.getEntity(attackerId);
        if(!(threat instanceof Monster monster) || !monster.isAlive())return false;
        double dist=guard.distanceToSqr(monster);
        if(dist>16*16)return false;
        if(guard.getTarget()==null){guard.setTarget(monster);ourTargets.put(guard.getUUID(),monster.getUUID());}
        if(dist>3.2*3.2)guard.getNavigation().moveTo(monster,1.12);
        else if(tick%40==0 && guard.getSensing().hasLineOfSight(monster))guard.doHurtTarget(monster);
        return true;
    }
    @SubscribeEvent public void onHurt(LivingHurtEvent event){
        var l=ledger();if(l==null||!(event.getEntity().level() instanceof ServerLevel level))return;
        UUID victim=event.getEntity().getUUID();
        Entity attacker=event.getSource().getEntity();
        if(attacker==null||attacker.getUUID().equals(victim))return;
        UUID attackerId=attacker.getUUID();
        if(l.protectedDeparture(attackerId,victim,level.getGameTime())){
            event.setAmount(0); // former captain gets 60 seconds safe passage from prior crew
            return;
        }
        if(l.member(victim)==null)return;
        // 0.5.0: real player hits reduce an individual pirate's trust; damage callbacks
        // within the same one-second window are deduplicated by the social ledger.
        if(attacker instanceof ServerPlayer player && event.getAmount()>0)
            l.playerAttackedMember(player.getUUID(),victim,level.getGameTime());
        // A guard may react only if a MONSTER struck a pirate from this community.
        // This signal is intentionally transient and never targets non-monsters.
        if(attacker instanceof Monster && event.getAmount()>0){
            var attackedCrew=l.membership(victim);
            if(attackedCrew!=null)guardThreats.report(attackedCrew.id,attackerId,victim,
                level.dimension().location().toString(),level.getGameTime());
        }
        var activeBrawl=l.brawl(victim);
        if(activeBrawl!=null && attackerId.equals(activeBrawl.other(victim)))return;
        l.foreignAssault(attackerId,victim,level.getGameTime());
        List<UUID> witnesses=level.getEntitiesOfClass(Mob.class,event.getEntity().getBoundingBox().inflate(16.0),
                      m->l.member(m.getUUID())!=null).stream().map(Entity::getUUID).toList();
        l.assault(victim,attackerId,witnesses,level.getGameTime());
    }
    /** LivingDamageEvent happens after armor, potions and absorption reductions.
     * The final damage can be clamped safely here instead of at LivingHurtEvent.
     * NOTE: other mods may apply damage outside this pipeline; this needs in-game QA.
     */
    @SubscribeEvent public void onFinalDamage(LivingDamageEvent event){
        var l=ledger();if(l==null||!(event.getEntity().level() instanceof ServerLevel))return;
        Entity attacker=event.getSource().getEntity();if(attacker==null)return;
        UUID victim=event.getEntity().getUUID(), aggressor=attacker.getUUID();
        if(l.protectedDeparture(aggressor,victim,((ServerLevel)event.getEntity().level()).getGameTime())){
            event.setAmount(0);return;
        }
        if(!l.internalConflict(aggressor,victim))return;
        float amount=event.getAmount();
        float safe=CommunityLedger.nonlethalDamage(event.getEntity().getHealth(),event.getEntity().getMaxHealth(),amount);
        if(safe<amount){
            var brawl=l.brawl(aggressor);
            if(brawl!=null && victim.equals(brawl.other(aggressor)))l.endBrawl(aggressor,((ServerLevel)event.getEntity().level()).getGameTime(),"HEALTH_FLOOR");
            if(l.isRebelAttackingCaptain(aggressor,victim))pendingNonlethalDefeats.add(victim);
            event.setAmount(Math.max(0,safe));
        }
    }
    @SubscribeEvent public void onDeath(LivingDeathEvent event){
        var l=ledger();if(l==null||!(event.getEntity().level() instanceof ServerLevel level))return;
        Entity killer=event.getSource().getEntity();
        long tick=level.getGameTime();
        l.death(event.getEntity().getUUID(),killer==null?null:killer.getUUID(),tick);
        if(event.getEntity() instanceof ServerPlayer)l.playerCaptainDied(event.getEntity().getUUID(),killer==null?null:killer.getUUID(),tick);
    }

    private void ok(CommandSourceStack src,String msg){src.sendSuccess(()->Component.literal("[Tribes] "+msg),false);}
    private int err(CommandSourceStack src,String msg){src.sendFailure(Component.literal("[Tribes] "+msg));return 0;}
    private int guard(CommandSourceStack src, java.util.function.Function<ServerPlayer,Integer> action){
        if(unavailable||ledger()==null)return err(src,"Motor politico indisponivel. Confira latest.log; os dados foram preservados.");
        try{return action.apply(src.getPlayerOrException());}
        catch(com.mojang.brigadier.exceptions.CommandSyntaxException notPlayer){return err(src,"Comando exclusivo de jogador.");}
        catch(IllegalArgumentException | IllegalStateException failure){return err(src,failure.getMessage());}
    }
    private List<Mob> culturalMembers(ServerPlayer player,double radius,boolean onlyFree){
        var level=player.serverLevel();var l=ledger();
        var list=level.getEntitiesOfClass(Mob.class,player.getBoundingBox().inflate(radius),
            e->e.isAlive() && e.distanceToSqr(player)<=radius*radius
               && McaCultureBridge.isSupported(level,e) && !McaCrimeBridge.custody(player.getServer(),e.getUUID()).blocked() && (!onlyFree||l.free(e.getUUID())));
        list.sort(Comparator.comparingDouble(e->e.distanceToSqr(player)));return list;
    }
    /** Pirate-only operations are isolated to FOT ship diagnostics and registration. */
    private List<Mob> pirates(ServerPlayer player,double radius,boolean onlyFree){
        var level=player.serverLevel();var l=ledger();
        var list=level.getEntitiesOfClass(Mob.class,player.getBoundingBox().inflate(radius),
           e->e.isAlive() && e.distanceToSqr(player)<=radius*radius && McaCultureBridge.isPirate(level,e) && (!onlyFree || l.free(e.getUUID())));
        list.sort(Comparator.comparingDouble(e->e.distanceToSqr(player)));return list;
    }

    /** Read only Conversations' authentic session outcomes. No spoofed MCA
     * hearts, no alteration of its GUI, and no remote/unloaded NPC mutations.
     * Every 20 ticks; only incremental substantive native replies can count.
     */
    private void observeNativeConversations(MinecraftServer server,long tick){
        if(!net.minecraftforge.fml.ModList.get().isLoaded("mcaconversations"))return;
        if(server.getTickCount()%1200==0)nativeConversations.prune(tick);
        for(ServerPlayer player:server.getPlayerList().getPlayers()){
            var snapshot=NativeConversationReader.read(player.getUUID());
            if(snapshot.isEmpty())continue;
            var interaction=snapshot.get();
            if(!nativeConversations.consume(interaction,tick))continue;
            Entity entity=player.serverLevel().getEntity(interaction.villagerId());
            if(!(entity instanceof Mob npc)||!npc.isAlive()||
                    player.distanceToSqr(npc)>256||!McaCultureBridge.isAdultMca(npc)||
                    !McaCultureBridge.isSupported(player.serverLevel(),npc)||
                    ledger().membership(npc.getUUID())==null)continue;
            // The MCA-native engine already enforces its own hearts/affection.
            // Tribes only updates its own bounded social bond and resentment.
            ledger().nativeConversation(player.getUUID(),npc.getUUID(),interaction.outcome(),tick);
        }
    }
    private int townsteadInspect(ServerPlayer player){
        var src=player.createCommandSourceStack();
        var nearby=player.serverLevel().getEntitiesOfClass(Mob.class,player.getBoundingBox().inflate(16),
            McaCultureBridge::isMca);
        if(nearby.isEmpty())return err(src,"Nenhum aldeao MCA em 16 blocos.");
        nearby.sort(Comparator.comparingDouble(e->e.distanceToSqr(player)));
        Mob npc=nearby.get(0);
        String townstead=McaCultureBridge.culture(player.serverLevel(),npc);
        String recognized=McaCultureBridge.supportedCulture(player.serverLevel(),npc);
        String village=McaCultureBridge.villageKey(player.serverLevel(),npc);
        var worker=TownsteadWorkerBridge.inspect(npc);
        var member=ledger().membership(npc.getUUID());
        ok(src,"Townstead 0.8 / MCA | aldeao="+npc.getName().getString()+
            " | cultura="+Objects.toString(townstead,"nao atribuida")+
            " | reconhecida="+Objects.toString(recognized,"nao")+
            " | vila="+Objects.toString(village,"sem vila no raio de 64 blocos")+
            " | comunidade Tribes="+(member==null?"nao cadastrada":member.id)+
            " | profissao Townstead="+(worker.known()?worker.profession():"indisponivel")+
            " | necessidades="+(worker.known()?(worker.collapsed()?"colapsado (sem trabalho civico)":"ativo"):"API indisponivel"));
        return 1;
    }
    /** Social actions do not override MCA Conversations' own GUI / chat packets.
     * They are server-side explicit commands against a loaded adult MCA pirate.
     */
    private Mob nearestSocialMember(ServerPlayer player){
        return culturalMembers(player,8,false).stream()
            .filter(npc->McaCultureBridge.isAdultMca(npc))
            .filter(npc->{var m=ledger().member(npc.getUUID());return m!=null&&m.alive;})
            .filter(npc->npc.getTarget()==null && player.hasLineOfSight(npc))
            .findFirst().orElse(null);
    }
    /** Never race MCA Conversations 1.8.0 for the same villager's social state.
     * An installed but incompatible optional API is treated as unavailable
     * rather than letting two separate dialogue systems modify the NPC.
     */
    private OptionalConversationGuard.Status conversationsState(UUID villager){
        return OptionalConversationGuard.inspect(net.minecraftforge.fml.ModList.get().isLoaded("mcaconversations"),villager);
    }
    private boolean conversationBusy(ServerPlayer player,Mob npc){
        var status=conversationsState(npc.getUUID());
        if(status.canInteract())return false;
        err(player.createCommandSourceStack(),status==OptionalConversationGuard.Status.ACTIVE
            ?"O morador ja participa de uma conversa MCA. Encerre-a antes de usar os dialogos Tribes."
            :"MCA Conversations instalado, mas a API de sessoes nao esta disponivel. Nenhum estado social foi alterado.");
        return true;
    }
    /** A Minecraft chat control with server-verified target UUID, not a substituted MCA GUI. */
    private int socialMenu(ServerPlayer player){
        Mob npc=nearestSocialMember(player);
        if(npc==null)return err(player.createCommandSourceStack(),"Nenhum morador adulto disponível em 8 blocos.");
        if(conversationBusy(player,npc))return 0;
        player.sendSystemMessage(Component.literal("[Tribes] "+npc.getName().getString()+" | Selecione uma interação:"));
        for(CommunityLedger.SocialAction action:CommunityLedger.SocialAction.values()){
            String command="/tribes social choose "+npc.getUUID()+" "+action.name().toLowerCase(Locale.ROOT);
            Component item=Component.literal("[ ").append(Component.translatable("message.tribesofmca.ui."+action.name().toLowerCase(Locale.ROOT))).append(" ]")
                .withStyle(style->style.withColor(ChatFormatting.AQUA)
                    .withClickEvent(new ClickEvent(ClickEvent.Action.RUN_COMMAND,command)));
            player.sendSystemMessage(item);
        }
        return 1;
    }
    /** 0.9.1 additive cultural prompts. Reuses the existing authenticated Tribes
     * social system, rather than editing MCA Conversations native sessions. */
    /** True server resource-index diagnostic, not proof that the GUI links the
     * questions into its root category. The optional pack is disabled by default. */
    private int nativeDialogueStatus(ServerPlayer player){
        var report=NativeDialogueResourceProbe.inspect(player.getServer().getResourceManager());
        var source=player.createCommandSourceStack();
        ok(source,"MCA Conversations native JSON | API="+report.apiAvailable()+
            " | index="+report.indexLoaded()+" | perguntas="+report.questions()+"/6"+
            " | respostas="+report.answers()+"/18 | fatal="+report.fatal());
        for(String missing:report.missing().stream().limit(24).toList())ok(source,"Nao indexado: "+missing);
        ok(source,"Este comando valida recursos carregados, NAO comprova presenca de botoes no menu MCA.");
        return 1;
    }
    private int culturalTopics(ServerPlayer player){
        var npc=nearestSocialMember(player);
        if(npc==null)return err(player.createCommandSourceStack(),"Nenhum morador adulto de comunidade em ate 8 blocos.");
        if(conversationBusy(player,npc))return 0;
        var community=ledger().membership(npc.getUUID());
        if(community==null)return err(player.createCommandSourceStack(),"Morador ainda nao vinculado a comunidade.");
        ok(player.createCommandSourceStack(),"[Tribes] Assuntos de "+npc.getName().getString()+
            " | cultura="+community.culture+" | estas opcoes usam a conversa Tribes, sem alterar a GUI MCA Conversations:");
        var opinion=McaSocialAddons.opinion(player.getServer(),player.getUUID(),npc);
        if(opinion.isPresent())player.sendSystemMessage(Component.translatable("message.tribesofmca.reputation.known",opinion.getAsInt()));
        for(var topic:CulturalDialogueCatalog.topics(community.culture)){
            String cmd="/tribes social topic "+npc.getUUID()+" "+topic.id();
            Component label=Component.literal("[ ").append(Component.translatable(CulturalDialogueCatalog.key(community.culture,topic.id())))
                .append(" ]").withStyle(style->style.withColor(ChatFormatting.AQUA)
                    .withClickEvent(new ClickEvent(ClickEvent.Action.RUN_COMMAND,cmd)));
            player.sendSystemMessage(label);
        }
        return 1;
    }
    private int culturalTopic(ServerPlayer player,UUID target,String topic){
        var community=ledger().membership(target);
        if(community==null)return err(player.createCommandSourceStack(),"NPC sem comunidade Tribes.");
        var entry=CulturalDialogueCatalog.resolve(community.culture,topic);
        if(entry.isEmpty())return err(player.createCommandSourceStack(),"Tema nao reconhecido para esta cultura.");
        int result=socialChoose(player,target,entry.get().action()); // range, LOS, combat, adult, session and cooldown
        if(result==1) {
            player.sendSystemMessage(Component.translatable(CulturalDialogueCatalog.key(community.culture,topic)+".reply"));
            var npc=player.serverLevel().getEntity(target);
            if(npc!=null)McaSocialAddons.conversation(player,npc);
        }
        return result;
    }
    private int socialChoose(ServerPlayer player,UUID target,CommunityLedger.SocialAction action){
        Entity entity=player.serverLevel().getEntity(target);
        if(!(entity instanceof Mob npc))return err(player.createCommandSourceStack(),"Morador não encontrado nesta dimensão.");
        var member=ledger().member(target);
        boolean allowed=SocialTargetPolicy.eligible(target,npc.getUUID(),npc.level().dimension().location().toString(),
            player.level().dimension().location().toString(),player.distanceToSqr(npc),npc.isAlive(),
            McaCultureBridge.isAdultMca(npc),member!=null && member.alive && ledger().membership(target)!=null,
            npc.getTarget()!=null);
        if(McaCrimeBridge.custody(player.getServer(),npc.getUUID()).blocked())return err(player.createCommandSourceStack(),"MCA Crime: morador em custodia ou API indisponivel.");
        if(!allowed || !player.hasLineOfSight(npc))return err(player.createCommandSourceStack(),"Morador fora de alcance, sem linha de visao, em combate ou não autorizado.");
        if(conversationBusy(player,npc))return 0;
        return socialTalkWith(player,npc,action);
    }
    private int wardrobeStatus(ServerPlayer player){
        int loaded=McaOutfitBridge.registeredCount();
        ok(player.createCommandSourceStack(),"MCA clothing registry: "+(loaded<0?"indisponível":loaded+"/"+WardrobeCatalog.REGISTERED_OUTFITS+" roupas Tribes reconhecidas")+
            " | verifique roupas, client reload e latest.log se diferente do esperado.");
        return 1;
    }
    private int wardrobeApply(ServerPlayer player,WardrobeCatalog.Variant variant){
        if(!player.hasPermissions(2))return err(player.createCommandSourceStack(),"Alteração de vestuário exige OP nível 2.");
        var found=culturalMembers(player,8,false).stream().filter(McaCultureBridge::isAdultMca).findFirst();
        if(found.isEmpty())return err(player.createCommandSourceStack(),"Aproxime-se de um morador MCA adulto de uma das seis culturas.");
        Mob npc=found.get();
        String culture=McaCultureBridge.supportedCulture(player.serverLevel(),npc);
        if("tribesofmca:pirates".equals(culture))return err(player.createCommandSourceStack(),
            "Piratas possuem roupas por cargo; este comando é para as outras cinco culturas.");
        boolean success=McaOutfitBridge.applyCultural(npc,culture,variant);
        if(!success)return err(player.createCommandSourceStack(),"MCA não registrou a textura, ou a roupa está bloqueada. Nenhuma roupa foi alterada.");
        ok(player.createCommandSourceStack(),"Vestuário cultural "+variant.name()+" aplicado a "+npc.getName().getString()+" ("+culture+").");
        return 1;
    }
    /** OP-only wearable on a nearby MCA adult; never overwrite someone else's
     * armor or mutate MCA outfit and custom-clothing lock state. */
    private int wardrobeHeadgear(ServerPlayer player,boolean remove){
        if(!player.hasPermissions(2))return err(player.createCommandSourceStack(),"Acessorios exigem OP nivel 2.");
        var npc=culturalMembers(player,8,false).stream().filter(McaCultureBridge::isAdultMca).findFirst();
        if(npc.isEmpty())return err(player.createCommandSourceStack(),"Nenhum morador MCA adulto desta cultura a ate 8 blocos.");
        var c=ledger().membership(npc.get().getUUID());
        if(c==null)return err(player.createCommandSourceStack(),"Morador sem vinculo valido no Tribes.");
        boolean updated=remove?McaHeadgearBridge.unequip(npc.get()):McaHeadgearBridge.equip(npc.get(),c.culture);
        if(!updated)return err(player.createCommandSourceStack(),
            "Operacao bloqueada: slot de cabeca ocupado, equipamento nao pertence ao Tribes ou item indisponivel.");
        ok(player.createCommandSourceStack(),"Acessorio cultural "+(remove?"retirado":"equipado")+
            " em "+npc.get().getName().getString()+" ("+c.culture+").");return 1;
    }
    private int socialStatus(ServerPlayer player){
        Mob npc=nearestSocialMember(player);var src=player.createCommandSourceStack();
        if(npc==null)return err(src,"Nao ha aldeao MCA adulto de uma das seis culturas, em comunidade e fora de combate, a menos de 8 blocos.");
        var l=ledger();var m=l.member(npc.getUUID());var c=l.membership(npc.getUUID());
        var relation=l.socialBond(npc.getUUID(),player.getUUID());
        Integer hearts=McaCultureBridge.knownHearts(npc,player);
        ok(src,"Aldeao="+npc.getName().getString()+" | cultura="+c.culture+" | cargo="+CultureCatalog.role(c.culture,m.role)+" | fase="+c.phase+
          " | ressentimento="+m.resentment+" | lealdade="+m.loyalty+
          " | confianca="+(relation==null?0:relation.trust)+
          " | hearts MCA="+(hearts==null?"desconhecido":hearts)+
          " | personalidade="+Objects.toString(McaCultureBridge.personality(npc),"indisponivel"));
        return 1;
    }
    private int socialTalk(ServerPlayer player,CommunityLedger.SocialAction action){
        Mob npc=nearestSocialMember(player);var src=player.createCommandSourceStack();
        if(npc==null)return err(src,"Aproxime-se de um aldeao MCA adulto de qualquer comunidade Tribes, fora de combate (8 blocos).");
        return socialTalkWith(player,npc,action);
    }
    private int socialTalkWith(ServerPlayer player,Mob npc,CommunityLedger.SocialAction action){
        var src=player.createCommandSourceStack();
        if(conversationBusy(player,npc))return 0;
        Integer hearts=McaCultureBridge.knownHearts(npc,player);
        var outcome=ledger().talk(player.getUUID(),npc.getUUID(),action,now(player.getServer()),hearts,McaCultureBridge.personality(npc));
        flush();
        player.sendSystemMessage(Component.literal("[Tribes] "+npc.getName().getString()+": ")
            .append(Component.translatable("message.tribesofmca.social."+
                ("tribesofmca:pirates".equals(ledger().membership(npc.getUUID()).culture)?"pirates.":"")+outcome.reaction())));
        ok(src,"Confianca="+outcome.trust()+" | ressentimento="+outcome.resentment()+
            " | lealdade="+outcome.loyalty()+" | fase="+outcome.phase());
        return 1;
    }
    private int socialRumors(ServerPlayer player){
        Mob npc=nearestSocialMember(player);var src=player.createCommandSourceStack();
        if(npc==null)return err(src,"Nenhum aldeao MCA adulto de comunidade a menos de 8 blocos e fora de combate.");
        var news=ledger().knownRumors(npc.getUUID(),5);
        ok(src,npc.getName().getString()+" conhece "+news.size()+" evento(s) registrado(s) na memoria da tripulacao.");
        for(var event:news){
            ok(src,"Rumor ["+event.type+"] motivo="+event.cause+" | tick="+event.tick+
                " | testemunho="+event.id.toString().substring(0,8));
        }
        if(news.isEmpty())ok(src,"Nenhum fato testemunhado no historico recente; rumores nao sao inventados.");
        return 1;
    }
    private int shipInspect(ServerPlayer player){
        var level=player.serverLevel();
        var near=pirates(player,14,false);
        if(near.isEmpty())return err(player.createCommandSourceStack(),"Nenhum pirata MCA a menos de 14 blocos.");
        Mob closest=near.get(0);
        String key=McaCultureBridge.shipKey(level,closest);
        var crew=ledger().membership(closest.getUUID());
        if(key==null){
            String raw=ShipOrigin.tag(closest.getTags());
            ok(player.createCommandSourceStack(),"Pirata "+closest.getName().getString()+
                " | navio nao identificado (pmca_origin_* ausente/ambiguo) | crew="+(crew==null?"livre":crew.id));
            return 1;
        }
        ok(player.createCommandSourceStack(),"Navio "+key+" | pirata="+closest.getName().getString()+
            " | crew="+(crew==null?"ainda nao criada (precisa de 2 piratas livres adultos)":crew.id+
            " | membros="+crew.members.size()+" | capitao="+crew.captain));
        return 1;
    }

    /** Explicit OP-only recovery for modded seapost ships without native origin tags.
     * Requires two FREE adult MCA pirates. No village metadata or foreign NBT is touched.
     */
    private int shipRegister(ServerPlayer player,String shipId){
        if(!player.hasPermissions(2))return err(player.createCommandSourceStack(),"Exige OP nivel 2.");
        String tag=ShipOrigin.newTag(shipId);
        var level=player.serverLevel();var core=ledger();
        var candidates=pirates(player,12,true).stream().filter(McaCultureBridge::isAdultMca).toList();
        List<Mob> eligible=new ArrayList<>();
        for(Mob npc:candidates){
            String present=ShipOrigin.tag(npc.getTags());
            if(present==null && npc.getTags().stream().anyMatch(t->t.regionMatches(true,0,ShipOrigin.PREFIX,0,ShipOrigin.PREFIX.length())))continue;
            if(present==null || present.equals(tag))eligible.add(npc);
        }
        if(eligible.size()<2)return err(player.createCommandSourceStack(),"Necessarios 2 piratas MCA adultos livres a ate 12 blocos, sem outro ID de navio.");
        String key=ShipOrigin.key(level.dimension().location().toString(),List.of(tag));
        if(key==null)return err(player.createCommandSourceStack(),"Dimensao/ID de navio invalido.");
        // Ensure every NPC can accept the tag before altering the ledger.
        // Scoreboard tags have a hard entity limit. Never leave a half-tagged crew.
        for(Mob npc:eligible)if(!npc.getTags().contains(tag) && npc.getTags().size()>=1024)
            return err(player.createCommandSourceStack(),"Limite de tags atingido em um NPC; nada alterado.");
        List<Mob> newlyTagged=new ArrayList<>();
        for(Mob npc:eligible){
            if(npc.getTags().contains(tag))continue;
            if(!npc.addTag(tag)){
                for(Mob revert:newlyTagged)revert.removeTag(tag);
                return err(player.createCommandSourceStack(),"Falha ao escrever tags; modificacoes revertidas.");
            }
            newlyTagged.add(npc);
        }
        CommunityLedger.Community crew;
        try{
            crew=core.shipCrew(key,eligible.stream().map(Entity::getUUID).toList(),now(player.getServer()));
        }catch(RuntimeException failure){
            for(Mob revert:newlyTagged)revert.removeTag(tag);
            throw failure;
        }
        if(crew==null){
            for(Mob revert:newlyTagged)revert.removeTag(tag);
            return err(player.createCommandSourceStack(),"Nao foi possivel iniciar tripulacao; tags revertidas.");
        }
        flush();
        ok(player.createCommandSourceStack(),"Navio vinculado: "+key+" | crew="+crew.id+" | membros="+crew.members.size());
        return 1;
    }

    private int seapostStatus(ServerPlayer player){
        var src=player.createCommandSourceStack();
        if(seaposts==null)return err(src,"Integração Fish of Thieves indisponivel: estado de seapost corrompido ou não carregado.");
        ok(src,"FishOfThieves instalado="+FishOfThievesSeapostBridge.dependencyLoaded()+
            " | autospawn="+seaposts.enabled()+" | postos registrados="+seaposts.count()+
            " | novas tripulações no ultimo scan="+lastSeapostScanned);
        ok(src,"Somente postos fishofthieves:seapost reais com comerciantes vanilla originais; jamais substitui comerciantes.");
        return 1;
    }
    private int seapostToggle(ServerPlayer player,boolean enabled){
        if(!player.hasPermissions(2))return err(player.createCommandSourceStack(),"Exige OP nivel 2");
        if(seaposts==null)return err(player.createCommandSourceStack(),"Registro de seapost indisponivel; dados preservados.");
        seaposts.enabled(enabled);flush();
        ok(player.createCommandSourceStack(),"FishOfThieves autospawn="+enabled);return 1;
    }
    private int seapostScan(ServerPlayer player){
        if(!player.hasPermissions(2))return err(player.createCommandSourceStack(),"Exige OP nivel 2");
        if(seaposts==null || !FishOfThievesSeapostBridge.dependencyLoaded())
            return err(player.createCommandSourceStack(),"Fish of Thieves ausente ou registro de seapost indisponivel.");
        int created=FishOfThievesSeapostBridge.scanHere(player,ledger(),seaposts,now(player.getServer()));
        flush();ok(player.createCommandSourceStack(),"Postos completados neste scan="+created+
            " | total persistido="+seaposts.count()+". O jogador deve estar dentro do posto fishofthieves:seapost.");return 1;
    }

    private int village(ServerPlayer player){
        var level=player.serverLevel();
        var nearby=culturalMembers(player,18,false);
        if(nearby.isEmpty())return err(player.createCommandSourceStack(),"Nenhum aldeao MCA das seis culturas perto de voce.");
        Mob closest=nearby.get(0);
        String village=McaCultureBridge.villageKey(level,closest);
        String culture=McaCultureBridge.supportedCulture(level,closest);
        if(village==null||culture==null)return err(player.createCommandSourceStack(),"Aldeao sem vila/cultura MCA valida. Use /tribes crew found.");
        String origin=CultureCatalog.villageOrigin(village,culture);
        var group=ledger().communities().stream().filter(c->origin.equals(c.origin)&&culture.equals(c.culture)).findFirst().orElse(null);
        ok(player.createCommandSourceStack(),"Vila MCA "+village+" | cultura="+culture+" | comunidade="+
           (group==null?"ainda nao formada (requer 2 adultos livres)":group.id+" | lider="+group.captain));
        return 1;
    }
    private int found(ServerPlayer player,boolean admin){
        if(admin && !player.hasPermissions(2))return err(player.createCommandSourceStack(),"Exige OP nivel 2");
        var level=player.serverLevel();
        var available=culturalMembers(player,14,true).stream().filter(McaCultureBridge::isAdultMca).toList();
        int required=admin?1:2;
        if(available.size()<required && admin){
            for(Mob npc:culturalMembers(player,14,false)){
                var existing=ledger().membership(npc.getUUID());
                if(existing!=null&&!existing.playerCaptain){
                    ledger().forceClaimNpcCrew(player.getUUID(),npc.getUUID(),now(player.getServer()));
                    flush();ok(player.createCommandSourceStack(),"Comunidade NPC assumida por OP "+existing.id);
                    return 1;
                }
            }
        }
        if(available.isEmpty())return err(player.createCommandSourceStack(),"Nenhum aldeao MCA adulto e livre das seis culturas a menos de 14 blocos.");
        String culture=McaCultureBridge.supportedCulture(level,available.get(0));
        var same=available.stream().filter(npc->culture.equals(McaCultureBridge.supportedCulture(level,npc))).toList();
        if(same.size()<required)return err(player.createCommandSourceStack(),
            "Necessarios "+required+" adultos livres da mesma cultura "+culture+" (encontrados: "+same.size()+").");
        var community=ledger().found(player.getUUID(),same.stream().map(Entity::getUUID).toList(),culture,now(player.getServer()),admin);
        flush();ok(player.createCommandSourceStack(),"Comunidade "+culture+" criada: "+community.id+" | membros="+community.members.size());return 1;
    }
    private int recruit(ServerPlayer player){
        var own=ledger().ledBy(player.getUUID());
        if(own==null)return err(player.createCommandSourceStack(),"Primeiro assuma a lideranca de uma comunidade.");
        var level=player.serverLevel();
        var candidates=culturalMembers(player,14,true).stream().filter(McaCultureBridge::isAdultMca)
            .filter(npc->own.culture.equals(McaCultureBridge.supportedCulture(level,npc))).toList();
        if(candidates.isEmpty())return err(player.createCommandSourceStack(),"Nenhum adulto livre da cultura "+own.culture+" perto de voce.");
        Mob closest=candidates.get(0);
        ledger().recruit(player.getUUID(),closest.getUUID(),own.culture,now(player.getServer()));
        flush();ok(player.createCommandSourceStack(),"Morador recrutado: "+closest.getName().getString()+" | cultura="+own.culture);return 1;
    }
    private int status(ServerPlayer player){
        var c=ledger().ledBy(player.getUUID());if(c==null)return err(player.createCommandSourceStack(),"Voce nao lidera uma tripulacao.");
        ok(player.createCommandSourceStack(),"Tripulacao "+c.id.toString().substring(0,8)+" | cultura="+c.culture+" | membros="+c.members.size()+" | fase="+c.phase+" | cap="+c.captain);
        return 1;
    }
    private int roster(ServerPlayer player){
        var c=ledger().ledBy(player.getUUID());if(c==null)return err(player.createCommandSourceStack(),"Voce nao lidera tripulacao.");
        for(UUID uid:c.members){var m=ledger().member(uid);if(m!=null)ok(player.createCommandSourceStack(),uid.toString().substring(0,8)+" "+m.role+" | "+(m.alive?"vivo":"morto")+" | lealdade="+m.loyalty+" | ressentimento="+m.resentment+" | ordem="+m.order);}
        return 1;
    }
    private int inspect(ServerPlayer player){
        var matches=culturalMembers(player,10,false);if(matches.isEmpty())return err(player.createCommandSourceStack(),"Nenhum aldeao MCA de cultura Tribes a ate 10 blocos.");
        Mob npc=matches.get(0);var member=ledger().member(npc.getUUID());
        ok(player.createCommandSourceStack(),npc.getName().getString()+" | cultura="+McaCultureBridge.culture(player.serverLevel(),npc)+" | tripulacao="+(member==null?"livre":member.community));
        return 1;
    }
    private int order(ServerPlayer player,CommunityLedger.Order mode){
        ledger().order(player.getUUID(),mode,now(player.getServer()));flush();
        ok(player.createCommandSourceStack(),"Ordem enviada: "+mode+". Ordens sao revistas a cada 20 ticks perto de jogadores.");
        if(mode==CommunityLedger.Order.HOLD){
            var c=ledger().ledBy(player.getUUID());for(Mob m:player.serverLevel().getEntitiesOfClass(Mob.class,player.getBoundingBox().inflate(32),e->c.members.contains(e.getUUID())))m.getNavigation().stop();
        }
        return 1;
    }
    private int officer(ServerPlayer player,CommunityLedger.Role role){
        var c=ledger().ledBy(player.getUUID());if(c==null)return err(player.createCommandSourceStack(),"Voce nao lidera uma tripulacao.");
        var members=culturalMembers(player,10,false).stream().filter(m->c.members.contains(m.getUUID())).toList();
        if(members.isEmpty())return err(player.createCommandSourceStack(),"Aproxime-se de um tripulante.");
        ledger().appoint(player.getUUID(),members.get(0).getUUID(),role,now(player.getServer()));flush();ok(player.createCommandSourceStack(),"Cargo "+role+" atribuido a "+members.get(0).getName().getString());return 1;
    }
    private UUID parseCrew(String value){
        try{return UUID.fromString(value);}
        catch(IllegalArgumentException invalid){throw new IllegalArgumentException("Use UUID completo da crew (veja /tribes crew status)");}
    }
    /** Captain vote; every alive crew member must be loaded and adult, and all hearts are read
     * from MCA memories for the current player. Any missing data aborts without taking over.
     */
    private int claimCaptain(ServerPlayer player){
        var l=ledger();var level=player.serverLevel();
        var closest=culturalMembers(player,14,false).stream()
            .filter(npc->McaCultureBridge.isAdultMca(npc))
            .filter(npc->{var crew=l.membership(npc.getUUID());return crew!=null&&!crew.playerCaptain;})
            .findFirst().orElse(null);
        if(closest==null)return err(player.createCommandSourceStack(),"Nenhuma tripulacao NPC adulta perto de voce.");
        var crew=l.membership(closest.getUUID());
        var hearts=new LinkedHashMap<UUID,Integer>();
        for(UUID id:crew.members){
            var member=l.member(id);if(member==null||!member.alive)continue;
            Entity npc=level.getEntity(id);
            if(npc==null)continue; // abstention; quorum + absolute majority still required
            if(!npc.isAlive() || !McaCultureBridge.isAdultMca(npc))
                return err(player.createCommandSourceStack(),"Eleitor MCA carregado nao e adulto vivo.");
            Integer value=McaCultureBridge.knownHearts(npc,player);
            if(value==null)return err(player.createCommandSourceStack(),"Nao consegui ler hearts do MCA. Nao houve alteracao.");
            hearts.put(id,value);
        }
        l.claimWithQuorum(player.getUUID(),crew.id,hearts,now(player.getServer()));
        flush();ok(player.createCommandSourceStack(),"Capitania aprovada por votacao MCA; crew="+crew.id);return 1;
    }
    private int cultureList(ServerPlayer player){
        var source=player.createCommandSourceStack();
        for(String id:CultureCatalog.ids()){
            long count=ledger().communities().stream().filter(c->id.equals(c.culture)).count();
            ok(source,CultureCatalog.require(id).display()+" ("+id+") | comunidades="+count);
        }
        return 1;
    }
    private int cultureInspect(ServerPlayer player){
        var found=culturalMembers(player,12,false);
        if(found.isEmpty())return err(player.createCommandSourceStack(),"Nenhum aldeao MCA das seis culturas em 12 blocos.");
        Mob npc=found.get(0);
        String culture=McaCultureBridge.supportedCulture(player.serverLevel(),npc);
        var community=ledger().membership(npc.getUUID());
        ok(player.createCommandSourceStack(),"Aldeao="+npc.getName().getString()+" | cultura="+culture+
            " | vila="+McaCultureBridge.villageKey(player.serverLevel(),npc)+
            " | comunidade="+(community==null?"livre":community.id)+
            " | lider="+(community==null?"-":community.captain));
        var residence=KingdomsReadOnlyBridge.residence(player.getServer(),npc);
        if(residence.isPresent()){
            var location=residence.get();
            ok(player.createCommandSourceStack(),"MCA Kingdoms (somente leitura): reino="+location.kingdom()+
               " | assentamento="+location.name()+" ("+location.id()+")");
        } else ok(player.createCommandSourceStack(),"MCA Kingdoms: residencia nao vinculada ou API indisponivel; nenhum dado alterado.");
        var kingdomIdentity=KingdomsReadOnlyBridge.civicIdentity(player.getServer(),npc);
        kingdomIdentity.ifPresent(identity ->
            ok(player.createCommandSourceStack(),"MCA Kingdoms identidade civil (somente leitura): origem="+
                identity.originKingdom()+"/"+identity.originSettlement()+
                " | residencia="+identity.residenceKingdom()+"/"+identity.residenceSettlement()+
                " | fonte="+identity.source()));
        var capital=CapitalJurisdictionReader.resident(npc.getUUID());
        capital.ifPresent(royalty -> ok(player.createCommandSourceStack(),
            "MCA Capitals (somente leitura): capital="+royalty.capitalId()+
            " | vila="+royalty.villageId()+" | estado="+royalty.state()+
            " | soberano="+royalty.sovereign()+" | herdeiro="+royalty.heir()+
            " | carta="+royalty.charterIssued()));
        var jurisdiction=JurisdictionPolicy.evaluate(kingdomIdentity,capital,player.getUUID());
        ok(player.createCommandSourceStack(),"Jurisdicao: "+jurisdiction.scope()+
            " | "+jurisdiction.explanation());
        return 1;
    }
    /** Native Kingdoms 0.3.0 civic service action, only after an actual player
     * command and MCA resident eligibility checks. Never writes Tribes or foreign
     * government state directly; Kingdoms remains the sole authority on its receipt. */
    private int kingdomsCivic(ServerPlayer player,KingdomsCivicActionBridge.Action action){
        var source=player.createCommandSourceStack();
        Mob npc=nearestSocialMember(player);
        if(npc==null)return err(source,"Aproxime um morador MCA adulto de uma comunidade em ate 8 blocos.");
        if(npc.getTarget()!=null || !player.hasLineOfSight(npc))
            return err(source,"Morador em combate ou sem linha de visao.");
        if(conversationBusy(player,npc))return 0;
        var receipt=KingdomsCivicActionBridge.request(player,npc,action);
        if(!receipt.available())return err(source,"Kingdoms API indisponivel/incompativel: "+receipt.reason());
        if(!receipt.authorized())return err(source,"Kingdoms recusou permissao civica: "+receipt.reason());
        String message="MCA Kingdoms "+action.name()+" | organizacao="+receipt.organization()+
            " | cargo="+receipt.role()+" | motivo="+receipt.reason();
        if(receipt.success()){ok(source,message);return 1;}
        return err(source,message);
    }
    /** Explicit player request only. Kingdoms verifies the revision, speaker,
     * authority and operation, and remains the only writer to its political save.
     * Never infer that Tribes captains have foreign government permissions. */
    private int kingdomsPolitical(ServerPlayer player,KingdomsPoliticalOperations.Action action,
                                  String kingdom,UUID first,UUID second,List<UUID> candidates){
        var receipt=KingdomsPoliticalOperations.request(player.getServer(),player,action,
            kingdom,first,second,candidates);
        String summary="MCA Kingdoms "+action.name()+" | "+kingdom+" | "+receipt.message()+
            " | revision="+receipt.revision();
        if(!receipt.called())return err(player.createCommandSourceStack(),"API politica indisponivel: "+summary);
        if(!receipt.success())return err(player.createCommandSourceStack(),"Acao politica recusada pelo Kingdoms: "+summary);
        ok(player.createCommandSourceStack(),summary);return 1;
    }
    private int exchangeAction(ServerPlayer player,String operation,UUID other){
        var l=ledger();long tick=now(player.getServer());
        if("offer".equals(operation))l.offerCulturalExchange(player.getUUID(),other,tick);
        else if("accept".equals(operation))l.acceptCulturalExchange(player.getUUID(),other,tick);
        else throw new IllegalArgumentException("Operacao intercultural invalida");
        flush();ok(player.createCommandSourceStack(),"Intercambio intercultural: "+operation+" | comunidade="+other);return 1;
    }
    private int diplomacyStatus(ServerPlayer player){
        var crew=ledger().ledBy(player.getUUID());if(crew==null)return err(player.createCommandSourceStack(),"Voce nao comanda uma tripulacao.");
        var rels=ledger().relationsFor(crew.id);
        ok(player.createCommandSourceStack(),"Relacoes diplomáticas: "+rels.size()+" | brigas ativas: "+ledger().activeBrawlCount());
        for(var r:rels.stream().limit(16).toList()){
            UUID foreign=r.first.equals(crew.id)?r.second:r.first;
            ok(player.createCommandSourceStack(),foreign+" | "+r.stance()+" | confianca="+r.trust+(r.offeredBy==null?"":" | oferta de="+r.offeredBy)
               +(r.peaceOfferedBy==null?"":" | paz proposta por="+r.peaceOfferedBy+" ate tick="+r.peaceOfferedUntil));
        }
        return 1;
    }
    private int diplomacyAction(ServerPlayer player,String op,UUID foreign){
        var l=ledger();long tick=now(player.getServer());
        switch(op){
            case "offer" -> l.offerAlliance(player.getUUID(),foreign,tick);
            case "accept" -> l.acceptAlliance(player.getUUID(),foreign,tick);
            case "denounce" -> l.denounce(player.getUUID(),foreign,tick);
            case "peace" -> l.signPeace(player.getUUID(),foreign,tick);
            case "peace_accept" -> l.acceptPeace(player.getUUID(),foreign,tick);
            default -> throw new IllegalArgumentException("Acao diplomatica invalida");
        }
        flush();ok(player.createCommandSourceStack(),"Diplomacia "+op+" registrada para "+foreign+
            ("peace".equals(op)?" | proposta enviada; sem paz ate aceite da outra parte":""));return 1;
    }
    private int resign(ServerPlayer player){ledger().resign(player.getUUID(),now(player.getServer()));flush();ok(player.createCommandSourceStack(),"Comando da tripulacao entregue por sucessao NPC.");return 1;}
    private int debugProvoke(ServerPlayer player){
        if(!player.hasPermissions(2))return err(player.createCommandSourceStack(),"Exige OP nivel 2");
        var c=ledger().ledBy(player.getUUID());
        if(c==null)return err(player.createCommandSourceStack(),"Primeiro crie uma tripulacao.");
        int changed=0;
        for(UUID id:c.members){
            var member=ledger().member(id);
            if(member==null||!member.alive)continue;
            member.resentment=Math.max(80,member.resentment);
            member.ambition=Math.max(80,member.ambition);
            member.fear=Math.min(10,member.fear);
            if(++changed==2)break;
        }
        if(changed<2)return err(player.createCommandSourceStack(),"Exige pelo menos dois membros vivos.");
        ledger().record(c,"DEBUG_GRIEVANCE","OP_TEST_ONLY",player.getUUID(),null,now(player.getServer()),0);
        flush();ok(player.createCommandSourceStack(),"Teste de motim ativado em dois membros. Aguarde as fases; nao use no mundo principal.");return 1;
    }
    private int diagnostics(ServerPlayer player){
        var source=player.createCommandSourceStack();
        int npcCount=culturalMembers(player,32,false).size();
        int adultCount=culturalMembers(player,32,false).stream().filter(McaCultureBridge::isAdultMca).toList().size();
        ok(source,"Motor politico carregado | mundo="+player.serverLevel().dimension().location()+
          " | tick="+now(player.getServer()));
        ok(source,"Tripulacoes="+ledger().communities().size()+" | membros="+ledger().members().size()+
          " | brigas="+ledger().activeBrawlCount()+" | alertas de guarda="+guardThreats.size());
        ok(source,"Aldeoes MCA das seis culturas no raio de 32 blocos="+npcCount+" | adultos="+adultCount);
        ok(source,"Dados persistentes: data/tribesofmca_politics_v1.properties (salvos a cada 200 ticks)");
        return 1;
    }
    /** In-game QA: distinguish loaded domain data from installed optional mods.
     * This is not a runtime acceptance test or proof of Forge compatibility. */
    private int doctor(ServerPlayer player){
        var source=player.createCommandSourceStack();
        ReleaseDoctor.Report state=ReleaseDoctor.inspect(ledger(),seaposts,McaOutfitBridge.registeredCount());
        var version=net.minecraftforge.fml.ModList.get().getModContainerById("tribesofmca")
            .map(mod->mod.getModInfo().getVersion().toString()).orElse("unknown");
        ok(source,"Tribes "+version+" | comunidades="+state.communities()+
           " | membros="+state.members()+" | postos="+state.seaposts()+" | brigas="+state.activeBrawls());
        var protectedMods=ConstructionWorldGuard.unsupportedClaimMods();
        if(!protectedMods.isEmpty())ok(source,"Protecao 0.9.2: construcao e trocas fisicas bloqueadas sem API de claims: "+protectedMods);
        long auto=ledger().world().settlements().stream().filter(a->a.autonomousTradeEnabled).count();
        int sites=ledger().world().settlements().stream().mapToInt(a->a.buildSites.size()).sum();
        long pending=ledger().world().pairs().stream().filter(a->a.pendingPhysical).count();
        ok(source,"Automacao 0.9: comunidades com barter habilitado="+auto+
           " | locais de obra autorizados="+sites+" | trocas fisicas PENDING="+pending);
        for(var entry:state.byCulture().entrySet())
            ok(source,"Cultura "+entry.getKey()+" | comunidades="+entry.getValue());
        if(net.minecraftforge.fml.ModList.get().isLoaded("mcaconversations")){
            ok(source,"MCA Conversations 1.8: leitura nativa de sessoes habilitada | cursores="+nativeConversations.tracked()+" | trust Tribes limitado por cooldown persistente");
            var candidate=nearestSocialMember(player);
            if(candidate!=null)ok(source,"MCA Conversations / aldeao proximo = "+conversationsState(candidate.getUUID())+
                " | ACTIVE bloqueia a conversa Tribes; UNKNOWN indica API incompatível");
            else ok(source,"MCA Conversations detectado; sem aldeao MCA elegivel proximo para verificar sessoes");
        }
        for(String mod:List.of("mca","townstead","fishofthieves","mcaconversations","mcakingdoms","mcacapitals")){
            boolean installed=net.minecraftforge.fml.ModList.get().isLoaded(mod);
            ok(source,"Dependencia "+mod+" = "+(installed?"detectada":"nao detectada (opcional ou ID divergente)"));
        }
        for(String warning:state.warnings())ok(source,"AVISO: "+warning);
        ok(source,"Verificacao de dados local concluida. Validacao de IA, GUIs e multiplayer requer testes in-game.");
        return 1;
    }
    /** Civic gameplay is parallel to MCA professions; it never changes MCA jobs,
     * dialogue memory, building ownership or vanilla inventories. */
    private int civicStatus(ServerPlayer player){
        var owned=ledger().ledBy(player.getUUID());
        CommunityLedger.Community city=owned;
        if(city==null){
            var nearby=culturalMembers(player,12,false);
            if(!nearby.isEmpty())city=ledger().membership(nearby.get(0).getUUID());
        }
        if(city==null)return err(player.createCommandSourceStack(),"Nenhuma comunidade Tribes proxima ou sob sua lideranca.");
        CivicDevelopment.Snapshot state=ledger().civic().snapshot(city.id);
        if(state==null){ok(player.createCommandSourceStack(),"Cultura="+city.culture+" | profissões ainda não atribuídas; aproxime-se de moradores adultos.");return 1;}
        ok(player.createCommandSourceStack(),"Cultura="+state.culture()+" | alimento="+state.food()+
            " | materiais="+state.materials()+" | conhecimento="+state.knowledge()+
            " (pontos virtuais; não são itens)");
        ok(player.createCommandSourceStack(),"Projeto atual="+state.current()+" | concluidos="+state.completed()+
            " | trabalhadores="+state.jobs().size());
        return 1;
    }
    private int civicCatalog(ServerPlayer player){
        CommunityLedger.Community city=ledger().ledBy(player.getUUID());
        String culture=city==null?null:city.culture;
        if(culture==null){var nearby=culturalMembers(player,12,false);
            if(!nearby.isEmpty())culture=McaCultureBridge.supportedCulture(player.serverLevel(),nearby.get(0));}
        if(culture==null)return err(player.createCommandSourceStack(),"Aproxime-se de uma cultura reconhecida ou lidere uma comunidade.");
        CivicDevelopment.Design d=CivicDevelopment.design(culture);
        ok(player.createCommandSourceStack(),d.culture()+" | trabalhos: "+d.jobs().stream().map(j->j.id()+" ("+j.label()+")").toList());
        for(var project:d.projects())ok(player.createCommandSourceStack(),
            "Projeto "+project.id()+" ("+project.label()+") | alimento="+project.food()+
            " materiais="+project.materials()+" conhecimento="+project.knowledge()+
            " | template=tribesofmca:civic/"+culture.substring("tribesofmca:".length())+"/"+project.id());
        return 1;
    }
    private int civicAssign(ServerPlayer player,String job){
        CommunityLedger.Community city=ledger().ledBy(player.getUUID());
        if(city==null)return err(player.createCommandSourceStack(),"Voce nao lidera uma comunidade.");
        var candidates=culturalMembers(player,10,false).stream().filter(McaCultureBridge::isAdultMca)
            .filter(n->city.members.contains(n.getUUID()) && ledger().member(n.getUUID()).role==CommunityLedger.Role.CREW).toList();
        if(candidates.isEmpty())return err(player.createCommandSourceStack(),"Nenhum morador adulto civil da sua comunidade a ate 10 blocos.");
        Mob npc=candidates.get(0);
        boolean changed=ledger().civicAssign(player.getUUID(),npc.getUUID(),job,now(player.getServer()));
        flush();ok(player.createCommandSourceStack(),"Trabalho "+job+" para "+npc.getName().getString()+
            (changed?" (atualizado)":" (ja atribuido)"));return 1;
    }
    private int civicProject(ServerPlayer player,String project){
        boolean changed=ledger().civicStart(player.getUUID(),project,now(player.getServer()));
        flush();ok(player.createCommandSourceStack(),"Projeto selecionado: "+project+
            (changed?"":" (ja estava ativo)"));return 1;
    }
    /** 0.8.0 public economy diagnostics. Quantities are simulated civic points. */
    private int economyStatus(ServerPlayer player){
        CommunityLedger l=ledger();
        CommunityLedger.Community city=l.ledBy(player.getUUID());
        if(city==null){
            var near=culturalMembers(player,12,false);
            if(!near.isEmpty())city=l.membership(near.get(0).getUUID());
        }
        if(city==null)return err(player.createCommandSourceStack(),"Nenhuma comunidade proxima ou sob lideranca.");
        var snapshot=l.civic().snapshot(city.id);
        if(snapshot==null)return err(player.createCommandSourceStack(),"Economia ainda inativa; aproxime-se de moradores civis.");
        ok(player.createCommandSourceStack(),"Economia "+city.culture+" | "+city.id+
           " | alimento="+snapshot.food()+" materiais="+snapshot.materials()+" conhecimento="+snapshot.knowledge()+" (pontos virtuais)");
        var wd=l.world().settlement(city.id);
        ok(player.createCommandSourceStack(),"Ultimo evento="+(wd==null?"nao iniciado":wd.lastEventAt)+
           " | construcoes="+(wd==null?"nenhuma":wd.builds.keySet()));
        for(var r:l.relationsFor(city.id).stream().limit(8).toList()){
            var other=r.first.equals(city.id)?r.second:r.first;
            var pair=l.world().pair(city.id,other);
            ok(player.createCommandSourceStack(),"Parceiro "+other+" | confianca="+r.trust+
              " | ultima troca="+(pair==null?"nunca":pair.lastTradeAt));
        }
        return 1;
    }
    /** Manual trade still requires physically observed loaded adult NPCs from both
     * communities, in addition to a previously consensual diplomatic relation. */
    private int economyTrade(ServerPlayer player,UUID other){
        var l=ledger();var mine=l.ledBy(player.getUUID());
        if(mine==null)return err(player.createCommandSourceStack(),"Apenas capitao jogador pode solicitar troca.");
        if(other==null || l.community(other)==null)return err(player.createCommandSourceStack(),"Comunidade estrangeira inexistente.");
        var near=culturalMembers(player,32,false).stream().filter(McaCultureBridge::isAdultMca).toList();
        boolean meeting=false;
        for(Mob first:near)if(mine.members.contains(first.getUUID())){
            for(Mob second:near)if(l.membership(second.getUUID())==l.community(other)
                && first.level()==second.level() && first.distanceToSqr(second)<=24*24){meeting=true;break;}
            if(meeting)break;
        }
        if(!meeting)return err(player.createCommandSourceStack(),"Aproxime dois moradores adultos das comunidades (24 blocos, mesma dimensao).");
        var receipt=l.world().trade(l,mine.id,other,now(player.getServer()));
        if(receipt==null)return err(player.createCommandSourceStack(),"Troca negada: exige confianca >=35, dois excedentes reciprocos e cooldown livre.");
        flush();ok(player.createCommandSourceStack(),"Troca registrada: "+receipt.quantity()+" "+receipt.firstExport()+
           " por "+receipt.quantity()+" "+receipt.secondExport()+" (pontos, nao itens)");return 1;
    }
    /** 0.8.2: bind ONLY explicitly selected real vanilla barrels. No chunk-loading. */
    private int warehouseBind(ServerPlayer player,UUID community){
        var l=ledger();if(l.community(community)==null)
            return err(player.createCommandSourceStack(),"Comunidade inexistente.");
        var hit=player.pick(6.0,0.0F,false);
        if(!(hit instanceof net.minecraft.world.phys.BlockHitResult ray))
            return err(player.createCommandSourceStack(),"Olhe diretamente para um barril em ate 6 blocos.");
        BlockPos pos=ray.getBlockPos();var world=player.serverLevel();
        if(!world.hasChunkAt(pos)||!(world.getBlockEntity(pos) instanceof net.minecraft.world.level.block.entity.BarrelBlockEntity))
            return err(player.createCommandSourceStack(),"Apenas barris vanilla carregados sao aceitos como armazem.");
        l.world().bindWarehouse(l,community,new WorldDynamics.Warehouse(world.dimension().location().toString(),
            pos.getX(),pos.getY(),pos.getZ()),now(player.getServer()));
        try{store.save();}catch(IOException failed){throw new IllegalStateException("Nao foi possivel salvar deposito; confira o mundo",failed);}
        ok(player.createCommandSourceStack(),"Deposito vinculado a "+community+" em "+pos+". Estoques reais nao foram alterados.");return 1;
    }
    private int warehouseStatus(ServerPlayer player){
        var l=ledger();int found=0;
        for(var s:l.world().settlements())if(s.warehouse!=null){
            found++;var wh=s.warehouse;
            ok(player.createCommandSourceStack(),s.community+" | "+wh.dimension()+" ["+wh.x()+","+wh.y()+","+wh.z()+"]");
        }
        if(found==0)ok(player.createCommandSourceStack(),"Sem barris vinculados. OP: /tribes economy warehouse bind <uuid>");
        return 1;
    }
    private net.minecraft.world.level.block.entity.BarrelBlockEntity loadedWarehouse(ServerLevel world,WorldDynamics.Warehouse loc){
        if(loc==null||!world.dimension().location().toString().equals(loc.dimension()))return null;
        var pos=new BlockPos(loc.x(),loc.y(),loc.z());
        if(!world.hasChunkAt(pos))return null;
        var entity=world.getBlockEntity(pos);
        return entity instanceof net.minecraft.world.level.block.entity.BarrelBlockEntity barrel?barrel:null;
    }
    /** Operator-only, real 8-for-8 item barter, independent from virtual points.
     * Two-phase crash guard: durable PENDING before inventory mutation.
     * Pending after a crash MUST be investigated, never retried automatically.
     */
    private int physicalTrade(ServerPlayer player,UUID a,UUID b){
        var claimMods=ConstructionWorldGuard.unsupportedClaimMods();
        if(!claimMods.isEmpty())return err(player.createCommandSourceStack(),
            "Troca fisica bloqueada: claims sem integracao de permissoes verificada: "+claimMods);
        var l=ledger();var w=l.world();long tick=now(player.getServer());
        if(!w.canPhysicalTrade(l,a,b,tick))
            return err(player.createCommandSourceStack(),"Troca negada: confianca, lideranca, deposito, cooldown ou transacao pendente.");
        WorldDynamics.Warehouse wa=w.settlement(a).warehouse,wb=w.settlement(b).warehouse;
        ServerLevel level=player.serverLevel();
        BlockPos pa=new BlockPos(wa.x(),wa.y(),wa.z()),pb=new BlockPos(wb.x(),wb.y(),wb.z());
        if(pa.equals(pb)||pa.distSqr(pb)>48*48||
           player.distanceToSqr(pa.getX()+0.5,pa.getY()+0.5,pa.getZ()+0.5)>48*48||
           player.distanceToSqr(pb.getX()+0.5,pb.getY()+0.5,pb.getZ()+0.5)>48*48)
            return err(player.createCommandSourceStack(),"Barris devem estar separados e a ate 48 blocos entre si e do operador.");
        var left=loadedWarehouse(level,wa);var right=loadedWarehouse(level,wb);
        if(left==null||right==null)
            return err(player.createCommandSourceStack(),"Barris ausentes, em outra dimensao ou chunks descarregados.");
        for(var id:List.of(a,b)) {
            var witnesses=culturalMembers(player,48,false).stream().filter(n->l.membership(n.getUUID())!=null&&id.equals(l.membership(n.getUUID()).id)).toList();
            if(net.minecraftforge.fml.ModList.get().isLoaded("mcacrime")&&witnesses.isEmpty())return err(player.createCommandSourceStack(),"MCA Crime: aproxime um representante de cada comunidade para consultar o comercio.");
            for(var npc:witnesses) {
                var access=McaCrimeBridge.trade(level,npc,player.getUUID());
                if(access.blocked()) {player.sendSystemMessage(Component.translatable(access.reason()));if(!access.repair().isEmpty())player.sendSystemMessage(Component.translatable(access.repair()));return 0;}
            }
        }
        var plan=PhysicalBarterAdapter.plan(left,right);
        if(plan==null)return err(player.createCommandSourceStack(),"Sem estoques complementares de 8 itens ou sem espaco em ambos os barris.");
        w.reservePhysicalTrade(l,a,b,tick);
        try{store.save();}catch(IOException io){throw new IllegalStateException("Reserva nao gravada; barris intocados",io);}
        PhysicalBarterAdapter.apply(left,right,plan);
        w.confirmPhysicalTrade(l,a,b,tick,plan.quote().receipt());
        try{store.save();}catch(IOException io){throw new IllegalStateException(
            "Itens trocados mas confirmacao falhou: PENDING/arquivo exige revisao; NAO repita",io);}
        ok(player.createCommandSourceStack(),"Troca fisica concluida: 8 "+plan.quote().firstGood()+
           " por 8 "+plan.quote().secondGood()+". Cooldown 12000 ticks. Barris conservados.");
        return 1;
    }
    /** Opt-in per NPC community. Operators register a dedicated barrel first. */
    private int autonomousTradeControl(ServerPlayer player,UUID community,boolean enabled){
        var l=ledger();var state=l.world().settlement(community);
        if(enabled){
            if(state==null||state.warehouse==null)
                return err(player.createCommandSourceStack(),"Registre um barril exclusivo antes de habilitar a troca automatica.");
            if(loadedWarehouse(player.serverLevel(),state.warehouse)==null)
                return err(player.createCommandSourceStack(),"Barril inexistente, descarregado ou em outra dimensao.");
        }
        boolean changed=l.world().setAutonomousTrade(l,community,enabled,now(player.getServer()));
        try{store.save();}catch(IOException failure){throw new IllegalStateException("Nao foi possivel gravar a autorizacao",failure);}
        ok(player.createCommandSourceStack(),"Troca fisica automatica da comunidade "+community+": "+
            (enabled?"ATIVADA":"DESATIVADA")+(changed?"":" (inalterada)"));return 1;
    }
    private Mob authorizedWorkerNear(Map<UUID,List<Mob>> active,UUID community,
                                     WorldDynamics.Warehouse warehouse,double radiusSquared){
        if(warehouse==null)return null;
        for(Mob npc:active.getOrDefault(community,List.of())){
            if(npc.isAlive() && npc.getTarget()==null && npc.level() instanceof ServerLevel level &&
               level.dimension().location().toString().equals(warehouse.dimension()) &&
               npc.distanceToSqr(warehouse.x()+0.5,warehouse.y()+0.5,warehouse.z()+0.5)<=radiusSquared)
                return npc;
        }
        return null;
    }
    /** Dedicated, opt-in item crafting. Ingredients must be physically present
     * in a vanilla barrel and a matching idle adult MCA worker must be nearby. */
    private int runWarehouseProduction(Map<UUID,List<Mob>> active,long tick)throws IOException{
        if(!ConstructionWorldGuard.unsupportedClaimMods().isEmpty())return 0;
        int done=0;var l=ledger();
        for(var entry:active.entrySet()){
            if(done>=3)break;
            UUID community=entry.getKey();
            if(!l.world().canProduce(l,community,tick))continue;
            var settlement=l.world().settlement(community);
            var city=l.community(community);
            var jobs=l.civic().state(community);
            if(city==null||jobs==null)continue;
            var wh=settlement.warehouse;
            for(Mob npc:entry.getValue()){
                if(npc.getTarget()!=null||!npc.getNavigation().isDone())continue;
                var member=l.member(npc.getUUID());
                if(member==null||member.order!=CommunityLedger.Order.NONE)continue;
                String id=jobs.jobs.get(npc.getUUID());
                var job=id==null?null:CivicDevelopment.design(city.culture).job(id);
                if(job==null||!npc.isAlive()||!(npc.level() instanceof ServerLevel world)||
                    !world.dimension().location().toString().equals(wh.dimension())||
                    npc.distanceToSqr(wh.x()+0.5,wh.y()+0.5,wh.z()+0.5)>12*12)continue;
                var barrel=loadedWarehouse(world,wh);
                if(barrel==null)continue;
                var plan=PhysicalProductionAdapter.plan(barrel,job.resource());
                if(plan==null)continue;
                l.world().reserveProduction(l,community,tick,plan.recipe());
                store.save(); // required durable PENDING BEFORE real inventory mutation
                PhysicalProductionAdapter.apply(barrel,plan);
                l.world().confirmProduction(l,community,tick,plan.recipe().receipt());
                store.save(); // if save fails, persisted PENDING blocks any replay
                done++;break;
            }
        }
        return done;
    }
    /** Walk actual waypoints in loaded chunks with the same adult NPC. Neither
     * the corridor nor navigation carries items; barrels exchange only at arrival. */
    private int runCorridorNavigation(Map<UUID,List<Mob>> active,long tick){
        if(!ConstructionWorldGuard.unsupportedClaimMods().isEmpty())return 0;
        var l=ledger();int attempts=0;
        for(var pair:l.world().pairs()){
            if(attempts>=8)break;
            var route=pair.corridor;
            if(route==null||route.ready()||pair.pendingPhysical||
                !l.world().canAutonomousPhysicalTrade(l,pair.first,pair.second,tick))continue;
            attempts++;
            var candidates=active.getOrDefault(pair.first,List.of());
            for(Mob npc:candidates){
                if(!npc.isAlive()||npc.getTarget()!=null||!(npc.level() instanceof ServerLevel world)||
                   !world.dimension().location().toString().equals(route.origin.dimension()))continue;
                var member=l.member(npc.getUUID());
                if(member==null||member.order!=CommunityLedger.Order.NONE)continue;
                if(route.courier!=null && !route.courier.equals(npc.getUUID()))continue;
                if(route.courier==null &&
                   npc.distanceToSqr(route.origin.x()+0.5,route.origin.y()+0.5,route.origin.z()+0.5)>12*12)continue;
                var waypoint=route.next();
                var target=new BlockPos(waypoint.x(),waypoint.y(),waypoint.z());
                if(!world.hasChunkAt(target)||!world.getWorldBorder().isWithinBounds(target))continue;
                boolean reached=l.world().advanceCorridor(l,pair.first,pair.second,npc.getUUID(),
                    route.origin.dimension(),npc.blockPosition().getX(),npc.blockPosition().getY(),
                    npc.blockPosition().getZ(),tick);
                if(route.ready())break;
                if(!npc.getNavigation().isDone())break; // MCA currently owns navigation
                // Require a loaded target and natural pathfinding. No teleport.
                var next=route.next();var nextTarget=new BlockPos(next.x(),next.y(),next.z());
                if(world.hasChunkAt(nextTarget) && world.getWorldBorder().isWithinBounds(nextTarget))
                    npc.getNavigation().moveTo(next.x()+0.5,next.y(),next.z()+0.5,0.75);
                break;
            }
        }
        return attempts;
    }
    /** Max two physical 8-for-8 exchanges every 1200 ticks across loaded, idle,
     * NPC-led communities. Transaction stays PENDING if save or item application fails. */
    private int runAutonomousPhysicalBarter(Map<UUID,List<Mob>> active,long tick)throws IOException{
        // Inventories in claimed chunks are also protected, not just structure
        // placement. Do not bypass a mod's container permissions via setItem().
        if(!ConstructionWorldGuard.unsupportedClaimMods().isEmpty())return 0;
        var l=ledger();var w=l.world();
        var communities=active.keySet().stream().limit(48).toList();int done=0;
        for(int i=0;i<communities.size()&&done<2;i++)for(int j=i+1;j<communities.size()&&done<2;j++){
            UUID a=communities.get(i),b=communities.get(j);
            if(!w.canAutonomousPhysicalTrade(l,a,b,tick))continue;
            var wa=w.settlement(a).warehouse;var wb=w.settlement(b).warehouse;
            if(!wa.dimension().equals(wb.dimension()))continue;
            var pa=new BlockPos(wa.x(),wa.y(),wa.z());var pb=new BlockPos(wb.x(),wb.y(),wb.z());
            var pair=w.pair(a,b);
            var route=pair==null?null:pair.corridor;
            if(pa.equals(pb))continue;
            boolean hasCorridor=route!=null;
            if(hasCorridor && (!route.ready()||pa.distSqr(pb)>TradeCorridor.MAX_DISTANCE*TradeCorridor.MAX_DISTANCE))continue;
            if(!hasCorridor && pa.distSqr(pb)>48*48)continue;
            Mob first,second;
            if(hasCorridor){
                first=active.getOrDefault(pair.first,List.of()).stream()
                    .filter(n->route.courier!=null&&route.courier.equals(n.getUUID())&&n.isAlive()&&
                        n.getTarget()==null&&n.level() instanceof ServerLevel&&
                        n.distanceToSqr(route.destination.x()+0.5,route.destination.y()+0.5,route.destination.z()+0.5)<=12*12)
                    .findFirst().orElse(null);
                second=authorizedWorkerNear(active,pair.second,route.destination,12*12);
            }else{
                first=authorizedWorkerNear(active,a,wa,12*12);
                second=authorizedWorkerNear(active,b,wb,12*12);
            }
            if(first==null||second==null||first.level()!=second.level() ||
               !(first.level() instanceof ServerLevel world))continue;
            var left=loadedWarehouse(world,wa);var right=loadedWarehouse(world,wb);
            if(left==null||right==null)continue;
            var plan=PhysicalBarterAdapter.plan(left,right);
            if(plan==null)continue; // unequal commodities or insufficient space
            w.reservePhysicalTrade(l,a,b,tick);
            store.save(); // required durable PENDING before changing any slot
            PhysicalBarterAdapter.apply(left,right,plan);
            w.confirmPhysicalTrade(l,a,b,tick,plan.quote().receipt());
            store.save(); // if this fails, the old PENDING blocks any replay
            done++;
        }
        return done;
    }
    /** Real builds are NOT automatic unless OP explicitly registers their exact
     * coordinates for the specific civic project. Fail closed, never chunkload. */
    private boolean runApprovedCivicConstruction(Map<UUID,List<Mob>> active,long tick)throws IOException{
        var l=ledger();
        for(var state:l.world().settlements()){
            for(var site:state.buildSites.values()){
                if(!l.world().canAutoBuild(l,state.community,site.project()))continue;
                var candidates=active.getOrDefault(state.community,List.of());
                ServerLevel level=null;boolean residentNear=false;
                BlockPos anchor=new BlockPos(site.x(),site.y(),site.z());
                for(Mob npc:candidates)if(npc.level() instanceof ServerLevel world && npc.isAlive() &&
                     world.dimension().location().toString().equals(site.dimension()) &&
                     npc.distanceToSqr(site.x()+0.5,site.y()+0.5,site.z()+0.5)<=32*32){
                    level=world;residentNear=true;break;
                }
                if(!residentNear||level==null)continue;
                var c=l.community(state.community);
                var id=new ResourceLocation("tribesofmca","civic/"+
                    c.culture.substring("tribesofmca:".length())+"/"+site.project());
                var template=level.getStructureManager().get(id);
                if(template.isEmpty())continue;
                var size=new BlockPos(template.get().getSize());
                if(size.getX()<1||size.getX()>32||size.getY()<1||size.getY()>24||
                   size.getZ()<1||size.getZ()>32)continue;
                // Fail closed if claims mods are installed without a verified bridge.
                // All world-border, spawn-buffer and occupied-cell checks occur
                // BEFORE writing the durable reservation.
                var safety=ConstructionWorldGuard.inspect(level,anchor,size,true);
                if(!safety.allowed())continue;
                l.world().reserveAutomaticBuild(l,c.id,site.project(),tick);
                store.save(); // durable reservation before any block placement
                boolean placed=template.get().placeInWorld(level,anchor,anchor,
                    new StructurePlaceSettings().setIgnoreEntities(true),level.random,3);
                if(!placed)throw new IllegalStateException("Auto build returned false; reservation PENDING for manual inspection: "+id);
                l.world().confirmBuild(l,c.id,site.project(),tick);
                store.save();
                return true; // max one building per scan, not per community
            }
        }
        return false;
    }
    /** Bind a site without modifying the world. Requires OP and nearby residents. */
    private int civicBindBuildSite(ServerPlayer player,UUID community,String project){
        var l=ledger();var c=l.community(community);
        if(c==null||CivicDevelopment.design(c.culture).project(project)==null)
            return err(player.createCommandSourceStack(),"Comunidade ou projeto cultural invalido.");
        if(culturalMembers(player,32,false).stream().noneMatch(n->c.members.contains(n.getUUID())))
            return err(player.createCommandSourceStack(),"Um morador da comunidade deve estar a ate 32 blocos.");
        var level=player.serverLevel();
        var id=new ResourceLocation("tribesofmca","civic/"+c.culture.substring("tribesofmca:".length())+"/"+project);
        var template=level.getStructureManager().get(id);
        if(template.isEmpty())return err(player.createCommandSourceStack(),"NBT nao encontrado: "+id);
        BlockPos size=new BlockPos(template.get().getSize());
        if(size.getX()<1||size.getX()>32||size.getY()<1||size.getY()>24||size.getZ()<1||size.getZ()>32)
            return err(player.createCommandSourceStack(),"Template acima do limite seguro.");
        BlockPos anchor=player.blockPosition().relative(player.getDirection(),6);
        var safety=ConstructionWorldGuard.inspect(level,anchor,size,true);
        if(!safety.allowed())return err(player.createCommandSourceStack(),"Local nao autorizado: "+safety.reason());
        var site=new WorldDynamics.BuildSite(project,level.dimension().location().toString(),
            anchor.getX(),anchor.getY(),anchor.getZ());
        l.world().bindBuildSite(l,c.id,site,now(player.getServer()));
        try{store.save();}catch(IOException failure){throw new IllegalStateException("Nao foi possivel gravar o local autorizado",failure);}
        ok(player.createCommandSourceStack(),"Site registrado (sem colocar blocos): "+community+
            " | "+id+" @ "+anchor+". Construir apenas apos concluir projeto, com NPCs ativos e terreno vazio.");
        return 1;
    }
    private int civicRevokeBuildSite(ServerPlayer player,UUID community,String project){
        var l=ledger();boolean removed=l.world().revokeBuildSite(l,community,project);
        try{store.save();}catch(IOException failure){throw new IllegalStateException("Falha ao salvar revogacao",failure);}
        ok(player.createCommandSourceStack(),"Autorizacao de construcao "+(removed?"revogada":"ja ausente")+
            ": "+community+" / "+project+". Reservas PENDING nao podem ser apagadas.");
        return 1;
    }
    private int physicalProductionControl(ServerPlayer player,UUID community,boolean enabled){
        var l=ledger();var settlement=l.world().settlement(community);
        if(enabled && (settlement==null||settlement.warehouse==null||
             loadedWarehouse(player.serverLevel(),settlement.warehouse)==null))
            return err(player.createCommandSourceStack(),"Registre e carregue o barril dessa comunidade antes de habilitar a producao.");
        boolean changed=l.world().setPhysicalProduction(l,community,enabled,now(player.getServer()));
        try{store.save();}catch(IOException bad){throw new IllegalStateException("Falha ao gravar autorizacao",bad);}
        ok(player.createCommandSourceStack(),"Producao fisica "+(enabled?"ATIVADA":"DESATIVADA")+
            " para "+community+(changed?"":" (inalterada)"));return 1;
    }
    private int physicalProductionStatus(ServerPlayer player){
        int count=0;
        for(var s:ledger().world().settlements())if(s.physicalProductionEnabled||s.pendingProduction){
            count++;ok(player.createCommandSourceStack(),"Producao "+s.community+
                " | enabled="+s.physicalProductionEnabled+" | PENDING="+s.pendingProduction+
                " | ultima="+s.lastProductionAt+" | receita="+s.pendingRecipe);
        }
        if(count==0)ok(player.createCommandSourceStack(),"Producao fisica desativada para todas as comunidades.");
        return 1;
    }
    private int corridorControl(ServerPlayer player,UUID a,UUID b,boolean enabled){
        var l=ledger();var w=l.world();
        if(enabled){
            var sa=w.settlement(a);var sb=w.settlement(b);
            if(sa==null||sb==null||sa.warehouse==null||sb.warehouse==null||
               loadedWarehouse(player.serverLevel(),sa.warehouse)==null||
               loadedWarehouse(player.serverLevel(),sb.warehouse)==null)
                return err(player.createCommandSourceStack(),"Os dois barris da mesma dimensao precisam estar carregados.");
        }
        boolean changed=enabled?w.bindCorridor(l,a,b,now(player.getServer())):w.cancelCorridor(l,a,b);
        try{store.save();}catch(IOException bad){throw new IllegalStateException("Falha ao gravar corredor",bad);}
        ok(player.createCommandSourceStack(),"Corredor "+(enabled?"APROVADO":"CANCELADO")+
           " "+a+" / "+b+(changed?"":" (inalterado)"));return 1;
    }
    private int corridorStatus(ServerPlayer player){
        int count=0;
        for(var pair:ledger().world().pairs())if(pair.corridor!=null){
            count++;var route=pair.corridor;
            ok(player.createCommandSourceStack(),"Corredor "+pair.first+" -> "+pair.second+
                " | "+route.nextStop+"/"+route.stops.size()+" | courier="+route.courier+
                " | ready="+route.ready()+" | PENDING="+pair.pendingPhysical);
        }
        if(count==0)ok(player.createCommandSourceStack(),"Nenhum corredor de comércio aprovado.");
        return 1;
    }
    /** Venue is an OP-bound existing barrel; opt-in defaults OFF on old saves. */
    private int festivalControl(ServerPlayer player,UUID community,boolean enabled){
        var l=ledger();var state=l.world().settlement(community);
        if(enabled && (state==null||state.warehouse==null||
            loadedWarehouse(player.serverLevel(),state.warehouse)==null))
            return err(player.createCommandSourceStack(),"Vincule um barril da comunidade nesta dimensao antes de habilitar o evento.");
        boolean changed=l.world().setFestivalEnabled(l,community,enabled,now(player.getServer()));
        try{store.save();}catch(IOException problem){throw new IllegalStateException("Falha ao salvar autorizacao de eventos",problem);}
        ok(player.createCommandSourceStack(),"Participacao em eventos de "+community+": "+
            (enabled?"ATIVADA":"DESATIVADA")+(changed?"":" (inalterada)"));return 1;
    }
    private int festivalStatus(ServerPlayer player){
        var l=ledger();int total=0;
        for(var s:l.world().settlements())if(s.festivalEnabled||s.festivalStartedAt>0){
            total++;
            ok(player.createCommandSourceStack(),s.community+" | eventos "+(s.festivalEnabled?"ON":"OFF")+
                " | evento="+s.lastEventKind+" | inicio="+s.festivalStartedAt+
                " | fim="+s.festivalUntil+" | participantes="+s.festivalAttendees.size());
        }
        if(total==0)ok(player.createCommandSourceStack(),"Nenhuma participacao cultural autorizada. OP: /tribes festival enable <uuid>");
        return 1;
    }
    private void processFestivalGatherings(CommunityLedger l,Map<UUID,List<Mob>> active,long tick){
        int visited=0;
        for(var entry:active.entrySet()){
            if(visited>=72)break;
            int local=0;
            var s=l.world().settlement(entry.getKey());
            if(s==null||!s.festivalEnabled||s.warehouse==null||s.festivalStartedAt==0||
                tick<s.festivalStartedAt||tick>=s.festivalUntil)continue;
            for(Mob npc:entry.getValue()){
                if(visited>=72 || local>=8)break;
                visited++;local++;
                if(s.festivalAttendees.contains(npc.getUUID()))continue;
                if(!(npc.level() instanceof ServerLevel level))continue;
                var member=l.member(npc.getUUID());
                if(member==null)continue;
                var site=s.warehouse;
                var pos=new BlockPos(site.x(),site.y(),site.z());
                boolean same=level.dimension().location().toString().equals(site.dimension());
                boolean loaded=same&&level.hasChunkAt(pos)&&
                    level.getBlockEntity(pos) instanceof net.minecraft.world.level.block.entity.BarrelBlockEntity;
                double distance=npc.distanceToSqr(site.x()+0.5,site.y()+0.5,site.z()+0.5);
                boolean idle=npc.getNavigation().isDone();
                boolean fight=npc.getTarget()!=null;
                boolean ordered=member.order!=CommunityLedger.Order.NONE;
                if(FestivalPolicy.mayAttend(npc.isAlive(),idle,fight,ordered,same,loaded,distance)){
                    if(l.world().attendFestival(l,entry.getKey(),npc.getUUID(),tick))
                        level.sendParticles(ParticleTypes.HAPPY_VILLAGER,site.x()+0.5,site.y()+1.3,
                            site.z()+0.5,5,0.5,0.4,0.5,0.02);
                }else if(FestivalPolicy.mayApproach(npc.isAlive(),idle,fight,ordered,same,loaded,distance)){
                    npc.getNavigation().moveTo(site.x()+0.5,site.y()+1,site.z()+0.5,0.60);
                }
            }
        }
    }
    private int physicalTradeStatus(ServerPlayer player){
        var l=ledger();int found=0;
        for(var state:l.world().settlements())if(state.autonomousTradeEnabled){
            found++;ok(player.createCommandSourceStack(),"Auto-trade habilitada: "+state.community+
                " | barril="+state.warehouse);
        }
        for(var pair:l.world().pairs())if(pair.pendingPhysical||pair.lastPhysicalTradeAt>0){
            found++;ok(player.createCommandSourceStack(),"Par "+pair.first+" / "+pair.second+
                " | ultima reserva="+pair.lastPhysicalTradeAt+
                " | pendente="+pair.pendingPhysical);
        }
        if(found==0)ok(player.createCommandSourceStack(),"Nenhuma troca fisica registrada.");
        return 1;
    }
    /** 0.8.2 read-only dry run; checks occupancy/support without reserving or placing. */
    private int civicBuildPreview(ServerPlayer player,String project){
        var l=ledger();var city=l.ledBy(player.getUUID());
        if(city==null)return err(player.createCommandSourceStack(),"Voce nao lidera uma comunidade.");
        var state=l.civic().state(city.id);
        if(state==null||!state.completed.contains(project)||CivicDevelopment.design(city.culture).project(project)==null)
            return err(player.createCommandSourceStack(),"Projeto nao concluido para esta cultura.");
        var settlement=l.world().settlement(city.id);
        if(settlement!=null && settlement.builds.containsKey(project))
            return err(player.createCommandSourceStack(),"Projeto ja reservado ou construido: inspecione /tribes civic build status.");
        var level=player.serverLevel();
        var id=new ResourceLocation("tribesofmca","civic/"+city.culture.substring("tribesofmca:".length())+"/"+project);
        var maybeTemplate=level.getStructureManager().get(id);
        if(maybeTemplate.isEmpty())return err(player.createCommandSourceStack(),"Template nao encontrado: "+id);
        var size=new BlockPos(maybeTemplate.get().getSize());
        if(size.getX()<1||size.getY()<1||size.getZ()<1||size.getX()>32||size.getY()>24||size.getZ()>32)
            return err(player.createCommandSourceStack(),"Template excede os limites seguros.");
        var anchor=player.blockPosition().relative(player.getDirection(),6);
        boolean residents=culturalMembers(player,32,false).stream().anyMatch(n->city.members.contains(n.getUUID()));
        if(!residents)return err(player.createCommandSourceStack(),"Morador adulto da comunidade requerido a ate 32 blocos.");
        var safety=ConstructionWorldGuard.inspect(level,anchor,size,true);
        if(!safety.allowed())return err(player.createCommandSourceStack(),"PREVIEW BLOQUEADA: "+safety.reason());
        int checked=size.getX()*size.getY()*size.getZ();
        ok(player.createCommandSourceStack(),"PREVIEW OK: "+id+" em "+anchor+" dimensoes "+size+
            " | "+checked+" blocos de volume verificados | nenhum bloco ou save alterado. "+
            "Para colocar (OP): /tribes civic build "+project);
        return 1;
    }
    /** Operator-only opt-in placement. Strict air/solid-ground/loaded-chunk
     * checks avoid changing villages or protected third-party structures by default.
     * Reservation is saved BEFORE blocks; crash leaves PENDING for manual audit.
     */
    private int civicBuild(ServerPlayer player,String project) {
        var l=ledger();var city=l.ledBy(player.getUUID());
        if(city==null)return err(player.createCommandSourceStack(),"Voce precisa liderar a comunidade.");
        var state=l.civic().state(city.id);
        if(state==null||!state.completed.contains(project))
            return err(player.createCommandSourceStack(),"Conclua primeiro esse projeto civico.");
        var world=player.serverLevel();
        var templateId=new ResourceLocation("tribesofmca","civic/"+
            city.culture.substring("tribesofmca:".length())+"/"+project);
        var found=world.getStructureManager().get(templateId);
        if(found.isEmpty())return err(player.createCommandSourceStack(),"Template NBT ausente: "+templateId);
        StructureTemplate template=found.get();
        BlockPos size=new BlockPos(template.getSize());
        if(size.getX()<1||size.getX()>32||size.getY()<1||size.getY()>24||size.getZ()<1||size.getZ()>32)
            return err(player.createCommandSourceStack(),"Template fora dos limites seguros: "+size);
        BlockPos anchor=player.blockPosition().relative(player.getDirection(),6);
        // Shared world/claims/worldborder/spawn checks: admin permission alone is
        // not authenticated land-claim consent. No blocks or save mutated yet.
        var safety=ConstructionWorldGuard.inspect(world,anchor,size,true);
        if(!safety.allowed())return err(player.createCommandSourceStack(),"Obra bloqueada: "+safety.reason());
        // Ensure at least one live community resident is present: cannot build a
        // remote ghost settlement anywhere in the world.
        boolean residents=culturalMembers(player,32,false).stream().anyMatch(n->city.members.contains(n.getUUID()));
        if(!residents)return err(player.createCommandSourceStack(),"Exige morador da sua comunidade a ate 32 blocos.");
        long tick=now(player.getServer());
        l.world().reserveBuild(l,player.getUUID(),project,world.dimension().location().toString(),
            anchor.getX(),anchor.getY(),anchor.getZ(),tick);
        // Do not use flush() here: it swallows failures. Durability is mandatory.
        try{store.save();}catch(IOException io){throw new IllegalStateException("Falha ao salvar reserva; mundo preservado",io);}
        boolean placed=template.placeInWorld(world,anchor,anchor,
            new StructurePlaceSettings().setIgnoreEntities(true),world.random,3);
        if(!placed)throw new IllegalStateException("Placement failed; PENDING retained to prevent duplicate blocks. Inspect area manually.");
        l.world().confirmBuild(l,city.id,project,tick);
        try{store.save();}catch(IOException io){throw new IllegalStateException("Blocos colocados mas gravacao falhou: nao repita /build; verifique o save",io);}
        ok(player.createCommandSourceStack(),"Estrutura colocada: "+templateId+
           " em "+anchor+" | projeto vinculado ao save da comunidade.");return 1;
    }
    private int civicBuildStatus(ServerPlayer player){
        var c=ledger().ledBy(player.getUUID());
        if(c==null)return err(player.createCommandSourceStack(),"Voce nao lidera comunidade.");
        var state=ledger().world().settlement(c.id);
        if(state==null||state.builds.isEmpty()){
            ok(player.createCommandSourceStack(),"Sem construcoes reservadas. OP: /tribes civic build <projeto_concluido>");return 1;
        }
        for(var b:state.builds.values())ok(player.createCommandSourceStack(),b.project+" = "+b.placement+
            " | "+b.dimension+" ("+b.x+","+b.y+","+b.z+")");
        return 1;
    }
    private int mutiny(ServerPlayer player){
        var c=ledger().ledBy(player.getUUID());if(c==null)return err(player.createCommandSourceStack(),"Voce nao lidera tripulacao.");
        long remaining=(c.phase==CommunityLedger.Phase.CONSPIRACY||c.phase==CommunityLedger.Phase.ULTIMATUM)
                ?Math.max(0,1200-(now(player.getServer())-c.phaseSince)):0;
        ok(player.createCommandSourceStack(),"Fase="+c.phase+" | lider rebelde="+c.rebelLeader+
                " | proxima fase em "+(remaining/20)+"s | rescaldo ate tick "+c.cooldownUntil);return 1;
    }
    private int yieldCaptain(ServerPlayer player){
        ledger().yield(player.getUUID(),now(player.getServer()));flush();
        ok(player.createCommandSourceStack(),"Voce entregou a lideranca e recebeu 60s de protecao politica (sem imunidade a dano externo).");return 1;
    }
    private int resolve(ServerPlayer player){ledger().settle(player.getUUID(),false,now(player.getServer()));flush();ok(player.createCommandSourceStack(),"Conflito encerrado com tregua; rescaldo registrado.");return 1;}
    @SubscribeEvent public void onCommands(RegisterCommandsEvent event){
        LiteralArgumentBuilder<CommandSourceStack> root=Commands.literal("tribes");
        root.then(Commands.literal("townstead").then(Commands.literal("inspect")
            .executes(ctx->guard(ctx.getSource(),this::townsteadInspect))));
        root.then(Commands.literal("culture")
            .then(Commands.literal("list").executes(ctx->guard(ctx.getSource(),this::cultureList)))
            .then(Commands.literal("inspect").executes(ctx->guard(ctx.getSource(),this::cultureInspect))));
        root.then(Commands.literal("kingdoms")
            .then(Commands.literal("introduce").executes(ctx->guard(ctx.getSource(),p->
                kingdomsCivic(p,KingdomsCivicActionBridge.Action.INTRODUCTION))))
            .then(Commands.literal("commissions").executes(ctx->guard(ctx.getSource(),p->
                kingdomsCivic(p,KingdomsCivicActionBridge.Action.COMMISSIONS)))));
        root.then(Commands.literal("politics")
            .then(Commands.literal("regency")
                .then(Commands.literal("appoint")
                    .then(Commands.argument("kingdom",StringArgumentType.string())
                        .then(Commands.argument("regent_uuid",StringArgumentType.word())
                            .executes(ctx->guard(ctx.getSource(),p->kingdomsPolitical(p,
                                KingdomsPoliticalOperations.Action.APPOINT_REGENT,
                                StringArgumentType.getString(ctx,"kingdom"),
                                parseCrew(StringArgumentType.getString(ctx,"regent_uuid")),null,List.of()))))))
                .then(Commands.literal("end")
                    .then(Commands.argument("kingdom",StringArgumentType.string())
                        .executes(ctx->guard(ctx.getSource(),p->kingdomsPolitical(p,
                            KingdomsPoliticalOperations.Action.END_REGENCY,
                            StringArgumentType.getString(ctx,"kingdom"),null,null,List.of()))))))
            .then(Commands.literal("election")
                .then(Commands.literal("open")
                    .then(Commands.argument("kingdom",StringArgumentType.string())
                        .then(Commands.argument("candidate_a",StringArgumentType.word())
                            .then(Commands.argument("candidate_b",StringArgumentType.word())
                                .executes(ctx->guard(ctx.getSource(),p->kingdomsPolitical(p,
                                    KingdomsPoliticalOperations.Action.OPEN_ELECTION,
                                    StringArgumentType.getString(ctx,"kingdom"),null,null,List.of(
                                        parseCrew(StringArgumentType.getString(ctx,"candidate_a")),
                                        parseCrew(StringArgumentType.getString(ctx,"candidate_b"))))))))))
                .then(Commands.literal("vote")
                    .then(Commands.argument("election_uuid",StringArgumentType.word())
                        .then(Commands.argument("candidate_uuid",StringArgumentType.word())
                            .executes(ctx->guard(ctx.getSource(),p->kingdomsPolitical(p,
                                KingdomsPoliticalOperations.Action.CAST_BALLOT,"minecraft:kingdom",
                                parseCrew(StringArgumentType.getString(ctx,"election_uuid")),
                                parseCrew(StringArgumentType.getString(ctx,"candidate_uuid")),List.of()))))))
                .then(Commands.literal("close")
                    .then(Commands.argument("election_uuid",StringArgumentType.word())
                        .executes(ctx->guard(ctx.getSource(),p->kingdomsPolitical(p,
                            KingdomsPoliticalOperations.Action.CLOSE_ELECTION,"minecraft:kingdom",
                            parseCrew(StringArgumentType.getString(ctx,"election_uuid")),null,List.of())))))));
        root.then(Commands.literal("jurisdiction")
            .then(Commands.literal("inspect").executes(ctx->guard(ctx.getSource(),this::cultureInspect))));
        root.then(dwarves.commands());
        root.then(Commands.literal("crew")
            .then(Commands.literal("found").executes(ctx->guard(ctx.getSource(),p->found(p,false))))
            .then(Commands.literal("force").requires(src->src.hasPermission(2)).executes(ctx->guard(ctx.getSource(),p->found(p,true))))
            .then(Commands.literal("recruit").executes(ctx->guard(ctx.getSource(),this::recruit)))
            .then(Commands.literal("status").executes(ctx->guard(ctx.getSource(),this::status)))
            .then(Commands.literal("roster").executes(ctx->guard(ctx.getSource(),this::roster)))
             .then(Commands.literal("inspect").executes(ctx->guard(ctx.getSource(),this::inspect)))
            .then(Commands.literal("village").executes(ctx->guard(ctx.getSource(),this::village))));
        root.then(Commands.literal("civic")
            .then(Commands.literal("status").executes(ctx->guard(ctx.getSource(),this::civicStatus)))
            .then(Commands.literal("catalog").executes(ctx->guard(ctx.getSource(),this::civicCatalog)))
            .then(Commands.literal("assign").then(Commands.argument("job",StringArgumentType.word())
                .executes(ctx->guard(ctx.getSource(),player->civicAssign(player,StringArgumentType.getString(ctx,"job"))))))
            .then(Commands.literal("project").then(Commands.argument("project_id",StringArgumentType.word())
                .executes(ctx->guard(ctx.getSource(),player->civicProject(player,StringArgumentType.getString(ctx,"project_id"))))))
            .then(Commands.literal("build")
                .then(Commands.literal("site").requires(src->src.hasPermission(2))
                    .then(Commands.literal("cancel")
                        .then(Commands.argument("community_uuid",StringArgumentType.word())
                            .then(Commands.argument("project_id",StringArgumentType.word())
                                .executes(ctx->guard(ctx.getSource(),p->civicRevokeBuildSite(p,
                                    parseCrew(StringArgumentType.getString(ctx,"community_uuid")),
                                    StringArgumentType.getString(ctx,"project_id")))))))
                    .then(Commands.argument("community_uuid",StringArgumentType.word())
                        .then(Commands.argument("project_id",StringArgumentType.word())
                            .executes(ctx->guard(ctx.getSource(),p->civicBindBuildSite(p,
                                parseCrew(StringArgumentType.getString(ctx,"community_uuid")),
                                StringArgumentType.getString(ctx,"project_id")))))))
                .then(Commands.literal("status").executes(ctx->guard(ctx.getSource(),this::civicBuildStatus)))
                .then(Commands.literal("preview").requires(src->src.hasPermission(2))
                    .then(Commands.argument("project_id",StringArgumentType.word())
                        .executes(ctx->guard(ctx.getSource(),player->civicBuildPreview(player,
                            StringArgumentType.getString(ctx,"project_id"))))))
                .then(Commands.argument("project_id",StringArgumentType.word()).requires(src->src.hasPermission(2))
                    .executes(ctx->guard(ctx.getSource(),player->civicBuild(player,StringArgumentType.getString(ctx,"project_id")))))));
        root.then(Commands.literal("festival")
            .then(Commands.literal("status").executes(ctx->guard(ctx.getSource(),this::festivalStatus)))
            .then(Commands.literal("enable").requires(src->src.hasPermission(2))
                .then(Commands.argument("community_uuid",StringArgumentType.word())
                    .executes(ctx->guard(ctx.getSource(),p->festivalControl(p,
                        parseCrew(StringArgumentType.getString(ctx,"community_uuid")),true)))))
            .then(Commands.literal("disable").requires(src->src.hasPermission(2))
                .then(Commands.argument("community_uuid",StringArgumentType.word())
                    .executes(ctx->guard(ctx.getSource(),p->festivalControl(p,
                        parseCrew(StringArgumentType.getString(ctx,"community_uuid")),false))))));
        root.then(Commands.literal("economy")
            .then(Commands.literal("status").executes(ctx->guard(ctx.getSource(),this::economyStatus)))
            .then(Commands.literal("trade").then(Commands.argument("community_uuid",StringArgumentType.word())
                .executes(ctx->guard(ctx.getSource(),player->economyTrade(player,
                    parseCrew(StringArgumentType.getString(ctx,"community_uuid")))))))
            .then(Commands.literal("warehouse").requires(src->src.hasPermission(2))
                .then(Commands.literal("status").executes(ctx->guard(ctx.getSource(),this::warehouseStatus)))
                .then(Commands.literal("bind").then(Commands.argument("community_uuid",StringArgumentType.word())
                    .executes(ctx->guard(ctx.getSource(),p->warehouseBind(p,
                        parseCrew(StringArgumentType.getString(ctx,"community_uuid"))))))))
            .then(Commands.literal("production").requires(src->src.hasPermission(2))
                .then(Commands.literal("status").executes(ctx->guard(ctx.getSource(),this::physicalProductionStatus)))
                .then(Commands.argument("community_uuid",StringArgumentType.word())
                    .then(Commands.literal("enable").executes(ctx->guard(ctx.getSource(),p->physicalProductionControl(p,
                        parseCrew(StringArgumentType.getString(ctx,"community_uuid")),true))))
                    .then(Commands.literal("disable").executes(ctx->guard(ctx.getSource(),p->physicalProductionControl(p,
                        parseCrew(StringArgumentType.getString(ctx,"community_uuid")),false))))))
            .then(Commands.literal("corridor").requires(src->src.hasPermission(2))
                .then(Commands.literal("status").executes(ctx->guard(ctx.getSource(),this::corridorStatus)))
                .then(Commands.literal("register")
                    .then(Commands.argument("first_uuid",StringArgumentType.word())
                        .then(Commands.argument("second_uuid",StringArgumentType.word())
                            .executes(ctx->guard(ctx.getSource(),p->corridorControl(p,
                                parseCrew(StringArgumentType.getString(ctx,"first_uuid")),
                                parseCrew(StringArgumentType.getString(ctx,"second_uuid")),true))))))
                .then(Commands.literal("cancel")
                    .then(Commands.argument("first_uuid",StringArgumentType.word())
                        .then(Commands.argument("second_uuid",StringArgumentType.word())
                            .executes(ctx->guard(ctx.getSource(),p->corridorControl(p,
                                parseCrew(StringArgumentType.getString(ctx,"first_uuid")),
                                parseCrew(StringArgumentType.getString(ctx,"second_uuid")),false)))))))
            .then(Commands.literal("physical").requires(src->src.hasPermission(2))
                .then(Commands.literal("status").executes(ctx->guard(ctx.getSource(),this::physicalTradeStatus)))
                .then(Commands.literal("auto")
                    .then(Commands.argument("community_uuid",StringArgumentType.word())
                        .then(Commands.literal("enable").executes(ctx->guard(ctx.getSource(),p->autonomousTradeControl(p,
                            parseCrew(StringArgumentType.getString(ctx,"community_uuid")),true))))
                        .then(Commands.literal("disable").executes(ctx->guard(ctx.getSource(),p->autonomousTradeControl(p,
                            parseCrew(StringArgumentType.getString(ctx,"community_uuid")),false))))))
                .then(Commands.literal("trade")
                    .then(Commands.argument("first_uuid",StringArgumentType.word())
                        .then(Commands.argument("second_uuid",StringArgumentType.word())
                            .executes(ctx->guard(ctx.getSource(),p->physicalTrade(p,
                                parseCrew(StringArgumentType.getString(ctx,"first_uuid")),
                                parseCrew(StringArgumentType.getString(ctx,"second_uuid"))))))))));
        root.then(Commands.literal("wardrobe")
            .then(Commands.literal("headgear").requires(src->src.hasPermission(2))
                .then(Commands.literal("equip").executes(ctx->guard(ctx.getSource(),p->wardrobeHeadgear(p,false))))
                .then(Commands.literal("remove").executes(ctx->guard(ctx.getSource(),p->wardrobeHeadgear(p,true)))))
            .then(Commands.literal("status").executes(ctx->guard(ctx.getSource(),this::wardrobeStatus)))
            .then(Commands.literal("apply").requires(src->src.hasPermission(2))
                .then(Commands.literal("a").executes(ctx->guard(ctx.getSource(),p->wardrobeApply(p,WardrobeCatalog.Variant.A))))
                .then(Commands.literal("b").executes(ctx->guard(ctx.getSource(),p->wardrobeApply(p,WardrobeCatalog.Variant.B))))));
        root.then(Commands.literal("social")
            .then(Commands.literal("native").then(Commands.literal("status")
                .executes(ctx->guard(ctx.getSource(),this::nativeDialogueStatus))))
            .then(Commands.literal("topics").executes(ctx->guard(ctx.getSource(),this::culturalTopics)))
            .then(Commands.literal("topic")
                .then(Commands.argument("member_uuid",StringArgumentType.word())
                    .then(Commands.argument("topic_id",StringArgumentType.word())
                        .executes(ctx->guard(ctx.getSource(),p->culturalTopic(p,
                            parseCrew(StringArgumentType.getString(ctx,"member_uuid")),
                            StringArgumentType.getString(ctx,"topic_id")))))))
            .then(Commands.literal("menu").executes(ctx->guard(ctx.getSource(),this::socialMenu)))
            .then(Commands.literal("choose")
                .then(Commands.argument("member_uuid",StringArgumentType.word())
                    .then(Commands.argument("action",StringArgumentType.word()).executes(ctx->guard(ctx.getSource(),p->{
                        UUID uuid=UUID.fromString(StringArgumentType.getString(ctx,"member_uuid"));
                        CommunityLedger.SocialAction action=CommunityLedger.SocialAction.valueOf(
                            StringArgumentType.getString(ctx,"action").toUpperCase(Locale.ROOT));
                        return socialChoose(p,uuid,action);
                    })))))
            .then(Commands.literal("status").executes(ctx->guard(ctx.getSource(),this::socialStatus)))
            .then(Commands.literal("rumors").executes(ctx->guard(ctx.getSource(),this::socialRumors)))
            .then(Commands.literal("greet").executes(ctx->guard(ctx.getSource(),p->socialTalk(p,CommunityLedger.SocialAction.GREET))))
            .then(Commands.literal("listen").executes(ctx->guard(ctx.getSource(),p->socialTalk(p,CommunityLedger.SocialAction.LISTEN))))
            .then(Commands.literal("apologize").executes(ctx->guard(ctx.getSource(),p->socialTalk(p,CommunityLedger.SocialAction.APOLOGIZE))))
            .then(Commands.literal("threaten").executes(ctx->guard(ctx.getSource(),p->socialTalk(p,CommunityLedger.SocialAction.THREATEN))))
            .then(Commands.literal("parley").executes(ctx->guard(ctx.getSource(),p->socialTalk(p,CommunityLedger.SocialAction.PARLEY)))));
        root.then(Commands.literal("seapost")
            .then(Commands.literal("status").executes(ctx->guard(ctx.getSource(),this::seapostStatus)))
            .then(Commands.literal("enable").requires(src->src.hasPermission(2)).executes(ctx->guard(ctx.getSource(),p->seapostToggle(p,true))))
            .then(Commands.literal("disable").requires(src->src.hasPermission(2)).executes(ctx->guard(ctx.getSource(),p->seapostToggle(p,false))))
            .then(Commands.literal("scan").requires(src->src.hasPermission(2)).executes(ctx->guard(ctx.getSource(),this::seapostScan))));
        root.then(Commands.literal("ship")
            .then(Commands.literal("inspect").executes(ctx->guard(ctx.getSource(),this::shipInspect)))
            .then(Commands.literal("register").requires(src->src.hasPermission(2))
                .then(Commands.argument("ship_id",StringArgumentType.word())
                    .executes(ctx->guard(ctx.getSource(),p->shipRegister(p,StringArgumentType.getString(ctx,"ship_id")))))));
        root.then(Commands.literal("order")
            .then(Commands.literal("follow").executes(ctx->guard(ctx.getSource(),p->order(p,CommunityLedger.Order.FOLLOW))))
            .then(Commands.literal("hold").executes(ctx->guard(ctx.getSource(),p->order(p,CommunityLedger.Order.HOLD))))
            .then(Commands.literal("guard").executes(ctx->guard(ctx.getSource(),p->order(p,CommunityLedger.Order.GUARD))))
            .then(Commands.literal("retreat").executes(ctx->guard(ctx.getSource(),p->order(p,CommunityLedger.Order.RETREAT)))));
        root.then(Commands.literal("officer")
            .then(Commands.literal("first_mate").executes(ctx->guard(ctx.getSource(),p->officer(p,CommunityLedger.Role.FIRST_MATE))))
            .then(Commands.literal("quartermaster").executes(ctx->guard(ctx.getSource(),p->officer(p,CommunityLedger.Role.QUARTERMASTER))))
            .then(Commands.literal("guard").executes(ctx->guard(ctx.getSource(),p->officer(p,CommunityLedger.Role.GUARD)))));
        root.then(Commands.literal("captain")
            .then(Commands.literal("resign").executes(ctx->guard(ctx.getSource(),this::resign)))
            .then(Commands.literal("claim").executes(ctx->guard(ctx.getSource(),this::claimCaptain))));
        root.then(Commands.literal("doctor").requires(src->src.hasPermission(2))
            .executes(ctx->guard(ctx.getSource(),this::doctor)));
        root.then(Commands.literal("debug").requires(src->src.hasPermission(2))
            .then(Commands.literal("provoke").executes(ctx->guard(ctx.getSource(),this::debugProvoke)))
            .then(Commands.literal("diagnostics").executes(ctx->guard(ctx.getSource(),this::diagnostics))));
        var diplomacy=Commands.literal("diplomacy")
            .then(Commands.literal("status").executes(ctx->guard(ctx.getSource(),this::diplomacyStatus)));
        for(String action:List.of("offer","accept","denounce","peace","peace_accept")){
            diplomacy.then(Commands.literal(action)
                .then(Commands.argument("crew_uuid",StringArgumentType.word()).executes(ctx->guard(ctx.getSource(),
                    player->diplomacyAction(player,action,parseCrew(StringArgumentType.getString(ctx,"crew_uuid")))))));
        }
        diplomacy.then(Commands.literal("exchange")
            .then(Commands.literal("offer").then(Commands.argument("community_uuid",StringArgumentType.word())
                .executes(ctx->guard(ctx.getSource(),p->exchangeAction(p,"offer",parseCrew(StringArgumentType.getString(ctx,"community_uuid")))))))
            .then(Commands.literal("accept").then(Commands.argument("community_uuid",StringArgumentType.word())
                .executes(ctx->guard(ctx.getSource(),p->exchangeAction(p,"accept",parseCrew(StringArgumentType.getString(ctx,"community_uuid"))))))));
        root.then(diplomacy);
        root.then(Commands.literal("mutiny")
            .then(Commands.literal("status").executes(ctx->guard(ctx.getSource(),this::mutiny)))
            .then(Commands.literal("resolve").executes(ctx->guard(ctx.getSource(),this::resolve)))
            .then(Commands.literal("yield").executes(ctx->guard(ctx.getSource(),this::yieldCaptain))));
        dev.arandu.tribes.naval.LivingShipsCommands.registerSubcommands(root);
        dev.arandu.tribes.inspector.InspectorCommands.registerSubcommands(root);
        LivingWorldSimulateCommands.registerSubcommands(root);
        dev.arandu.tribes.chronicle.ChronicleCommands.registerSubcommands(root);
        dev.arandu.tribes.livingworld.LivingWorldCommands.registerSubcommands(root);
        event.getDispatcher().register(root);
    }
}
