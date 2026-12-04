# LIVING WORLD — VALIDATION RECORD

## Unit & Regression Suites (`.\gradlew.bat :check :culturalships:check --max-workers=1`)
- `EventBusRegressionTest` (`dev.arandu.tribes.events`): FIFO ordering, `INTENT` vs `CONFIRMED` separation, idempotent transactional outbox, recursion/cycle guard, subscriber exception isolation, queue shedding, NBT save/load.
- `SimulationLabRegressionTest` (`dev.arandu.tribes.simlab`): deterministic seed repeatability digest, 0 invariant violations, CSV/JSON/HTML artifact emission.
- `InspectorRegressionTest` (`dev.arandu.tribes.inspector`): structured factor explanations, settlement/economy/events/performance reports, spatial overlay layers.
- `ChronicleRegressionTest` (`dev.arandu.tribes.chronicle`): confirmed-only ingestion, diegetic knowledge isolation & carrier propagation, historian NPC roles, dynamic `written_book` NBT pagination, annual compaction, NBT round-trip.
- `TransportRegressionTest` (`dev.arandu.tribes.landtravel.transport`): capability detection matrix (`none`, `icy_only`, `astikor_only`, `full`), mutual exclusion hitch mutex (`ICY` vs `ASTIKOR`), animal stamina/injury fallback/recovery.
- `TravelAndInfrastructureRegressionTest` (`dev.arandu.tribes.infrastructure`): Sec 106 river-bridge-forestry-caravan pipeline (cartographer survey, Douglas-Peucker obstacle preservation, unbridged wagon block, sustainable forestry retention >= 30% & replanting, quarry extraction, work camp deployment/dismantle, parametric Nordic bridge with >=6 block naval clearance, 4-stage road evolution, physical cargo conservation).
- `MigrationAndRuinsRegressionTest` (`dev.arandu.tribes.ruins`): crisis exodus conserving exact population & MCA UUIDs, multicultural host integration, 11-state decay to `HISTORICAL_RUIN`, explorer discovery, reoccupation, progressive repair to `RECOVERED`.
- `LivingWorldIntegrationRegressionTest` (`dev.arandu.tribes.livingworld`): multi-day `river_bridge_caravan` & `collapse_and_recovery` + full `LivingWorldSavedData` NBT persistence round-trip.

## Headless Simulation Lab & Live Server Matrix
- See [SIMULATION_LAB_REPORT.md](SIMULATION_LAB_REPORT.md) for all 10 headless scenario tables (120–1,000 days) and Dedicated Forge `1.20.1-47.4.28` server verification logs.
