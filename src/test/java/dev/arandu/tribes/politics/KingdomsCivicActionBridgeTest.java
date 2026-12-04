package dev.arandu.tribes.politics;

import java.util.Optional;
/** Test the actual 0.3.0 public method names and behavior with typed doubles. */
public final class KingdomsCivicActionBridgeTest {
    static int checks;
    static void ok(boolean yes,String what){checks++;if(!yes)throw new AssertionError(what);}
    public record Result(boolean success,String reason,Optional<java.util.UUID> settlement) { }
    public record Context(String organization,String role,boolean servicesAvailable,
                          boolean introductionQualified,boolean commissionQualified) { }
    public static final class Player { }
    public static final class Citizen { }
    public static final class Api {
        static int introductionRequests,commissionRequests;
        static boolean allowed=true,available=true;
        public static Optional<Context> speakerContext(Player player,Citizen citizen){
            return Optional.of(new Context("guild","citizen",available,allowed,allowed));
        }
        public static Result requestIntroduction(Player player,Citizen citizen){
            introductionRequests++;return new Result(true,"accepted",Optional.empty());
        }
        public static Result requestCommissions(Player player,Citizen citizen){
            commissionRequests++;return new Result(false,"not ready",Optional.empty());
        }
        public static void attach(Object server,Object actions){throw new AssertionError("Foreign integration ownership must remain untouched");}
    }
    public static final class NullApi {
        public static Optional<Context> speakerContext(Player player,Citizen citizen){return Optional.empty();}
        public static Result requestIntroduction(Player player,Citizen citizen){throw new AssertionError("Never invoke without context");}
    }
    public static final class BrokenApi {
        public static String speakerContext(Player p,Citizen c){return "invalid";}
        public static Result requestIntroduction(Player p,Citizen c){throw new AssertionError("Never invoke invalid ABI");}
    }
    public static void main(String[] args){
        var player=new Player();var npc=new Citizen();
        var init=KingdomsCivicActionBridge.request(player,npc,KingdomsCivicActionBridge.Action.INTRODUCTION,Api.class);
        ok(init.available()&&init.authorized()&&init.performed()&&init.success(),"direct native introduction");
        ok(init.organization().equals("guild")&&init.role().equals("citizen"),"native context read");
        ok(Api.introductionRequests==1,"exactly one external call");
        var commissions=KingdomsCivicActionBridge.request(player,npc,KingdomsCivicActionBridge.Action.COMMISSIONS,Api.class);
        ok(commissions.performed()&&!commissions.success()&&commissions.reason().equals("not ready"),"Kingdoms result is authoritative");
        ok(Api.commissionRequests==1,"exactly one commission call");
        Api.allowed=false;
        var denied=KingdomsCivicActionBridge.request(player,npc,KingdomsCivicActionBridge.Action.INTRODUCTION,Api.class);
        ok(denied.available()&&!denied.authorized()&&!denied.performed(),"Kingdoms authorization respected");
        ok(Api.introductionRequests==1,"no unauthorized requests");
        Api.allowed=true;Api.available=false;
        ok(!KingdomsCivicActionBridge.request(player,npc,KingdomsCivicActionBridge.Action.COMMISSIONS,Api.class).performed(),"disabled external service");
        Api.available=true;
        ok(!KingdomsCivicActionBridge.request(player,npc,KingdomsCivicActionBridge.Action.INTRODUCTION,NullApi.class).performed(),"no recognized civic context");
        ok(!KingdomsCivicActionBridge.request(player,npc,KingdomsCivicActionBridge.Action.INTRODUCTION,BrokenApi.class).performed(),"malformed API denied");
        ok(!KingdomsCivicActionBridge.request(player,npc,KingdomsCivicActionBridge.Action.INTRODUCTION,Object.class).performed(),"unrelated class denied");
        ok(!KingdomsCivicActionBridge.request(null,npc,KingdomsCivicActionBridge.Action.INTRODUCTION,Api.class).performed(),"null player denied");
        ok(!KingdomsCivicActionBridge.request(player,null,KingdomsCivicActionBridge.Action.INTRODUCTION,Api.class).performed(),"null citizen denied");
        ok(Api.introductionRequests==1&&Api.commissionRequests==1,"no duplicated foreign calls");
        System.out.println("KingdomsCivicActionBridgeTest: "+checks+" checks OK; native civic actions, native permissions, no foreign governance writes");
    }
}
