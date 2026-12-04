package dev.arandu.tribes.politics;

import java.nio.file.*;
import java.util.*;

/** Malformed but regex-matching properties must not crash later reconciliation. */
public final class SeapostKeyBoundsTest {
    private static int count;
    private static void ok(boolean valid){count++;if(!valid)throw new AssertionError("check "+count);}
    private static boolean rejects(Path file,String key)throws Exception{
        Files.writeString(file,"schema=1\nenabled=true\ncount=1\noutpost.0="+key+"\n");
        try{new SeapostRegistry(file);return false;}catch(java.io.IOException expected){return true;}
    }
    public static void main(String[] args)throws Exception{
        Path dir=Files.createTempDirectory("tribes-key-bounds-");Path file=dir.resolve("seaposts.properties");
        try{
            String dim="minecraft:overworld";
            for(int x:new int[]{Integer.MIN_VALUE,-1,0,1,Integer.MAX_VALUE}){
                String key=SeapostRegistry.key(dim,x,x);
                ok(SeapostRegistry.validKey(key));
                Files.writeString(file,"schema=1\nenabled=true\ncount=1\noutpost.0="+key+"\n");
                ok(new SeapostRegistry(file).isComplete(key));
            }
            for(String key:List.of("minecraft:overworld#2147483648:0",
                "minecraft:overworld#-2147483649:0","minecraft:overworld#0:99999999999",
                "minecraft:overworld#0:-99999999999","minecraft:overworld#0:bad",
                "not-a-dimension#0:0","minecraft:overworld#0:0#1:1",
                "minecraft:overworld#+1:0", "minecraft:overworld#01:0",
                "minecraft:overworld#-0:0")){
                ok(!SeapostRegistry.validKey(key));ok(rejects(file,key));
            }
            String existing=SeapostRegistry.key(dim,0,0);
            var registry=new SeapostRegistry(dir.resolve("empty.properties"));
            ok(registry.complete(existing));
            boolean failed=false;try{registry.complete("minecraft:overworld#2147483648:0");}
            catch(IllegalArgumentException expected){failed=true;}
            ok(failed);ok(registry.count()==1);
            System.out.println("SeapostKeyBoundsTest: "+count+" checks passed");
        }finally{try(var paths=Files.walk(dir)){paths.sorted(Comparator.reverseOrder()).forEach(p->{try{Files.deleteIfExists(p);}catch(Exception ignored){}});}}
    }
}
