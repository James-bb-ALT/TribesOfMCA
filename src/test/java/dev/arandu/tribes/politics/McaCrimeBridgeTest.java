package dev.arandu.tribes.politics;
import java.util.*;
public final class McaCrimeBridgeTest {
    public record Refusal(boolean refused,String reasonKey,String repairKey) {}
    public static class Api {
        static boolean detained,refused;
        public static Optional<Object> custody(Object server,UUID npc){return detained?Optional.of(new Object()):Optional.empty();}
        public static Refusal serviceRefusal(Object level,Object npc,UUID player,String kind){if(!kind.equals("trade"))throw new AssertionError("invented service");return new Refusal(refused,"reason","repair");}
    }
    public static class Broken {public static Object custody(Object server,UUID npc){return "invalid";}}
    public static void main(String[] args) {
        var id=UUID.randomUUID();Object world=new Object(),npc=new Object();
        if(McaCrimeBridge.custody(world,id,null).blocked()||McaCrimeBridge.trade(world,npc,id,null).blocked())throw new AssertionError("absent mod blocked");
        if(McaCrimeBridge.custody(world,id,Api.class).blocked())throw new AssertionError("free NPC blocked");
        Api.detained=true;if(!McaCrimeBridge.custody(world,id,Api.class).blocked())throw new AssertionError("custody ignored");
        if(McaCrimeBridge.trade(world,npc,id,Api.class).blocked())throw new AssertionError("allowed trade blocked");
        Api.refused=true;var result=McaCrimeBridge.trade(world,npc,id,Api.class);
        if(!result.blocked()||!result.repair().equals("repair"))throw new AssertionError("refusal lost");
        if(!McaCrimeBridge.custody(world,id,Broken.class).blocked()||McaCrimeBridge.custody(world,id,Broken.class).availability()!=McaCrimeBridge.Availability.INCOMPATIBLE)throw new AssertionError("broken API accepted");
        System.out.println("McaCrimeBridgeTest PASS: absent, free, detained, refused, allowed and incompatible API");
    }
}
