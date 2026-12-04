# Flight feather width trial

## Question

Can reducing the primary and secondary feather widths make the open wing less like a dense shingle without damaging its outline?

## Method

`tools/build_wing_feather_width_trials.py` rebuilt the left wing from the exact Icy Medium source and compared the current width with scale factors `0.9` and `0.8` on primary and secondary flight feathers. Each cube remained centered on its original location. Root positions, lengths, thickness, pivots, rotations, bones, covert feathers, and structural ribs stayed fixed. Blender 4.5.4 Workbench rendered top, bottom, side, and isometric views at 1920×1080.

## Evidence and decision

See `renders/diagnostics/art_refinement_trials/feather_width/`.

Both reductions expose longer dark gaps between neighboring feathers in the top view. The 0.8 scale makes those gaps more pronounced; the 0.9 scale also makes them visible while retaining most of the dense surface. Neither is an acceptable improvement, so the production draft is unchanged. Width reduction alone is rejected; the remaining shingle appearance needs a redesign of feather shape/overlap rather than a simple global scale.

## Validation limits

- Only the fully-open left wing was rendered.
- No collision or 50 ms animation validation was run because neither candidate is promoted.
- The renders are Blender diagnostic images, not in-game captures.
