# NAVAL_PROFESSIONS_VALIDATION.md

Validation ledger for **Cultural Naval Professions** (`dev.arandu.culturalships.ai.professions.*`, datapacks, `/naval` commands, `NavalCrewManager`, `NavalSimulationManager`, and `TribesNavalBridge` hooks).

## Phase A — Audit (Verified)
- Audited `CivicDevelopment`, `CivicProfessionAlignment`, `TownsteadWorkerBridge`, `McaCultureBridge`, `McaOutfitBridge`, `McaRelationshipReader`, `WardrobeCatalog`, `SettlementCompositionCatalog`, `TribesNavalBridge`, `PhysicalProduction`, `NavalCrewManager`, `NavalUtilityAI`, `NavalSimulationSavedData`, and `NavalCommands`.
- Preserved all existing `TribesOfMCA` village procedural generation, interior builders, Townstead jobs, and Cultural Ships 3D vessel models.

## Build, Regression Tests & Deliverables (Post-Final-Edit Run)
- Command: `$env:JAVA_HOME = 'C:\Users\victo\.jdks\temurin-17'; .\gradlew.bat :culturalships:check :culturalships:build :check :jar --no-daemon`
- Result: `BUILD SUCCESSFUL in 50s` (`96 actionable tasks: 85 executed, 11 up-to-date`, exit code `0`).
- `:culturalships:check` suites (all PASSED):
  - `regressionCulturalShipsCatalogTest`: `PASS CulturalShipsCatalogTest: 26 vessels, 23 custom entity classes, strict proportions & propulsion verified.`
  - `regressionNavalNavigationTest`: `PASS NavalNavigationTest: Scenarios H (narrow stream), I (low bridge), J (berth mutex), HPA* island detour & RVO verified.`
  - `regressionNavalProfessionsScenarioTest`: `PASS NavalProfessionsScenarioTest: All 10 career scenarios, datapacks, age guards & scale benchmarks verified.`
    - Covers Scenarios 1–6 across all 6 civilizations (Guarani, Haudenosaunee, Hausa, Maya, Nordic, Pirate), Scenario 7 (inland `0` naval demand), Scenario 8 (insufficient/child crew gate & `PASSENGER` role isolation), Scenario 9 (command suspension when rookies lack leadership XP + promotion of seasoned mate with `NAVAL_COMMAND`), Scenario 10 (NBT persistence roundtrip, independent per-skill XP without inflation, receipt deduplication, datapack JSON parsing, and 500-NPC scale benchmark).
  - `regressionNavalScenariosAndBenchmarkTest`: `PASS NavalScenariosAndBenchmarkTest: Scenarios domain invariants & 10/25/50/100/500 benchmarks passed.`
    - Measured RVO/L2/HPA*: `active_rvo=10 ms_per_tick=0.033`, `active_rvo=25 ms_per_tick=0.018`, `active_rvo=50 ms_per_tick=0.070`, `active_rvo=100 ms_per_tick=0.241`, `level2_abstract_500 ms_per_tick=0.0032`, `hpa_star_avg_ms=1.032 avg_expanded_nodes=63`.
  - `regressionNavalSteeringControllerTest`: `PASS NavalSteeringControllerTest: heading/PD/reef/braking + 26 vessel profiles verified.`
  - `regressionNavalStrategyAndProfileTest`: `PASS NavalStrategyAndProfileTest: 6 datapack profiles, hard gatekeeping, personality, idempotent manifest & fishing pool verified.`
- Root `TribesOfMCA` `:check` suites: all regression tasks passed (`McaRelationshipReaderTest`, `SeapostIntegrationTest`, `ShipCrewsTest`, `VillageCrewsTest`, `PhysicalBarterTest`, `PhysicalProductionTest`, `PersistenceIntegrityTest`, `PersistenceStressTest`, `TownsteadWorkerBridgeTest`, `Wardrobe400Test`, `WorksitePolicyTest`, etc.).
- Produced reobfuscated Forge 1.20.1 JARs:
  - `culturalships/build/libs/CulturalShips-Forge-1.20.1-0.1.0-alpha.1.jar` (`6079771` bytes)
  - `build/libs/TribesOfMCA-Forge-1.20.1-16.0.0-rc.1.jar` (`10871937` bytes)

## Live Forge 1.20.1 Dedicated Server Verification (Post-Final-Edit Run)
- Command: `$env:JAVA_HOME = 'C:\Users\victo\.jdks\temurin-17'; .\gradlew.bat :culturalships:runServer '-Dculturalships.navalScenariosCheck=true' --no-daemon`
- Result: `BUILD SUCCESSFUL in 57s`, exit code `0`, crash reports `0`.
- Observed log:
  - `Loaded 39 cultural naval profession definitions.`
  - `[NAVAL_WORLD_PASS] Scenarios A-L + Professions passed! ticks=557 fishInBarrel=4 hausaCocoa=16 totalCocoa=32 totalTerra=32 completedMissions=5 guaraniStaff=5 avgLastTickNs=370800`
  - Verified live runtime guarantees:
    - Guarani fishermen earned real `FISHING` XP and preserved their permanent occupation after returning to land.
    - Inland settlements received `0` naval professions.
    - Resource-bound vessel construction was blocked on empty depots and queued only when real barrel stocks + `CANOE_BUILDER` were present.
    - Multi-ship convoy (`maya_covered_merchant_canoe` + `nordic_knarr`) and multi-settlement crew isolation passed end-to-end.

## Live Forge 1.20.1 Client Showcase & Visual Inspection
- Command: `$env:JAVA_HOME = 'C:\Users\victo\.jdks\temurin-17'; .\gradlew.bat :culturalships:runClient '-Dculturalships.showcase=naval_ai' --no-daemon`
- Result: `BUILD SUCCESSFUL in 58s`, exit code `0`.
- Observed log:
  - `[NAVAL_AI_SHOWCASE_PASS] maxMoved=102.8m details=[guarani=5.3(pk 45.6)b haudenosaunee=4.7(pk 52.4)b hausa=20.4(pk 22.5)b nordic=28.4(pk 56.9)b pirate=102.8(pk 102.8)b maya_convoy=5.5(pk 37.3)b nordic_escort=36.1(pk 41.6)b]`
- Visual inspection of all 6 screenshots (`culturalships/run/screenshots/naval_ai_01_harbor_launch.png` .. `naval_ai_06_aerial_traffic.png`) confirmed all 7 showcase ships launched and maneuvered cleanly with seated crew onboard and shore keepers maintained on piers.
