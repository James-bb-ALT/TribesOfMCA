package dev.arandu.tribes.politics;

/** Contract simulation for the actual TownsteadAPI.villager(...).needs().collapsed(). */
public final class TownsteadWorkerBridgeTest {
    private static int n;
    private static void ok(boolean b,String msg){n++;if(!b)throw new AssertionError(msg);}
    public static final class Npc {public boolean collapsed,gated;public String job="woodworker";
        public String path="townstead:carpenter";public String activity="work";}
    public static final class Needs {
        public final boolean collapsed;public Needs(boolean c){collapsed=c;}
        public boolean collapsed(){return collapsed;}
    }
    public static final class NeedsExtended {
        final Npc npc; public NeedsExtended(Npc n){npc=n;}
        public boolean collapsed(){return npc.collapsed;}
        public boolean gated(){return npc.gated;}
    }
    public static final class Schedule {
        final String activity;public Schedule(String activity){this.activity=activity;}
        public String currentActivity(){return activity;}
    }
    public static final class SnapshotExtended {
        final Npc npc;public SnapshotExtended(Npc npc){this.npc=npc;}
        public NeedsExtended needs(){return new NeedsExtended(npc);}
        public String professionId(){return npc.job;}
        public String professionPathId(){return npc.path;}
        public Schedule schedule(){return new Schedule(npc.activity);}
    }
    public static final class TownsteadExtendedApi {
        public static SnapshotExtended villager(Npc npc){return new SnapshotExtended(npc);}
    }
    public static final class Snapshot {
        final Npc npc;public Snapshot(Npc value){npc=value;}
        public Needs needs(){return new Needs(npc.collapsed);}
        public String professionId(){return npc.job;}
    }
    public static final class TownsteadApi {
        public static Snapshot villager(Npc villager){return new Snapshot(villager);}
    }
    public static final class NoTownstead {}
    public static void main(String[] args){
        Npc npc=new Npc();
        var healthy=TownsteadWorkerBridge.inspect(npc,TownsteadApi.class);
        ok(healthy.known(),"API available");
        ok(healthy.available(),"healthy worker can contribute");
        ok(!healthy.collapsed(),"healthy worker not collapsed");
        ok("woodworker".equals(healthy.profession()),"native profession surfaced without overwrite");
        npc.collapsed=true;
        var bad=TownsteadWorkerBridge.inspect(npc,TownsteadApi.class);
        ok(bad.known(),"collapsed worker response valid");
        ok(!bad.available(),"collapsed worker cannot create resources");
        ok(bad.collapsed(),"collapsed worker diagnosis");
        var missing=TownsteadWorkerBridge.inspect(npc,NoTownstead.class);
        ok(!missing.known(),"missing API never invents Townstead status");
        ok(missing.available(),"missing optional needs info does not break baseline civic work");
        ok(!TownsteadWorkerBridge.inspect(null,TownsteadApi.class).known(),"null entity fail safe");
        ok(!TownsteadWorkerBridge.inspect(new Object(),TownsteadApi.class).known(),"unrelated entity not modified");
        npc.collapsed=false;
        var extended=TownsteadWorkerBridge.inspect(npc,TownsteadExtendedApi.class);
        ok(extended.known()&&extended.scheduleKnown(),"Townstead 0.8.x schedule inspected");
        ok(extended.civicWorkAllowed()&&extended.visitWorksiteAllowed(),"work activity permits civic work");
        ok(extended.professionPath().equals("townstead:carpenter"),"native profession path read without mutation");
        npc.activity="sleep";
        extended=TownsteadWorkerBridge.inspect(npc,TownsteadExtendedApi.class);
        ok(!extended.civicWorkAllowed()&&!extended.visitWorksiteAllowed(),"sleep prevents virtual work and visits");
        npc.activity="minecraft:rest";
        ok(!TownsteadWorkerBridge.inspect(npc,TownsteadExtendedApi.class).civicWorkAllowed(),"namespaced rest prevents work");
        npc.activity="work";npc.gated=true;
        var gated=TownsteadWorkerBridge.inspect(npc,TownsteadExtendedApi.class);
        ok(gated.gated()&&!gated.civicWorkAllowed(),"gated native needs prevent work");
        npc.gated=false;
        ok(TownsteadWorkerBridge.inspect(npc,TownsteadExtendedApi.class).available(),"gate released on next observation");
        System.out.println("TownsteadWorkerBridgeTest: "+n+" checks OK");
    }
}
