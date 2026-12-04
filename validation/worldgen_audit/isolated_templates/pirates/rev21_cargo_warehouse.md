# Template Card: `tribesofmca:modular/pirates/rev21_cargo_warehouse`

- **Culture:** `pirates`
- **Origin:** `hydrogen_rev21_prior`
- **Category:** `COMMERCIAL_OR_STORAGE`
- **File:** `src/main/resources/data/tribesofmca/structures/modular/pirates/rev21_cargo_warehouse.nbt`
- **Dimensions (W×H×D):** `21×17×15`
- **Non-Air Blocks:** `1280` (`20` unique)
- **Doors:** `0` (Inferred entrance side: `NONE_DETECTED`)
- **POIs detected:** `{"storage": 3, "lighting": 1, "jigsaw": 1}`
- **Dependencies:** `none`
- **Active in Worldgen:** `False` (Used by: `none`)
- **Validation Status:** `DEFECTS_IDENTIFIED`

## Perspectives Rendered
1_Fachada_Frontal, 2_Fachada_Traseira, 3_Lateral_Esquerda, 4_Lateral_Direita, 5_Vista_Superior, 6_Iso_Frontal, 7_Iso_Traseira, 8_Interior_Corte_Y4, 9_Corte_Vertical_X10, 10_Fundacao_Y0_2, 11_Acesso_Frontal_Zoom, 12_Equipamentos_POIs

## Automated Block & Geometry Checks
- Connected components: `2`
- Inferred floor Y: `2`
- Low headroom cells (<3): `0`
- Roof gaps: `0`

## Detected Issues
- **[P2_MEDIUM] INVALID_JIGSAW_ORIENTATION**: 1 jigsaw block(s) with invalid 1.20.1 orientation
- **[P2_MEDIUM] DISCONNECTED_OR_FLOATING_COMPONENT**: 1 disconnected component(s): [{'size': 1, 'minY': 2, 'sample': [10, 2, 14], 'block': 'minecraft:jigsaw'}]
- **[P1_HIGH] INACCESSIBLE_POI_OR_BED**: Unreachable bed/workstation/storage from exterior/door: [{'pos': [3, 3, 7], 'block': 'tribesofmca:wooden_crate'}, {'pos': [12, 3, 3], 'block': 'tribesofmca:wooden_crate'}, {'pos': [14, 3, 3], 'block': 'tribesofmca:wooden_crate'}, {'pos': [16, 3, 3], 'block': 'tribesofmca:wooden_crate'}, {'pos': [17, 3, 6], 'block': 'tribesofmca:cargo_barrel'}]

![Template Sheet](rev21_cargo_warehouse_sheet.png)
