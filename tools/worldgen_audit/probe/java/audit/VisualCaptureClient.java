package audit;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Screenshot;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.ConnectScreen;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.multiplayer.ServerStatusPinger;
import net.minecraft.client.multiplayer.resolver.ServerAddress;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "tribesworldgenaudit", value = Dist.CLIENT)
public final class VisualCaptureClient {
    private static String lastFrame = "";
    private static ServerStatusPinger pinger;
    private static ServerData serverData;
    private static int statusTicks;
    private static int diagTicks;
    private static boolean connecting;

    @SubscribeEvent
    public static void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END || !Boolean.getBoolean("tribes.audit.visual")) return;
        var client = Minecraft.getInstance();
        String hostPort = System.getProperty("tribes.audit.server", "127.0.0.1:25589");
        if (client.player == null || client.level == null) {
            diagTicks++;
            String screenName = client.screen == null ? "null" : client.screen.getClass().getName();
            String overlayName = client.getOverlay() == null ? "null" : client.getOverlay().getClass().getName();
            if (diagTicks % 40 == 1) {
                System.out.println("[AUDIT_VISUAL] tick=" + diagTicks + " screen=" + screenName
                        + " overlay=" + overlayName + " statusTicks=" + statusTicks + " connecting=" + connecting);
            }
            if (client.getOverlay() != null) {
                return;
            }
            if (client.screen instanceof net.minecraft.client.gui.screens.DisconnectedScreen) {
                if (diagTicks % 60 == 0) {
                    System.out.println("[AUDIT_VISUAL] Retrying after DisconnectedScreen");
                    connecting = false;
                    statusTicks = 0;
                    client.setScreen(new TitleScreen());
                }
                return;
            }
            if (client.screen != null && !(client.screen instanceof TitleScreen) && !connecting) {
                if (diagTicks % 40 == 2) {
                    System.out.println("[AUDIT_VISUAL] NonTitleScreen=" + screenName
                            + " narration=" + client.screen.getNarrationMessage().getString());
                    for (var child : client.screen.children()) {
                        if (child instanceof net.minecraft.client.gui.components.AbstractWidget w) {
                            System.out.println("[AUDIT_VISUAL]   widget=" + w.getClass().getSimpleName()
                                    + " msg='" + w.getMessage().getString() + "' active=" + w.active);
                        }
                    }
                }
                for (var child : client.screen.children()) {
                    if (child instanceof Button button && button.active) {
                        String label = button.getMessage().getString();
                        if (java.util.Set.of(
                                "Proceed to main menu", "Continue", "Proceed", "Done", "Accept",
                                "Back to Title Screen", "OK").contains(label)) {
                            System.out.println("[AUDIT_VISUAL] Dismissing startup screen " + screenName
                                    + " via button '" + label + "'");
                            button.onPress();
                            return;
                        }
                    }
                }
            }
            if (connecting || !(client.screen instanceof TitleScreen)) return;
            if (pinger == null) {
                pinger = new ServerStatusPinger();
                serverData = new ServerData("Tribes Worldgen Audit", hostPort, false);
                serverData.ping = -2;
                try {
                    pinger.pingServer(serverData, () -> {});
                } catch (java.net.UnknownHostException error) {
                    throw new IllegalStateException(error);
                }
            }
            pinger.tick();
            if (serverData.forgeData != null || ++statusTicks >= 40) {
                connecting = true;
                System.out.println("[AUDIT_VISUAL] Connecting to " + hostPort + " (statusTicks=" + statusTicks + ")");
                ConnectScreen.startConnecting(client.screen, client, ServerAddress.parseString(serverData.ip), serverData, false);
            }
            return;
        }

        if (client.screen != null) {
            for (var child : client.screen.children()) {
                if (child instanceof Button button && java.util.Set.of("Accept", "Done", "Somewhere", "Next", "Back to Game")
                        .contains(button.getMessage().getString())) {
                    button.onPress();
                    break;
                }
            }
            return;
        }

        client.options.hideGui = true;
        Path request = client.gameDirectory.toPath().resolve("capture-request.txt");
        if (!Files.isRegularFile(request)) return;
        try {
            String frame = Files.readString(request).strip();
            if (frame.isEmpty() || frame.equals(lastFrame) || !frame.matches("[a-zA-Z0-9_\\-]+")) return;
            lastFrame = frame;
            Screenshot.grab(client.gameDirectory, frame + ".png", client.getMainRenderTarget(),
                result -> System.out.println("[AUDIT_VISUAL] " + result.getString()));
        } catch (IOException ignored) {
        }
    }
}
