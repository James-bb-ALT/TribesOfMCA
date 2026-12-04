package dev.arandu.tribes.politics;

import java.io.*;
import java.nio.file.*;
import java.util.*;

/** Separate save: never adds dwarves to the six-culture human ledger. Corruption fails closed. */
public final class DwarfRelationsStore {
    public record Port(UUID npc,String type,String dimension,int x,int y,int z) {}
    private final Path file;
    public final Map<UUID,Port> ports=new LinkedHashMap<>();
    private final Map<String,DwarfDiplomacy.Relation> relations=new LinkedHashMap<>();
    public DwarfRelationsStore(Path file) throws IOException {
        this.file=file;
        if(!Files.exists(file))return;
        try(InputStream in=Files.newInputStream(file)) {
            Properties p=new Properties();p.load(in);
            if(!"1".equals(p.getProperty("schema")))throw new IllegalArgumentException("schema");
            int count=bounded(p,"ports",512);
            for(int i=0;i<count;i++) {
                String k="port."+i+"."; UUID id=UUID.fromString(p.getProperty(k+"npc"));
                String type=p.getProperty(k+"type"),dim=p.getProperty(k+"dimension");
                if(!DwarfIdentityPolicy.supports(type) || dim==null || !dim.matches("[a-z0-9_.-]+:[a-z0-9_./-]+"))throw new IllegalArgumentException("port");
                var port=new Port(id,type,dim,Integer.parseInt(p.getProperty(k+"x")),Integer.parseInt(p.getProperty(k+"y")),Integer.parseInt(p.getProperty(k+"z")));
                if(ports.put(id,port)!=null)throw new IllegalArgumentException("duplicate port");
            }
            count=bounded(p,"relations",4096);
            for(int i=0;i<count;i++) {
                String k="relation."+i+".",key=p.getProperty(k+"key");
                String[] ids=key.split("/",-1);
                if(ids.length!=2 || !ports.containsKey(UUID.fromString(ids[1])))throw new IllegalArgumentException("orphan relation");
                UUID.fromString(ids[0]);
                var r=new DwarfDiplomacy.Relation();r.trust=Integer.parseInt(p.getProperty(k+"trust"));
                r.contactAt=Long.parseLong(p.getProperty(k+"contactAt"));r.tradeAt=Long.parseLong(p.getProperty(k+"tradeAt"));
                r.pact=bool(p,k+"pact");r.pending=bool(p,k+"pending");r.receipt=p.getProperty(k+"receipt","");
                if(r.trust< -100 || r.trust>100 || r.contactAt<0 || r.tradeAt<0 || r.receipt.length()>512 || (r.pact && r.trust<20))throw new IllegalArgumentException("relation");
                if(relations.put(key,r)!=null)throw new IllegalArgumentException("duplicate relation");
            }
        }catch(RuntimeException failure){throw new IOException("Arquivo diplomatico dos anoes invalido; preservado",failure);}
    }
    private static int bounded(Properties p,String key,int max) {int n=Integer.parseInt(p.getProperty(key));if(n<0||n>max)throw new IllegalArgumentException(key);return n;}
    private static boolean bool(Properties p,String key) {String s=p.getProperty(key);if(!"true".equals(s)&&!"false".equals(s))throw new IllegalArgumentException(key);return Boolean.parseBoolean(s);}
    public DwarfDiplomacy.Relation relation(UUID community,UUID npc) {
        if(!ports.containsKey(npc))throw new IllegalArgumentException("Registre o posto anao primeiro");
        String key=Objects.requireNonNull(community)+"/"+npc;
        if(!relations.containsKey(key) && relations.size()>=4096)throw new IllegalArgumentException("Limite de relacoes");
        return relations.computeIfAbsent(key,k->new DwarfDiplomacy.Relation());
    }
    public void register(Port port) {
        if(!DwarfIdentityPolicy.supports(port.type()))throw new IllegalArgumentException("NPC anao nao suportado");
        if(ports.containsKey(port.npc()))throw new IllegalArgumentException("Posto ja registrado; nao substituir barril diplomatico");
        if(ports.size()>=512)throw new IllegalArgumentException("Limite de postos");
        ports.put(port.npc(),port);
    }
    public void save() throws IOException {
        Properties p=new Properties();p.setProperty("schema","1");p.setProperty("ports",""+ports.size());p.setProperty("relations",""+relations.size());
        int i=0;for(var port:ports.values()) {
            String k="port."+(i++)+".";p.setProperty(k+"npc",port.npc().toString());p.setProperty(k+"type",port.type());p.setProperty(k+"dimension",port.dimension());
            p.setProperty(k+"x",""+port.x());p.setProperty(k+"y",""+port.y());p.setProperty(k+"z",""+port.z());
        }
        i=0;for(var e:relations.entrySet()) {
            String k="relation."+(i++)+".";var r=e.getValue();p.setProperty(k+"key",e.getKey());p.setProperty(k+"trust",""+r.trust);
            p.setProperty(k+"contactAt",""+r.contactAt);p.setProperty(k+"tradeAt",""+r.tradeAt);p.setProperty(k+"pact",""+r.pact);p.setProperty(k+"pending",""+r.pending);p.setProperty(k+"receipt",r.receipt);
        }
        Files.createDirectories(file.getParent());Path tmp=file.resolveSibling(file.getFileName()+".tmp");
        try(var out=new FileOutputStream(tmp.toFile())){p.store(out,"Tribes dwarf diplomacy v1");out.getFD().sync();}
        Files.move(tmp,file,StandardCopyOption.ATOMIC_MOVE,StandardCopyOption.REPLACE_EXISTING);
    }
}
