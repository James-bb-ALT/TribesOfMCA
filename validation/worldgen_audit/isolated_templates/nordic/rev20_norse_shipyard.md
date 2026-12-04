# Template Card: `tribesofmca:modular/nordic/rev20_norse_shipyard`

- **Culture:** `nordic`
- **Origin:** `hydrogen_rev20_prior`
- **Category:** `NAVAL_OR_DOCK`
- **File:** `src/main/resources/data/tribesofmca/structures/modular/nordic/rev20_norse_shipyard.nbt`
- **Dimensions (W×H×D):** `15×14×21`
- **Non-Air Blocks:** `946` (`20` unique)
- **Doors:** `0` (Inferred entrance side: `NONE_DETECTED`)
- **POIs detected:** `{"workstations_or_markers": 1, "storage": 1, "lighting": 1, "jigsaw": 1}`
- **Dependencies:** `none`
- **Active in Worldgen:** `False` (Used by: `none`)
- **Validation Status:** `DEFECTS_IDENTIFIED`

## Perspectives Rendered
1_Fachada_Frontal, 2_Fachada_Traseira, 3_Lateral_Esquerda, 4_Lateral_Direita, 5_Vista_Superior, 6_Iso_Frontal, 7_Iso_Traseira, 8_Interior_Corte_Y4, 9_Corte_Vertical_X7, 10_Fundacao_Y0_2, 11_Acesso_Frontal_Zoom, 12_Equipamentos_POIs

## Automated Block & Geometry Checks
- Connected components: `5`
- Inferred floor Y: `2`
- Low headroom cells (<3): `0`
- Roof gaps: `0`

## Detected Issues
- **[P2_MEDIUM] INVALID_JIGSAW_ORIENTATION**: 1 jigsaw block(s) with invalid 1.20.1 orientation
- **[P1_HIGH] DISCONNECTED_OR_FLOATING_COMPONENT**: 4 disconnected component(s): [{'size': 21, 'minY': 12, 'sample': [7, 12, 1], 'block': 'tribesofmca:norse_crossed_beam'}, {'size': 1, 'minY': 6, 'sample': [7, 6, 7], 'block': 'minecraft:lantern'}, {'size': 1, 'minY': 6, 'sample': [7, 6, 13], 'block': 'minecraft:lantern'}, {'size': 1, 'minY': 2, 'sample': [7, 2, 20], 'block': 'minecraft:jigsaw'}]
- **[P2_MEDIUM] FLOATING_LANTERN_OR_DECOR**: Unsupported hanging blocks: [[7, 6, 7, 'minecraft:lantern'], [7, 6, 13, 'minecraft:lantern']]

![Template Sheet](rev20_norse_shipyard_sheet.png)
