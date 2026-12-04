# Template Card: `tribesofmca:modular/hausa/royal_palace`

- **Culture:** `hausa`
- **Origin:** `base_or_legacy_modular`
- **Category:** `CIVIC_OR_ADMIN`
- **File:** `src/main/resources/data/tribesofmca/structures/modular/hausa/royal_palace.nbt`
- **Dimensions (W×H×D):** `19×16×25`
- **Non-Air Blocks:** `2513` (`13` unique)
- **Doors:** `0` (Inferred entrance side: `NONE_DETECTED`)
- **POIs detected:** `{"lighting": 1, "jigsaw": 1}`
- **Dependencies:** `none`
- **Active in Worldgen:** `False` (Used by: `pool:modular/hausa/royal_palace_lot.json`)
- **Validation Status:** `DEFECTS_IDENTIFIED`

## Perspectives Rendered
1_Fachada_Frontal, 2_Fachada_Traseira, 3_Lateral_Esquerda, 4_Lateral_Direita, 5_Vista_Superior, 6_Iso_Frontal, 7_Iso_Traseira, 8_Interior_Corte_Y2, 9_Corte_Vertical_X9, 10_Fundacao_Y0_2, 11_Acesso_Frontal_Zoom, 12_Equipamentos_POIs

## Automated Block & Geometry Checks
- Connected components: `3`
- Inferred floor Y: `0`
- Low headroom cells (<3): `0`
- Roof gaps: `0`

## Detected Issues
- **[P2_MEDIUM] DISCONNECTED_OR_FLOATING_COMPONENT**: 2 disconnected component(s): [{'size': 1, 'minY': 7, 'sample': [5, 7, 13], 'block': 'minecraft:lantern'}, {'size': 1, 'minY': 7, 'sample': [13, 7, 13], 'block': 'minecraft:lantern'}]
- **[P2_MEDIUM] FLOATING_LANTERN_OR_DECOR**: Unsupported hanging blocks: [[5, 7, 13, 'minecraft:lantern'], [13, 7, 13, 'minecraft:lantern']]
- **[P1_HIGH] INACCESSIBLE_POI_OR_BED**: Unreachable bed/workstation/storage from exterior/door: [{'pos': [9, 3, 14], 'block': 'minecraft:water_cauldron'}]

![Template Sheet](royal_palace_sheet.png)
