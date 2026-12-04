package dev.arandu.tribes.living;

import dev.arandu.tribes.living.SettlementStructureRegistry.StructureRecord;
import net.minecraft.core.BlockPos;

import java.util.*;

/**
 * Compares observed blocks against expected blueprint snapshots, preserving player modifications,
 * non-empty containers/block entities, and partial renovations while scheduling surgical repairs.
 */
public final class BlueprintRepairPlanner {
    public interface BlockProbe {
        String blockIdAt(BlockPos pos);
        boolean hasContainerOrProtectedBlockEntity(BlockPos pos);
        boolean isInProtectedTag(BlockPos pos);
    }

    public record RepairDiff(int missingOrBrokenCount, List<BlockPos> blocksToRepair) {}

    private BlueprintRepairPlanner() {}

    public static RepairDiff scanStructureForRepairs(StructureRecord record, BlockProbe probe) {
        if (record == null || !record.completed || record.expectedBlocksSnapshot.isEmpty()) {
            return new RepairDiff(0, List.of());
        }
        List<BlockPos> broken = new ArrayList<>();
        for (var e : record.expectedBlocksSnapshot.entrySet()) {
            long packed = e.getKey();
            if (record.authorizedPlayerMods.contains(packed)) continue;
            BlockPos pos = BlockPos.of(packed);
            if (probe.isInProtectedTag(pos) || probe.hasContainerOrProtectedBlockEntity(pos)) {
                // Player chest / barrel / workstation / authorized modification is never clobbered
                continue;
            }
            String observed = probe.blockIdAt(pos);
            String expected = e.getValue();
            if (!expected.equals(observed) && ("minecraft:air".equals(observed) || observed == null)) {
                record.recordDamagedBlock(pos, expected);
                broken.add(pos);
            } else if (expected.equals(observed)) {
                record.markBlockRepaired(pos);
            }
        }
        return new RepairDiff(broken.size(), broken);
    }
}
