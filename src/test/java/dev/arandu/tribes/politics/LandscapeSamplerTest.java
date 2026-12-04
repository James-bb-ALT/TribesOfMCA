package dev.arandu.tribes.politics;
import java.util.*;
import static dev.arandu.tribes.politics.LandscapeSampler.*;
public final class LandscapeSamplerTest {
 static void check(boolean value,String message){if(!value)throw new AssertionError(message);}
 public static void main(String[] args){
  var area=new Box(-30,-30,30,30);var building=new Box(-4,-4,4,4);
  var a=sample(1,area,20,3,6,1000,List.of(building),(p,r)->p.x()!=0);
  check(a.equals(sample(1,area,20,3,6,1000,List.of(building),(p,r)->p.x()!=0)),"determinism");
  check(!a.equals(sample(2,area,20,3,6,1000,List.of(building),(p,r)->p.x()!=0)),"seed variation");
  check(a.size()==20,"bounded sample finds candidates");
  for(int i=0;i<a.size();i++){
   check(!building.intersectsCircle(a.get(i),3)&&a.get(i).x()!=0,"building volume and terrain predicate");
   for(int j=0;j<i;j++){long dx=a.get(i).x()-a.get(j).x(),dz=a.get(i).z()-a.get(j).z();check(dx*dx+dz*dz>=36,"spacing");}
  }
  check(sample(1,area,3,3,6,20,List.of(area),(p,r)->true).isEmpty(),"occupied site skipped");
  check(sample(1,area,3,3,6,0,List.of(),(p,r)->true).isEmpty(),"attempts bounded");
  System.out.println("LandscapeSamplerTest: deterministic seed, volume clearance, spacing and bounded attempts OK");
 }
}
