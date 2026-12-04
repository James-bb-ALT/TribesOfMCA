# NAVAL_AI_PLAN.md

Cultural Naval AI — Autonomous Maritime & Fluvial Simulation for Minecraft Forge 1.20.1 (`Small Ships 2.0.2` + `Cultural Ships` + `TribesOfMCA`).

## Architecture Overview
- **Runtime Host:** `dev.arandu.culturalships.ai.*` inside `:culturalships` (compiled directly against Small Ships `2.0.2-forge-1.20.1`, Cultural Ships 26-vessel catalog, and Forge 1.20.1), plus soft reflection bridge `dev.arandu.tribes.naval.TribesNavalBridge` in root `TribesOfMCA` (preserving concurrent village interiors, landscaping, and worldgen work).
- **Small Ships Control Finding:** Small Ships runs `BoatMixin -> Ship.controlShip()` on server ticks whenever `ship.hasHelmsman()` is true. `CulturalShipEntity` overrides `canDrive(Entity)` and `canAddPassenger(Entity)`, and `ShipControlAdapter` registers villager/MCA entity IDs cleanly into `SmallShipsConfig.Server.driverEntities` with server-side driver-seat & re-board guards for native Small Ships hulls (`drakkar`, `brigg`, `galleon`, `cog`, `caravel`, etc.)—requiring zero duplicate naval physics or FakePlayers.

## Phases Status (All Completed & Validated)
1. **Phase 0 — Technical Inspection & Control Analysis:** VALIDATED.
2. **Phase 1 — NPC Naval Control (`ShipControlAdapter`, `NavalCaptainController`, `NavalSteeringController`, `NavalNpcTags`):** VALIDATED (board, steer, broadside standoff, brake, disembark without re-boarding loops).
3. **Phase 2 — Water Mapping, Volume-Aware Navigation, HPA* Pathfinding, Collision Avoidance & Berths (`ServerLevelWaterGridView`, `WaterNavigationGraph`, `NavalPathfinder`, `NavigabilityValidator`, `NavalPerceptionSystem`, `NavalDockingController`):** VALIDATED (including superflat/elevated non-63 water tables via heightmap surface fallback, sector anchors, low-bridge headroom & narrow-stream rejection).
4. **Phase 3 — Crew Management, Persistent Fleet Registry & Guarani Fishing (`NavalCrewManager`, `NavalFleetManager`, `FishingGroundRegistry`, `CaptainPersonality`, `NavalSimulationSavedData`):** VALIDATED.
5. **Phase 4 — River & Coastal Trade + Cargo Manifests (`Hausa` & `Maya` via `NavalEconomyAdapter`, `CargoManifest`):** VALIDATED (`totalCocoa=32`, `totalTerra=32`, exact conservation).
6. **Phase 5 — Exploration, Settlement Discovery, Passenger Transport & Diplomacy (`Haudenosaunee`, `SettlementKnowledgeMap`, `NavalDiplomacyAdapter`):** VALIDATED.
7. **Phase 6 — Piracy, Perception, Pursuit, Evasion, Broadsides & Capture (`NavalEncounterManager`):** VALIDATED (including `RETREATING` disengagement guard and broadside standoff orbit).
8. **Phase 7 — Nordic Military Expeditions, Multi-Ship Convoys, Escorts & Patrols (`NavalFleetManager`, `LANDING_PARTY`, `launchEscortedConvoy`):** VALIDATED.
9. **Phase 8 — 3-Level LOD, Abstract Progression, Rematerialization & Datapack Profiles (`NavalSimulationManager`, `NavalProfileRegistry`, `assets/culturalships/naval_profiles/*.json`):** VALIDATED.
10. **Phase 9 — `/naval` Brigadier Commands, Scenarios A–L Server Harness, Benchmarks & Live Client Visual Showcase (`NavalCommands`, `NavalWorldScenariosSelfCheck`, `CulturalShipsClientShowcase`):** VALIDATED.
