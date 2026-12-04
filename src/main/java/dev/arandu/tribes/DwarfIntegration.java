package dev.arandu.tribes;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.arguments.StringArgumentType;
import dev.arandu.tribes.politics.*;
import java.util.*;
import java.util.function.Supplier;
import net.minecraft.commands.*;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.*;
import net.minecraft.world.entity.*;
import net.minecraft.world.level.block.entity.BarrelBlockEntity;
import net.minecraft.world.level.storage.LevelResource;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.event.server.ServerStoppingEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.registries.ForgeRegistries;

/** Optional adapters: native dwarves remain native; agreements belong exclusively to Tribes. */
final class DwarfIntegration {
    private final Supplier<CommunityLedger> ledger;
    private DwarfRelationsStore store;
    private boolean unavailable;
    DwarfIntegration(Supplier<CommunityLedger> ledger){this.ledger=ledger;}
    @SubscribeEvent public void stop(ServerStoppingEvent event){store=null;unavailable=false;}
    private DwarfRelationsStore data(ServerPlayer player) throws java.io.IOException {
        if(unavailable)throw new IllegalStateException("Dados diplomaticos indisponiveis; arquivo preservado");
        if(store==null)try {
            store=new DwarfRelationsStore(player.server.getWorldPath(LevelResource.ROOT).resolve("data/tribesofmca_dwarves_v1.properties"));
        }catch(java.io.IOException failure){unavailable=true;throw failure;}
        return store;
    }
    LiteralArgumentBuilder<CommandSourceStack> commands() {
        var root=Commands.literal("dwarves");
        for(String action:List.of("inspect","register","greet","pact","trade")) {
            var node=Commands.literal(action);
            if(action.equals("register")||action.equals("trade"))node.requires(s->s.hasPermission(2));
            node.then(Commands.argument("npc_uuid",StringArgumentType.word()).executes(ctx->{
                try{return run(ctx.getSource().getPlayerOrException(),action,UUID.fromString(StringArgumentType.getString(ctx,"npc_uuid")));}
                catch(Exception failure){ctx.getSource().sendFailure(Component.literal(failure.getMessage()==null?failure.getClass().getSimpleName():failure.getMessage()));return 0;}
            }));
            root.then(node);
        }
        return root;
    }
    private Mob npc(ServerPlayer player,UUID id) {
        Entity e=player.serverLevel().getEntity(id);
        String type=e==null?null:String.valueOf(ForgeRegistries.ENTITY_TYPES.getKey(e.getType()));
        if(!(e instanceof Mob mob)||!DwarfIdentityPolicy.supports(type)||!mob.isAlive()||player.distanceToSqr(mob)>64)
            throw new IllegalArgumentException("Exige anao nativo vivo, carregado e a ate 8 blocos");
        return mob;
    }
    private double reputation(ServerPlayer player,Mob npc) {
        String namespace=ForgeRegistries.ENTITY_TYPES.getKey(npc.getType()).getNamespace();
        if(namespace.equals("simpledwarves")) {
            // Read only. Never call Legacy.ensure(), rename a dwarf, or alter its social memory.
            return npc.getPersistentData().getCompound("mca_dwarven_legacy").getCompound("Relationships")
                .getCompound(player.getUUID().toString()).getInt("Trust");
        }
        try {
            Class<?> api=Class.forName("net.nyra.dwarfstyranny.procedures.GetReputationProcedure");
            Object value=api.getMethod("execute",Entity.class).invoke(null,player);
            double rep=((Number)value).doubleValue();
            if(!Double.isFinite(rep))throw new IllegalStateException("Reputacao nao finita");
            return rep;
        }catch(ReflectiveOperationException|LinkageError failure){throw new IllegalStateException("API de reputacao Dwarf's Tyranny indisponivel",failure);}
    }
    private boolean friendly(ServerPlayer player,Mob npc) {
        return npc.getTarget()==null && !(npc instanceof net.minecraft.world.entity.animal.Animal animal && animal.isBaby())
            && !(npc instanceof NeutralMob neutral && neutral.getRemainingPersistentAngerTime()>0)
            && reputation(player,npc)>=0;
    }
    private int run(ServerPlayer player,String action,UUID id) throws Exception {
        Mob npc=npc(player,id);var db=data(player);var l=ledger.get();
        if(l==null)throw new IllegalStateException("Comunidades Tribes indisponiveis");
        String type=ForgeRegistries.ENTITY_TYPES.getKey(npc.getType()).toString();
        if(action.equals("register")) {
            if(!friendly(player,npc))throw new IllegalArgumentException("Anao hostil, jovem ou reputacao nativa negativa");
            claims();
            var hit=player.pick(6,0.0F,false);
            if(!(hit instanceof BlockHitResult block)||hit.getType()!=net.minecraft.world.phys.HitResult.Type.BLOCK)
                throw new IllegalArgumentException("Olhe para um barril dedicado a ate 6 blocos");
            BlockPos pos=block.getBlockPos();var barrel=barrel(player.serverLevel(),pos);
            if(!barrel.canOpen(player)||npc.distanceToSqr(pos.getX()+.5,pos.getY()+.5,pos.getZ()+.5)>256)
                throw new IllegalArgumentException("Barril bloqueado ou a mais de 16 blocos do anao");
            String dim=player.serverLevel().dimension().location().toString();
            for(var port:db.ports.values())if(port.dimension().equals(dim)&&new BlockPos(port.x(),port.y(),port.z()).equals(pos))
                throw new IllegalArgumentException("Barril ja pertence a um posto anao");
            for(var town:l.world().settlements())if(town.warehouse!=null && town.warehouse.dimension().equals(dim)
                && new BlockPos(town.warehouse.x(),town.warehouse.y(),town.warehouse.z()).equals(pos))
                throw new IllegalArgumentException("Barril ja pertence a uma tribo");
            db.register(new DwarfRelationsStore.Port(id,type,dim,pos.getX(),pos.getY(),pos.getZ()));persist(db);
            message(player,"Posto comercial registrado para representante "+id+". Entidade, inventario e governo nativos preservados.");return 1;
        }
        var community=l.ledBy(player.getUUID());
        if(action.equals("inspect")) {
            String extra="";
            if(community!=null && db.ports.containsKey(id)) {
                var r=db.relation(community.id,id);extra=" | confianca local="+r.trust+" | pacto="+r.pact+" | PENDING="+r.pending+" | recibo="+r.receipt;
            }
            var legacy=npc.getPersistentData().getCompound("mca_dwarven_legacy");
            message(player,type+" | reputacao nativa="+reputation(player,npc)+" | posto="+db.ports.containsKey(id)
                +" | Legacy="+net.minecraftforge.fml.ModList.get().isLoaded("mca_dwarven_legacy")
                +(legacy.hasUUID("Settlement")?" | hall Legacy="+legacy.getUUID("Settlement"):"")+extra);return 1;
        }
        if(community==null)throw new IllegalArgumentException("Exige lider jogador de uma comunidade Tribes");
        var r=db.relation(community.id,id);long tick=player.server.overworld().getGameTime();
        boolean friendly=friendly(player,npc);
        if(!friendly)throw new IllegalArgumentException("Negociacao recusada: hostilidade, idade ou reputacao nativa");
        if(action.equals("greet")) {DwarfDiplomacy.greet(r,tick);persist(db);message(player,"Contato diplomatico: confianca local="+r.trust);return 1;}
        if(action.equals("pact")) {DwarfDiplomacy.sign(r,true);persist(db);message(player,"Pacto comercial local firmado. Nao altera tratados ou reis nativos.");return 1;}
        claims();
        var port=db.ports.get(id);
        if(!port.type().equals(type)||!port.dimension().equals(player.serverLevel().dimension().location().toString()))throw new IllegalArgumentException("Representante de outro posto/dimensao");
        var town=l.world().settlement(community.id);
        if(town==null||town.warehouse==null||!town.warehouse.dimension().equals(port.dimension()))throw new IllegalArgumentException("Registre o armazem humano na mesma dimensao");
        BlockPos human=new BlockPos(town.warehouse.x(),town.warehouse.y(),town.warehouse.z()),dwarf=new BlockPos(port.x(),port.y(),port.z());
        if(human.equals(dwarf)||human.distSqr(dwarf)>4096||npc.distanceToSqr(dwarf.getX()+.5,dwarf.getY()+.5,dwarf.getZ()+.5)>256)
            throw new IllegalArgumentException("Barris distintos, a ate 64 blocos entre si; anao a ate 16 blocos do posto");
        // A port must never become another human warehouse after registration.
        for(var other:l.world().settlements())if(other.warehouse!=null&&other.warehouse.dimension().equals(port.dimension())
            && new BlockPos(other.warehouse.x(),other.warehouse.y(),other.warehouse.z()).equals(dwarf))throw new IllegalArgumentException("Posto conflita com armazem humano");
        var left=barrel(player.serverLevel(),human);var right=barrel(player.serverLevel(),dwarf);
        if(!left.canOpen(player)||!right.canOpen(player))throw new IllegalArgumentException("Barril bloqueado");
        var plan=PhysicalBarterAdapter.plan(left,right);
        if(plan==null)throw new IllegalArgumentException("Exige estoques complementares de 8 trigo, pedra ou papel e espaco em ambos os barris");
        DwarfDiplomacy.reserve(r,tick,true);persist(db);
        PhysicalBarterAdapter.apply(left,right,plan);
        // Save inventories before clearing the durable retry guard.
        player.serverLevel().getChunkSource().save(true);
        DwarfDiplomacy.confirm(r,tick,plan.quote().receipt());persist(db);
        message(player,"Troca fisica confirmada: "+r.receipt+". Cooldown 12000 ticks.");return 1;
    }
    private void persist(DwarfRelationsStore db) throws java.io.IOException {
        try { db.save(); } catch(java.io.IOException failure) { unavailable=true; throw failure; }
    }
    private static void claims() {
        var mods=ConstructionWorldGuard.unsupportedClaimMods();
        if(!mods.isEmpty())throw new IllegalArgumentException("Troca bloqueada sem ponte de permissoes de claims: "+mods);
    }
    private static BarrelBlockEntity barrel(ServerLevel level,BlockPos pos) {
        if(!level.hasChunkAt(pos)||!(level.getBlockEntity(pos) instanceof BarrelBlockEntity barrel))throw new IllegalArgumentException("Barril dedicado nao carregado");
        if(barrel.getPersistentData().contains("tribes_dwarf_port_invalid"))throw new IllegalArgumentException("Posto indisponivel");
        return barrel;
    }
    private static void message(ServerPlayer player,String text){player.sendSystemMessage(Component.literal(text));}
    @SubscribeEvent public void hurt(LivingHurtEvent event) {
        if(store==null||!(event.getEntity() instanceof Mob npc)||!store.ports.containsKey(npc.getUUID())
            ||!(event.getSource().getEntity() instanceof ServerPlayer player))return;
        var l=ledger.get();var c=l==null?null:l.ledBy(player.getUUID());if(c==null)return;
        DwarfDiplomacy.assault(store.relation(c.id,npc.getUUID()));
        try{store.save();}catch(java.io.IOException failure){unavailable=true;System.err.println("[TribesOfMCA] Dwarf diplomacy save failed; disabled: "+failure);}
    }
}
