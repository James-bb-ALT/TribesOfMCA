package dev.arandu.culturalships.entity;

import com.talhanation.smallships.config.SmallShipsConfig;
import com.talhanation.smallships.world.entity.ship.ContainerShip;
import com.talhanation.smallships.world.entity.ship.Ship;
import com.talhanation.smallships.world.entity.ship.ShipUpgrade;
import com.talhanation.smallships.world.entity.ship.abilities.Ability;
import com.talhanation.smallships.world.entity.ship.abilities.Leashable;
import com.talhanation.smallships.world.entity.ship.abilities.Seatable;
import com.talhanation.smallships.world.entity.ship.hitbox.ShipPartEntity;
import com.talhanation.smallships.world.entity.ship.seat.SeatType;
import com.talhanation.smallships.world.entity.ship.seat.ShipSeat;
import dev.arandu.culturalships.config.CulturalShipConfig;
import dev.arandu.culturalships.registry.CulturalShipCatalog;
import dev.arandu.culturalships.registry.CulturalShipDefinition;
import dev.arandu.culturalships.registry.PropulsionKind;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.vehicle.Boat;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Map;

/**
 * Configurable Small Ships ContainerShip base shared by all Cultural Ships vessels.
 */
public abstract class CulturalShipEntity extends ContainerShip implements Seatable, Leashable, Ability {
    private int iceBreakCooldown;
    private static final Map<ShipUpgrade, Integer> OAR_ONLY_UPGRADES = Map.of(
        ShipUpgrade.IRON_SCANTLINGS, 4,
        ShipUpgrade.COTTON_SAILS, 0,
        ShipUpgrade.COPPER_PLATING, 4
    );

    private static final Map<ShipUpgrade, Integer> HYBRID_OR_SAIL_UPGRADES = Map.of(
        ShipUpgrade.IRON_SCANTLINGS, 8,
        ShipUpgrade.COTTON_SAILS, 4,
        ShipUpgrade.COPPER_PLATING, 6
    );

    private CulturalShipDefinition definition;

    protected CulturalShipEntity(EntityType<? extends Boat> entityType, Level level, String shipId) {
        super(entityType, level, resolveInitialContainerSize(shipId));
        this.definition = CulturalShipCatalog.requireCustom(shipId);
    }

    private static int resolveInitialContainerSize(String shipId) {
        return CulturalShipConfig.getContainerSize(shipId);
    }

    public CulturalShipDefinition getDefinition() {
        if (this.definition == null) {
            // Entity.<init> calls defineSynchedData() before subclass field assignment completes.
            this.definition = CulturalShipCatalog.requireCustom(CulturalShipEntities.idFor(this.getClass()));
        }
        return this.definition;
    }

    public String getShipId() {
        return this.getDefinition().id();
    }

    @Override
    public boolean canDrive(Entity entity) {
        if (this.isInDockyardWork() || this.isSinking() || this.isSunken()) {
            return false;
        }
        if (entity != null && entity.getTags().contains("cultural_naval_captain")) {
            return true;
        }
        return super.canDrive(entity);
    }

    @Override
    public boolean canAddPassenger(Entity entity) {
        if (!super.canAddPassenger(entity)) {
            return false;
        }
        if (!(entity instanceof Player) && !this.level().isClientSide()) {
            long blockedUntil = entity.getPersistentData().getLong("cultural_no_reboard_until");
            if (blockedUntil > this.level().getGameTime()) {
                return false;
            }
            if (this.getPersistentData().getBoolean("cultural_ai_managed")) {
                boolean authorizedCrew = entity.getTags().contains("cultural_naval_captain")
                    || entity.getTags().contains("cultural_naval_crew")
                    || entity.getTags().contains("cultural_naval_passenger");
                if (!authorizedCrew) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override
    public Map<ShipUpgrade, Integer> getUpgradeCosts() {
        return this.getDefinition().propulsion().hasSails() ? HYBRID_OR_SAIL_UPGRADES : OAR_ONLY_UPGRADES;
    }

    @Override
    public SmallShipsConfig.ShipAttributes getConfiguredAttributes() {
        return CulturalShipConfig.getShipAttributes(this.getDefinition().id());
    }

    @Override
    public Ship.BiomeModifierType getBiomeModifierType() {
        return CulturalShipConfig.getBiomeModifier(this.getDefinition().id());
    }

    @Override
    public List<ShipPartEntity.Definition> getParts() {
        return this.getDefinition().parts();
    }

    @Override
    public List<ShipSeat> getSeats() {
        return this.getDefinition().seats();
    }

    /**
     * Returns true when the given occupant sits on a canoe bench/thwart or rowing seat
     * (all oar and oar-and-sail hulls) rather than standing upright on an ocean vessel deck.
     */
    public boolean shouldOccupantSit(@Nullable Entity passenger) {
        if (passenger == null) {
            return false;
        }
        return this.getDefinition().propulsion() != PropulsionKind.SAIL;
    }

    @Override
    public float getRenderPoseHeight() {
        return this.getDefinition().renderPoseHeight();
    }

    @Override
    public float getHeadWindMultiplier() {
        return this.getDefinition().headWind();
    }

    @Override
    public float getSideWindMultiplier() {
        return this.getDefinition().sideWind();
    }

    @Override
    public float getTailWindMultiplier() {
        return this.getDefinition().tailWind();
    }

    @Override
    public float getOarFactor() {
        return this.getDefinition().oarFactor();
    }

    @Override
    public float getCannonHeightOffset() {
        return this.getDefinition().cannonHeightOffset();
    }

    /** Heavy Nordic longships and cargo vessels clear thin ice directly ahead while moving. */
    @Override
    public void tick() {
        super.tick();
        if (this.iceBreakCooldown > 0) this.iceBreakCooldown--;
        String id = this.getDefinition().id();
        if (this.level().isClientSide || this.iceBreakCooldown > 0
            || !(id.equals("nordic_knarr") || id.equals("nordic_snekkja")
                || id.equals("nordic_longship") || id.equals("nordic_drakkar"))
            || this.getDeltaMovement().horizontalDistanceSqr() < 0.012) return;
        Vec3 forward = this.calculateViewVector(0.0F, this.getYRot());
        double bowDistance = Math.max(1.5, this.getDefinition().targetLengthBlocks() * 0.38);
        double halfBeam = Math.max(0.75, this.getDefinition().targetWidthBlocks() * 0.32);
        boolean brokeIce = false;
        for (int side = -1; side <= 1; side++) {
            double offset = side * halfBeam;
            net.minecraft.core.BlockPos bow = net.minecraft.core.BlockPos.containing(
                this.getX() + forward.x * bowDistance + forward.z * offset,
                this.getY() - 0.15,
                this.getZ() + forward.z * bowDistance - forward.x * offset);
            var state = this.level().getBlockState(bow);
            if (state.is(Blocks.ICE) || state.is(Blocks.FROSTED_ICE)) {
                this.level().destroyBlock(bow, false, this);
                brokeIce = true;
            }
        }
        if (brokeIce) {
            this.iceBreakCooldown = 5;
        }
    }

    @Nullable
    @Override
    public Vec3 applyLeashOffset() {
        return new Vec3(0.0, this.getEyeHeight(), this.getBbWidth() * 0.1F);
    }

    @Override
    public void waterSplash() {
        Vec3 forward = this.calculateViewVector(0.0F, this.getYRot());
        double beam = Math.max(0.45, this.getDefinition().targetWidthBlocks() * 0.42);
        double bowDist = Math.max(1.2, this.getDefinition().targetLengthBlocks() * 0.36);
        float cos = Mth.cos(this.getYRot() * (float) (Math.PI / 180.0)) * (float) beam;
        float sin = Mth.sin(this.getYRot() * (float) (Math.PI / 180.0)) * (float) beam;

        this.level().addParticle(
            ParticleTypes.SPLASH,
            this.getX() + forward.x * bowDist + cos,
            this.getY() + 0.35,
            this.getZ() + forward.z * bowDist + sin,
            0.0, 0.0, 0.0
        );
        this.level().addParticle(
            ParticleTypes.SPLASH,
            this.getX() + forward.x * bowDist - cos,
            this.getY() + 0.35,
            this.getZ() + forward.z * bowDist - sin,
            0.0, 0.0, 0.0
        );
    }
}
