# COMPAT_WORLDGEN_VALIDATION

- **66/66 NBT Templates Audited:** `CatalogArchitectureTest` validates dimensions, `Y=0` floor, `Y=1+` functional coordinates, and `0` floating lanterns across all 6 civilizations and 11 categories.
- **9-Config Matrix Verified:** `CompatIntegrationMatrixTest` tests all 9 mod availability combinations across `guarani`, `haudenosaunee`, `hausa`, `maya`, `nordic`, `pirates` on seeds `713` and `2024` (`108` matrix runs), plus Simulation Inspector output, Vampirism supernatural/cultural separation, `SettlementRecord` NBT round-trip, `GlobalEventBus` events, and Living Settlements autonomous construction selection.
- **Terrain & Hydrology:** `TerritorialReworkTest` and `CatalogSettlementPlacer` enforce `maxExposedFoundation <= 3`, dry-land footprint verification, and path connectivity to center plazas.
