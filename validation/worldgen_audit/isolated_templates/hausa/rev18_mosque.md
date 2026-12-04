# Template Card: `tribesofmca:modular/hausa/rev18_mosque`

- **Culture:** `hausa`
- **Origin:** `hydrogen_rev18_active`
- **Category:** `RELIGIOUS_OR_MONUMENT`
- **File:** `src/main/resources/data/tribesofmca/structures/modular/hausa/rev18_mosque.nbt`
- **Dimensions (W×H×D):** `17×23×15`
- **Non-Air Blocks:** `950` (`19` unique)
- **Doors:** `0` (Inferred entrance side: `NONE_DETECTED`)
- **POIs detected:** `{"lighting": 1}`
- **Dependencies:** `none`
- **Active in Worldgen:** `True` (Used by: `HausaSettlement.java`)
- **Validation Status:** `DEFECTS_IDENTIFIED`

## Perspectives Rendered
1_Fachada_Frontal, 2_Fachada_Traseira, 3_Lateral_Esquerda, 4_Lateral_Direita, 5_Vista_Superior, 6_Iso_Frontal, 7_Iso_Traseira, 8_Interior_Corte_Y4, 9_Corte_Vertical_X8, 10_Fundacao_Y0_2, 11_Acesso_Frontal_Zoom, 12_Equipamentos_POIs

## Automated Block & Geometry Checks
- Connected components: `3`
- Inferred floor Y: `2`
- Low headroom cells (<3): `1`
- Roof gaps: `0`

## Detected Issues
- **[P2_MEDIUM] DISCONNECTED_OR_FLOATING_COMPONENT**: 2 disconnected component(s): [{'size': 1, 'minY': 7, 'sample': [6, 7, 8], 'block': 'minecraft:lantern'}, {'size': 1, 'minY': 7, 'sample': [10, 7, 8], 'block': 'minecraft:lantern'}]
- **[P2_MEDIUM] FLOATING_LANTERN_OR_DECOR**: Unsupported hanging blocks: [[6, 7, 8, 'minecraft:lantern'], [10, 7, 8, 'minecraft:lantern']]

![Template Sheet](rev18_mosque_sheet.png)
