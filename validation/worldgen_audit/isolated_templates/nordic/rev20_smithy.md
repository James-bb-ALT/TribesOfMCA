# Template Card: `tribesofmca:modular/nordic/rev20_smithy`

- **Culture:** `nordic`
- **Origin:** `hydrogen_rev20_prior`
- **Category:** `WORKSHOP_OR_PRODUCTION`
- **File:** `src/main/resources/data/tribesofmca/structures/modular/nordic/rev20_smithy.nbt`
- **Dimensions (W×H×D):** `15×13×17`
- **Non-Air Blocks:** `837` (`28` unique)
- **Doors:** `2` (Inferred entrance side: `SOUTH(z=D-1)`)
- **POIs detected:** `{"workstations_or_markers": 5, "storage": 1, "doors_gates": 2, "lighting": 1, "jigsaw": 1}`
- **Dependencies:** `none`
- **Active in Worldgen:** `False` (Used by: `none`)
- **Validation Status:** `DEFECTS_IDENTIFIED`

## Perspectives Rendered
1_Fachada_Frontal, 2_Fachada_Traseira, 3_Lateral_Esquerda, 4_Lateral_Direita, 5_Vista_Superior, 6_Iso_Frontal, 7_Iso_Traseira, 8_Interior_Corte_Y4, 9_Corte_Vertical_X7, 10_Fundacao_Y0_2, 11_Entrada_Principal, 12_Equipamentos_POIs

## Automated Block & Geometry Checks
- Connected components: `4`
- Inferred floor Y: `2`
- Low headroom cells (<3): `0`
- Roof gaps: `0`

## Detected Issues
- **[P2_MEDIUM] INVALID_JIGSAW_ORIENTATION**: 1 jigsaw block(s) with invalid 1.20.1 orientation
- **[P1_HIGH] DISCONNECTED_OR_FLOATING_COMPONENT**: 3 disconnected component(s): [{'size': 17, 'minY': 11, 'sample': [7, 11, 1], 'block': 'tribesofmca:norse_crossed_beam'}, {'size': 1, 'minY': 5, 'sample': [7, 5, 7], 'block': 'minecraft:lantern'}, {'size': 1, 'minY': 5, 'sample': [7, 5, 12], 'block': 'minecraft:lantern'}]
- **[P2_MEDIUM] FLOATING_LANTERN_OR_DECOR**: Unsupported hanging blocks: [[7, 5, 7, 'minecraft:lantern'], [7, 5, 12, 'minecraft:lantern']]

![Template Sheet](rev20_smithy_sheet.png)
