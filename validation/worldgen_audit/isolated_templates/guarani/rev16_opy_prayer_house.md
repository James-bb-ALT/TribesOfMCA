# Template Card: `tribesofmca:modular/guarani/rev16_opy_prayer_house`

- **Culture:** `guarani`
- **Origin:** `hydrogen_rev16_active`
- **Category:** `RELIGIOUS_OR_MONUMENT`
- **File:** `src/main/resources/data/tribesofmca/structures/modular/guarani/rev16_opy_prayer_house.nbt`
- **Dimensions (W×H×D):** `13×18×16`
- **Non-Air Blocks:** `576` (`19` unique)
- **Doors:** `0` (Inferred entrance side: `NONE_DETECTED`)
- **POIs detected:** `{"lighting": 2, "jigsaw": 1}`
- **Dependencies:** `none`
- **Active in Worldgen:** `True` (Used by: `CulturalBlueprintCatalog.java, GuaraniSettlement.java`)
- **Validation Status:** `DEFECTS_IDENTIFIED`

## Perspectives Rendered
1_Fachada_Frontal, 2_Fachada_Traseira, 3_Lateral_Esquerda, 4_Lateral_Direita, 5_Vista_Superior, 6_Iso_Frontal, 7_Iso_Traseira, 8_Interior_Corte_Y4, 9_Corte_Vertical_X6, 10_Fundacao_Y0_2, 11_Acesso_Frontal_Zoom, 12_Equipamentos_POIs

## Automated Block & Geometry Checks
- Connected components: `3`
- Inferred floor Y: `2`
- Low headroom cells (<3): `0`
- Roof gaps: `0`

## Detected Issues
- **[P2_MEDIUM] DISCONNECTED_OR_FLOATING_COMPONENT**: 2 disconnected component(s): [{'size': 1, 'minY': 7, 'sample': [4, 7, 8], 'block': 'minecraft:lantern'}, {'size': 1, 'minY': 7, 'sample': [8, 7, 8], 'block': 'minecraft:lantern'}]
- **[P2_MEDIUM] FLOATING_LANTERN_OR_DECOR**: Unsupported hanging blocks: [[4, 7, 8, 'minecraft:lantern'], [8, 7, 8, 'minecraft:lantern']]

![Template Sheet](rev16_opy_prayer_house_sheet.png)
