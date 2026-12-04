# Revisão Arquitetônica Hauçá (`rev18`)

## 1. Resumo Executivo

Reconstrução completa da arquitetura, ornamentação, interiores e urbanismo da civilização **Hauçá (Hausa)** no mod **Tribes of MCA** (Minecraft Forge 1.20.1), substituindo a antiga vila genérica de terracota/arenito por uma cidade murada autêntica de adobe ocre e avermelhado com relevos geométricos, arcos apontados, cúpula de barro, pináculos *zankwaye*, celeiros cônicos de palha e mercado abastecido.

## 2. Biblioteca de Blocos Arquitetônicos (`ArchitecturalBlocks.java`)

Foram adicionados **32 blocos estáticos** (modelos baked, blockstates, texturas 16px, receitas, loot tables, tags e traduções `en_us`/`pt_br` gerados por `tools/Gerar-Materiais-Hausa-1800.py`), sem block entities ou tickers:

- **Adobe:** `adobe_block`, `adobe_bricks`, `adobe_plaster`, `adobe_stairs`, `adobe_slab`, `adobe_wall`, `adobe_pillar`, `adobe_buttress`.
- **Ornamentação:** `hausa_geometric_relief`, `hausa_decorated_adobe`, `hausa_horizontal_frieze`, `hausa_vertical_frieze`, `hausa_decorated_column`, `hausa_door_frame`, `hausa_window_frame`, `hausa_pinnacle`, `hausa_pinnacle_corner`.
- **Arcos e coberturas:** `adobe_arch`, `adobe_arch_corner`, `adobe_arch_pointed`, `adobe_vault`, `adobe_dome`, `adobe_dome_cap`, `adobe_parapet`, `adobe_roof_edge`.
- **Estruturas auxiliares:** `palm_wood_beam`, `woven_palm_roof`, `conical_thatch_roof` (reaproveitando `tribesofmca:block/thatch`), `market_awning`, `clay_storage_jar`, `hanging_fabric`, `decorative_mat`.

## 3. Estruturas Reconstruídas (`tools/Gerar-Hausa-1800.py`)

Os templates originais (`villages-1100.json`) foram preservados para compatibilidade com mundos salvos; os 9 novos templates `rev18_` são usados pela geração ativa, preservando todos os 7 moradores, camas e POIs (`loom` ×2, `smoker` ×1, `composter` ×4):

- **Gidas (`rev18_gida_small`, `medium`, `large`):** entrada *zaure* recuada/projetada, pátios internos plantados, galerias arcadas, múltiplos volumes e terraços, vasos de barro, esteiras e tecidos suspensos.
- **Mesquita e minarete (`rev18_mosque`):** pórtico frontal com arcos apontados e colunas ornamentadas, salão de oração com esteiras e nicho interno, cúpula arredondada de adobe (`adobe_dome`/`adobe_dome_cap`) e minarete integrado com contraforte e escada interna.
- **Palácio real (`rev18_royal_palace`):** portal monumental central com escadaria, duas torres laterais com contrafortes, pátio interno sombreado com espelho d'água, salão administrativo (`lectern`, `chest`) e câmara de liderança.
- **Mercado (`rev18_suq_market`):** edifício de adobe com arcada traseira abrigando `loom` ×2 e `smoker` ×1, e 4 bancas com toldos listrados (`market_awning`), cestos, vasos e mercadorias.
- **Celeiros e área agrícola (`rev18_granary_court`):** 3 silos de adobe em alturas variadas com coberturas cônicas de palha (`conical_thatch_roof`), plantação irrigada e 4 `composter`s.
- **Portão monumental (`rev18_city_gate`) e praça (`rev18_adobe_plaza`):** arco apontado profundo entre duas torres com contrafortes e *zankwaye*, e praça proporcional em terra batida com fonte central.

## 4. Urbanismo, Muralha e Adaptação ao Terreno

Implementados em `HausaSettlement.java`, `HausaModulePiece.java`, `HausaWallPiece.java` e `HausaPathPiece.java`:

- **Bairros:** núcleo cívico/religioso/comercial central (praça, palácio, mesquita, mercado), bairros residenciais (`gida_large/medium/small`), celeiros periféricos (`granary_court`) e portão monumental.
- **Muralha adaptativa:** anel contínuo de `adobe_bricks`/`adobe_block` com parapeito, contrafortes espaçados e pináculos *zankwaye* acompanhando o relevo sem frestas na base.
- **Ruas naturais:** caminhos em `packed_mud` e `coarse_dirt` preservando o solo e a vegetação da savana ao redor (eliminando o antigo piso de 38×38 de arenito).

## 5. Validação Executada

- `python Verificar-Recursos.py` e `python tools/Verificar-Vila-Hausa-1100.py`: aprovados.
- `./gradlew.bat check jar --no-daemon`: aprovado (`BUILD SUCCESSFUL`, todas as suítes Java 17 + `build/libs/TribesOfMCA-Forge-1.20.1-16.0.0-dev.1.jar`).
- **Mundo plano (`dist/qa-1800/flat/`):** 60 capturas reais no Minecraft Forge 1.20.1, `dist/qa-1800/prancha_estruturas_rev18.png` e `dist/qa-1800/comparacao_antes_depois.png`.
- **Cidades naturais:** seed `713` (`(2176, 59, 2352)`, 11 peças) e seed `2024` (`(512, 59, -336)`, 11 peças) capturadas em `dist/qa-1800/city_seed_713/` e `dist/qa-1800/city_seed_2024/`.
