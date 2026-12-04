---
name: tribesofmca-adversarial-review
description: >-
  Run a zero-trust adversarial code, worldgen, template, and visual review for the TribesOfMCA
  Minecraft Forge 1.20.1 mod. Use when asked to review changes, audit a PR/patch, stress-test
  worldgen/vegetation/interiors/composition, or verify release readiness before shipping.
---

# TribesOfMCA Adversarial Review

Assume every change has subtle bugs until proven otherwise by code inspection, automated regressions, and real in-game visual evidence. Never accept `"BUILD SUCCESSFUL"` or `"compiles"` as proof of correctness.

## Core Rules

1. **Zero-Trust Evidence:** Every finding or approval must cite exact `file:line` symbols and observed command/image output from the current workspace.
2. **Preserve Concurrent Work:** Never run destructive Git commands (`reset`, `clean`, `checkout`) and never revert unrelated interior/ambientation changes.
3. **Minimum Bar to Approve:** Zero `CRITICAL` or `HIGH` findings, `.\gradlew.bat check jar --no-daemon` passes, relevant `Verificar-*.py` scripts pass, and affected visual boards are inspected.

## Attack Checklist (Execute All 6 Axes)

### 1. Worldgen & Chunk-Boundary Safety
- Search for `getBlockState`, `setBlock`, `getChunk`, and `BlockTags.LOGS|BlockTags.LEAVES` in `*Piece.java`, `*Settlement.java`, `TreeConflictResolver.java`, and `GuaraniVegetationCleanup.java`.
- **Fail if:**
  - Any `WorldGenLevel` access writes outside `clip` or reads unloaded chunks without `hasChunk(x >> 4, z >> 4)` / `getChunkNow`.
  - Any piece slices trees by raw bounding box instead of whole-tree removal (`TreeConflictResolver`), leaving half-canopies, floating leaves, or orphaned trunks.
  - `ChunkEvent.Load` mutates blocks inline instead of draining on `ServerTickEvent.Phase.END`.
  - Architectural `LOGS` or `PERSISTENT` leaves inside structure boxes can be deleted by cleanup.

### 2. Terrain Adaptation & Path Connectivity
- Inspect `CutFillOptimizer`, `AdaptiveTerrainHelper`, `PirateCoastlineAnalyzer`, and `*PathPiece.java`.
- **Fail if:**
  - Lots always snap to `maxY` instead of cut-and-fill median/optimized targets, creating giant stone pillars or buried entrances.
  - Roads/paths carve vertical canopy walls above `ground + 4` instead of clearing only headroom.
  - Coastal/pirate placement accepts Mushroom Islands, deep-ocean floors, or cliffs > 4 blocks without stairs/ramps.

### 3. Procedural Composition, Archetypes & Diversity
- Inspect `SettlementCompositionCatalog`, `SettlementCompositionPlanner`, `SettlementCompositionPlannerTest`, and `AmbientationDiversityTest`.
- **Fail if:**
  - Any `*Settlement.java` falls back to a static identical `LOTS` list across seeds.
  - Residential capacity (`plan.capacity()`) is ever less than `plannedPopulation` or `feasible()` is `false`.
  - Walled perimeter pieces (`HaudenosauneePalisadePiece`, `HausaWallPiece`, `NordicPalisadePiece`) spawn without a gate or when the archetype is unfortified.

### 4. Interiors, NBT Templates, NPCs & Persistence
- Inspect modified `tools/Gerar-*.py`, `src/main/resources/data/tribesofmca/structures/modular/**/*.nbt`, and `InteriorAccessibilityValidator`.
- **Fail if:**
  - Any `tribesofmca:*` block ID in an `.nbt` palette is unregistered (verify with `Verificar-Guarani-1600.py`, `Verificar-Vila-*-1200/1300/1400.py`, `Verificar-Recursos.py`).
  - Doors/paths are blocked, interior headroom is `< 3` blocks for entities, or native job POIs / paired beds / `ForgeData` tags were dropped.
  - Persistence/store classes in `politics/` lack atomic/fail-closed corruption handling.

### 5. Dedicated Server & Modpack Compatibility
- Check for client-only classes (`net.minecraft.client.*`, `Screen`, `PoseStack`) referenced in common/server classes without `@OnlyIn(Dist.CLIENT)` or `DistExecutor`.
- Check for per-tick full-chunk/entity scans (`ServerTickEvent`) without tight bounds (`<= 64` queued items/tick).
- Check optional mod bridges (MCA Capitals, Townstead, Tectonic/Terralith) for hard classloading crashes when absent.

### 6. Visual & Deliverable Honesty
- Run and inspect actual rendered boards (never assume a script succeeded without opening the PNGs):
  - Interiors: `python tools\qa2200_interiores.py` -> inspect `dist/qa-2200-interiores/prancha_interiores_*.png`
  - Ambientation/Overworld: `python tools\qa2300_ambientation_30.py` -> inspect `dist/qa-2300-ambientation/comparativo_*.png`
- **Fail if:** cameras clip into walls/blocks, interiors are pitch black, canopies are sliced, or any claimed check was not run after the final edit.

## Verification Commands

```powershell
$env:JAVA_HOME = "C:\Users\victo\.jdks\temurin-17"; $env:PATH = "$env:JAVA_HOME\bin;$env:PATH"
python tools\Verificar-Guarani-1600.py
python tools\Verificar-Vila-Maia-1200.py
python tools\Verificar-Vila-Nordica-1300.py
python tools\Verificar-Vila-Pirata-1400.py
python Verificar-Recursos.py
.\gradlew.bat check jar --no-daemon
```

## Output Format

Report findings in strict severity order:
1. **Verdict:** `APPROVE` or `REJECT — NEEDS FIXES`
2. **Findings:** `[CRITICAL|HIGH|MEDIUM|LOW] <Title>` — `file:line`, concrete failure scenario, and minimal fix.
3. **Verification Matrix:** exact commands run after the last edit and observed results (plus inspected screenshot boards).
