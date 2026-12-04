# Revisão Arquitetônica Haudenosaunee (`rev17`)

## 1. Resumo Executivo

Reconstrução completa da arquitetura e geração urbana da civilização **Haudenosaunee** no mod **Tribes of MCA** (Minecraft Forge 1.20.1), substituindo construções genéricas de tábuas e telhados triangulares escalonados por uma identidade visual baseada em:
1. Coberturas arqueadas de casca de árvore com perfil parabólico contínuo.
2. Armação leve de vigas e arcos flexionados de madeira com amarrações de fibras vegetais aparentes.
3. Revestimentos segmentados de casca acinzentada-amarronzada contrastando com madeira natural marrom.
4. Organização urbana compacta protegida por paliçada oval adaptada ao terreno, caminhos estreitos de 2–3 blocos e roça das Três Irmãs externa.

## 2. Biblioteca de Blocos Arquitetônicos (`ArchitecturalBlocks.java`)

Foram adicionados **18 blocos estáticos** (modelos baked, blockstates, receitas, loot tables, tags `mineable/axe` e `fence_gates`, e traduções `en_us`/`pt_br` gerados por `tools/Gerar-Materiais-Haudenosaunee-1700.py`), sem block entities ou tickers:

- **Cobertura e paredes de casca:** `bark_panel`, `bark_wall`, `bark_roof`, `bark_roof_slope_22`, `bark_roof_slope_45`, `bark_roof_slope_67`, `bark_roof_cap`, `bark_roof_end`, `woven_bark_panel`.
- **Estrutura de madeira:** `bent_wooden_beam`, `bound_wooden_beam`, `wooden_lattice`.
- **Paliçada e registro cultural:** `palisade_log`, `palisade_spike`, `palisade_brace`, `palisade_corner`, `palisade_gate` (funcional via `FenceGateBlock`), `wampum_rack`.

## 3. Estruturas Reconstruídas (`tools/Gerar-Haudenosaunee-1700.py`)

Os templates originais (`villages-1000.json`) foram preservados para compatibilidade com mundos salvos; os 9 novos templates `rev17_` são usados pela geração ativa:

| Estrutura | Template | Características principais |
|---|---|---|
| Longhouse grande | `rev17_bark_longhouse_large` | 31×11×10 internos, 3 fogueiras centrais com anel de pedra e saídas de fumaça em `wooden_lattice`, 6 baías familiares laterais, 4 moradores/camas preservados, arcos internos expostos sem forro plano. |
| Longhouse média | `rev17_bark_longhouse_medium` | 23×9×9 internos, 2 fogueiras centrais, 4 baías familiares, 2 moradores/camas (`fletcher`, `shepherd`), plataformas elevadas e alimentos pendurados. |
| Longhouse pequena | `rev17_bark_longhouse_small` | 13×7×7 internos, 1 fogueira central, 2 baías laterais, 1 morador/cama (`farmer`), cestos trançados e milho pendurado. |
| Casa do conselho | `rev17_arched_council_house` | Pórtico frontal aberto com pilares amarrados, fogueira central, bancos em U, estrado de liderança, suporte de contas wampum (`wampum_rack`) e `lectern` preservado como POI sem estética medieval. |
| Celeiro elevado | `rev17_stilt_granary` | 6 pilares independentes com vão livre inferior (`y=3..4`), escada externa, paredes em `woven_bark_panel`, baús, cestos e milho pendurado. |
| Oficina de artesanato | `rev17_open_workshop` | Pavilhão aberto com 6 pilares, cobertura arqueada, `fletching_table` (2), `loom` (1), `crafting_table`, `grindstone`, secadores em `wooden_lattice` e pequena fogueira. |
| Praça cerimonial | `rev17_ceremonial_plaza` | Fogueira central com anel de pedra, bancos circulares, 4 postes com lanternas e estandartes roxos pontuais, vegetação baixa perimetral. |
| Portão fortificado | `rev17_palisade_gate` | Duas torres laterais compactas com acesso por escada, parapeitos em treliça, cobertura arqueada e passagem central com `palisade_gate`. |
| Área agrícola | `rev17_three_sisters_field` | Agrupamentos orgânicos inspirados nas Três Irmãs (trigo/milho, beterraba e abóbora), hidratação discreta sob musgo e 4 `composter`s preservados. |

## 4. Geração Adaptativa e Organização Urbana

Implementada em `HaudenosauneeSettlement.java`, `HaudenosauneeModulePiece.java`, `HaudenosauneePalisadePiece.java` e `HaudenosauneePathPiece.java` (roteada em `CulturalVillageStructure.java`):

- **Posicionamento por lote:** cada construção verifica o terreno local e usa fundações localizadas apenas sob piso/paredes (preservando o vão livre do celeiro elevado).
- **Paliçada oval contínua:** anel elíptico (`rx=48, rz=45`) de `palisade_log`, `palisade_spike` e `palisade_brace` que acompanha a elevação do terreno sem frestas na base.
- **Exclusão de vegetação e caminhos:** limpeza de troncos/folhas com margem de 2 blocos ao redor das edificações e da paliçada; trilhas de 2–3 blocos em `dirt_path`/`coarse_dirt` conectando entradas à praça e ao portão, com a roça posicionada fora da paliçada.

## 5. Validação Executada

- **Recursos e compatibilidade:** `Verificar-Recursos.py` e `tools/Verificar-Vila-Haudenosaunee-1000.py` aprovados.
- **Build e suítes de regressão:** `./gradlew.bat check jar` aprovado (todas as suítes Java 17 em `src/test/java/dev/arandu/tribes/politics/` + geração de `build/libs/TribesOfMCA-Forge-1.20.1-16.0.0-dev.1.jar`).
- **Validação visual em mundo plano (`dist/qa-1700/flat/`):** 60 capturas reais no cliente Minecraft Forge 1.20.1 (6 vistas por estrutura reconstruída + vistas anteriores) e pranchas em `dist/qa-1700/prancha_estruturas_rev17.png` e `dist/qa-1700/comparacao_antes_depois.png`.
- **Aldeias naturais completas:** localizadas e capturadas na seed `713` (`(624, 62, 576)`, 11 peças) e seed `2024` (`(-1248, 60, -768)`, 11 peças) em `dist/qa-1700/village_seed_713/` e `dist/qa-1700/village_seed_2024/`.
