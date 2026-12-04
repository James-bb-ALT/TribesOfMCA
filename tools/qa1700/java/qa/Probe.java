package qa;

import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.structure.StructureStart;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod("tribesqa1700")
@Mod.EventBusSubscriber(modid = "tribesqa1700")
public final class Probe {
    private static boolean checked = false;

    @SubscribeEvent
    public static void onServerTick(TickEvent.ServerTickEvent event) {
        if (event.phase != TickEvent.Phase.END || checked) return;
        checked = true;
        if (!Boolean.getBoolean("qa1700.village")) return;
        ServerLevel level = event.getServer().overworld();
        var key = ResourceKey.create(Registries.STRUCTURE, new ResourceLocation("tribesofmca", "haudenosaunee_village"));
        var holder = level.registryAccess().registryOrThrow(Registries.STRUCTURE).getHolderOrThrow(key);
        var pair = level.getChunkSource().getGenerator().findNearestMapStructure(
            level, HolderSet.direct(holder), new BlockPos(0, 80, 0), 60, false);
        if (pair == null) {
            System.out.println("[QA1700] FAILURE no haudenosaunee_village found within radius 40");
            return;
        }
        BlockPos found = pair.getFirst();
        StructureStart start = level.getChunk(found).getAllStarts().values().stream()
            .filter(StructureStart::isValid).findFirst().orElse(null);
        int pieces = start == null ? 0 : start.getPieces().size();
        int groundY = (start == null || pieces == 0) ? 72 : start.getPieces().get(0).getBoundingBox().minY() + 4;
        System.out.printf("[QA1700] VILLAGE %d %d %d %d%n", found.getX(), groundY, found.getZ(), pieces);
    }
}
