# NAVAL OPTIONAL COMPATIBILITY SPECIFICATION

## Dependency Boundary
- `tribesofmca` (`src/main/resources/META-INF/mods.toml`) declares ZERO dependency on `smallships` or `culturalships`.
- Root `build.gradle` compiles `tribesofmca` cleanly without Small Ships on the classpath. All `com.talhanation.smallships.*` interaction happens exclusively inside `:culturalships`, which acts as the optional naval runtime adapter.
- Inside `:culturalships`:
  - `culturalships/src/main/resources/META-INF/mods.toml` declares `smallships` with `mandatory = false`.
  - `CulturalShipsMod` and `CulturalShipsClient` check `ModList.get().isLoaded("smallships")` before classloading any Forge `@SubscribeEvent` listener or `DeferredRegister` that references `com.talhanation.smallships.*`.

## Granular Capability Resolution (`NavalCapabilityRegistry`)
Each capability resolves as `(runtimeModAvailable && runtimeFeatureSupported && configEnabled)`:
1. `smallshipsLoaded` (`ModList.get().isLoaded("smallships")`)
2. `culturalShipsLoaded` (`ModList.get().isLoaded("culturalships")`)
3. `navalIntegrationEnabled` (`LivingShipsConfig.enableNavalIntegration`)
4. `autonomousVesselsEnabled` (`smallshipsLoaded && navalIntegrationEnabled && config.enableAutonomousVessels`)
5. `emergentAdventuresEnabled` (`config.enableEmergentAdventures` — works land-side even when naval ships are disabled, or connects to naval missions when available!)
6. `mobileSettlementsEnabled` (`autonomousVesselsEnabled && config.enableMobileSettlements`)
7. `shipboardModulesEnabled` (`autonomousVesselsEnabled && config.enableShipboardModules`)
8. `shipCannonsEnabled` (`smallshipsLoaded && navalIntegrationEnabled && config.enableShipCannons && provider.supportsShipCannons()`)
9. `portCannonsEnabled` (`smallshipsLoaded && navalIntegrationEnabled && config.enablePortCannons && provider.supportsGroundCannons()`)

## Fallback & Graceful Disable Behavior
- **Without Small Ships:** All land settlement growth, MCA conversations, Guarani/Haudenosaunee/Hausa/Maya/Nordic/Pirate terrestrial villages, static pirate ships (`NavalIntegrationAdapter.usesStaticFallback()`), and `Adaptive Defense` continue running with zero crashes or Mixin errors.
- **Disabling in existing save (`/tribes naval prepare_disable` + config off):**
  1. Safely disembarks embarked players/crew to nearest valid harbor/shore position cleanly.
  2. Snapshots cargo/module containers so no player/community resources vanish silently; marks active naval adventures as cleanly suspended (`PAUSED_CAPABILITY_UNAVAILABLE`) instead of corrupting SavedData.
  3. On re-enable, restores suspended records coherently if entity UUIDs remain or transitions gracefully to land/wreck recovery.
