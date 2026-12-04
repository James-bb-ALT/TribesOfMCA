package dev.arandu.culturalships;

import dev.arandu.culturalships.ai.strategy.NavalVesselRecord;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;

import java.util.UUID;

/**
 * Verifies delegated AI command & exploration discovery summary roundtrips on `NavalVesselRecord`
 * alongside clean optional Small Ships bootstrap structures in `:culturalships`.
 */
public final class LivingShipsSpiBridgeTest {
    public static void main(String[] args) {
        NavalVesselRecord rec = new NavalVesselRecord(
            UUID.randomUUID(), "culturalships:pirate_galleon", "pirates", "pirates", "nassau", 10.5, 63.0, -24.2
        );
        rec.setDelegatedCommand("SAIL_TO", new BlockPos(420, 63, 180));
        rec.setLastDiscoverySummary("ESTABLISH_CONTACT_TRADE:26:11:maya_port");

        CompoundTag tag = rec.save();
        NavalVesselRecord loaded = NavalVesselRecord.load(tag);

        if (!loaded.isDelegatedAiActive() || !"SAIL_TO".equals(loaded.delegatedOrder())) {
            throw new AssertionError("Delegated AI order failed NBT roundtrip");
        }
        if (!new BlockPos(420, 63, 180).equals(loaded.delegatedTargetPos())) {
            throw new AssertionError("Delegated target pos failed NBT roundtrip");
        }
        if (!"ESTABLISH_CONTACT_TRADE:26:11:maya_port".equals(loaded.lastDiscoverySummary())) {
            throw new AssertionError("Last discovery summary failed NBT roundtrip");
        }
        System.out.println("PASS LivingShipsSpiBridgeTest: Delegated AI and discovery metadata roundtrip clean.");
    }
}
