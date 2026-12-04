# TribesOfMCA (`16.0.8`) — Comprehensive Natural Worldgen, Architecture & Hybrid Visual Audit

- **Scope & Integrity:** Read-only investigative audit against unmodified baseline JAR `build/libs/TribesOfMCA-Forge-1.20.1-16.0.8.jar` (SHA-256: `C5F061417FADA1F8FB8059854089DD5ECE40E58D9C1DD748C0F891807C3FE897`).
- **Interactive Visual Dashboard:** [validation/worldgen_audit/final_report/dashboard.html](validation/worldgen_audit/final_report/dashboard.html)
- **Defect Catalog & Root Causes:** [WORLDGEN_AUDIT_DEFECTS.json](WORLDGEN_AUDIT_DEFECTS.json) | [WORLDGEN_AUDIT_ROOT_CAUSES.md](WORLDGEN_AUDIT_ROOT_CAUSES.md) | [WORLDGEN_AUDIT_CORRECTIONS.md](WORLDGEN_AUDIT_CORRECTIONS.md)

## 1. Hybrid Coverage Summary (Layers A–E)
| Layer | Metric / Artifact | Result |
| --- | --- | --- |
| A / B | Isolated 337 `.nbt` Inventory + Block Validator | `337/337` inspected; `155` flagged (`137` disconnected/floating, `25` invalid jigsaws, `16` inaccessible POIs, `6` unregistered `wooden_bench`, `2` blocked doors, `1` roof gap) |
| B | Flat-World Real Forge 1.20.1 Cross-Check | `12` forced structures, `24/24` screenshots `1920x1080` verified visually |
| C / D | Mass Procedural Sim + 60-day SimLab | `720` settlements (`deterministic=true`), `24x11` technical maps + `12` 8-stage boards; `simlab_60d`: `0` violations, `avgStepMs=21.513` |
| E | Natural Forge Matrix (`6` configs x `2` seeds) | `12` runs completed; `40` located settlements (`15` deep `.mca` / `142` scored structures), `81` real natural PNGs (`1920x1080`) |
| E | Live Entity & Horse Navigation | **`0/98` (`0.0%`)** (`mca:male_villager` `0/81`, `minecraft:horse` `0/17`) |
| E | Chunk Load-Order NS vs EW (Vanilla 713) | **`identical=false`** (`d9ca478179c9... != 68d2cf6c4a9d...`) |
| Regressions | Java (`WorldgenAuditRegressionSuite`) + Python | **`14/14`** confirmed reproducible defect baselines |

## 2. Highest-Severity Confirmed Findings (`P0` / `P1`)
1. **[P0 | DEF-001] `hausa_village` Server Watchdog Freezes & 0/12 Natural Spawns:** Overworld-wide biome tag (`#minecraft:is_overworld`) + `1,089`-offset `planDryLot` scan causes `84.9s`–`534.1s` single-locate freezes (`485,823.8 ms` vanilla `r=16`).
2. **[P0 | DEF-002, DEF-003] Total Navigation Failure (`0/98`):** `Haudenosaunee/Hausa/Maya/NordicPathPiece` pass underground `boundingBox.minY() + 2` to `buildEntranceStairs`, digging 2-block pits at gates/doors alongside 4-6 block sheer cobble plinths.
3. **[P1 | DEF-004] Coastal Pirates Lock (`44.2%–82.3%`) & Underground Cave Culture Selection:** `RegionalCultures.at:25-29` reads single-voxel `quartY=16` (`Y=64`), hitting `dripstone_caves`, `terralith:cave/*`, and `yungscavebiomes:lost_caves`.
4. **[P1 | DEF-005, DEF-006] Palisade Outliers (`100%` Sim + Live) & River Breaches:** Circular/oval walls clip through `rev17_bark_longhouse_large`, strand `watchtower` & `three_sisters_field`, and leave a 15-block river gorge breach in `nordic_seed713_96_434`.
5. **[P1 | DEF-007..012] Compat `catalog_*` Pedestals, Generic Striped Roofs & Missing `wooden_bench`:** All 66 `catalog_*` structures share generic gapped roofs and floating hives; `CatalogSettlementPlacer` hardcodes `Rotation.NONE`, `quartY=16`, and `hasBountyBoardAlready=false`; `rev18_gida_large` has a blocked interior door.
6. **[P1 | DEF-013..015] Tree/Branched/Bamboo Clipping & Load-Order Divergence:** Up to `200` damaged tree blocks per settlement, severed floating leaf canopies, and NS != EW chunk-order mutation.

## 3. Explicitly Blocked / Out-of-Live-Scope Mods
- `biomesoplenty`, `byg`, `biomeswevegone`, `wwoo` (no local JARs installed — marked `BLOCKED` for live Forge runtime; static biome classification reviewed only).
- `vampirism` (`Vampirism-1.20.1-1.10.17.jar.disabled` locally) and `croptopia` (absent locally) — `18` Vampirism + `12` Croptopia templates audited statically/isolated, live runtime marked `BLOCKED`.

## 4. Datasets & Sub-Reports Index
- Datasets (`validation/worldgen_audit/final_report/data/`): 14 JSON + 14 CSV tables covering inventory, worldgen matrix, settlements, scored structures, foundations, terrain cuts/fills, navigation, vegetation, hydrology, diversity, compat tests, performance, defects, and coverage.
- Civilization reports: `civ_{guarani,haudenosaunee,hausa,maya,nordic,pirates}.md`
- Worldgen provider reports: `worldgen_{vanilla,terralith,tectonic,regions_unexplored,continents,modpack_full_worldgen_compat}.md`
- Per-settlement reports: `validation/worldgen_audit/settlement_reports/settlement_<id>.md` (all 15 natural settlements).
