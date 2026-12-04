package dev.arandu.tribes.politics;

import java.lang.reflect.*;
import java.util.*;

/** Optional, explicit Kingoms 0.3.0 PoliticalService integration.
 * All writes go through its public, permission-checking methods; never touches
 * internal world data nor directly mutates an external kingdom / MCA capital.
 * Player intention alone does not imply success: return native receipt. */
public final class KingdomsPoliticalOperations {
    private KingdomsPoliticalOperations(){}
    private static final String API="dev.otectus.mcakingdoms.api.politics.KingdomsPoliticsApi";
    public enum Action { APPOINT_REGENT, END_REGENCY, OPEN_ELECTION, CAST_BALLOT, CLOSE_ELECTION }
    public record Outcome(boolean called,boolean success,long revision,String message){
        public Outcome { message=Objects.toString(message,""); }
        public static Outcome denied(String reason){return new Outcome(false,false,-1,reason);}
    }
    /** Use a native KingdomsPoliticsApi#get(server) service handle. */
    public static Outcome request(Object server,Object player,Action action,String kingdom,
                                  UUID first,UUID second,List<UUID> candidates){
        if(server==null||player==null)return Outcome.denied("Missing server/player");
        try{
            Class<?> api=Class.forName(API,false,KingdomsPoliticalOperations.class.getClassLoader());
            Method method=find(api,"get",server);
            if(method==null||!Modifier.isStatic(method.getModifiers()))return Outcome.denied("Kingdoms API unavailable");
            Object service=method.invoke(null,server);
            return requestOnService(service,player,action,kingdom,first,second,candidates);
        }catch(ReflectiveOperationException|LinkageError|SecurityException ex){return Outcome.denied("Kingdoms political API unavailable");}
    }
    /** Public for isolated regression against versioned service test doubles. */
    public static Outcome requestOnService(Object service,Object player,Action action,String kingdom,
                                           UUID first,UUID second,List<UUID> candidates){
        if(service==null||player==null||action==null)return Outcome.denied("Missing political service/actor");
        if(kingdom==null||!kingdom.matches("[a-z0-9_.:-]{3,80}"))return Outcome.denied("Invalid kingdom id");
        if(candidates==null)candidates=List.of();
        try{
            Method rev=find(service.getClass(),"revision");
            if(rev==null)return Outcome.denied("No public political revision API");
            long expected=((Number)rev.invoke(service)).longValue();
            UUID ticket=UUID.randomUUID();
            String op;
            Object[] args;
            switch(action){
                case APPOINT_REGENT ->{
                    if(first==null)return Outcome.denied("Missing regent");
                    op="appointRegent";args=new Object[]{player,ticket,expected,kingdom,first};
                }
                case END_REGENCY ->{op="endRegency";args=new Object[]{player,ticket,expected,kingdom};}
                case OPEN_ELECTION ->{
                    if(candidates.size()<2||candidates.size()>8||candidates.stream().anyMatch(Objects::isNull)||
                       new HashSet<>(candidates).size()!=candidates.size())return Outcome.denied("Election needs 2-8 different candidates");
                    op="openElection";args=new Object[]{player,ticket,expected,kingdom,List.copyOf(candidates)};
                }
                case CAST_BALLOT ->{
                    if(first==null||second==null)return Outcome.denied("Election and candidate are required");
                    op="castBallot";args=new Object[]{player,ticket,expected,first,second};
                }
                case CLOSE_ELECTION ->{
                    if(first==null)return Outcome.denied("Election ID required");
                    op="closeElection";args=new Object[]{player,ticket,expected,first};
                }
                default ->{return Outcome.denied("Unsupported action");}
            }
            Method invoke=find(service.getClass(),op,args);
            if(invoke==null)return Outcome.denied("Native Kingdoms operation not supported: "+op);
            Object nativeResult=invoke.invoke(service,args);
            if(nativeResult==null)return new Outcome(true,false,expected,"No native receipt");
            Method success=find(nativeResult.getClass(),"success");
            Method revision=find(nativeResult.getClass(),"revision");
            Method message=find(nativeResult.getClass(),"message");
            if(success==null||revision==null||message==null)return new Outcome(true,false,expected,"Unknown native receipt");
            boolean approved=Boolean.TRUE.equals(success.invoke(nativeResult));
            long committedRevision=((Number)revision.invoke(nativeResult)).longValue();
            String detail=Objects.toString(message.invoke(nativeResult),"");
            return new Outcome(true,approved,committedRevision,detail.length()>240?detail.substring(0,240):detail);
        }catch(ReflectiveOperationException|ClassCastException|LinkageError|IllegalArgumentException|SecurityException ex){
            return Outcome.denied("Political API mismatch or refusal");
        }
    }
    private static Method find(Class<?> type,String name,Object... args){
        ArrayDeque<Class<?>> pending=new ArrayDeque<>();Set<Class<?>> scanned=new HashSet<>();pending.add(type);
        while(!pending.isEmpty()){
            Class<?> current=pending.removeFirst();if(!scanned.add(current))continue;
            if(Modifier.isPublic(current.getModifiers()))for(Method m:current.getMethods()){
                if(!m.getName().equals(name)||m.getParameterCount()!=args.length||!Modifier.isPublic(m.getModifiers()))continue;
                boolean valid=true;Class<?>[] types=m.getParameterTypes();
                for(int i=0;i<args.length;i++){
                    if(args[i]==null){valid=false;break;}
                    if(types[i]==long.class){if(!(args[i] instanceof Long)){valid=false;break;}}
                    else if(!types[i].isInstance(args[i])){valid=false;break;}
                }
                if(valid)return m;
            }
            for(Class<?> face:current.getInterfaces())pending.add(face);
            if(current.getSuperclass()!=null)pending.add(current.getSuperclass());
        }
        return null;
    }
}
