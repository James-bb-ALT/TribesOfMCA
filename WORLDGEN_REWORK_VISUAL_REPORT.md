# WORLDGEN_REWORK_VISUAL_REPORT

Relatório visual comparativo (sem shaders, resolução nativa `1920x1080`) contrapondo as capturas e mapas técnicos da baseline histórica ([validation/worldgen_audit](file:///C:/Users/victo/Downloads/TribesOfMCA-0.7.0-alpha.1-Fontes-Completas-Forge1201/validation/worldgen_audit)) às evidências do rework ([validation/worldgen_rework](file:///C:/Users/victo/Downloads/TribesOfMCA-0.7.0-alpha.1-Fontes-Completas-Forge1201/validation/worldgen_rework)).

## 1. Pranchas Comparativas Antes/Depois (6 Painéis)

| Prancha | Foco & Defeitos | Arquivo |
|---|---|---|
| Board 01 | Recuperação worldgen Hauçá & muralhas (`DEF-001`, `DEF-005`) | [board_01_hausa_worldgen_and_citadel.png](file:///C:/Users/victo/Downloads/TribesOfMCA-0.7.0-alpha.1-Fontes-Completas-Forge1201/validation/worldgen_rework/visual_comparisons/board_01_hausa_worldgen_and_citadel.png) |
| Board 02 | 66 templates `catalog_*` & 337 NBTs (`DEF-008`, `DEF-009`, `DEF-011`) | [board_02_catalog_apiary_and_compat_rework.png](file:///C:/Users/victo/Downloads/TribesOfMCA-0.7.0-alpha.1-Fontes-Completas-Forge1201/validation/worldgen_rework/visual_comparisons/board_02_catalog_apiary_and_compat_rework.png) |
| Board 03 | Caminhos `floorYs`, pirâmide Maia & navegação (`DEF-002`, `DEF-003`) | [board_03_maya_plaza_and_pyramids.png](file:///C:/Users/victo/Downloads/TribesOfMCA-0.7.0-alpha.1-Fontes-Completas-Forge1201/validation/worldgen_rework/visual_comparisons/board_03_maya_plaza_and_pyramids.png) |
| Board 04 | Portões Haudenosaunee & elipses dinâmicas (`DEF-005`, `DEF-012`) | [board_04_haudenosaunee_palisade_and_gates.png](file:///C:/Users/victo/Downloads/TribesOfMCA-0.7.0-alpha.1-Fontes-Completas-Forge1201/validation/worldgen_rework/visual_comparisons/board_04_haudenosaunee_palisade_and_gates.png) |
| Board 05 | Costas Piratas, `5x5` superfície & saias de contenção (`DEF-004`, `DEF-014`) | [board_05_pirates_coastal_and_retaining_skirts.png](file:///C:/Users/victo/Downloads/TribesOfMCA-0.7.0-alpha.1-Fontes-Completas-Forge1201/validation/worldgen_rework/visual_comparisons/board_05_pirates_coastal_and_retaining_skirts.png) |
| Board 06 | Compatibilidade Modpack 36 mods & determinismo NS/EW (`DEF-015`, `DEF-016`) | [board_06_modpack_compat_and_navigation.png](file:///C:/Users/victo/Downloads/TribesOfMCA-0.7.0-alpha.1-Fontes-Completas-Forge1201/validation/worldgen_rework/visual_comparisons/board_06_modpack_compat_and_navigation.png) |

## 2. Achados Visuais Diretos nas Capturas Reais (1920x1080)

### 2.1 Flat-World Isolado (8 capturas verificadas)
- **Apiário (`pirates_catalog_apiary_iso.png`):** As colmeias estão apoiadas diretamente sobre fogueiras sob cobertura de tábuas/folhas sem nenhum bloco flutuante — confirmado também em geração natural dentro do modpack em [guarani_seed713_-110_-601_closeup_catalog_apiary.png](file:///C:/Users/victo/Downloads/TribesOfMCA-0.7.0-alpha.1-Fontes-Completas-Forge1201/validation/worldgen_rework/real_screenshots/modpack_full_worldgen_compat_seed713/guarani_seed713_-110_-601_closeup_catalog_apiary.png).
- **Templo Piramidal Maia (`maya_pyramid_temple_small_iso.png`):** Terraço superior preenchido com tijolos de calcário (`limestone_bricks`) e máscaras decorativas devidamente ancoradas à fachada frontal.
- **Waystone Haudenosaunee (`haud_catalog_waystone_iso.png`) e Gida Grande Hauçá (`hausa_gida_large_iso.png`):** Empenas contínuas sem lacunas de telhado, pisos selados e acesso frontal livre.

### 2.2 Assentamentos Naturais nos 6 Perfis
- **Hauçá em geração natural (Vanilla, Terralith, Tectonic e Modpack completo):** Em [hausa_seed713_-160_-340_aerial.png](file:///C:/Users/victo/Downloads/TribesOfMCA-0.7.0-alpha.1-Fontes-Completas-Forge1201/validation/worldgen_rework/real_screenshots/vanilla_seed713/hausa_seed713_-160_-340_aerial.png) e [hausa_seed713_0_557_aerial.png](file:///C:/Users/victo/Downloads/TribesOfMCA-0.7.0-alpha.1-Fontes-Completas-Forge1201/validation/worldgen_rework/real_screenshots/modpack_full_worldgen_compat_seed713/hausa_seed713_0_557_aerial.png), a cidadela murada gera integralmente dentro do anel de terracota, com praça central conectada (`hausa_seed713_0_557_street_ground.png`), barraquinhas de mercado e saias de fundação contínuas até o vale fluvial.
- **Haudenosaunee (`-28, -22` Tectonic e `-274, -121` Terralith):** O closeup [haudenosaunee_seed713_-28_-22_closeup_rev17_palisade_gate.png](file:///C:/Users/victo/Downloads/TribesOfMCA-0.7.0-alpha.1-Fontes-Completas-Forge1201/validation/worldgen_rework/real_screenshots/tectonic_seed713/haudenosaunee_seed713_-28_-22_closeup_rev17_palisade_gate.png) confirma tochas e estandartes presos ao batente da paliçada (`y=6, z=7`), eliminando os adereços flutuantes da baseline.
- **Observações visuais residuais documentadas com transparência:**
  - Em `modpack_full_worldgen_compat_seed713/guarani_seed713_-110_-601_closeup_catalog_waystone_monument.png`, uma árvore nativa tardia tangencia o canto traseiro do monumento (frente e degraus continuam acessíveis).
  - Em `modpack_full_worldgen_compat_seed713/hausa_seed713_0_557_closeup_catalog_cook_house.png`, o ângulo automático da câmera closeup ficou colado à parede externa de tijolos do prédio (a vista aérea e de rua do mesmo assentamento mostram o prédio íntegro).

## 3. Dashboard Interativo
Consulte o painel consolidado em [dashboard.html](file:///C:/Users/victo/Downloads/TribesOfMCA-0.7.0-alpha.1-Fontes-Completas-Forge1201/validation/worldgen_rework/dashboard.html).
