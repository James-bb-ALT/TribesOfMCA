package dev.arandu.culturalships.ai.professions;

import com.talhanation.smallships.api.ShipRegistry;
import com.talhanation.smallships.api.ShipType;
import com.talhanation.smallships.world.entity.ship.Ship;
import dev.arandu.culturalships.ai.control.ShipControlAdapter;
import dev.arandu.culturalships.ai.model.NavalShipState;
import dev.arandu.culturalships.ai.model.NavigationClass;
import dev.arandu.culturalships.ai.strategy.NavalSettlementRecord;
import dev.arandu.culturalships.ai.strategy.NavalVesselRecord;
import dev.arandu.culturalships.ai.world.NavalEconomyAdapter;
import dev.arandu.culturalships.ai.world.NavalSimulationManager;
import dev.arandu.culturalships.ai.world.NavalSimulationSavedData;
import dev.arandu.culturalships.registry.CulturalShipCatalog;
import dev.arandu.culturalships.registry.CulturalShipDefinition;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.Container;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.vehicle.Boat;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.jetbrains.annotations.Nullable;

import java.util.List;

/**
 * Connects dockyard construction, hull repairs, sailmaking, and economic yield multipliers
 * strictly to real settlement Container stocks and trained ashore artisans. Zero free ship spawns.
 */
public final class NavalProfessionEconomyAdapter {
    private NavalProfessionEconomyAdapter() {
    }

    /**
     * Reserve & consume real ingredients from settlement barrel/storage before queueing a shipyard build order.
     */
    public static boolean startResourceBoundVesselBuild(
        ServerLevel level,
        NavalProfessionManager manager,
        NavalSettlementRecord settlement,
        String shipTypeId,
        long nowTick
    ) {
        if (level == null || manager == null || settlement == null || shipTypeId == null) {
            return false;
        }
        Container warehouse = NavalEconomyAdapter.findWarehouseContainer(level, settlement);
        if (warehouse == null) {
            return false;
        }
        String shortId = shipTypeId.contains(":") ? shipTypeId.substring(shipTypeId.indexOf(':') + 1) : shipTypeId;
        CulturalShipDefinition def = CulturalShipCatalog.get(shortId);
        if (def == null) {
            return false;
        }

        // Verify settlement actually has a trained builder/shipwright (and sailmaker if required)
        NavalCareerProfile artisan = findShoreArtisan(manager, settlement.settlementId(), def.propulsion().hasSails());
        if (artisan == null) {
            return false;
        }

        double wasteFactor = 1.0 - artisan.skills().shipbuildingMaterialWasteReduction();
        List<CulturalShipDefinition.RecipeIngredientSpec> specs = def.dockyardIngredients();
        // 1. Validate all ingredients are present BEFORE mutating Container slots
        for (var spec : specs) {
            int need = Math.max(1, (int) Math.ceil(spec.amount() * wasteFactor));
            if (countMatching(warehouse, spec) < need) {
                return false;
            }
        }
        // 2. Consume real materials atomically
        for (var spec : specs) {
            int need = Math.max(1, (int) Math.ceil(spec.amount() * wasteFactor));
            consumeMatching(warehouse, spec, need);
        }
        warehouse.setChanged();
        manager.queueBuildOrder(settlement, shipTypeId);
        return true;
    }

    /**
     * Progress ashore dockyard construction & hull repair for docked damaged vessels using real wood planks.
     */
    public static void tickArtisansAndShipyard(
        ServerLevel level,
        NavalSimulationSavedData data,
        NavalProfessionManager manager,
        long nowTick
    ) {
        // 1. Progress active vessel construction orders when matching shore artisans exist alive in settlement
        for (var order : new java.util.ArrayList<>(manager.buildOrders())) {
            if (order.completed) {
                continue;
            }
            NavalSettlementRecord settlement = data.settlements().get(order.settlementId);
            if (settlement == null || !settlement.hasWaterAccess()) {
                continue;
            }
            boolean sailed = NavalWorkforcePlanner.isSailedVesselId(order.shipTypeId);
            NavalCareerProfile artisan = findShoreArtisan(manager, settlement.settlementId(), sailed);
            if (artisan == null) {
                continue;
            }
            int speed = 20 + artisan.skills().level(NavalSkillComponent.Skill.SHIPBUILDING) * 5;
            order.progressTicks += speed;
            order.builderNpcId = artisan.npcId();
            if (order.progressTicks >= order.requiredWorkTicks) {
                order.completed = true;
                spawnCompletedVessel(level, data, manager, settlement, order, artisan, nowTick);
            }
        }

        // 2. Repair docked damaged vessels using real planks in the warehouse barrel
        for (NavalVesselRecord v : data.vessels().values()) {
            if (v.operationalStatus() != NavalShipState.DOCKED && v.operationalStatus() != NavalShipState.IDLE) {
                continue;
            }
            if (v.shipCondition() >= 0.96) {
                continue;
            }
            NavalSettlementRecord home = data.settlements().get(v.homeSettlementId());
            if (home == null) {
                continue;
            }
            boolean sailed = NavalWorkforcePlanner.isSailedVesselId(v.shipTypeId());
            NavalCareerProfile artisan = findShoreArtisan(manager, home.settlementId(), sailed);
            if (artisan == null) {
                continue;
            }
            Container warehouse = NavalEconomyAdapter.findWarehouseContainer(level, home);
            if (warehouse == null || consumePlanks(warehouse, 1) < 1) {
                continue;
            }
            double healFrac = Math.min(1.0 - v.shipCondition(), 0.25 * artisan.skills().repairQualityBonus());
            v.setShipCondition(Math.min(1.0, v.shipCondition() + healFrac));
            if (level.getEntity(v.shipId()) instanceof Ship ship) {
                float nextDmg = (float) Math.max(0.0, (1.0 - v.shipCondition()) * 100.0);
                ship.setDamage(nextDmg);
            }
            NavalExperienceTracker.awardAction(
                artisan, NavalExperienceTracker.ActionOutcome.VESSEL_REPAIRED, v, home.maxWaterwayClass(),
                "repair:" + v.shipId() + ":" + (nowTick / 100L), 2, nowTick
            );
            manager.progressTrainingFromPractice(artisan, nowTick, 100);
        }
    }

    private static void spawnCompletedVessel(
        ServerLevel level,
        NavalSimulationSavedData data,
        NavalProfessionManager manager,
        NavalSettlementRecord settlement,
        NavalProfessionManager.DockyardOrder order,
        NavalCareerProfile artisan,
        long nowTick
    ) {
        if (!level.isLoaded(settlement.harborWaterPos())) {
            return;
        }
        ShipType type = ShipRegistry.get(new ResourceLocation(order.shipTypeId));
        if (type == null) {
            return;
        }
        double y = Math.max(level.getSeaLevel() - 1.0, settlement.harborWaterPos().getY()) + 0.05;
        Ship ship = type.summon(level, settlement.harborWaterPos().getX() + 0.5, y, settlement.harborWaterPos().getZ() + 0.5);
        if (ship == null) {
            return;
        }
        ship.setVariant(Boat.Type.OAK);
        ShipControlAdapter.markManagedByAi(ship, true);
        level.addFreshEntity(ship);

        NavalVesselRecord rec = new NavalVesselRecord(
            ship.getUUID(), order.shipTypeId, settlement.civilizationId(), settlement.civilizationId(),
            settlement.settlementId(), ship.getX(), ship.getY(), ship.getZ()
        );
        data.registerVessel(rec);
        artisan.bindToVessel(ship.getUUID(), NavalCareerProfile.VesselLinkType.MAINTENANCE_WORKER);
        NavalExperienceTracker.awardAction(
            artisan, NavalExperienceTracker.ActionOutcome.VESSEL_CONSTRUCTED, rec, NavigationClass.COASTAL,
            "build:" + order.orderId, 4, nowTick
        );
        NavalEconomyAdapter.reportToTribes(
            settlement.communityUuid(), settlement.civilizationId(), "NAVAL_SHIP_BUILT",
            "ship=" + order.shipTypeId + " artisan=" + artisan.npcName(), null, nowTick, 15
        );
        data.setDirty();
    }

    public static @Nullable NavalCareerProfile findShoreArtisan(NavalProfessionManager manager, String settlementId, boolean shipRequiresSails) {
        NavalCareerProfile best = null;
        int bestLvl = -1;
        for (NavalCareerProfile p : manager.profilesInSettlement(settlementId)) {
            if (!p.isAdult() || p.currentShipId() != null) {
                continue;
            }
            boolean matches = shipRequiresSails
                ? (p.permanentProfession() == NavalProfession.SHIPWRIGHT || p.permanentProfession() == NavalProfession.SAILMAKER)
                : (p.permanentProfession() == NavalProfession.CANOE_BUILDER || p.permanentProfession() == NavalProfession.SHIPWRIGHT);
            if (matches) {
                int lvl = p.skills().level(NavalSkillComponent.Skill.SHIPBUILDING);
                if (lvl > bestLvl) {
                    bestLvl = lvl;
                    best = p;
                }
            }
        }
        return best;
    }

    public static void synchronizeShorePos(ServerLevel level, NavalCareerProfile profile, @Nullable Mob mob, long nowTick) {
        if (profile == null || mob == null || !mob.isAlive() || mob.isPassenger() || profile.currentShipId() != null) {
            return;
        }
        if (profile.associatedPoiPos() == null || !level.isLoaded(profile.associatedPoiPos())) {
            return;
        }
        if (mob.getTarget() != null || !mob.getNavigation().isDone()) {
            return;
        }
        double distSq = mob.distanceToSqr(
            profile.associatedPoiPos().getX() + 0.5,
            profile.associatedPoiPos().getY(),
            profile.associatedPoiPos().getZ() + 0.5
        );
        if (distSq > 25.0 && distSq < 64.0 * 64.0) {
            mob.getNavigation().moveTo(
                profile.associatedPoiPos().getX() + 0.5,
                profile.associatedPoiPos().getY(),
                profile.associatedPoiPos().getZ() + 0.5,
                0.95
            );
        }
    }

    private static int countMatching(Container box, CulturalShipDefinition.RecipeIngredientSpec spec) {
        int sum = 0;
        for (int i = 0; i < box.getContainerSize(); i++) {
            ItemStack st = box.getItem(i);
            if (!st.isEmpty() && matchesSpec(st, spec)) {
                sum += st.getCount();
            }
        }
        return sum;
    }

    private static void consumeMatching(Container box, CulturalShipDefinition.RecipeIngredientSpec spec, int amount) {
        int left = amount;
        for (int i = 0; i < box.getContainerSize() && left > 0; i++) {
            ItemStack st = box.getItem(i);
            if (!st.isEmpty() && matchesSpec(st, spec)) {
                int take = Math.min(left, st.getCount());
                st.shrink(take);
                box.setItem(i, st.isEmpty() ? ItemStack.EMPTY : st);
                left -= take;
            }
        }
    }

    private static boolean matchesSpec(ItemStack stack, CulturalShipDefinition.RecipeIngredientSpec spec) {
        if (spec.isTag()) {
            if ("minecraft:planks".equals(spec.id())) {
                return stack.is(ItemTags.PLANKS);
            }
            return stack.is(ItemTags.create(new ResourceLocation(spec.id())));
        }
        Item item = BuiltInRegistries.ITEM.get(new ResourceLocation(spec.id()));
        return item != null && item != Items.AIR && stack.is(item);
    }

    private static int consumePlanks(Container box, int count) {
        int taken = 0;
        for (int i = 0; i < box.getContainerSize() && taken < count; i++) {
            ItemStack st = box.getItem(i);
            if (!st.isEmpty() && st.is(ItemTags.PLANKS)) {
                int take = Math.min(count - taken, st.getCount());
                st.shrink(take);
                box.setItem(i, st.isEmpty() ? ItemStack.EMPTY : st);
                taken += take;
            }
        }
        if (taken > 0) {
            box.setChanged();
        }
        return taken;
    }
}
