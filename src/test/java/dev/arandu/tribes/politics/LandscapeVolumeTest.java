package dev.arandu.tribes.politics;
import java.util.*;
import static dev.arandu.tribes.politics.LandscapeVolume.*;
public final class LandscapeVolumeTest {
 static void check(boolean value,String reason){if(!value)throw new AssertionError(reason);}
 public static void main(String[] args){
  var building=new Box(0,0,0,4,5,4);var path=new Box(5,0,0,7,2,2);
  check(clear(List.of(new Point(6,4,1)),List.of(building),List.of(path)),"high canopy above path");
  check(!clear(List.of(new Point(6,2,1)),List.of(building),List.of(path)),"low branch blocks path");
  check(!clear(List.of(new Point(4,5,4)),List.of(building),List.of(path)),"branch intersects roof");
  check(!clear(List.of(),List.of(),List.of()),"empty tree rejected");
  System.out.println("LandscapeVolumeTest: roof, headroom and empty tree checks OK");
 }
}

