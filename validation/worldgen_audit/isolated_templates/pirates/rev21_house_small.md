# Template Card: `tribesofmca:modular/pirates/rev21_house_small`

- **Culture:** `pirates`
- **Origin:** `hydrogen_rev21_prior`
- **Category:** `RESIDENTIAL`
- **File:** `src/main/resources/data/tribesofmca/structures/modular/pirates/rev21_house_small.nbt`
- **Dimensions (W×H×D):** `11×11×11`
- **Non-Air Blocks:** `348` (`24` unique)
- **Doors:** `2` (Inferred entrance side: `SOUTH(z=D-1)`)
- **POIs detected:** `{"storage": 2, "doors_gates": 2, "beds_or_platforms": 1, "lighting": 2, "jigsaw": 1}`
- **Dependencies:** `none`
- **Active in Worldgen:** `False` (Used by: `none`)
- **Validation Status:** `DEFECTS_IDENTIFIED`

## Perspectives Rendered
1_Fachada_Frontal, 2_Fachada_Traseira, 3_Lateral_Esquerda, 4_Lateral_Direita, 5_Vista_Superior, 6_Iso_Frontal, 7_Iso_Traseira, 8_Interior_Corte_Y4, 9_Corte_Vertical_X5, 10_Fundacao_Y0_2, 11_Entrada_Principal, 12_Equipamentos_POIs

## Automated Block & Geometry Checks
- Connected components: `4`
- Inferred floor Y: `2`
- Low headroom cells (<3): `0`
- Roof gaps: `0`

## Detected Issues
- **[P2_MEDIUM] INVALID_JIGSAW_ORIENTATION**: 1 jigsaw block(s) with invalid 1.20.1 orientation
- **[P1_HIGH] DISCONNECTED_OR_FLOATING_COMPONENT**: 3 disconnected component(s): [{'size': 16, 'minY': 8, 'sample': [3, 8, 3], 'block': 'tribesofmca:clay_roof_corner'}, {'size': 14, 'minY': 5, 'sample': [5, 5, 5], 'block': 'minecraft:lantern'}, {'size': 1, 'minY': 2, 'sample': [5, 2, 10], 'block': 'minecraft:jigsaw'}]

![Template Sheet](rev21_house_small_sheet.png)
