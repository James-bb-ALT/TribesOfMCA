package dev.arandu.culturalships.bridge;

import com.talhanation.smallships.world.entity.cannon.GroundCannonEntity;
import com.talhanation.smallships.world.entity.ship.ContainerShip;
import com.talhanation.smallships.world.entity.ship.Ship;
import com.talhanation.smallships.world.entity.ship.abilities.Cannonable;
import com.talhanation.smallships.world.entity.ship.abilities.Seatable;
import com.talhanation.smallships.world.entity.ship.seat.SeatType;
import com.talhanation.smallships.world.entity.ship.seat.ShipSeat;
import com.talhanation.smallships.world.item.ModItems;
import dev.arandu.culturalships.CulturalShipsMod;
import dev.arandu.culturalships.ai.control.NavalNpcTags;
import dev.arandu.culturalships.ai.control.ShipControlAdapter;
import dev.arandu.culturalships.ai.model.CrewRole;
import dev.arandu.culturalships.ai.model.NavalShipState;
import dev.arandu.culturalships.ai.strategy.NavalCrewManager;
import dev.arandu.culturalships.ai.strategy.NavalSettlementRecord;
import dev.arandu.culturalships.ai.strategy.NavalVesselRecord;
import dev.arandu.culturalships.ai.world.NavalSimulationManager;
import dev.arandu.culturalships.ai.world.NavalSimulationSavedData;
import dev.arandu.culturalships.registry.CulturalShipCatalog;
import dev.arandu.culturalships.registry.CulturalShipDefinition;
import dev.arandu.culturalships.registry.HullProfileType;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.*;

/**
 * Runtime SPI implementation inside `:culturalships` (where Small Ships classes are safely on classpath).
 * Dynamically bound into `dev.arandu.tribes.naval.TribesNavalBridge` via Proxy so `tribesofmca` maintains
 * zero direct Small Ships references.
 */
public final class SmallShipsRuntimeProvider {
    private SmallShipsRuntimeProvider() {
    }

    public static void bindIntoTribesBridge() {
        try {
            Class<?> bridgeClass = Class.forName("dev.arandu.tribes.naval.TribesNavalBridge");
            Class<?> spiClass = Class.forName("dev.arandu.tribes.naval.TribesNavalBridge$NavalRuntimeProvider");
            Class<?> missionCls = Class.forName("dev.arandu.tribes.naval.TribesNavalBridge$MissionSnapshot");
            Class<?> vesselCls = Class.forName("dev.arandu.tribes.naval.TribesNavalBridge$VesselSnapshot");
            Class<?> discoveryCls = Class.forName("dev.arandu.tribes.naval.TribesNavalBridge$DiscoverySnapshot");
            Class<?> reportCls = Class.forName("dev.arandu.tribes.naval.TribesNavalBridge$PrepareDisableReport");

            Constructor<?> missionCtor = missionCls.getConstructors()[0];
            Constructor<?> vesselCtor = vesselCls.getConstructors()[0];
            Constructor<?> discoveryCtor = discoveryCls.getConstructors()[0];
            Constructor<?> reportCtor = reportCls.getConstructors()[0];

            InvocationHandler handler = (proxy, method, args) -> invokeSpi(
                method.getName(), args, missionCtor, vesselCtor, discoveryCtor, reportCtor
            );

            Object proxy = Proxy.newProxyInstance(spiClass.getClassLoader(), new Class<?>[]{spiClass}, handler);
            Method register = bridgeClass.getMethod("registerRuntimeProvider", spiClass);
            register.invoke(null, proxy);
            CulturalShipsMod.LOGGER.info("[CulturalShips] Bound SmallShipsRuntimeProvider into TribesNavalBridge SPI.");
        } catch (ClassNotFoundException e) {
            CulturalShipsMod.LOGGER.info("[CulturalShips] TribesOfMCA bridge absent; running standalone over Small Ships.");
        } catch (Throwable t) {
            CulturalShipsMod.LOGGER.warn("[CulturalShips] Failed binding TribesNavalBridge SPI: {}", t.toString());
        }
    }

    private static @Nullable Object invokeSpi(
        String name,
        Object[] args,
        Constructor<?> missionCtor,
        Constructor<?> vesselCtor,
        Constructor<?> discoveryCtor,
        Constructor<?> reportCtor
    ) throws Exception {
        return switch (name) {
            case "supportsShipCannons", "supportsGroundCannons", "supportsContainerShip",
                 "supportsWalkableDeck", "supportsDelegatedSteer" -> true;
            case "queryActiveMissions" -> queryActiveMissions((ServerLevel) args[0], missionCtor);
            case "queryVessel" -> queryVessel((ServerLevel) args[0], (UUID) args[1], vesselCtor);
            case "queryAllVessels" -> queryAllVessels((ServerLevel) args[0], vesselCtor);
            case "drainCompletedDiscoveries" -> drainDiscoveries(discoveryCtor);
            case "boardEntity" -> boardEntity((ServerLevel) args[0], (UUID) args[1], (Entity) args[2], (Boolean) args[3], (String) args[4]);
            case "disembarkToSafeShore" -> disembarkToSafeShore((ServerLevel) args[0], (Entity) args[1], (UUID) args[2]);
            case "setDelegatedAiCommand" -> setDelegatedAiCommand((ServerLevel) args[0], (UUID) args[1], (String) args[2], (BlockPos) args[3], (UUID) args[4]);
            case "countShipCannons" -> countShipCannons((ServerLevel) args[0], (UUID) args[1]);
            case "installShipCannons" -> installShipCannons((ServerLevel) args[0], (UUID) args[1], (Integer) args[2]);
            case "loadShipAmmo" -> loadShipAmmo((ServerLevel) args[0], (UUID) args[1], (Integer) args[2]);
            case "spawnPortGroundCannon" -> spawnPortGroundCannon((ServerLevel) args[0], (BlockPos) args[1], (Float) args[2], (String) args[3], (Integer) args[4]);
            case "transferShipCargo" -> transferShipCargo((ServerLevel) args[0], (UUID) args[1], (String) args[2], (Integer) args[3]);
            case "applyShipRepair" -> applyShipRepair((ServerLevel) args[0], (UUID) args[1], (Double) args[2]);
            case "prepareDisableNavalIntegration" -> prepareDisable((MinecraftServer) args[0], reportCtor);
            default -> null;
        };
    }

    private static List<Object> queryActiveMissions(ServerLevel level, Constructor<?> missionCtor) throws Exception {
        NavalSimulationSavedData data = NavalSimulationManager.data(level);
        List<Object> out = new ArrayList<>();
        for (NavalVesselRecord rec : data.vessels().values()) {
            if (rec.operationalStatus().isTerminal() || rec.missionType() == null || rec.currentMissionId() == null) {
                continue;
            }
            CulturalShipDefinition def = resolveDefinition(rec.shipTypeId());
            NavalSettlementRecord home = data.settlements().get(rec.homeSettlementId());
            BlockPos originPos = home != null ? home.harborWaterPos() : BlockPos.containing(rec.logicalX(), rec.logicalY(), rec.logicalZ());

            int freeSeats = 2;
            int maxCannons = def != null ? Math.max(0, def.maxCannonsPerSide() * 2) : 0;
            int installedCannons = 0;
            boolean armed = maxCannons > 0;
            double hullLen = def != null ? def.targetLengthBlocks() : 8.0;
            boolean oceanCapable = def == null || (def.hullProfile() != HullProfileType.DUGOUT && def.hullProfile() != HullProfileType.BARK_CANOE);

            Entity ent = level.getEntity(rec.shipId());
            if (ent instanceof Ship ship) {
                if (ship instanceof Seatable seatable) {
                    int open = 0;
                    for (ShipSeat seat : seatable.getSeats()) {
                        if (seat.type() != SeatType.DRIVER && seatable.isSeatFree(seat.id())) {
                            open++;
                        }
                    }
                    freeSeats = Math.max(freeSeats, open);
                }
                if (ship instanceof Cannonable c) {
                    armed = true;
                    maxCannons = Math.max(maxCannons, c.getTotalCannonSlots());
                    installedCannons = countInstalledCannons(c);
                }
            }

            out.add(missionCtor.newInstance(
                rec.currentMissionId(),
                rec.shipId(),
                rec.shipTypeId(),
                rec.civilizationId(),
                rec.homeSettlementId(),
                rec.targetSettlementId(),
                rec.missionType().id(),
                rec.operationalStatus().name(),
                rec.captainId(),
                originPos,
                rec.currentDestination(),
                rec.logicalX(),
                rec.logicalY(),
                rec.logicalZ(),
                rec.crewIds().size(),
                freeSeats,
                hullLen,
                oceanCapable,
                armed,
                maxCannons,
                installedCannons,
                rec.stateEnteredTick()
            ));
        }
        return out;
    }

    private static @Nullable Object queryVessel(ServerLevel level, UUID shipId, Constructor<?> vesselCtor) throws Exception {
        NavalVesselRecord rec = NavalSimulationManager.data(level).vessels().get(shipId);
        return rec == null ? null : toVesselSnapshot(level, rec, vesselCtor);
    }

    private static List<Object> queryAllVessels(ServerLevel level, Constructor<?> vesselCtor) throws Exception {
        List<Object> out = new ArrayList<>();
        for (NavalVesselRecord rec : NavalSimulationManager.data(level).vessels().values()) {
            if (!rec.operationalStatus().isTerminal()) {
                out.add(toVesselSnapshot(level, rec, vesselCtor));
            }
        }
        return out;
    }

    private static Object toVesselSnapshot(ServerLevel level, NavalVesselRecord rec, Constructor<?> vesselCtor) throws Exception {
        Map<UUID, String> roles = new LinkedHashMap<>();
        for (Map.Entry<UUID, CrewRole> e : rec.crewIds().entrySet()) {
            roles.put(e.getKey(), e.getValue().name());
        }
        int installedCannons = 0;
        int maxCannons = 0;
        int ammoCount = 0;
        double health = rec.shipCondition();
        Entity ent = level.getEntity(rec.shipId());
        if (ent instanceof Ship ship) {
            health = Math.max(0.0, Math.min(1.0, 1.0 - ship.getDamage() / 100.0));
            if (ship instanceof Cannonable c) {
                maxCannons = c.getTotalCannonSlots();
                installedCannons = countInstalledCannons(c);
            }
            ammoCount = ShipControlAdapter.countItemInShip(ship, ModItems.CANNON_BALL);
        }
        return vesselCtor.newInstance(
            rec.shipId(),
            rec.shipTypeId(),
            rec.civilizationId(),
            rec.homeSettlementId(),
            rec.operationalStatus().name(),
            rec.captainId(),
            roles,
            rec.logicalX(),
            rec.logicalY(),
            rec.logicalZ(),
            rec.logicalYaw(),
            health,
            rec.simulationLevel(),
            rec.isDelegatedAiActive(),
            rec.delegatedOrder(),
            installedCannons,
            maxCannons,
            ammoCount
        );
    }

    private static List<Object> drainDiscoveries(Constructor<?> discoveryCtor) throws Exception {
        List<NavalSimulationManager.DiscoveryEntry> drained = NavalSimulationManager.drainDiscoveries();
        if (drained.isEmpty()) {
            return List.of();
        }
        List<Object> out = new ArrayList<>(drained.size());
        for (NavalSimulationManager.DiscoveryEntry d : drained) {
            out.add(discoveryCtor.newInstance(
                d.originSettlementId(),
                d.originCultureId(),
                d.shipId(),
                d.captainId(),
                d.regionKey(),
                d.foundSettlementId(),
                d.foundCultureId(),
                d.location(),
                d.contextualDecision(),
                d.discoveredTick()
            ));
        }
        return out;
    }

    private static boolean boardEntity(ServerLevel level, UUID shipId, Entity entity, boolean asCrew, String roleName) {
        Entity target = level.getEntity(shipId);
        if (!(target instanceof Ship ship) || !ship.isAlive() || ship.isSinking() || ship.isSunken()) {
            return false;
        }
        if (!(entity instanceof Player)) {
            entity.getPersistentData().putUUID(NavalNpcTags.SHIP_UUID_KEY, ship.getUUID());
            entity.getPersistentData().remove(NavalNpcTags.NO_REBOARD_UNTIL_KEY);
            entity.addTag("smallships.stay_on_deck");
            if (asCrew) {
                entity.addTag(NavalNpcTags.CREW_TAG);
            } else {
                entity.addTag(NavalNpcTags.PASSENGER_TAG);
            }
            if (entity instanceof Mob mob) {
                return ShipControlAdapter.tryBoardNpc(ship, mob, "CAPTAIN".equalsIgnoreCase(roleName));
            }
        }
        entity.moveTo(ship.getX(), ship.getY() + 0.85, ship.getZ(), ship.getYRot(), entity.getXRot());
        return entity.startRiding(ship, true);
    }

    private static boolean disembarkToSafeShore(ServerLevel level, Entity entity, @Nullable UUID shipId) {
        Ship ship = null;
        if (shipId != null && level.getEntity(shipId) instanceof Ship s) {
            ship = s;
        } else if (entity.getVehicle() instanceof Ship s) {
            ship = s;
        }
        if (ship != null && entity instanceof Mob mob) {
            BlockPos shore = findSafeDryPos(level, ship.blockPosition());
            return ShipControlAdapter.disembarkNpc(ship, mob, shore);
        }
        if (entity.isPassenger()) {
            entity.stopRiding();
        }
        BlockPos safe = findSafeDryPos(level, entity.blockPosition());
        if (safe != null) {
            entity.moveTo(safe.getX() + 0.5, safe.getY(), safe.getZ() + 0.5, entity.getYRot(), entity.getXRot());
            entity.setDeltaMovement(Vec3.ZERO);
        }
        return !entity.isPassenger();
    }

    private static boolean setDelegatedAiCommand(ServerLevel level, UUID shipId, @Nullable String orderType, @Nullable BlockPos targetPos, @Nullable UUID escortShipId) {
        NavalVesselRecord rec = NavalSimulationManager.data(level).vessels().get(shipId);
        if (rec == null) {
            return false;
        }
        NavalSimulationManager.assignDelegatedCommand(level, rec, orderType, targetPos, escortShipId);
        return true;
    }

    private static int countShipCannons(ServerLevel level, UUID shipId) {
        Entity ent = level.getEntity(shipId);
        return ent instanceof Cannonable c ? countInstalledCannons(c) : 0;
    }

    private static boolean installShipCannons(ServerLevel level, UUID shipId, int targetCount) {
        Entity ent = level.getEntity(shipId);
        if (!(ent instanceof Cannonable c)) {
            return false;
        }
        int capped = Math.max(0, Math.min(targetCount, c.getTotalCannonSlots()));
        for (int slot = 0; slot < c.getTotalCannonSlots(); slot++) {
            c.setCannonInSlot(slot, slot < capped);
        }
        c.updateCannonCount();
        return true;
    }

    private static boolean loadShipAmmo(ServerLevel level, UUID shipId, int cannonBalls) {
        Entity ent = level.getEntity(shipId);
        if (!(ent instanceof Ship ship) || cannonBalls <= 0) {
            return false;
        }
        return ShipControlAdapter.addCargoToShip(ship, new ItemStack(ModItems.CANNON_BALL, cannonBalls)) > 0;
    }

    private static boolean spawnPortGroundCannon(ServerLevel level, BlockPos pos, float yaw, String settlementId, int ammoCount) {
        if (!level.isLoaded(pos)) {
            return false;
        }
        AABB nearBox = new AABB(pos).inflate(1.5, 2.0, 1.5);
        List<GroundCannonEntity> existing = level.getEntitiesOfClass(GroundCannonEntity.class, nearBox);
        if (!existing.isEmpty()) {
            GroundCannonEntity c = existing.get(0);
            if (ammoCount > 0 && c.getInventory().countItem(ModItems.CANNON_BALL) < ammoCount) {
                c.getInventory().addItem(new ItemStack(ModItems.CANNON_BALL, ammoCount));
            }
            return true;
        }
        GroundCannonEntity cannon = new GroundCannonEntity(level, Vec3.atBottomCenterOf(pos));
        cannon.setYRot(yaw);
        cannon.setCarriageYaw(yaw);
        cannon.addTag("tribes_port_cannon");
        cannon.getPersistentData().putString("tribes_port_settlement", settlementId != null ? settlementId : "");
        if (ammoCount > 0) {
            cannon.getInventory().addItem(new ItemStack(ModItems.CANNON_BALL, ammoCount));
        }
        return level.addFreshEntity(cannon);
    }

    private static int transferShipCargo(ServerLevel level, UUID shipId, String itemId, int delta) {
        Entity ent = level.getEntity(shipId);
        if (!(ent instanceof Ship ship) || delta == 0) {
            return 0;
        }
        Item item = BuiltInRegistries.ITEM.get(new ResourceLocation(itemId));
        if (item == Items.AIR) {
            return 0;
        }
        if (delta > 0) {
            return ShipControlAdapter.addCargoToShip(ship, new ItemStack(item, delta));
        }
        return -ShipControlAdapter.removeItemFromShip(ship, item, -delta);
    }

    private static boolean applyShipRepair(ServerLevel level, UUID shipId, double healAmount) {
        Entity ent = level.getEntity(shipId);
        if (!(ent instanceof Ship ship) || healAmount <= 0.0) {
            return false;
        }
        float updated = (float) Math.max(0.0, ship.getDamage() - healAmount);
        ship.setDamage(updated);
        NavalVesselRecord rec = NavalSimulationManager.data(level).vessels().get(shipId);
        if (rec != null) {
            rec.setShipCondition(Math.max(0.0, 1.0 - updated / 100.0));
            NavalSimulationManager.data(level).setDirty();
        }
        return true;
    }

    private static Object prepareDisable(MinecraftServer server, Constructor<?> reportCtor) throws Exception {
        int disembarked = 0;
        int suspended = 0;
        int communities = 0;
        for (ServerLevel level : server.getAllLevels()) {
            NavalSimulationSavedData data = NavalSimulationManager.data(level);
            for (NavalVesselRecord rec : data.vessels().values()) {
                if (rec.operationalStatus().isTerminal()) {
                    continue;
                }
                communities++;
                if (rec.operationalStatus().isUnderway() || rec.operationalStatus() == NavalShipState.BOARDING) {
                    rec.transitionState(NavalShipState.DOCKED, level.getGameTime());
                    suspended++;
                }
                Entity e = level.getEntity(rec.shipId());
                if (e instanceof Ship ship) {
                    ShipControlAdapter.releaseAllControls(ship);
                    BlockPos safe = findSafeDryPos(level, ship.blockPosition());
                    for (Entity rider : new ArrayList<>(ship.getPassengers())) {
                        if (rider instanceof Mob mob) {
                            ShipControlAdapter.disembarkNpc(ship, mob, safe);
                            disembarked++;
                        } else if (rider instanceof Player) {
                            rider.stopRiding();
                            if (safe != null) {
                                rider.moveTo(safe.getX() + 0.5, safe.getY(), safe.getZ() + 0.5, rider.getYRot(), rider.getXRot());
                            }
                            disembarked++;
                        }
                    }
                    NavalCrewManager.releaseCrewToLand(level, rec, ship, safe);
                }
            }
            data.setDirty();
        }
        return reportCtor.newInstance(
            disembarked,
            suspended,
            communities,
            "Desembarque seguro concluido: " + disembarked + " entidades em terra, "
                + suspended + " viagens suspensas, " + communities + " registros preservados."
        );
    }

    private static int countInstalledCannons(Cannonable c) {
        int count = 0;
        for (int i = 0; i < c.getTotalCannonSlots(); i++) {
            if (c.isCannonInSlot(i)) {
                count++;
            }
        }
        return count;
    }

    private static @Nullable CulturalShipDefinition resolveDefinition(String shipTypeId) {
        if (shipTypeId == null) {
            return null;
        }
        String key = shipTypeId.contains(":") ? shipTypeId.substring(shipTypeId.indexOf(':') + 1) : shipTypeId;
        return CulturalShipCatalog.get(key);
    }

    private static @Nullable BlockPos findSafeDryPos(ServerLevel level, BlockPos center) {
        for (int r = 1; r <= 12; r++) {
            for (int dx = -r; dx <= r; dx++) {
                for (int dz = -r; dz <= r; dz++) {
                    if (Math.abs(dx) != r && Math.abs(dz) != r) {
                        continue;
                    }
                    for (int dy = -2; dy <= 4; dy++) {
                        BlockPos candidate = center.offset(dx, dy, dz);
                        if (!level.isLoaded(candidate)) {
                            continue;
                        }
                        if (level.getBlockState(candidate.below()).isSolid()
                            && level.getBlockState(candidate).isAir()
                            && level.getBlockState(candidate.above()).isAir()
                            && level.getFluidState(candidate).isEmpty()) {
                            return candidate;
                        }
                    }
                }
            }
        }
        return center.above(2);
    }
}
