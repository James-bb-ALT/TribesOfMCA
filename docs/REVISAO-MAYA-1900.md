# Revisão Arquitetônica Maia (`rev19`)

## 1. Resumo Executivo

Reconstrução completa da arquitetura, ornamentação, interiores e planejamento urbano da civilização **Maia** no mod **Tribes of MCA** (Minecraft Forge 1.20.1), substituindo a antiga vila quadriculada de terracota/arenito por um centro cerimonial de calcário e estuque com pirâmides escalonadas contínuas, abóbadas maias por aproximação de fiadas, quadra de jogo de bola com aros abertos, observatório estilo *El Caracol*, praça com estelas esculpidas e casas apsidais com telhados altos de palha.

## 2. Biblioteca de Blocos Arquitetônicos (`ArchitecturalBlocks.java`)

Foram adicionados **35 blocos estáticos** (modelos baked, blockstates, texturas 16px, receitas, loot tables, tags e traduções `en_us`/`pt_br` gerados por `tools/Gerar-Materiais-Maya-1900.py`), reutilizando ainda `thatch_ridge`, `thatch_block`, `thatch_slab`, `woven_basket`, `hanging_maize`, `clay_storage_jar` e `decorative_mat`:

- **Calcário e estuque:** `limestone_block`, `limestone_bricks`, `limestone_stairs`, `limestone_slab`, `limestone_wall`, `weathered_limestone`, `carved_limestone`, `white_stucco`, `red_stucco`, `ochre_stucco`, `painted_stucco`.
- **Ornamentação maia:** `maya_geometric_frieze`, `maya_carved_panel`, `maya_decorated_cornice`, `maya_relief_block`, `maya_carved_column`, `maya_stela`, `maya_altar`, `maya_roof_comb`, `maya_decorative_mask`, `maya_stair_balustrade`.
- **Estruturais e residenciais:** `limestone_column`, `limestone_capital`, `limestone_architrave`, `corbel_vault`, `corbel_vault_corner`, `stepped_platform_edge`, `sloped_stone_wall`, `ballcourt_stone_ring`, `rounded_stone_wall`, `rounded_stone_roof`, `rounded_thatch_end`, `palm_thatch_roof`, `woven_wooden_wall`, `wooden_roof_beam`.

## 3. Estruturas Reconstruídas (`tools/Gerar-Maya-1900.py`)

Os templates originais (`villages-1200.json`) foram preservados para compatibilidade com mundos salvos; os 11 novos templates `rev19_` são usados pela geração ativa, preservando todos os 7 moradores, camas e POIs (`composter` ×4, `stonecutter` ×2, `loom` ×1):

- **Templo-pirâmide (`rev19_pyramid_temple`, `_medium`, `_small`):** 3 variantes escalonadas (4 a 6 terraços contínuos de calcário sem padrão quadriculado), faixas de `red_stucco`, frisos e cornijas, escadaria larga com balaustradas *alfardas*, santuário superior com máscaras estilizadas e crista perfurada estilo Tikal (`maya_roof_comb`).
- **Palácio e pátio (`rev19_courtyard_palace`):** plataforma elevada, colunata esculpida, galeria com `corbel_vault`, pátio interno plantado sem árvores grandes, sala administrativa (`lectern`, `chest`) e câmaras residenciais.
- **Quadra de jogo de bola (`rev19_ball_court`):** paredes laterais inclinadas (`sloped_stone_wall`), frisos geométricos e aros de pedra com abertura real (`ballcourt_stone_ring`).
- **Observatório (`rev19_round_observatory`):** duas plataformas escalonadas, torre octogonal/cilíndrica de calcário (`rounded_stone_wall`) com faixa vermelha e cúpula integrada de pedra (`rounded_stone_roof`).
- **Habitações Yucatecas (`rev19_thatched_home_small/medium/large`):** paredes baixas em `woven_wooden_wall`/`white_stucco`, oitões fechados e cobertura alta de palha (`palm_thatch_roof` + `rounded_thatch_end`), substituindo integralmente os fardos de feno.
- **Altar e praça (`rev19_ceremonial_square`) e Milpa/oficina (`rev19_terrace_workyard`):** plataforma com `maya_altar` e 4 estelas esculpidas (`maya_stela`); abrigo tropical com bancadas e cultivos em milpa.

## 4. Urbanismo, Calçadas *Sacbeob* e Controle de Bambu

Implementados em `MayaSettlement.java`, `MayaModulePiece.java` e `MayaPathPiece.java`:

- **Hierarquia urbana e escala por seed:** variação determinística do templo (`small`/`medium`/`large`) conforme a seed; centro cerimonial elevado conectado a complexos secundários por calçadas *sacbeob* de calcário (`limestone_block`/`weathered_limestone`) e setor residencial conectado por trilhas de terra batida.
- **Controle de vegetação:** remoção de bambus, troncos e folhas com margem de 3 blocos ao redor de todas as edificações e ao longo das calçadas, mantendo a selva ao redor.

## 5. Validação Executada

- `python Verificar-Recursos.py` e `python tools/Verificar-Vila-Maia-1200.py`: aprovados.
- `./gradlew.bat check jar --no-daemon`: aprovado (`BUILD SUCCESSFUL`, todas as suítes Java 17 + `build/libs/TribesOfMCA-Forge-1.20.1-16.0.0-dev.1.jar`).
- **Mundo plano (`dist/qa-1900/flat/`):** 60 capturas reais no Minecraft Forge 1.20.1, `dist/qa-1900/prancha_estruturas_rev19.png` e `dist/qa-1900/comparacao_antes_depois.png`.
- **Assentamentos naturais:** seed `713` (`(32448, 113, 33888)`, 10 peças) em `dist/qa-1900/maya_seed_713/` e seed `2024` em `dist/qa-1900/maya_seed_2024/`.
