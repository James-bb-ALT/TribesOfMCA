# Mythic Equines renderer candidate

Forge 47.4.28 / Minecraft 1.20.1 / Java 17. The addon provides geometry
overlays for tagged adult Icy horses, with a flat neutral material:

- Andalusian with `mythic_equines.pegasus` uses the articulated wings.
- Arabian with `mythic_equines.unicorn` uses the compact horn. With
  Caverns & Chasms installed, the Icy horn layer delegates as usual for
  ordinary horses, and the tagged adult Arabian renders the compact horn once.

## Build

Use JDK 17, Gradle 8.14 and Python 3 on PATH. Set `equineModsDir` to the
directory with the original Icy 2.1.8 and GeckoLib 4.8.6 Forge JARs. By default
Gradle looks in `../local_development/forge_harness/libs`. Blueprint and
Caverns & Chasms are resolved by their pinned Gradle coordinates.

```powershell
gradle --no-daemon clean build '-PequineModsDir=C:/path/to/mods'
```

Run from this directory. The reobfuscated JAR lands in `build/libs`.
The build uses the authored geometry in this source tree. The local composed
horse models and Icy source checkout are only needed to regenerate or audit
the model. Keep combined Icy assets local as specified in
[THIRD_PARTY_ASSETS.md](../THIRD_PARTY_ASSETS.md).

## 0.1.3-local

- Increased the compact horn's forward rake so Icy's idle head pose carries
  the tip toward the muzzle. Horn size and forehead attachment are unchanged.

## 0.1.2-local

- Added eight short covert feathers on each wing, from the Andalusian's flank
  to the elbow. Reduced the exposed support ribs beneath the coverts.
- Keeps the compact unicorn shape and accounts for GeckoLib's rotation and
  position conventions when exporting the horn for Icy's renderer.

[Wing-root review and Optimized FPS validation](../reports/final/WING_ROOT_AND_OPTIMIZED_FPS_20261204.md).

## 0.1.1-local

- Rebuilt the wing roots and reduced the gap at the inner feathers. The folded
  profile sweeps back along the flanks while keeping the articulated rig.
- Replaced the tall horn on tagged Arabian unicorns with a compact forehead
  fit that clears the copper rod without Icy's six-pixel lift.
- Packaged the authored geometry and diagnostic material as build inputs.

[Geometry, build and offline review](../reports/final/SHAPE_CORRECTION_20261204.md).
