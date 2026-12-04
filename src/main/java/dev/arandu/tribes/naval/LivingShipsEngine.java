package dev.arandu.tribes.naval;

import dev.arandu.tribes.adventures.AdventureEnums;
import dev.arandu.tribes.adventures.AdventureRecord;
import dev.arandu.tribes.adventures.EmergentQuestProvider;
import dev.arandu.tribes.adventures.MissionParticipationService;
import dev.arandu.tribes.adventures.SettlementConversationDirector;
import dev.arandu.tribes.events.LivingEventPublishers;
import dev.arandu.tribes.living.SettlementEnums;
import dev.arandu.tribes.living.SettlementRecord;
import dev.arandu.tribes.living.SettlementWorldSavedData;
import dev.arandu.tribes.politics.CommunityLedger;
import net.minecraft.network.chat.Component;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.phys.AABB;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.server.ServerStartedEvent;
import net.minecraftforge.event.server.ServerStartingEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.function.Supplier;

/**
 * Runtime tick & lifecycle coordinator for Living Ships, Mobile Settlements,
 * Emergent Adventures, Organic Village Banter, Functional Modules, and Port Artillery.
 * Strictly zero Small Ships direct dependencies.
 */
@Mod.EventBusSubscriber(modid = "tribesofmca", bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class LivingShipsEngine {
    private static volatile @Nullable Supplier<CommunityLedger> ledgerSupplier;

    private LivingShipsEngine() {}

    public static void bindLedgerSupplier(Supplier<CommunityLedger> supplier) {
        ledgerSupplier = supplier;
    }

    public static @Nullable CommunityLedger currentLedger() {
        Supplier<CommunityLedger> s = ledgerSupplier;
        return s != null ? s.get() : null;
    }

    @SubscribeEvent
    public static void onServerStarting(ServerStartingEvent event) {
        OptionalNavalIntegration.logStartupCapabilitiesOnce();
    }

    @SubscribeEvent
    public static void onServerStarted(ServerStartedEvent event) {
        if (!Boolean.getBoolean("tribes.livingShipsLiveCheck")) {
            return;
        }
        try {
            MinecraftServer server = event.getServer();
            ServerLevel overworld = server.overworld();
            var caps = OptionalNavalIntegration.capabilities();
            LivingShipsSavedData data = LivingShipsSavedData.get(overworld);
            long now = overworld.getGameTime();
            data.adventures().syncFromRuntime(overworld, currentLedger(), now);
            data.mobileSettlements().syncFromRuntime(overworld, currentLedger(), now);
            var fallback = EmergentQuestProvider.createLandFallbackPatrol(
                "live_check_cove", "pirates", new net.minecraft.core.BlockPos(0, 64, 0),
                "Patrulha costeira verificada", now
            );
            data.adventures().registerAdventure(fallback);
            data.portArtillery().registerPiratePortBatteries("live_check_cove", new net.minecraft.core.BlockPos(0, 64, 0), null, null);
            data.portArtillery().syncPortArtilleryEntities(overworld, "live_check_cove");
            data.setDirty();
            System.out.println("PASS tribes.livingShipsLiveCheck: " + caps.summaryLine()
                + " | adventures=" + data.adventures().adventures().size()
                + " | portBatteries=" + data.portArtillery().getBatteries("live_check_cove").size());
        } finally {
            event.getServer().halt(false);
        }
    }

    @SubscribeEvent
    public static void onServerTick(TickEvent.ServerTickEvent event) {
        if (event.phase != TickEvent.Phase.END) {
            return;
        }
        MinecraftServer server = event.getServer();
        ServerLevel overworld = server.overworld();
        if (overworld == null) {
            return;
        }
        long nowTick = overworld.getGameTime();
        if (nowTick % 20L != 0L) {
            return;
        }

        LivingShipsSavedData data = LivingShipsSavedData.get(overworld);
        CommunityLedger ledger = currentLedger();

        // 1. Sync Emergent Adventures & real exploration discoveries
        data.adventures().syncFromRuntime(overworld, ledger, nowTick);

        // 2. Sync Mobile Shipboard Communities, modules & armed variants
        data.mobileSettlements().syncFromRuntime(overworld, ledger, nowTick);
        SettlementWorldSavedData settlementDataForBus = SettlementWorldSavedData.get(overworld);
        for (ShipboardCommunity com : data.mobileSettlements().communities()) {
            if (!com.wrecked) {
                data.modules().ensureDefaultModulesForCommunity(com);
                LivingEventPublishers.publishShipLaunched(
                    settlementDataForBus.eventBus(),
                    overworld.dimension().location().toString(),
                    com.homePortSettlementId,
                    com.cultureId,
                    com.shipId.toString(),
                    com.shipTypeId,
                    com.currentPos,
                    nowTick
                );
                if (com.installedCannons == 0 && com.maxCannons > 0
                    && com.equipmentTier != ShipboardCommunity.VesselEquipmentTier.CIVILIAN) {
                    NavalArtilleryAdapter.equipShipVariant(overworld, com, com.equipmentTier, 12);
                }
            }
        }

        // 3. Tick real vanilla-recipe functional on-board modules (Smelter / Smoker / Repair)
        data.modules().tickAll(overworld, data.mobileSettlements(), nowTick);

        // 4. Every 100 ticks: sync pirate port functional artillery & gentle ambient multi-NPC dialogue
        if (nowTick % 100L == 0L) {
            SettlementWorldSavedData settlementData = SettlementWorldSavedData.get(overworld);
            for (SettlementRecord sr : settlementData.settlements().values()) {
                if ("pirate".equalsIgnoreCase(sr.civilizationId) || "pirates".equalsIgnoreCase(sr.civilizationId)) {
                    data.portArtillery().registerPiratePortBatteries(sr.settlementId, sr.centerPos, null, null);
                    data.portArtillery().syncPortArtilleryEntities(overworld, sr.settlementId);
                }
            }

            if (OptionalNavalIntegration.capabilities().emergentAdventuresActive()) {
                for (ServerPlayer player : server.getPlayerList().getPlayers()) {
                    tryTriggerAmbientConversation(player, overworld, data, settlementData, ledger, nowTick);
                }
            }
        }

        data.setDirty();
    }

    private static void tryTriggerAmbientConversation(
        ServerPlayer player,
        ServerLevel level,
        LivingShipsSavedData data,
        SettlementWorldSavedData settlementData,
        @Nullable CommunityLedger ledger,
        long nowTick
    ) {
        SettlementRecord near = settlementData.findByPosition(level.dimension().location().toString(), player.blockPosition());
        if (near == null) {
            return;
        }
        boolean underAlert = near.alertState != SettlementEnums.AlertState.PEACEFUL;
        AdventureRecord adv = data.adventures().findBestAdventureForSettlement(near.settlementId);
        if (adv == null && !OptionalNavalIntegration.isNavalSimulationActive()) {
            // Land fallback adventure creation when Small Ships isn't present
            adv = data.adventures().registerAdventure(EmergentQuestProvider.createLandFallbackPatrol(
                near.settlementId, near.civilizationId, near.centerPos,
                "Reconhecimento e escolta pelas cercanias de " + near.settlementId, nowTick
            ));
        }
        if (adv == null || (adv.missionState != AdventureEnums.AdventureMissionState.ANNOUNCED
            && adv.missionState != AdventureEnums.AdventureMissionState.BOARDING_WINDOW)) {
            return;
        }

        List<Mob> nearNpcs = level.getEntitiesOfClass(Mob.class, new AABB(player.blockPosition()).inflate(14.0),
            m -> m.isAlive() && !m.isBaby() && m.getClass().getName().contains("Villager"));
        if (nearNpcs.size() < 2) {
            return;
        }

        Mob speaker = nearNpcs.get(0);
        Mob partner = nearNpcs.get(1);
        int trust = 0;
        if (ledger != null) {
            var bond = ledger.socialBond(speaker.getUUID(), player.getUUID());
            if (bond != null) trust = bond.trust;
        }

        SettlementConversationDirector.DialogueExchange ex = data.adventures().conversations().generateExpeditionExchange(
            adv,
            speaker.getName().getString(),
            speaker.getUUID(),
            partner.getName().getString(),
            partner.getUUID(),
            player.getUUID(),
            trust,
            "equilibrado",
            underAlert,
            nowTick
        );
        if (ex != null) {
            AdventureRecord.PlayerParticipation pp = adv.getOrCreateParticipant(player.getUUID(), nowTick);
            pp.updatedTick = nowTick;
            for (String line : ex.lines()) {
                player.sendSystemMessage(Component.literal("[Bordo/Porto] " + line));
            }
            if (ex.invitesPlayerApplication()) {
                player.sendSystemMessage(Component.literal(
                    "[Aventura] '" + adv.title + "' aberta para candidatura! Use /tribes adventure apply para pedir vaga."
                ));
            }
        }
    }

    /**
     * Level C deck movement helper usable on demand for crew schedule assignments.
     */
    public static void stepCrewToModulePoi(
        ServerLevel level,
        ShipboardCommunity com,
        Mob crewNpc,
        ShipboardPoiManager.ShipboardPoiType poi
    ) {
        if (level == null || com == null || com.wrecked || crewNpc == null) {
            return;
        }
        Entity shipEntity = level.getEntity(com.shipId);
        double sx = shipEntity != null ? shipEntity.getX() : com.currentPos.getX() + 0.5;
        double sy = shipEntity != null ? shipEntity.getY() : com.currentPos.getY();
        double sz = shipEntity != null ? shipEntity.getZ() : com.currentPos.getZ() + 0.5;
        float yaw = shipEntity != null ? shipEntity.getYRot() : com.headingYaw;
        ShipboardPoiManager.stepDeckCrewMovement(level, com.shipTypeId, sx, sy, sz, yaw, crewNpc, poi, 0.45);
    }
}
