# Tribes Worldgen Audit — Root Cause Investigation (`WORLDGEN_AUDIT_ROOT_CAUSES.md`)

Every causal chain follows **`Symptom -> Hypothesis -> Measured Evidence -> Confirmed Root Cause`** anchored in exact repository `file:line` references and live/simulated evidence.

## RC-01: `hausa_village` Server Watchdog Freezes (84.9s-534.1s) & 0/12 Natural Probe Spawns (`DEF-001`)
- **Symptom:** Single `/locate structure tribesofmca:hausa_village` calls freeze the server thread up to `485,823.8 ms` (`vanilla r=16`), `534,062.9 ms` (`tectonic r=3`), and `84,854.1 ms` (`terralith r=3`), while yielding 0 natural Hausa spawns across all 12 matrix runs.
- **Hypothesis:** Either Hausa placement is too selective for dry terrain, or `ChunkGenerator` scans every non-dry Overworld chunk without biome-tag pruning.
- **Measured Evidence:** All 6 village structure JSONs point to `#tribesofmca:has_cultural_village` (`[" #minecraft:is_overworld "]`), `vanilla_seed713_hausa_locate_485s_stall.log:136` records `LOCATE hausa anchor=(0,0) found=false ms=485823,8`, and `performance_metrics.json` records `6` additional multi-minute `r=3` stalls.
- **Confirmed Root Cause:** `has_cultural_village.json:3` disables `findNearestMapStructure` biome filtering over oceans/jungles/mountains while `HausaSettlement.java:147-179` runs up to `1,089` multi-point `NoiseRouter` height/column queries (`planDryLot`) on every candidate chunk before rejecting non-Hausa terrain.

## RC-02: 0/98 Live NPC & Horse Navigation Reachability (`DEF-002`, `DEF-003`)
- **Symptom:** Across all 12 natural worldgen runs (`81` MCA villagers + `17` horses), `0/98` paths (`0.0%`) successfully navigate bed-to-plaza, plaza-to-workshop, or plaza-to-gate.
- **Hypothesis:** Disconnected road coordinates, sunken doorways, sheer cliff plinths, and uncleared trees sever AI walk grids.
- **Measured Evidence:** Real screenshots in `closeup_haudenosaunee_gate_stair_trench_and_outside_farm.png`, `closeup_nordic_vanilla_gate_stone_plinth.png`, and `closeup_guarani_waystone_pedestal_and_severed_trees.png` plus `navigation_results.json` (`0/98` reachable).
- **Confirmed Root Cause:** Four PathPieces (`HaudenosauneePathPiece.java:71,78`, `HausaPathPiece.java:71,78`, `MayaPathPiece.java:82,88`, `NordicPathPiece.java:74,81`) pass `h.minY() + 2` to `AdaptiveTerrainHelper.buildEntranceStairs:185` even though structure BoundingBoxes extend `8-16` blocks underground (`stairs` dig 2-block pits), combined with sheer 4-6 block pedestals (`CatalogSettlementPlacer.java:86`) and street-blocking trees.

## RC-03: Coastal Pirate Monopoly (44.2%-82.3%) & Cave Biomes Selecting Surface Cultures (`DEF-004`)
- **Symptom:** Across 441-region probe censuses on every run, Pirates claim up to `82.3%` of macro-regions (`363/441` in Continents seed `713`), Guarani collapses to `0.9%-5.7%`, and deep cave biomes (`minecraft:dripstone_caves`, `terralith:cave/*`, `yungscavebiomes:lost_caves`) dictate surface regional culture.
- **Hypothesis:** Macro-region classification queries a single subsurface voxel rather than sampling regional surface biomes.
- **Measured Evidence:** `worldgen_matrix_runs.json` logs `terralith:cave/mantle_caves` and `yungscavebiomes:lost_caves` under `hausa`/`haudenosaunee` `sampleCenterBiomesByCulture`; `REG-JAVA-01` confirms `RegionalCulturePolicy.select(..., COAST)` returns `"pirates"` 21/21 times.
- **Confirmed Root Cause:** `RegionalCultures.java:25-29` queries `getNoiseBiome(rx >> 2, 16, rz >> 2, ...)` — hardcoded single point at `quartY = 16` (`Y = 64`), which falls underground in raised terrain and treats any river/shore pixel as `Climate.COAST -> pirates`.

## RC-04: Unbounded Palisade Rings Clipping Buildings & Breaching Rivers (`DEF-005`, `DEF-006`)
- **Symptom:** Palisades slice directly through `rev17_bark_longhouse_large` and exclude `three_sisters_field` (`haudenosaunee_seed713_-28_-22`), strand `watchtower` outside (`nordic_seed713_1_-30`), and break open across a 15-block river gorge (`nordic_seed713_96_434`).
- **Hypothesis:** Palisade geometry uses fixed radii detached from placed lot boxes and local water channels.
- **Measured Evidence:** `720`-settlement simulation finds `120/120` wall-outlier settlements in Haudenosaunee (`213`), Hausa (`720`), and Nordic (`484`); real `.mca` maps (`nordic_seed713_96_434_08_hydrology.png`) show the river slicing both sides of the palisade.
- **Confirmed Root Cause:** `HaudenosauneeSettlement.java:119` (`rx=48, rz=45`), `NordicSettlement.java:133` (`rx=48, rz=48`), and `CompatCompositionPlanner.offsetsForZone` ignore actual bounding-box corners and hydrological continuity.

## RC-05: Compat `catalog_*` Pedestals, Duplication, Striped Roofs & Missing `wooden_bench` (`DEF-007`..`DEF-011`)
- **Symptom:** Compat monuments spawn on 4-5 block vertical cobble towers facing `Rotation.NONE`, Bountiful posts duplicate native kiosks, all 66 `catalog_*` templates display identical striped diagonal roofs with open gables and floating hives, and `rev16..rev21_bounty_board_kiosk` kiosks lack seating benches.
- **Confirmed Root Causes:** (1) `CatalogSettlementPlacer.java:33,53,71,86` hardcodes `quartY=16`, `hasBountyBoardAlready=false`, `Rotation.NONE`, and `abs(deltaY)<=6`; (2) `CompatStructureRegistry.java:127-172` and the 66 `catalog_*` NBTs share a uniform open-gable stair pattern; (3) `ArchitecturalBlocks.java` lacks `wooden_bench` referenced by kiosk NBTs.

## RC-06: Live Chunk Load-Order Non-Determinism & Vegetation Gaps (`DEF-013`, `DEF-015`)
- **Symptom:** Pure Java simulation determinism passes (`determinismDigestRun1 == determinismDigestRun2`), yet loading fixed vanilla chunks North-South first vs East-West first yields different block digests (`d9ca4781... != 68d2cf6c...`), alongside floating leaf canopies, untouched street birches, bamboo intrusions, and Branched limbs piercing roofs (`200` damaged tree blocks in `maya_seed713_-96_172`).
- **Confirmed Root Cause:** `TreeConflictResolver.java:27-75` and adjacent `postProcess` placements mutate/clear blocks across chunk seams asymmetrically without trunk-to-crown flood clearing or bamboo/Branched limb handling.
