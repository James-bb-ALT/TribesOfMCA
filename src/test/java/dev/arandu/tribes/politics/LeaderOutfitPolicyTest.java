package dev.arandu.tribes.politics;
public final class LeaderOutfitPolicyTest {
    public static void main(String[] args) {
        if(!LeaderOutfitPolicy.mayUpdate("owned","owned","birth",true))throw new AssertionError("owned outfit");
        if(LeaderOutfitPolicy.mayUpdate("custom","owned","birth",true))throw new AssertionError("player override");
        if(LeaderOutfitPolicy.mayUpdate("owned","owned","birth",false))throw new AssertionError("unlocked outfit");
        if(LeaderOutfitPolicy.mayUpdate("owned","","birth",true))throw new AssertionError("legacy NPC");
        if(LeaderOutfitPolicy.mayUpdate("owned","owned","",true))throw new AssertionError("missing birth outfit");
        if(LeaderOutfitPolicy.mayUpdate(null,"owned","birth",true))throw new AssertionError("missing current outfit");
        System.out.println("LeaderOutfitPolicyTest: ownership and opt-out checks passed");
    }
}
