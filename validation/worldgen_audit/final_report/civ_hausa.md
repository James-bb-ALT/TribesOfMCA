# Civilization Audit Report: `HAUSA`

- **Isolated NBT Inventory (Layer B):** `46` templates (`9` flagged in `isolated_audit_summary.json`).
- **Mass Simulation (Layer C, N=120):** entropy `4.059` bits, Jaccard `0.713`, wall-outlier settlements `120/120`, critical foundations >=8 `36/120` (max `23`), water conflicts `78/120`.
- **Natural Minecraft Matrix (Layer E, 12 runs):** `366/5292` macro-regions (`6.9%`), `0` located settlements, `0` deep `.mca` audited, live nav `0/0`.

## Deep Natural Settlements Audited

- **0 deep natural settlements spawned** across 12 matrix runs (`DEF-001` server `/locate` stall 84.9s-534.1s).

## Correlated Defects

- **[DEF-001 | CRITICAL]** hausa_village /locate and ChunkGenerator structure search causes 84.9s-534.1s server freezes and 0/12 natural spawns (`src/main/resources/data/tribesofmca/worldgen/structure/hausa_village.json:3; src/main/resources/data/tribesofmca/tags/worldgen/biome/has_cultural_village.json:3; src/main/java/dev/arandu/tribes/HausaSettlement.java:147-179`)
- **[DEF-002 | CRITICAL]** 0/98 live NPC and horse navigation routes reachable (0.0%) across natural settlements (`src/main/java/dev/arandu/tribes/HaudenosauneePathPiece.java:70-78; HausaPathPiece.java:70-78; MayaPathPiece.java:81-88; NordicPathPiece.java:73-81; CatalogSettlementPlacer.java:86`)
- **[DEF-003 | CRITICAL]** buildEntranceStairs passes h.minY()+2, excavating sunken plank stair trenches in front of gates and doors (`src/main/java/dev/arandu/tribes/HaudenosauneePathPiece.java:71,78; HausaPathPiece.java:71,78; MayaPathPiece.java:82,88; NordicPathPiece.java:74,81`)
- **[DEF-004 | HIGH]** Single-point quartY=16 macro-region sampling causes 44-82% Pirates coast lock and cave biomes selecting surface cultures (`src/main/java/dev/arandu/tribes/RegionalCultures.java:25-29; src/main/java/dev/arandu/tribes/politics/RegionalCulturePolicy.java:11-25`)
- **[DEF-005 | HIGH]** Systemic wall-outlier buildings & palisade-lot overlaps across walled civilizations (100% in sim + live tectonic) (`src/main/java/dev/arandu/tribes/HaudenosauneeSettlement.java:119; NordicSettlement.java:133; HaudenosauneePalisadePiece.java; CatalogSettlementPlacer.java:78`)
- **[DEF-007 | HIGH]** Catalog compat structures sit on inaccessible 4-5 block steep cobble pedestals with Rotation.NONE (`src/main/java/dev/arandu/tribes/CatalogSettlementPlacer.java:33,71,86-102; src/main/java/dev/arandu/tribes/politics/ArchitecturalCategory.java:13`)
- **[DEF-008 | HIGH]** 66/66 catalog_*.nbt compat templates share uniform generic cobble box shells, striped diagonal roofs, and open gables (`src/main/java/dev/arandu/tribes/living/CompatStructureRegistry.java:127-172`)
- **[DEF-009 | HIGH]** Unregistered tribesofmca:wooden_bench vanishes to air in all rev16..rev21 bounty board kiosks (`src/main/java/dev/arandu/tribes/ArchitecturalBlocks.java; NBT palettes of rev16..rev21_bounty_board_kiosk.nbt`)
- **[DEF-010 | MEDIUM]** CatalogSettlementPlacer hardcodes hasBountyBoardAlready=false, spawning duplicate Bountiful boards beside native kiosks (`src/main/java/dev/arandu/tribes/CatalogSettlementPlacer.java:53; src/main/java/dev/arandu/tribes/living/CompatCompositionPlanner.java:192`)
- **[DEF-011 | MEDIUM]** Floating unsupported beehives in 6/6 catalog_apiary templates + 47 floating lantern/decor NBT defects (`NBT templates under src/main/resources/data/tribesofmca/structures/modular/*/catalog_apiary.nbt`)
- **[DEF-012 | HIGH]** Blocked interior doors (rev18_gida_large, rev16_oga_small) & 16 inaccessible POIs/beds in isolated NBTs (`NBT interior layouts flagged in validation/worldgen_audit/isolated_templates/isolated_audit_summary.json`)
- **[DEF-014 | HIGH]** Excessive vertical foundations (4-6 live, up to 23 simulated), 66,945-block cliff cuts, and overhanging Pirata coastal aprons (`src/main/java/dev/arandu/tribes/AdaptiveTerrainHelper.java; src/main/java/dev/arandu/tribes/politics/TerritorialAnalyzer.java; PiratesSettlement.java`)
- **[DEF-015 | HIGH]** Chunk load-order non-determinism (North-South vs East-West digests differ on fixed seed 713) (`TreeConflictResolver.java; CatalogSettlementPlacer.java; postProcess chunk-edge mutations`)
- **[DEF-016 | MEDIUM]** 25 Invalid Jigsaw orientations, 6 unregistered blocks, and 1 roof gap in isolated 337-template corpus (`src/main/resources/data/tribesofmca/structures/**/*.nbt`)

## Sample Screenshots (`0` total)

