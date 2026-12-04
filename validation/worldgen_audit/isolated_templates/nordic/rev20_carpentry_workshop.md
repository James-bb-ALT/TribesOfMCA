# Template Card: `tribesofmca:modular/nordic/rev20_carpentry_workshop`

- **Culture:** `nordic`
- **Origin:** `hydrogen_rev20_prior`
- **Category:** `WORKSHOP_OR_PRODUCTION`
- **File:** `src/main/resources/data/tribesofmca/structures/modular/nordic/rev20_carpentry_workshop.nbt`
- **Dimensions (W×H×D):** `13×12×13`
- **Non-Air Blocks:** `423` (`22` unique)
- **Doors:** `0` (Inferred entrance side: `NONE_DETECTED`)
- **POIs detected:** `{"workstations_or_markers": 2, "storage": 1, "lighting": 1, "jigsaw": 1}`
- **Dependencies:** `none`
- **Active in Worldgen:** `False` (Used by: `none`)
- **Validation Status:** `DEFECTS_IDENTIFIED`

## Perspectives Rendered
1_Fachada_Frontal, 2_Fachada_Traseira, 3_Lateral_Esquerda, 4_Lateral_Direita, 5_Vista_Superior, 6_Iso_Frontal, 7_Iso_Traseira, 8_Interior_Corte_Y4, 9_Corte_Vertical_X6, 10_Fundacao_Y0_2, 11_Acesso_Frontal_Zoom, 12_Equipamentos_POIs

## Automated Block & Geometry Checks
- Connected components: `4`
- Inferred floor Y: `2`
- Low headroom cells (<3): `0`
- Roof gaps: `0`

## Detected Issues
- **[P2_MEDIUM] INVALID_JIGSAW_ORIENTATION**: 1 jigsaw block(s) with invalid 1.20.1 orientation
- **[P1_HIGH] DISCONNECTED_OR_FLOATING_COMPONENT**: 3 disconnected component(s): [{'size': 13, 'minY': 10, 'sample': [6, 10, 1], 'block': 'tribesofmca:norse_crossed_beam'}, {'size': 1, 'minY': 5, 'sample': [6, 5, 6], 'block': 'minecraft:lantern'}, {'size': 1, 'minY': 2, 'sample': [6, 2, 12], 'block': 'minecraft:jigsaw'}]
- **[P2_MEDIUM] FLOATING_LANTERN_OR_DECOR**: Unsupported hanging blocks: [[6, 5, 6, 'minecraft:lantern']]
- **[P1_HIGH] INACCESSIBLE_POI_OR_BED**: Unreachable bed/workstation/storage from exterior/door: [{'pos': [9, 3, 4], 'block': 'tribesofmca:norse_storage_barrel'}]

![Template Sheet](rev20_carpentry_workshop_sheet.png)
