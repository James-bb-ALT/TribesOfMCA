package dev.arandu.tribes.politics;

import java.nio.file.*;
import java.util.*;

public final class DwarfRelationsStoreTest {
    public static void main(String[] args) throws Exception {
        Path dir=Files.createTempDirectory("tribes-dwarf-store-");Path file=dir.resolve("dwarves.properties");
        UUID npc=UUID.randomUUID(),tribe=UUID.randomUUID();
        var db=new DwarfRelationsStore(file);
        db.register(new DwarfRelationsStore.Port(npc,"dwarfs_tyranny:dwarf_villager","minecraft:overworld",4,-59,2));
        var r=db.relation(tribe,npc);DwarfDiplomacy.greet(r,0);DwarfDiplomacy.greet(r,1200);DwarfDiplomacy.sign(r,true);
        DwarfDiplomacy.reserve(r,1200,true);db.save();
        db=new DwarfRelationsStore(file);r=db.relation(tribe,npc);
        assert r.pending && r.pact && r.trust==20 && db.ports.get(npc).x()==4;
        try{DwarfDiplomacy.reserve(r,12000,true);throw new AssertionError();}catch(IllegalArgumentException expected){}
        DwarfDiplomacy.confirm(r,1200,"minecraft:wheat / minecraft:cobblestone / 8");db.save();
        r=new DwarfRelationsStore(file).relation(tribe,npc);assert !r.pending && r.tradeAt==13200;
        byte[] broken="schema=999\nports=0\nrelations=0\n".getBytes(java.nio.charset.StandardCharsets.UTF_8);
        Files.write(file,broken);
        try{new DwarfRelationsStore(file);throw new AssertionError();}catch(java.io.IOException expected){}
        assert Arrays.equals(broken,Files.readAllBytes(file));
        assert !DwarfIdentityPolicy.supports("dwarfs_tyranny:skeleton_dwarf_king");
        assert !DwarfIdentityPolicy.supports("dwarfs_tyranny:dwarf_rock");
        assert !DwarfIdentityPolicy.supports("simpledwarves:dwarf_miner");
        assert !DwarfIdentityPolicy.supports("other:dwarf_miner");
        Files.delete(file);Files.delete(dir);
        System.out.println("DwarfRelationsStoreTest PASS: restart, PENDING, receipt, corruption and NPC whitelist");
    }
}
