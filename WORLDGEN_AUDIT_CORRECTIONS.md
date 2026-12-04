# Tribes Worldgen Audit — Technical Corrections Backlog (`WORLDGEN_AUDIT_CORRECTIONS.md`)

Actionable, strictly scoped engineering specifications prioritized from confirmed `DEF-001`..`DEF-016` evidence.

## P0 — Critical Blockers (Fix First)
1. **[CORR-01 -> DEF-001] Eliminate `hausa_village` `/locate` Server Watchdog Freezes & Restore Natural Spawns**
   - *Files:* `data/tribesofmca/worldgen/structure/{hausa,guarani,haudenosaunee,maya,nordic,pirates}_village.json`, new per-culture biome tags, `HausaSettlement.java:147-179`.
   - *Change:* Replace `#tribesofmca:has_cultural_village` (`#minecraft:is_overworld`) with per-culture biome tags so Minecraft's `findNearestMapStructure` immediately skips oceans/mountains for inland civs. Add a 5-point coarse surface height/liquid pre-check before running the `1,089`-offset lot ring search.
   - *Trade-off:* Must include modded savanna/arid biome conventions (Terralith/RU) via optional `#forge:is_savanna` / explicit entries.
   - *Verification:* `/locate structure tribesofmca:hausa_village` returns in `<1.5 s` across vanilla/terralith/tectonic and spawns Hausa naturally.
2. **[CORR-02 -> DEF-002, DEF-003] Fix `buildEntranceStairs` Floor Reference & Unblock Live NPC/Horse Navigation**
   - *Files:* `HaudenosauneePathPiece.java:70-78`, `HausaPathPiece.java:70-78`, `MayaPathPiece.java:81-88`, `NordicPathPiece.java:73-81`, `AdaptiveTerrainHelper.java:185`.
   - *Change:* Stop passing `box.minY() + 2` (which hits underground foundation depth). Pass the explicit doorway threshold Y tracked by each `Settlement` piece builder and enforce `1:1` continuous step staircases when `|thresholdY - pathY| > 1`.
   - *Verification:* `navigation_results.json` live MCA villager & horse route reachability rises from `0/98 (0.0%)` to `>=90%`.

## P1 — High Severity Structural, Terrain & Regional Defects
3. **[CORR-03 -> DEF-004] Surface-Aware Multi-Point Macro-Region Climate Sampling (`RegionalCultures.java`)**
   - *Change:* Replace single-pixel `quartY = 16` lookup (`RegionalCultures.java:25-29`) with a cached 5x5 coarse surface-height sample (excluding `minecraft:is_cave` / subterranean biomes) and classify `COAST` only for actual coastal-shoreline mixes rather than deep mid-ocean pixels covering adjacent continents.
4. **[CORR-04 -> DEF-005, DEF-006] Dynamic Palisade Envelopes & River-Breach Prevention**
   - *Change:* Size Haudenosaunee/Hausa/Nordic palisade ellipses from `max(cornerDistance)` of placed core buildings + 8-block margin; clip/exclude compat lots outside perimeter when `insideWalledCorePreferred=true`; reject walled centers traversed by deep river channels unless bridged.
5. **[CORR-05 -> DEF-007, DEF-014] Compat Orientation, Threshold Delta Cap & Foundation Skirts**
   - *Change:* Update `CatalogSettlementPlacer.java` to select `Rotation` facing the connected street route, sample surface biome height rather than `quartY=16`, tighten compat `|targetFloorY - adjacentRoadY| <= 2`, and add downward sloped earth/stone apron skirts on Pirata coastal docks.
6. **[CORR-06 -> DEF-009, DEF-012] Register `tribesofmca:wooden_bench` & Unblock Flagged Interior Doors/POIs**
   - *Change:* Register `wooden_bench` in `ArchitecturalBlocks.java` (or remap the 6 `rev16..rev21_bounty_board_kiosk` NBTs) and open 1x2 air corridors inside `rev18_gida_large`, `rev16_oga_small`, and all 16 `INACCESSIBLE_POI_OR_BED` templates.
7. **[CORR-07 -> DEF-013, DEF-015] Chunk-Clipped Whole-Tree & Bamboo Clearing (`TreeConflictResolver.java`)**
   - *Change:* Flood-clear whole connected canopies + trunks + `minecraft:bamboo` within lot/street/palisade envelopes bounded deterministically by `BoundingBox` clip to resolve both floating leaves and NS vs EW load-order divergence.

## P2/P3 — Architectural Cohesion, Deduplication & CI Gates
8. **[CORR-08 -> DEF-010] Pass Actual Existing Board/Waystone/Totem Flags in `CatalogSettlementPlacer:53`**
9. **[CORR-09 -> DEF-008, DEF-011] Replace Generic Open-Gable Striped Roofs & Floating Hives across `66` `catalog_*` NBTs**
10. **[CORR-10 -> DEF-016] Enforce `block_validator.py` + `WorldgenAuditRegressionSuite` in CI & Fix Guarani-1600 / Skin Asset Mismatches**
