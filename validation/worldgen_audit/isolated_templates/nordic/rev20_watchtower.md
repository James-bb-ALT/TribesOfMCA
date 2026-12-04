# Template Card: `tribesofmca:modular/nordic/rev20_watchtower`

- **Culture:** `nordic`
- **Origin:** `hydrogen_rev20_prior`
- **Category:** `DEFENSIVE`
- **File:** `src/main/resources/data/tribesofmca/structures/modular/nordic/rev20_watchtower.nbt`
- **Dimensions (W×H×D):** `11×17×11`
- **Non-Air Blocks:** `550` (`16` unique)
- **Doors:** `2` (Inferred entrance side: `SOUTH(z=D-1)`)
- **POIs detected:** `{"doors_gates": 1, "lighting": 1, "jigsaw": 1}`
- **Dependencies:** `none`
- **Active in Worldgen:** `False` (Used by: `none`)
- **Validation Status:** `DEFECTS_IDENTIFIED`

## Perspectives Rendered
1_Fachada_Frontal, 2_Fachada_Traseira, 3_Lateral_Esquerda, 4_Lateral_Direita, 5_Vista_Superior, 6_Iso_Frontal, 7_Iso_Traseira, 8_Interior_Corte_Y4, 9_Corte_Vertical_X5, 10_Fundacao_Y0_2, 11_Entrada_Principal, 12_Equipamentos_POIs

## Automated Block & Geometry Checks
- Connected components: `2`
- Inferred floor Y: `2`
- Low headroom cells (<3): `0`
- Roof gaps: `0`

## Detected Issues
- **[P2_MEDIUM] INVALID_JIGSAW_ORIENTATION**: 1 jigsaw block(s) with invalid 1.20.1 orientation
- **[P2_MEDIUM] DISCONNECTED_OR_FLOATING_COMPONENT**: 1 disconnected component(s): [{'size': 1, 'minY': 2, 'sample': [5, 2, 10], 'block': 'minecraft:jigsaw'}]

![Template Sheet](rev20_watchtower_sheet.png)
