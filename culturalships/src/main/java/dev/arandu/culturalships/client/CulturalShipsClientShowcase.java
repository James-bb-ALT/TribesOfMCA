package dev.arandu.culturalships.client;

import com.talhanation.smallships.api.ShipRegistry;
import com.talhanation.smallships.api.ShipType;
import com.talhanation.smallships.world.block.ModBlocks;
import com.talhanation.smallships.world.entity.ship.Ship;
import com.talhanation.smallships.world.entity.ship.abilities.Sailable;
import dev.arandu.culturalships.CulturalShipsMod;
import dev.arandu.culturalships.ai.control.ShipControlAdapter;
import dev.arandu.culturalships.ai.model.NavalMissionType;
import dev.arandu.culturalships.ai.model.NavigationClass;
import dev.arandu.culturalships.ai.navigation.NavalBerth;
import dev.arandu.culturalships.ai.strategy.NavalSettlementRecord;
import dev.arandu.culturalships.ai.strategy.NavalVesselRecord;
import dev.arandu.culturalships.ai.world.NavalSimulationManager;
import dev.arandu.culturalships.ai.world.NavalSimulationSavedData;
import dev.arandu.culturalships.registry.Civilization;
import dev.arandu.culturalships.registry.CulturalShipCatalog;
import dev.arandu.culturalships.registry.CulturalShipDefinition;
import com.mojang.blaze3d.platform.NativeImage;
import net.minecraft.Util;
import net.minecraft.client.CameraType;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Screenshot;
import org.lwjgl.glfw.GLFW;
import net.minecraft.client.gui.screens.AccessibilityOnboardingScreen;
import net.minecraft.client.gui.screens.PauseScreen;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.entity.vehicle.Boat;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BarrelBlockEntity;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.ScreenEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.io.File;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * Opt-in client showcase harness (enabled only when `-Dculturalships.showcase=...` is passed)
 * for automated real in-game visual inspection and screenshot capture.
 */
public final class CulturalShipsClientShowcase {
    private static final String MODE = System.getProperty("culturalships.showcase", "");
    private static boolean worldLoadTriggered;
    private static int tickCounter;
    private static int stepIndex;
    private static int soloIndex;
    private static final List<Entity> spawnedEntities = new ArrayList<>();

    private CulturalShipsClientShowcase() {
    }

    private static boolean isActive() {
        return !MODE.isBlank();
    }

    @SubscribeEvent
    public static void onScreenOpen(ScreenEvent.Opening event) {
        if (!isActive() || worldLoadTriggered) {
            return;
        }
        CulturalShipsMod.LOGGER.info("Showcase saw screen opening: {}", event.getScreen().getClass().getName());
        if (event.getScreen() instanceof AccessibilityOnboardingScreen) {
            event.setNewScreen(new TitleScreen());
            return;
        }
        if (event.getScreen() instanceof TitleScreen titleScreen) {
            worldLoadTriggered = true;
            Minecraft mc = Minecraft.getInstance();
            CulturalShipsMod.LOGGER.info("Showcase auto-loading world culturalships_ocean...");
            mc.tell(() -> mc.createWorldOpenFlows().loadLevel(titleScreen, "culturalships_ocean"));
        }
    }

    @SubscribeEvent
    public static void onClientTick(TickEvent.ClientTickEvent event) {
        if (!isActive() || event.phase != TickEvent.Phase.END) {
            return;
        }
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.level == null || !mc.hasSingleplayerServer()) {
            return;
        }
        MinecraftServer server = mc.getSingleplayerServer();
        if (server == null) {
            return;
        }
        if (mc.screen instanceof PauseScreen) {
            mc.setScreen(null);
        }

        tickCounter++;
        mc.options.hideGui = true;
        mc.options.setCameraType(CameraType.FIRST_PERSON);
        mc.options.renderDistance().set(16);

        if ("full".equalsIgnoreCase(MODE) || "solo".equalsIgnoreCase(MODE) || "rework_verify".equalsIgnoreCase(MODE) || "all_angles".equalsIgnoreCase(MODE)) {
            if (("rework_verify".equalsIgnoreCase(MODE) || "all_angles".equalsIgnoreCase(MODE)) && tickCounter == 5) {
                mc.options.fov().set(62);
                long win = mc.getWindow().getWindow();
                GLFW.glfwSetWindowAttrib(win, GLFW.GLFW_DECORATED, GLFW.GLFW_FALSE);
                GLFW.glfwSetWindowPos(win, 0, 0);
                GLFW.glfwSetWindowSize(win, 1920, 1080);
            }
            // Keep showcase sails unfurled client-side (unless testing furled sail state 0 explicitly)
            for (Entity entity : mc.level.entitiesForRendering()) {
                if (entity instanceof Ship ship && entity instanceof Sailable) {
                    if ((!"rework_verify".equalsIgnoreCase(MODE) && !"all_angles".equalsIgnoreCase(MODE)) || !Boolean.TRUE.equals(keepFurledSails)) {
                        ship.getEntityData().set(Ship.SAIL_STATE, (byte) 4);
                    }
                    ResourceLocation key = net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(ship.getType());
                    if (key != null && (key.getPath().contains("nordic") || key.getPath().contains("drakkar"))) {
                        ship.getEntityData().set(Ship.SAIL_COLOR, "red");
                    }
                }
            }
        }

        if ("prototype".equalsIgnoreCase(MODE)) {
            runPrototypeScript(mc, server);
        } else if ("full".equalsIgnoreCase(MODE)) {
            runFullCatalogScript(mc, server);
        } else if ("solo".equalsIgnoreCase(MODE)) {
            runSoloCatalogScript(mc, server);
        } else if ("naval_ai".equalsIgnoreCase(MODE)) {
            runNavalAiShowcaseScript(mc, server);
        } else if ("rework_verify".equalsIgnoreCase(MODE)) {
            runReworkVerifyScript(mc, server);
        } else if ("all_angles".equalsIgnoreCase(MODE)) {
            runAllAnglesScript(mc, server);
        }
    }

    private static boolean keepFurledSails;

    private static final Map<String, Ship> NAVAL_SHOWCASE_SHIPS = new LinkedHashMap<>();
    private static final Map<String, double[]> NAVAL_INITIAL_POS = new LinkedHashMap<>();
    private static final Map<String, Double> NAVAL_MAX_DISPLACEMENT = new LinkedHashMap<>();

    private static void runNavalAiShowcaseScript(Minecraft mc, MinecraftServer server) {
        if (tickCounter == 40) {
            server.execute(() -> {
                ServerLevel level = server.overworld();
                level.setDayTime(4800);
                NavalSimulationManager.setExternalSteppingOnly(false);
                NavalSimulationManager.resetCounters();
                NavalSimulationSavedData data = NavalSimulationManager.data(level);
                data.vessels().clear();
                data.settlements().clear();
                data.docking().clear();
                data.fishing().clear();
                data.fleets().clear();
                data.diplomacy().clearLocalState();
                clearEntities(level);
                NAVAL_SHOWCASE_SHIPS.clear();
                NAVAL_INITIAL_POS.clear();
                NAVAL_MAX_DISPLACEMENT.clear();

                seaLevelY = findSeaSurfaceY(level, 8, 0);
                int waterY = (int) Math.floor(seaLevelY) - 1;
                double surfaceY = seaLevelY + 0.05;

                // Ensure water grid across scenic bay is fresh
                for (int x = -18; x <= 140; x++) {
                    for (int z = -42; z <= 68; z++) {
                        for (int y = waterY - 3; y <= waterY; y++) {
                            level.setBlock(new BlockPos(x, y, z), Blocks.WATER.defaultBlockState(), 2);
                        }
                        for (int y = waterY + 1; y <= waterY + 18; y++) {
                            level.setBlock(new BlockPos(x, y, z), Blocks.AIR.defaultBlockState(), 2);
                        }
                    }
                }

                // Scenic West Village Harbor, East Trade Post, Low Arch Bridge & Mid-Bay Island
                buildPier(level, -4, waterY, 0);
                buildPier(level, -4, waterY, 14);
                buildPier(level, -4, waterY, -16);
                buildPier(level, 92, waterY, 4);
                buildPier(level, 126, waterY, 56);
                buildArchBridge(level, 40, waterY, -34, -22);
                buildScenicIsland(level, 58, waterY, 22);

                BlockPos westBarrel = new BlockPos(-4, waterY + 2, 12);
                BlockPos eastBarrel = new BlockPos(92, waterY + 2, 4);
                placeBarrelStock(level, westBarrel, Items.COCOA_BEANS, 32);
                placeBarrelStock(level, eastBarrel, Items.TERRACOTTA, 32);

                long now = level.getGameTime();
                NavalSettlementRecord guaraniHome = new NavalSettlementRecord("sc_guarani", "guarani", null,
                    new BlockPos(-3, waterY + 2, -16), new BlockPos(4, waterY, -16), null, true, NavigationClass.RIVER, 8);
                NavalSettlementRecord mayaHome = new NavalSettlementRecord("sc_maya", "maya", null,
                    new BlockPos(-2, waterY + 2, 12), new BlockPos(8, waterY, 10), westBarrel, true, NavigationClass.COASTAL, 12);
                NavalSettlementRecord haudHome = new NavalSettlementRecord("sc_haud", "haudenosaunee", null,
                    new BlockPos(-3, waterY + 2, -2), new BlockPos(5, waterY, -4), null, true, NavigationClass.RIVER, 8);
                NavalSettlementRecord hausaEast = new NavalSettlementRecord("sc_hausa", "hausa", null,
                    new BlockPos(90, waterY + 2, 4), new BlockPos(80, waterY, 2), eastBarrel, true, NavigationClass.RIVER, 12);
                NavalSettlementRecord nordicHome = new NavalSettlementRecord("sc_nordic", "nordic", null,
                    new BlockPos(6, waterY + 2, -28), new BlockPos(14, waterY, -28), null, true, NavigationClass.OPEN_OCEAN, 14);
                NavalSettlementRecord pirateCove = new NavalSettlementRecord("sc_pirate", "pirate", null,
                    new BlockPos(124, waterY + 2, 56), new BlockPos(116, waterY, 54), null, true, NavigationClass.OPEN_OCEAN, 10);

                data.registerSettlement(guaraniHome);
                data.registerSettlement(mayaHome);
                data.registerSettlement(haudHome);
                data.registerSettlement(hausaEast);
                data.registerSettlement(nordicHome);
                data.registerSettlement(pirateCove);

                data.docking().registerBerth(new NavalBerth("sc_b_west", "sc_maya", NavalBerth.BerthKind.PIER,
                    new BlockPos(6, waterY, 2), new BlockPos(-1, waterY, 2), westBarrel, -90.0F, 20.0, 5.0, 2, 1, EnumSet.allOf(NavigationClass.class)));
                data.docking().registerBerth(new NavalBerth("sc_b_east", "sc_hausa", NavalBerth.BerthKind.PIER,
                    new BlockPos(86, waterY, 4), new BlockPos(91, waterY, 4), eastBarrel, 90.0F, 20.0, 5.0, 2, 1, EnumSet.allOf(NavigationClass.class)));

                guaraniHome.knowledge().learnFishingGround(new BlockPos(44, waterY, -16));
                mayaHome.knowledge().learnSettlement("sc_hausa", "hausa", hausaEast.harborWaterPos(), now);
                hausaEast.knowledge().learnSettlement("sc_maya", "maya", mayaHome.harborWaterPos(), now);

                var graph = NavalSimulationManager.graph(level);
                graph.clearCache();
                if (graph.grid() instanceof dev.arandu.culturalships.ai.navigation.ServerLevelWaterGridView sgv) {
                    sgv.invalidateArea(-24, -48, 148, 72);
                }

                spawnShowcaseCrew(level, guaraniHome, 5);
                spawnShowcaseCrew(level, haudHome, 5);
                spawnShowcaseCrew(level, mayaHome, 9);
                spawnShowcaseCrew(level, hausaEast, 6);
                spawnShowcaseCrew(level, nordicHome, 6);
                spawnShowcaseCrew(level, pirateCove, 5);

                Ship guaraniShip = spawnShip(level, "culturalships:guarani_igara_small", 4.0, surfaceY, -16.0, Boat.Type.JUNGLE, -90.0F, false);
                Ship haudShip = spawnShip(level, "culturalships:haudenosaunee_travel_canoe", 5.0, surfaceY, -4.0, Boat.Type.BIRCH, -90.0F, false);
                Ship mayaConvoy = spawnShip(level, "culturalships:maya_covered_merchant_canoe", 8.0, surfaceY, 10.0, Boat.Type.ACACIA, -90.0F, false);
                Ship nordicEscort = spawnShip(level, "culturalships:nordic_knarr", 6.0, surfaceY, 18.0, Boat.Type.SPRUCE, -90.0F, false);
                Ship hausaShip = spawnShip(level, "culturalships:hausa_river_merchant", 80.0, surfaceY, 2.0, Boat.Type.DARK_OAK, 90.0F, false);
                Ship nordicExplorer = spawnShip(level, "culturalships:nordic_longship", 14.0, surfaceY, -28.0, Boat.Type.SPRUCE, -90.0F, false);
                Ship pirateSloop = spawnShip(level, "culturalships:pirate_sloop", 116.0, surfaceY, 54.0, Boat.Type.DARK_OAK, 125.0F, false);

                if (nordicEscort != null) nordicEscort.setData(Ship.SAIL_COLOR, "red");
                if (nordicExplorer != null) nordicExplorer.setData(Ship.SAIL_COLOR, "red");
                if (pirateSloop != null) pirateSloop.setData(Ship.SAIL_COLOR, "black");

                launchShowcaseVessel(level, data, graph, "guarani", guaraniShip, "guarani", guaraniHome, NavalMissionType.FISHING, new BlockPos(44, waterY, -16), now);
                launchShowcaseVessel(level, data, graph, "haudenosaunee", haudShip, "haudenosaunee", haudHome, NavalMissionType.PASSENGER_TRANSPORT, new BlockPos(84, waterY, -4), now);
                launchShowcaseVessel(level, data, graph, "hausa", hausaShip, "hausa", hausaEast, NavalMissionType.RIVER_TRADE, mayaHome.harborWaterPos(), now);
                launchShowcaseVessel(level, data, graph, "nordic", nordicExplorer, "nordic", nordicHome, NavalMissionType.EXPLORATION, new BlockPos(96, waterY, -28), now);
                launchShowcaseVessel(level, data, graph, "pirate", pirateSloop, "pirate", pirateCove, NavalMissionType.PIRATE_CRUISE, new BlockPos(42, waterY, 10), now);

                if (mayaConvoy != null && nordicEscort != null) {
                    NavalVesselRecord mRec = new NavalVesselRecord(mayaConvoy.getUUID(), "culturalships:maya_covered_merchant_canoe",
                        "maya", "maya", mayaHome.settlementId(), mayaConvoy.getX(), surfaceY, mayaConvoy.getZ());
                    NavalVesselRecord eRec = new NavalVesselRecord(nordicEscort.getUUID(), "culturalships:nordic_knarr",
                        "nordic", "maya", mayaHome.settlementId(), nordicEscort.getX(), surfaceY, nordicEscort.getZ());
                    data.registerVessel(mRec);
                    data.registerVessel(eRec);
                    NavalSimulationManager.launchEscortedConvoy(level, data, graph, mRec, eRec, mayaHome, hausaEast, now);
                    NAVAL_SHOWCASE_SHIPS.put("maya_convoy", mayaConvoy);
                    NAVAL_SHOWCASE_SHIPS.put("nordic_escort", nordicEscort);
                    NAVAL_INITIAL_POS.put("maya_convoy", new double[]{mayaConvoy.getX(), mayaConvoy.getZ()});
                    NAVAL_INITIAL_POS.put("nordic_escort", new double[]{nordicEscort.getX(), nordicEscort.getZ()});
                }

                movePlayerLookingAt(server, -10.0, seaLevelY + 9.0, 16.0, 18.0, seaLevelY + 1.0, 0.0);
            });
        }
        if (tickCounter > 42 && !NAVAL_SHOWCASE_SHIPS.isEmpty()) {
            for (var entry : NAVAL_SHOWCASE_SHIPS.entrySet()) {
                Ship s = entry.getValue();
                double[] p0 = NAVAL_INITIAL_POS.get(entry.getKey());
                if (s != null && p0 != null) {
                    double d = Math.hypot(s.getX() - p0[0], s.getZ() - p0[1]);
                    NAVAL_MAX_DISPLACEMENT.merge(entry.getKey(), d, Math::max);
                }
            }
        }
        if (tickCounter == 70) {
            grab(mc, "naval_ai_01_harbor_launch.png");
            server.execute(() -> {
                Ship convoy = NAVAL_SHOWCASE_SHIPS.get("maya_convoy");
                double tx = convoy != null ? convoy.getX() + 6.0 : 40.0;
                double tz = convoy != null ? convoy.getZ() : 4.0;
                movePlayerLookingAt(server, tx + 22.0, seaLevelY + 9.0, tz + 18.0, tx, seaLevelY + 1.5, tz - 4.0);
            });
        } else if (tickCounter == 145) {
            grab(mc, "naval_ai_02_convoy_sailing.png");
            server.execute(() -> {
                Ship g = NAVAL_SHOWCASE_SHIPS.get("guarani");
                double gx = g != null ? g.getX() : 30.0;
                double gz = g != null ? g.getZ() : -16.0;
                movePlayerLookingAt(server, gx + 7.5, seaLevelY + 4.0, gz - 7.5, gx, seaLevelY + 0.8, gz);
            });
        } else if (tickCounter == 215) {
            grab(mc, "naval_ai_03_guarani_fishing.png");
            server.execute(() -> {
                Ship p = NAVAL_SHOWCASE_SHIPS.get("pirate");
                Ship e = NAVAL_SHOWCASE_SHIPS.get("nordic_escort");
                double tx = (p != null && e != null) ? (p.getX() + e.getX()) * 0.5 : 52.0;
                double tz = (p != null && e != null) ? (p.getZ() + e.getZ()) * 0.5 : 14.0;
                movePlayerLookingAt(server, tx - 14.0, seaLevelY + 9.5, tz + 20.0, tx, seaLevelY + 1.5, tz);
            });
        } else if (tickCounter == 280) {
            grab(mc, "naval_ai_04_encounter_escort.png");
            server.execute(() -> {
                Ship n = NAVAL_SHOWCASE_SHIPS.get("nordic");
                double nx = n != null ? n.getX() : 78.0;
                double nz = n != null ? n.getZ() : -26.0;
                movePlayerLookingAt(server, nx + 16.0, seaLevelY + 8.5, nz - 14.0, nx, seaLevelY + 2.0, nz + 2.0);
            });
        } else if (tickCounter == 345) {
            grab(mc, "naval_ai_05_nordic_docking.png");
            server.execute(() -> movePlayerLookingAt(server, 45.0, seaLevelY + 30.0, 42.0, 45.0, seaLevelY, 0.0));
        } else if (tickCounter == 405) {
            grab(mc, "naval_ai_06_aerial_traffic.png");
        } else if (tickCounter == 435) {
            server.execute(() -> {
                double maxMoved = 0.0;
                StringBuilder summary = new StringBuilder();
                for (var entry : NAVAL_SHOWCASE_SHIPS.entrySet()) {
                    Ship s = entry.getValue();
                    double[] p0 = NAVAL_INITIAL_POS.get(entry.getKey());
                    if (s != null && p0 != null) {
                        double endD = Math.hypot(s.getX() - p0[0], s.getZ() - p0[1]);
                        double peakD = NAVAL_MAX_DISPLACEMENT.getOrDefault(entry.getKey(), endD);
                        maxMoved = Math.max(maxMoved, peakD);
                        summary.append(entry.getKey()).append("=").append(String.format("%.1f(pk %.1f)b", endD, peakD)).append(" ");
                    }
                }
                CulturalShipsMod.LOGGER.info("[NAVAL_AI_SHOWCASE_PASS] maxMoved={}m details=[{}]",
                    String.format("%.1f", maxMoved), summary.toString().trim());
                if (maxMoved < 10.0) {
                    throw new AssertionError("Naval AI showcase ships did not visibly sail far enough: maxMoved=" + maxMoved);
                }
                clearEntities(server.overworld());
                NavalSimulationManager.data(server.overworld()).vessels().clear();
                NavalSimulationManager.data(server.overworld()).settlements().clear();
                mc.stop();
            });
        }
    }

    private static void launchShowcaseVessel(
        ServerLevel level,
        NavalSimulationSavedData data,
        dev.arandu.culturalships.ai.navigation.WaterNavigationGraph graph,
        String key,
        Ship ship,
        String civ,
        NavalSettlementRecord home,
        NavalMissionType mission,
        BlockPos dest,
        long now
    ) {
        if (ship == null) {
            return;
        }
        String entityKey = net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(ship.getType()).toString();
        NavalVesselRecord rec = new NavalVesselRecord(ship.getUUID(), entityKey, civ, civ,
            home.settlementId(), ship.getX(), ship.getY(), ship.getZ());
        data.registerVessel(rec);
        boolean ok = NavalSimulationManager.startMissionForVessel(level, data, graph, rec, ship, home, mission, dest, now);
        CulturalShipsMod.LOGGER.info("[NAVAL_SHOWCASE_LAUNCH] {} mission={} started={} route={}",
            key, mission, ok, rec.plannedRoute());
        NAVAL_SHOWCASE_SHIPS.put(key, ship);
        NAVAL_INITIAL_POS.put(key, new double[]{ship.getX(), ship.getZ()});
    }

    private static void spawnShowcaseCrew(ServerLevel level, NavalSettlementRecord home, int count) {
        for (int i = 0; i < count; i++) {
            Villager v = EntityType.VILLAGER.create(level);
            if (v != null) {
                v.moveTo(home.centerPos().getX() + 0.5 + (i % 2), home.centerPos().getY(), home.centerPos().getZ() + 0.5, 0.0F, 0.0F);
                v.getPersistentData().putString(dev.arandu.culturalships.ai.control.NavalNpcTags.HOME_SETTLEMENT_KEY, home.settlementId());
                level.addFreshEntity(v);
                spawnedEntities.add(v);
            }
        }
    }

    private static void placeBarrelStock(ServerLevel level, BlockPos pos, net.minecraft.world.item.Item item, int count) {
        level.setBlock(pos, Blocks.BARREL.defaultBlockState(), 3);
        if (level.getBlockEntity(pos) instanceof BarrelBlockEntity barrel) {
            barrel.setItem(0, new ItemStack(item, count));
            barrel.setChanged();
        }
    }

    private static void buildArchBridge(ServerLevel level, int cx, int waterY, int zMin, int zMax) {
        for (int x = cx - 2; x <= cx + 2; x++) {
            for (int z = zMin; z <= zMax; z++) {
                boolean pier = (z == zMin || z == zMax);
                if (pier) {
                    for (int y = waterY - 2; y <= waterY + 4; y++) {
                        level.setBlock(new BlockPos(x, y, z), Blocks.COBBLESTONE.defaultBlockState(), 2);
                    }
                }
                level.setBlock(new BlockPos(x, waterY + 5, z), Blocks.STONE_BRICK_SLAB.defaultBlockState(), 2);
            }
        }
    }

    private static void buildScenicIsland(ServerLevel level, int cx, int waterY, int cz) {
        for (int dx = -4; dx <= 4; dx++) {
            for (int dz = -4; dz <= 4; dz++) {
                double r = Math.hypot(dx, dz);
                if (r <= 4.2) {
                    level.setBlock(new BlockPos(cx + dx, waterY, cz + dz), Blocks.SAND.defaultBlockState(), 2);
                    if (r <= 2.6) {
                        level.setBlock(new BlockPos(cx + dx, waterY + 1, cz + dz), Blocks.GRASS_BLOCK.defaultBlockState(), 2);
                    }
                }
            }
        }
        level.setBlock(new BlockPos(cx, waterY + 2, cz), Blocks.TORCH.defaultBlockState(), 2);
    }

    private static void movePlayerLookingAt(MinecraftServer server, double camX, double camY, double camZ, double tgtX, double tgtY, double tgtZ) {
        double dx = tgtX - camX;
        double dy = tgtY - camY;
        double dz = tgtZ - camZ;
        float yaw = (float) Math.toDegrees(Math.atan2(-dx, dz));
        double horiz = Math.max(0.01, Math.hypot(dx, dz));
        float pitch = (float) Math.toDegrees(-Math.atan2(dy, horiz));
        movePlayer(server, camX, camY, camZ, yaw, pitch);
    }

    private static double seaLevelY = -1.0;

    private static double findSeaSurfaceY(ServerLevel level, int x, int z) {
        for (int y = 128; y >= -64; y--) {
            BlockPos pos = new BlockPos(x, y, z);
            if (!level.getFluidState(pos).isEmpty() && level.getBlockState(pos.above()).isAir()) {
                return y + 1.0;
            }
        }
        return 63.0;
    }

    private static void runPrototypeScript(Minecraft mc, MinecraftServer server) {
        if (tickCounter == 40) {
            server.execute(() -> {
                ServerLevel level = server.overworld();
                ServerPlayer sp = server.getPlayerList().getPlayers().isEmpty() ? null : server.getPlayerList().getPlayers().get(0);
                level.setDayTime(5500);
                clearEntities(level);
                seaLevelY = findSeaSurfaceY(level, 8, 0);
                buildPier(level, 0, (int) Math.floor(seaLevelY) - 1, 0);
                Ship s1 = spawnShip(level, "culturalships:guarani_igara_small", 6.5, seaLevelY + 0.05, 1.5, Boat.Type.OAK, -90.0F, false);
                Ship s2 = spawnShip(level, "culturalships:guarani_igara_small", 6.5, seaLevelY + 0.05, -2.5, Boat.Type.SPRUCE, -90.0F, false);
                if (s1 != null) {
                    seatVillager(level, s1);
                }
                if (sp != null) {
                    sp.setGameMode(GameType.CREATIVE);
                    sp.getAbilities().flying = true;
                    sp.onUpdateAbilities();
                    sp.teleportTo(level, 11.2, seaLevelY + 1.9, 5.2, 138.0F, 17.0F);
                }
            });
        } else if (tickCounter == 100) {
            grab(mc, "proto_01_guarani_small_quarter.png");
            server.execute(() -> movePlayer(server, 6.5, seaLevelY + 3.4, -4.8, 0.0F, 34.0F));
        } else if (tickCounter == 130) {
            grab(mc, "proto_02_guarani_small_top_profile.png");
            server.execute(() -> movePlayer(server, 1.2, seaLevelY + 1.7, 5.5, 138.0F, 14.0F));
        } else if (tickCounter == 160) {
            grab(mc, "proto_03_guarani_small_dockyard.png");
        } else if (tickCounter == 180) {
            mc.stop();
        }
    }

    private static void runFullCatalogScript(Minecraft mc, MinecraftServer server) {
        if (tickCounter == 40) {
            server.execute(() -> {
                ServerLevel level = server.overworld();
                level.setDayTime(5500);
                clearEntities(level);
                seaLevelY = findSeaSurfaceY(level, 8, 0);
                buildPier(level, -10, (int) Math.floor(seaLevelY) - 1, 0);
            });
            stepIndex = 0;
        }

        Civilization[] civs = Civilization.values();
        int stepPeriod = 90;
        int startTick = 60 + stepIndex * stepPeriod;

        if (stepIndex < civs.length) {
            Civilization civ = civs[stepIndex];
            if (tickCounter == startTick) {
                server.execute(() -> {
                    ServerLevel level = server.overworld();
                    clearEntities(level);
                    spawnCivilizationRow(level, civ, 8.0, seaLevelY + 0.05, -14.0);
                    double zCenter = -14.0 + Math.max(3.5, (CulturalShipCatalog.byCivilization(civ).size() - 1) * 4.2);
                    double dist = (civ == Civilization.NORDIC || civ == Civilization.PIRATE) ? 26.0 : 11.5;
                    double height = (civ == Civilization.NORDIC || civ == Civilization.PIRATE) ? seaLevelY + 9.0 : seaLevelY + 3.8;
                    movePlayer(server, 8.0 + dist, height, zCenter + dist * 0.55, 118.0F, 17.0F);
                });
            } else if (tickCounter == startTick + 35) {
                grab(mc, "civ_" + civ.id() + "_fleet.png");
                server.execute(() -> {
                    double zCenter = -14.0 + Math.max(3.5, (CulturalShipCatalog.byCivilization(civ).size() - 1) * 4.2);
                    double dist = (civ == Civilization.NORDIC || civ == Civilization.PIRATE) ? 22.0 : 10.5;
                    double height = (civ == Civilization.NORDIC || civ == Civilization.PIRATE) ? seaLevelY + 11.0 : seaLevelY + 4.8;
                    movePlayer(server, 8.0 - dist * 0.4, height, zCenter - dist * 0.75, -24.0F, 21.0F);
                });
            } else if (tickCounter == startTick + 65) {
                grab(mc, "civ_" + civ.id() + "_reverse.png");
                stepIndex++;
            }
            return;
        }

        int harborTick = 60 + civs.length * stepPeriod;
        if (tickCounter == harborTick) {
            server.execute(() -> {
                ServerLevel level = server.overworld();
                clearEntities(level);
                List<CulturalShipDefinition> smallTier = new ArrayList<>();
                List<CulturalShipDefinition> mediumTier = new ArrayList<>();
                List<CulturalShipDefinition> capitalTier = new ArrayList<>();
                for (CulturalShipDefinition def : CulturalShipCatalog.all()) {
                    if (!def.isCustom() || def.targetLengthBlocks() >= 10.5) {
                        capitalTier.add(def);
                    } else if (def.targetLengthBlocks() <= 6.0 && def.propulsion() == dev.arandu.culturalships.registry.PropulsionKind.OAR) {
                        smallTier.add(def);
                    } else {
                        mediumTier.add(def);
                    }
                }
                spawnHarborTier(level, smallTier, 32.0, 5.4);
                spawnHarborTier(level, mediumTier, 20.0, 8.4);
                spawnHarborTier(level, capitalTier, 4.0, 12.5);
                movePlayer(server, 52.0, seaLevelY + 13.5, 0.0, 90.0F, 21.0F);
            });
            soloIndex = 0;
        } else if (tickCounter == harborTick + 45) {
            grab(mc, "harbor_26_overview.png");
            server.execute(() -> movePlayer(server, 26.0, seaLevelY + 6.5, -36.0, -14.0F, 14.0F));
        } else if (tickCounter == harborTick + 75) {
            grab(mc, "harbor_26_bow_perspective.png");
        } else {
            int soloBaseTick = harborTick + 100;
            if (tickCounter >= soloBaseTick) {
                stepSoloCapture(mc, server, soloBaseTick);
            }
        }
    }

    private static void runSoloCatalogScript(Minecraft mc, MinecraftServer server) {
        if (tickCounter == 40) {
            server.execute(() -> {
                ServerLevel level = server.overworld();
                level.setDayTime(5500);
                clearEntities(level);
                seaLevelY = findSeaSurfaceY(level, 8, 0);
            });
            soloIndex = 0;
        }
        if (tickCounter >= 60) {
            stepSoloCapture(mc, server, 60);
        }
    }

    private static void stepSoloCapture(Minecraft mc, MinecraftServer server, int baseTick) {
        List<CulturalShipDefinition> all = new ArrayList<>(CulturalShipCatalog.all());
        int period = 24;
        if (soloIndex >= all.size()) {
            if (tickCounter == baseTick + all.size() * period + 10) {
                mc.stop();
            }
            return;
        }
        int start = baseTick + soloIndex * period;
        CulturalShipDefinition def = all.get(soloIndex);
        if (tickCounter == start) {
            server.execute(() -> {
                ServerLevel level = server.overworld();
                clearEntities(level);
                Ship s = spawnShip(level, def.targetEntityId().toString(), 42.0, seaLevelY + 0.05, 0.0, Boat.Type.OAK, -90.0F, true);
                if (s != null && (def.seatCount() > 0 || !def.isCustom())) {
                    seatVillager(level, s);
                }
                double effLen = def.isCustom() ? def.targetLengthBlocks() : (def.id().contains("galleon") ? 18.0 : 12.5);
                double effWid = def.isCustom() ? def.targetWidthBlocks() : (def.id().contains("galleon") ? 4.8 : 3.6);
                double sizeScale = Math.max(3.4, Math.max(effLen * 0.50, effWid * 1.4));
                if (def.propulsion().hasSails()) {
                    sizeScale = Math.max(sizeScale, effLen * 0.62);
                }
                double camDist = Math.min(26.0, sizeScale * 1.45 + 2.2);
                double camHeight = seaLevelY + Math.min(12.0, camDist * 0.38 + 1.0);
                movePlayer(server, 42.0 + camDist * 0.85, camHeight, camDist * 0.65, 126.0F, 17.0F);
            });
        } else if (tickCounter == start + 18) {
            grab(mc, "solo_" + def.id() + ".png");
            soloIndex++;
        }
    }

    private static void spawnHarborTier(ServerLevel level, List<CulturalShipDefinition> tier, double rowX, double spacing) {
        double startZ = -((tier.size() - 1) * spacing) / 2.0;
        for (int i = 0; i < tier.size(); i++) {
            CulturalShipDefinition def = tier.get(i);
            Ship s = spawnShip(level, def.targetEntityId().toString(), rowX, seaLevelY + 0.05, startZ + i * spacing, Boat.Type.OAK, -90.0F, true);
            if (s != null && i % 2 == 0) {
                seatVillager(level, s);
            }
        }
    }

    private static void spawnCivilizationRow(ServerLevel level, Civilization civ, double xBase, double y, double zStart) {
        List<CulturalShipDefinition> list = CulturalShipCatalog.byCivilization(civ);
        double z = zStart;
        for (int i = 0; i < list.size(); i++) {
            CulturalShipDefinition def = list.get(i);
            Boat.Type wood = Boat.Type.values()[i % Boat.Type.values().length];
            Ship s = spawnShip(level, def.targetEntityId().toString(), xBase, y, z, Boat.Type.OAK, -90.0F, true);
            if (s != null) {
                seatVillager(level, s);
            }
            if (def.isCustom() && i == 0) {
                // Place alternate wood variant cleanly ahead without overlapping the pier
                spawnShip(level, def.targetEntityId().toString(), xBase - 5.0, y, z, wood == Boat.Type.OAK ? Boat.Type.JUNGLE : wood, -90.0F, false);
            }
            double spacing = Math.max(6.5, (def.isCustom() ? def.targetWidthBlocks() : 5.5) + 4.5);
            z += spacing;
        }
    }

    private static Ship spawnShip(ServerLevel level, String id, double x, double y, double z, Boat.Type wood, float yaw, boolean fullSail) {
        ShipType type = ShipRegistry.get(new ResourceLocation(id));
        if (type == null) {
            return null;
        }
        Ship ship = type.summon(level, x, y, z);
        if (ship == null) {
            return null;
        }
        ship.setVariant(wood);
        ship.setYRot(yaw);
        if (fullSail && ship instanceof Sailable sailable) {
            sailable.setSailState((byte) 4);
            if (id.contains("nordic") || id.contains("drakkar")) {
                ship.setData(Ship.SAIL_COLOR, "red");
            }
        }
        level.addFreshEntity(ship);
        spawnedEntities.add(ship);
        return ship;
    }

    private static void seatVillager(ServerLevel level, Ship ship) {
        Villager v = EntityType.VILLAGER.create(level);
        if (v != null) {
            v.moveTo(ship.getX(), ship.getY() + 0.5, ship.getZ(), ship.getYRot(), 0.0F);
            v.setNoAi(true);
            level.addFreshEntity(v);
            v.startRiding(ship, true);
            spawnedEntities.add(v);
        }
    }

    private static void buildPier(ServerLevel level, int x0, int y, int z0) {
        for (int x = x0 - 4; x <= x0 + 2; x++) {
            for (int z = z0 - 4; z <= z0 + 4; z++) {
                level.setBlock(new BlockPos(x, y, z), Blocks.OAK_PLANKS.defaultBlockState(), 3);
            }
        }
        level.setBlock(new BlockPos(x0 + 1, y + 1, z0), ModBlocks.DOCKYARD.defaultBlockState(), 3);
        level.setBlock(new BlockPos(x0 - 3, y + 1, z0 - 3), Blocks.OAK_FENCE.defaultBlockState(), 3);
        level.setBlock(new BlockPos(x0 - 3, y + 2, z0 - 3), Blocks.LANTERN.defaultBlockState(), 3);
    }

    private static void clearEntities(ServerLevel level) {
        for (Entity e : spawnedEntities) {
            if (!e.isRemoved()) {
                e.discard();
            }
        }
        spawnedEntities.clear();
        net.minecraft.world.phys.AABB seaBounds = new net.minecraft.world.phys.AABB(-256, -64, -256, 256, 256, 256);
        for (Entity e : level.getEntities(null, seaBounds)) {
            if (!(e instanceof ServerPlayer)) {
                e.discard();
            }
        }
    }

    private static void movePlayer(MinecraftServer server, double x, double y, double z, float yaw, float pitch) {
        for (ServerPlayer sp : server.getPlayerList().getPlayers()) {
            sp.setGameMode(GameType.CREATIVE);
            sp.getAbilities().flying = true;
            sp.onUpdateAbilities();
            sp.teleportTo(server.overworld(), x, y, z, yaw, pitch);
        }
    }

    private static void grab(Minecraft mc, String fileName) {
        File dir = new File(mc.gameDirectory, "screenshots");
        if (!dir.exists()) {
            dir.mkdirs();
        }
        Screenshot.grab(mc.gameDirectory, fileName, mc.getMainRenderTarget(), msg ->
            CulturalShipsMod.LOGGER.info("Captured screenshot {}: {}", fileName, msg.getString())
        );
    }

    private static void grabToValidation(Minecraft mc, String relPath) {
        File outFile = new File(mc.gameDirectory, "../../validation/naval_rework/" + relPath);
        if (outFile.getParentFile() != null) {
            outFile.getParentFile().mkdirs();
        }
        com.mojang.blaze3d.systems.RenderSystem.recordRenderCall(() -> {
            NativeImage img = Screenshot.takeScreenshot(mc.getMainRenderTarget());
            Util.ioPool().execute(() -> {
                try {
                    img.writeToFile(outFile);
                    CulturalShipsMod.LOGGER.info("Saved validation screenshot {} ({}x{})", relPath, img.getWidth(), img.getHeight());
                } catch (Exception ex) {
                    CulturalShipsMod.LOGGER.error("Failed saving screenshot {}: {}", relPath, ex.getMessage());
                } finally {
                    img.close();
                }
            });
        });
    }

    private static void seatMultiCrew(ServerLevel level, Ship ship, int desired) {
        for (int i = 0; i < desired; i++) {
            Villager v = EntityType.VILLAGER.create(level);
            if (v != null) {
                v.moveTo(ship.getX(), ship.getY() + 0.5, ship.getZ(), ship.getYRot(), 0.0F);
                v.setNoAi(true);
                level.addFreshEntity(v);
                if (!v.startRiding(ship, true)) {
                    v.discard();
                    break;
                }
                spawnedEntities.add(v);
            }
        }
    }

    private static void runReworkVerifyScript(Minecraft mc, MinecraftServer server) {
        if (tickCounter == 40) {
            server.execute(() -> {
                ServerLevel level = server.overworld();
                level.setDayTime(5500);
                level.setWeatherParameters(60000, 0, false, false);
                clearEntities(level);
                seaLevelY = findSeaSurfaceY(level, 8, 0);
                buildPier(level, -10, (int) Math.floor(seaLevelY) - 1, 0);
                keepFurledSails = false;
            });
            stepIndex = 0;
            soloIndex = 0;
        }

        // Phase 1: All 26 after/solo_<id>.png captures (with crew onboard)
        List<CulturalShipDefinition> all = new ArrayList<>(CulturalShipCatalog.all());
        int soloPeriod = 22;
        int soloBase = 60;
        if (soloIndex < all.size()) {
            int start = soloBase + soloIndex * soloPeriod;
            CulturalShipDefinition def = all.get(soloIndex);
            if (tickCounter == start) {
                server.execute(() -> {
                    ServerLevel level = server.overworld();
                    clearEntities(level);
                    Ship s = spawnShip(level, def.targetEntityId().toString(), 42.0, seaLevelY + 0.05, 0.0, Boat.Type.OAK, -90.0F, true);
                    if (s != null) {
                        int crew = !def.isCustom() ? 2 : Math.min(def.seatCount(), def.targetLengthBlocks() >= 9.0 ? 4 : (def.seatCount() >= 4 ? 3 : 2));
                        seatMultiCrew(level, s, Math.max(1, crew));
                    }
                    double effLen = def.isCustom() ? def.targetLengthBlocks() : (def.id().contains("galleon") ? 18.0 : 12.5);
                    double effWid = def.isCustom() ? def.targetWidthBlocks() : (def.id().contains("galleon") ? 4.8 : 3.6);
                    double sizeScale = Math.max(3.1, Math.max(effLen * 0.48, effWid * 1.35));
                    if (def.propulsion().hasSails()) {
                        sizeScale = Math.max(sizeScale, effLen * 0.60);
                    }
                    double camDist = Math.min(25.0, sizeScale * 1.40 + 2.0);
                    double camHeight = seaLevelY + Math.min(11.5, camDist * 0.36 + 1.0);
                    movePlayer(server, 42.0 + camDist * 0.85, camHeight, camDist * 0.65, 126.0F, 17.0F);
                });
            } else if (tickCounter == start + 16) {
                grabToValidation(mc, "after/solo_" + def.id() + ".png");
                soloIndex++;
            }
            return;
        }

        // Phase 2: 6 civilization fleet fronts + reverses
        Civilization[] civs = Civilization.values();
        int fleetPeriod = 72;
        int fleetBase = soloBase + all.size() * soloPeriod + 15;
        if (stepIndex < civs.length) {
            Civilization civ = civs[stepIndex];
            int startTick = fleetBase + stepIndex * fleetPeriod;
            if (tickCounter == startTick) {
                server.execute(() -> {
                    ServerLevel level = server.overworld();
                    clearEntities(level);
                    spawnCivilizationRow(level, civ, 8.0, seaLevelY + 0.05, -14.0);
                    double zCenter = -14.0 + Math.max(3.5, (CulturalShipCatalog.byCivilization(civ).size() - 1) * 4.2);
                    double dist = (civ == Civilization.NORDIC || civ == Civilization.PIRATE) ? 26.0 : 11.5;
                    double height = (civ == Civilization.NORDIC || civ == Civilization.PIRATE) ? seaLevelY + 9.0 : seaLevelY + 3.8;
                    movePlayer(server, 8.0 + dist, height, zCenter + dist * 0.55, 118.0F, 17.0F);
                });
            } else if (tickCounter == startTick + 28) {
                grabToValidation(mc, "fleet_overviews/civ_" + civ.id() + "_fleet.png");
                server.execute(() -> {
                    double zCenter = -14.0 + Math.max(3.5, (CulturalShipCatalog.byCivilization(civ).size() - 1) * 4.2);
                    double dist = (civ == Civilization.NORDIC || civ == Civilization.PIRATE) ? 22.0 : 10.5;
                    double height = (civ == Civilization.NORDIC || civ == Civilization.PIRATE) ? seaLevelY + 11.0 : seaLevelY + 4.8;
                    movePlayer(server, 8.0 - dist * 0.4, height, zCenter - dist * 0.75, -24.0F, 21.0F);
                });
            } else if (tickCounter == startTick + 54) {
                grabToValidation(mc, "fleet_overviews/civ_" + civ.id() + "_reverse.png");
                stepIndex++;
            }
            return;
        }

        // Phase 3: Harbor 26 overview + dedicated closeups & passenger/underwater checks
        int t0 = fleetBase + civs.length * fleetPeriod + 15;
        if (tickCounter == t0) {
            server.execute(() -> {
                ServerLevel level = server.overworld();
                clearEntities(level);
                List<CulturalShipDefinition> smallTier = new ArrayList<>();
                List<CulturalShipDefinition> mediumTier = new ArrayList<>();
                List<CulturalShipDefinition> capitalTier = new ArrayList<>();
                for (CulturalShipDefinition def : CulturalShipCatalog.all()) {
                    if (!def.isCustom() || def.targetLengthBlocks() >= 10.5) {
                        capitalTier.add(def);
                    } else if (def.targetLengthBlocks() <= 6.0 && def.propulsion() == dev.arandu.culturalships.registry.PropulsionKind.OAR) {
                        smallTier.add(def);
                    } else {
                        mediumTier.add(def);
                    }
                }
                spawnHarborTier(level, smallTier, 32.0, 5.4);
                spawnHarborTier(level, mediumTier, 20.0, 8.4);
                spawnHarborTier(level, capitalTier, 4.0, 12.5);
                movePlayer(server, 52.0, seaLevelY + 13.5, 0.0, 90.0F, 21.0F);
            });
        } else if (tickCounter == t0 + 30) {
            grabToValidation(mc, "fleet_overviews/harbor_26_overview.png");
            server.execute(() -> movePlayer(server, 26.0, seaLevelY + 6.5, -36.0, -14.0F, 14.0F));
        } else if (tickCounter == t0 + 52) {
            grabToValidation(mc, "fleet_overviews/harbor_26_bow_perspective.png");
            // Closeup scene 1: Seated Canoes Profile & Maya Canopy Headroom
            server.execute(() -> {
                ServerLevel level = server.overworld();
                clearEntities(level);
                Ship g = spawnShip(level, "culturalships:guarani_igara_medium", 24.0, seaLevelY + 0.05, -10.0, Boat.Type.JUNGLE, -90.0F, false);
                Ship h = spawnShip(level, "culturalships:haudenosaunee_travel_canoe", 24.0, seaLevelY + 0.05, -5.0, Boat.Type.BIRCH, -90.0F, false);
                Ship ha = spawnShip(level, "culturalships:hausa_river_merchant", 24.0, seaLevelY + 0.05, 1.0, Boat.Type.ACACIA, -90.0F, false);
                Ship mc2 = spawnShip(level, "culturalships:maya_covered_merchant_canoe", 24.0, seaLevelY + 0.05, 8.0, Boat.Type.DARK_OAK, -90.0F, false);
                if (g != null) seatMultiCrew(level, g, 3);
                if (h != null) seatMultiCrew(level, h, 3);
                if (ha != null) seatMultiCrew(level, ha, 5);
                if (mc2 != null) seatMultiCrew(level, mc2, 6);
                movePlayerLookingAt(server, 31.5, seaLevelY + 2.4, -2.0, 24.0, seaLevelY + 1.4, 0.0);
            });
        } else if (tickCounter == t0 + 78) {
            grabToValidation(mc, "passenger_tests/seated_canoes_profile.png");
            server.execute(() -> movePlayerLookingAt(server, 28.5, seaLevelY + 2.1, 13.5, 24.0, seaLevelY + 1.8, 8.0));
        } else if (tickCounter == t0 + 98) {
            grabToValidation(mc, "closeups/maya_covered_interior_headroom.png");
            server.execute(() -> movePlayerLookingAt(server, 29.0, seaLevelY + 2.3, 5.8, 24.0, seaLevelY + 1.8, 1.0));
        } else if (tickCounter == t0 + 118) {
            grabToValidation(mc, "closeups/hausa_merchant_canopy_cargo.png");
            server.execute(() -> movePlayerLookingAt(server, 27.2, seaLevelY + 3.2, -5.2, 24.0, seaLevelY + 1.0, -5.0));
        } else if (tickCounter == t0 + 138) {
            grabToValidation(mc, "closeups/haudenosaunee_bark_seam.png");
            server.execute(() -> movePlayerLookingAt(server, 24.0, seaLevelY + 4.2, -13.0, 24.0, seaLevelY + 0.8, -10.0));
        } else if (tickCounter == t0 + 158) {
            grabToValidation(mc, "closeups/guarani_medium_top_watertight.png");
            // Closeup scene 2: Nordic Longship & Knarr
            server.execute(() -> {
                ServerLevel level = server.overworld();
                clearEntities(level);
                Ship nl = spawnShip(level, "culturalships:nordic_longship", 24.0, seaLevelY + 0.05, -6.0, Boat.Type.SPRUCE, -90.0F, false);
                Ship nk = spawnShip(level, "culturalships:nordic_knarr", 24.0, seaLevelY + 0.05, 6.0, Boat.Type.OAK, -90.0F, false);
                if (nl != null) seatMultiCrew(level, nl, 6);
                if (nk != null) seatMultiCrew(level, nk, 4);
                movePlayerLookingAt(server, 31.5, seaLevelY + 3.5, -1.0, 24.0, seaLevelY + 2.0, -6.0);
            });
        } else if (tickCounter == t0 + 184) {
            grabToValidation(mc, "closeups/nordic_longship_bow_shields_oars.png");
            server.execute(() -> movePlayerLookingAt(server, 33.0, seaLevelY + 4.5, 11.5, 24.0, seaLevelY + 2.5, 6.0));
        } else if (tickCounter == t0 + 204) {
            grabToValidation(mc, "closeups/nordic_knarr_cargo_sail.png");
            // Closeup scene 3: Pirate Frigate + Sloop + Schooner + Brigantine (spawn parked fullSail=false; client displays sailState=4 cleanly)
            server.execute(() -> {
                ServerLevel level = server.overworld();
                clearEntities(level);
                Ship pf = spawnShip(level, "culturalships:pirate_frigate", 24.0, seaLevelY + 0.05, -10.0, Boat.Type.DARK_OAK, -90.0F, false);
                Ship ps = spawnShip(level, "culturalships:pirate_sloop", 24.0, seaLevelY + 0.05, 4.0, Boat.Type.OAK, -90.0F, false);
                Ship psc = spawnShip(level, "culturalships:pirate_schooner", 24.0, seaLevelY + 0.05, 13.0, Boat.Type.SPRUCE, -90.0F, false);
                Ship pbg = spawnShip(level, "culturalships:pirate_brigantine", 24.0, seaLevelY + 0.05, 22.0, Boat.Type.DARK_OAK, -90.0F, false);
                if (pf != null) seatMultiCrew(level, pf, 6);
                if (ps != null) seatMultiCrew(level, ps, 3);
                if (psc != null) seatMultiCrew(level, psc, 3);
                if (pbg != null) seatMultiCrew(level, pbg, 4);
                movePlayerLookingAt(server, 36.5, seaLevelY + 4.4, -3.0, 24.0, seaLevelY + 2.8, -10.0);
            });
        } else if (tickCounter == t0 + 230) {
            grabToValidation(mc, "closeups/pirate_frigate_broadside_gunports.png");
            server.execute(() -> movePlayerLookingAt(server, 14.5, seaLevelY + 4.8, -5.0, 23.0, seaLevelY + 2.6, -10.0));
        } else if (tickCounter == t0 + 250) {
            grabToValidation(mc, "closeups/pirate_frigate_stern_helm.png");
            server.execute(() -> movePlayerLookingAt(server, 39.0, seaLevelY + 6.2, 2.5, 24.0, seaLevelY + 4.8, -10.0));
        } else if (tickCounter == t0 + 270) {
            grabToValidation(mc, "closeups/pirate_frigate_sails_open.png");
            server.execute(() -> {
                keepFurledSails = true;
                for (Entity e : spawnedEntities) {
                    if (e instanceof Ship sh) {
                        sh.getEntityData().set(Ship.SAIL_STATE, (byte) 0);
                    }
                }
                movePlayerLookingAt(server, 39.0, seaLevelY + 6.2, 2.5, 24.0, seaLevelY + 4.8, -10.0);
            });
        } else if (tickCounter == t0 + 292) {
            grabToValidation(mc, "closeups/pirate_frigate_sails_furled.png");
            server.execute(() -> {
                keepFurledSails = false;
                for (Entity e : spawnedEntities) {
                    if (e instanceof Ship sh) {
                        sh.getEntityData().set(Ship.SAIL_STATE, (byte) 4);
                    }
                }
                movePlayerLookingAt(server, 33.5, seaLevelY + 4.0, 8.5, 24.0, seaLevelY + 3.0, 4.0);
            });
        } else if (tickCounter == t0 + 314) {
            grabToValidation(mc, "closeups/pirate_sloop_gaff_jib.png");
            server.execute(() -> movePlayerLookingAt(server, 39.5, seaLevelY + 7.5, 25.0, 24.0, seaLevelY + 4.0, 17.5));
        } else if (tickCounter == t0 + 334) {
            grabToValidation(mc, "closeups/pirate_schooner_vs_brigantine.png");
            // Underwater hull bottom & seated keel clearance test
            server.execute(() -> {
                ServerLevel level = server.overworld();
                clearEntities(level);
                Ship g = spawnShip(level, "culturalships:guarani_igara_small", 24.0, seaLevelY + 0.05, -4.0, Boat.Type.JUNGLE, -90.0F, false);
                Ship mc2 = spawnShip(level, "culturalships:maya_covered_merchant_canoe", 24.0, seaLevelY + 0.05, 1.5, Boat.Type.OAK, -90.0F, false);
                Ship pf = spawnShip(level, "culturalships:pirate_frigate", 24.0, seaLevelY + 0.05, 9.0, Boat.Type.DARK_OAK, -90.0F, false);
                if (g != null) seatMultiCrew(level, g, 2);
                if (mc2 != null) seatMultiCrew(level, mc2, 4);
                if (pf != null) seatMultiCrew(level, pf, 4);
                movePlayerLookingAt(server, 30.0, seaLevelY - 2.3, 0.5, 24.0, seaLevelY + 0.4, 1.5);
            });
        } else if (tickCounter == t0 + 360) {
            grabToValidation(mc, "passenger_tests/underwater_hull_keel_check.png");
        } else if (tickCounter == t0 + 390) {
            server.execute(() -> {
                clearEntities(server.overworld());
                mc.stop();
            });
        }
    }

    private static void runAllAnglesScript(Minecraft mc, MinecraftServer server) {
        if (tickCounter == 40) {
            server.execute(() -> {
                ServerLevel level = server.overworld();
                level.setDayTime(5500);
                level.setWeatherParameters(60000, 0, false, false);
                clearEntities(level);
                seaLevelY = findSeaSurfaceY(level, 8, 0);
                keepFurledSails = false;
            });
            stepIndex = 0;
            soloIndex = 0;
        }

        // Capture 4 angles (Bow, Starboard, Stern, Port) for EVERY single one of the 26 catalog vessels
        List<CulturalShipDefinition> all = new ArrayList<>(CulturalShipCatalog.all());
        int period = 40;
        int base = 55;
        if (soloIndex < all.size()) {
            int start = base + soloIndex * period;
            CulturalShipDefinition def = all.get(soloIndex);
            double effLen = def.isCustom() ? def.targetLengthBlocks() : (def.id().contains("galleon") ? 18.0 : 12.5);
            double effWid = def.isCustom() ? def.targetWidthBlocks() : (def.id().contains("galleon") ? 4.8 : 3.6);
            double sizeScale = Math.max(3.1, Math.max(effLen * 0.48, effWid * 1.35));
            if (def.propulsion().hasSails()) {
                sizeScale = Math.max(sizeScale, effLen * 0.60);
            }
            double camDist = Math.min(24.0, sizeScale * 1.38 + 2.2);
            double camH = Math.min(11.0, camDist * 0.34 + 1.1);
            double lookY = seaLevelY + (def.propulsion().hasSails() ? Math.min(3.5, camH * 0.45) : 0.8);

            if (tickCounter == start) {
                server.execute(() -> {
                    ServerLevel level = server.overworld();
                    clearEntities(level);
                    Ship s = spawnShip(level, def.targetEntityId().toString(), 42.0, seaLevelY + 0.05, 0.0, Boat.Type.OAK, -90.0F, true);
                    if (s != null) {
                        int crew = !def.isCustom() ? 2 : Math.min(def.seatCount(), def.targetLengthBlocks() >= 9.0 ? 4 : (def.seatCount() >= 4 ? 3 : 2));
                        seatMultiCrew(level, s, Math.max(1, crew));
                        if (s instanceof com.talhanation.smallships.world.entity.ship.abilities.Cannonable can && def.maxCannonsPerSide() > 0) {
                            ShipControlAdapter.ensureArmedCannonsAndAmmo(s, def.maxCannonsPerSide(), 12);
                            can.updateCannonCount();
                        }
                    }
                    // Angle 1: Bow / 3/4 Front
                    movePlayerLookingAt(server, 42.0 + camDist * 0.88, seaLevelY + camH, camDist * 0.45, 42.0, lookY, 0.0);
                });
            } else if (tickCounter == start + 12) {
                grabToValidation(mc, "all_angles/" + def.id() + "_01_bow.png");
                server.execute(() ->
                    // Angle 2: Starboard Broadside
                    movePlayerLookingAt(server, 42.0 + camDist * 0.12, seaLevelY + camH * 0.85, camDist * 1.05, 42.0, lookY, 0.0)
                );
            } else if (tickCounter == start + 20) {
                grabToValidation(mc, "all_angles/" + def.id() + "_02_starboard.png");
                server.execute(() ->
                    // Angle 3: Stern / 3/4 Rear
                    movePlayerLookingAt(server, 42.0 - camDist * 0.88, seaLevelY + camH * 1.05, -camDist * 0.45, 42.0, lookY, 0.0)
                );
            } else if (tickCounter == start + 28) {
                grabToValidation(mc, "all_angles/" + def.id() + "_03_stern.png");
                server.execute(() ->
                    // Angle 4: Port / High Oblique
                    movePlayerLookingAt(server, 42.0 - camDist * 0.14, seaLevelY + camH * 1.35, -camDist * 1.02, 42.0, lookY, 0.0)
                );
            } else if (tickCounter == start + 36) {
                grabToValidation(mc, "all_angles/" + def.id() + "_04_port.png");
                soloIndex++;
            }
            return;
        }

        // Capture 4 cardinal + aerial views of each civilization fleet
        Civilization[] civs = Civilization.values();
        int fleetPeriod = 54;
        int fleetBase = base + all.size() * period + 12;
        if (stepIndex < civs.length) {
            Civilization civ = civs[stepIndex];
            int fStart = fleetBase + stepIndex * fleetPeriod;
            double zCenter = -14.0 + Math.max(3.5, (CulturalShipCatalog.byCivilization(civ).size() - 1) * 4.2);
            double dist = (civ == Civilization.NORDIC || civ == Civilization.PIRATE) ? 26.0 : 12.0;
            double height = (civ == Civilization.NORDIC || civ == Civilization.PIRATE) ? seaLevelY + 9.0 : seaLevelY + 4.0;
            if (tickCounter == fStart) {
                server.execute(() -> {
                    ServerLevel level = server.overworld();
                    clearEntities(level);
                    spawnCivilizationRow(level, civ, 8.0, seaLevelY + 0.05, -14.0);
                    movePlayerLookingAt(server, 8.0 + dist, height, zCenter + dist * 0.55, 8.0, seaLevelY + 1.2, zCenter);
                });
            } else if (tickCounter == fStart + 14) {
                grabToValidation(mc, "fleet_angles/civ_" + civ.id() + "_01_front_right.png");
                server.execute(() ->
                    movePlayerLookingAt(server, 8.0 - dist * 0.85, height * 1.0 + 1.5, zCenter - dist * 0.55, 8.0, seaLevelY + 1.2, zCenter)
                );
            } else if (tickCounter == fStart + 24) {
                grabToValidation(mc, "fleet_angles/civ_" + civ.id() + "_02_rear_left.png");
                server.execute(() ->
                    movePlayerLookingAt(server, 8.0 + dist * 0.15, height + dist * 0.55, zCenter + dist * 0.95, 8.0, seaLevelY + 1.0, zCenter)
                );
            } else if (tickCounter == fStart + 34) {
                grabToValidation(mc, "fleet_angles/civ_" + civ.id() + "_03_broadside.png");
                server.execute(() ->
                    movePlayerLookingAt(server, 8.0, seaLevelY + dist * 1.15 + 6.0, zCenter - 1.0, 8.0, seaLevelY + 0.5, zCenter)
                );
            } else if (tickCounter == fStart + 44) {
                grabToValidation(mc, "fleet_angles/civ_" + civ.id() + "_04_aerial.png");
                stepIndex++;
            }
            return;
        }

        int endTick = fleetBase + civs.length * fleetPeriod + 15;
        if (tickCounter == endTick) {
            server.execute(() -> {
                CulturalShipsMod.LOGGER.info("[ALL_ANGLES_CAPTURE_DONE] Captured 4 angles x 26 vessels + 4 angles x 6 fleets.");
                clearEntities(server.overworld());
                mc.stop();
            });
        }
    }
}
