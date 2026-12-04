# Template Card: `tribesofmca:modular/haudenosaunee/house_small`

- **Culture:** `haudenosaunee`
- **Origin:** `base_or_legacy_modular`
- **Category:** `RESIDENTIAL`
- **File:** `src/main/resources/data/tribesofmca/structures/modular/haudenosaunee/house_small.nbt`
- **Dimensions (W×H×D):** `9×12×12`
- **Non-Air Blocks:** `434` (`9` unique)
- **Doors:** `2` (Inferred entrance side: `NORTH(z=0)`)
- **POIs detected:** `{"beds_or_platforms": 1, "doors_gates": 1, "lighting": 1, "jigsaw": 1, "storage": 1}`
- **Dependencies:** `none`
- **Active in Worldgen:** `False` (Used by: `pool:modular/haudenosaunee/house_small_lot.json`)
- **Validation Status:** `DEFECTS_IDENTIFIED`

## Perspectives Rendered
1_Fachada_Frontal, 2_Fachada_Traseira, 3_Lateral_Esquerda, 4_Lateral_Direita, 5_Vista_Superior, 6_Iso_Frontal, 7_Iso_Traseira, 8_Interior_Corte_Y2, 9_Corte_Vertical_X4, 10_Fundacao_Y0_2, 11_Entrada_Principal, 12_Equipamentos_POIs

## Automated Block & Geometry Checks
- Connected components: `2`
- Inferred floor Y: `0`
- Low headroom cells (<3): `0`
- Roof gaps: `0`

## Detected Issues
- **[P2_MEDIUM] DISCONNECTED_OR_FLOATING_COMPONENT**: 1 disconnected component(s): [{'size': 1, 'minY': 6, 'sample': [4, 6, 5], 'block': 'minecraft:lantern'}]
- **[P2_MEDIUM] FLOATING_LANTERN_OR_DECOR**: Unsupported hanging blocks: [[4, 6, 5, 'minecraft:lantern']]

![Template Sheet](house_small_sheet.png)
