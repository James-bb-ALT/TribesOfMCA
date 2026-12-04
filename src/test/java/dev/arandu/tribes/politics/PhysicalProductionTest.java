package dev.arandu.tribes.politics;

import java.util.*;
import java.nio.file.*;
import java.io.*;

public final class PhysicalProductionTest {
    private static int checks;
    static void ok(boolean value,String message){checks++;if(!value)throw new AssertionError(message);}
    static void reject(Runnable action,String message){boolean rejected=false;try{action.run();}catch(IllegalStateException|IllegalArgumentException e){rejected=true;}ok(rejected,message);}
    static UUID uid(){return UUID.randomUUID();}
    static boolean rejectsFile(Path p){try{CommunityStore.read(p);return false;}catch(IOException e){return true;}}
    static void damage(Path original,Path newPath,String key,String value)throws Exception {
        Files.copy(original,newPath,StandardCopyOption.REPLACE_EXISTING);
        Properties data=new Properties();try(var in=Files.newInputStream(newPath)){data.load(in);}
        data.setProperty(key,value);try(var out=Files.newOutputStream(newPath)){data.store(out,"corruption test");}
    }
    public static void main(String[] args)throws Exception{
        ok(PhysicalProduction.RECIPES.size()==3,"exact three vanilla recipes");
        for(var recipe:PhysicalProduction.RECIPES){
            var found=PhysicalProduction.recipe(recipe.work(),Map.of(recipe.input(),recipe.used()));
            ok(recipe.equals(found),"valid actual-stock recipe");
            ok(PhysicalProduction.recipe(recipe.work(),Map.of(recipe.input(),recipe.used()-1))==null,"no ingredients no recipe");
            ok(recipe.receipt().length()<128,"bounded receipt");
        }
        ok(PhysicalProduction.recipe(null,Map.of())==null,"no unknown work");
        ok(PhysicalProduction.recipe(CivicDevelopment.Resource.FOOD,null)==null,"no unknown barrel");
        reject(()->PhysicalProduction.recipe(CivicDevelopment.Resource.FOOD,Map.of("minecraft:wheat",-1)),"invalid negative inventory");
        reject(()->new PhysicalProduction.Recipe(CivicDevelopment.Resource.FOOD,"mod:item",3,"minecraft:bread",1),"reject modded items");
        Path dir=Files.createTempDirectory("tribes094-production-"), file=dir.resolve("ledger.properties");
        var store=new CommunityStore(file);var ledger=store.ledger();int x=0;
        List<UUID> ids=new ArrayList<>();
        for(String culture:CultureCatalog.ids()){
            final int coord=x*120;
            var city=ledger.villageCrew("minecraft:overworld;"+coord+",70,0",culture,
                List.of(uid(),uid(),uid()),1000);ids.add(city.id);
            ok(!ledger.world().canProduce(ledger,city.id,40000),"legacy default OFF");
            reject(()->ledger.world().setPhysicalProduction(ledger,city.id,true,1002),"warehouse required");
            ledger.world().bindWarehouse(ledger,city.id,new WorldDynamics.Warehouse("minecraft:overworld",coord,70,4),1010);
            ok(ledger.world().setPhysicalProduction(ledger,city.id,true,1011),"opt in production");
            ok(ledger.world().canProduce(ledger,city.id,1012),"first cycle eligible");
            ledger.world().reserveProduction(ledger,city.id,1012,PhysicalProduction.RECIPES.get(0));
            ok(ledger.world().settlement(city.id).pendingRecipe.equals(PhysicalProduction.RECIPES.get(0).receipt()),"saved reservation identifies recipe");
            ok(!ledger.world().canProduce(ledger,city.id,120000),"pending cannot replay");
            ok(ledger.world().setPhysicalProduction(ledger,city.id,false,11000),"emergency off during pending");
            reject(()->ledger.world().setPhysicalProduction(ledger,city.id,true,11001),"pending cannot reenable");
            reject(()->ledger.world().bindWarehouse(ledger,city.id,new WorldDynamics.Warehouse("minecraft:overworld",coord+1,70,5),11000),"no rebind during pending");
            x++;
        }
        store.save();var reloaded=new CommunityStore(file).ledger();
        for(UUID id:ids){
            var state=reloaded.world().settlement(id);
            ok(state.pendingProduction,"pending durable across restart");
            ok(state.pendingRecipe.equals(PhysicalProduction.RECIPES.get(0).receipt()),"pending recipe survives crash");
            ok(!state.physicalProductionEnabled,"emergency off persisted");
            ok(!reloaded.world().canProduce(reloaded,id,200000),"pending remains blocked after many ticks");
            reloaded.world().confirmProduction(reloaded,id,20100,PhysicalProduction.RECIPES.get(0).receipt());
            ok(!state.pendingProduction,"confirmed in domain");
            ok(reloaded.world().setPhysicalProduction(reloaded,id,true,20101),"reenable after confirmed");
            ok(!reloaded.world().canProduce(reloaded,id,20102),"cooldown blocks another craft");
            ok(reloaded.world().canProduce(reloaded,id,26100),"cooldown expires");
        }
        var legacy=dir.resolve("old.properties");Files.copy(file,legacy);
        Properties old=new Properties();try(var in=Files.newInputStream(legacy)){old.load(in);}
        old.stringPropertyNames().stream().filter(k->k.endsWith("physicalProductionEnabled")||
            k.endsWith("pendingProduction")||k.endsWith("pendingRecipe")||k.endsWith("lastProductionAt"))
            .toList().forEach(old::remove);
        try(var out=Files.newOutputStream(legacy)){old.store(out,"0.9.3 simulated");}
        var loadedOld=CommunityStore.read(legacy);
        for(UUID id:ids){
            var st=loadedOld.world().settlement(id);
            ok(!st.physicalProductionEnabled&&!st.pendingProduction&&st.lastProductionAt==0,"0.9.3 defaults closed");
        }
        Path bad=dir.resolve("broken.properties");UUID first=ids.get(0);
        damage(file,bad,"wd."+first+".pendingProduction","maybe");ok(rejectsFile(bad),"reject invalid pending");
        damage(file,bad,"wd."+first+".physicalProductionEnabled","1");ok(rejectsFile(bad),"reject invalid opt in");
        damage(file,bad,"wd."+first+".lastProductionAt","-50");ok(rejectsFile(bad),"reject negative production tick");
        damage(file,bad,"wd."+first+".pendingRecipe","minecraft:diamond / 1 => minecraft:netherite_ingot / 1");
        ok(rejectsFile(bad),"reject unsupported pending recipe");
        ok(!rejectsFile(file),"original immutable after malformed loads");
        System.out.println("PhysicalProductionTest: "+checks+" checks OK; 6 cultures, recipes, opt-in, PENDING, reload, corruption, legacy saves");
    }
}
