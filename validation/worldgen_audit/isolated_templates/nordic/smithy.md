# Template Card: `tribesofmca:modular/nordic/smithy`

- **Culture:** `nordic`
- **Origin:** `base_or_legacy_modular`
- **Category:** `WORKSHOP_OR_PRODUCTION`
- **File:** `src/main/resources/data/tribesofmca/structures/modular/nordic/smithy.nbt`
- **Dimensions (W×H×D):** `19×18×29`
- **Non-Air Blocks:** `2785` (`21` unique)
- **Doors:** `0` (Inferred entrance side: `NONE_DETECTED`)
- **POIs detected:** `{"workstations_or_markers": 4, "lighting": 2, "jigsaw": 1}`
- **Dependencies:** `none`
- **Active in Worldgen:** `False` (Used by: `pool:modular/nordic/smithy_lot.json`)
- **Validation Status:** `DEFECTS_IDENTIFIED`

## Perspectives Rendered
1_Fachada_Frontal, 2_Fachada_Traseira, 3_Lateral_Esquerda, 4_Lateral_Direita, 5_Vista_Superior, 6_Iso_Frontal, 7_Iso_Traseira, 8_Interior_Corte_Y2, 9_Corte_Vertical_X9, 10_Fundacao_Y0_2, 11_Acesso_Frontal_Zoom, 12_Equipamentos_POIs

## Automated Block & Geometry Checks
- Connected components: `5`
- Inferred floor Y: `0`
- Low headroom cells (<3): `0`
- Roof gaps: `0`

## Detected Issues
- **[P2_MEDIUM] DISCONNECTED_OR_FLOATING_COMPONENT**: 4 disconnected component(s): [{'size': 1, 'minY': 17, 'sample': [8, 17, 9], 'block': 'minecraft:spruce_log'}, {'size': 1, 'minY': 17, 'sample': [8, 17, 25], 'block': 'minecraft:spruce_log'}, {'size': 1, 'minY': 17, 'sample': [10, 17, 9], 'block': 'minecraft:spruce_log'}, {'size': 1, 'minY': 17, 'sample': [10, 17, 25], 'block': 'minecraft:spruce_log'}]
- **[P1_HIGH] INACCESSIBLE_POI_OR_BED**: Unreachable bed/workstation/storage from exterior/door: [{'pos': [6, 3, 7], 'block': 'minecraft:anvil'}, {'pos': [5, 3, 13], 'block': 'minecraft:blast_furnace'}, {'pos': [5, 3, 15], 'block': 'minecraft:blast_furnace'}, {'pos': [5, 3, 17], 'block': 'minecraft:blast_furnace'}]

![Template Sheet](smithy_sheet.png)
