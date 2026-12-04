package dev.arandu.tribes.politics;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.Set;
import java.util.Optional;
import java.util.UUID;

/** Reads the public KingdomsService.getCivicIdentity(Entity) contract without
 * linking its implementation at class load time.  Never writes external state.
 * Inaccessible or changed APIs fail closed with an empty result.
 */
public final class KingdomsCivicReader {
    private KingdomsCivicReader() {}
    public record Identity(String originSettlement, String originKingdom,
                           String residenceSettlement, String residenceKingdom,
                           String source) {
        public Identity {
            if(source == null || source.isBlank())throw new IllegalArgumentException("No identity source");
        }
    }
    /** Prefer a publicly accessible interface: Kingdoms may return package-private
     * implementations of its public API, which javap alone cannot detect. */
    private static Method publicMethod(Object target,String name,Object argument)throws NoSuchMethodException {
        ArrayDeque<Class<?>> queue=new ArrayDeque<>();
        Set<Class<?>> seen=new HashSet<>();
        queue.add(target.getClass());
        while(!queue.isEmpty()){
            Class<?> current=queue.removeFirst();
            if(!seen.add(current))continue;
            if(Modifier.isPublic(current.getModifiers())){
                for(Method method:current.getMethods())if(method.getName().equals(name)
                        && method.getParameterCount()==(argument==null?0:1)
                        && (argument==null||method.getParameterTypes()[0].isInstance(argument)))
                    return method;
            }
            for(Class<?> iface:current.getInterfaces())queue.addLast(iface);
            if(current.getSuperclass()!=null)queue.addLast(current.getSuperclass());
        }
        throw new NoSuchMethodException(name);
    }
    private static String optional(Object target,String method)throws ReflectiveOperationException {
        Object value=publicMethod(target,method,null).invoke(target);
        if(!(value instanceof Optional<?> o))throw new IllegalArgumentException("API did not return Optional");
        return o.map(Object::toString).orElse("");
    }
    public static Optional<Identity> read(Object service,Object citizen){
        if(service==null||citizen==null)return Optional.empty();
        try {
            Method get=publicMethod(service,"getCivicIdentity",citizen);
            Object wrapped=get.invoke(service,citizen);
            if(!(wrapped instanceof Optional<?> result)||result.isEmpty())return Optional.empty();
            Object record=result.get();
            String originSettlement=optional(record,"originSettlement");
            String originKingdom=optional(record,"originKingdom");
            String residenceSettlement=optional(record,"residenceSettlement");
            String residenceKingdom=optional(record,"residenceKingdom");
            Object source=publicMethod(record,"source",null).invoke(record);
            return Optional.of(new Identity(originSettlement,originKingdom,residenceSettlement,residenceKingdom,
                source == null ? "" : source.toString()));
        } catch(ReflectiveOperationException | LinkageError | SecurityException | IllegalArgumentException e){
            return Optional.empty();
        }
    }
}
