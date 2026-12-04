package qa;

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

@Mod.EventBusSubscriber(modid="tribesqa800",value=Dist.CLIENT)
public final class VisualProbe {
    private static int readyTicks;
    private static ServerStatusPinger pinger;
    private static ServerData serverData;
    private static int statusTicks;
    private static boolean connecting;
    @SubscribeEvent public static void tick(TickEvent.ClientTickEvent event) {
        if(event.phase!=TickEvent.Phase.END||!Boolean.getBoolean("qa800.visual"))return;
        var client=Minecraft.getInstance();
        if(client.player==null||client.level==null) {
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
        if(client.screen!=null) {
            for(var child:client.screen.children()) {
                if(child instanceof Button button && java.util.Set.of("Accept","Done","Somewhere","Next").contains(button.getMessage().getString())) {
                    button.onPress();
                    break;
                }
            }
            return;
        }
        client.options.hideGui=true;
        int tick=++readyTicks;
        if(tick>=220 && (tick-220)%115==0 && (tick-220)/115<7) {
            Screenshot.grab(client.gameDirectory,"frame-"+((tick-220)/115)+".png",client.getMainRenderTarget(),
                result->System.out.println("[QA800Visual] "+result.getString()));
        }
    }
}

