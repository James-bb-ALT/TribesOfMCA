package dev.arandu.culturalships.client;

import dev.arandu.culturalships.CulturalShipsMod;
import dev.arandu.culturalships.client.model.generated.GeneratedCulturalShipModels;
import dev.arandu.culturalships.entity.CulturalShipEntity;
import net.minecraft.client.model.VillagerModel;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.client.event.RenderLivingEvent;
import net.minecraftforge.client.event.RenderGuiOverlayEvent;
import net.minecraftforge.client.gui.overlay.VanillaGuiOverlay;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.util.ObfuscationReflectionHelper;

import java.lang.reflect.Field;

/**
 * Client-only model layer, entity renderer, sail registration, and sitting villager pose hook.
 */
public final class CulturalShipsClient {
    private static final Field LIVING_RENDERER_MODEL_FIELD =
        ObfuscationReflectionHelper.findField(LivingEntityRenderer.class, "f_115290_");

    private CulturalShipsClient() {
    }

    @SubscribeEvent
    public static void onRegisterLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
        GeneratedCulturalShipModels.registerLayers(event);
    }

    @SubscribeEvent
    public static void onRegisterRenderers(EntityRenderersEvent.RegisterRenderers event) {
        GeneratedCulturalShipModels.registerRenderers(event);
    }

    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            GeneratedCulturalShipModels.registerSails();
            MinecraftForge.EVENT_BUS.addListener(CulturalShipsClient::onRenderLivingPre);
            MinecraftForge.EVENT_BUS.addListener(CulturalShipsClient::onRenderShipControls);
        });
    }

    private static void onRenderShipControls(RenderGuiOverlayEvent.Post event) {
        if (event.getOverlay() != VanillaGuiOverlay.HOTBAR.type()) return;
        var player = Minecraft.getInstance().player;
        if (player == null || !(player.getVehicle() instanceof CulturalShipEntity ship)) return;
        GuiGraphics gui = event.getGuiGraphics();
        int x = 8, y = event.getWindow().getGuiScaledHeight() - 74;
        var options = Minecraft.getInstance().options;
        String[] lines = ship.getDefinition().propulsion().hasSails()
            ? new String[]{
                "Proa/retrocesso: " + options.keyUp.getTranslatedKeyMessage().getString() + "/" + options.keyDown.getTranslatedKeyMessage().getString(),
                "Virar: " + options.keyLeft.getTranslatedKeyMessage().getString() + "/" + options.keyRight.getTranslatedKeyMessage().getString(),
                "Vela: " + com.talhanation.smallships.client.option.ModGameOptions.SAIL_KEY.getTranslatedKeyMessage().getString()
                    + " abre/recolhe (estado " + ((com.talhanation.smallships.world.entity.ship.abilities.Sailable) ship).getSailState() + ")",
                "Sair: " + options.keyShift.getTranslatedKeyMessage().getString()
            }
            : new String[]{
                "Remar: " + options.keyUp.getTranslatedKeyMessage().getString() + "/" + options.keyDown.getTranslatedKeyMessage().getString(),
                "Virar: " + options.keyLeft.getTranslatedKeyMessage().getString() + "/" + options.keyRight.getTranslatedKeyMessage().getString(),
                "Sair: " + options.keyShift.getTranslatedKeyMessage().getString()
            };
        int width = 0;
        for (String line : lines) width = Math.max(width, Minecraft.getInstance().font.width(line));
        gui.fill(x - 4, y - 4, x + width + 5, y + lines.length * 11 + 3, 0x99000000);
        for (int i = 0; i < lines.length; i++) gui.drawString(Minecraft.getInstance().font, Component.literal(lines[i]), x, y + i * 11, 0xFFFFFF, false);
    }

    @SuppressWarnings({"rawtypes", "unchecked"})
    private static void onRenderLivingPre(RenderLivingEvent.Pre event) {
        LivingEntityRenderer renderer = event.getRenderer();
        if (renderer.getModel().getClass() == VillagerModel.class && renderer.getModel() instanceof VillagerModel<?> vm) {
            try {
                LIVING_RENDERER_MODEL_FIELD.set(renderer, new CulturalSittingVillagerModel<>(vm.root()));
            } catch (IllegalAccessException ex) {
                CulturalShipsMod.LOGGER.warn("Failed to install sitting VillagerModel wrapper", ex);
            }
        }
        if (event.getEntity() instanceof Player p && p.isPassenger() && p.getVehicle() instanceof CulturalShipEntity ship && ship.shouldOccupantSit(p)) {
            // Players apply -0.35 myRidingOffset whereas Villagers apply 0.0; lift Player visually so both share bench height
            event.getPoseStack().translate(0.0, 0.35, 0.0);
        }
    }
}
