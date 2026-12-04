# Template Card: `tribesofmca:modular/nordic/rev20_fishing_hut`

- **Culture:** `nordic`
- **Origin:** `hydrogen_rev20_prior`
- **Category:** `RESIDENTIAL`
- **File:** `src/main/resources/data/tribesofmca/structures/modular/nordic/rev20_fishing_hut.nbt`
- **Dimensions (W×H×D):** `11×10×13`
- **Non-Air Blocks:** `383` (`22` unique)
- **Doors:** `2` (Inferred entrance side: `SOUTH(z=D-1)`)
- **POIs detected:** `{"storage": 1, "doors_gates": 1, "lighting": 1, "jigsaw": 1, "workstations_or_markers": 1}`
- **Dependencies:** `none`
- **Active in Worldgen:** `False` (Used by: `none`)
- **Validation Status:** `DEFECTS_IDENTIFIED`

## Perspectives Rendered
1_Fachada_Frontal, 2_Fachada_Traseira, 3_Lateral_Esquerda, 4_Lateral_Direita, 5_Vista_Superior, 6_Iso_Frontal, 7_Iso_Traseira, 8_Interior_Corte_Y4, 9_Corte_Vertical_X5, 10_Fundacao_Y0_2, 11_Entrada_Principal, 12_Equipamentos_POIs

## Automated Block & Geometry Checks
- Connected components: `3`
- Inferred floor Y: `2`
- Low headroom cells (<3): `2`
- Roof gaps: `0`

## Detected Issues
- **[P2_MEDIUM] INVALID_JIGSAW_ORIENTATION**: 1 jigsaw block(s) with invalid 1.20.1 orientation
- **[P1_HIGH] DISCONNECTED_OR_FLOATING_COMPONENT**: 2 disconnected component(s): [{'size': 13, 'minY': 8, 'sample': [5, 8, 1], 'block': 'tribesofmca:norse_crossed_beam'}, {'size': 1, 'minY': 4, 'sample': [5, 4, 5], 'block': 'minecraft:lantern'}]
- **[P2_MEDIUM] FLOATING_LANTERN_OR_DECOR**: Unsupported hanging blocks: [[5, 4, 5, 'minecraft:lantern']]

![Template Sheet](rev20_fishing_hut_sheet.png)
