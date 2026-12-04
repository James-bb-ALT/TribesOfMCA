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

@Mod.EventBusSubscriber(modid="tribesqa600",value=Dist.CLIENT)
public final class VisualProbe {
    private static final String[] CULTURES={"nordic","guarani","maya","hausa","haudenosaunee","pirates"};
    private static int readyTicks=-200;
    private static ServerStatusPinger pinger;
    private static ServerData serverData;
    private static int statusTicks;
    private static boolean connecting;
    @SubscribeEvent public static void tick(TickEvent.ClientTickEvent event) {
        if(event.phase!=TickEvent.Phase.END||!Boolean.getBoolean("qa600.visual"))return;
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
        if(readyTicks<0){readyTicks++;return;}
        int slot=readyTicks++/160;
        if(slot>=CULTURES.length)return;
        if(readyTicks%160==1)client.player.connection.sendCommand("tp @s "+(slot*80+24)+" 153 56 0 56");
        if(readyTicks%160==110)Screenshot.grab(client.gameDirectory,CULTURES[slot]+".png",client.getMainRenderTarget(),
            result->System.out.println("[QA600Visual] "+result.getString()+" culture="+CULTURES[slot]));
    }
}
