# Civilization Audit Report: `MAYA`

- **Isolated NBT Inventory (Layer B):** `48` templates (`19` flagged in `isolated_audit_summary.json`).
- **Mass Simulation (Layer C, N=120):** entropy `3.991` bits, Jaccard `0.662`, wall-outlier settlements `0/120`, critical foundations >=8 `32/120` (max `18`), water conflicts `80/120`.
- **Natural Minecraft Matrix (Layer E, 12 runs):** `309/5292` macro-regions (`5.8%`), `17` located settlements, `5` deep `.mca` audited, live nav `0/29`.

## Deep Natural Settlements Audited

- `maya_seed713_64_64` (`vanilla` seed=713, biome=`minecraft:sparse_jungle`, pieces=14, cut=66945, fill=5262, maxFound=4, trees=105)
- `maya_seed713_-96_172` (`modpack_full_worldgen_compat` seed=713, biome=`minecraft:bamboo_jungle`, pieces=15, cut=0, fill=0, maxFound=0, trees=200)
- `maya_seed713_-160_-191` (`tectonic` seed=713, biome=`minecraft:flower_forest`, pieces=12, cut=0, fill=0, maxFound=0, trees=72)
- `maya_seed713_39_36` (`regions_unexplored` seed=713, biome=`regions_unexplored:willow_forest`, pieces=13, cut=0, fill=0, maxFound=0, trees=200)
- `maya_seed713_101_44` (`regions_unexplored` seed=713, biome=`regions_unexplored:grassland`, pieces=9, cut=0, fill=0, maxFound=0, trees=0)

## Correlated Defects

- **[DEF-002 | CRITICAL]** 0/98 live NPC and horse navigation routes reachable (0.0%) across natural settlements (`src/main/java/dev/arandu/tribes/HaudenosauneePathPiece.java:70-78; HausaPathPiece.java:70-78; MayaPathPiece.java:81-88; NordicPathPiece.java:73-81; CatalogSettlementPlacer.java:86`)
- **[DEF-003 | CRITICAL]** buildEntranceStairs passes h.minY()+2, excavating sunken plank stair trenches in front of gates and doors (`src/main/java/dev/arandu/tribes/HaudenosauneePathPiece.java:71,78; HausaPathPiece.java:71,78; MayaPathPiece.java:82,88; NordicPathPiece.java:74,81`)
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

## Sample Screenshots (`24` total)

- `maya_seed713_64_64` (`aerial`): [maya_seed713_64_64_aerial.png](../../real_screenshots/vanilla_seed713/maya_seed713_64_64_aerial.png)
- `maya_seed713_64_64` (`top_ortho`): [maya_seed713_64_64_top_ortho.png](../../real_screenshots/vanilla_seed713/maya_seed713_64_64_top_ortho.png)
- `maya_seed713_64_64` (`iso_ne`): [maya_seed713_64_64_iso_ne.png](../../real_screenshots/vanilla_seed713/maya_seed713_64_64_iso_ne.png)
- `maya_seed713_64_64` (`iso_sw`): [maya_seed713_64_64_iso_sw.png](../../real_screenshots/vanilla_seed713/maya_seed713_64_64_iso_sw.png)
- `maya_seed713_64_64` (`street_ground`): [maya_seed713_64_64_street_ground.png](../../real_screenshots/vanilla_seed713/maya_seed713_64_64_street_ground.png)
- `maya_seed713_64_64` (`plaza_center`): [maya_seed713_64_64_plaza_center.png](../../real_screenshots/vanilla_seed713/maya_seed713_64_64_plaza_center.png)
- `maya_seed713_64_64` (`closeup_rev19_bounty_board_kiosk`): [maya_seed713_64_64_closeup_rev19_bounty_board_kiosk.png](../../real_screenshots/vanilla_seed713/maya_seed713_64_64_closeup_rev19_bounty_board_kiosk.png)
- `maya_seed713_-96_172` (`aerial`): [maya_seed713_-96_172_aerial.png](../../real_screenshots/tectonic_seed713/maya_seed713_-96_172_aerial.png)
