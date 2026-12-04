package dev.arandu.tribes.politics;

import java.util.*;
import static dev.arandu.tribes.politics.NaturalTreeSnapshot.*;

public final class NaturalTreeSnapshotTest {
    static void check(boolean condition,String message){if(!condition)throw new AssertionError(message);}
    public static void main(String[] args){
        Map<Pos,Kind> blocks=new HashMap<>();Pos root=new Pos(0,0,0);
        blocks.put(root,Kind.LOG);blocks.put(new Pos(0,1,0),Kind.LOG);blocks.put(new Pos(1,2,0),Kind.LOG);
        blocks.put(new Pos(0,-1,0),Kind.GROUND);
        blocks.put(new Pos(1,3,0),Kind.NATURAL_LEAF);blocks.put(new Pos(2,3,0),Kind.NATURAL_LEAF);
        blocks.put(new Pos(1,3,1),Kind.PERSISTENT_LEAF);
        View view=p->blocks.getOrDefault(p,Kind.AIR);
        var tree=identify(view,root,12,20,100);
        check(tree.complete()&&tree.logs().size()==3&&tree.leaves().size()==2,"connected trunk and crown");
        check(!tree.leaves().contains(new Pos(1,3,1)),"preserve persistent leaves");
        blocks.put(new Pos(3,3,0),Kind.LOG);
        check(!identify(view,root,12,20,100).complete(),"touching second tree must be ambiguous");
        blocks.remove(new Pos(3,3,0));
        check(!identify(view,root,12,20,3).complete(),"size limit fails closed");
        View missing=p->p.equals(new Pos(-1,0,0))?Kind.UNAVAILABLE:view.get(p);
        check(!identify(missing,root,12,20,100).complete(),"unloaded boundary fails closed");
        View protectedWood=p->p.equals(new Pos(-1,0,0))?Kind.PROTECTED:view.get(p);
        check(!identify(protectedWood,root,12,20,100).complete(),"building boundary fails closed");
        blocks.put(new Pos(1,0,0),Kind.LOG);blocks.put(new Pos(2,0,0),Kind.LOG);
        blocks.put(new Pos(2,-1,0),Kind.GROUND);
        check(!identify(view,root,12,20,100).complete(),"connected separate roots fail closed");
        blocks.remove(new Pos(2,0,0));blocks.remove(new Pos(2,-1,0));
        blocks.put(new Pos(1,-1,0),Kind.GROUND);
        check(identify(view,root,12,20,100).complete(),"adjacent roots permit a wide trunk");
        Map<Pos,Kind> longCrown=new HashMap<>();longCrown.put(root,Kind.LOG);
        longCrown.put(new Pos(0,-1,0),Kind.GROUND);
        for(int x=1;x<=7;x++)longCrown.put(new Pos(x,0,0),Kind.NATURAL_LEAF);
        check(!identify(p->longCrown.getOrDefault(p,Kind.AIR),root,12,20,100).complete(),"long crowns never truncated");
        check(!identify(p->p.equals(root)?Kind.LOG:p.equals(new Pos(0,-1,0))?Kind.GROUND:Kind.AIR,root,12,20,100).complete(),"bare wooden posts are not proven trees");
        System.out.println("NaturalTreeSnapshotTest: branching logs, crown, persistent leaves, neighbors and bounds OK");
    }
}
