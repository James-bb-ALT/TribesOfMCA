package dev.arandu.tribes.politics;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Optional;
import java.util.UUID;

/** MCA Crime 0.8 public API. No convictions, bounties, custody or reputation writes. */
public final class McaCrimeBridge {
    private McaCrimeBridge() {}
    private static final String API="dev.otectus.mcacrime.api.McaCrimeApi";
    private static final Class<?> TYPE=load();
    private static Class<?> load(){try{return Class.forName(API,false,McaCrimeBridge.class.getClassLoader());}
        catch(ClassNotFoundException|LinkageError|SecurityException ignored){return null;}}
    public enum Availability { ABSENT, AVAILABLE, INCOMPATIBLE }
    public record Access(Availability availability,boolean blocked,String reason,String repair) {}
    public static Access custody(Object server,UUID npc){return custody(server,npc,TYPE);}
    public static Access custody(Object server,UUID npc,Class<?> api) {
        if(api==null)return new Access(Availability.ABSENT,false,"","");
        try {
            Object result=call(api,"custody",server,npc);
            if(!(result instanceof Optional<?> optional))throw new IllegalStateException("custody contract");
            return new Access(Availability.AVAILABLE,optional.isPresent(),optional.isPresent()?"message.tribesofmca.crime.custody":"","");
        }catch(ReflectiveOperationException|LinkageError|RuntimeException failure){return unavailable();}
    }
    public static Access trade(Object level,Object npc,UUID player){return trade(level,npc,player,TYPE);}
    public static Access trade(Object level,Object npc,UUID player,Class<?> api) {
        if(api==null)return new Access(Availability.ABSENT,false,"","");
        try {
            Object view=call(api,"serviceRefusal",level,npc,player,"trade");
            boolean refused=(Boolean)view.getClass().getMethod("refused").invoke(view);
            String reason=(String)view.getClass().getMethod("reasonKey").invoke(view);
            String repair=(String)view.getClass().getMethod("repairKey").invoke(view);
            return new Access(Availability.AVAILABLE,refused,reason,repair);
        }catch(ReflectiveOperationException|LinkageError|RuntimeException failure){return unavailable();}
    }
    private static Access unavailable(){return new Access(Availability.INCOMPATIBLE,true,"message.tribesofmca.crime.unavailable","");}
    public static Object call(Class<?> api,String name,Object...args) throws ReflectiveOperationException {
        for(Method m:api.getMethods())if(m.getName().equals(name)&&Modifier.isStatic(m.getModifiers())&&m.getParameterCount()==args.length) {
            boolean matches=true;for(int i=0;i<args.length;i++)if(args[i]==null||!m.getParameterTypes()[i].isInstance(args[i]))matches=false;
            if(matches)return m.invoke(null,args);
        }
        throw new NoSuchMethodException(name);
    }
}
