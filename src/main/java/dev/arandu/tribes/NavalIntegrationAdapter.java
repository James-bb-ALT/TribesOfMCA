package dev.arandu.tribes;

import java.util.List;
import java.util.Optional;
import net.minecraftforge.fml.ModList;

/** Optional runtime adapter for external naval mods with zero mandatory dependency. */
final class NavalIntegrationAdapter {
    enum VesselClass {
        SLOOP("ocean_sloop", 9, 21, 3),
        BRIGANTINE("ocean_brigantine", 11, 33, 4),
        GALLEON("ocean_galleon", 13, 43, 5);

        final String templateName;
        final int width;
        final int length;
        final int minDepth;

        VesselClass(String templateName, int width, int length, int minDepth) {
            this.templateName = templateName;
            this.width = width;
            this.length = length;
            this.minDepth = minDepth;
        }
    }

    private static final List<String> SUPPORTED_MODS = List.of("smallships", "alekiships", "shippyships", "eureka", "valkyrienskies");

    private NavalIntegrationAdapter() {}

    static Optional<String> detectedNavalMod() {
        for (String id : SUPPORTED_MODS) {
            if (ModList.get().isLoaded(id)) return Optional.of(id);
        }
        return Optional.empty();
    }

    static boolean usesStaticFallback() {
        return detectedNavalMod().isEmpty();
    }

    static String fallbackTemplate(VesselClass vesselClass) {
        return "modular/pirates/rev22_" + vesselClass.templateName;
    }
}
