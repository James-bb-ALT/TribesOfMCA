package dev.arandu.tribes;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.levelgen.structure.BoundingBox;

/** Verifies bed-based ~33% guard quota and adaptive threat-driven guard scaling. */
public final class VillageSecurityScalingTest {
    public static void main(String[] args) {
        if (VillageSecuritySavedData.computeInitialGuards(8) != 3) {
            throw new AssertionError("8 beds should yield 3 initial guards");
        }
        if (VillageSecuritySavedData.computeInitialGuards(5) != 2) {
            throw new AssertionError("5 beds should yield 2 initial guards");
        }
        if (VillageSecuritySavedData.computeInitialGuards(12) != 4) {
            throw new AssertionError("12 beds should yield 4 initial guards");
        }

        VillageSecuritySavedData data = new VillageSecuritySavedData();
        BoundingBox bb = new BoundingBox(0, 60, 0, 40, 80, 40);
        VillageSecuritySavedData.Record rec = data.getOrCreate("overworld:nordic:0:0", "tribesofmca:nordic", bb, 8, 1000L);
        if (rec.baseGuards != 3 || rec.targetGuards != 3) {
            throw new AssertionError("Expected 3 base/target guards for 8 beds");
        }

        data.recordGuardDeath(rec, 2000L);
        if (rec.targetGuards != 4) {
            throw new AssertionError("Guard death should scale targetGuards from 3 to 4, got " + rec.targetGuards);
        }

        CompoundTag saved = data.save(new CompoundTag());
        VillageSecuritySavedData reloaded = VillageSecuritySavedData.load(saved);
        VillageSecuritySavedData.Record rec2 = reloaded.getOrCreate("overworld:nordic:0:0", "tribesofmca:nordic", bb, 8, 2000L);
        if (rec2.targetGuards != 4 || rec2.baseGuards != 3) {
            throw new AssertionError("NBT roundtrip failed for targetGuards/baseGuards");
        }

        if (!reloaded.maybeDecayPeaceful(rec2, 2000L + 72_000L) || rec2.targetGuards != 3) {
            throw new AssertionError("Peaceful decay should reduce targetGuards back to baseGuards=3");
        }

        System.out.println("PASS VillageSecurityScalingTest: 8 beds -> 3 guards -> 4 on death -> NBT roundtrip -> 3 on peace");
    }
}
