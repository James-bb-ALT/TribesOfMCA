package dev.arandu.culturalships.ai.control;

import com.talhanation.smallships.config.SmallShipsConfig;
import net.minecraft.world.entity.Entity;

import java.util.List;
import java.util.UUID;

/**
 * Consistent server-side entity markers separating authorized Cultural Naval AI crews
 * from unassigned wandering villagers/animals, plus driver registry safety.
 */
public final class NavalNpcTags {
    public static final String CAPTAIN_TAG = "cultural_naval_captain";
    public static final String CREW_TAG = "cultural_naval_crew";
    public static final String PASSENGER_TAG = "cultural_naval_passenger";
    public static final String AI_MANAGED_SHIP_KEY = "cultural_ai_managed";
    public static final String SHIP_UUID_KEY = "cultural_ship_uuid";
    public static final String HOME_SETTLEMENT_KEY = "cultural_home_settlement";
    public static final String NO_REBOARD_UNTIL_KEY = "cultural_no_reboard_until";

    private static volatile boolean driversRegistered;

    private NavalNpcTags() {
    }

    public static void ensureNativeShipDriverSupport() {
        if (driversRegistered) {
            return;
        }
        try {
            if (SmallShipsConfig.Server.driverEntities != null) {
                List<String> list = SmallShipsConfig.Server.driverEntities.get();
                if (list != null) {
                    addIfMissing(list, "minecraft:villager");
                    addIfMissing(list, "mca:male_villager");
                    addIfMissing(list, "mca:female_villager");
                    addIfMissing(list, "minecraft:pillager");
                    addIfMissing(list, "minecraft:vindicator");
                    driversRegistered = true;
                }
            }
        } catch (IllegalStateException ignored) {
            // Config spec not bound in standalone unit tests without Forge server config loading
        }
    }

    private static void addIfMissing(List<String> list, String id) {
        if (!list.contains(id)) {
            list.add(id);
        }
    }

    public static void markCaptain(Entity npc, UUID shipUuid) {
        if (npc == null) {
            return;
        }
        npc.addTag(CAPTAIN_TAG);
        npc.addTag(CREW_TAG);
        npc.removeTag(PASSENGER_TAG);
        if (shipUuid != null) {
            npc.getPersistentData().putUUID(SHIP_UUID_KEY, shipUuid);
        }
    }

    public static void markCrew(Entity npc, UUID shipUuid) {
        if (npc == null) {
            return;
        }
        npc.removeTag(CAPTAIN_TAG);
        npc.addTag(CREW_TAG);
        if (shipUuid != null) {
            npc.getPersistentData().putUUID(SHIP_UUID_KEY, shipUuid);
        }
    }

    public static void markPassenger(Entity npc, UUID shipUuid) {
        if (npc == null) {
            return;
        }
        npc.removeTag(CAPTAIN_TAG);
        npc.addTag(PASSENGER_TAG);
        if (shipUuid != null) {
            npc.getPersistentData().putUUID(SHIP_UUID_KEY, shipUuid);
        }
    }

    public static void clearNavalAssignment(Entity npc, long gameTime, long reboardCooldownTicks) {
        if (npc == null) {
            return;
        }
        npc.removeTag(CAPTAIN_TAG);
        npc.removeTag(CREW_TAG);
        npc.removeTag(PASSENGER_TAG);
        npc.getPersistentData().remove(SHIP_UUID_KEY);
        if (reboardCooldownTicks > 0) {
            npc.getPersistentData().putLong(NO_REBOARD_UNTIL_KEY, gameTime + reboardCooldownTicks);
        }
    }

    public static boolean isCaptain(Entity npc) {
        return npc != null && npc.getTags().contains(CAPTAIN_TAG);
    }

    public static boolean isAuthorizedForShip(Entity npc, UUID shipUuid) {
        if (npc == null) {
            return false;
        }
        boolean tagged = npc.getTags().contains(CAPTAIN_TAG)
            || npc.getTags().contains(CREW_TAG)
            || npc.getTags().contains(PASSENGER_TAG);
        if (!tagged) {
            return false;
        }
        if (shipUuid == null || !npc.getPersistentData().hasUUID(SHIP_UUID_KEY)) {
            return true;
        }
        return shipUuid.equals(npc.getPersistentData().getUUID(SHIP_UUID_KEY));
    }
}
