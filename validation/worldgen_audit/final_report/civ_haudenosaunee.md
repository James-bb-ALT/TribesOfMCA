# Civilization Audit Report: `HAUDENOSAUNEE`

- **Isolated NBT Inventory (Layer B):** `46` templates (`11` flagged in `isolated_audit_summary.json`).
- **Mass Simulation (Layer C, N=120):** entropy `4.068` bits, Jaccard `0.611`, wall-outlier settlements `120/120`, critical foundations >=8 `33/120` (max `19`), water conflicts `98/120`.
- **Natural Minecraft Matrix (Layer E, 12 runs):** `768/5292` macro-regions (`14.5%`), `4` located settlements, `1` deep `.mca` audited, live nav `0/13`.

## Deep Natural Settlements Audited

- `haudenosaunee_seed713_-28_-22` (`tectonic` seed=713, biome=`minecraft:plains`, pieces=14, cut=0, fill=0, maxFound=4, trees=52)

## Correlated Defects

- **[DEF-002 | CRITICAL]** 0/98 live NPC and horse navigation routes reachable (0.0%) across natural settlements (`src/main/java/dev/arandu/tribes/HaudenosauneePathPiece.java:70-78; HausaPathPiece.java:70-78; MayaPathPiece.java:81-88; NordicPathPiece.java:73-81; CatalogSettlementPlacer.java:86`)
- **[DEF-003 | CRITICAL]** buildEntranceStairs passes h.minY()+2, excavating sunken plank stair trenches in front of gates and doors (`src/main/java/dev/arandu/tribes/HaudenosauneePathPiece.java:71,78; HausaPathPiece.java:71,78; MayaPathPiece.java:82,88; NordicPathPiece.java:74,81`)
- **[DEF-004 | HIGH]** Single-point quartY=16 macro-region sampling causes 44-82% Pirates coast lock and cave biomes selecting surface cultures (`src/main/java/dev/arandu/tribes/RegionalCultures.java:25-29; src/main/java/dev/arandu/tribes/politics/RegionalCulturePolicy.java:11-25`)
- **[DEF-005 | HIGH]** Systemic wall-outlier buildings & palisade-lot overlaps across walled civilizations (100% in sim + live tectonic) (`src/main/java/dev/arandu/tribes/HaudenosauneeSettlement.java:119; NordicSettlement.java:133; HaudenosauneePalisadePiece.java; CatalogSettlementPlacer.java:78`)
- **[DEF-007 | HIGH]** Catalog compat structures sit on inaccessible 4-5 block steep cobble pedestals with Rotation.NONE (`src/main/java/dev/arandu/tribes/CatalogSettlementPlacer.java:33,71,86-102; src/main/java/dev/arandu/tribes/politics/ArchitecturalCategory.java:13`)
- **[DEF-008 | HIGH]** 66/66 catalog_*.nbt compat templates share uniform generic cobble box shells, striped diagonal roofs, and open gables (`src/main/java/dev/arandu/tribes/living/CompatStructureRegistry.java:127-172`)
- **[DEF-009 | HIGH]** Unregistered tribesofmca:wooden_bench vanishes to air in all rev16..rev21 bounty board kiosks (`src/main/java/dev/arandu/tribes/ArchitecturalBlocks.java; NBT palettes of rev16..rev21_bounty_board_kiosk.nbt`)
- **[DEF-010 | MEDIUM]** CatalogSettlementPlacer hardcodes hasBountyBoardAlready=false, spawning duplicate Bountiful boards beside native kiosks (`src/main/java/dev/arandu/tribes/CatalogSettlementPlacer.java:53; src/main/java/dev/arandu/tribes/living/CompatCompositionPlanner.java:192`)
- **[DEF-011 | MEDIUM]** Floating unsupported beehives in 6/6 catalog_apiary templates + 47 floating lantern/decor NBT defects (`NBT templates under src/main/resources/data/tribesofmca/structures/modular/*/catalog_apiary.nbt`)
- **[DEF-014 | HIGH]** Excessive vertical foundations (4-6 live, up to 23 simulated), 66,945-block cliff cuts, and overhanging Pirata coastal aprons (`src/main/java/dev/arandu/tribes/AdaptiveTerrainHelper.java; src/main/java/dev/arandu/tribes/politics/TerritorialAnalyzer.java; PiratesSettlement.java`)
- **[DEF-015 | HIGH]** Chunk load-order non-determinism (North-South vs East-West digests differ on fixed seed 713) (`TreeConflictResolver.java; CatalogSettlementPlacer.java; postProcess chunk-edge mutations`)
- **[DEF-016 | MEDIUM]** 25 Invalid Jigsaw orientations, 6 unregistered blocks, and 1 roof gap in isolated 337-template corpus (`src/main/resources/data/tribesofmca/structures/**/*.nbt`)

## Sample Screenshots (`8` total)

- `haudenosaunee_seed713_-28_-22` (`aerial`): [haudenosaunee_seed713_-28_-22_aerial.png](../../real_screenshots/tectonic_seed713/haudenosaunee_seed713_-28_-22_aerial.png)
- `haudenosaunee_seed713_-28_-22` (`top_ortho`): [haudenosaunee_seed713_-28_-22_top_ortho.png](../../real_screenshots/tectonic_seed713/haudenosaunee_seed713_-28_-22_top_ortho.png)
- `haudenosaunee_seed713_-28_-22` (`iso_ne`): [haudenosaunee_seed713_-28_-22_iso_ne.png](../../real_screenshots/tectonic_seed713/haudenosaunee_seed713_-28_-22_iso_ne.png)
- `haudenosaunee_seed713_-28_-22` (`iso_sw`): [haudenosaunee_seed713_-28_-22_iso_sw.png](../../real_screenshots/tectonic_seed713/haudenosaunee_seed713_-28_-22_iso_sw.png)
- `haudenosaunee_seed713_-28_-22` (`street_ground`): [haudenosaunee_seed713_-28_-22_street_ground.png](../../real_screenshots/tectonic_seed713/haudenosaunee_seed713_-28_-22_street_ground.png)
- `haudenosaunee_seed713_-28_-22` (`plaza_center`): [haudenosaunee_seed713_-28_-22_plaza_center.png](../../real_screenshots/tectonic_seed713/haudenosaunee_seed713_-28_-22_plaza_center.png)
- `haudenosaunee_seed713_-28_-22` (`closeup_rev17_palisade_gate`): [haudenosaunee_seed713_-28_-22_closeup_rev17_palisade_gate.png](../../real_screenshots/tectonic_seed713/haudenosaunee_seed713_-28_-22_closeup_rev17_palisade_gate.png)
- `haudenosaunee_seed713_-28_-22` (`closeup_rev17_bounty_board_kiosk`): [haudenosaunee_seed713_-28_-22_closeup_rev17_bounty_board_kiosk.png](../../real_screenshots/tectonic_seed713/haudenosaunee_seed713_-28_-22_closeup_rev17_bounty_board_kiosk.png)
