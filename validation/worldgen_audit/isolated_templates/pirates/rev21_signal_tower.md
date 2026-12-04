# Template Card: `tribesofmca:modular/pirates/rev21_signal_tower`

- **Culture:** `pirates`
- **Origin:** `hydrogen_rev21_prior`
- **Category:** `DEFENSIVE`
- **File:** `src/main/resources/data/tribesofmca/structures/modular/pirates/rev21_signal_tower.nbt`
- **Dimensions (W×H×D):** `9×17×9`
- **Non-Air Blocks:** `284` (`15` unique)
- **Doors:** `0` (Inferred entrance side: `NONE_DETECTED`)
- **POIs detected:** `{"lighting": 2, "jigsaw": 1}`
- **Dependencies:** `none`
- **Active in Worldgen:** `False` (Used by: `none`)
- **Validation Status:** `DEFECTS_IDENTIFIED`

## Perspectives Rendered
1_Fachada_Frontal, 2_Fachada_Traseira, 3_Lateral_Esquerda, 4_Lateral_Direita, 5_Vista_Superior, 6_Iso_Frontal, 7_Iso_Traseira, 8_Interior_Corte_Y4, 9_Corte_Vertical_X4, 10_Fundacao_Y0_2, 11_Acesso_Frontal_Zoom, 12_Equipamentos_POIs

## Automated Block & Geometry Checks
- Connected components: `4`
- Inferred floor Y: `2`
- Low headroom cells (<3): `0`
- Roof gaps: `0`

## Detected Issues
- **[P2_MEDIUM] INVALID_JIGSAW_ORIENTATION**: 1 jigsaw block(s) with invalid 1.20.1 orientation
- **[P1_HIGH] DISCONNECTED_OR_FLOATING_COMPONENT**: 3 disconnected component(s): [{'size': 8, 'minY': 15, 'sample': [3, 15, 3], 'block': 'tribesofmca:clay_roof_corner'}, {'size': 1, 'minY': 16, 'sample': [4, 16, 4], 'block': 'tribesofmca:clay_roof_ridge'}, {'size': 1, 'minY': 2, 'sample': [4, 2, 8], 'block': 'minecraft:jigsaw'}]

![Template Sheet](rev21_signal_tower_sheet.png)
