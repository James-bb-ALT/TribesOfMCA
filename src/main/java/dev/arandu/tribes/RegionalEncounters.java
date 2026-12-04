package dev.arandu.tribes;

import com.mojang.brigadier.arguments.StringArgumentType;
import dev.arandu.tribes.politics.*;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Supplier;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.UuidArgument;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.registries.ForgeRegistries;

/**
 * Loaded local intercultural encounters and travelers with persistent cooldowns,
 * pairwise personality scripts, and bounded village arrivals.
 */
final class RegionalEncounters {
    private static final long VILLAGE_ARRIVAL_COOLDOWN = 12000L;
    private static final int MAX_TRAVELERS_NEAR_VILLAGE = 2;

    private final Supplier<CommunityLedger> ledger;
    private final Map<Long, Long> villageArrivalCooldowns = new ConcurrentHashMap<>();

    RegionalEncounters(Supplier<CommunityLedger> ledger) {
        this.ledger = ledger;
    }

    @SubscribeEvent
    public void commands(RegisterCommandsEvent event) {
        event.getDispatcher().register(Commands.literal("tribes")
            .then(Commands.literal("region").executes(c -> {
                var p = c.getSource().getPlayerOrException();
                String culture = RegionalCultures.at(p.serverLevel(), p.getBlockX(), p.getBlockZ());
                c.getSource().sendSuccess(() -> Component.literal("Regiao: " + culture + " | centro "
                    + RegionalCulturePolicy.center(p.getBlockX()) + ", "
                    + RegionalCulturePolicy.center(p.getBlockZ())), false);
                return 1;
            }))
            .then(Commands.literal("traveler").requires(s -> s.hasPermission(2))
                .then(Commands.argument("origin", StringArgumentType.word()).executes(c -> {
                    var p = c.getSource().getPlayerOrException();
                    String arg = StringArgumentType.getString(c, "origin").toLowerCase(Locale.ROOT);
                    String origin = arg.startsWith("tribesofmca:") ? arg : "tribesofmca:" + arg;
                    if (!CultureCatalog.supports(origin)) {
                        c.getSource().sendFailure(Component.literal("Cultura desconhecida: " + arg));
                        return 0;
                    }
                    var spawned = spawnForeignTraveler(p.serverLevel(), p.blockPosition(), origin);
                    if (spawned == null) {
                        c.getSource().sendFailure(Component.literal("Nao foi possivel gerar viajante MCA neste local."));
                        return 0;
                    }
                    c.getSource().sendSuccess(() -> Component.literal("Viajante de "
                        + CultureCatalog.require(origin).display() + " chegou: " + spawned.getName().getString()), true);
                    return 1;
                })))
            .then(Commands.literal("encounter_preview")
                .then(Commands.argument("visitor", StringArgumentType.word())
                    .then(Commands.argument("host", StringArgumentType.word()).executes(c -> {
                        var p = c.getSource().getPlayerOrException();
                        String vArg = StringArgumentType.getString(c, "visitor").toLowerCase(Locale.ROOT);
                        String hArg = StringArgumentType.getString(c, "host").toLowerCase(Locale.ROOT);
                        String vc = vArg.startsWith("tribesofmca:") ? vArg : "tribesofmca:" + vArg;
                        String hc = hArg.startsWith("tribesofmca:") ? hArg : "tribesofmca:" + hArg;
                        if (!CultureCatalog.supports(vc) || !CultureCatalog.supports(hc) || vc.equals(hc)) {
                            c.getSource().sendFailure(Component.literal("Informe duas culturas distintas (guarani, haudenosaunee, hausa, maya, nordic, pirates)."));
                            return 0;
                        }
                        var script = InterculturalEncounterCatalog.resolve(vc, hc, CommunityLedger.Stance.NEUTRAL, "stories");
                        p.sendSystemMessage(Component.translatable(script.hostLineKey()));
                        p.sendSystemMessage(Component.translatable(script.visitorLineKey()));
                        p.sendSystemMessage(Component.translatable(script.stanceLineKey()));
                        return 1;
                    }))))
            .then(Commands.literal("chronicle").executes(c -> {
                var p = c.getSource().getPlayerOrException();
                var snap = DiplomacyChronicle.summarize(ledger.get(), 12);
                p.sendSystemMessage(Component.translatable("message.tribesofmca.chronicle.header",
                    snap.communityCount(), snap.relationCount(), snap.alliedCount(), snap.rivalCount()));
                for (String line : snap.communityLines()) p.sendSystemMessage(Component.literal(" - " + line));
                for (String line : snap.relationLines()) p.sendSystemMessage(Component.literal(" * " + line));
                for (String line : snap.eventLines()) p.sendSystemMessage(Component.literal(" > " + line));
                return 1;
            }))
            .then(Commands.literal("migration").requires(s -> s.hasPermission(2))
                .then(Commands.literal("preview").executes(c -> {
                    var p = c.getSource().getPlayerOrException();
                    int count = 0;
                    for (var mob : p.serverLevel().getEntitiesOfClass(Mob.class, p.getBoundingBox().inflate(32), RegionalEncounters::migratable).stream().limit(32).toList()) {
                        p.sendSystemMessage(Component.literal(mob.getName().getString() + " | " + mob.getUUID()));
                        count++;
                    }
                    p.sendSystemMessage(Component.literal("Elegiveis proximos: " + count + ". /tribes migration apply <uuid> muda cultura e preserva roupas."));
                    return count;
                }))
                .then(Commands.literal("apply").then(Commands.argument("npc", UuidArgument.uuid()).executes(c -> {
                    var p = c.getSource().getPlayerOrException();
                    var e = p.serverLevel().getEntity(UuidArgument.getUuid(c, "npc"));
                    if (!(e instanceof Mob npc) || !migratable(npc) || p.distanceToSqr(npc) > 1024
                        || McaCrimeBridge.custody(p.getServer(), npc.getUUID()).blocked()) {
                        c.getSource().sendFailure(Component.literal("NPC inelegivel, em custodia ou fora de 32 blocos."));
                        return 0;
                    }
                    boolean ok = NewVillagerCultures.assign(p.serverLevel(), npc, true);
                    p.sendSystemMessage(Component.literal(ok
                        ? "Cultura migrada; identidade e roupa preservadas."
                        : "API cultural indisponivel; migracao recusada."));
                    return ok ? 1 : 0;
                })))));
    }

    private static boolean migratable(Mob npc) {
        return npc.isAlive() && McaCultureBridge.isMca(npc) && !npc.getPersistentData().getBoolean("tribes_culture_assigned");
    }

    /** Periodically dispatches a foreign traveler near loaded cultural villages when a player is present. */
    @SubscribeEvent
    public void onServerTick(TickEvent.LevelTickEvent event) {
        if (event.phase != TickEvent.Phase.END || !(event.level instanceof ServerLevel level)) return;
        long now = level.getGameTime();
        if (now % 400 != 17 || level.players().isEmpty()) return;

        var player = level.players().get((int) ((now / 400) % level.players().size()));
        var chunkPos = new ChunkPos(player.blockPosition());
        var starts = level.structureManager().startsForStructure(chunkPos, s -> s instanceof CulturalVillageStructure);
        if (starts.isEmpty()) return;

        var start = starts.get(0);
        long regionKey = ((long) start.getChunkPos().x << 32) ^ (start.getChunkPos().z & 0xffffffffL);
        long nextAllowed = villageArrivalCooldowns.getOrDefault(regionKey, 0L);
        if (now < nextAllowed) return;

        String hostCulture = RegionalCultures.at(level, player.getBlockX(), player.getBlockZ());
        if (!CultureCatalog.supports(hostCulture)) return;

        long existingTravelers = level.getEntitiesOfClass(Mob.class, player.getBoundingBox().inflate(64),
            m -> m.isAlive() && m.getPersistentData().getBoolean("tribes_traveler")).size();
        if (existingTravelers >= MAX_TRAVELERS_NEAR_VILLAGE) {
            villageArrivalCooldowns.put(regionKey, now + VILLAGE_ARRIVAL_COOLDOWN / 2);
            return;
        }

        List<String> foreign = new ArrayList<>();
        for (String c : CultureCatalog.ids()) {
            if (!c.equals(hostCulture)) foreign.add(c);
        }
        if (foreign.isEmpty()) return;
        String originCulture = foreign.get((int) Math.floorMod(level.getSeed() ^ now, foreign.size()));

        BlockPos spawnAnchor = player.blockPosition().offset(
            (int) ((now % 17) - 8), 0, (int) (((now / 17) % 17) - 8));
        Mob traveler = spawnForeignTraveler(level, spawnAnchor, originCulture);
        if (traveler != null) {
            villageArrivalCooldowns.put(regionKey, now + VILLAGE_ARRIVAL_COOLDOWN);
            traveler.getNavigation().moveTo(player.getX(), player.getY(), player.getZ(), 0.55);
        }
    }

    /** Handles emissary cultural gift delivery and direct interactive traveler dialogue. */
    @SubscribeEvent
    public void onPlayerInteractEntity(PlayerInteractEvent.EntityInteract event) {
        if (event.getHand() != InteractionHand.MAIN_HAND
            || !(event.getLevel() instanceof ServerLevel level)
            || !(event.getTarget() instanceof Mob npc)
            || !idle(npc)) {
            return;
        }
        long now = level.getGameTime();
        var stack = event.getEntity().getMainHandItem();
        if (!stack.isEmpty()) {
            ResourceLocation itemKey = ForgeRegistries.ITEMS.getKey(stack.getItem());
            if (itemKey != null && "tribesofmca".equals(itemKey.getNamespace())
                && DiplomacyChronicle.cultureForPropItem(itemKey.getPath()).isPresent()) {
                var l = ledger.get();
                var hostCom = l == null ? null : l.membership(npc.getUUID());
                if (hostCom == null) {
                    event.getEntity().sendSystemMessage(Component.translatable("message.tribesofmca.diplomacy.emissary.no_community"));
                    return;
                }
                var outcome = DiplomacyChronicle.deliverPropGift(l, event.getEntity().getUUID(),
                    hostCom.id, itemKey.getPath(), now);
                if (outcome.delivered()) {
                    if (!event.getEntity().getAbilities().instabuild) {
                        stack.shrink(1);
                    }
                    npc.getLookControl().setLookAt(event.getEntity(), 30.0F, 30.0F);
                    event.getEntity().sendSystemMessage(Component.translatable(
                        outcome.feedbackKey(),
                        CultureCatalog.require(outcome.donorCulture()).display(),
                        CultureCatalog.require(outcome.hostCulture()).display(),
                        outcome.trust(),
                        outcome.stance().name()));
                    event.setCancellationResult(InteractionResult.SUCCESS);
                    event.setCanceled(true);
                } else {
                    event.getEntity().sendSystemMessage(Component.translatable(outcome.feedbackKey()));
                }
                return;
            }
        }

        var data = npc.getPersistentData();
        String visitorCulture = data.getString("tribes_birth_culture");
        if (!CultureCatalog.supports(visitorCulture)) return;
        String hostCulture = RegionalCultures.at(level, npc.getBlockX(), npc.getBlockZ());
        if (!CultureCatalog.supports(hostCulture) || visitorCulture.equals(hostCulture)) return;

        if (now < data.getLong("tribes_player_talk_after")) return;
        data.putLong("tribes_player_talk_after", now + 80);

        CommunityLedger.Stance stance = CommunityLedger.Stance.NEUTRAL;
        var l = ledger.get();
        if (l != null) {
            var member = l.membership(npc.getUUID());
            if (member != null) {
                for (var other : level.getEntitiesOfClass(Mob.class, npc.getBoundingBox().inflate(24), RegionalEncounters::idle)) {
                    var hm = l.membership(other.getUUID());
                    if (hm != null && !hm.id.equals(member.id)) {
                        var rel = l.existingRelation(member.id, hm.id);
                        if (rel != null) {
                            stance = rel.stance();
                            break;
                        }
                    }
                }
            }
        }
        var script = InterculturalEncounterCatalog.resolve(visitorCulture, hostCulture, stance, "stories");
        npc.getLookControl().setLookAt(event.getEntity(), 30.0F, 30.0F);
        event.getEntity().sendSystemMessage(Component.translatable("message.tribesofmca.encounter.line",
            npc.getName(), Component.translatable(script.roleKey()),
            Component.translatable(script.visitorLineKey())));
        event.getEntity().sendSystemMessage(Component.translatable(script.stanceLineKey()));
    }

    @SubscribeEvent
    public void tick(LivingEvent.LivingTickEvent event) {
        if (!(event.getEntity() instanceof Mob visitor) || !(visitor.level() instanceof ServerLevel level)
            || visitor.tickCount % 200 != Math.floorMod(visitor.getId(), 200) || !idle(visitor)) {
            return;
        }
        var data = visitor.getPersistentData();
        String culture = data.getString("tribes_birth_culture");
        long now = level.getGameTime();
        if (!CultureCatalog.supports(culture) || now < data.getLong("tribes_visit_after")) return;
        if (level.getNearestPlayer(visitor, 32) == null) return;
        String region = RegionalCultures.at(level, visitor.getBlockX(), visitor.getBlockZ());
        if (culture.equals(region) || McaCrimeBridge.custody(level.getServer(), visitor.getUUID()).blocked()) return;

        for (Mob host : level.getEntitiesOfClass(Mob.class, visitor.getBoundingBox().inflate(10), RegionalEncounters::idle).stream().limit(16).toList()) {
            var h = host.getPersistentData();
            String hostCulture = h.getString("tribes_birth_culture");
            if (host == visitor || now < h.getLong("tribes_host_after") || !visitor.hasLineOfSight(host)) continue;
            if (!VisitPolicy.eligible(culture, hostCulture, region, now, data.getLong("tribes_visit_after"), visitor.distanceToSqr(host), true)
                || McaCrimeBridge.custody(level.getServer(), host.getUUID()).blocked()) {
                continue;
            }

            boolean rival = false, exchange = false;
            CommunityLedger.Stance stance = CommunityLedger.Stance.NEUTRAL;
            var l = ledger.get();
            if (l != null) {
                var a = l.membership(visitor.getUUID());
                var b = l.membership(host.getUUID());
                if (a != null && b != null && !a.id.equals(b.id)) {
                    l.recordTravelerVisit(a.id, b.id, visitor.getUUID(), host.getUUID(), now);
                    var r = l.existingRelation(a.id, b.id);
                    if (r != null) stance = r.stance();
                    rival = stance == CommunityLedger.Stance.RIVAL;
                    exchange = l.hasInterculturalContact(a.id, b.id);
                }
            }

            String reaction = VisitPolicy.reaction(rival, exchange, data.getInt("tribes_visit_count"));
            var script = InterculturalEncounterCatalog.resolve(culture, hostCulture, stance, reaction);

            if (visitor.distanceToSqr(host) > 9.0) {
                visitor.getNavigation().moveTo(host, 0.55);
            }
            visitor.getLookControl().setLookAt(host, 30.0F, 30.0F);
            host.getLookControl().setLookAt(visitor, 30.0F, 30.0F);

            data.putLong("tribes_visit_after", now + VisitPolicy.COOLDOWN);
            h.putLong("tribes_host_after", now + 1200);
            data.putBoolean("tribes_traveler", true);
            data.putInt("tribes_visit_count", Math.min(1000000, data.getInt("tribes_visit_count") + 1));
            data.putString("tribes_last_visit_culture", region);

            var hostLine = Component.translatable("message.tribesofmca.encounter.line",
                host.getName(), CultureCatalog.require(hostCulture).display(),
                Component.translatable(script.hostLineKey()));
            var visitorLine = Component.translatable("message.tribesofmca.encounter.line",
                visitor.getName(), Component.translatable(script.roleKey()),
                Component.translatable(script.visitorLineKey()));
            var stanceLine = Component.translatable(script.stanceLineKey());
            var summaryLine = Component.translatable("message.tribesofmca.encounter.summary",
                visitor.getName(), CultureCatalog.require(culture).display(),
                host.getName(), CultureCatalog.require(hostCulture).display(),
                Component.translatable(script.actionLineKey()));

            boolean walled = WalledVillageProtection.findWallBounds(level, host.blockPosition()).isPresent();
            var gateLine = walled ? Component.translatable(
                VillageAlertPolicy.gateReactionKey(stance, VillageAlertPolicy.isNightCurfew(level.getDayTime()))) : null;
            for (var p : level.players()) {
                if (p.distanceToSqr(visitor) <= 28 * 28) {
                    p.sendSystemMessage(hostLine);
                    p.sendSystemMessage(visitorLine);
                    p.sendSystemMessage(stanceLine);
                    p.sendSystemMessage(summaryLine);
                    if (gateLine != null) p.sendSystemMessage(gateLine);
                }
            }
            System.out.println("[TribesOfMCA] Encounter " + reaction + " (" + script.stance() + ") visitor="
                + culture + " host=" + hostCulture + " region=" + region);
            break;
        }
    }

    static Mob spawnForeignTraveler(ServerLevel level, BlockPos near, String originCulture) {
        String entityPath = (level.getGameTime() & 1L) == 0 ? "mca:female_villager" : "mca:male_villager";
        EntityType<?> type = ForgeRegistries.ENTITY_TYPES.getValue(new ResourceLocation(entityPath));
        if (type == null) return null;
        var entity = type.create(level);
        if (!(entity instanceof Mob mob)) return null;

        int y = level.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, near.getX(), near.getZ());
        mob.moveTo(near.getX() + 0.5, Math.max(level.getMinBuildHeight() + 2, y), near.getZ() + 0.5, 0.0F, 0.0F);
        var data = mob.getPersistentData();
        data.putString("tribes_structure_culture", originCulture);
        data.putString("tribes_birth_culture", originCulture);
        data.putBoolean("tribes_traveler", true);
        mob.finalizeSpawn(level, level.getCurrentDifficultyAt(mob.blockPosition()), MobSpawnType.EVENT, null, null);
        if (!level.addFreshEntity(mob)) return null;
        return mob;
    }

    private static boolean idle(Mob npc) {
        return npc.isAlive() && McaCultureBridge.isMca(npc) && McaCultureBridge.isAdultMca(npc)
            && npc.getTarget() == null && !npc.isSleeping();
    }
}
