package dev.arandu.tribes.politics;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.channels.FileChannel;
import java.nio.file.*;
import java.util.*;
import java.util.regex.Pattern;

/**
 * World-local, independent save file for Fish of Thieves seaposts populated by this addon.
 * It never modifies Fish of Thieves, MCA, Townstead or the existing political ledger.
 * A committed outpost remains committed after NPC deaths: no respawn loops.
 */
public final class SeapostRegistry {
    private static final Pattern DIMENSION=Pattern.compile("[a-z0-9_.-]+:[a-z0-9_./-]+");
    private static final Pattern KEY=Pattern.compile("[a-z0-9_.-]+:[a-z0-9_./-]+#[+-]?[0-9]{1,11}:[+-]?[0-9]{1,11}");
    private static final int LIMIT=100_000;
    private final Path file;
    private final Set<String> complete=new HashSet<>();
    private boolean enabled=true, dirty;

    public SeapostRegistry(Path file) throws IOException {
        this.file=Objects.requireNonNull(file,"file").toAbsolutePath().normalize();
        if(!Files.exists(this.file))return;
        if(Files.size(this.file)>8L*1024L*1024L)throw new IOException("Seapost file too large (original preserved)");
        Properties props=new Properties();
        try(InputStream in=Files.newInputStream(this.file)){props.load(in);}
        if(!"1".equals(props.getProperty("schema")))throw new IOException("Unsupported seapost schema (original preserved)");
        if(!Set.of("true","false").contains(props.getProperty("enabled")))throw new IOException("Invalid seapost enabled flag");
        enabled=Boolean.parseBoolean(props.getProperty("enabled"));
        int count;
        try{count=Integer.parseInt(props.getProperty("count","-1"));}
        catch(NumberFormatException bad){throw new IOException("Invalid seapost record count",bad);}
        if(count<0||count>LIMIT)throw new IOException("Invalid seapost record count");
        for(int i=0;i<count;i++){
            String value=props.getProperty("outpost."+i);
            if(!validKey(value)||!complete.add(value))throw new IOException("Invalid or duplicate seapost key; original preserved");
        }
    }
    /** In addition to matching the syntax, coordinates must be valid signed 32-bit
     * chunk indexes. A key with an oversized number previously loaded but then
     * crashed reconciliation, disabling the entire politics subsystem. */
    public static boolean validKey(String value){
        if(value==null||!KEY.matcher(value).matches())return false;
        int hash=value.lastIndexOf('#'),colon=value.lastIndexOf(':');
        if(hash<1||colon<=hash)return false;
        try {
            int cx=Integer.parseInt(value.substring(hash+1,colon));
            int cz=Integer.parseInt(value.substring(colon+1));
            return key(value.substring(0,hash),cx,cz).equals(value);
        }catch(NumberFormatException invalid){return false;}
    }
    public static String key(String dimension,int chunkX,int chunkZ){
        if(dimension==null||!DIMENSION.matcher(dimension).matches())throw new IllegalArgumentException("Invalid dimension");
        return dimension+"#"+chunkX+":"+chunkZ;
    }
    public static String tag(int chunkX,int chunkZ){
        // Negative coordinates use 'n', to stay within the ShipOrigin allowed charset.
        return ShipOrigin.newTag("fot_"+encoded(chunkX)+"_"+encoded(chunkZ));
    }
    private static String encoded(int coordinate){return coordinate<0 ? "n"+Long.toString(-(long)coordinate) : Integer.toString(coordinate);}
    public synchronized boolean isComplete(String key){return complete.contains(key);}
    public synchronized Set<String> completedKeys(){return Set.copyOf(complete);}
    /** Only the reconciler may reopen an orphaned commitment. Original file is
     * backed up on save and never overwritten if its schema is unreadable. */
    public synchronized boolean reopen(String key){
        if(complete.remove(key)){dirty=true;return true;}
        return false;
    }
    public synchronized int count(){return complete.size();}
    public synchronized boolean enabled(){return enabled;}
    public synchronized void enabled(boolean value){if(enabled!=value){enabled=value;dirty=true;}}
    public synchronized boolean complete(String key){
        if(!validKey(key))throw new IllegalArgumentException("Invalid seapost key");
        if(complete.size()>=LIMIT)throw new IllegalStateException("Too many seapost anchors");
        if(complete.add(key)){dirty=true;return true;}return false;
    }
    public synchronized boolean dirty(){return dirty;}
    /** Throws on failed save and leaves dirty=true so the next save can retry. */
    public synchronized void save() throws IOException {
        if(!dirty)return;
        Properties p=new Properties();p.setProperty("schema","1");p.setProperty("enabled",Boolean.toString(enabled));
        List<String> ordered=complete.stream().sorted().toList();p.setProperty("count",Integer.toString(ordered.size()));
        for(int i=0;i<ordered.size();i++)p.setProperty("outpost."+i,ordered.get(i));
        Files.createDirectories(file.getParent());
        Path tmp=file.resolveSibling(file.getFileName()+".tmp");
        try{
            try(OutputStream out=Files.newOutputStream(tmp,StandardOpenOption.CREATE,StandardOpenOption.TRUNCATE_EXISTING)){p.store(out,"Tribes of MCA Seapost v1");}
            try(FileChannel channel=FileChannel.open(tmp,StandardOpenOption.READ)){channel.force(true);}
            if(Files.exists(file)){
                // Do not overwrite an unreadable/corrupt file that appeared since load.
                new SeapostRegistry(file);
                Files.copy(file,file.resolveSibling(file.getFileName()+".bak"),StandardCopyOption.REPLACE_EXISTING);
            }
            try{Files.move(tmp,file,StandardCopyOption.ATOMIC_MOVE,StandardCopyOption.REPLACE_EXISTING);}
            catch(AtomicMoveNotSupportedException ignored){Files.move(tmp,file,StandardCopyOption.REPLACE_EXISTING);}
            dirty=false;
        }finally{Files.deleteIfExists(tmp);}
    }
}
