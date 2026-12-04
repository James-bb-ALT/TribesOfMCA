# NAVAL_PROFESSIONS_PLAN.md

System design & phased rollout for **Cultural Naval Professions** on Minecraft Forge `1.20.1` (`47.3.0`, Java 17), layered cleanly over Small Ships `2.0.2`, Cultural Ships, Cultural Naval AI, and `TribesOfMCA`.

## Audit Findings
- **Permanent Professions & Townstead/MCA:** `TribesOfMCA` integrates read-only with MCA Reborn (`McaCultureBridge`, `McaRelationshipReader.isAdult`, `McaOutfitBridge`) and Townstead (`TownsteadWorkerBridge`, `CivicProfessionAlignment`, `CivicDevelopment`). We never overwrite Townstead jobs or player-locked clothing.
- **Naval AI Crew & Persistence:** `culturalships` uses `NavalCrewManager`, `NavalVesselRecord`, `NavalSettlementRecord`, `NavalUtilityAI`, `NavalSimulationManager`, and `NavalSimulationSavedData` (`culturalships_naval_ai_v1`) plus `/naval` Brigadier commands (`NavalCommands`).
- **POIs & Cultural Structures:** Registered structures in `SettlementCompositionCatalog` include:
  - Guarani: `kitchen_work_shelter`, `raised_granary`, `tatyi_communal_house`, `oga_*`
  - Haudenosaunee: `open_workshop`, `stilt_granary`, `arched_council_house`, `ceremonial_plaza`
  - Hausa: `suq_market`, `granary_court`, `adobe_plaza`
  - Maya: `terrace_workyard`, `round_observatory`, `ceremonial_square`
  - Nordic: `fishing_hut`, `carpentry_workshop`, `norse_shipyard`, `norse_harbor`, `chieftain_hall`, `smithy`
  - Pirate: `sailmakers_loft`, `cargo_warehouse`, `covered_shipyard`, `captains_tavern`, `captains_residence`, `signal_tower`, `coastal_fort`, `harbor_square`

## 4-Concept Career Architecture
1. **Profissão permanente (`NavalProfession`):** Main economic/social role (17 professions covering `fisherman`, `canoeist`, `river_merchant`, `maritime_merchant`, `sailor`, `navigator`, `naval_explorer`, `canoe_builder`, `shipwright`, `sailmaker`, `dockworker`, `merchant_captain`, `warship_captain`, `pirate`, `boatswain`, `pirate_captain`, plus ashore/land warrior reuse with `embarked_warrior` temporary role).
2. **Especialização (`NavalSpecialization`):** Domain focus (`RIVER_NAVIGATION`, `COASTAL_NAVIGATION`, `OCEAN_NAVIGATION`, `FISHING`, `MARITIME_TRADE`, `NAVAL_COMMAND`, `SHIPBUILDING`, `PORT_LOGISTICS`).
3. **Qualificação (`NavalQualification`):** Concrete operational clearances (`CANOE_OPERATION`, `ROWING`, `RIVER_NAVIGATION`, `LAKE_NAVIGATION`, `COASTAL_NAVIGATION`, `OCEAN_NAVIGATION`, `SAIL_OPERATION`, `LARGE_SHIP_OPERATION`, `NAVAL_COMMAND`, `FLEET_COMMAND`, `FISHING`, `NAVAL_TRADE`, `SHIP_REPAIR`, `CANOE_CONSTRUCTION`, `SHIP_CONSTRUCTION`, `SAILMAKING`, `CARGO_HANDLING`, `MILITARY_EMBARKATION`, `NAVAL_COMBAT`).
4. **Função temporária (`CrewRole`):** Mission-bound seat/duty (`CAPTAIN`, `HELMSMAN`, `ROWER`, `FISHERMAN`, `MERCHANT`, `NAVIGATOR`, `SAILOR`, `BOATSWAIN`, `LOOKOUT`, `CARGO_HANDLER`, `GUARD`, `EXPLORER`, `WARRIOR`, `REPAIRER`, `QUARTERMASTER`, `PASSENGER`), keeping passengers distinct from mariners.

## Phases (A–J) — COMPLETED
- **Fase A:** System Audit & Integration Contracts (`COMPLETED`)
- **Fase B:** Core Career Data Model & Registries (`NavalProfession`, `NavalSpecialization`, `NavalQualification`, `NavalSkillComponent`, `NavalCareerProfile`, `VesselCrewRequirements`) (`COMPLETED`)
- **Fase C:** Fisherman, Canoeist & Economic Yield/Fishing Hookups (`COMPLETED`)
- **Fase D:** River/Maritime Merchants, Dockworkers & Cargo/Logistics Turnover (`COMPLETED`)
- **Fase E:** Sailors, Navigators, Explorers, Boatswains & Captained Ship Hierarchies (`COMPLETED`)
- **Fase F:** Canoe Builders, Shipwrights & Sailmakers (Resource-Bound Construction & Repairs) (`COMPLETED`)
- **Fase G:** Nordic Embarked Warriors/Warship Captains & Pirate Faction Hierarchy (`COMPLETED`)
- **Fase H:** Training, Supervised Apprenticeships, XP Progression, Age Guard & Succession (`COMPLETED`)
- **Fase I:** Cultural Workforce Planner, Datapack Reload Listener, Procedural Visual Identity & Player UI Card (`COMPLETED`)
- **Fase J:** Scenarios 1–10 Verification, Performance Profiling, Regression Suite & Client Visual Showcase (`COMPLETED`)
