package dev.arandu.tribes.politics;

import net.minecraft.resources.ResourceLocation;

/**
 * Architectural categories with explicit structural limits for exposed foundations,
 * cut-and-fill budgets, and water/access permissions.
 */
public enum ArchitecturalCategory {
    CONVENTIONAL(2, 3, 4, 3, false),
    STILT_HOUSE(3, 6, 3, 4, false),
    TOWER_FORT(2, 3, 4, 3, false),
    MONUMENT(2, 3, 4, 3, false),
    COASTAL_DOCK(4, 8, 3, 4, true);

    private final int idealExposedFoundation;
    private final int maxExposedFoundation;
    private final int maxCut;
    private final int maxFill;
    private final boolean waterAllowed;

    ArchitecturalCategory(int idealExposedFoundation, int maxExposedFoundation,
                          int maxCut, int maxFill, boolean waterAllowed) {
        this.idealExposedFoundation = idealExposedFoundation;
        this.maxExposedFoundation = maxExposedFoundation;
        this.maxCut = maxCut;
        this.maxFill = maxFill;
        this.waterAllowed = waterAllowed;
    }

    public int idealExposedFoundation() { return idealExposedFoundation; }
    public int maxExposedFoundation() { return maxExposedFoundation; }
    public int maxCut() { return maxCut; }
    public int maxFill() { return maxFill; }
    public boolean waterAllowed() { return waterAllowed; }

    public record EntranceMetadata(int localX, int localZ, String orientation, int elevationOffset,
                                   boolean pedestrianAccess, boolean vehicleAccess, boolean serviceAccess) {}

    public static ArchitecturalCategory classify(ResourceLocation templateId) {
        if (templateId == null) return CONVENTIONAL;
        return classify(templateId.getPath());
    }

    public static ArchitecturalCategory classify(String path) {
        if (path == null) return CONVENTIONAL;
        String p = path.toLowerCase();
        if (p.contains("dock") || p.contains("shipyard") || p.contains("pier") || p.contains("harbor_quay")) {
            return COASTAL_DOCK;
        }
        if (p.contains("granary") || p.contains("palafita") || p.contains("stilt")) {
            return STILT_HOUSE;
        }
        if (p.contains("watchtower") || p.contains("signal_tower") || p.contains("coastal_fort")
            || p.contains("gate") || p.contains("tower") || p.contains("fort")) {
            return TOWER_FORT;
        }
        if (p.contains("pyramid") || p.contains("temple") || p.contains("opy_prayer") || p.contains("monument")) {
            return MONUMENT;
        }
        return CONVENTIONAL;
    }

    public static EntranceMetadata entranceFor(ResourceLocation templateId, int width, int depth) {
        String p = templateId != null ? templateId.getPath().toLowerCase() : "";
        boolean service = p.contains("warehouse") || p.contains("barn") || p.contains("stable")
            || p.contains("smithy") || p.contains("market") || p.contains("shipyard");
        boolean vehicle = service || p.contains("square") || p.contains("plaza") || p.contains("gate");
        return new EntranceMetadata(width / 2, depth - 1, "SOUTH", 0, true, vehicle, service);
    }
}
