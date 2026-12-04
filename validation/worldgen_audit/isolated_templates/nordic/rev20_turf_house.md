# Template Card: `tribesofmca:modular/nordic/rev20_turf_house`

- **Culture:** `nordic`
- **Origin:** `hydrogen_rev20_prior`
- **Category:** `RESIDENTIAL`
- **File:** `src/main/resources/data/tribesofmca/structures/modular/nordic/rev20_turf_house.nbt`
- **Dimensions (W×H×D):** `13×10×15`
- **Non-Air Blocks:** `548` (`16` unique)
- **Doors:** `2` (Inferred entrance side: `SOUTH(z=D-1)`)
- **POIs detected:** `{"storage": 1, "beds_or_platforms": 1, "doors_gates": 1, "lighting": 2, "jigsaw": 1}`
- **Dependencies:** `none`
- **Active in Worldgen:** `False` (Used by: `none`)
- **Validation Status:** `DEFECTS_IDENTIFIED`

## Perspectives Rendered
1_Fachada_Frontal, 2_Fachada_Traseira, 3_Lateral_Esquerda, 4_Lateral_Direita, 5_Vista_Superior, 6_Iso_Frontal, 7_Iso_Traseira, 8_Interior_Corte_Y4, 9_Corte_Vertical_X6, 10_Fundacao_Y0_2, 11_Entrada_Principal, 12_Equipamentos_POIs

## Automated Block & Geometry Checks
- Connected components: `4`
- Inferred floor Y: `2`
- Low headroom cells (<3): `0`
- Roof gaps: `0`

## Detected Issues
- **[P2_MEDIUM] INVALID_JIGSAW_ORIENTATION**: 1 jigsaw block(s) with invalid 1.20.1 orientation
- **[P1_HIGH] DISCONNECTED_OR_FLOATING_COMPONENT**: 3 disconnected component(s): [{'size': 13, 'minY': 9, 'sample': [6, 9, 1], 'block': 'tribesofmca:turf_roof_ridge'}, {'size': 1, 'minY': 5, 'sample': [6, 5, 4], 'block': 'minecraft:lantern'}, {'size': 1, 'minY': 2, 'sample': [6, 2, 14], 'block': 'minecraft:jigsaw'}]
- **[P2_MEDIUM] FLOATING_LANTERN_OR_DECOR**: Unsupported hanging blocks: [[6, 5, 4, 'minecraft:lantern']]

![Template Sheet](rev20_turf_house_sheet.png)
