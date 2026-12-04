# GeckoLib flap sample review

## Evidence

The isolated Forge 47.4.28 / Minecraft 1.20.1 / GeckoLib 4.8.6 harness ran the temporary `animation.harness.wing_flap` controller. Direct in-game screenshots at ticks 100, 110, 120, and 130 show the rendered Pegasus wing in visibly different raised, descending, and sideward poses.

- Sequence contact sheet: `renders/in_game/GECKOLIB_FLAP_SEQUENCE_v21.png`
- Individual frames: `renders/in_game/GECKOLIB_FLAP_TICK_{100,110,120,130}_v21.png`
- Source animation: `local_development/forge_harness/src/main/resources/assets/mythicequineharness/animations/harness.animation.json`
- Renderer/model: `local_development/forge_harness/src/main/java/dev/arandu/mythicequineharness/MythicEquineModel.java`

## Limits

This proves that the temporary GeckoLib controller changes the rendered pose at the sampled frames. Four samples spaced 10 game ticks apart do not establish continuous interpolation quality at the specification's 50 ms maximum interval, production animation behavior, numeric bone telemetry, or compatibility with Icy's procedural horse animation. Those remain partial.
