# Public art and implementation reference review

Research checked 2026-12-03. Sources were read for concepts and public implementation notes only; no third-party model, texture, animation, or other asset was downloaded or reused. The Exa route in Agent Reach was unavailable (`Unknown MCP server 'exa'`), so the Agent Reach Jina Reader was used on the project URLs supplied by the specification and on public project APIs/READMEs.

## Findings relevant to this phase

| Reference | Source-backed observation | Application to Mythic Equines |
|---|---|---|
| Icy's Better Horses | The Forge 1.20.1 source/JAR audit identifies Arabian `SmallHorseGeometry` and Andalusian `MediumHorseGeometry` as Java `ModelPart` bodies, with the procedural Icy horse rig. The public stabilizer guide defines `CLOSED`, `HALF_OPEN`, and `OPEN` states and recommends a horse-sized attachment layer with those three poses. | Keep the selected Icy body and animation transforms as the visual base. Treat any future saddle/wing attachment as a separate renderer layer and preserve three validated wing states. The installed Forge source remains authoritative over the newer Fabric guide. |
| Ultimate Unicorn | The Modrinth project description names unicorn, Pegasus, Nightmare, and other horse breeds, with equipment and breeding-driven traits. It is a broad creature/gameplay reference; its public description does not document a 3-joint feather rig or geometry dimensions. | Use it to compare recognizable creature/variant framing only. Do not infer rig architecture or reuse its assets. |
| Mo' Creatures / MoCreaturesExtended | The horse wiki is a legacy appearance, equipment, riding, and breed reference. The Extended repository presents itself as an extension and declares GPL-3.0. These sources do not establish a compatible Forge 1.20.1 model API. | Use only as historical silhouette/variant context; do not let old geometry determine the target quality or import its assets. |
| Mythos & Mortals | The public project page advertises a Forge 1.20.1 build and includes a Pegasus creature. The page is a gameplay description, not a technical model/rig document. | Compare the visible creature silhouette and feather layering from the supplied project imagery during art review. Treat any resemblance as an art-direction reference only; no geometry or texture was copied. |
| Mo' Horses | The public README describes a modern rebuild of Mo' Creatures horses on top of the vanilla horse look, with wings and horns added. Its current README targets Minecraft 26.3 and Java 25, not this Forge 1.20.1 project. | The modular “base horse plus additions” pattern supports retaining Icy's body. Its current APIs and code are not a Forge 1.20.1 implementation source. |
| Unicorns & Legends | The Modrinth project page describes unicorn and Pegasus variants, equipment, and fantasy abilities, but provides no geometry or joint specification. | Use for high-level fantasy variant comparison only. Keep Ivory/Obsidian and Celestial/Eclipse as shared-geometry configurations, as required here. |
| GeckoLib | The isolated harness resolves the generated geometry with GeckoLib 4.8.6, while the selected Icy pack dependency is GeckoLib 4.7.2+. The public repository is a general animation-library reference, not evidence that legacy procedural Java horse poses retarget automatically. | Continue treating `ModelPart` to `GeoModel` pose transfer and interpolation as an explicit unverified bridge; do not claim direct animation compatibility. |

## Limits and implications

- The official Icy source and installed Forge JAR define body proportions, bones, renderer selection, and licensing constraints; these take precedence over other mods.
- The public reference descriptions are insufficient to validate fine anatomical proportions, feather overlap, or hidden rig behavior. Those questions remain subject to image review and numerical checks in this workbench.
- No external asset is incorporated. The Icy-derived body composites remain in `local_development/` and are not redistributable without written permission.
- This review documents the intended reference use after the geometry already existed; it is not evidence that every reference was inspected before modeling began.

## Sources

- [Icy's Better Horses Forge repository](https://github.com/Icywhenhot/Icy-s-Better-Horses)
- [Icy stabilizer model guide](https://github.com/Icywhenhot/Icy-s-Better-Horses/blob/26.2-remodled-fab/docs/horse-stabilizer-model-guide.md)
- [Ultimate Unicorn on Modrinth](https://modrinth.com/mod/wings-horns-and-hooves-the-ultimate-unicorn-mod)
- [Mo' Creatures horse wiki](https://mocreatures.fandom.com/wiki/Horse)
- [MoCreaturesExtended repository](https://github.com/Elite-Modding-Team/MoCreaturesExtended)
- [Mythos & Mortals on CurseForge](https://www.curseforge.com/minecraft/mc-mods/mythos-mortals)
- [Mo' Horses repository](https://github.com/dillasyx/MoHorses)
- [Unicorns & Legends on Modrinth](https://modrinth.com/project/unicorns-legends)
- [GeckoLib repository](https://github.com/bernie-g/geckolib)
