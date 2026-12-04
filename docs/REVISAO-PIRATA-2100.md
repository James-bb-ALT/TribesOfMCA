# Revisão Arquitetônica e Urbanística Completa — Civilização Pirata (`rev21`)

## 1. Diagnóstico da Implementação Anterior
A implementação anterior (`modular/pirates/*.nbt`) gerava uma grande plataforma quadrada artificial de `spruce_planks` sobre o oceano (praça 38×38 e 8 lotes 19×29), ocupada por casas medievais genéricas de madeira escura e um barco retangular simplificado.

## 2. Eliminação da Plataforma Marítima e Novo Planejamento Costeiro
- `PirateCoastlineAnalyzer.java`: analisa o relevo costeiro via `Heightmap.Types.OCEAN_FLOOR_WG` classificando células em `BUILDABLE_LAND`, `STEEP_TERRAIN`, `SHORELINE`, `SHALLOW_WATER`, `DEEP_WATER` e `NAVIGABLE_WATER`, determinando a direção do mar (`seaward`) e garantindo que a maior parte da cidade permaneça em terra firme.
- `PirateSettlement.java`: organiza a cidade portuária em três zonas:
  - **Zona terrestre:** `harbor_square`, `captains_tavern`, `captains_residence`, `house_small`, `house_medium`, `house_large`, `coastal_fort` e `signal_tower`.
  - **Zona de transição costeira:** `cargo_warehouse`, `sailmakers_loft` e `covered_shipyard`.
  - **Zona marítima:** `PirateDockPiece` (cais marginal + 3 píeres com pilares submersos e cabeços de amarração) e frota atracada (`ocean_sloop`, `ocean_brigantine`, `ocean_galleon`) validada por `PirateMooringManager`.
- `PiratePathPiece.java` e `PirateVegetationPiece.java`: conectam ruas de pedra/tijolos/terra batida e adicionam palmeiras tropicais em terra firme fora dos lotes.
- `NavalIntegrationAdapter.java`: detecta opcionalmente `smallships`, `alekiships`, `shippyships`, `eureka` e `valkyrienskies` via `ModList.get().isLoaded(...)` sem dependência rígida, utilizando as embarcações 3D estáticas como fallback completo.

## 3. Biblioteca Arquitetônica Pirata (`ArchitecturalBlocks.java` — 42 novos blocos estáticos)
Gerada por `tools/Gerar-Materiais-Pirata-2100.py` com texturas 16px, modelos JSON pré-assados (sem `BlockEntity`), loot tables, receitas, tags e traduções `pt_br`/`en_us`:
- **Telhas cerâmicas (7):** `clay_roof_tile`, `clay_roof_tile_stairs`, `clay_roof_tile_slab`, `clay_roof_ridge`, `clay_roof_corner`, `clay_roof_eave`, `weathered_clay_roof_tile`.
- **Arquitetura colonial (14):** `white_plaster_wall`, `weathered_plaster_wall`, `colonial_brick_wall`, `colonial_stone_base`, `colonial_wooden_column`, `colonial_arch`, `colonial_arcade`, `colonial_balcony`, `colonial_railing`, `wooden_shutters`, `colonial_window_frame`, `colonial_door_frame`, `colonial_cornice`, `colonial_wall_lantern`.
- **Infraestrutura portuária (10):** `dock_planks`, `dock_support_pillar`, `dock_cross_brace`, `dock_mooring_post`, `rope_coil`, `cargo_net`, `wooden_crate`, `cargo_barrel`, `harbor_crane`, `anchor_decoration`.
- **Taverna e náutica (6):** `tavern_table`, `tavern_bench`, `tavern_counter`, `bottle_shelf`, `fabric_awning`, `navigation_table`.
- **Fortificações costeiras (5):** `coastal_fort_stone`, `fort_bastion_corner`, `fort_parapet`, `fort_embrasure`, `fort_cannon_mount`.

## 4. Estruturas e Embarcações (`modular/pirates/rev21_*.nbt`)
Geradas por `tools/Gerar-Pirata-2100.py` preservando todos os 7 residentes (`fisherman` ×3, `shepherd` ×2, `butcher` ×2) e POIs (`barrel` ×3 no armazém, `loom` ×2 na oficina de velas e `smoker` ×2 na taverna):
- **Edifícios (11):** `rev21_house_small`, `rev21_house_medium`, `rev21_house_large`, `rev21_captains_tavern`, `rev21_cargo_warehouse`, `rev21_sailmakers_loft`, `rev21_covered_shipyard`, `rev21_coastal_fort`, `rev21_captains_residence`, `rev21_signal_tower`, `rev21_harbor_square`.
- **Embarcações 3D (3):** `rev21_ocean_sloop`, `rev21_ocean_brigantine`, `rev21_ocean_galleon`.

## 5. Validação
- `python Verificar-Recursos.py`: **PASS** (182 blocos arquitetônicos + 12 objetos/equipamentos = 194 modelos/receitas).
- `python tools/Verificar-Vila-Pirata-1400.py`: **PASS** (10 templates legados e 125 históricos preservados).
- `.\gradlew.bat check jar --no-daemon`: **BUILD SUCCESSFUL** (JAR `build/libs/TribesOfMCA-Forge-1.20.1-16.0.0-dev.1.jar`).
- Validação visual real no Minecraft Forge 1.20.1:
  - Mundo plano (`dist/qa-2100/flat/`), `dist/qa-2100/comparacao_antes_depois.png` e `dist/qa-2100/prancha_estruturas_rev21.png`.
  - Cidades portuárias reais: seed `713` em `(-784, 66, 1312)` com 17 peças e seed `2024` em `(256, 59, 1184)` com 15 peças.
