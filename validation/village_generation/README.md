# Village generation validation — 16.0.4

## Comparison basis

Both runs used seed `713`, Minecraft 1.20.1, Forge 47.4.28 and MCA Reborn 7.7.1-beta.6 on an isolated dedicated server. The old run used the original, read-only Tribes 16.0.2 JAR from the profile and added only the QA probe classes to a temporary copy. The profile JAR itself was not edited. The new run used the 16.0.4 build with the same probe. Neither Towns and Towers nor CTOV was loaded.

The comparison board renders saved `.mca` chunks, not an in-game camera. Red pixels identify `tribesofmca:` blocks between each structure's recorded vertical bounds; the remaining colors show top terrain categories. This makes structures readable through tree canopy, but does not substitute for a 3D client view.

![Saved chunk comparison](comparison-seed-713.png)

Separate captures: [before](before/) · [after](after/). Full server logs: [16.0.2 baseline](server-before-16.0.2-seed-713.log) · [16.0.4](server-after-16.0.4-seed-713.log).

## Results

| Culture / check | 16.0.2 baseline | 16.0.4 |
|---|---|---|
| Haudenosaunee | Valid start, 7 pieces | Valid start, 9 pieces |
| Maya | Valid start, 5 pieces | Valid start, 5 pieces |
| Nordic | No start found; 8 invalid Jigsaw orientation warnings in the scanned templates | Valid start, 5 pieces; no invalid orientation warnings |
| Pirates | Valid start, 12 pieces | Valid start, 11 pieces; a ship/deck module had water below 21/21 sample points |
| MCA villager path checks | 3 land routes and 2 ship-piece routes reachable | 4 land routes and 1 ship-deck route reachable |

In the updated run, each path test spawned two live MCA villagers, held the start/end chunks loaded, waited for the entities to enter the world, then asked the actual entity navigator for a route. All five routes reported `reachable=true`. This is a short A-to-B navigability check, not a long-duration behavior simulation.

Guarani and Hausa had no nearby structure start within the locator's configured radius for this seed. That records a seed/biome search result, not a failure to register those structures or a claim that they never generate.

## Changes included

- Structure start positions now anchor to the chunk center; settlement templates use the same center convention.
- Regional culture queries sample the biome at the actual surface height rather than a fixed underground Y coordinate.
- Pirate coastline snapshots sample every four blocks, resolving narrow inlets and berth placement more accurately.
- New Nordic and Pirate NBT revisions correct 25 invalid `minecraft:jigsaw` states from `orientation=south` to `south_up`. Historical revisions, template geometry, entities, and interiors are preserved. The template manifest is [villages-2400.json](../../docs/villages-2400.json).
- The design review used the data-driven Jigsaw pools, biome targeting, and exclusion/spacing concepts documented by Towns and Towers and CTOV. Their assets were not copied.

The static template check passed: `python tools/Verificar-Vilas-2400.py` → `PASS 28 revised templates; 25 Jigsaw orientations fixed; interiors, entities, block geometry and prior revisions preserved`.

## Separate new-world crash found in the profile

The latest client crash log (2026-11-30 17:10) fails while creating a world because the registry has unbound Towns and Towers IDs `mimic_desert` and `wreckage_ocean`. The T&T mod JAR was disabled, but its archive remained in the profile's `mods` directory with an optional T&T Waystone data pack. I moved that disabled archive, unchanged, to `Optimized fps/disabled-mod-archives/` so the pack cannot discover its orphaned data pack. No save, active mod JAR, or Tribes source file was changed for this separate profile fix. The profile has not yet been reopened in a client after that move, so that final UI-level repro check remains unclaimed.
