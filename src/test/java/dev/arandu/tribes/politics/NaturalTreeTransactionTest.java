package dev.arandu.tribes.politics;

import java.util.*;
import static dev.arandu.tribes.politics.NaturalTreeSnapshot.*;
import static dev.arandu.tribes.politics.NaturalTreeTransaction.*;

public final class NaturalTreeTransactionTest {
    static void check(boolean value,String message){if(!value)throw new AssertionError(message);}
    static final class World implements Target {
        final Map<Pos,Kind> blocks=new HashMap<>();int writes;boolean reject;
        public Kind get(Pos pos){return blocks.getOrDefault(pos,Kind.AIR);}
        public boolean removeAtomically(List<Change> changes){
            if(reject)return false;
            for(var c:changes)if(get(c.position())!=c.expected())return false;
            for(var c:changes){blocks.remove(c.position());writes++;}return true;
        }
    }
    public static void main(String[] args){
        var w=new World();var root=new Pos(0,0,0);var leaf=new Pos(0,1,0);
        w.blocks.put(root,Kind.LOG);w.blocks.put(new Pos(0,-1,0),Kind.GROUND);w.blocks.put(leaf,Kind.NATURAL_LEAF);
        var tree=identify(w,root,8,12,100);check(tree.complete(),"tree identified");
        w.blocks.put(leaf,Kind.PERSISTENT_LEAF);
        check(remove(w,tree)==Status.CHANGED&&w.writes==0&&w.get(root)==Kind.LOG,"concurrent modification preserves whole tree");
        w.blocks.put(leaf,Kind.NATURAL_LEAF);w.reject=true;
        check(remove(w,tree)==Status.REJECTED&&w.writes==0,"target rejection writes nothing");
        w.reject=false;check(remove(w,tree)==Status.COMMITTED&&w.writes==2&&w.get(root)==Kind.AIR&&w.get(leaf)==Kind.AIR,"whole tree removed");
        check(remove(w,new Result(Set.of(root),Set.of(),false))==Status.INCOMPLETE&&w.writes==2,"incomplete detection writes nothing");
        System.out.println("NaturalTreeTransactionTest: complete, stale, rejected and incomplete cases OK");
    }
}
