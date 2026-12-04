package dev.arandu.tribes.politics;

import java.util.*;

public final class McaRelationshipReaderTest {
    private static int checks;
    public enum AgeState {BABY, CHILD, TEEN, ADULT}
    public static final class Memory {private final int hearts;public Memory(int hearts){this.hearts=hearts;}public int getHearts(){return hearts;}}
    public static final class Brain {private final Map<UUID,Memory> memories=new HashMap<>();public Map<UUID,Memory> getMemories(){return memories;}}
    public static final class Villager {
        private final Brain brain=new Brain();private AgeState age=AgeState.ADULT;
        public AgeState getAgeState(){return age;}
        public Brain getVillagerBrain(){return brain;}
    }
    public static final class Broken {public int getAgeState(){return 99;}public Object getVillagerBrain(){return null;}}
    private static void ok(boolean b,String label){checks++;if(!b)throw new AssertionError(label);}
    public static void main(String[] args){
        UUID p=UUID.randomUUID(),other=UUID.randomUUID();
        Villager villager=new Villager();
        ok(McaRelationshipReader.isAdult(villager),"MCA ADULT enum reflected");
        villager.age=AgeState.CHILD;ok(!McaRelationshipReader.isAdult(villager),"MCA child rejected");
        villager.age=AgeState.TEEN;ok(!McaRelationshipReader.isAdult(villager),"MCA teen rejected");
        villager.age=AgeState.ADULT;
        ok(McaRelationshipReader.hearts(villager,p)==0,"no memory means zero hearts");
        villager.brain.memories.put(p,new Memory(49));
        ok(McaRelationshipReader.hearts(villager,p)==49,"exact player hearts read");
        ok(McaRelationshipReader.hearts(villager,other)==0,"other player not attributed first player's hearts");
        villager.brain.memories.put(other,new Memory(-35));
        ok(McaRelationshipReader.hearts(villager,other)==-35,"negative hearts preserved as authoritative");
        ok(McaRelationshipReader.hearts(new Broken(),p)==null,"broken memory API fails closed");
        ok(!McaRelationshipReader.isAdult(new Broken()),"broken age API fails closed");
        ok(McaRelationshipReader.hearts(null,p)==null,"null entity fails closed");
        ok(McaRelationshipReader.hearts(villager,null)==null,"null player fails closed");
        ok(!McaRelationshipReader.isAdult(null),"null age fails closed");
        System.out.println("PASS: "+checks+" MCA reflection contract assertions");
    }
}
