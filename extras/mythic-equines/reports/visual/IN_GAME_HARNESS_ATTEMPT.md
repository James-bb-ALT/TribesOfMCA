# In-game harness validation (Forge 1.20.1)

Date: 2026-12-03

## Earlier geometry pass (GeckoLib 4.8.5)

- Minecraft 1.20.1, Forge 47.4.28, Java 17.0.21, GeckoLib Forge 4.8.5, Icy's Better Horses 2.1.8.
- Local-only harness: `mythic-equines-visual-harness-0.1.0-local.jar`, SHA-256 `DF1477B61B7AF9AC525E2A321A63EF13A98BA792A02C4501AFA52FEF1B6A00CD`.
- Used an isolated client and a harness-owned QA world that the harness regenerates for each capture. No user world was opened or edited.
- The client log records all four variants spawning at y=114, the player teleporting to the elevated QA platform, and both Minecraft `Screenshot.grab()` callbacks completing.
- Geometry now uses a 256×256 atlas with original body UVs preserved and new horn/wing UV islands packed into the right half.
- [Four variants in Forge](../../renders/in_game/mythic_equines_harness_group_v12.png)
- [Mounted Pegasus in Forge](../../renders/in_game/mythic_equines_harness_mounted_rider_v12.png)

The screenshots are direct Minecraft captures at 1100×720. They confirm that the four updated geometry assets load and render through GeckoLib on Forge and that the Pegasus can be mounted with the rider visible. The elevated clear pad removed the prior obstructing terrain; distant terrain remains on the horizon. The UV change is exercised by this runtime build, although the checker atlas exercises the packed islands, while the neutral material limits how much individual island placement can be judged at this distance. The final group shot was recaptured at a closer range.

## Limits

- The flat neutral gray and checker materials are synthetic diagnostic textures. They are not final art and do not copy Icy textures. Horn and wing geometry are visible, but this is not visual approval of final materials.
- Saddle and armor in the harness are synthetic geometry proxies. Compatibility with Icy's production equipment models, inventory flow and all-angle clearance remains untested.
- These captures do not prove ground contact, hitbox correctness, rider clipping absence across angles, wing clearance across poses, flight behavior or animation timing.
- The generated `unicorn_small.bbmodel` and `pegasus_medium.bbmodel` were opened in Blockbench 5.2.4 with the GeckoLib plugin enabled; both showed the “GeckoLib Animated Model” format and 34/169 outliner cuboids. The primary Blockbench session and its unsaved document remain untouched. The exported `.geo.json` opens under Blockbench’s Bedrock Entity format; it is the GeckoLib `.bbmodel` that serves as the editable project. Plugin import confirms project parsing and visible outliner contents only. GeckoLib interpolation, original Icy animation attachment, final UV material/texture review, and all-angle equipment clearance remain incomplete. Same-wing SAT hits are classified in `reports/rigging/WING_CONTACT_REVIEW.md`; final wing silhouette/art-direction review remains open. See `reports/visual/BLOCKBENCH_IMPORT_VALIDATION.json` and `reports/final/MODELING_ACCEPTANCE_CHECKLIST.json`.
- A missing Patchouli advancement item is logged because Patchouli is absent in the minimal harness profile; it did not prevent the world or renderers from loading.

## Build/runtime evidence

The harness compiled with Gradle 8.8 and Java 17. Forge logged a local integrated server, successful login and four QA spawns. The screenshot callbacks completed. This verifies only the isolated harness and composed geometry runtime path; it does not certify the main Tribes of MCA mod or production Icy integrations.




## Exact installed GeckoLib retest and temporary wing animation (2026-12-03)

- Harness JAR SHA-256 at this earlier retest: 77AFF858B7636E5DDBBA5D8E1BF042188BFF1BE4D7C4FA55998A2090E74A0CF3.
- GeckoLib source profile JAR SHA-256: 6A7B96FAF47FF6F925A0934795A3A61FCA098FB82881F5BE5B48BB6E18AB4019.

Compiled and launched the local Forge 1.20.1 harness with installed GeckoLib 4.8.6 and Icy's Better Horses 2.1.8 jar. The harness-only Pegasus controller played `animation.harness.wing_flap` on the installed GeckoLib 4.8.6; the log records the loader upgrading from the previous local 4.8.5 copy and all four variants spawning. Four screenshots at ticks 100, 110, 120 and 130 use the same camera framing and show the wing cycle changing, followed by one mounted-rider capture. See `GECKOLIB_FLAP_TICK_100.png`, `GECKOLIB_FLAP_TICK_110.png`, `GECKOLIB_FLAP_TICK_120.png`, `GECKOLIB_FLAP_TICK_130.png` and `GECKOLIB_FLAP_MOUNTED_RIDER.png` in this directory. The harness build and runtime were tested on Java 17, matching the Forge toolchain. This validates GeckoLib controller playback and transform interpolation in the isolated renderer. The broad, dramatic fold at part of the cycle is intentional for diagnosis and needs art-direction review; it is not a proposed final flap. Icy animation transitions and production equipment/renderer integration remain untested. A later v24 run additionally captured 17 direct frames at 50 ms intervals through a complete 0.8 s temporary animation on the current exported Pegasus GeoModel using the native GeckoLib GeoEntityRenderer; see `NATIVE_GECKOLIB_ANIMATION_VALIDATION.json`.

## Current geometry status (2026-12-03, narrowed-rib capture)

The refmap failure was resolved in the isolated ForgeGradle client by enabling SRG-to-official refmap remapping with `build/createSrgToMcp/output.srg`. The harness also had a capture path defect: `Screenshot.grab` received the `screenshots` folder and appended another `screenshots` segment. Passing the game directory fixed it.

The refreshed Forge client loaded Icy Better Horses 2.1.8, GeckoLib 4.8.6, and the current composites. The first successful pass used 854×480 (v13); the recapture below uses 1100×720 to match the previous direct-capture resolution. Logs record the Icy Pegasus layer attached to Arabian `SmallHorseRenderer` and Andalusian `MediumHorseRenderer`; four Mythic variants and both Icy horses spawned in a project-local copy of the earlier harness QA world. No user world was opened or changed.

Current Pegasus geometry SHA-256: `495A54234DE0D1F67FADBF8659E893E57161056681767154B47C1F17CA30BDD5`. Harness JAR after the capture-path fix: `DD831E27DF4FBE8DF313D705130164806DB509F38040506A3CC35A4C5A928BD7`. Seven direct Minecraft captures at 1100×720 are in `renders/in_game/`: `mythic_equines_harness_icy_overlay_clean_v14.png`, `mythic_equines_harness_group_v14.png`, `mythic_equines_harness_mounted_rider_v14.png`, and `GECKOLIB_FLAP_TICK_100_v14.png` through `GECKOLIB_FLAP_TICK_130_v14.png`. The 854×480 v13 pass remains available as an earlier successful capture. SHA-256 values and exact dimensions are recorded in `ICY_RENDERER_INTEGRATION.json`.

The capture verifies current geometry in the isolated GeckoLib harness and the diagnostic layer on live Icy renderer classes. Materials and tack remain synthetic; this does not establish production addon packaging, legacy Icy animation compatibility, real Icy saddle/armor fit, all-angle clearance, or final art approval. The two current species source projects also have separately verified GeckoLib Blockbench imports (see `BLOCKBENCH_IMPORT_VALIDATION.json`). The older v12 capture and geometry hash remain preserved as historical evidence.


## Live Icy pose follow-up (v15)

The isolated ForgeGradle run enabled AI/navigation for the local Arabian and Andalusian preview entities, sampled their positions and walkAnimation position at 20-tick intervals, and captured `renders/in_game/ICY_WALK_GRAZE_TICK_300_v15.png` and `ICY_WALK_GRAZE_TICK_500_v15.png`. The images show live Icy gait and lowered-head graze poses while the diagnostic Pegasus `ModelPart` overlay is attached under the actual Icy root/body matrix. This validates renderer overlay placement under those Icy poses in the QA world. It does not retarget the standalone GeckoLib GeoModel, validate production packaging, or clear real tack/rider geometry.


## Real Icy tack and mounted rider follow-up (v16)

The isolated Forge harness equipped the live Icy Arabian with an iron horse armor item and the Andalusian with diamond horse armor; both also have actual saddle inventory state. The player was mounted on the equipped Andalusian. Four direct Minecraft 1100×720 screenshots were reviewed and recorded in `ICY_RENDERER_INTEGRATION.json`: `ICY_REAL_TACK_TICK_300_v16.png`, `ICY_REAL_TACK_TICK_500_v16.png`, and `ICY_MOUNTED_ANDALUSIAN_TICK_820_v16.png` / `...840...`. The seated rider is visible on the horse and lateral overlay wings remain visible. This is a runtime confirmation of real Icy equipment inventory/render layers and mounting in the isolated harness. Visual clearance remains partial: only rear views were captured, the rider obscures some saddle area, and all-angle/pose clearance plus production GeckoLib GeoModel retargeting and packaging remain unvalidated.


## Confirmed rider mounting and multi-angle clearance pass (v17)

The harness now creates a fresh isolated QA scene per client session, tames/owns both Icy preview horses for stable riding, equips actual inventory saddle and horse armor, and logs every `startRiding` attempt and passenger state. The server log confirms `Dev` stably passenger on the Icy Andalusian with one passenger; the client skips camera captures unless it sees a vehicle. Direct 1100×720 captures include rear at ticks 820/840, side at 860, elevated at 870, and opposite side at 880. `ICY_RENDERER_INTEGRATION.json` records SHA-256 values and the runtime method. Side view shows the wing fan close to the rider leg/flank; the opposite-side view is partly occluded by a diagnostic preview. This is useful evidence, not a clearance pass. A multi-pose/unobstructed both-side review and standalone GeoModel retargeting remain open.


## Mounted multi-pose follow-up (v22/v23)

The harness now samples six poses—folded, glide, half-open, upstroke, downstroke, and fully open—in four views each (rear, left, elevated, right). All 24 v22 screenshots show a server-confirmed mounted rider on the equipped Icy Andalusian with its real saddle and diamond barding. They are listed with hashes and exact source paths in `MULTIPOSE_CLEARANCE_VALIDATION.json`.

The v22 upstroke side views exposed rider-silhouette overlap. The v23 sweep trials captured eight additional views with two opposite shoulder-Y offsets. Sweep B (`wing_l_shoulder` Y = -35°, right = +35°) moved the raised fan aft and left more of the rider torso visible from both sides than the original upstroke or sweep A. It was selected for the temporary validation pose, then `test_poses.json`, all 14 temporary sequences, all 2,328 animation renders, and the Pegasus/Unicorn SAT report were regenerated. The 12 static Blender views for upstroke were also refreshed from the current pose.

The current Pegasus SAT covers 224 samples and the unicorn 67; both are `PASS` with no unexpected cuboid contacts. This SAT covers horse and add-on geometry only. The game screenshots are visual evidence from a diagnostic `ModelPart` overlay; neither they nor the SAT establish 3D intersection against the rider or armor, production renderer attachment, or continuous GeckoLib interpolation. Final wing/horn silhouette approval remains open.
