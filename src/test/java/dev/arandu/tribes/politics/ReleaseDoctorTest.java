package dev.arandu.tribes.politics;

import java.nio.file.*;
import java.util.*;

public final class ReleaseDoctorTest {
    private static int count;
    private static void ok(boolean b){count++;if(!b)throw new AssertionError("check "+count);}
    public static void main(String[] args)throws Exception{
        Path tmp=Files.createTempDirectory("tribes-doctor-");
        try{
            var ledger=new CommunityLedger();
            var empty=ReleaseDoctor.inspect(ledger,null,-1);
            ok(empty.communities()==0);ok(empty.byCulture().size()==6);
            ok(empty.warnings().size()==2);ok(empty.seaposts()==-1);
            var posts=new SeapostRegistry(tmp.resolve("posts.properties"));
            var ready=ReleaseDoctor.inspect(ledger,posts,WardrobeCatalog.REGISTERED_OUTFITS);
            ok(ready.warnings().isEmpty());ok(ready.seaposts()==0);
            var badWardrobe=ReleaseDoctor.inspect(ledger,posts,34);
            ok(badWardrobe.warnings().size()==1);
            for(String culture:CultureCatalog.ids()){
                var captain=UUID.randomUUID();
                ledger.found(captain,List.of(UUID.randomUUID()),culture,1,true);
            }
            var counted=ReleaseDoctor.inspect(ledger,posts,WardrobeCatalog.REGISTERED_OUTFITS);
            ok(counted.communities()==6);ok(counted.members()==6);
            for(String culture:CultureCatalog.ids())ok(counted.byCulture().get(culture)==1L);
            boolean immutable=false;try{counted.byCulture().put("unknown",1L);}catch(UnsupportedOperationException expected){immutable=true;}
            ok(immutable);
            System.out.println("ReleaseDoctorTest: "+count+" checks passed");
        }finally{try(var paths=Files.walk(tmp)){paths.sorted(Comparator.reverseOrder()).forEach(p->{try{Files.deleteIfExists(p);}catch(Exception ignored){}});}}
    }
}
