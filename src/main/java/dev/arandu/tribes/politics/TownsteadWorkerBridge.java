package dev.arandu.tribes.politics;

import java.lang.reflect.Method;
import java.util.Objects;
import java.util.Locale;

/** Read-only Townstead 0.8.0 civic availability. We never set Townstead jobs,
 * skills or needs: its own mod remains the source of truth. Collapsed NPCs
 * should not manufacture virtual Tribes resources while incapacitated.
 */
public final class TownsteadWorkerBridge {
    private TownsteadWorkerBridge() {}
    private static final String API="com.aetherianartificer.townstead.api.TownsteadAPI";
    /** Native Townstead schedule is observed, never modified. Unknown optional
     * schedule falls back to the old civic behavior. */
    public record Snapshot(boolean available,boolean known,boolean collapsed,String profession,
                           String professionPath,String currentActivity,boolean scheduleKnown,boolean gated) {
        public static Snapshot unknown(){return new Snapshot(true,false,false,"","","",false,false);}
        public boolean civicWorkAllowed(){return available && !explicitlyOffDuty(currentActivity);}
        public boolean visitWorksiteAllowed(){return civicWorkAllowed() && !gated;}
    }
    static boolean explicitlyOffDuty(String raw){
        if(raw==null)return false;
        String activity=raw.toLowerCase(Locale.ROOT).strip();
        if(activity.contains(":"))activity=activity.substring(activity.lastIndexOf(':')+1);
        return activity.equals("sleep")||activity.equals("sleeping")||activity.equals("rest")||
            activity.equals("resting")||activity.equals("social")||activity.equals("socialize")||
            activity.equals("eating")||activity.equals("eat")||activity.equals("leisure");
    }
    public static Snapshot inspect(Object npc){
        if(npc==null)return Snapshot.unknown();
        try {
            Class<?> api=Class.forName(API,false,TownsteadWorkerBridge.class.getClassLoader());
            return inspect(npc,api);
        }catch(ClassNotFoundException|LinkageError|SecurityException ignored){return Snapshot.unknown();}
    }
    public static Snapshot inspect(Object npc,Class<?> api){
        if(npc==null||api==null)return Snapshot.unknown();
        try {
            Method villager=null;
            for(Method m:api.getMethods())if(m.getName().equals("villager") &&
                    m.getParameterCount()==1 && m.getParameterTypes()[0].isInstance(npc)){
                villager=m;break;
            }
            if(villager==null)return Snapshot.unknown();
            Object snapshot=villager.invoke(null,npc);
            if(snapshot==null)return Snapshot.unknown();
            Object needs=snapshot.getClass().getMethod("needs").invoke(snapshot);
            if(needs==null)return Snapshot.unknown();
            Object value=needs.getClass().getMethod("collapsed").invoke(needs);
            if(!(value instanceof Boolean collapsed))return Snapshot.unknown();
            String profession=Objects.toString(snapshot.getClass().getMethod("professionId").invoke(snapshot),"");
            String path="",activity="";boolean scheduleKnown=false,gated=false;
            try {path=Objects.toString(snapshot.getClass().getMethod("professionPathId").invoke(snapshot),"");}
            catch(NoSuchMethodException ignored){/* earlier Townstead snapshot */}
            try {Object gate=needs.getClass().getMethod("gated").invoke(needs);
                if(gate instanceof Boolean flag)gated=flag;}
            catch(NoSuchMethodException ignored){/* earlier Townstead snapshot */}
            try {Object schedule=snapshot.getClass().getMethod("schedule").invoke(snapshot);
                if(schedule!=null){activity=Objects.toString(schedule.getClass().getMethod("currentActivity").invoke(schedule),"");scheduleKnown=true;}}
            catch(NoSuchMethodException ignored){/* earlier Townstead snapshot */}
            return new Snapshot(!collapsed && !gated,true,collapsed,profession,path,activity,scheduleKnown,gated);
        }catch(ReflectiveOperationException|LinkageError|SecurityException|IllegalArgumentException ignored){
            return Snapshot.unknown();
        }
    }
    public static boolean canWork(Object npc){return inspect(npc).civicWorkAllowed();}
}
