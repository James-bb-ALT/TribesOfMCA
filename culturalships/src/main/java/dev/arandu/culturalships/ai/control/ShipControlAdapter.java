package dev.arandu.culturalships.ai.control;

import com.talhanation.smallships.world.entity.ship.ContainerShip;
import com.talhanation.smallships.world.entity.ship.Ship;
import com.talhanation.smallships.world.entity.ship.abilities.Cannonable;
import com.talhanation.smallships.world.entity.ship.abilities.Paddleable;
import com.talhanation.smallships.world.entity.ship.abilities.Sailable;
import com.talhanation.smallships.world.entity.ship.abilities.Seatable;
import com.talhanation.smallships.world.entity.ship.seat.SeatType;
import com.talhanation.smallships.world.entity.ship.seat.ShipSeat;
import dev.arandu.culturalships.ai.model.NavigabilityProfile;
import dev.arandu.culturalships.ai.model.ShipControlCommand;
import dev.arandu.culturalships.entity.CulturalShipEntity;
import dev.arandu.culturalships.registry.CulturalShipCatalog;
import dev.arandu.culturalships.registry.CulturalShipDefinition;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

/**
 * Clean server-side bridge between Cultural Naval AI and Small Ships 2.0.2 entities.
 * Uses only public Small Ships APIs (no FakePlayers, no packet spoofing, zero duplicate physics).
 */
public final class ShipControlAdapter {
    private ShipControlAdapter() {
    }

    public static NavigabilityProfile profileOf(Ship ship) {
        if (ship instanceof CulturalShipEntity custom) {
            return NavigabilityProfile.fromDefinition(custom.getDefinition());
        }
        ResourceLocation key = BuiltInRegistries.ENTITY_TYPE.getKey(ship.getType());
        if (key != null) {
            for (CulturalShipDefinition def : CulturalShipCatalog.all()) {
                if (def.targetEntityId().equals(key)) {
                    return NavigabilityProfile.fromDefinition(def);
                }
            }
            return NavigabilityProfile.forNativeEntityId(key.toString(), ship.getBbWidth());
        }
        return NavigabilityProfile.forNativeEntityId("smallships:unknown", ship.getBbWidth());
    }

    public static void markManagedByAi(Ship ship, boolean managed) {
        if (managed) {
            NavalNpcTags.ensureNativeShipDriverSupport();
            ship.getPersistentData().putBoolean(NavalNpcTags.AI_MANAGED_SHIP_KEY, true);
        } else {
            ship.getPersistentData().remove(NavalNpcTags.AI_MANAGED_SHIP_KEY);
        }
    }

    public static boolean isManagedByAi(Ship ship) {
        return ship != null && ship.getPersistentData().getBoolean(NavalNpcTags.AI_MANAGED_SHIP_KEY);
    }

    /**
     * Apply steering, sail reefing, and rowing/reverse controls strictly via Small Ships setters.
     */
    public static void applyCommand(Ship ship, ShipControlCommand cmd) {
        if (ship == null || ship.level().isClientSide()) {
            return;
        }
        if (ship.isSinking() || ship.isSunken() || ship.isInDockyardWork()) {
            releaseAllControls(ship);
            return;
        }

        if (cmd.anchorState() || cmd.brake()) {
            if (ship instanceof Sailable sailable && sailable.getSailState() != 0) {
                sailable.setSailState((byte) 0);
            }
            ship.setForward(false);
            ship.setBackward(false);
            ship.setLeft(false);
            ship.setRight(false);
            return;
        }

        boolean wantLeft = cmd.steering() < -0.15F;
        boolean wantRight = cmd.steering() > 0.15F;
        ship.setLeft(wantLeft);
        ship.setRight(wantRight);

        boolean hasSails = ship instanceof Sailable;
        boolean hasOars = ship instanceof Paddleable;

        if (hasSails) {
            Sailable sailable = (Sailable) ship;
            byte desiredSail = (byte) Math.max(0, Math.min(4, cmd.sailState()));
            if (sailable.getSailState() != desiredSail) {
                sailable.setSailState(desiredSail);
            }
            // Note: Sailable.controlBoatSailShip increments sailState on isForward() when sailState != 0.
            // Keep forward/backward false when cruising solely on set sail reef unless oars or reverse requested.
            if (cmd.throttle() < -0.05F) {
                if (desiredSail != 0) {
                    sailable.setSailState((byte) 0);
                }
                ship.setForward(false);
                ship.setBackward(true);
            } else if (hasOars && cmd.rowingState() && cmd.throttle() > 0.05F) {
                ship.setBackward(false);
                ship.setForward(true);
            } else if (!hasOars && desiredSail == 0 && cmd.throttle() > 0.05F) {
                // Fine low-speed positioning in berth via minimal forward impulse when sails furled
                ship.setBackward(false);
                ship.setForward(true);
            } else {
                ship.setForward(false);
                ship.setBackward(false);
            }
        } else {
            ship.setForward(cmd.throttle() > 0.05F && cmd.rowingState());
            ship.setBackward(cmd.throttle() < -0.05F);
        }
    }

    public static void releaseAllControls(Ship ship) {
        if (ship == null || ship.level().isClientSide()) {
            return;
        }
        ship.setForward(false);
        ship.setBackward(false);
        ship.setLeft(false);
        ship.setRight(false);
        if (ship instanceof Sailable sailable && sailable.getSailState() != 0) {
            sailable.setSailState((byte) 0);
        }
    }

    /**
     * Unified harbor gangplank / skiff boarding distance so BOARDING and tryBoardNpc always agree.
     */
    public static double boardingRangeBlocks(Ship ship) {
        return Math.max(20.0, profileOf(ship).hullLength() * 1.1 + 8.0);
    }

    /**
     * Board an NPC onto the nearest eligible seat (forcing SeatType.DRIVER for the captain).
     * Never teleports NPCs across oceans; requires proximity within harbor gangplank reach.
     */
    public static boolean tryBoardNpc(Ship ship, Mob npc, boolean asCaptain) {
        if (ship == null || npc == null || ship.level() != npc.level() || ship.level().isClientSide()) {
            return false;
        }
        if (ship.isSinking() || ship.isSunken() || ship.isInDockyardWork()) {
            return false;
        }
        if (asCaptain) {
            NavalNpcTags.markCaptain(npc, ship.getUUID());
        } else {
            NavalNpcTags.markCrew(npc, ship.getUUID());
        }
        npc.getPersistentData().remove(NavalNpcTags.NO_REBOARD_UNTIL_KEY);

        if (npc.getVehicle() == ship) {
            if (asCaptain && ship instanceof Seatable seatable) {
                ensureDriverSeat(ship, seatable, npc);
            }
            return true;
        }

        double maxDist = boardingRangeBlocks(ship);
        if (npc.distanceToSqr(ship) > maxDist * maxDist) {
            return false;
        }

        // Prevent vanilla Passenger conflicts & stop walking
        npc.getNavigation().stop();
        if (npc.isPassenger()) {
            npc.stopRiding();
        }
        if (!npc.startRiding(ship, true)) {
            return false;
        }
        if (asCaptain && ship instanceof Seatable seatable) {
            ensureDriverSeat(ship, seatable, npc);
        }
        return true;
    }

    private static void ensureDriverSeat(Ship ship, Seatable seatable, Mob captain) {
        ShipSeat current = seatable.getSeatOf(captain);
        if (current != null && current.type() == SeatType.DRIVER) {
            return;
        }
        for (ShipSeat seat : seatable.getSeats()) {
            if (seat.type() == SeatType.DRIVER) {
                Entity previous = seatable.getSeatOccupant(seat.id());
                if (previous != null && previous != captain && !(previous instanceof Player)) {
                    previous.stopRiding();
                }
                if (seatable.isSeatFree(seat.id())) {
                    seatable.assignSeat(captain, seat.id());
                }
                return;
            }
        }
    }

    /**
     * Guard native Small Ships against unauthorized non-player entities hijacking the helm
     * or staying stuck aboard when under a disembark cooldown.
     */
    public static void enforceSeatDiscipline(Ship ship) {
        if (ship == null || ship.level().isClientSide() || !isManagedByAi(ship)) {
            return;
        }
        long now = ship.level().getGameTime();
        List<Entity> toEject = new ArrayList<>();
        for (Entity passenger : ship.getPassengers()) {
            if (passenger instanceof Player) {
                continue;
            }
            long blockedUntil = passenger.getPersistentData().getLong(NavalNpcTags.NO_REBOARD_UNTIL_KEY);
            if (blockedUntil > now || !NavalNpcTags.isAuthorizedForShip(passenger, ship.getUUID())) {
                toEject.add(passenger);
            }
        }
        for (Entity e : toEject) {
            e.stopRiding();
        }
    }

    /**
     * Disembark an NPC safely onto an adjacent walkable landing point when docked/stopped,
     * applying a re-boarding cooldown so BoatMixin doesn't pull them right back onto the hull.
     */
    public static boolean disembarkNpc(Ship ship, Mob npc, @Nullable BlockPos preferredShore) {
        if (ship == null || npc == null || ship.level().isClientSide()) {
            return false;
        }
        long now = ship.level().getGameTime();
        NavalNpcTags.clearNavalAssignment(npc, now, 120L);
        if (npc.getVehicle() == ship) {
            npc.stopRiding();
        }
        if (preferredShore != null && ship.level() instanceof ServerLevel serverLevel) {
            double distSq = npc.distanceToSqr(preferredShore.getX() + 0.5, preferredShore.getY(), preferredShore.getZ() + 0.5);
            if (distSq <= 144.0 && serverLevel.getBlockState(preferredShore.below()).isSolid()) {
                npc.moveTo(preferredShore.getX() + 0.5, preferredShore.getY(), preferredShore.getZ() + 0.5, npc.getYRot(), 0.0F);
                npc.setDeltaMovement(Vec3.ZERO);
            }
        }
        return !npc.isPassenger();
    }

    public static void disembarkAllNpcs(Ship ship, @Nullable BlockPos preferredShore) {
        if (ship == null || ship.level().isClientSide()) {
            return;
        }
        releaseAllControls(ship);
        List<Entity> riders = new ArrayList<>(ship.getPassengers());
        for (Entity e : riders) {
            if (e instanceof Mob mob) {
                disembarkNpc(ship, mob, preferredShore);
            }
        }
    }

    public static int addCargoToShip(Ship ship, ItemStack stack) {
        if (!(ship instanceof ContainerShip container) || stack.isEmpty()) {
            return 0;
        }
        int remaining = stack.getCount();
        int size = container.getContainerSize();
        for (int i = 0; i < size && remaining > 0; i++) {
            ItemStack slot = container.getItem(i);
            if (!slot.isEmpty() && ItemStack.isSameItemSameTags(slot, stack)) {
                int space = Math.min(slot.getMaxStackSize(), container.getMaxStackSize()) - slot.getCount();
                if (space > 0) {
                    int move = Math.min(remaining, space);
                    slot.grow(move);
                    container.setItem(i, slot);
                    remaining -= move;
                }
            }
        }
        for (int i = 0; i < size && remaining > 0; i++) {
            ItemStack slot = container.getItem(i);
            if (slot.isEmpty()) {
                int move = Math.min(remaining, Math.min(stack.getMaxStackSize(), container.getMaxStackSize()));
                ItemStack placed = stack.copy();
                placed.setCount(move);
                container.setItem(i, placed);
                remaining -= move;
            }
        }
        if (remaining != stack.getCount()) {
            container.setChanged();
        }
        return stack.getCount() - remaining;
    }

    public static int countItemInShip(Ship ship, Item item) {
        if (!(ship instanceof ContainerShip container) || item == null) {
            return 0;
        }
        int total = 0;
        for (int i = 0; i < container.getContainerSize(); i++) {
            ItemStack s = container.getItem(i);
            if (!s.isEmpty() && s.is(item)) {
                total += s.getCount();
            }
        }
        return total;
    }

    public static int removeItemFromShip(Ship ship, Item item, int maxCount) {
        if (!(ship instanceof ContainerShip container) || item == null || maxCount <= 0) {
            return 0;
        }
        int left = maxCount;
        for (int i = 0; i < container.getContainerSize() && left > 0; i++) {
            ItemStack s = container.getItem(i);
            if (!s.isEmpty() && s.is(item)) {
                int take = Math.min(left, s.getCount());
                s.shrink(take);
                container.setItem(i, s.isEmpty() ? ItemStack.EMPTY : s);
                left -= take;
            }
        }
        if (left != maxCount) {
            container.setChanged();
        }
        return maxCount - left;
    }

    public static void ensureArmedCannonsAndAmmo(Ship ship, int cannonCountPerSide, int cannonballs) {
        if (!(ship instanceof Cannonable cannonable) || ship.level().isClientSide()) {
            return;
        }
        int maxPerSide = cannonable.getMaxCannonPerSide();
        int totalDesired = Math.min(maxPerSide * 2, Math.max(0, cannonCountPerSide * 2));
        for (int slot = 0; slot < totalDesired; slot++) {
            if (!cannonable.isCannonInSlot(slot)) {
                cannonable.setCannonInSlot(slot, true);
            }
        }
        if (cannonballs > 0) {
            Item cannonBall = com.talhanation.smallships.world.item.ModItems.CANNON_BALL;
            if (countItemInShip(ship, cannonBall) < cannonballs) {
                addCargoToShip(ship, new ItemStack(cannonBall, cannonballs));
            }
        }
    }

    public static boolean fireBroadsideAt(Ship ship, LivingEntity shooter, Vec3 targetPos) {
        if (!(ship instanceof Cannonable cannonable) || shooter == null || !cannonable.canShoot()) {
            return false;
        }
        Vec3 diff = targetPos.subtract(ship.position());
        double horizDist = Math.hypot(diff.x, diff.z);
        if (horizDist < 4.0 || horizDist > 64.0) {
            return false;
        }
        Vec3 dir = new Vec3(diff.x / horizDist, 0.0, diff.z / horizDist);
        double arcY = Math.min(0.32, Math.max(0.04, horizDist * 0.0045 + diff.y / Math.max(8.0, horizDist)));
        cannonable.triggerCannons(dir, arcY, shooter, 1.45, 2.2);
        return true;
    }
}
