# Determinism, Load-Order Sensitivity, Persistence & Chunk-Boundary Report

## 1. Procedural Planning Determinism (Layer C — Java Mass Sim & SimLab)
- **Mass Simulation (`720` settlements, 2 identical passes):** `determinismDigestRun1 = 204a6665a1f6130a8e36873d0b9df7f0ceec21348536b938c050ab1a31dc9516` == `determinismDigestRun2 = 204a6665a1f6130a8e36873d0b9df7f0ceec21348536b938c050ab1a31dc9516` (`deterministic = true`). Isolated lot planning arithmetic is seed-deterministic.
- **SimLab 60-day run:** `deterministicDigest = f5431e42d5e4cef6`, `totalViolations = 0`.

## 2. Real Minecraft Chunk Load-Order Divergence (Layer E — `load_order_and_persistence.json`)
- **Probe target:** Fixed settlement bounding chunks on vanilla seed `713` loaded North-South first (`load_ns`) vs East-West first (`load_ew`).
- **North-South digest:** `d9ca478179c989d39a50cf6ac2f69a02d595a56b890f6cc3a1ebb6bfb0179a7c`
- **East-West digest:**   `68d2cf6c4a9de26c555ced873faf23761d180ce78ad3c9a68245b2f3ee5ef77e`
- **Identical:** `False` (**FAILED** — load-order dependent block mutation across chunk boundaries!).
- **Confirmed mechanisms:** `CompatCompositionPlanner` & `CatalogSettlementPlacer` / `postProcess` mutating shared chunk neighbor columns, `TreeConflictResolver` cross-chunk felling, and vanilla decorative vegetation placement depending on adjacent chunk readiness.

## 3. World Reload Persistence (`persist_1` vs `persist_2` at `1032, 1032`)
- **Sample center:** `[1032, 1032]`
- **Before reload:** `pois = 21`, `entities = 0`
- **After reload:**  `pois = 21`, `entities = 0`
- POI blocks survive save/reload (`21 -> 21`), though newly chunk-loaded settlements at probe scan start with `registeredPoiCount = 0` in vanilla village PointOfInterestStorage until villagers acquire them and `entities = 0` before active villager spawning.

## 4. Chunk-Boundary & Water/Tree Clipping Impacts
- **Palisade-River & Cross-Piece Seams:** `nordic_seed713_96_434` shows a north-south river channel breaching the circular palisade across adjacent chunks, leaving submerged bed & open perimeter.
- **Damaged Trees / Severed Canopies:** Up to `200` damaged tree blocks recorded in `maya_seed713_-96_172` and `172` in `guarani_seed713_-368_424`, with severed canopies confirmed in screenshots (`guarani_seed713_37_527`).
