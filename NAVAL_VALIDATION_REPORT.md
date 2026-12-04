# NAVAL_VALIDATION_REPORT.md

Status: **Complete (26/26 vessels cataloged, 23 custom Forge 1.20.1 entities built and verified + 3 native Small Ships hulls associated)**.

## Summary Checklists
- [x] Small Ships `2.0.2-forge-1.20.1` API & internals inspected (`SMALL_SHIPS_API_ANALYSIS.md`)
- [x] `culturalships` Gradle subproject compiles cleanly alongside `:compileJava` / `:check`
- [x] First prototype `guarani_igara_small` validated in live Minecraft client with Small Ships 2.0.2
- [x] All 13 Indigenous & River vessels generated, registered, and rendered
- [x] All Nordic & Pirate vessels + Sails implemented & associated
- [x] Technical boards & 26-vessel comparison sheet generated from real Minecraft captures
- [x] Full automated tests & dedicated server safety verified

## Observed Results Log
- **Model & Asset Generator (`python culturalships/tools/naval_generator.py`):**
  - Exited with code `0`; wired `23/23` vessels in `GeneratedCulturalShipModels.java`.
  - Produced `23` editable `.bbmodel` files in `culturalships/models_bbmodel/`, `23` Hull Java models + `8` Sail Java models, `253` hull PNG textures (`11` `Boat.Type` woods incl. `warped` & `crimson`), `253` 16×16 item icons, `253` item model JSONs, and `23` Dockyard recipe JSONs.
- **Dedicated Server Selfcheck (`.\gradlew.bat :culturalships:runServer '-Dculturalships.autocheck=true' --no-daemon`):**
  - Exited with code `0` (`BUILD SUCCESSFUL in 29s`).
  - Logged: `[SELFCHECK] PASS verified 23 live Cultural Ships entities (registered=23).`
- **Live Minecraft Client Showcase (`.\gradlew.bat :culturalships:runClient '-Dculturalships.showcase=full' --no-daemon`):**
  - Exited with code `0` (`BUILD SUCCESSFUL in 1m 44s`).
  - Captured `43` screenshots in `culturalships/run/screenshots/` (`civ_*_fleet.png`, `civ_*_reverse.png`, `harbor_26_overview.png`, `harbor_26_bow_perspective.png`, `solo_*.png` for all 26 vessels, plus `proto_01..03` earlier prototype baseline shots).
  - Visually verified after buoyancy (`renderPoseHeight`/`deck_y`) and jib/gaff fixes: dry interior floorboards/decks across all 6 civilizations, zero cross-civ entity overlap, cleanly tapered triangular jibs tucked behind forestays, fore-and-aft gaff sails with booms, broad bellied `Knarr`, and crisp red/white Small Ships-compatible sail shading.
- **Technical & Comparative Visual Boards (`python culturalships/tools/board_composer.py`):**
  - Generated `8` PNG boards in `culturalships/docs/boards/`:
    - `board_guarani.png`, `board_haudenosaunee.png`, `board_hausa.png`, `board_maya.png`, `board_nordic.png`, `board_pirate.png`
    - `board_all_26_technical.png`
    - `board_26_comparison.png`
- **Full Build & Non-Regression Verification (`.\gradlew.bat :culturalships:check :culturalships:build :check :jar --no-daemon`):**
  - Exited with code `0` (`BUILD SUCCESSFUL in 54s`, 91 tasks).
  - `:culturalships:regressionCulturalShipsCatalogTest`: `PASS CulturalShipsCatalogTest: 26 vessels, 23 custom entity classes, strict proportions & propulsion verified.`
  - Root `TribesOfMCA` suite (`:check`, `:jar`, `:reobfJar`) passed all tests with zero regressions.
  - Built Forge mod JAR: `culturalships/build/libs/CulturalShips-Forge-1.20.1-0.1.0-alpha.1.jar` (`5755216` bytes).
