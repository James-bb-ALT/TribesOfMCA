# LIVING SHIPS, MOBILE SETTLEMENTS & EMERGENT ADVENTURES — MASTER PLAN

Target: Minecraft Forge `1.20.1` (`47.3.0`, Java 17) across `tribesofmca` (`:`) and optional naval companion module `culturalships` (`:culturalships`).

## Architectural Invariants
1. **No Duplicate Core Systems:** Extend `CommunityLedger` (reputation/relations/bonds/events), `CulturalDialogueCatalog`, `WorldDynamics`, `SettlementRequestSystem`, `SettlementDefensePlanner`, `LivingSettlementEngine`, `NavalSimulationManager`, and `NavalProfessionManager`.
2. **Strictly Optional Small Ships Dependency:** `tribesofmca` carries zero compile/startup dependency on `com.talhanation.smallships.*`. All runtime hooks go through capability-gated SPI interfaces (`NavalCapabilityRegistry`, `OptionalNavalIntegration`, `TribesNavalBridge`) and `culturalships` itself declares `smallships` optional (`mandatory = false`) + guards bootstrap classes behind `ModList.get().isLoaded("smallships")`.
3. **Real World Simulation First:** Adventures originate from real autonomous naval missions; player departure never blocks ships; rewards come from genuine cargo/fish/loot; on-board cooking/crafting/storage uses real inventories and vanilla recipes without placing/moving block entities every tick.

## Phases
- **Phase 1:** Audit existing systems, inventory mod deps, create tracking suite and compatibility spec (`NAVAL_OPTIONAL_COMPATIBILITY.md`).
- **Phase 2:** Harden optional Small Ships SPI, `LivingShipsConfig`, `NavalCapabilityRegistry`, `/tribes naval capabilities|integration_status|prepare_disable`, and verify zero-crash boot without Small Ships.
- **Phase 3:** Build Emergent Adventures (`AdventureManager`, `EmergentQuestProvider`, `MissionParticipationService`, `SettlementConversationDirector`), unknown-region exploration (`EXPLORING_REGION` -> `RETURNING_WITH_INFORMATION`), Guarani fishing, Hausa/Haudenosaunee/Maya river/coastal voyages, and Nordic exploration/discovery branching.
- **Phase 4:** Build Mobile Settlements & Pirate Shipboard Communities (`MobileSettlementManager`, `ShipboardCommunity`, `ShipReputationAdapter`, `CrewMembershipService`, `CrewLeadershipManager`), graduated social progression (`UNKNOWN` -> `CAPTAIN`), request-system ship logistics, manual vs AI-delegated captaincy, and wreck/survivor continuity.
- **Phase 5:** Implement On-Board Life (`ShipboardPoiManager`, `ShipboardDeckNavigator` Levels A/B/C with `smallships.stay_on_deck`, `ShipboardModuleRegistry` for working chests/crafting/furnace/smoker/beds/repairs) and Artillery (`NavalArtilleryAdapter` for `Cannonable` ship variants `CIVILIAN`..`FLAGSHIP`, `PortArtilleryManager` for `GroundCannonEntity` + `Adaptive Defense` on pirate ports).
- **Phase 6:** Wire `/tribes adventure ...` and `/tribes naval ...` commands, idempotent SavedData persistence, distant LOD/multiplayer safeguards, comprehensive standalone & Forge automated/live scenario tests (Scenarios A–P), and real visual/runtime validation.
