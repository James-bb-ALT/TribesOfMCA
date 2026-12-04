# Wing-root coverts and Optimized FPS validation

The 0.1.2-local Pegasus geometry adds eight short feather bones on each side
from the flank to the elbow. The new feathers move with the shoulder or elbow
and overlap the existing coverts. Narrower ribs keep the structure under the
feathers. The editable compact horn shape stays the same. Its runtime export now compensates for GeckoLib's baked axis conventions.

| Check | Result |
| --- | --- |
| Geometry | Four named variants pass structural equivalence. Wing reflection passes for 39 bone pairs and 89 cuboid pairs. |
| Static fit | Six poses checked against Icy's Medium body, armor and saddle. Contacts are limited to the two attachment caps and, in three poses, the first short feather on each side. Zero saddle and cross-wing overlaps. |
| Offline renders | Six matched before/after views generated in Blender. Local comparison at `renders/mantle_review_20261204/comparison.jpg`. |
| Build | Gradle 8.14 and Temurin 17.0.21, Forge 47.4.28. Build and reobfuscation passed. Gradle test task has no test sources. |
| Installed profile | The isolated Optimized FPS copy ran all 419 original top-level mod files with the production JAR and a separate QA harness. Forge registered the Arabian and Andalusian render layers. The copied world started, the QA player joined, and the production horn and both wing poses rendered. The final run exited with code 0. |
| Window | QA launch used 960 × 540 windowed settings. The QA GLFW window was confirmed on the secondary display on the right. The launcher now relocates visible QA child-process windows as well. A separate auxiliary child window verified the placement behavior; Crash Assistant and SuperChunk were not individually re-triggered. |
| Caverns & Chasms | Absent from the tested Optimized FPS profile. Separate Forge test with Caverns & Chasms 2.1.3 captured the tagged horse with the real item and copper armor. From the tested side angle, the copper rod still partly masks the horn. |

The final build and the copies installed in both QA profiles had SHA-256
`ac1cbab76cf42fca85ead289f7202eb17745f1790637a3d549106d47e871e572`.
The generated wings-only geometry was
`49e8a9d35afb32959a3db2a9a52a548c32c97dedc5649c4cd8de5c8bf12fc719`.

Model commands from this module:

```text
python tools/build_models.py --icy-source local_development/icy-source --models-only
python tools/validate_variant_models.py
python tools/validate_pegasus_wing_symmetry.py
gradle -p production-addon --offline --no-daemon --max-workers=2 build
python local_development/forge_harness/launch_distribution_runtime_qa.py --timeout 270
```

The runtime probe uses a copy of the profile's existing QA world and records
screenshots through Minecraft's framebuffer API. The installed profile settings
and saves were not edited. The final Optimized FPS test copied the resource and shader pack directories into the QA instance. A ModernFix audit logged a missing optional JEI
class during startup. The integrated server and both addon render paths ran
after that message.

## In-game screenshots

Six 960 × 540 PNGs per profile were captured with Minecraft's framebuffer API
before GUI drawing. Local images and contact sheets are under
`renders/mantle_review_20261204/in_game/optimized_fps` and
`renders/mantle_review_20261204/in_game/caverns_and_chasms`.
The [capture manifest](IN_GAME_WING_ROOT_CAPTURE_20261204.json) records the PNG,
JAR and log hashes and the corresponding renderer events.
