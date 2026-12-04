package dev.arandu.culturalships.registry;

import com.talhanation.smallships.world.entity.ship.Ship;
import com.talhanation.smallships.world.entity.ship.abilities.Cannonable;
import com.talhanation.smallships.world.entity.ship.hitbox.ShipPartEntity;
import com.talhanation.smallships.world.entity.ship.seat.ShipSeat;
import net.minecraft.resources.ResourceLocation;

import java.util.List;

/**
 * Immutable technical specification and future integration metadata for each vessel in the fleet.
 */
public record CulturalShipDefinition(
    String id,
    Civilization civilization,
    String displayName,
    String role,
    OriginType origin,
    ResourceLocation targetEntityId,
    HullProfileType hullProfile,
    PropulsionKind propulsion,
    float entityWidth,
    float entityHeight,
    double targetLengthBlocks,
    double targetWidthBlocks,
    int containerSize,
    float maxHealth,
    float maxSpeedKmh,
    float maxReverseSpeed,
    float maxTurnSpeed,
    float acceleration,
    float turnAcceleration,
    float oarFactor,
    float renderPoseHeight,
    float headWind,
    float sideWind,
    float tailWind,
    Ship.BiomeModifierType biomeModifierType,
    boolean bannerable,
    byte maxCannonsPerSide,
    double cannonAimY,
    float cannonHeightOffset,
    int dockyardBuildTime,
    List<RecipeIngredientSpec> dockyardIngredients,
    List<ShipPartEntity.Definition> parts,
    List<ShipSeat> seats,
    List<Cannonable.CannonPosition> cannonPositions,
    VillageAllocation villageAllocation
) {
    public boolean isCustom() {
        return this.origin == OriginType.CUSTOM;
    }

    public int seatCount() {
        return this.seats.size();
    }

    public String configPrefix() {
        StringBuilder sb = new StringBuilder("shipAttribute");
        for (String token : this.id.split("_")) {
            if (!token.isEmpty()) {
                sb.append(Character.toUpperCase(token.charAt(0))).append(token.substring(1));
            }
        }
        return sb.toString();
    }

    public record RecipeIngredientSpec(String id, boolean isTag, int amount) {
        public static RecipeIngredientSpec ofTag(String tagId, int amount) {
            return new RecipeIngredientSpec(tagId, true, amount);
        }

        public static RecipeIngredientSpec ofItem(String itemId, int amount) {
            return new RecipeIngredientSpec(itemId, false, amount);
        }
    }

    /**
     * Advisory spawn bounds per settlement zone for future village/trade integration.
     */
    public record VillageAllocation(int minInland, int maxInland, int minRiver, int maxRiver, int minCoastal, int maxCoastal) {
    }
}
