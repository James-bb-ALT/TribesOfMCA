# Civilization Audit Report: `NORDIC`

- **Isolated NBT Inventory (Layer B):** `65` templates (`50` flagged in `isolated_audit_summary.json`).
- **Mass Simulation (Layer C, N=120):** entropy `4.27` bits, Jaccard `0.589`, wall-outlier settlements `120/120`, critical foundations >=8 `34/120` (max `19`), water conflicts `92/120`.
- **Natural Minecraft Matrix (Layer E, 12 runs):** `812/5292` macro-regions (`15.3%`), `13` located settlements, `5` deep `.mca` audited, live nav `0/47`.

## Deep Natural Settlements Audited

- `nordic_seed713_96_434` (`vanilla` seed=713, biome=`minecraft:old_growth_birch_forest`, pieces=9, cut=9498, fill=1743, maxFound=5, trees=179)
- `nordic_seed713_-379_109` (`continents` seed=713, biome=`minecraft:snowy_plains`, pieces=9, cut=0, fill=0, maxFound=0, trees=5)
- `nordic_seed713_39_36` (`terralith` seed=713, biome=`minecraft:old_growth_spruce_taiga`, pieces=13, cut=0, fill=0, maxFound=2, trees=200)
- `nordic_seed713_-24_-160` (`terralith` seed=713, biome=`minecraft:old_growth_birch_forest`, pieces=8, cut=0, fill=0, maxFound=1, trees=200)
- `nordic_seed713_1_-30` (`tectonic` seed=713, biome=`minecraft:flower_forest`, pieces=14, cut=0, fill=0, maxFound=1, trees=200)

## Correlated Defects

- **[DEF-002 | CRITICAL]** 0/98 live NPC and horse navigation routes reachable (0.0%) across natural settlements (`src/main/java/dev/arandu/tribes/HaudenosauneePathPiece.java:70-78; HausaPathPiece.java:70-78; MayaPathPiece.java:81-88; NordicPathPiece.java:73-81; CatalogSettlementPlacer.java:86`)
- **[DEF-003 | CRITICAL]** buildEntranceStairs passes h.minY()+2, excavating sunken plank stair trenches in front of gates and doors (`src/main/java/dev/arandu/tribes/HaudenosauneePathPiece.java:71,78; HausaPathPiece.java:71,78; MayaPathPiece.java:82,88; NordicPathPiece.java:74,81`)
- **[DEF-004 | HIGH]** Single-point quartY=16 macro-region sampling causes 44-82% Pirates coast lock and cave biomes selecting surface cultures (`src/main/java/dev/arandu/tribes/RegionalCultures.java:25-29; src/main/java/dev/arandu/tribes/politics/RegionalCulturePolicy.java:11-25`)
- **[DEF-005 | HIGH]** Systemic wall-outlier buildings & palisade-lot overlaps across walled civilizations (100% in sim + live tectonic) (`src/main/java/dev/arandu/tribes/HaudenosauneeSettlement.java:119; NordicSettlement.java:133; HaudenosauneePalisadePiece.java; CatalogSettlementPlacer.java:78`)
- **[DEF-006 | HIGH]** River channel bisects Nordic palisade wall leaving wide open perimeter breach and submerged riverbed (`src/main/java/dev/arandu/tribes/NordicPalisadePiece.java; src/main/java/dev/arandu/tribes/NordicSettlement.java:133`)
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

- `nordic_seed713_96_434` (`aerial`): [nordic_seed713_96_434_aerial.png](../../real_screenshots/vanilla_seed713/nordic_seed713_96_434_aerial.png)
- `nordic_seed713_96_434` (`top_ortho`): [nordic_seed713_96_434_top_ortho.png](../../real_screenshots/vanilla_seed713/nordic_seed713_96_434_top_ortho.png)
- `nordic_seed713_96_434` (`iso_ne`): [nordic_seed713_96_434_iso_ne.png](../../real_screenshots/vanilla_seed713/nordic_seed713_96_434_iso_ne.png)
- `nordic_seed713_96_434` (`iso_sw`): [nordic_seed713_96_434_iso_sw.png](../../real_screenshots/vanilla_seed713/nordic_seed713_96_434_iso_sw.png)
- `nordic_seed713_96_434` (`street_ground`): [nordic_seed713_96_434_street_ground.png](../../real_screenshots/vanilla_seed713/nordic_seed713_96_434_street_ground.png)
- `nordic_seed713_96_434` (`plaza_center`): [nordic_seed713_96_434_plaza_center.png](../../real_screenshots/vanilla_seed713/nordic_seed713_96_434_plaza_center.png)
- `nordic_seed713_96_434` (`closeup_rev21_timber_gate`): [nordic_seed713_96_434_closeup_rev21_timber_gate.png](../../real_screenshots/vanilla_seed713/nordic_seed713_96_434_closeup_rev21_timber_gate.png)
- `nordic_seed713_96_434` (`closeup_rev20_bounty_board_kiosk`): [nordic_seed713_96_434_closeup_rev20_bounty_board_kiosk.png](../../real_screenshots/vanilla_seed713/nordic_seed713_96_434_closeup_rev20_bounty_board_kiosk.png)
