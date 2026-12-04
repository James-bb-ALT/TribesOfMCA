# Relatorio de Rework e Validacao de Interiores (2200)

Este documento registra a auditoria, o rework e a validacao visual e funcional dos interiores das seis civilizacoes do mod `TribesOfMCA` (Minecraft Forge 1.20.1), preservando os exteriores aprovados, POIs nativos, residentes e manifestos historicos.

## 1. Validacao Automatizada e Build

- **Build e Testes Gradle (`.\gradlew.bat check jar --no-daemon`)**: **BUILD SUCCESSFUL** (74 tasks executadas), incluindo:
  - `InteriorAccessibilityTest`: 6/6 checks OK (`InteriorAccessibilityValidator` valida piso continuo, altura livre >= 3 blocos para entidades, largura de acesso e conexao ao conector/entrada).
  - `CutFillOptimizerTest`: 6/6 checks OK.
  - `WalledVillageZoneTest`: 13/13 checks OK.
  - `GuaraniCompositionTest`: checks OK.
  - Artefato gerado: `build/libs/TribesOfMCA-Forge-1.20.1-16.0.0-rc.1.jar`.
- **Verificadores Python de Templates e Recursos**:
  - `python tools\Verificar-Guarani-1600.py`: **PASS** (13 materiais registrados, 8 edificios, 7 residentes, 148 templates historicos preservados).
  - `python tools\Verificar-Vila-Maia-1200.py`: **PASS** (10 templates `rev19_` e pools preservados).
  - `python tools\Verificar-Vila-Nordica-1300.py`: **PASS** (9 templates `rev20_` e pools preservados).
  - `python tools\Verificar-Vila-Pirata-1400.py`: **PASS** (10 modulos `rev21_`, 7 camas/estacoes de trabalho, 125 templates anteriores preservados).
  - `python Verificar-Recursos.py`: **PASS** (18 templates originais, 6 culturas, 1393 texturas/registros, JSONs validos).
- **Capturas Reais In-Game (`tools/qa2200_interiores.py`)**:
  - **88 screenshots** (`entrada.png` e `inversa.png` por estrutura) capturados em Minecraft 1.20.1 real em `dist/qa-2200-interiores/<cultura>/<id>/`.
  - **6 pranchas consolidadas** em `dist/qa-2200-interiores/prancha_interiores_<cultura>.png`.
  - Manifesto em `dist/qa-2200-interiores/manifest.json`.

---

## 2. Inventario por Civilizacao e ID

### 2.1 Guarani (`modular/guarani/rev16_*`)
Prancha: `dist/qa-2200-interiores/prancha_interiores_guarani.png`

| ID | Funcao | Residentes / POIs | Caracteristicas do Interior | Status |
| :--- | :--- | :--- | :--- | :--- |
| `rev16_oga_small` | Residencia pequena | Camas + bau | Piso de terra batida, `brown_carpet`, `decorated_pot`, `woven_basket`, `hanging_maize`, `lantern` suspensa | `PASS` |
| `rev16_oga_medium` | Residencia media | Camas + bau | Fogueira central (`campfire`), divisoria interna em terracota/porta de bambu, `decorated_pot`, `woven_basket`, `lantern` | `PASS` |
| `rev16_oga_large` | Residencia grande | 4 camas + bau | Espaco amplo com pilares de madeira, `brown_carpet`, `decorated_pot`, `woven_basket`, `lantern` suspensa | `PASS` |
| `rev16_tatyi_communal_house` | Casa comunal | Bancos e area social | Colunas de selva, bancos em `jungle_slab`, mesa central em `bamboo_mosaic`, fogueira central, `woven_basket`, `decorated_pot`, `lantern`s | `PASS` |
| `rev16_opy_prayer_house` | Casa de reza | Espaco cerimonial | Paredes internas `red_terracotta` com relevos `painted_clay`, bancos laterais, tapetes de oracao (`brown_carpet`), fogueira central | `PASS` |
| `rev16_kitchen_work_shelter` | Cozinha e oficina | Smokers + crafting | Caldeirao suspenso por corrente sobre fogueira, `smoker`, `crafting_table`, `woven_basket` | `PASS` |
| `rev16_raised_granary` | Celeiro elevado | 2 barris | Estrutura sobre palafitas, escada de acesso, paredes de bambu, 2 `barrel` | `PASS` |
| `rev16_farm_shelter` | Abrigo agricola | Composters + barrel | Canteiros irrigados, abrigo coberto com `hanging_maize`, `composter`, `barrel`, `woven_basket` | `PASS` |

### 2.2 Haudenosaunee (`modular/haudenosaunee/rev17_*`)
Prancha: `dist/qa-2200-interiores/prancha_interiores_haudenosaunee.png`

| ID | Funcao | Residentes / POIs | Caracteristicas do Interior | Status |
| :--- | :--- | :--- | :--- | :--- |
| `rev17_bark_longhouse_small` | Maloca pequena | Camas + baus | Costelas arqueadas expostas, fogueira central em pedra, `hanging_maize`, `woven_basket` | `PASS` |
| `rev17_bark_longhouse_medium` | Maloca media | Multiplas camas + baus | Eixo longitudinal com fogueiras centrais, bancos laterais, `hanging_maize`, `woven_basket` | `PASS` |
| `rev17_bark_longhouse_large` | Maloca grande | Dormitorio coletivo | Galeria longa com duas fogueiras centrais, camas, prateleiras/cestas e tochas | `PASS` |
| `rev17_arched_council_house` | Casa do conselho | `lectern` | Bancos em U, fogueira central, `lectern`, `wampum_rack` | `PASS` |
| `rev17_stilt_granary` | Celeiro elevado | Baus | Piso elevado sobre estacas, baus, `woven_basket`, `hanging_maize` | `PASS` |
| `rev17_open_workshop` | Oficina aberta | `fletching_table` + `loom` + `crafting_table` | Cobertura arqueada aberta, bancadas de trabalho, fogueira e `hanging_maize` | `PASS` |
| `rev17_palisade_*` | Fortificacao | N/A | Segmentos de palicada/portao externos (sem interior habitavel) | `NOT_APPLICABLE` |

### 2.3 Hauca (`modular/hausa/rev18_*`)
Prancha: `dist/qa-2200-interiores/prancha_interiores_hausa.png`

| ID | Funcao | Residentes / POIs | Caracteristicas do Interior | Status |
| :--- | :--- | :--- | :--- | :--- |
| `rev18_gida_small` | Casa pequena | Camas + `furnace` | Salas de adobe com `lantern` suspensa, cama, `furnace` e tapetes | `PASS` |
| `rev18_gida_medium` | Casa media | Camas + armazenamento | Comodos internos conectados por arcos, `lantern`s e mobiliario domestico | `PASS` |
| `rev18_gida_large` | Composto familiar | Multiplas camas | Patio interno central com canteiro florido, pilares ornamentados e salas laterais | `PASS` |
| `rev18_mosque` | Mesquita | Espaco religioso | Fileiras de `decorative_mat` para oracao, colunas, arcos apontados e nicho do mihrab | `PASS` |
| `rev18_royal_palace` | Palacio real | Salao de audiencia | Salao amplo com tapete cerimonial, patio de entrada e passagens em arco | `PASS` |
| `rev18_suq_market` | Mercado (Suq) | Bancas de comercio | Corredor comercial com toldos, fardos e bancas | `PASS` |
| `rev18_granary_court` | Patio de celeiros | Armazenamento | Passagem entre torres de adobe e potes/baus de estoque | `PASS` |
| `rev18_city_wall_*` | Muralha urbana | N/A | Estruturas defensivas externas (sem interior habitavel) | `NOT_APPLICABLE` |

### 2.4 Maia (`modular/maya/rev19_*`)
Prancha: `dist/qa-2200-interiores/prancha_interiores_maya.png`

| ID | Funcao | Residentes / POIs | Caracteristicas do Interior | Status |
| :--- | :--- | :--- | :--- | :--- |
| `rev19_pyramid_temple` | Templo piramidal | Santuario superior | Camara no topo com pilares esculpidos em espiral e friso de estuque vermelho | `PASS` |
| `rev19_courtyard_palace` | Palacio de patio | Salas e patio | Patio interno com colunatas, braseiros acesos, arvore central e vasos | `PASS` |
| `rev19_round_observatory` | Observatorio circular | `lectern` / estacao | Camara circular de calcario, friso vermelho, banco em `limestone_slab`, `clay_storage_jar`, `lantern` | `PASS` |
| `rev19_thatched_home_small` | Casa pequena | Cama + jarros | Paredes de barro/palha, cama, `clay_storage_jar` e cestos | `PASS` |
| `rev19_thatched_home_medium` | Casa media | Camas + estoque | Duas camas, `clay_storage_jar` e cestos ao longo das paredes | `PASS` |
| `rev19_thatched_home_large` | Casa grande | Camas + fogueira | Fogueira central, camas, `clay_storage_jar` extras e cestos | `PASS` |
| `rev19_terrace_workyard` | Terraco de trabalho | `composter` + `loom` | Area coberta com teares, fardos de la, composteiras e cultivos | `PASS` |
| `rev19_ceremonial_square` / `stela_plaza` / `causeway_*` | Pracas e vias | N/A | Pracas cerimonias e calcadas abertas (sem interior fechado) | `NOT_APPLICABLE` |

### 2.5 Nordica (`modular/nordic/rev20_*`)
Prancha: `dist/qa-2200-interiores/prancha_interiores_nordic.png`

| ID | Funcao | Residentes / POIs | Caracteristicas do Interior | Status |
| :--- | :--- | :--- | :--- | :--- |
| `rev20_timber_longhouse_small` | Casa longa pequena | Camas + baus | Tesouras de madeira expostas, fogueira central, bancos e camas laterais | `PASS` |
| `rev20_timber_longhouse_medium` | Casa longa media | Camas + mesas | Salao com fogueira central, escudos/trofeus, camas e armazenamento | `PASS` |
| `rev20_timber_longhouse_large` | Casa longa grande | Dormitorio coletivo | Nave ampla com bancos de banquete, fogueira central e camas | `PASS` |
| `rev20_chieftain_hall` | Salao do chefe | Trono + banquete | Salao monumental com mesas longas, trono elevado e lareira central | `PASS` |
| `rev20_smithy` | Ferraria | Forja + bigorna | Fornalha, `blast_furnace`, `anvil`, tanque de agua e suporte de armas | `PASS` |
| `rev20_barn_stable` | Estabulo/celeiro | Baias + feno | Baias de madeira, fardos de feno e corredores de manejo | `PASS` |
| `rev20_carpentry_workshop` | Carpintaria | Bancadas de madeira | `stonecutter`/serra, `crafting_table`, pilhas de toras e pranchas | `PASS` |
| `rev20_palisade_*` / `longship_*` | Fortificacao / navios | N/A | Estruturas defensivas e embarcacoes abertas | `NOT_APPLICABLE` |

### 2.6 Pirata (`modular/pirates/rev21_*`)
Prancha: `dist/qa-2200-interiores/prancha_interiores_pirates.png`

| ID | Funcao | Residentes / POIs | Caracteristicas do Interior | Status |
| :--- | :--- | :--- | :--- | :--- |
| `rev21_house_small` | Casa portuaria pequena | Cama + bau | Mesa com banco, cama, bau e janelas com venezianas | `PASS` |
| `rev21_house_medium` | Casa portuaria media | Camas + lareira | Lareira acesa, escada para o mezanino, mesa e bau | `PASS` |
| `rev21_house_large` | Casa portuaria grande | Camas + 2 andares | Lareira central, mesa de jantar, baus, escada e mezanino superior | `PASS` |
| `rev21_captains_tavern` | Taverna do capitao | Balcao + mesas | Balcao de bebidas, mesas de taverna, lareira, prateleiras e mezanino | `PASS` |
| `rev21_cargo_warehouse` | Armazem de carga | 3 `barrel` + estoque | Caixotes (`wooden_crate`), barris (`cargo_barrel`), rede de carga, mesa de navegacao e lanternas | `PASS` |
| `rev21_sailmakers_loft` | Oficina de velas | 2 `loom` | Dois teares, mesa central, `rope_coil`, `wooden_crate`, `cargo_barrel` e `cargo_net` | `PASS` |
| `rev21_covered_shipyard` | Estaleiro coberto | Area de construcao | Galpao aberto com pilares coloniais e cobertura para embarcacoes | `PASS` |
| `rev21_coastal_fort` | Forte costeiro | Camas + `navigation_table` | Patio murado com alojamento coberto da guarnicao, camas, mesa de navegacao, bancos, lanternas e suprimentos | `PASS` |
| `rev21_captains_residence` | Residencia do capitao | `lectern` + camas | Salao de recepcao com `lectern`, `navigation_table`, lareira, baus e andar superior | `PASS` |
| `rev21_ocean_brigantine` / `ocean_galleon` | Embarcacoes | Carga de popa | Conves e popa com caixotes, barris e cabine mobiliada | `PASS` |
