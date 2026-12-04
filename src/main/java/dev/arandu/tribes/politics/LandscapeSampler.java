package dev.arandu.tribes.politics;

import java.util.*;

/** Deterministic bounded candidate sampler; caller validates terrain and full tree volume. */
public final class LandscapeSampler {
    public record Point(int x,int z) {}
    public record Box(int minX,int minZ,int maxX,int maxZ) {
        public Box { if(maxX<minX||maxZ<minZ)throw new IllegalArgumentException("invalid box"); }
        boolean intersectsCircle(Point p,int radius){
            long dx=Math.max(Math.max((long)minX-p.x(),0L),(long)p.x()-maxX);
            long dz=Math.max(Math.max((long)minZ-p.z(),0L),(long)p.z()-maxZ);
            return dx<=radius&&dz<=radius&&dx*dx+dz*dz<=(long)radius*radius;
        }
    }
    @FunctionalInterface public interface CandidateCheck { boolean accepts(Point point,int radius); }
    private LandscapeSampler() {}
    public static List<Point> sample(long seed,Box area,int desired,int radius,int spacing,int attempts,
                                     List<Box> obstacles,CandidateCheck check) {
        if(desired<0||radius<0||spacing<0||attempts<0)throw new IllegalArgumentException();
        long width=(long)area.maxX()-area.minX()+1,depth=(long)area.maxZ()-area.minZ()+1;
        var random=new SplittableRandom(seed);var result=new ArrayList<Point>();
        for(int n=0;n<attempts&&result.size()<desired;n++) {
            var p=new Point((int)(area.minX()+random.nextLong(width)),(int)(area.minZ()+random.nextLong(depth)));
            if(obstacles.stream().anyMatch(b->b.intersectsCircle(p,radius)))continue;
            boolean nearby=false;for(var q:result){long dx=(long)p.x()-q.x(),dz=(long)p.z()-q.z();
                if(Math.abs(dx)<spacing&&Math.abs(dz)<spacing&&dx*dx+dz*dz<(long)spacing*spacing){nearby=true;break;}}
            if(!nearby&&check.accepts(p,radius))result.add(p);
        }
        return List.copyOf(result);
    }
}
