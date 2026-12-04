package dev.arandu.tribes.politics;

import java.util.*;

/** Operator-approved, physically witnessed route between TWO dedicated barrels.
 * Route progression NEVER moves items and NEVER loads chunks. Inventory exchange
 * is a separate two-phase operation, possible only after the same courier reaches
 * the foreign endpoint. The cargo stays at the two barrels until final exchange.
 */
public final class TradeCorridor {
    private TradeCorridor(){}
    public static final int MAX_DISTANCE=128, MAX_HEIGHT_CHANGE=12, SEGMENT=16, ARRIVAL_RADIUS=4;
    public record Stop(int x,int y,int z){
        public Stop {if(Math.abs((long)x)>30000000 || Math.abs((long)z)>30000000||y< -64||y>319)
            throw new IllegalArgumentException("Invalid trade route stop");}
        public double distanceSquared(int px,int py,int pz){
            double dx=(double)x-px,dy=(double)y-py,dz=(double)z-pz;
            return dx*dx+dy*dy+dz*dz;
        }
    }
    public static final class Route {
        public final WorldDynamics.Warehouse origin,destination;
        public final List<Stop> stops;
        public UUID courier;
        public int nextStop;
        public long startedAt;
        public Route(WorldDynamics.Warehouse from,WorldDynamics.Warehouse to){
            origin=Objects.requireNonNull(from);destination=Objects.requireNonNull(to);
            if(!from.dimension().equals(to.dimension()))throw new IllegalArgumentException("Cannot route across dimensions");
            double dx=(double)to.x()-from.x(),dz=(double)to.z()-from.z();
            double distance=Math.sqrt(dx*dx+dz*dz);
            if(distance<24 || distance>MAX_DISTANCE || Math.abs(to.y()-from.y())>MAX_HEIGHT_CHANGE)
                throw new IllegalArgumentException("Route outside bounded local caravan corridor");
            int count=(int)Math.ceil(distance/SEGMENT);
            List<Stop> generated=new ArrayList<>();
            generated.add(new Stop(from.x(),from.y(),from.z()));
            for(int n=1;n<=count;n++){
                double t=(double)n/count;
                generated.add(new Stop((int)Math.round(from.x()+dx*t),
                    (int)Math.round(from.y()+(to.y()-from.y())*t),(int)Math.round(from.z()+dz*t)));
            }
            stops=List.copyOf(generated);
        }
        public Stop next(){return nextStop<stops.size()?stops.get(nextStop):stops.get(stops.size()-1);}
        public boolean ready(){return courier!=null&&nextStop==stops.size();}
        public boolean advance(UUID npc,String dimension,int x,int y,int z,long tick){
            if(npc==null||tick<0||!origin.dimension().equals(dimension)||ready())return false;
            if(courier!=null && !courier.equals(npc))return false;
            if(courier==null){
                if(stops.get(0).distanceSquared(x,y,z)>12*12)return false;
                courier=npc;startedAt=tick;
                nextStop=1;
                return true;
            }
            if(tick<startedAt || stops.get(nextStop).distanceSquared(x,y,z)>ARRIVAL_RADIUS*ARRIVAL_RADIUS)return false;
            nextStop++;
            return true;
        }
        public boolean courierAtDestination(UUID npc,String dimension,int x,int y,int z){
            return ready()&&courier.equals(npc)&&destination.dimension().equals(dimension)&&
                stops.get(stops.size()-1).distanceSquared(x,y,z)<=12*12;
        }
        public void reset(){courier=null;nextStop=0;startedAt=0;}
        public void validate(){
            if(nextStop<0||nextStop>stops.size()||startedAt<0||
               (courier==null && (nextStop!=0||startedAt!=0))||
               (courier!=null && (nextStop==0||startedAt==0)) )
                throw new IllegalStateException("Corrupt trade corridor state");
        }
    }
}
