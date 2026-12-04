# NAVAL_IMPLEMENTATION_PLAN.md

Master implementation & quality plan for **Cultural Ships** (`culturalships`), a standalone Forge 1.20.1 addon module over **Small Ships `2.0.2-forge-1.20.1`**.

---

## Architectural Goals

1. **Clean Module Isolation:**
   - Dedicated Gradle subproject `culturalships/` inside the workspace (`settings.gradle` includes `:culturalships` cleanly while keeping root `TribesOfMCA` source/tests/assets untouched).
   - Separate `mods.toml` (`modId = "culturalships"`, dependency on `forge [47,)`, `minecraft [1.20.1]`, `smallships [2.0.2,)`).
   - Integration-ready API contract (`CulturalShipCatalog`, `CulturalShipMetadata`) for future procedural port & trade integration by `TribesOfMCA`, with zero cross-coupling or modification of village generation in this phase.
2. **Reproducible Parametric Shipbuilding Pipeline (`culturalships/tools/naval_generator.py`):**
   - Parametric hull families matching real structural profiles rather than uniform scaling:
     - `DugoutHullBuilder` (Guarani igarás — thick-walled charred cedar/peroba monoxylous log profile, carved interior cavity, tapered bow/stern tips).
     - `BarkCanoeHullBuilder` (Haudenosaunee birch-bark canoes — cream stitched bark planking, spruce-root lashings, ash thwarts, high curved ends).
     - `RiverPirogueHullBuilder` (Hausa kwale-kwale, abara, river merchant — broad flat-bottomed planked river skiff/barge, high transom ends, woven cargo crates & straw canopy on merchant).
     - `MayaHullBuilder` (Maya fishing/transport/merchant/covered merchant — stepped cedar hull, carved bow/stern reliefs, broad cargo deck, thatched palm canopy on arched ribs).
     - `ClinkerHullBuilder` (Nordic fishing boat, karvi, knarr, snekkja, longship — overlapping clinker strakes, dragon/coil stemposts, wide deep-belly knarr vs sleek serpentine longship).
     - `OceanShipHullBuilder` (Pirate boat, sloop, schooner, brigantine, frigate — framed ocean hull, bowsprit, forecastle/quarterdeck steps, multi-mast yards, shrouds/ratlines, gunports).
   - Shared builders for `DeckBuilder`, `MastBuilder`, `SailBuilder`, `RiggingBuilder`, `OarBuilder`, `SeatLayoutBuilder`, `CargoDecorationBuilder`, `CanopyBuilder`.
   - Outputs per vessel:
     1. Editable Blockbench `.bbmodel` (`culturalships/models_bbmodel/<civ>/<id>.bbmodel`)
     2. Runtime Forge/Mojmap `HierarchicalModel` Java class (`Boat` hull + `SailModel` when `Sailable`)
     3. Original procedural pixel-art PNG hull textures per wood/style + sail/canopy details (`128x64` / `256x128`) + `16x16` item icon PNGs + item model JSONs
     4. `DockyardRecipe` JSON (`data/culturalships/dockyard_recipes/<id>.json`)
3. **Proportional Fleet Hierarchy (26 Vessels Across 6 Civilizations):**
   - Scale calibrated to Small Ships' `1.3x` world scale (`1 block ≈ 12.31 model px`), preserving relative proportions across sizes and cultures rather than copying conceptual board block counts verbatim.
   - Capacities, speeds, seats, container slots, draft depth, and cargo visuals scale coherently by role (fishing/scout, transport/war, broad merchant, frigate).

---

## Phased Delivery Schedule

- **Phase A:** Small Ships 2.0.2 API inspection, `SMALL_SHIPS_API_ANALYSIS.md`, tracking docs. *(Done)*
- **Phase B:** `culturalships` Forge 1.20.1 scaffolding + parametric generator + first prototype **`guarani_igara_small`**, verified with Gradle build & live Minecraft client launch + screenshot.
- **Phase C:** Remaining 12 indigenous & river vessels (Guarani medium/large, Haudenosaunee ×3, Hausa ×3, Maya ×4 including `maya_covered_merchant_canoe`).
- **Phase D:** Nordic fleet (5 original vessels + `nordic_drakkar` association with `smallships:drakkar`).
- **Phase E:** Pirate fleet (5 original vessels + `pirate_brigg` / `pirate_galleon` associations with base Small Ships).
- **Phase F:** Visual refinement, Blockbench validation, multi-angle & fleet in-game Minecraft screenshots, individual & civilization technical boards, 26-vessel comparison board.
- **Phase G:** Automated unit/domain tests, Dedicated Server safety check, full `:culturalships:check :culturalships:build` and root `:check :jar`, final runnable JARs, and `NAVAL_VALIDATION_REPORT.md`.
