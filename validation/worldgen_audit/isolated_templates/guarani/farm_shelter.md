# Template Card: `tribesofmca:modular/guarani/farm_shelter`

- **Culture:** `guarani`
- **Origin:** `base_or_legacy_modular`
- **Category:** `AGRICULTURAL`
- **File:** `src/main/resources/data/tribesofmca/structures/modular/guarani/farm_shelter.nbt`
- **Dimensions (W×H×D):** `13×12×19`
- **Non-Air Blocks:** `722` (`15` unique)
- **Doors:** `0` (Inferred entrance side: `NONE_DETECTED`)
- **POIs detected:** `{"crops_or_saplings": 4, "workstations_or_markers": 1, "doors_gates": 1, "lighting": 1, "jigsaw": 1}`
- **Dependencies:** `none`
- **Active in Worldgen:** `False` (Used by: `pool:modular/guarani/farm_shelter_lot.json`)
- **Validation Status:** `DEFECTS_IDENTIFIED`

## Perspectives Rendered
1_Fachada_Frontal, 2_Fachada_Traseira, 3_Lateral_Esquerda, 4_Lateral_Direita, 5_Vista_Superior, 6_Iso_Frontal, 7_Iso_Traseira, 8_Interior_Corte_Y2, 9_Corte_Vertical_X6, 10_Fundacao_Y0_2, 11_Acesso_Frontal_Zoom, 12_Equipamentos_POIs

## Automated Block & Geometry Checks
- Connected components: `7`
- Inferred floor Y: `0`
- Low headroom cells (<3): `0`
- Roof gaps: `0`

## Detected Issues
- **[P1_HIGH] DISCONNECTED_OR_FLOATING_COMPONENT**: 6 disconnected component(s): [{'size': 14, 'minY': 8, 'sample': [2, 8, 11], 'block': 'minecraft:bamboo_slab'}, {'size': 14, 'minY': 8, 'sample': [9, 8, 11], 'block': 'minecraft:bamboo_slab'}, {'size': 14, 'minY': 9, 'sample': [4, 9, 11], 'block': 'minecraft:bamboo_slab'}, {'size': 14, 'minY': 9, 'sample': [7, 9, 11], 'block': 'minecraft:bamboo_slab'}]
- **[P2_MEDIUM] FLOATING_LANTERN_OR_DECOR**: Unsupported hanging blocks: [[6, 6, 14, 'minecraft:lantern']]

![Template Sheet](farm_shelter_sheet.png)
