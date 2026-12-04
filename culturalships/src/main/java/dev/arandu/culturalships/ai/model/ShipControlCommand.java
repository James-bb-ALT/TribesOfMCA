package dev.arandu.culturalships.ai.model;

/**
 * Low-level control intentions emitted by NavalSteeringController and translated
 * strictly to verified Small Ships 2.0.2 control primitives by ShipControlAdapter.
 */
public record ShipControlCommand(
    float targetHeading,
    float throttle,
    float steering,
    boolean rowingState,
    byte sailState,
    boolean brake,
    boolean anchorState
) {
    public static ShipControlCommand idleAnchor(float heading) {
        return new ShipControlCommand(heading, 0.0F, 0.0F, false, (byte) 0, true, true);
    }
}
