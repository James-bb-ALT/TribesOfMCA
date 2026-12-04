package dev.arandu.culturalships;

import dev.arandu.culturalships.bridge.SmallShipsBootstrapBridge;
import dev.arandu.culturalships.bridge.SmallShipsClientBootstrapBridge;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Entry point for Cultural Ships addon over Small Ships (Forge 1.20.1).
 * Small Ships is strictly optional: if `smallships` is absent, this entrypoint logs
 * standby mode without loading any class that references `com.talhanation.smallships.*`.
 */
@Mod(CulturalShipsMod.MOD_ID)
public class CulturalShipsMod {
    public static final String MOD_ID = "culturalships";
    public static final Logger LOGGER = LoggerFactory.getLogger("culturalships");

    public CulturalShipsMod() {
        if (!ModList.get().isLoaded("smallships")) {
            LOGGER.info("[CulturalShips] 'smallships' is not loaded; entering safe standby mode with zero hard bindings.");
            return;
        }
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        SmallShipsBootstrapBridge.init(modEventBus);
        DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () -> SmallShipsClientBootstrapBridge.init(modEventBus));
    }
}
