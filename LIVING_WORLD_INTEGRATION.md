# LIVING WORLD INTEGRATION CONTRACTS

## Core Reuse Matrix (No Duplicate Systems)
- **Economy & Storage:** Extends `WorldDynamics` / `SettlementRecord` warehouses, `SettlementRequestSystem`, and `TradeCorridor`. Land caravans reserve & load real barrel/warehouse stock before departure and settle physically upon verified arrival (`outboxId` idempotent commit).
- **Politics, Trust & Rumors:** Extends `CommunityLedger`, `DiplomacyChronicle`, and `ClaimRumors` without duplicating social bonds or diplomatic stances.
- **Growth & Construction:** Extends `SettlementDevelopmentPlanner`, `SettlementWorkOrderManager`, `BlueprintRepairPlanner`, `PhysicalConstructionService`, and `NaturalTreeTransaction` for roads, cultural parametric bridges, work camps, whole-tree resource harvesting, and ruin reconstruction.
- **Adventures:** Extends `AdventureManager`, `EmergentQuestProvider`, and `MissionParticipationService` for land caravans, expeditions, cartographers, migrations, and bridge construction missions.
- **Naval Continuity:** Uses `TribesNavalBridge` / `NavalSimulationManager` / `OptionalNavalIntegration` for multimodal legs (`LAND_LEG` <-> `RIVER_LEG`/`COASTAL_LEG`/`OCEAN_LEG`) and river navigation clearance checks before building bridges.

## Optional Transport Dependencies (Verified Bytecode Contracts)
1. **Vanilla (`minecraft`):** Always available (`Horse`, `Donkey`, `Mule`, `Llama`, pedestrian NPCs).
2. **Icy's Better Horses (`modId = "icys_better_horses"`, tested on `2.1.8-forge-1.20.1`):**
   - Optional reflection adapter (`IcyHorseProvider`, `IcyCartProvider`) targeting `icy.betterhorses.net.BhHorseKind`, `icy.betterhorses.net.BhWagonHitch`, `icy.betterhorses.net.entity.HorseCartEntity`.
   - Zero direct imports; fails closed gracefully when absent (`HORSE_OWNERSHIP`, `LARGE_WAGON`, `ICY_HITCH`).
3. **AstikorCarts Redux (`modId = "astikorcartsredux"`, tested on `1.2.5`):**
   - Optional reflection adapter (`AstikorCartProvider`) targeting `com.jusipat.astikorcartsredux.entity.AbstractDrawnEntity`, `SupplyCartEntity`, `AnimalCartEntity`, `PlowEntity`.
   - Uses `setPulling` / `getPulling` / `ContainerEntity`; never attaches incompatible carts concurrently.
4. **Small Ships (`modId = "smallships"`):** Remains 100% optional through `OptionalNavalIntegration`.
