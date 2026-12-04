# Wing rib depth trial

## Question

Do the five articulated structural cuboids obscure the dorsal feather silhouette enough to justify moving them below the feather plane?

## Method

`tools/build_wing_rib_depth_trials.py` built left-wing diagnostic scenes from the current Icy Medium horse source and generated the current wing geometry with `structural_scale=0.25`. It compared the current rib positions with vertical offsets of `-0.75` and `-1.5` model units. Rib dimensions, pivots, bones, span, feather geometry and pose stayed fixed. Blender 4.5.4 Workbench rendered top, bottom, side and isometric views at 1920×1080 for each configuration.

## Evidence

Images are under `renders/diagnostics/art_refinement_trials/rib_depth/`:

- `baseline/fully_open/`
- `ribs_lowered_075/fully_open/`
- `ribs_lowered_150/fully_open/`

The 0.75 offset slightly reduces rib exposure from above while keeping their structural surfaces present in the lower and side views. The 1.5 offset suppresses more of the visible rib edge from above but increases the separation between the ribs and the feather plane. Neither trial removes the dense stepped feather pattern that remains the principal art-direction concern.

## Decision

Do not promote either offset to the deliverable geometry yet. The dorsal improvement is modest, and these static single-wing views do not establish attachment continuity through articulated poses or clearance against the horse and equipment. Keep the baseline model unchanged. Any future rib-depth change must pass multi-pose contact and in-game joint review before adoption.

## Validation limits

- This is a Blender geometry comparison, not an in-game capture.
- Only the left wing and fully-open pose were rendered.
- No collision or 50 ms sequence validation was run for the offset trials.
