package dev.arandu.tribes.landtravel.transport;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Culturally coherent overland transport preferences and graceful degradation chains.
 */
public final class CulturalTransportPolicy {
    public record TransportPlan(
        String selectedProviderId,
        TransportProvider.TransportClass transportClass,
        double effectiveSpeedFactor,
        int cargoSlotCapacity,
        boolean usesDraftCart
    ) {}

    private CulturalTransportPolicy() {}

    public static List<TransportProvider> orderedCandidates(String cultureId, boolean heavyCargoRequested) {
        String c = cultureId == null ? "guarani" : cultureId.toLowerCase(Locale.ROOT);
        List<TransportProvider> out = new ArrayList<>();

        switch (c) {
            case "guarani", "haudenosaunee" -> {
                // Forest / riverine cultures prioritize light pack trails and agile mounts
                if (!heavyCargoRequested) {
                    out.add(new VanillaHorseProvider(true));
                    out.add(new PedestrianProvider());
                } else {
                    if (TransportCapabilityRegistry.isAstikorCartsActive()) out.add(new AstikorCartProvider(false));
                    out.add(new VanillaHorseProvider(true));
                    out.add(new PedestrianProvider());
                }
            }
            case "maya" -> {
                // Organized highland & jungle sacbe traders use porters + light carts on paved roads
                if (heavyCargoRequested && TransportCapabilityRegistry.isAstikorCartsActive()) {
                    out.add(new AstikorCartProvider(true));
                }
                out.add(new VanillaHorseProvider(true));
                out.add(new PedestrianProvider());
            }
            case "hausa" -> {
                // Sahelian savanna caravans combine swift cavalry mounts, pack animals & wagons
                if (heavyCargoRequested && TransportCapabilityRegistry.isIcyHorsesActive()) {
                    out.add(new IcyCartProvider());
                    out.add(new IcyHorseProvider(true));
                }
                if (heavyCargoRequested && TransportCapabilityRegistry.isAstikorCartsActive()) {
                    out.add(new AstikorCartProvider(true));
                }
                if (TransportCapabilityRegistry.isIcyHorsesActive()) out.add(new IcyHorseProvider(false));
                out.add(new VanillaHorseProvider(!heavyCargoRequested));
                out.add(new PedestrianProvider());
            }
            case "nordic" -> {
                // Heavy overland cargo wagons & sturdy draft horses between inland holds & fjords
                if (heavyCargoRequested && TransportCapabilityRegistry.isAstikorCartsActive()) {
                    out.add(new AstikorCartProvider(true));
                }
                if (heavyCargoRequested && TransportCapabilityRegistry.isIcyHorsesActive()) {
                    out.add(new IcyCartProvider());
                    out.add(new IcyHorseProvider(true));
                }
                out.add(new VanillaHorseProvider(true));
                out.add(new PedestrianProvider());
            }
            default -> {
                // Pirates / frontier scouts favor fast riding mounts + stolen light carts when heavy
                if (heavyCargoRequested && TransportCapabilityRegistry.isAstikorCartsActive()) {
                    out.add(new AstikorCartProvider(false));
                }
                if (TransportCapabilityRegistry.isIcyHorsesActive()) out.add(new IcyHorseProvider(false));
                out.add(new VanillaHorseProvider(false));
                out.add(new PedestrianProvider());
            }
        }
        return out;
    }

    public static TransportPlan resolveBestPlan(String cultureId, boolean heavyCargoRequested, boolean roadIsCartPassable) {
        for (TransportProvider p : orderedCandidates(cultureId, heavyCargoRequested)) {
            if (!p.isAvailable()) continue;
            var tc = p.transportClass();
            if (!roadIsCartPassable && (tc == TransportProvider.TransportClass.HEAVY_WAGON || tc == TransportProvider.TransportClass.LIGHT_CART)) {
                continue;
            }
            return new TransportPlan(
                p.providerId(),
                tc,
                tc.speedFactor,
                tc.cargoSlotCapacity,
                tc == TransportProvider.TransportClass.HEAVY_WAGON || tc == TransportProvider.TransportClass.LIGHT_CART
            );
        }
        return new TransportPlan("pedestrian_porter", TransportProvider.TransportClass.PEDESTRIAN, 1.0, 27, false);
    }
}
