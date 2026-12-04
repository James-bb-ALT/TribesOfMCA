package qa;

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

@Mod.EventBusSubscriber(modid="tribesqa2000",value=Dist.CLIENT)
public final class VisualProbe {
    private static String lastFrame="";
    private static ServerStatusPinger pinger;
    private static ServerData serverData;
    private static int statusTicks;
    private static boolean connecting;
    @SubscribeEvent public static void tick(TickEvent.ClientTickEvent event) {
        if(event.phase!=TickEvent.Phase.END||!Boolean.getBoolean("qa2000.visual"))return;
        var client=Minecraft.getInstance();
        if(client.player==null||client.level==null) {
            if(connecting||!(client.screen instanceof TitleScreen))return;
            if(pinger==null) {
                pinger=new ServerStatusPinger();
                serverData=new ServerData("Tribes QA", "127.0.0.1:"+System.getProperty("qa2000.port", "25579"),false);
                serverData.ping=-2;
                try {pinger.pingServer(serverData,()->{});}
                catch(java.net.UnknownHostException error){throw new IllegalStateException(error);}
            }
            pinger.tick();
            if(serverData.forgeData!=null||++statusTicks>=200) {
                connecting=true;
                ConnectScreen.startConnecting(client.screen,client,ServerAddress.parseString(serverData.ip),serverData,false);
            }
            return;
        }
        if(client.screen!=null) {
            for(var child:client.screen.children()) {
                if(child instanceof Button button && java.util.Set.of("Accept","Done","Somewhere","Next","Back to Game").contains(button.getMessage().getString())) {
                    button.onPress();
                    break;
                }
            }
            return;
        }
        client.options.hideGui=true;
        Path request=client.gameDirectory.toPath().resolve("capture-request.txt");
        if(!Files.isRegularFile(request))return;
        try {
            String frame=Files.readString(request).strip();
            if(frame.equals(lastFrame)||!frame.matches("frame-[0-9]+"))return;
            lastFrame=frame;
            Screenshot.grab(client.gameDirectory,frame+".png",client.getMainRenderTarget(),
                result->System.out.println("[QA2000Visual] "+result.getString()));
        } catch(IOException ignored) {
            // The script may still be replacing the request file.
        }
    }
}

