# SMALL_SHIPS_API_ANALYSIS.md

Technical inspection of **Small Ships** (`smallships-2.0.2-forge-1.20.1.jar`, Forge 1.20.1 / ForgeGradle 6 / Java 17) as the naval infrastructure for **Cultural Ships** (`culturalships`).

> License note: Small Ships (`all rights reserved`) is inspected strictly to understand its public interfaces, extension points, physics/entity lifecycle, and rendering conventions. No proprietary code, JARs, models, or textures are copied or redistributed.

---

## 1. Inspected Artifact & Environment

- **JAR inspected:** `C:\Users\victo\AppData\Roaming\ModrinthApp\profiles\Optimized fps\mods\smallships-2.0.2-forge-1.20.1.jar`
- **Mod ID / Version:** `smallships` `2.0.2`, `loaderVersion = "[47,)"`, Minecraft `[1.20.1]`
- **Official Maven coordinates (Modrinth):** `maven.modrinth:rGWEHQrP:9KNCbtCC` (repository `https://api.modrinth.com/maven`)
- **Official Addons locally present:** None (`small-ships-addon` and `small-ships-viking-addon` are NOT installed locally). Base Small Ships 2.0.2 includes `cog`, `brigg`, `galley`, `dhow`, `drakkar`, `caravel`, `galleon`.

---

## 2. Official Addon Extension API (`com.talhanation.smallships.api`)

Small Ships 2.0.2 ships a dedicated addon API package:

### 2.1 `com.talhanation.smallships.api.ShipRegistry`
- `public static synchronized ShipType register(ShipType shipType)` — Registers a `ShipType` into the global synchronized registry and recalculates sorted `networkOrder`. Throws `IllegalStateException` on duplicate `ResourceLocation`.
- `public static synchronized @Nullable ShipType get(@Nullable ResourceLocation id)`
- `public static @Nullable ShipType get(@Nullable String id)`
- `public static synchronized Collection<ShipType> getAll()`
- `public static synchronized int indexOf(@Nullable ShipType shipType)` / `byIndex(int index)` — Used for Dockyard GUI / network sync.
- `public static boolean isBuildable(@Nullable ShipType shipType)` — Checks `SmallShipsConfig.Server.dockyardBuildableShips` (an empty whitelist allows all registered ships, including addon ships automatically!).

### 2.2 `com.talhanation.smallships.api.ShipType`
- `ShipType.builder(ResourceLocation id, ShipType.Factory factory)`
  - `.buildTime(int ticks)`
  - `.ingredient(TagKey<Item> tag, int amount)`
  - `.ingredient(ItemLike item, int amount)`
  - `.build()`
- `@FunctionalInterface public interface Factory { Ship summon(Level level, double x, double y, double z); }`
- `getTranslationKey()` -> `"entity." + id.getNamespace() + "." + id.getPath()` (used directly by `DockyardScreen` via `getDisplayName()`).
- `getDefaultRecipe()` -> fallback `DockyardRecipe` if no datapack JSON overrides `data/<namespace>/dockyard_recipes/<path>.json`.

### 2.3 `com.talhanation.smallships.api.ShipItems` & `ShipItemsImpl`
- `public static synchronized void register(String modId, String shipId, ShipType.Factory factory)`
- On Forge (`ShipItemsImpl.registerItem`), lazily creates a `DeferredRegister<Item>` per `modId` and binds it to `FMLJavaModLoadingContext.get().getModEventBus()`, registering all 9 vanilla wood/bamboo `Boat.Type` variants (`<wood>_<shipId>`, via `ModBoatTypes.getWoodName(type)`) as `ShipItem`.
- **Important timing rule:** `ShipItems.register("culturalships", ...)` must be invoked during `@Mod` constructor / static initialization on the mod loading thread **before** `RegisterEvent`, while `FMLJavaModLoadingContext.get()` belongs to `culturalships`!
- Registered addon ship items are automatically included in `ShipItems.getAll()`, so Small Ships' Creative Tab populates them too.

### 2.4 `com.talhanation.smallships.api.client.ShipRenderRegistry`
Must be called on `FMLClientSetupEvent` (inside `event.enqueueWork` or `ClientSetup`):
- `registerSail(Class<? extends Ship> shipClass, SailModel sailModel)`
- `registerSailBanner(Class<? extends Ship> shipClass, SailBannerModel sailBannerModel)`
- `registerMastBanner(Class<? extends Ship> shipClass, MastBannerModel mastBannerModel)`

---

## 3. Entity Hierarchy, Capabilities & Physics (`com.talhanation.smallships.world.entity.ship`)

- **Base Classes:**
  - `Ship extends Boat` (1,911 lines): owns synchronized entity data (`SPEED`, `ROT_SPEED`, `SAIL_STATE`, `SAIL_COLOR`, `BANNER`, `SAIL_BANNER`, `UPGRADES`, `CANNON_SLOTS`, `SEAT_ASSIGNMENTS`, etc.), buoyancy, wind, water splash, damage/sinking (`SinkingAnimation`), multi-part collision (`ShipPartEntity`), dockyard work state, and NBT persistence.
  - `ContainerShip extends Ship implements HasCustomInventoryScreen, ContainerEntity`: adds multi-page / dynamic-row storage (`CONTAINER_SIZE`, `ROWS`, `PAGES`, `CONTAINER_FILL_STATE`).
    - `updatePaging(int containerSize)` accepts any positive multiple of `9` (`9`, `18`, `27`, `36`, `45`, `54`, `108`, `162`, `216`, `270`, ...), up to 128 pages.
    - `ShipContainerScreen` dynamically lays out `rowCount * 18 + 17` pixels, plus upgrade/fitting/repair UI.
- **Ability Interfaces (`abilities.*`):**
  - `Seatable`: Multi-seat positioning via `List<ShipSeat>` (`driver`, `passenger`, `cannon`, `gunner`). Seat offsets use `(v, y, h)` rotated by `-yaw * DEG_TO_RAD - PI/2`, where `v` is forward/aft axis and `h` is port/starboard axis.
    - Attachment formula: `new Vec3(v, dimensions.height - 0.1 + y - 0.25, h)` rotated onto ship heading.
  - `Paddleable`: Oar/paddle animation + movement impulse.
    - **Critical finding:** In `Ship.controlShip()`, `oarDrive = maxSpeed * this.getOarFactor()` only applies if `this instanceof Paddleable`, and `Ship.getOarFactor()` defaults to `0.0F`! Every pure-oar or oar-assisted ship **MUST** override `getOarFactor()` (e.g. `0.75F` on Drakkar, `0.85F` on Galley, `0.85F–0.95F` for agile canoes).
    - `animatePaddle(PaddleSide.LEFT / RIGHT, ModelPart, limbSwing)` writes `xRot` and `yRot` directly to the oar `ModelPart`, calibrated to `PartPose` base rotations (`~+0.2618F` X on left, `-0.2618F` X on right).
  - `Sailable`: Enables 4-stage sail deployment (`SAIL_STATE` `0..4`), wind influence (`getHeadWindMultiplier()`, `getSideWindMultiplier()`, `getTailWindMultiplier()`), `SailDamage` health (`100F * getSailCount()`), and dyeing. **Vessels without sails must NOT implement `Sailable`.**
  - `Bannerable`, `Cannonable`, `Shieldable`, `Leashable`, `IceBreakable`, `Ability`: Optional opt-in interfaces.
- **Hitboxes (`ShipPartEntity.Definition`):**
  - `ShipPartEntity.Definition.hull(v, y, h, width, height)` and `.mast(v, h, thickness, height)` are evaluated for collision, raytracing, and `WaterSpawnFinder` dockyard depth/clearance checks.
  - `WaterSpawnFinder.getRequiredDepth(hull)` derives required water depth directly from `min(definition.y())`. Small flat-bottom canoes with `y = 0.0F` or `-0.2F` only require depth 1; deep-keel ocean vessels with `y = -1.5F` require depth 2–3.
- **EntityType registration:**
  - Forge `DeferredRegister<EntityType<?>>` under `"culturalships"` with `MobCategory.MISC`, `sized(width, height)` (`1.0F..3.5F`, `1.25F`), `clientTrackingRange(20)`, `updateInterval(10)`, `setShouldReceiveVelocityUpdates(true)`.

---

## 4. Client Model, Renderer, Coordinates & Texture Conventions

Inspected directly in `ShipRenderer`, `GalleyRenderer`, `DrakkarRenderer`, `GalleyModel`, `DrakkarModel`, `GalleySailModel`, and `DrakkarSailModel`:

### 4.1 Renderer Transform Stack (`ShipRenderer` + Subclass)
1. Subclass `render(...)`:
   - `poseStack.pushPose()`
   - `poseStack.mulPose(Axis.YP.rotationDegrees(180.0F - entityYaw))`
   - `poseStack.translate(0.0, ship.getRenderPoseHeight(), 0.0)`
2. `ShipRenderer.render(...)`:
   - Applies hurt wobble (`setYRot` / `Axis.ZP.rotationDegrees` and paddle/wind tilt).
   - `poseStack.scale(-1.3F, -1.3F, 1.3F)` — Notice the **1.3× model scale** and mirrored X/Y (`-Y` points up in world, `+X` and `+Y` flips)!
   - `poseStack.mulPose(Axis.YP.rotationDegrees(270.0F))`
   - Renders `ShipModel` using `getTextureLocation(Boat.Type)`.
   - Renders registered `SailModel` (`ShipRenderRegistry.getSail`), `SailBannerModel`, `MastBannerModel`, shields, cannons, and rope leashes if applicable.
   - `poseStack.popPose()` (paired with the subclass's `pushPose()`).
3. `ShipRenderer` texture default is `"smallships:textures/entity/ship/" + wood + ".png"`; subclasses MUST override `protected ResourceLocation getTextureLocation(Boat.Type type)` to load original textures from `"culturalships:textures/entity/ship/..."`.

### 4.2 Coordinate System & Measured Scale of Small Ships
- In `ModelPart` pixel space (where `16 px = 1.0 block` before the `1.3×` renderer scale, so **`1 model px = 1.3 / 16 = 0.08125 blocks`**, or **`12.3077 model px ≈ 1.0 world block`**):
  - **Root pivot:** `(0, 24, 0)` (or shifted proportionally with `getRenderPoseHeight()` around `2.3F–3.2F`).
  - **Hull axis (model space):** `X` = longitudinal fore/aft axis (bow at `-X`, stern at `+X` after the `270°` Y rotation); `Y` = vertical (`+Y` down toward keel, `-Y` up toward gunwale/mast); `Z` = beam (port `-Z` / starboard `+Z`).
  - **Paddle pivots:** Mounted symmetrically along `±Z` at mid-gunwale height (`Y ≈ -12..-14` in Galley, adjusted to gunwale height for lower canoes), child oar shaft/blade aligned with `Paddleable.animatePaddle`.
  - **Cargo / chest props:** Conditional visibility in `setupAnim(...)` driven by `entity.getInvFillState()` (`>= 15, >= 30, >= 60, >= 90`) matching Small Ships' dynamic cargo fill feedback!
  - **Textures:** Standard `128x64` PNG sheets (scalable to `256x128` for larger ocean ships with full pixel-art density parity with `smallships` and vanilla Minecraft wood/bark/linen palettes).
  - **Item textures:** `16x16` RGBA PNGs + `assets/culturalships/models/item/<wood>_<shipId>.json` (`minecraft:item/generated`).

---

## 5. Dockyard & Configuration Integration

- **Dockyard Building:**
  - `DockyardRecipeManager` automatically loads `data/<namespace>/dockyard_recipes/<path>.json` for any ship registered in `ShipRegistry` (`build_time` + `ingredients` supporting `tag` and `item`).
  - `DockyardBlockEntity` uses `ShipType.summon(level, x, y, z)` and sets `WoodType` + initial yaw facing outward into deep water.
- **Configuration (`SmallShipsConfig.defineAttributes`):**
  - Public factory method `SmallShipsConfig.defineAttributes(ForgeConfigSpec.Builder, prefix, maxHealth, maxSpeed, maxReverseSpeed, maxRotationSpeed, acceleration, rotationAcceleration)` allows `culturalships` to expose all 23 custom vessels' stats in `culturalships-server.toml` using Small Ships' native `ShipAttributes` record and attribute pipeline.

---

## 6. Architecture Decision for 26 Cultural Vessels

| Group | Source | Strategy |
| :--- | :--- | :--- |
| **13 Indigenous / River Canoes** (`Guarani ×3`, `Haudenosaunee ×3`, `Hausa ×3`, `Maya ×4`) | Original (`culturalships`) | Built parametrically with distinct cross-sections (monoxylous dugout, flared birch-bark, wide planked pirogue, Maya stepped/canopy merchant canoe), pure-oar (`Paddleable`, no `Sailable`), custom textures, `DockyardRecipe`, seat layouts & cargo racks |
| **Nordic Fleet (6 vessels)** | 5 Original (`culturalships`) + 1 Reused/Associated (`smallships:drakkar`) | `nordic_fishing_boat`, `nordic_karvi`, `nordic_knarr`, `nordic_snekkja`, `nordic_longship` as original `culturalships` entities (`Sailable + Paddleable` as authentic + custom Nordic sails/rigging), plus formal catalog mapping of `nordic_drakkar` -> `smallships:drakkar` |
| **Pirate Fleet (7 vessels)** | 5 Original (`culturalships`) + 2 Reused/Associated (`smallships:brigg`, `smallships:galleon`) | `pirate_boat` (`Paddleable`), `pirate_sloop`, `pirate_schooner`, `pirate_brigantine`, `pirate_frigate` (`Sailable`, multi-mast sails & gunwales) as original `culturalships` entities, plus formal catalog mapping of `pirate_brigg` -> `smallships:brigg` and `pirate_galleon` -> `smallships:galleon` |

**Total in Catalog:** **26 vessels** (**23 original `culturalships` entities + 3 reused/associated `smallships` ships**).
