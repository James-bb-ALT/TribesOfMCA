package dev.arandu.tribes.politics;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.io.*;
import java.util.*;

/** Corrupt world properties are rejected (fail-closed) rather than silently changing gameplay. */
public final class PersistenceIntegrityTest {
    private static int checks;
    private static void yes(boolean state,String reason){checks++;if(!state)throw new AssertionError(reason);}
    private static String csv(Collection<UUID> ids){return String.join(",",ids.stream().map(UUID::toString).toList());}
    private static void assertFails(Path file,Properties modified,String message)throws Exception {
        try(OutputStream o=Files.newOutputStream(file)){modified.store(o,"integrity mutation");}
        byte[] before=Files.readAllBytes(file);
        boolean refused=false;
        try{new CommunityStore(file);}catch(IOException expected){refused=true;}
        yes(refused,message);
        yes(Arrays.equals(before,Files.readAllBytes(file)),"input bytes must remain untouched");
    }
    private static Properties copy(Properties src){Properties p=new Properties();p.putAll(src);return p;}
    public static void main(String[] args)throws Exception{
        Path root=Files.createTempDirectory("tribes-062-integrity-");
        try{
            Path path=root.resolve("world/data/politics.properties");
            CommunityStore store=new CommunityStore(path);
            UUID player=UUID.randomUUID(),a=UUID.randomUUID(),b=UUID.randomUUID();
            var community=store.ledger().found(player,List.of(a,b),"tribesofmca:nordic",1000,false);
            store.save();
            Properties pristine=new Properties();
            try(InputStream in=Files.newInputStream(path)){pristine.load(in);}
            yes(pristine.getProperty("schema").equals("1"),"old schema remains supported");
            yes(new CommunityStore(path).ledger().community(community.id)!=null,"pristine file loads");
            String ckey="c."+community.id+".playerCaptain";
            Properties corrupt=copy(pristine);corrupt.setProperty(ckey,"tru");
            assertFails(path,corrupt,"noncanonical playerCaptain flag rejected");
            corrupt=copy(pristine);corrupt.setProperty("m."+a+".alive","definitely");
            assertFails(path,corrupt,"noncanonical alive flag rejected");
            corrupt=copy(pristine);corrupt.setProperty("communities",community.id+","+community.id);
            assertFails(path,corrupt,"duplicate community UUID rejected");
            corrupt=copy(pristine);corrupt.setProperty("members",a+","+a+","+b);
            assertFails(path,corrupt,"duplicate member UUID rejected");
            corrupt=copy(pristine);corrupt.setProperty("m."+a+".loyalty","101");
            assertFails(path,corrupt,"out-of-range attributes rejected");
            try(OutputStream out=Files.newOutputStream(path)){pristine.store(out,"restored");}
            var restored=new CommunityStore(path).ledger();
            yes(restored.members().size()==2 && restored.community(community.id)!=null,"valid data restored");
            System.out.println("PersistenceIntegrityTest: "+checks+" checks passed");
        }finally{try(var stream=Files.walk(root)){for(Path p:stream.sorted(Comparator.reverseOrder()).toList())Files.deleteIfExists(p);}}
    }
}
