package dev.arandu.tribes.politics;

import java.io.*;
import java.nio.file.*;
import java.util.*;

/** Reject duplicate identities in nested lists, not only at the top-level. */
public final class PersistenceDuplicateTest {
    private static int checks;
    private static void yes(boolean ok,String message){checks++;if(!ok)throw new AssertionError(message);}
    private static Properties copy(Properties old){Properties p=new Properties();p.putAll(old);return p;}
    private static void corrupt(Path target,Properties props,String why)throws Exception {
        try(var out=Files.newOutputStream(target)){props.store(out,"invalid input");}
        byte[] original=Files.readAllBytes(target);
        try { new CommunityStore(target);throw new AssertionError(why+": corrupted save loaded"); }
        catch(IOException expected){checks++;}
        yes(Arrays.equals(original,Files.readAllBytes(target)),why+": corrupted bytes were modified");
    }
    public static void main(String[] args)throws Exception {
        Path dir=Files.createTempDirectory("tribes063duplicates_");
        try {
            Path path=dir.resolve("world/data/crew.properties");
            CommunityStore store=new CommunityStore(path);
            UUID leader=UUID.randomUUID(),one=UUID.randomUUID(),two=UUID.randomUUID();
            var community=store.ledger().found(leader,List.of(one,two),"tribesofmca:maya",20,false);
            store.ledger().record(community,"TEST_EVENT","TEST",leader,one,40,10);
            store.ledger().talk(leader,one,CommunityLedger.SocialAction.GREET,50,10,"friendly");
            store.save();
            Properties baseline=new Properties();try(var in=Files.newInputStream(path)){baseline.load(in);}
            yes(new CommunityStore(path).ledger().members().size()==2,"valid baseline");
            String comm="c."+community.id+".";
            var invalid=copy(baseline);
            invalid.setProperty(comm+"members",one+","+one+","+two);
            corrupt(path,invalid,"duplicate community member");
            invalid=copy(baseline);
            String events=baseline.getProperty(comm+"events","");
            yes(!events.isEmpty(),"event history exists");
            invalid.setProperty(comm+"events",events+","+events.split(",")[0]);
            corrupt(path,invalid,"duplicate event id");
            invalid=copy(baseline);
            String memory=baseline.getProperty("m."+one+".knowledge","");
            // A duplicate ID must be rejected even if it points to a valid event.
            invalid.setProperty("m."+one+".knowledge",events.split(",")[0]+","+events.split(",")[0]);
            corrupt(path,invalid,"duplicate rumor memory id");
            String bond=baseline.getProperty("socialBonds","");
            yes(!bond.isEmpty(),"bond saved");
            invalid=copy(baseline);invalid.setProperty("socialBonds",bond+","+bond);
            corrupt(path,invalid,"duplicate social bond id");
            invalid=copy(baseline);String bogus=UUID.randomUUID().toString();
            invalid.setProperty("relations",bogus+","+bogus);
            corrupt(path,invalid,"duplicate diplomatic relation id");
            System.out.println("PersistenceDuplicateTest: "+checks+" checks passed");
        }finally{try(var walk=Files.walk(dir)){for(Path file:walk.sorted(Comparator.reverseOrder()).toList())Files.deleteIfExists(file);}}
    }
}
