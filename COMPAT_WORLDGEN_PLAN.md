# COMPAT_WORLDGEN_PLAN

## Scope
Full procedural integration of the **66 Cultural Compatibility Structures** (11 mod-integration categories x 6 civilizations: `guarani`, `haudenosaunee`, `hausa`, `maya`, `nordic`, `pirates`) across:
- Variable seeded settlement composition (`CompatCompositionPlanner`)
- Semantic functional zoning (`PreferredZone`) & redundancy avoidance (`bounty_board_kiosk` suppression, chef/cook deduplication)
- Strict optional mod dependency exclusion (Waystones, Bountiful, Vampirism, Friends & Foes, Chef's Delight + Farmer's Delight, Croptopia)
- Terrain adaptation (`TerritorialAnalyzer`, `SettlementPlacementValidator`, max exposed foundation <= 3 conventional)
- Living Settlements autonomous needs (`SettlementDevelopmentPlanner`, `CompatSettlementIntegration`, `SettlementRecord` persistence, `GlobalEventBus` domain events)
- Simulation Inspector reporting and 9-configuration headless test matrix.
