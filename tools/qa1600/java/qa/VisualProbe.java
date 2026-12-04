package qa;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Screenshot;
import net.minecraft.client.gui.components.AbstractButton;
import net.minecraft.client.gui.screens.ConnectScreen;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.multiplayer.ServerStatusPinger;
import net.minecraft.client.multiplayer.resolver.ServerAddress;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid="tribesqa1600",value=Dist.CLIENT)
public final class VisualProbe {
    private static String lastFrame="";
    private static ServerStatusPinger pinger;
    private static ServerData serverData;
    private static int statusTicks;
    private static boolean connecting;
    private static int readyTicks;
    private static boolean ready;
    private static String screenClass="";
    @SubscribeEvent public static void tick(TickEvent.ClientTickEvent event) {
        if(event.phase!=TickEvent.Phase.END||!Boolean.getBoolean("qa1600.visual"))return;
        var client=Minecraft.getInstance();
        client.options.pauseOnLostFocus=false;
        if(Boolean.getBoolean("qa1600.photo")&&client.screen!=null){
            readyTicks=0;
            String name=client.screen.getClass().getName();
            if(!name.equals(screenClass)){screenClass=name;System.out.println("[QA1600] SCREEN "+name);}
            if(client.player!=null&&name.equals("com.aetherianartificer.townstead.client.gui.switchboard.SwitchboardScreen")){
                client.setScreen(null);return;
            }
            for(var child:client.screen.children())if(child instanceof AbstractButton button&&button.active&&button.visible
                &&java.util.Set.of("Accept","Done","Somewhere","Next","Back to Game","Proceed","Yes","I know what I'm doing!").contains(button.getMessage().getString())){
                System.out.println("[QA1600] UI "+button.getMessage().getString());button.onPress();return;
            }
            if(client.player!=null&&client.player.isSpectator())client.setScreen(null);
            return;
        }
        if(client.player==null||client.level==null) {
            if(Boolean.getBoolean("qa1600.photo"))return;
            if(connecting||!(client.screen instanceof TitleScreen))return;
            if(pinger==null) {
                pinger=new ServerStatusPinger();
                serverData=new ServerData("Tribes QA", "127.0.0.1:25579",false);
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
        if(client.screen!=null&&Boolean.getBoolean("qa1600.photo")&&client.player.isSpectator())client.setScreen(null);
        if(client.screen!=null) {
            for(var child:client.screen.children()) {
                if(child instanceof AbstractButton button && java.util.Set.of("Accept","Done","Somewhere","Next","Back to Game","Proceed","Yes","I know what I'm doing!").contains(button.getMessage().getString())) {
                    button.onPress();
                    break;
                }
            }
            return;
        }
        client.options.hideGui=true;
        if(Boolean.getBoolean("qa1600.photo")&&!ready&&++readyTicks>=200){ready=true;System.out.println("[QA1600] VISUAL_READY");}
    }
    @SubscribeEvent public static void render(TickEvent.RenderTickEvent event){
        if(event.phase!=TickEvent.Phase.END||!Boolean.getBoolean("qa1600.visual"))return;
        var client=Minecraft.getInstance();
        if(client.player==null||client.level==null||client.screen!=null)return;
        Path request=client.gameDirectory.toPath().resolve("capture-request.txt");
        if(!Files.isRegularFile(request))return;
        try {
            String frame=Files.readString(request).strip();
            if(frame.equals(lastFrame)||!frame.matches("frame-[0-9]+"))return;
            lastFrame=frame;
            Screenshot.grab(client.gameDirectory,frame+".png",client.getMainRenderTarget(),
                result->System.out.println("[QA1600Visual] "+result.getString()));
        } catch(IOException ignored) {
            // The script may still be replacing the request file.
        }
    }
}

