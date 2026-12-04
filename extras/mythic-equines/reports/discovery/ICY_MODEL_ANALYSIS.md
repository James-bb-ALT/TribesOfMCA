# Icy model analysis

The selected horse bodies are not GeckoLib geos. Arabian uses Icy's Small geometry and Andalusian uses Medium geometry. Their Java layer definitions define complete cube meshes with hierarchy names consumed by `BhHorseModel`. The visible source code preserves a shared horse rig with breed-scale geometry differences.

The JAR contains GeckoLib geometry and animations for the stabilizer/carts. The stabilizer reference is a single unparented-bone geometry group (two 15-cube wing panels, brace and two canisters). It informs broad shape and animation naming only; it does not provide the three-joint, feathered anatomy specified here.

Body to add-on correspondence is a *candidate*, not a verified render-layer mount: horn to `head2`; wings to the dorsal body volume behind `neck2`. Confirm exact posed surface and accessory-layer matrices in the live renderer before integration.

`BML-1.0` permits code use under attribution and anti-reposting terms but restricts use, modification and redistribution of assets without express written permission. All combined geometry is segregated under `local_development/` and is marked non-redistributable. No source textures were copied.
