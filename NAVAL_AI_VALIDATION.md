# NAVAL_AI_VALIDATION.md

Validation ledger for **Cultural Naval AI** on Minecraft Forge 1.20.1 (`47.3.0`, Java 17), built directly over Small Ships `2.0.2`, Cultural Ships (26 vessels / 23 custom entity classes), and `TribesOfMCA`. All entries below reflect directly observed runs after the final code edit.

## Phase 0 — Small Ships 2.0.2 & TribesOfMCA Inspection (Verified)
- Inspected `Ship`, `Paddleable`, `Sailable`, `Seatable`, `Cannonable`, `ShipPartEntity`, `BoatMixin`, `SmallShipsConfig`.
- Confirmed server-side physics runs inside `Ship.controlShip()` via `setForward`, `setBackward`, `setLeft`, `setRight`, and `Sailable.setSailState(0..4)` when `hasHelmsman()` is true.
- Confirmed `Cannonable.triggerCannons(Vec3, double, LivingEntity, double, double)` accepts any `LivingEntity` gunner and draws cannonballs from `ContainerShip`.
- Confirmed `TribesOfMCA` integration via soft reflection bridge `dev.arandu.tribes.naval.TribesNavalBridge` (`CommunityLedger`, `WorldDynamics`, `DiplomacyChronicle`).

## Automated Unit, Domain & Regression Suites (`:culturalships:check :culturalships:build :check :jar --no-daemon`)
- **Command:** `$env:JAVA_HOME = 'C:\Users\victo\.jdks\temurin-17'; .\gradlew.bat :culturalships:check :culturalships:build :check :jar --no-daemon`
- **Result:** `BUILD SUCCESSFUL in 51s` (95 actionable tasks: 86 executed, 9 up-to-date, zero failures).
- **Cultural Ships Test Suites Observed:**
  - `PASS CulturalShipsCatalogTest: 26 vessels, 23 custom entity classes, strict proportions & propulsion verified.`
  - `PASS NavalNavigationTest: Scenarios H (narrow stream), I (low bridge), J (berth mutex), HPA* island detour & RVO verified.`
  - `PASS NavalSteeringControllerTest: heading/PD/reef/braking + 26 vessel profiles verified.`
  - `PASS NavalStrategyAndProfileTest: 6 datapack profiles, hard gatekeeping, personality, idempotent manifest & fishing pool verified.`
  - `PASS NavalScenariosAndBenchmarkTest: Scenarios domain invariants & 10/25/50/100/500 benchmarks passed.`
- **Root `TribesOfMCA` Regression Suite:** All root regression tasks executed and passed (zero regressions).

## Scale Benchmarks (Observed inside `regressionNavalScenariosAndBenchmarkTest`)
- Active RVO (`10` vessels): `0.042 ms/tick`
- Active RVO (`25` vessels): `0.022 ms/tick`
- Active RVO (`50` vessels): `0.079 ms/tick`
- Active RVO (`100` vessels): `0.226 ms/tick`
- Level 2 abstract fleet progression (`500` vessels): `0.0025 ms/tick`
- HPA* maritime/river routing average: `1.125 ms`, `63` average expanded nodes

## Live Forge Server End-to-End Verification (`Scenarios A–L`)
- **Command:** `$env:JAVA_HOME = 'C:\Users\victo\.jdks\temurin-17'; .\gradlew.bat :culturalships:runServer '-Dculturalships.navalScenariosCheck=true' --no-daemon`
- **Result:** `BUILD SUCCESSFUL in 56s`
- **Observed Server Log:**
  `[NAVAL_WORLD_PASS] Scenarios A-L passed! ticks=557 fishInBarrel=4 hausaCocoa=16 totalCocoa=32 totalTerra=32 completedMissions=6 avgLastTickNs=255400`
- **Verified Behaviors:**
  - **Scenario A (Guarani Fishing):** `guarani_igara_small` recruited local villager crew, paddled to fishing ground, harvested real fish into home barrel (`fishInBarrel=4`), returned home, and docked.
  - **Scenario B (Haudenosaunee Transport):** `haudenosaunee_travel_canoe` carried crew across channel and completed return docking.
  - **Scenarios C & D (Hausa/Maya Trade & Conservation):** `maya_merchant_canoe` withdrew cocoa beans transacting `hausaCocoa=16` to `s_hausa` barrel with strict conservation (`totalCocoa=32`, `totalTerra=32`, zero duplication).
  - **Scenarios E & G (Piracy & Convoy Escort):** `pirate_sloop` interception triggered `maya_covered_merchant_canoe` evasion, harbor hazard reporting, and `nordic_knarr` escort pursuit.
  - **Scenario F (Nordic Expedition):** `nordic_longship` executed `LANDING_PARTY` raid disembarkation/re-embarkation against authorized hostile pirate cove, returned home, and docked cleanly.
  - **Scenarios H, I & J (Real-Block Channel Constraints & Berth Mutex):** Shallow stream accepted `guarani_igara_small` and rejected `pirate_galleon`; low 4-block cobblestone bridge accepted dugout canoe and rejected `pirate_frigate`; 2-berth Hausa quay exclusively allocated 2 concurrent reservations and rejected the 3rd.
  - **Scenario K (Level 2 Abstract LOD):** Dematerialized `hausa_river_merchant` (`12` wheat) and rematerialized exact UUID entity with `12` wheat intact.
  - **Scenario L (Destruction Accounting):** Discarded `guarani_igara_small` pruned from fleet, incremented settlement economic loss count, and spawned zero free replacement.

## Live Minecraft Client Visual Verification (`-Dculturalships.showcase=naval_ai`)
- **Command:** `$env:JAVA_HOME = 'C:\Users\victo\.jdks\temurin-17'; .\gradlew.bat :culturalships:runClient '-Dculturalships.showcase=naval_ai' --no-daemon`
- **Result:** `BUILD SUCCESSFUL in 57s`
- **Observed Client Log:**
  `[NAVAL_AI_SHOWCASE_PASS] maxMoved=98.5m details=[guarani=6.6(pk 46.3)b haudenosaunee=6.3(pk 53.7)b hausa=21.0(pk 23.2)b nordic=28.4(pk 58.6)b pirate=98.5(pk 98.5)b maya_convoy=2.2(pk 37.3)b nordic_escort=36.7(pk 42.2)b]`
- **Visually Inspected Screenshots (`culturalships/run/screenshots/`):**
  - `naval_ai_01_harbor_launch.png`: All 6 civilizations' vessels staging and launching from coastal oak piers with seated villager captains/crew.
  - `naval_ai_02_convoy_sailing.png`: Maya covered merchant canoe + crimson-sailed Nordic Knarr escort sailing East alongside Haudenosaunee and Guarani canoes; Nordic longship angling South to clear the cobblestone bridge piers.
  - `naval_ai_03_guarani_fishing.png`: Guarani dugout operating eastbound toward fishing water while longship swings south of the harbor.
  - `naval_ai_04_encounter_escort.png`: Live open-water interception — black-sailed Pirate Sloop bearing in from East Harbor, crimson-sailed Nordic Knarr breaking to intercept with clean broadside spacing, Maya covered merchant evading West, Hausa river merchant entering center channel, and canoes maneuvering by the bridge.
  - `naval_ai_05_nordic_docking.png`: Combat ships separated cleanly without overlapping hulls while merchant/canoes proceed along channels.
  - `naval_ai_06_aerial_traffic.png`: Panoramic bay view confirming distributed organic naval traffic across all 7 active NPC vessels and clean obstacle clearing around the mid-bay island.

## Generated Mod Artifacts
- `culturalships/build/libs/CulturalShips-Forge-1.20.1-0.1.0-alpha.1.jar` (`5,968,519` bytes)
- `build/libs/TribesOfMCA-Forge-1.20.1-16.0.0-rc.1.jar` (`10,871,052` bytes)
