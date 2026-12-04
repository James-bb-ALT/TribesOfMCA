# Civilization Audit Report: `GUARANI`

- **Isolated NBT Inventory (Layer B):** `48` templates (`20` flagged in `isolated_audit_summary.json`).
- **Mass Simulation (Layer C, N=120):** entropy `3.908` bits, Jaccard `0.626`, wall-outlier settlements `0/120`, critical foundations >=8 `53/120` (max `20`), water conflicts `93/120`.
- **Natural Minecraft Matrix (Layer E, 12 runs):** `276/5292` macro-regions (`5.2%`), `3` located settlements, `2` deep `.mca` audited, live nav `0/6`.

## Deep Natural Settlements Audited

- `guarani_seed713_-368_424` (`tectonic` seed=713, biome=`minecraft:bamboo_jungle`, pieces=12, cut=0, fill=0, maxFound=1, trees=200)
- `guarani_seed713_37_527` (`modpack_full_worldgen_compat` seed=713, biome=`minecraft:plains`, pieces=14, cut=0, fill=0, maxFound=1, trees=52)

## Correlated Defects

- **[DEF-002 | CRITICAL]** 0/98 live NPC and horse navigation routes reachable (0.0%) across natural settlements (`src/main/java/dev/arandu/tribes/HaudenosauneePathPiece.java:70-78; HausaPathPiece.java:70-78; MayaPathPiece.java:81-88; NordicPathPiece.java:73-81; CatalogSettlementPlacer.java:86`)
- **[DEF-004 | HIGH]** Single-point quartY=16 macro-region sampling causes 44-82% Pirates coast lock and cave biomes selecting surface cultures (`src/main/java/dev/arandu/tribes/RegionalCultures.java:25-29; src/main/java/dev/arandu/tribes/politics/RegionalCulturePolicy.java:11-25`)
- **[DEF-007 | HIGH]** Catalog compat structures sit on inaccessible 4-5 block steep cobble pedestals with Rotation.NONE (`src/main/java/dev/arandu/tribes/CatalogSettlementPlacer.java:33,71,86-102; src/main/java/dev/arandu/tribes/politics/ArchitecturalCategory.java:13`)
- **[DEF-008 | HIGH]** 66/66 catalog_*.nbt compat templates share uniform generic cobble box shells, striped diagonal roofs, and open gables (`src/main/java/dev/arandu/tribes/living/CompatStructureRegistry.java:127-172`)
- **[DEF-009 | HIGH]** Unregistered tribesofmca:wooden_bench vanishes to air in all rev16..rev21 bounty board kiosks (`src/main/java/dev/arandu/tribes/ArchitecturalBlocks.java; NBT palettes of rev16..rev21_bounty_board_kiosk.nbt`)
- **[DEF-010 | MEDIUM]** CatalogSettlementPlacer hardcodes hasBountyBoardAlready=false, spawning duplicate Bountiful boards beside native kiosks (`src/main/java/dev/arandu/tribes/CatalogSettlementPlacer.java:53; src/main/java/dev/arandu/tribes/living/CompatCompositionPlanner.java:192`)
- **[DEF-011 | MEDIUM]** Floating unsupported beehives in 6/6 catalog_apiary templates + 47 floating lantern/decor NBT defects (`NBT templates under src/main/resources/data/tribesofmca/structures/modular/*/catalog_apiary.nbt`)
- **[DEF-012 | HIGH]** Blocked interior doors (rev18_gida_large, rev16_oga_small) & 16 inaccessible POIs/beds in isolated NBTs (`NBT interior layouts flagged in validation/worldgen_audit/isolated_templates/isolated_audit_summary.json`)
- **[DEF-013 | HIGH]** TreeConflictResolver gaps, severed floating tree canopies, bamboo intrusions, and Branched tree collisions (`src/main/java/dev/arandu/tribes/TreeConflictResolver.java:27-75`)
- **[DEF-014 | HIGH]** Excessive vertical foundations (4-6 live, up to 23 simulated), 66,945-block cliff cuts, and overhanging Pirata coastal aprons (`src/main/java/dev/arandu/tribes/AdaptiveTerrainHelper.java; src/main/java/dev/arandu/tribes/politics/TerritorialAnalyzer.java; PiratesSettlement.java`)
- **[DEF-015 | HIGH]** Chunk load-order non-determinism (North-South vs East-West digests differ on fixed seed 713) (`TreeConflictResolver.java; CatalogSettlementPlacer.java; postProcess chunk-edge mutations`)
- **[DEF-016 | MEDIUM]** 25 Invalid Jigsaw orientations, 6 unregistered blocks, and 1 roof gap in isolated 337-template corpus (`src/main/resources/data/tribesofmca/structures/**/*.nbt`)

## Sample Screenshots (`17` total)

- `guarani_seed713_-368_424` (`aerial`): [guarani_seed713_-368_424_aerial.png](../../real_screenshots/tectonic_seed713/guarani_seed713_-368_424_aerial.png)
- `guarani_seed713_-368_424` (`top_ortho`): [guarani_seed713_-368_424_top_ortho.png](../../real_screenshots/tectonic_seed713/guarani_seed713_-368_424_top_ortho.png)
- `guarani_seed713_-368_424` (`iso_ne`): [guarani_seed713_-368_424_iso_ne.png](../../real_screenshots/tectonic_seed713/guarani_seed713_-368_424_iso_ne.png)
- `guarani_seed713_-368_424` (`iso_sw`): [guarani_seed713_-368_424_iso_sw.png](../../real_screenshots/tectonic_seed713/guarani_seed713_-368_424_iso_sw.png)
- `guarani_seed713_-368_424` (`street_ground`): [guarani_seed713_-368_424_street_ground.png](../../real_screenshots/tectonic_seed713/guarani_seed713_-368_424_street_ground.png)
- `guarani_seed713_-368_424` (`plaza_center`): [guarani_seed713_-368_424_plaza_center.png](../../real_screenshots/tectonic_seed713/guarani_seed713_-368_424_plaza_center.png)
- `guarani_seed713_-368_424` (`closeup_rev16_bounty_board_kiosk`): [guarani_seed713_-368_424_closeup_rev16_bounty_board_kiosk.png](../../real_screenshots/tectonic_seed713/guarani_seed713_-368_424_closeup_rev16_bounty_board_kiosk.png)
- `guarani_seed713_37_527` (`aerial`): [guarani_seed713_37_527_aerial.png](../../real_screenshots/modpack_full_worldgen_compat_seed713/guarani_seed713_37_527_aerial.png)
