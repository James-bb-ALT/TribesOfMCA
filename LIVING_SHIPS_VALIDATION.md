# LIVING SHIPS — VALIDATION LOG

## Scenarios Matrix (A–P)
- Scenario A (Guarani fishing adventure): PASSED in `LivingShipsScenariosTest` + live `:culturalships:runServer -Dculturalships.navalScenariosCheck=true` (`fishInBarrel=4`)
- Scenario B (Nordic exploration -> unknown region discovery): PASSED in `LivingShipsScenariosTest` (`RETURNING_WITH_INFORMATION` + rumor sync)
- Scenario C (Nordic contextual trade/diplomacy/raid/colony decision): PASSED in `LivingShipsScenariosTest` + `NavalSimulationManager` exploration contextual decision hook
- Scenario D (Maya, Hausa, Haudenosaunee river/coastal voyages): PASSED in `LivingShipsScenariosTest` + live `:culturalships:runServer -Dculturalships.navalScenariosCheck=true`
- Scenario E (Pirate shipboard community suspicion -> crew membership): PASSED in `LivingShipsScenariosTest`
- Scenario F (Pirate progression & real request fulfillment): PASSED in `LivingShipsScenariosTest`
- Scenario G (Player captaincy: manual sailing & AI delegation): PASSED in `LivingShipsScenariosTest` + `LivingShipsSpiBridgeTest`
- Scenario H (Functional on-board crafting, smelting, smoking, storage, sleeping & Level C deck nav): PASSED in `LivingShipsScenariosTest` + vanilla RecipeType smelting/smoking integration
- Scenario I (Armed ship variants & Small Ships `Cannonable` slots/ammo): PASSED in `LivingShipsScenariosTest` + `NavalArtilleryAdapter` / `SmallShipsRuntimeProvider`
- Scenario J (Pirate coastal port `GroundCannonEntity` & `Adaptive Defense`): PASSED in `LivingShipsScenariosTest` + `PortArtilleryManager`
- Scenario K (Vessel wreck / loss & survivor continuity): PASSED in `LivingShipsScenariosTest`
- Scenario L (Boot & land simulation WITHOUT Small Ships): PASSED on live Forge `1.20.1-47.4.28` server for both `TribesOfMCA` alone (`L_without_smallships`) AND `TribesOfMCA + CulturalShips` standby (`L2_culturalships_standby_without_smallships`), exit 0
- Scenario M (Small Ships loaded, naval integration disabled in config): PASSED in `LivingShipsScenariosTest` (`config_disabled:enableNavalIntegration`)
- Scenario N (Partial capability isolation): PASSED in `LivingShipsScenariosTest` (`capability_unavailable:shipCannons`)
- Scenario O (Save / unload / reload persistence idempotency): PASSED in `LivingShipsScenariosTest` + `LivingShipsSpiBridgeTest`
- Scenario P (Distant LOD & multiplayer player isolation): PASSED in `LivingShipsScenariosTest` + `NavalScenariosAndBenchmarkTest`

## Build & Runtime Checks Executed
- `.\gradlew.bat :check :culturalships:check :jar :culturalships:jar --max-workers=1 --no-daemon`: BUILD SUCCESSFUL (all regression suites passed, including `LivingShipsScenariosTest`, `LivingSettlementsRegressionTest`, and `LivingShipsSpiBridgeTest`).
- `.\gradlew.bat :culturalships:runServer '-Dculturalships.navalScenariosCheck=true' --no-daemon`: BUILD SUCCESSFUL (`[NAVAL_WORLD_PASS] Scenarios A-L + Professions passed! ticks=557 ...`).
- Live Forge `1.20.1-47.4.28` Production Server Matrix (`verify_living_ships_live.py`):
  - `L_without_smallships` (`TribesOfMCA` + `MCA` + `Architectury`, no Small Ships): PASS (exit 0)
  - `L2_culturalships_standby_without_smallships` (`TribesOfMCA` + `CulturalShips` standby + `MCA` + `Architectury`, no Small Ships): PASS (exit 0)
  - `full_stack_with_smallships` (`TribesOfMCA` + `CulturalShips` + `SmallShips 2.0.2` + `MCA` + `Architectury`): PASS (`Bound SmallShipsRuntimeProvider into TribesNavalBridge SPI` + `/tribes naval capabilities` + `/tribes adventure list`, exit 0)
