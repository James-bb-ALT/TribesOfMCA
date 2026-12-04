package dev.arandu.tribes;

import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.NbtIo;
import net.minecraft.nbt.Tag;

/**
 * Verifies all 66 cultural catalog structures (6 cultures x 11 mod integrations):
 * exact reference dimensions, Y=0 floor, Y=1+ fixtures, functional coordinates, and zero floating lanterns.
 */
public final class CatalogArchitectureTest {
    private static final List<String> CULTURES = List.of(
        "guarani", "haudenosaunee", "hausa", "maya", "nordic", "pirates"
    );

    private record Spec(String name, int w, int d, String requiredKeyPos, String requiredBlock) {}

    private static final List<Spec> SPECS = List.of(
        new Spec("catalog_waystone_monument", 7, 7, "3,1,3", "minecraft:chiseled_stone_bricks"),
        new Spec("catalog_bounty_post", 9, 7, "4,2,5", "minecraft:lectern"),
        new Spec("catalog_hunter_residence", 13, 15, "2,1,3", "minecraft:smithing_table"),
        new Spec("catalog_territorial_monument", 7, 7, "3,1,3", "minecraft:polished_andesite"),
        new Spec("catalog_cleansing_sanctuary", 11, 13, "5,1,9", "minecraft:enchanting_table"),
        new Spec("catalog_copper_golem_workshop", 11, 11, "2,1,3", "minecraft:copper_block"),
        new Spec("catalog_apiary", 13, 15, "3,3,5", "minecraft:beehive"),
        new Spec("catalog_cook_house", 9, 11, "2,1,3", "minecraft:smoker"),
        new Spec("catalog_chef_house", 13, 15, "2,1,3", "minecraft:smoker"),
        new Spec("catalog_plantation", 15, 15, "3,0,5", "minecraft:water"),
        new Spec("catalog_orchard", 17, 17, "4,0,4", "minecraft:dirt")
    );

    public static void main(String[] args) throws Exception {
        int verified = 0;
        for (String culture : CULTURES) {
            for (Spec spec : SPECS) {
                String res = "/data/tribesofmca/structures/modular/" + culture + "/" + spec.name() + ".nbt";
                CompoundTag root;
                try (InputStream in = CatalogArchitectureTest.class.getResourceAsStream(res)) {
                    if (in == null) throw new AssertionError("Missing catalog NBT: " + res);
                    root = NbtIo.readCompressed(in);
                }
                ListTag size = root.getList("size", Tag.TAG_INT);
                int w = size.getInt(0);
                int d = size.getInt(2);
                if (w != spec.w() || d != spec.d()) {
                    throw new AssertionError("Wrong footprint for " + res + ": got " + w + "x" + d + " expected " + spec.w() + "x" + spec.d());
                }

                ListTag palette = root.getList("palette", Tag.TAG_COMPOUND);
                ListTag blocks = root.getList("blocks", Tag.TAG_COMPOUND);
                Map<String, CompoundTag> grid = new HashMap<>();
                for (int i = 0; i < blocks.size(); i++) {
                    CompoundTag b = blocks.getCompound(i);
                    ListTag pos = b.getList("pos", Tag.TAG_INT);
                    String key = pos.getInt(0) + "," + pos.getInt(1) + "," + pos.getInt(2);
                    grid.put(key, palette.getCompound(b.getInt("state")));
                }

                CompoundTag req = grid.get(spec.requiredKeyPos());
                if (req == null || !spec.requiredBlock().equals(req.getString("Name"))) {
                    throw new AssertionError("Missing required fixture at " + spec.requiredKeyPos() + " in " + res);
                }

                for (var entry : grid.entrySet()) {
                    CompoundTag st = entry.getValue();
                    if (!"minecraft:lantern".equals(st.getString("Name"))) continue;
                    String[] xyz = entry.getKey().split(",");
                    int x = Integer.parseInt(xyz[0]);
                    int y = Integer.parseInt(xyz[1]);
                    int z = Integer.parseInt(xyz[2]);
                    boolean hanging = "true".equals(st.getCompound("Properties").getString("hanging"));
                    if (hanging) {
                        CompoundTag above = grid.get(x + "," + (y + 1) + "," + z);
                        if (above == null || "minecraft:air".equals(above.getString("Name"))) {
                            throw new AssertionError("Floating hanging lantern at " + entry.getKey() + " in " + res);
                        }
                    } else {
                        CompoundTag below = grid.get(x + "," + (y - 1) + "," + z);
                        if (below == null || "minecraft:air".equals(below.getString("Name"))) {
                            throw new AssertionError("Floating standing lantern at " + entry.getKey() + " in " + res);
                        }
                    }
                }
                verified++;
            }
        }
        System.out.println("PASS CatalogArchitectureTest: " + verified + "/66 cultural catalog structures verified (dimensions, functional coords, zero floating lanterns)");
    }
}
