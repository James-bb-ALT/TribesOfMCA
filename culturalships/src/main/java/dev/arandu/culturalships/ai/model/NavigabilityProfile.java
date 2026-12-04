package dev.arandu.culturalships.ai.model;

import dev.arandu.culturalships.registry.CulturalShipDefinition;
import dev.arandu.culturalships.registry.PropulsionKind;

/**
 * Physical navigation envelope and hydrodynamic parameters for a vessel,
 * derived directly from CulturalShipCatalog or native Small Ships vessel metrics.
 */
public record NavigabilityProfile(
    double hullLength,
    double hullWidth,
    double hullHeight,
    double draft,
    int minimumWaterDepth,
    double turningRadius,
    double acceleration,
    double maximumSpeed,
    double stoppingDistance,
    double mastClearance,
    PropulsionKind propulsionType,
    NavigationClass navigationClass
) {
    public static NavigabilityProfile fromDefinition(CulturalShipDefinition def) {
        if (!def.isCustom()) {
            String id = def.id();
            if (id.contains("galleon")) {
                return new NavigabilityProfile(16.5, 5.2, 13.0, 2.2, 3, 18.0, 0.007, 28.0, 20.0, 15.0, PropulsionKind.SAIL, NavigationClass.OPEN_OCEAN);
            }
            if (id.contains("brigg")) {
                return new NavigabilityProfile(12.0, 4.0, 10.5, 1.8, 3, 13.5, 0.009, 32.0, 15.0, 12.5, PropulsionKind.SAIL, NavigationClass.OPEN_OCEAN);
            }
            return new NavigabilityProfile(14.5, 4.2, 8.0, 1.5, 2, 14.0, 0.011, 35.0, 13.0, 9.0, PropulsionKind.OAR_AND_SAIL, NavigationClass.COASTAL);
        }

        double maxMast = 0.0;
        double minPartY = 0.0;
        for (var part : def.parts()) {
            if (part.mast()) {
                maxMast = Math.max(maxMast, part.height());
            } else {
                minPartY = Math.min(minPartY, part.y());
            }
        }
        double draft = Math.max(0.45, -minPartY + 0.45);
        double mastClearance = def.propulsion().hasSails() ? Math.max(5.5, maxMast + 1.5) : Math.max(1.8, def.targetWidthBlocks() > 2.4 ? 3.2 : 2.0);
        double length = Math.max(3.0, def.targetLengthBlocks());
        double width = Math.max(1.0, def.targetWidthBlocks());

        NavigationClass navClass;
        int minDepth;
        if (!def.propulsion().hasSails() && length <= 5.5 && width <= 1.7) {
            navClass = NavigationClass.SHALLOW_RIVER;
            minDepth = 1;
        } else if (!def.propulsion().hasSails() && length <= 10.5) {
            navClass = NavigationClass.RIVER;
            minDepth = length >= 8.5 ? 2 : 1;
        } else if (def.propulsion().hasSails() && length <= 8.5 && width <= 3.7) {
            navClass = NavigationClass.COASTAL;
            minDepth = 2;
        } else if (length <= 12.0 && width <= 2.6) {
            navClass = NavigationClass.COASTAL;
            minDepth = 2;
        } else {
            navClass = NavigationClass.OPEN_OCEAN;
            minDepth = 3;
        }

        double turnSpeed = Math.max(2.0, def.maxTurnSpeed());
        double speedBlocksPerSec = def.maxSpeedKmh() / 3.6;
        double turningRadius = Math.max(2.5, (speedBlocksPerSec * 1.45) / Math.toRadians(turnSpeed));
        double stoppingDistance = Math.max(2.0, length * 0.85 + speedBlocksPerSec * 0.65);

        return new NavigabilityProfile(
            length,
            width,
            Math.max(1.5, mastClearance),
            draft,
            minDepth,
            turningRadius,
            def.acceleration(),
            def.maxSpeedKmh(),
            stoppingDistance,
            mastClearance,
            def.propulsion(),
            navClass
        );
    }

    public static NavigabilityProfile forNativeEntityId(String entityTypeId, double bbWidth) {
        if (entityTypeId != null) {
            if (entityTypeId.contains("galleon")) {
                return new NavigabilityProfile(16.5, 5.2, 13.0, 2.2, 3, 18.0, 0.007, 28.0, 20.0, 15.0, PropulsionKind.SAIL, NavigationClass.OPEN_OCEAN);
            }
            if (entityTypeId.contains("brigg")) {
                return new NavigabilityProfile(12.0, 4.0, 10.5, 1.8, 3, 13.5, 0.009, 32.0, 15.0, 12.5, PropulsionKind.SAIL, NavigationClass.OPEN_OCEAN);
            }
            if (entityTypeId.contains("cog") || entityTypeId.contains("caravel") || entityTypeId.contains("dhow")) {
                return new NavigabilityProfile(10.0, 3.4, 9.0, 1.6, 2, 11.0, 0.009, 30.0, 12.0, 11.0, PropulsionKind.SAIL, NavigationClass.COASTAL);
            }
            if (entityTypeId.contains("galley") || entityTypeId.contains("drakkar")) {
                return new NavigabilityProfile(14.0, 4.0, 8.0, 1.4, 2, 12.5, 0.011, 34.0, 12.5, 9.0, PropulsionKind.OAR_AND_SAIL, NavigationClass.COASTAL);
            }
        }
        double w = Math.max(1.4, bbWidth);
        return new NavigabilityProfile(w * 2.8, w, 4.0, 1.0, 2, 7.0, 0.012, 24.0, 6.0, 5.0, PropulsionKind.OAR, NavigationClass.RIVER);
    }
}
