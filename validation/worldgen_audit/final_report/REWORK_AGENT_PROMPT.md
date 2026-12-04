# TribesOfMCA 16.0.8 — Targeted Rework Agent Prompt

Implement the fixes verified by the hybrid worldgen audit (`WORLDGEN_AUDIT_DEFECTS.json` & `WORLDGEN_AUDIT_ROOT_CAUSES.md`) WITHOUT re-introducing overbuilding.

## Mandatory Engineering Order (Fix P0 Before P1)
1. **P0 (`DEF-001`):** Replace `#tribesofmca:has_cultural_village` (`#minecraft:is_overworld`) with per-culture biome tags and add a fast 5-point surface terrain/water gate in `HausaSettlement.java:147-179` before the 1,089-offset lot loop.
2. **P0 (`DEF-002`, `DEF-003`):** Fix `minY() + 2` in `HaudenosauneePathPiece.java:70-78`, `HausaPathPiece.java:70-78`, `MayaPathPiece.java:81-88`, and `NordicPathPiece.java:73-81` to pass threshold Y instead of underground boundingBox `minY`; build continuous 1:1 stairs when `|deltaY| > 1`.
3. **P1 (`DEF-004`):** Change `RegionalCultures.java:25-29` from single-point `quartY=16` to a cached surface-elevation sample grid ignoring subterranean cave biomes (`*cave*`, `prismachasm`) and prevent deep-ocean pixels from locking inland landmasses to Pirates.
4. **P1 (`DEF-005`, `DEF-006`):** Size Haudenosaunee/Hausa/Nordic palisade ellipses dynamically from placed lot corners and prevent river breaches inside walled centers.
5. **P1 (`DEF-007`..`DEF-010`):** Fix `CatalogSettlementPlacer.java` (`quartY=16`, literal `false` dup flags at L53, hardcoded `Rotation.NONE` at L71/L102, `abs(deltaY)<=2` pedestal cap) and register `tribesofmca:wooden_bench` or remap the 6 `rev16..rev21_bounty_board_kiosk` NBTs.
6. **P1/P2 (`DEF-011`..`DEF-016`):** Upgrade `TreeConflictResolver.java` for full connected canopy + bamboo clearing strictly clipped to active `BoundingBox`, fix `rev18_gida_large` blocked doors & 66 `catalog_*` striped open-gable roofs/floating hives.

## Acceptance Gates (Must Pass After Fixes)
- `./gradlew.bat check` PASS
- `/locate structure tribesofmca:hausa_village` < `1.5s` across vanilla, terralith, tectonic r=16
- Live navigation reachability in `WorldgenAuditProbe` >= `90%` (`98` test routes currently `0%`)
- `load_order_and_persistence.json` NS == EW chunk digest (`identical: true`)
- `WorldgenAuditRegressionSuite` & `run_regressions.py` report bugs resolved.
