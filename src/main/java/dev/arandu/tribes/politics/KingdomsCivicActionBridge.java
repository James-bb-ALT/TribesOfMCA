package dev.arandu.tribes.politics;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Objects;
import java.util.Optional;

/** Public MCA Kingdoms 0.3.0 civic action API adapter. Only a player-issued
 * action with an affirmative speakerContext may invoke Kingdoms' own
 * requestIntroduction/requestCommissions. It never calls attach, setKingdom,
 * rename, setResidence or any other ownership-changing API. */
public final class KingdomsCivicActionBridge {
    private KingdomsCivicActionBridge() {}
    private static final String API="dev.otectus.mcakingdoms.api.civic.CivicNetworkApi";
    public enum Action { INTRODUCTION, COMMISSIONS }
    public record Result(boolean available,boolean authorized,boolean performed,boolean success,
                         String reason,String organization,String role) {
        public Result {reason=Objects.toString(reason,"");organization=Objects.toString(organization,"");role=Objects.toString(role,"");}
        public static Result blocked(String reason){return new Result(false,false,false,false,reason,"","");}
    }
    public static Result request(Object player,Object npc,Action action){
        if(player==null||npc==null||action==null)return Result.blocked("Missing eligible participant");
        try {
            return request(player,npc,action,Class.forName(API,false,KingdomsCivicActionBridge.class.getClassLoader()));
        } catch(ClassNotFoundException|LinkageError|SecurityException failure){return Result.blocked("Kingdoms civic API unavailable");}
    }
    public static Result request(Object player,Object npc,Action action,Class<?> api){
        if(player==null||npc==null||action==null||api==null)return Result.blocked("Missing eligible participant/API");
        try {
            Method context=lookup(api,"speakerContext",player,npc);
            if(context==null)return Result.blocked("No public Kingdoms speaker context API");
            Object value=context.invoke(null,player,npc);
            if(!(value instanceof Optional<?> optional) || optional.isEmpty())
                return new Result(true,false,false,false,"No recognized civic contact","","");
            Object speaker=optional.get();
            Class<?> type=speaker.getClass();
            String organization=Objects.toString(type.getMethod("organization").invoke(speaker),"");
            String role=Objects.toString(type.getMethod("role").invoke(speaker),"");
            boolean available=Boolean.TRUE.equals(type.getMethod("servicesAvailable").invoke(speaker));
            boolean qualified=Boolean.TRUE.equals(type.getMethod(action==Action.INTRODUCTION ?
                "introductionQualified":"commissionQualified").invoke(speaker));
            if(!available||!qualified)return new Result(true,false,false,false,
                "Kingdoms denies civic action",organization,role);
            Method execute=lookup(api,action==Action.INTRODUCTION?"requestIntroduction":"requestCommissions",player,npc);
            if(execute==null)return new Result(true,false,false,false,"Public Kingdoms action missing",organization,role);
            Object response=execute.invoke(null,player,npc);
            if(response==null)return new Result(true,true,true,false,"No receipt from Kingdoms",organization,role);
            boolean success=Boolean.TRUE.equals(response.getClass().getMethod("success").invoke(response));
            String reason=Objects.toString(response.getClass().getMethod("reason").invoke(response),"");
            if(reason.length()>240)reason=reason.substring(0,240);
            return new Result(true,true,true,success,reason,organization,role);
        }catch(ReflectiveOperationException|LinkageError|SecurityException|IllegalArgumentException failure){
            return Result.blocked("Incompatible Kingdoms civic API");
        }
    }
    private static Method lookup(Class<?> api,String operation,Object player,Object npc){
        for(Method method:api.getMethods())if(method.getName().equals(operation) &&
            Modifier.isStatic(method.getModifiers()) && Modifier.isPublic(method.getModifiers()) &&
            method.getParameterCount()==2 && method.getParameterTypes()[0].isInstance(player)&&
            method.getParameterTypes()[1].isInstance(npc))return method;
        return null;
    }
}
