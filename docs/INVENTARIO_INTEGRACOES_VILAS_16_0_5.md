# Inventário de integrações visuais das vilas — Tribes of MCA 16.0.5

Este inventário mostra o que o código atual pode colocar em vilas quando o mod correspondente está instalado. Os arquivos NBT de casas e edifícios são do Tribes of MCA; o projeto não insere estruturas NBT de terceiros. As integrações externas acrescentam blocos, decoração, loot, árvores ou navios durante a geração.

## Edifícios e elementos visuais

| Mod | O que aparece | Onde aparece |
| --- | --- | --- |
| **Bountiful** (`bountiful`) | O púlpito de placeholder vira um quadro de recompensas (`bountyboard`). | Quiosque de recompensas nas seis culturas: Guarani, Haudenosaunee, Hausa, Maia, Nórdica e Pirata. |
| **Waystones** (`waystones`) | Santuário de pedra com uma Waystone; o bloco muda conforme a cultura. | Um ponto auxiliar perto do centro de cada vila. Há variantes deepslate (Nórdica), mossy (Maia/Guarani), sandy (Hausa) e padrão (Haudenosaunee/Pirata). |
| **Spell Engine** (`spell_engine`) | Santuário mágico com `spell_binding`, duas estantes e iluminação cultural. | Um ponto auxiliar perto do centro de cada vila. |
| **Friends & Foes** (`friendsandfoes`) | Pavilhão de apicultura com colmeia, flores, base de cobre, para-raios e botão de cobre se registrado. | Um ponto auxiliar perto do centro de cada vila. |
| **Supplementaries** (`supplementaries`) | Decoração de interior: pilha de livros, suporte de vela, cálice e sacos. | Casas e edifícios culturais; no máximo dois props por peça, sujeitos a espaço e chance aleatória. |
| **Iron's Spells 'n Spellbooks** (`irons_spellbooks`) | Pilha de livros (`book_stack`) como decoração. | Interiores Maia, em superfícies elegíveis, sujeito a chance aleatória. |
| **Quark** (`quark`) | Substitui a paleta de calcário do Tribes por blocos de calcário do Quark. | Edifícios e fundações Maias; é uma troca de materiais, não um edifício separado. |
| **Branched** (`branched`) | Árvores geradas com galhos do Branched em lugar de algumas árvores decorativas do Tribes. | Vegetação das vilas conforme o perfil de cada cultura; não cria casas ou pavilhões. |
| **Cultural Ships** (`culturalships`) | Barcos culturais reais: igara Guarani, canoa Haudenosaunee, kwale Hausa, canoa Maia, barco pesqueiro Nórdico e sloop Pirata. | Ancoradouros e encontros marítimos, quando a água e o espaço permitem. |
| **Small Ships** (`smallships`) | Provider alternativo de navios compatível com a integração naval. | Ancoradouros/encontros marítimos, se Cultural Ships não fornecer o navio escolhido. |

## Loot em edifícios

| Mod | Integração |
| --- | --- |
| **Lootr** (`lootr`) | Baús e barris de edifícios recebem a tabela de suprimentos culturais do Tribes, permitindo o loot individual do Lootr. |
| **Supplementaries** (`supplementaries`) | Pode acrescentar tinta antiga (`antique_ink`) a tabelas de baús do Tribes. |
| **Iron's Spells 'n Spellbooks** (`irons_spellbooks`) | Pode acrescentar essência arcana (`arcane_essence`) às tabelas de baús do Tribes. |
| **Simple Musket** (`simplemusket`) | Pode acrescentar cartuchos (`cartridge`) às tabelas de baús do Tribes. |
| **Relics** (`relics`) | Pode acrescentar botas de anfíbio (`amphibian_boot`) às tabelas de baús do Tribes. |
| **Book of Dragons** (`bookofdragons`) | Pode acrescentar o Livro dos Dragões (`book_of_dragons`) às tabelas de baús do Tribes. |
| **Bards RPG** (`bards_rpg`) | Pode acrescentar partituras (`music_sheet`) às tabelas de baús do Tribes. |

## Estruturas de recompensa presentes nos arquivos do Tribes

Há um quiosque por cultura, com template próprio do Tribes:

- Guarani: `rev16_bounty_board_kiosk`
- Haudenosaunee: `rev17_bounty_board_kiosk`
- Hausa: `rev18_bounty_board_kiosk`
- Maia: `rev19_bounty_board_kiosk`
- Nórdica: `rev20_bounty_board_kiosk`
- Pirata: `rev21_bounty_board_kiosk`

O quadro do Bountiful é colocado no espaço do púlpito dentro do quiosque. Os santuários de Waystones, Spell Engine e Friends & Foes são montados por código; não têm template NBT separado.

## Portões dos perímetros murados

As culturas com perímetro implementado são Nórdica, Hausa e Haudenosaunee. Os templates Haudenosaunee e Hausa contêm três blocos de portão cada; a Nórdica recebe três blocos `tribesofmca:palisade_gate` durante a geração, pois seu template contém apenas o arco. Guarani, Maia e Pirata não implementam esse tipo de perímetro murado no código atual.

## Mod presente no pack sem peça de vila

**Vanilla Backport** está instalado no perfil Optimized fps, mas o código atual não coloca blocos ou estruturas dele nas vilas. A menção a Vanilla Backport no comentário de `CulturalPostProcessHelper` não corresponde ao comportamento atual.

## Evidência visual disponível

Capturas reais da vila Nórdica do seed 713, gerada com Tribes 16.0.5 e o conjunto opcional de integrações do perfil, incluindo Supplementaries, Bountiful, Lootr, Waystones, Spell Engine, Friends & Foes, Quark, Iron's Spellbooks, Branched, Cultural Ships e Small Ships. A lista exata de JARs está em `../dist/qa-1605/visual/mods.json`.

- [`aerial_overview.png`](../dist/qa-1605/nordic_seed_713/aerial_overview.png)
- [`aerial_iso.png`](../dist/qa-1605/nordic_seed_713/aerial_iso.png)
- [`plaza_ground.png`](../dist/qa-1605/nordic_seed_713/plaza_ground.png)
- [`gate_approach.png`](../dist/qa-1605/nordic_seed_713/gate_approach.png)

Estas capturas são a baseline visual do conjunto integrado. Confirmam que esses mods carregam juntos no cliente de QA, mas não isolam nem contabilizam os blocos de cada integração. A área central nevada e aberta continua evidente e precisa entrar na revisão de composição visual.
