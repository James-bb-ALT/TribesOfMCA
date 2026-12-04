# NAVAL_REWORK_PLAN.md — Cultural Ships Geometry, Texture & Visual Refinement

## Goal
Perform a surgical visual, geometric, textural, rigging, seating, and metadata rework of the **26 vessels** in `culturalships` (Minecraft Forge `1.20.1`, Small Ships `2.0.2-forge-1.20.1`), preserving approved artistic identity, entity IDs, container capacities, crafting recipes, AI/professions hooks, and the 3 unmodified Small Ships benchmark hulls (`nordic_drakkar`, `pirate_brigg`, `pirate_galleon`).

## Vessel Classification & Scope
- **Total Vessels:** 26 across 6 civilizations (`guarani`, `haudenosaunee`, `hausa`, `maya`, `nordic`, `pirate`)
- **Custom Rework Targets:** 23 models generated via `culturalships/tools/`
- **Benchmark Small Ships (Preserve Intact):**
  - `nordic_drakkar` -> `smallships:drakkar`
  - `pirate_brigg` -> `smallships:brigg`
  - `pirate_galleon` -> `smallships:galleon`

## Phases
- **Phase A — Baseline Audit & Infrastructure (Completed/Finalized):**
  - Copy all 49 baseline screenshots from `culturalships/run/screenshots/` to `validation/naval_rework/before/`.
  - Visually inspect all 49 screenshots and trace generator + Small Ships + Villager rendering root causes.
  - Initialize tracking documents (`NAVAL_REWORK_*`).
- **Phase B — Automated Geometry Validator & Shared Parametric Core:**
  - Build `culturalships/tools/geometry_validator.py` checking watertight station seams, bow/stern stem convergence, gunwale continuity, UV bounds, passenger/canopy clearance, and oar thwart alignment.
  - Refactor `hull_builders.py` to build lofted rotated strakes/bilge/floor/gunwales across 7 hull profiles (`DUGOUT`, `BARK_CANOE`, `RIVER_PIROGUE`, `MAYA_CANOE`, `CLINKER`, `OCEAN_MERCHANT`, `FAST_SAIL`), watertight integrated stems/transoms, curved cambered sails (`DrakkarSailModel`-grade square sails + rotated/cambered triangular gaff/jib sails), and proper rigging/oars.
  - Refine `texture_painter.py` textures per civilization material (carved hardwood grain, subtle stitched birch-bark seams without picket stripes, broad planked pirogues with indigo stripe/woven awning, genuine palm-thatch shingle texture, weathered Nordic clinker planks, and distinct Pirate oak/trim/rigging/gunport styling).
- **Phase C — Canoe & River Craft Refinement (Guarani, Haudenosaunee, Hausa):**
  - Eliminates station gaps, detached bow blocks, picket stripes, awkward prow/stern caps, and low canopies; adds authentic cultural silhouettes, woven Hausa cargo/awning, and clean crew benching.
- **Phase D — Maya Canoe Series & Priority `maya_covered_merchant_canoe`:**
  - Eliminates bow gaps and yellow plank-striped thatch; adds raised arched ridge-pole palm-thatch pavilion with generous passenger headroom and clear cargo stowage.
- **Phase E — Nordic Clinker Fleet:**
  - Refines `nordic_fishing_boat`, `nordic_karvi`, `nordic_knarr`, `nordic_snekkja`, and `nordic_longship` with continuous dragon/serpent stemhead integration, clinker belly cambered curvature, curved belly sails, non-clipping shields/oarlocks, and steering oar alignment; checks cohesion beside `nordic_drakkar`.
- **Phase F — Pirate Ocean Fleet & Priority `pirate_frigate`:**
  - Differentiates `pirate_boat`, `pirate_sloop` (single gaff+jib), `pirate_schooner` (2-masted gaff+topsails), `pirate_brigantine` (2-masted mixed square+gaff+hatch cargo), and flagship `pirate_frigate` (3-masted sleek hull, flush forecastle & quarterdeck, recessed gunports, multi-tier cambered sails, deadeye rigging, clean helm/deck clearance); checks cohesion beside `pirate_brigg` and `pirate_galleon`.
- **Phase G — Passenger Posture, Seat Calibration & Mixin Integration:**
  - Fix vanilla `VillagerModel` standing lock when mounted on open-bench seats via targeted client `VillagerModel` sitting-leg Mixin when `shouldOccupantSit`.
  - Calibrate `CulturalShipCatalog` seat `(v, y, h)` coordinates so paddlers/rowers sit cleanly on thwarts aligned to oars/paddles, passengers clear canopies with generous headroom, and ocean deck officers stand properly on deck planks.
  - Verify both vanilla `Villager` and MCA NPCs (`minecraft-comes-alive`).
- **Phase H — Real Client 1920x1080 Inspection, Comparisons, Full Gradle & Final Verification:**
  - Add an opt-in high-res (`1920x1080`) multi-angle verification mode to `CulturalShipsClientShowcase` capturing all 26 vessels, 6 fleet fronts/rears, closeups (bow, stern, canopy interior, sail states, waterline/bottom, cargo), and seated crew views into `validation/naval_rework/{after,closeups,fleet_overviews,passenger_tests}/`.
  - Build automated side-by-side comparison sheets in `validation/naval_rework/comparisons/`.
  - Visually verify every single screenshot and re-run `:check :culturalships:check :jar :culturalships:jar --no-daemon`.
