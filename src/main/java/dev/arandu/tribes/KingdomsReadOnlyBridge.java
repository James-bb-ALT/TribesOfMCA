package dev.arandu.tribes;

import java.lang.reflect.Method;
import java.util.Optional;
import dev.arandu.tribes.politics.KingdomsCivicReader;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.entity.Entity;

/** Optional 0.6.0 Kingdoms API *reader*. Never writes villages, kingdoms,
 * citizenship, civic identity, standing, territory, houses or MCA memories.
 * MCA Capitals 1.3.7 is inspected separately through
 * CapitalJurisdictionReader; it remains sovereign over its own government data.
 */
final class KingdomsReadOnlyBridge {
    private KingdomsReadOnlyBridge() { }
    record Snapshot(String id,String kingdom,String name) { }

    static Optional<KingdomsCivicReader.Identity> civicIdentity(MinecraftServer server,Entity citizen){
        if(server==null||citizen==null)return Optional.empty();
        try {
            Class<?> api=Class.forName("dev.otectus.mcakingdoms.api.McaKingdomsApi");
            Object service=api.getMethod("get",MinecraftServer.class).invoke(null,server);
            return KingdomsCivicReader.read(service,citizen);
        }catch(ReflectiveOperationException|LinkageError|SecurityException failure){
            return Optional.empty();
        }
    }

    static Optional<Snapshot> residence(MinecraftServer server,Entity citizen){
        if(server==null||citizen==null)return Optional.empty();
        try {
            Class<?> api=Class.forName("dev.otectus.mcakingdoms.api.McaKingdomsApi");
            Method get=api.getMethod("get",MinecraftServer.class);
            Object service=get.invoke(null,server);
            if(service==null)return Optional.empty();
            Method lookup=Class.forName("dev.otectus.mcakingdoms.api.KingdomsService")
                .getMethod("getResidence",Entity.class);
            Object result=lookup.invoke(service,citizen);
            if(!(result instanceof Optional<?> optional)||optional.isEmpty())return Optional.empty();
            Object settlement=optional.get();
            Class<?> view=Class.forName("dev.otectus.mcakingdoms.api.SettlementView");
            Object id=view.getMethod("id").invoke(settlement);
            Object kingdom=view.getMethod("kingdomId").invoke(settlement);
            Object name=view.getMethod("displayName").invoke(settlement);
            return Optional.of(new Snapshot(String.valueOf(id),String.valueOf(kingdom),String.valueOf(name)));
        }catch(ReflectiveOperationException|LinkageError|SecurityException unconfigured){
            return Optional.empty();
        }
    }
}
