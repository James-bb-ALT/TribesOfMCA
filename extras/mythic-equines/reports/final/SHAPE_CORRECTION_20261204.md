# Geometry correction, December 4, 2026

This report supersedes prior geometry and renderer status for the revised model hashes.
Earlier Minecraft captures and the four successful GeckoLib Blockbench imports refer
to prior files. Windows screenshot capture failed during those imports.

| Check | Result |
| --- | --- |
| Four named local variants | JSON and geometry equivalence passed. The regenerated files have no Blockbench import observation. |
| Wings | Offline Blender before/after views were inspected. The fold now follows the flanks. The two scapular roots seat on the body. Reflection passed for 31 bone and 73 cuboid pairs. |
| Pegasus fit | All six static reference poses passed the source cuboid audit. Each pose has two intentional scapula/body and scapula/armor contacts, with zero saddle or cross-wing contacts. The two zero-width Icy mane planes are kept in local composites and excluded from volume tests. |
| Unicorn fit | The shorter horn tilts forward from the forehead. On adult tagged Arabian horses, the addon draws one horn with or without the C&C item. The native Icy/C&C layer still runs for ordinary horses. SAT over 77 samples per configuration found zero copper rod collisions. Small armor and saddle conditions report only the seated first horn segment touching the head shell. |
| Build and artifact | Forge 47.4.28, Temurin 17.0.21, Gradle 8.14, clean build and reobfuscation passed. Gradle reported `test NO-SOURCE`. The JAR has 12 classes at classfile version 61. Authored assets and neutral material only. |
| Runtime | The revised JAR was not launched. Live renderer layer replacement, full modpack and rider clearance remain unverified for this revision. |

Local Blender comparison (before on the left, after on the right):
`renders/shape_review_20261204/comparison.jpg`. The inputs retain the existing neutral
diagnostic material. The revised JAR SHA-256 is
`4f48c650eada822aaa412daf0a9eee5c186c5e76e763886a3056777593535426`.

Commands used from the module root:

```text
python tools/build_models.py --icy-source local_development/icy-source --models-only
python tools/validate_variant_models.py
python tools/validate_pegasus_wing_symmetry.py
python tools/validate_unicorn_horn_equipment.py --icy-source local_development/icy-source --armor-offset-px 0 --output reports/rigging/COMPACT_HORN_EQUIPMENT_20261204.json --render renders/shape_review_20261204/horn_contact.png --head-render renders/shape_review_20261204/horn_contact_head.png
blender -b -t 6 --python-exit-code 1 --python tools/render_blender.py -- local_development/shape-review.json renders/shape_review_20261204
gradle -p production-addon --offline --no-daemon clean build -PequineModsDir=<installed-profile-mods>
```

The [wing fit](../rigging/PEGASUS_STATIC_FIT_20261204.json),
[horn fit](../rigging/COMPACT_HORN_EQUIPMENT_20261204.json) and
[variant equivalence](../geometry/VARIANT_IMPORT_VALIDATION.json) reports record
the geometry hashes. Full horse composites and Blender renders remain local.
