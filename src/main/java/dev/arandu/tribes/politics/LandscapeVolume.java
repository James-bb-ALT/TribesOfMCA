package dev.arandu.tribes.politics;

import java.util.List;

/** Checks complete planned tree blocks against buildings and traversable paths. */
public final class LandscapeVolume {
    public record Point(int x,int y,int z) {}
    public record Box(int minX,int minY,int minZ,int maxX,int maxY,int maxZ) {
        public Box { if(minX>maxX||minY>maxY||minZ>maxZ)throw new IllegalArgumentException("invalid volume"); }
        public boolean contains(Point p){return p.x()>=minX&&p.x()<=maxX&&p.y()>=minY&&p.y()<=maxY&&p.z()>=minZ&&p.z()<=maxZ;}
    }
    private LandscapeVolume() {}
    /** Paths contain the entire required walking clearance, so high canopies may cross them. */
    public static boolean clear(List<Point> completeTree,List<Box> buildingVolumes,List<Box> pathClearance) {
        if(completeTree.isEmpty())return false;
        for(Point block:completeTree){
            for(Box building:buildingVolumes)if(building.contains(block))return false;
            for(Box path:pathClearance)if(path.contains(block))return false;
        }
        return true;
    }
}
