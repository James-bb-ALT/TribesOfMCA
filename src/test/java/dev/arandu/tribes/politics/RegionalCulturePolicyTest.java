package dev.arandu.tribes.politics;
import java.util.*;
public final class RegionalCulturePolicyTest {
    public static void main(String[] args) {
        if(RegionalCulturePolicy.center(-1)!=-512||RegionalCulturePolicy.center(-1025)!=-1536||RegionalCulturePolicy.center(0)!=512)throw new AssertionError("negative regions");
        Set<String> cultures=new HashSet<>();
        for(var c:RegionalCulturePolicy.Climate.values())for(int x=-10;x<10;x++)for(int z=-10;z<10;z++) {
            String a=RegionalCulturePolicy.select(713L,x*1024,z*1024,c);
            String b=RegionalCulturePolicy.select(713L,x*1024+1023,z*1024+1023,c);
            if(!a.equals(b)||!CultureCatalog.supports(a))throw new AssertionError("incoherent region");
            cultures.add(a);
        }
        if(!cultures.equals(CultureCatalog.ids()))throw new AssertionError("unreachable cultures");
        System.out.println("RegionalCulturePolicyTest PASS: 2400 regions, six cultures, negative coordinates and stable interiors");
    }
}
