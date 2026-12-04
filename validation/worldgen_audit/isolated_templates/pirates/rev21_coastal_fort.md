# Template Card: `tribesofmca:modular/pirates/rev21_coastal_fort`

- **Culture:** `pirates`
- **Origin:** `hydrogen_rev21_prior`
- **Category:** `DEFENSIVE`
- **File:** `src/main/resources/data/tribesofmca/structures/modular/pirates/rev21_coastal_fort.nbt`
- **Dimensions (W×H×D):** `25×10×25`
- **Non-Air Blocks:** `2456` (`19` unique)
- **Doors:** `0` (Inferred entrance side: `NONE_DETECTED`)
- **POIs detected:** `{"storage": 3, "beds_or_platforms": 1, "lighting": 1, "doors_gates": 1, "jigsaw": 1}`
- **Dependencies:** `none`
- **Active in Worldgen:** `False` (Used by: `none`)
- **Validation Status:** `DEFECTS_IDENTIFIED`

## Perspectives Rendered
1_Fachada_Frontal, 2_Fachada_Traseira, 3_Lateral_Esquerda, 4_Lateral_Direita, 5_Vista_Superior, 6_Iso_Frontal, 7_Iso_Traseira, 8_Interior_Corte_Y4, 9_Corte_Vertical_X12, 10_Fundacao_Y0_2, 11_Entrada_Principal, 12_Equipamentos_POIs

## Automated Block & Geometry Checks
- Connected components: `7`
- Inferred floor Y: `2`
- Low headroom cells (<3): `0`
- Roof gaps: `0`

## Detected Issues
- **[P2_MEDIUM] INVALID_JIGSAW_ORIENTATION**: 1 jigsaw block(s) with invalid 1.20.1 orientation
- **[P2_MEDIUM] DISCONNECTED_OR_FLOATING_COMPONENT**: 6 disconnected component(s): [{'size': 1, 'minY': 4, 'sample': [5, 4, 8], 'block': 'minecraft:stone_brick_stairs'}, {'size': 1, 'minY': 5, 'sample': [5, 5, 9], 'block': 'minecraft:stone_brick_stairs'}, {'size': 1, 'minY': 6, 'sample': [5, 6, 10], 'block': 'minecraft:stone_brick_stairs'}, {'size': 1, 'minY': 7, 'sample': [5, 7, 11], 'block': 'minecraft:stone_brick_stairs'}]
- **[P1_HIGH] INACCESSIBLE_POI_OR_BED**: Unreachable bed/workstation/storage from exterior/door: [{'pos': [12, 3, 12], 'block': 'tribesofmca:cargo_barrel'}, {'pos': [13, 3, 12], 'block': 'tribesofmca:wooden_crate'}, {'pos': [18, 3, 6], 'block': 'minecraft:chest'}, {'pos': [19, 3, 7], 'block': 'minecraft:red_bed'}, {'pos': [19, 3, 8], 'block': 'minecraft:red_bed'}]

![Template Sheet](rev21_coastal_fort_sheet.png)
