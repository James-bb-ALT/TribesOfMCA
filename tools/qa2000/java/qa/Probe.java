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
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceSerializationContext;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod("tribesqa2000")
@Mod.EventBusSubscriber(modid = "tribesqa2000")
public final class Probe {
    private static boolean checked = false;
    private static boolean gateChecked = false;
    private static long gateCheckAt;
    private static StructureStart village;

    @SubscribeEvent
    public static void onServerTick(TickEvent.ServerTickEvent event) {
        if (event.phase != TickEvent.Phase.END || checked || !Boolean.getBoolean("qa2000.village")) return;
        checked = true;
        ServerLevel level = event.getServer().overworld();
        if (level.getGameTime() < 40) { checked = false; return; }
        var key = ResourceKey.create(Registries.STRUCTURE, new ResourceLocation("tribesofmca", "nordic_village"));
        var holder = level.registryAccess().registryOrThrow(Registries.STRUCTURE).getHolderOrThrow(key);
        var pair = level.getChunkSource().getGenerator().findNearestMapStructure(
            level, HolderSet.direct(holder), new BlockPos(0, 80, 0), 80, false);
        if (pair == null) {
            System.out.println("[QA2000] FAILURE no nordic_village found within radius 40");
            return;
        }
        BlockPos found = pair.getFirst();
        StructureStart start = level.getChunk(found).getAllStarts().values().stream()
            .filter(StructureStart::isValid).findFirst().orElse(null);
        village = start;
        int pieces = start == null ? 0 : start.getPieces().size();
        if (start == null || !start.isValid()) {
            System.out.println("[QA2000] FAILURE invalid nordic structure start");
            return;
        }
        var context = StructurePieceSerializationContext.fromLevel(level);
        int homes = 0, gateTemplates = 0;
        for (var piece : start.getPieces()) {
            var data = piece.createTag(context);
            String template = data.getString("Template");
            if (template.contains("timber_longhouse_") || template.contains("turf_house")) homes++;
            if (template.contains("timber_gate")) gateTemplates++;
            if (data.contains("Template")) System.out.println("[QA2000] TEMPLATE " + template);
        }
        System.out.printf("[QA2000] COMPOSITION houses=%d gates=%d pieces=%d%n", homes, gateTemplates, pieces);
        if (homes < 2 || gateTemplates != 1) {
            System.out.println("[QA2000] FAILURE required Nordic houses or gate template missing");
            return;
        }
        var bounds = start.getBoundingBox();
        for (int cx = bounds.minX() >> 4; cx <= bounds.maxX() >> 4; cx++) {
            for (int cz = bounds.minZ() >> 4; cz <= bounds.maxZ() >> 4; cz++) {
                level.setChunkForced(cx, cz, true);
                level.getChunk(cx, cz);
            }
        }
        gateCheckAt = level.getGameTime() + 40;
        int groundY = start.getPieces().get(0).getBoundingBox().minY() + 4;
        System.out.printf("[QA2000] NORDIC %d %d %d %d%n", found.getX(), groundY, found.getZ(), pieces);
    }

    @SubscribeEvent
    public static void checkGate(TickEvent.ServerTickEvent event) {
        if (event.phase != TickEvent.Phase.END || village == null || gateChecked
            || event.getServer().overworld().getGameTime() < gateCheckAt) return;
        gateChecked = true;
        var level = event.getServer().overworld();
        var gate = ForgeRegistries.BLOCKS.getValue(new ResourceLocation("tribesofmca", "palisade_gate"));
        int placed = 0;
        for (var piece : village.getPieces()) {
            if (!piece.getClass().getSimpleName().equals("NordicPalisadePiece")) continue;
            var box = piece.getBoundingBox();
            for (int x = box.minX(); x <= box.maxX(); x++) for (int y = box.minY(); y <= box.maxY(); y++)
                for (int z = box.minZ(); z <= box.maxZ(); z++)
                    if (level.getBlockState(new BlockPos(x, y, z)).getBlock() == gate) placed++;
        }
        System.out.printf("[QA2000] GATE_BLOCKS %d%n", placed);
        System.out.println(placed == 3 ? "[QA2000] ALL_PASS" : "[QA2000] FAILURE Nordic gate blocks expected=3 actual=" + placed);
    }
}
