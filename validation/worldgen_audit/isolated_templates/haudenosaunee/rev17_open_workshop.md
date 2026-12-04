# Template Card: `tribesofmca:modular/haudenosaunee/rev17_open_workshop`

- **Culture:** `haudenosaunee`
- **Origin:** `hydrogen_rev17_active`
- **Category:** `WORKSHOP_OR_PRODUCTION`
- **File:** `src/main/resources/data/tribesofmca/structures/modular/haudenosaunee/rev17_open_workshop.nbt`
- **Dimensions (W×H×D):** `13×9×11`
- **Non-Air Blocks:** `216` (`20` unique)
- **Doors:** `0` (Inferred entrance side: `NONE_DETECTED`)
- **POIs detected:** `{"workstations_or_markers": 4, "storage": 2, "lighting": 2}`
- **Dependencies:** `none`
- **Active in Worldgen:** `True` (Used by: `CulturalBlueprintCatalog.java, HaudenosauneeSettlement.java`)
- **Validation Status:** `DEFECTS_IDENTIFIED`

## Perspectives Rendered
1_Fachada_Frontal, 2_Fachada_Traseira, 3_Lateral_Esquerda, 4_Lateral_Direita, 5_Vista_Superior, 6_Iso_Frontal, 7_Iso_Traseira, 8_Interior_Corte_Y4, 9_Corte_Vertical_X6, 10_Fundacao_Y0_2, 11_Acesso_Frontal_Zoom, 12_Equipamentos_POIs

## Automated Block & Geometry Checks
- Connected components: `3`
- Inferred floor Y: `2`
- Low headroom cells (<3): `16`
- Roof gaps: `0`

## Detected Issues
- **[P1_HIGH] DISCONNECTED_OR_FLOATING_COMPONENT**: 2 disconnected component(s): [{'size': 63, 'minY': 7, 'sample': [3, 7, 2], 'block': 'tribesofmca:bark_roof'}, {'size': 1, 'minY': 5, 'sample': [6, 5, 5], 'block': 'tribesofmca:hanging_maize'}]
- **[P2_MEDIUM] FLOATING_LANTERN_OR_DECOR**: Unsupported hanging blocks: [[6, 5, 5, 'tribesofmca:hanging_maize']]

![Template Sheet](rev17_open_workshop_sheet.png)
