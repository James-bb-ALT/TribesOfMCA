# Template Card: `tribesofmca:modular/pirates/cargo_warehouse`

- **Culture:** `pirates`
- **Origin:** `base_or_legacy_modular`
- **Category:** `COMMERCIAL_OR_STORAGE`
- **File:** `src/main/resources/data/tribesofmca/structures/modular/pirates/cargo_warehouse.nbt`
- **Dimensions (W×H×D):** `19×15×29`
- **Non-Air Blocks:** `2709` (`12` unique)
- **Doors:** `0` (Inferred entrance side: `NONE_DETECTED`)
- **POIs detected:** `{"lighting": 1, "storage": 2, "jigsaw": 1}`
- **Dependencies:** `none`
- **Active in Worldgen:** `False` (Used by: `pool:modular/pirates/cargo_warehouse_lot.json`)
- **Validation Status:** `DEFECTS_IDENTIFIED`

## Perspectives Rendered
1_Fachada_Frontal, 2_Fachada_Traseira, 3_Lateral_Esquerda, 4_Lateral_Direita, 5_Vista_Superior, 6_Iso_Frontal, 7_Iso_Traseira, 8_Interior_Corte_Y2, 9_Corte_Vertical_X9, 10_Fundacao_Y0_2, 11_Acesso_Frontal_Zoom, 12_Equipamentos_POIs

## Automated Block & Geometry Checks
- Connected components: `1`
- Inferred floor Y: `0`
- Low headroom cells (<3): `0`
- Roof gaps: `0`

## Detected Issues
- **[P1_HIGH] INACCESSIBLE_POI_OR_BED**: Unreachable bed/workstation/storage from exterior/door: [{'pos': [5, 3, 10], 'block': 'minecraft:barrel'}, {'pos': [5, 3, 14], 'block': 'minecraft:barrel'}, {'pos': [5, 3, 18], 'block': 'minecraft:barrel'}, {'pos': [13, 3, 10], 'block': 'minecraft:chest'}, {'pos': [13, 3, 14], 'block': 'minecraft:chest'}]

![Template Sheet](cargo_warehouse_sheet.png)
