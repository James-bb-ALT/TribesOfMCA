package dev.arandu.tribes.politics;

import java.util.*;
import static dev.arandu.tribes.politics.OutfitOwnershipPolicy.Decision.*;

/** Exercise every role and gender; no Minecraft dependency. */
public final class OutfitOwnershipPolicyTest {
    private static int count;
    private static void yes(boolean value,String label){count++;if(!value)throw new AssertionError(label);}
    public static void main(String[] args) {
        List<String> owned=WardrobeCatalog.pirateRolePresets();
        yes(owned.size()==10,"10 presets");
        yes(new HashSet<>(owned).size()==10,"no duplicated preset");
        for(var gender:WardrobeCatalog.Gender.values()){
            for(var oldRole:CommunityLedger.Role.values()){
                String old=WardrobeCatalog.pirateOutfit(gender,oldRole);
                for(var newRole:CommunityLedger.Role.values()){
                    String changed=WardrobeCatalog.pirateOutfit(gender,newRole);
                    var choice=OutfitOwnershipPolicy.decide(old,changed,true,true,false,owned);
                    yes(choice==(oldRole==newRole?ALREADY_SET:APPLY),"owned role transition "+oldRole+" -> "+newRole);
                    yes(OutfitOwnershipPolicy.decide(old,changed,true,false,false,owned)==REJECT,
                        "foreign lock ignored");
                }
                yes(OutfitOwnershipPolicy.decide("custom:armor.png",old,true,true,false,owned)==REJECT,
                    "changed custom attire not replaced");
                yes(OutfitOwnershipPolicy.decide("custom:armor.png",old,false,true,false,owned)==REJECT,
                    "ownership marker cannot replace custom attire");
                yes(OutfitOwnershipPolicy.decide("mca:random.png",old,false,false,true,owned)==APPLY,
                    "fresh unlocked spawn gets assigned uniform");
                yes(OutfitOwnershipPolicy.decide("mca:random.png",old,true,false,true,owned)==REJECT,
                    "fresh locked outfit preserved");
                yes(OutfitOwnershipPolicy.decide("mca:random.png",old,false,false,false,owned)==REJECT,
                    "ordinary MCA resident unaffected");
            }
        }
        yes(OutfitOwnershipPolicy.decide(owned.get(0),owned.get(0),false,false,true,owned)==ALREADY_SET,
            "fresh spawn already wearing requested uniform must become owned and locked");
        yes(OutfitOwnershipPolicy.decide(null,owned.get(0),true,true,false,owned)==REJECT,"null existing outfit fail closed");
        yes(OutfitOwnershipPolicy.decide(owned.get(0),"foreign:foo.png",false,true,false,owned)==REJECT,"foreign target blocked");
        System.out.println("OutfitOwnershipPolicyTest: "+count+" checks passed");
    }
}
