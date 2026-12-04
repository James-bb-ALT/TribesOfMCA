package dev.arandu.tribes.politics;

import java.util.*;

public final class NewVillagerCulturePolicyTest {
    public static void main(String[] args) {
        Map<String,Double> weights = new LinkedHashMap<>();
        CultureCatalog.ids().forEach(id -> weights.put(id, 1.0));
        weights.put("foreign:culture", 1000000.0);
        Set<String> seen = new HashSet<>();
        for (long seed=0; seed<10000; seed++) {
            String result=NewVillagerCulturePolicy.select(null,null,weights,seed * 7919);
            assert CultureCatalog.supports(result);
            assert result.equals(NewVillagerCulturePolicy.select(null,null,weights,seed * 7919));
            seen.add(result);
        }
        assert seen.equals(CultureCatalog.ids());
        assert NewVillagerCulturePolicy.select("tribesofmca:maya","tribesofmca:hausa",Map.of(),0).equals("tribesofmca:maya");
        assert NewVillagerCulturePolicy.select("foreign:x","tribesofmca:hausa",Map.of(),0).equals("tribesofmca:hausa");
        assert NewVillagerCulturePolicy.select(null,null,Map.of("tribesofmca:nordic",1.0,"tribesofmca:maya",Double.NaN),0).equals("tribesofmca:nordic");
        try { NewVillagerCulturePolicy.select(null,null,Map.of("tribesofmca:nordic",-1.0),0); throw new AssertionError(); }
        catch (IllegalArgumentException expected) {}
        System.out.println("NewVillagerCulturePolicyTest PASS");
    }
}
