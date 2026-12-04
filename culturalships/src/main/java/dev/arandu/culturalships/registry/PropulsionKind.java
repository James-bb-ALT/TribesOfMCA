package dev.arandu.culturalships.registry;

/**
 * Propulsion system implemented atop Small Ships' movement abilities.
 */
public enum PropulsionKind {
    /**
     * Pure oar/paddle propulsion implementing Paddleable without Sailable.
     */
    OAR,
    /**
     * Pure sail propulsion implementing Sailable.
     */
    SAIL,
    /**
     * Combined sail and oar propulsion implementing both Sailable and Paddleable.
     */
    OAR_AND_SAIL;

    public boolean hasOars() {
        return this == OAR || this == OAR_AND_SAIL;
    }

    public boolean hasSails() {
        return this == SAIL || this == OAR_AND_SAIL;
    }
}
