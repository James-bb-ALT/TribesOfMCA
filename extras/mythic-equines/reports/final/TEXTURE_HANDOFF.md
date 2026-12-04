# Texture handoff

## Source and atlas plan

The original Icy Arabian/Small and Andalusian/Medium body layers use a 128×128 texture atlas. Their original UV coordinates are retained in the source region `[0,0]–[128,128]` of each 256×256 composite atlas; do not repack or paint over them. New geometry occupies the right half (`x=128–256`) with boxed cuboid UVs and at least a one-pixel gutter. Use the existing 256×256 layout for future palette work so the native body texel scale and additional detail remain compatible. Geometry hashes, bounds, overlap results and atlas layout images are in `reports/geometry/UV_ATLAS_VALIDATION.json` and `unicorn_small_uv_layout.png` / `pegasus_medium_uv_layout.png`.

The validator found no out-of-bounds or overlapping added UV islands. It preserved two source unicorn hind-leg UV rectangles that extend from `v=117` to `v=131`; these are inherited Icy UV overruns, not new atlas defects, and were intentionally left unchanged. UV validity does not establish final texture appearance or runtime atlas routing.

## Geometry-to-material map

| Model region | Geometry in current model | Planned material group | Texture work needed |
| --- | --- | --- | --- |
| Body, head, muzzle, ears, mane, tail and legs | Original Icy Small/Medium Java cuboids and UVs | Icy-compatible body palette, mane, hoof, eye | Match the installed Icy horse texture visually; preserve the source UVs and acquire permission before copying any source artwork. |
| Unicorn horn | 7 tapered axial segments and 6 ridge cuboids | Horn base, horn body, ridge accent | Keep ridge shading legible at Minecraft texel scale; define a continuous value transition from forehead/base to tip. |
| Pegasus wing supports | 10 structural cuboids across shoulder, elbow and wrist regions | Wing structure / joint shadow | Separate structure from feather vanes while avoiding high-contrast bars that exaggerate the cuboid joints. |
| Primary flight feathers | 48 feather cuboids | Primaries | Establish vane direction and darker overlap near roots; preserve individually readable tapered tips. |
| Secondary flight feathers | 48 feather cuboids | Secondaries | Maintain the body-to-flight-surface transition and consistent feather flow. |
| Coverts | 40 feather cuboids | Coverts | Use restrained layered value changes so the stepped shingle surface does not become visually noisy. |
| Saddle, barding, reins and other equipment | Not part of the new model texture atlas; supplied by Icy or test harness | External equipment layers | Validate surface fit and render order against the live equipment textures; do not bake Icy equipment into these model textures. |

These groups are targets for future texture design, not implemented separate runtime materials. Current `neutral_new`, `neutral_original` and checker materials are diagnostic only. Every face of every new cuboid needs final texel artwork; prioritize the horn root/ridges, wing roots/joints, feather leading edges, and visible top/bottom feather surfaces in open and folded poses. Retain left/right texture continuity where mirrored geometry is used.

## Licensing and remaining gates

Keep all Icy body models, UVs and any texture references in local development. Do not copy Icy artwork or redistribute composites containing protected Icy assets without explicit permission under the applicable BML-1.0 terms. The original texture may be inspected locally for color matching; a compatible new palette should be authored independently if permission is unavailable. Do not begin final palette painting in this modeling phase. Live Icy texture sampling, final texture authoring, GeckoLib atlas routing, in-game material review and permission review remain pending.
