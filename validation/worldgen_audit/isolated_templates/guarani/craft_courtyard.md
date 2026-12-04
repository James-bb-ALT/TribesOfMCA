# Template Card: `tribesofmca:modular/guarani/craft_courtyard`

- **Culture:** `guarani`
- **Origin:** `base_or_legacy_modular`
- **Category:** `CIVIC_OR_ADMIN`
- **File:** `src/main/resources/data/tribesofmca/structures/modular/guarani/craft_courtyard.nbt`
- **Dimensions (W×H×D):** `17×15×20`
- **Non-Air Blocks:** `979` (`8` unique)
- **Doors:** `0` (Inferred entrance side: `NONE_DETECTED`)
- **POIs detected:** `{"workstations_or_markers": 2, "lighting": 1, "jigsaw": 1}`
- **Dependencies:** `none`
- **Active in Worldgen:** `False` (Used by: `pool:modular/guarani/craft_courtyard_lot.json`)
- **Validation Status:** `DEFECTS_IDENTIFIED`

## Perspectives Rendered
1_Fachada_Frontal, 2_Fachada_Traseira, 3_Lateral_Esquerda, 4_Lateral_Direita, 5_Vista_Superior, 6_Iso_Frontal, 7_Iso_Traseira, 8_Interior_Corte_Y2, 9_Corte_Vertical_X8, 10_Fundacao_Y0_2, 11_Acesso_Frontal_Zoom, 12_Equipamentos_POIs

## Automated Block & Geometry Checks
- Connected components: `10`
- Inferred floor Y: `0`
- Low headroom cells (<3): `0`
- Roof gaps: `4`

## Detected Issues
- **[P1_HIGH] DISCONNECTED_OR_FLOATING_COMPONENT**: 9 disconnected component(s): [{'size': 109, 'minY': 11, 'sample': [5, 11, 5], 'block': 'minecraft:hay_block'}, {'size': 9, 'minY': 10, 'sample': [4, 10, 7], 'block': 'minecraft:hay_block'}, {'size': 9, 'minY': 10, 'sample': [12, 10, 7], 'block': 'minecraft:hay_block'}, {'size': 1, 'minY': 10, 'sample': [4, 10, 5], 'block': 'minecraft:hay_block'}]
- **[P2_MEDIUM] FLOATING_LANTERN_OR_DECOR**: Unsupported hanging blocks: [[4, 7, 11, 'minecraft:lantern'], [12, 7, 11, 'minecraft:lantern']]
- **[P2_MEDIUM] ROOF_GAP**: 4 isolated 1x1 roof hole(s) surrounded on all 4 sides by roof blocks

![Template Sheet](craft_courtyard_sheet.png)
