package dev.arandu.culturalships.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.talhanation.smallships.api.ShipRegistry;
import com.talhanation.smallships.api.ShipType;
import com.talhanation.smallships.world.dockyard.DockyardRecipeManager;
import com.talhanation.smallships.world.entity.ship.ContainerShip;
import com.talhanation.smallships.world.entity.ship.Ship;
import com.talhanation.smallships.world.entity.ship.abilities.Paddleable;
import com.talhanation.smallships.world.entity.ship.abilities.Sailable;
import dev.arandu.culturalships.CulturalShipsMod;
import dev.arandu.culturalships.entity.CulturalShipEntity;
import dev.arandu.culturalships.registry.Civilization;
import dev.arandu.culturalships.registry.CulturalShipCatalog;
import dev.arandu.culturalships.registry.CulturalShipDefinition;
import dev.arandu.culturalships.registry.CulturalShipRegistry;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.vehicle.Boat;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.event.server.ServerStartedEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.List;
import java.util.Locale;

/**
 * Operational and verification commands (`/culturalships`) for in-world inspection and self-checks.
 */
public final class CulturalShipsCommands {
    private CulturalShipsCommands() {
    }

    @SubscribeEvent
    public static void onRegisterCommands(RegisterCommandsEvent event) {
        register(event.getDispatcher());
    }

    @SubscribeEvent
    public static void onServerStarted(ServerStartedEvent event) {
        if (Boolean.getBoolean("culturalships.autocheck")) {
            try {
                runSelfCheck(event.getServer().createCommandSourceStack());
            } finally {
                event.getServer().halt(false);
            }
        }
    }

    private static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(
            Commands.literal("culturalships")
                .requires(src -> src.hasPermission(2))
                .then(Commands.literal("selfcheck").executes(ctx -> runSelfCheck(ctx.getSource())))
                .then(
                    Commands.literal("spawn_fleet")
                        .then(
                            Commands.argument("scope", StringArgumentType.word())
                                .executes(ctx -> spawnFleet(ctx.getSource(), StringArgumentType.getString(ctx, "scope")))
                        )
                        .executes(ctx -> spawnFleet(ctx.getSource(), "all"))
                )
        );
    }

    public static int runSelfCheck(CommandSourceStack source) {
        ServerLevel level = source.getLevel();
        Vec3 origin = source.getPosition();
        int checked = 0;
        int wiredModels = CulturalShipRegistry.registeredShipTypes().size();

        for (CulturalShipDefinition def : CulturalShipCatalog.custom()) {
            ResourceLocation id = new ResourceLocation(CulturalShipCatalog.MOD_ID, def.id());
            if (!CulturalShipRegistry.registeredShipTypes().containsKey(def.id())) {
                continue;
            }
            ShipType shipType = ShipRegistry.get(id);
            if (shipType == null) {
                throw new IllegalStateException("Missing ShipRegistry entry for " + id);
            }
            if (DockyardRecipeManager.get(shipType).getBuildCost() <= 0) {
                throw new IllegalStateException("Invalid DockyardRecipe cost for " + id);
            }

            Ship spawned = shipType.summon(level, origin.x + (checked * 6.0), origin.y + 1.0, origin.z);
            if (!(spawned instanceof CulturalShipEntity ship)) {
                throw new IllegalStateException("Unexpected entity class from factory: " + id);
            }
            ship.setVariant(Boat.Type.OAK);
            ship.setItem(0, new ItemStack(Items.OAK_PLANKS, 8));
            level.addFreshEntity(ship);
            ship.tick();

            CompoundTag saved = new CompoundTag();
            ship.saveWithoutId(saved);
            Ship reloaded = shipType.summon(level, origin.x + (checked * 6.0), origin.y + 1.0, origin.z + 2.0);
            reloaded.load(saved);
            if (reloaded instanceof ContainerShip cShip && cShip.getItem(0).getCount() != 8) {
                throw new IllegalStateException("NBT container roundtrip failed on " + id);
            }
            if (def.propulsion().hasOars() && !(ship instanceof Paddleable && ship.getOarFactor() > 0.5F)) {
                throw new IllegalStateException("Oar contract failed on " + id);
            }
            if (def.propulsion().hasSails() && !(ship instanceof Sailable)) {
                throw new IllegalStateException("Sail contract failed on " + id);
            }

            ship.discard();
            reloaded.discard();
            checked++;
        }

        CulturalShipsMod.LOGGER.info("[SELFCHECK] PASS verified {} live Cultural Ships entities (registered={}).", checked, wiredModels);
        final int finalChecked = checked;
        source.sendSuccess(() -> Component.literal("CulturalShips selfcheck PASS: verified " + finalChecked + " registered ship entities."), true);
        return checked;
    }

    private static int spawnFleet(CommandSourceStack source, String scope) {
        ServerLevel level = source.getLevel();
        Vec3 base = source.getPosition();
        String norm = scope.toLowerCase(Locale.ROOT);

        List<CulturalShipDefinition> list;
        if ("all".equals(norm)) {
            list = List.copyOf(CulturalShipCatalog.all());
        } else {
            Civilization civ = Civilization.valueOf(norm.toUpperCase(Locale.ROOT));
            list = CulturalShipCatalog.byCivilization(civ);
        }

        int count = 0;
        double zCursor = base.z;
        for (CulturalShipDefinition def : list) {
            if (def.isCustom() && !CulturalShipRegistry.registeredShipTypes().containsKey(def.id())) {
                continue;
            }
            ShipType shipType = ShipRegistry.get(def.targetEntityId());
            if (shipType == null) {
                continue;
            }
            double spacing = def.isCustom() ? Math.max(5.5, def.targetWidthBlocks() + 3.0) : 9.0;
            Ship ship = shipType.summon(level, base.x, Math.floor(base.y), zCursor);
            if (ship != null) {
                ship.setVariant(Boat.Type.OAK);
                ship.setYRot(-90.0F);
                if (ship instanceof Sailable sailable) {
                    sailable.setSailState((byte) 4);
                }
                level.addFreshEntity(ship);
                count++;
                zCursor += spacing;
            }
        }

        final int spawned = count;
        source.sendSuccess(() -> Component.literal("Spawned " + spawned + " Cultural Ships fleet vessels for scope=" + norm), true);
        return count;
    }
}
