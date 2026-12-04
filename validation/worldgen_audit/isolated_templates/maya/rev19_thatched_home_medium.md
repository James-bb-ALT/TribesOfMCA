# Template Card: `tribesofmca:modular/maya/rev19_thatched_home_medium`

- **Culture:** `maya`
- **Origin:** `hydrogen_rev19_active`
- **Category:** `RESIDENTIAL`
- **File:** `src/main/resources/data/tribesofmca/structures/modular/maya/rev19_thatched_home_medium.nbt`
- **Dimensions (W×H×D):** `13×12×9`
- **Non-Air Blocks:** `300` (`13` unique)
- **Doors:** `2` (Inferred entrance side: `NORTH(z=0)`)
- **POIs detected:** `{"storage": 2, "beds_or_platforms": 1, "doors_gates": 1, "lighting": 1}`
- **Dependencies:** `none`
- **Active in Worldgen:** `True` (Used by: `CulturalBlueprintCatalog.java, MayaSettlement.java`)
- **Validation Status:** `DEFECTS_IDENTIFIED`

## Perspectives Rendered
1_Fachada_Frontal, 2_Fachada_Traseira, 3_Lateral_Esquerda, 4_Lateral_Direita, 5_Vista_Superior, 6_Iso_Frontal, 7_Iso_Traseira, 8_Interior_Corte_Y4, 9_Corte_Vertical_X6, 10_Fundacao_Y0_2, 11_Entrada_Principal, 12_Equipamentos_POIs

## Automated Block & Geometry Checks
- Connected components: `2`
- Inferred floor Y: `2`
- Low headroom cells (<3): `0`
- Roof gaps: `0`

## Detected Issues
- **[P2_MEDIUM] DISCONNECTED_OR_FLOATING_COMPONENT**: 1 disconnected component(s): [{'size': 1, 'minY': 5, 'sample': [6, 5, 4], 'block': 'minecraft:lantern'}]
- **[P2_MEDIUM] FLOATING_LANTERN_OR_DECOR**: Unsupported hanging blocks: [[6, 5, 4, 'minecraft:lantern']]

![Template Sheet](rev19_thatched_home_medium_sheet.png)
