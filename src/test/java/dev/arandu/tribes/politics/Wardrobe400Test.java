package dev.arandu.tribes.politics;
import java.util.*;
public final class Wardrobe400Test {
 public static void main(String[] args){
  String[] professions={"minecraft:armorer","minecraft:butcher","minecraft:cartographer","minecraft:cleric","minecraft:farmer","minecraft:fisherman","minecraft:fletcher","minecraft:leatherworker","minecraft:librarian","minecraft:mason","minecraft:shepherd","minecraft:toolsmith","minecraft:weaponsmith","townstead:baker","townstead:beverage_artisan","townstead:climatologist","townstead:cook","townstead:hunter","townstead:scribe","townstead:tailor","townstead:witch"};
  for(String culture:CultureCatalog.ids())for(var gender:WardrobeCatalog.Gender.values()){
   var civilians=new HashSet<String>();for(int i=0;i<70;i++)if(!civilians.add(WardrobeCatalog.culturalCivilian(culture,gender,i)))throw new AssertionError("duplicate civilian");
   Set<String> roles=new HashSet<>();for(String p:professions){String result=WardrobeCatalog.professionOutfit(culture,gender,p);if(result==null||!roles.add(result)||civilians.contains(result))throw new AssertionError("profession "+culture+" "+p);}
   if(!WardrobeCatalog.professionOutfit(culture,gender,"toughasnails:climatologist").equals(WardrobeCatalog.professionOutfit(culture,gender,"townstead:climatologist")))throw new AssertionError("alias");
   for(String p:new String[]{"minecraft:none","unknown:farmer","bad:../farmer","farmer","","townstead:unknown"})if(WardrobeCatalog.professionOutfit(culture,gender,p)!=null)throw new AssertionError("unknown profession accepted "+p);
   for(int i=0;i<3;i++){String leader=WardrobeCatalog.leaderOutfit(culture,gender,new UUID(0,i));if(!leader.contains("/leaders/leader_")||civilians.contains(leader)||roles.contains(leader))throw new AssertionError("leader selection");}
  }
  System.out.println("Wardrobe400Test: genders, six cultures, 70 civilian choices, three leaders and 21 native professions passed");
 }
}
