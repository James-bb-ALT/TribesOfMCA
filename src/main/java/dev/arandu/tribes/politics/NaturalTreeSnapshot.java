package dev.arandu.tribes.politics;

import java.util.*;

/** Bounded snapshot-based classification; never mutates or loads world chunks. */
public final class NaturalTreeSnapshot {
    public record Pos(int x,int y,int z) {
        Pos offset(int dx,int dy,int dz) { return new Pos(x+dx,y+dy,z+dz); }
    }
    public enum Kind { AIR, LOG, NATURAL_LEAF, PERSISTENT_LEAF, GROUND, PROTECTED, OTHER, UNAVAILABLE }
    @FunctionalInterface public interface View { Kind get(Pos pos); }
    public record Result(Set<Pos> logs, Set<Pos> leaves, boolean complete) {}
    private NaturalTreeSnapshot() {}

    /**
     * Flood logs through face/edge connections, then trace leaves up to six faces away.
     * A missing snapshot boundary, limit breach, or adjacent competing trunk makes
     * the result incomplete, so a caller must preserve it rather than partially erase it.
     */
    public static Result identify(View view, Pos root, int horizontalLimit, int verticalLimit, int blockLimit) {
        if(horizontalLimit<1||verticalLimit<1||blockLimit<1||view.get(root)!=Kind.LOG)
            return new Result(Set.of(),Set.of(),false);
        Set<Pos> logs=new HashSet<>(), leaves=new HashSet<>();
        var queue=new ArrayDeque<Pos>();logs.add(root);queue.add(root);
        while(!queue.isEmpty()) {
            Pos p=queue.removeFirst();
            for(int dx=-1;dx<=1;dx++)for(int dy=-1;dy<=1;dy++)for(int dz=-1;dz<=1;dz++) {
                if(dx==0&&dy==0&&dz==0)continue;
                Pos q=p.offset(dx,dy,dz);Kind kind=view.get(q);
                if(kind==Kind.UNAVAILABLE||kind==Kind.PROTECTED)return new Result(Set.copyOf(logs),Set.of(),false);
                if(kind!=Kind.LOG||logs.contains(q))continue;
                if(Math.abs(q.x-root.x)>horizontalLimit||Math.abs(q.z-root.z)>horizontalLimit
                    ||Math.abs(q.y-root.y)>verticalLimit||logs.size()>=blockLimit)
                    return new Result(Set.copyOf(logs),Set.of(),false);
                logs.add(q);queue.add(q);
            }
        }
        // A single trunk may be 2x2 (including a diagonal pair of roots).
        // Separate ground contacts indicate touching trees or a wooden structure;
        // neither may be removed as one tree without additional provenance.
        var bases = new HashSet<Pos>();
        for (Pos log : logs) {
            Kind below = view.get(log.offset(0,-1,0));
            if (below == Kind.UNAVAILABLE) return new Result(Set.copyOf(logs),Set.of(),false);
            if (below == Kind.GROUND) bases.add(log);
        }
        if (bases.isEmpty()) return new Result(Set.copyOf(logs),Set.of(),false);
        int minX=bases.stream().mapToInt(Pos::x).min().orElseThrow(),maxX=bases.stream().mapToInt(Pos::x).max().orElseThrow();
        int minZ=bases.stream().mapToInt(Pos::z).min().orElseThrow(),maxZ=bases.stream().mapToInt(Pos::z).max().orElseThrow();
        int minY=bases.stream().mapToInt(Pos::y).min().orElseThrow(),maxY=bases.stream().mapToInt(Pos::y).max().orElseThrow();
        if(maxX-minX>1||maxZ-minZ>1||maxY-minY>1)
            return new Result(Set.copyOf(logs),Set.of(),false);
        // Natural leaves at graph distance up to six from the connected log set.
        // Ambiguity against another trunk is fail-closed; persistent player leaves survive.
        Map<Pos,Integer> distance=new HashMap<>();
        for(Pos p:logs){queue.add(p);distance.put(p,0);}
        int[][] faces={{1,0,0},{-1,0,0},{0,1,0},{0,-1,0},{0,0,1},{0,0,-1}};
        while(!queue.isEmpty()) {
            Pos p=queue.removeFirst();int depth=distance.get(p);
            for(int[] d:faces) {
                Pos q=p.offset(d[0],d[1],d[2]);Kind kind=view.get(q);
                if(kind==Kind.UNAVAILABLE||kind==Kind.PROTECTED)return new Result(Set.copyOf(logs),Set.copyOf(leaves),false);
                if(kind==Kind.LOG&&!logs.contains(q))return new Result(Set.copyOf(logs),Set.copyOf(leaves),false);
                if(kind!=Kind.NATURAL_LEAF||distance.containsKey(q))continue;
                // Never silently leave the tail of an unusually large crown.
                if(depth>=6)return new Result(Set.copyOf(logs),Set.copyOf(leaves),false);
                if(Math.abs(q.x-root.x)>horizontalLimit||Math.abs(q.z-root.z)>horizontalLimit
                    ||Math.abs(q.y-root.y)>verticalLimit||logs.size()+leaves.size()>=blockLimit)
                    return new Result(Set.copyOf(logs),Set.copyOf(leaves),false);
                leaves.add(q);distance.put(q,depth+1);queue.add(q);
            }
        }
        // A bare post or exposed architectural beam is not proven to be a tree.
        return new Result(Set.copyOf(logs),Set.copyOf(leaves),!leaves.isEmpty());
    }
}
