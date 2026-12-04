package dev.arandu.mythicequines.production;

import net.minecraft.world.entity.Entity;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/** Client-only render selectors populated by the server tracking packet. */
public final class ProductionVariantClientCache {
    private static final Map<UUID, String> VARIANTS = new ConcurrentHashMap<>();

    private ProductionVariantClientCache() {}

    static void apply(UUID entityId, String variant) {
        if (variant.isEmpty()) VARIANTS.remove(entityId);
        else VARIANTS.put(entityId, variant);
    }

    public static boolean isPegasus(Entity entity) { return "pegasus".equals(VARIANTS.get(entity.getUUID())); }
    public static boolean isUnicorn(Entity entity) { return "unicorn".equals(VARIANTS.get(entity.getUUID())); }
}
