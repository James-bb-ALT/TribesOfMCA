# Template Card: `tribesofmca:modular/pirates/rev21_sailmakers_loft`

- **Culture:** `pirates`
- **Origin:** `hydrogen_rev21_prior`
- **Category:** `WORKSHOP_OR_PRODUCTION`
- **File:** `src/main/resources/data/tribesofmca/structures/modular/pirates/rev21_sailmakers_loft.nbt`
- **Dimensions (W×H×D):** `15×11×11`
- **Non-Air Blocks:** `452` (`21` unique)
- **Doors:** `0` (Inferred entrance side: `NONE_DETECTED`)
- **POIs detected:** `{"storage": 2, "workstations_or_markers": 1, "lighting": 1, "jigsaw": 1}`
- **Dependencies:** `none`
- **Active in Worldgen:** `False` (Used by: `none`)
- **Validation Status:** `DEFECTS_IDENTIFIED`

## Perspectives Rendered
1_Fachada_Frontal, 2_Fachada_Traseira, 3_Lateral_Esquerda, 4_Lateral_Direita, 5_Vista_Superior, 6_Iso_Frontal, 7_Iso_Traseira, 8_Interior_Corte_Y4, 9_Corte_Vertical_X7, 10_Fundacao_Y0_2, 11_Acesso_Frontal_Zoom, 12_Equipamentos_POIs

## Automated Block & Geometry Checks
- Connected components: `4`
- Inferred floor Y: `2`
- Low headroom cells (<3): `0`
- Roof gaps: `0`

## Detected Issues
- **[P2_MEDIUM] INVALID_JIGSAW_ORIENTATION**: 1 jigsaw block(s) with invalid 1.20.1 orientation
- **[P1_HIGH] DISCONNECTED_OR_FLOATING_COMPONENT**: 3 disconnected component(s): [{'size': 26, 'minY': 5, 'sample': [7, 5, 5], 'block': 'minecraft:lantern'}, {'size': 24, 'minY': 8, 'sample': [3, 8, 3], 'block': 'tribesofmca:clay_roof_corner'}, {'size': 1, 'minY': 2, 'sample': [7, 2, 10], 'block': 'minecraft:jigsaw'}]
- **[P1_HIGH] INACCESSIBLE_POI_OR_BED**: Unreachable bed/workstation/storage from exterior/door: [{'pos': [3, 3, 7], 'block': 'tribesofmca:wooden_crate'}, {'pos': [11, 3, 5], 'block': 'tribesofmca:cargo_barrel'}, {'pos': [4, 3, 3], 'block': 'minecraft:loom'}, {'pos': [10, 3, 3], 'block': 'minecraft:loom'}]

![Template Sheet](rev21_sailmakers_loft_sheet.png)
