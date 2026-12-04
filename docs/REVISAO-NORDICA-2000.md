# Revisão Arquitetônica Completa — Civilização Nórdica (`rev20`)

## 1. Diagnóstico da Implementação Anterior
A implementação anterior (`modular/nordic/*.nbt`) utilizava blocos vanilla genéricos (`spruce_planks`, `cobblestone`, `hay_block`) com tetos planos internos, cobertura pouco diferenciada entre salões e celeiros, ausência de entalhes nórdicos ou escudos, e uma praça quadrada de cascalho cercada por paliçada linear rígida.

## 2. Biblioteca Arquitetônica Nórdica (`ArchitecturalBlocks.java` — 42 novos blocos estáticos)
Foram adicionados 42 blocos estáticos com modelos JSON pré-assados (sem `BlockEntity` nem tickers), texturas 16px determinísticas (`tools/Gerar-Materiais-Nordic-2000.py`), loot tables, receitas, tags `mineable/axe`, `mineable/pickaxe` e `walls`, além de traduções `pt_br` e `en_us`:

- **Coberturas de telhas de madeira e turfa (14 blocos):** `wooden_shingle_block`, `wooden_shingle_stairs`, `wooden_shingle_slab`, `wooden_shingle_corner`, `wooden_shingle_ridge`, `wooden_shingle_eave`, `curved_wooden_roof`, `wooden_roof_end`, `turf_roof_block`, `turf_roof_stairs`, `turf_roof_slab`, `turf_roof_corner`, `turf_roof_edge`, `turf_roof_ridge`.
- **Estrutura e alvenaria de pedra (9 blocos):** `norse_wooden_beam`, `norse_carved_beam`, `norse_diagonal_brace`, `norse_wooden_column`, `norse_roof_support`, `norse_vertical_planks`, `norse_wooden_railing`, `stone_foundation`, `rough_stone_wall`.
- **Ornamentação e entalhes (8 blocos):** `norse_dragon_roof_finial`, `norse_carved_roof_end`, `norse_crossed_beam`, `norse_carved_pillar`, `norse_knotwork_panel`, `norse_carved_door_frame`, `norse_round_shield`, `norse_decorative_frieze`.
- **Mobiliário e oficinas (11 blocos):** `norse_long_table`, `norse_wooden_bench`, `norse_sleeping_platform`, `norse_food_rack`, `norse_weapon_rack`, `norse_storage_barrel`, `norse_hay_rack`, `norse_animal_trough`, `norse_forge_hearth`, `norse_forge_bellows`, `norse_stone_hearth`.

## 3. Estruturas Reconstruídas (`modular/nordic/rev20_*.nbt`)
Geradas por `tools/Gerar-Nordic-2000.py` preservando todos os residentes iniciais (4 `farmer`, 3 `armorer`), camas e POIs (3 `blast_furnace` na ferraria e 4 `composter` no celeiro):

- **Núcleo principal (9):** `rev20_timber_longhouse_small`, `rev20_timber_longhouse_medium`, `rev20_timber_longhouse_large`, `rev20_chieftain_hall`, `rev20_smithy`, `rev20_barn_stable`, `rev20_watchtower`, `rev20_timber_gate`, `rev20_moot_square`.
- **Complementares regionais (5):** `rev20_turf_house`, `rev20_carpentry_workshop`, `rev20_fishing_hut`, `rev20_norse_shipyard`, `rev20_norse_harbor`.

## 4. Planejamento Urbano e Adaptação ao Terreno
- `NordicSettlement.java`: organiza o assentamento em torno da `moot_square` central, com o `chieftain_hall` ao norte, oficinas (`smithy`, `barn_stable`) e longhouses nas laterais, `timber_gate` ao sul e `watchtower` flanqueando a paliçada. Seleciona variações regionais via `RegionalCultures.climate(...)` (`COLD` -> `turf_house`, `COAST` -> `fishing_hut` e `norse_harbor`, demais climas -> `carpentry_workshop` e `norse_shipyard`).
- `NordicModulePiece.java`: remove copas/árvores sobre os lotes e estende colunas de `stone_foundation` em encostas (`i < 16`) evitando construções flutuantes.
- `NordicPalisadePiece.java`: paliçada oval adaptativa com base em `stone_foundation`, troncos `palisade_log`, pontas `palisade_spike`, mãos-francesas `norse_diagonal_brace` e escudos `norse_round_shield`.
- `NordicPathPiece.java`: eixo principal em pedregulho/cascalho conectando `timber_gate`, `moot_square` e `chieftain_hall`, com ramais secundários em terra batida.
- `NorseShipIntegration.java`: adaptador opcional via `ModList.get().isLoaded("smallships")` sem dependência rígida.

## 5. Validação Executada
- `python Verificar-Recursos.py`: **PASS** (140 blocos arquitetônicos + 12 objetos/equipamentos = 152 modelos/receitas, JSONs e traduções válidos).
- `python tools/Verificar-Vila-Nordica-1300.py`: **PASS** (10 templates legados e 115 históricos preservados).
- `.\gradlew.bat check jar --no-daemon`: **BUILD SUCCESSFUL** (todos os testes de regressão passaram; JAR gerado em `build/libs/TribesOfMCA-Forge-1.20.1-16.0.0-dev.1.jar`).
- Validação visual real no Minecraft Forge 1.20.1:
  - Mundo plano (`tools/qa2000/visual_flat.py`): 89 capturas em `dist/qa-2000/flat/`, comparativo `dist/qa-2000/comparacao_antes_depois.png` e prancha `dist/qa-2000/prancha_estruturas_rev20.png`.
  - Mundos reais (`tools/qa2000/visual_city.py`): seed `713` em `(-1232, 54, -800)` com 13 peças e seed `2024` em `(-2256, 59, 1232)` com 13 peças.
