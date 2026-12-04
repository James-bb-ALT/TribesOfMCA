package dev.arandu.tribes.politics;

import java.util.Map;
import java.util.Random;

/** Culture selection for NEW MCA villagers only. Existing residents are never migrated. */
public final class NewVillagerCulturePolicy {
    private NewVillagerCulturePolicy() {}

    public static String select(String inherited, String village, Map<String, Double> weights, long seed) {
        if (CultureCatalog.supports(inherited)) return inherited;
        if (CultureCatalog.supports(village)) return village;
        double total = 0;
        for (String id : CultureCatalog.ids()) total += weight(weights.get(id));
        if (!(total > 0) || !Double.isFinite(total))
            throw new IllegalArgumentException("Nenhuma cultura Tribes com peso valido");
        double roll = new Random(seed).nextDouble() * total;
        String last = null;
        for (String id : CultureCatalog.ids()) {
            double value = weight(weights.get(id));
            if (value <= 0) continue;
            last = id;
            roll -= value;
            if (roll < 0) return id;
        }
        return last;
    }

    private static double weight(Double value) {
        return value != null && Double.isFinite(value) && value > 0 ? value : 0;
    }
}
