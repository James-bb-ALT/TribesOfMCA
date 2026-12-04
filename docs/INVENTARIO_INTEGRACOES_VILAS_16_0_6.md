# Inventário de mods e estruturas das vilas — Tribes of MCA 16.0.6

Este é o inventário atualizado para orientar a revisão visual. A lista exata de JARs e dependências carregados na captura está em [`mods.json`](../dist/qa-1606/visual/mods.json). Os prédios principais usam templates NBT do Tribes; as integrações externas acrescentam blocos e decoração durante a geração.

## Mod e elemento integrado

| Mod | Estrutura ou elemento colocado | Local/culturas |
| --- | --- | --- |
| Bountiful (`bountiful`) | Quadro de recompensas no púlpito do quiosque cultural. | Um quiosque por vila nas seis culturas: Guarani, Haudenosaunee, Hausa, Maia, Nórdica e Pirata. Templates `rev16` a `rev21_bounty_board_kiosk`. |
| Waystones (`waystones`) | Santuário coberto com uma Waystone, piso, pilares e aproximação. Variantes: deepslate (Nórdica), mossy (Maia/Guarani), sandy (Hausa) ou padrão (Haudenosaunee/Pirata). | Ponto auxiliar no interior da vila, se houver área natural plana e livre. |
| Spell Engine (`spell_engine`) | Estudo aberto com `spell_binding`, estantes, paredes laterais, iluminação e cobertura. | Ponto auxiliar no interior da vila, sujeito ao espaço livre. |
| Friends & Foes (`friendsandfoes`) | Jardim cercado com colmeia, flores, estação de cobre, para-raios e botão de cobre quando registrado. | Ponto auxiliar no interior da vila, sujeito ao espaço livre. |
| Supplementaries (`supplementaries`) | Pilha de livros, suporte de vela, cálice e sacos como props de interior; também pode fornecer tinta antiga em loot. | Interiores elegíveis das casas/edifícios culturais; chance e espaço limitam a colocação. |
| Iron’s Spells ’n Spellbooks (`irons_spellbooks`) | `book_stack` decorativo em interiores Maia; essência arcana em loot. | Superfícies elegíveis de interiores Maia. |
| Quark (`quark`) | Blocos de calcário substituem a paleta de calcário do Tribes. | Construções/fundações Maias; é paleta de materiais, não prédio separado. |
| Branched (`branched`) | Galhos e espécies próprios em algumas árvores decorativas. | Vegetação cultural, conforme perfil e espécie disponível. |
| Cultural Ships (`culturalships`) | Igara Guarani, canoa Haudenosaunee, kwale Hausa, canoa Maia, barco pesqueiro Nórdico e sloop Pirata. | Ancoradouros e encontros marítimos elegíveis. |
| Small Ships (`smallships`) | Provider naval alternativo para embarcações quando aplicável. | Ancoradouros/encontros marítimos, conforme seleção da integração naval. |
| Lootr (`lootr`) | Dá loot individual aos baús e barris com tabelas culturais do Tribes. | Baús/barris de edifícios. |
| Simple Musket (`simplemusket`) | Cartuchos em tabelas elegíveis de baú. | Loot de edifícios. |
| Relics (`relics`) | Botas de anfíbio em tabelas elegíveis de baú. | Loot de edifícios. |
| Book of Dragons (`bookofdragons`) | Livro dos Dragões em tabelas elegíveis de baú. | Loot de edifícios. |
| Bards RPG (`bards_rpg`) | Partituras em tabelas elegíveis de baú. | Loot de edifícios. |
| Vanilla Backport | Nenhuma peça de vila identificada no código atual. | Presente no perfil, sem integração visual de vila. |

## Perímetros e portões

Nórdica, Hausa e Haudenosaunee são as culturas com perímetro murado. A Nórdica recebe três blocos `tribesofmca:palisade_gate` em runtime; Hausa e Haudenosaunee têm três portões nos templates NBT. Guarani, Maia e Pirata não usam esse perímetro.

## Capturas reais

Vila Nórdica, seed 713, com todas as integrações opcionais e dependências do perfil carregadas. Antes: baseline 16.0.5. Depois: 16.0.6.

| Antes | Depois |
| --- | --- |
| [Vista aérea](../dist/qa-1605/before-visual-redesign-seed-713/aerial_overview.png) | [Vista aérea](../dist/qa-1606/nordic_seed_713/aerial_overview.png) |
| [Vista isométrica](../dist/qa-1605/before-visual-redesign-seed-713/aerial_iso.png) | [Vista isométrica](../dist/qa-1606/nordic_seed_713/aerial_iso.png) |
| [Praça](../dist/qa-1605/before-visual-redesign-seed-713/plaza_ground.png) | [Praça](../dist/qa-1606/nordic_seed_713/plaza_ground.png) |
| [Acesso ao portão](../dist/qa-1605/before-visual-redesign-seed-713/gate_approach.png) | [Acesso ao portão](../dist/qa-1606/nordic_seed_713/gate_approach.png) |

O probe registrou `INTEGRATION_PLACED PASS` para Waystones, Spell Engine e Friends & Foes. Estas capturas validam o aspecto e a colocação no seed citado; não afirmam que cada mod terá local apropriado em toda forma de terreno.
