# Vila Haudenosaunee — 10.0.0-rc.1

## Plano de implementação

A prancha enviada orienta as construções. Usar troncos, tábuas, terra batida, pedra e bandeiras roxas feitas com padrões vanilla. Cada construção terá template próprio. Manter os IDs antigos de templates e pools para mundos salvos. A vila continua usando o ID `tribesofmca:haudenosaunee_village` para geração regional e atribuição inicial do MCA.

| Módulo | Implementação |
|---|---|
| Longhouse | Três tamanhos, cobertura arqueada, nervuras de tronco e camas nos nichos laterais |
| Casa do conselho | Pórtico aberto, bancos, fogueira e sala de registros com estantes e púlpito |
| Celeiro | Depósito elevado sobre pilares, escada e baús |
| Oficina | Galpão aberto com dois postos de flecheiro e um tear |
| Praça | Fogueira central protegida, bancos e bandeiras |
| Paliçada e portão | Segmentos nos lotes, cantos independentes e portão com torres |
| Horta | Canteiros irrigados e quatro composteiras |

A praça terá oito encaixes jigsaw para os lotes. Quatro módulos de canto fecham o perímetro. As três longhouses terão uma, duas e quatro camas. Previsão de trabalho para sete adultos com o mesmo código usado na Guarani. A distribuição final tem quatro agricultores na horta, dois flecheiros e um pastor na oficina.

## Composição

O pátio central ocupa 30 × 30 blocos. Cada lado tem dois lotes adjacentes com entradas no nível do pátio. As costas dos lotes formam as quatro linhas da paliçada, unidas pelos cantos em L. A planta completa ocupa 80 × 80 blocos. O portão oferece uma passagem de cinco blocos entre as torres. A horta representa a referência agrícola com cultivos vanilla de trigo, beterraba e abóbora.

| Moradia | Camas | Ofícios iniciais |
|---|---:|---|
| Longhouse pequena | 1 | Agricultor |
| Longhouse média | 2 | Flecheiro e pastor |
| Longhouse grande | 4 | Três agricultores e um flecheiro |

Os nichos das camas ficam sob um forro fechado, para reconhecimento de cômodo pelo MCA. Os moradores se vinculam aos POIs de cada profissão declarada no template. O celeiro usa baús para armazenamento. As quatro composteiras, as duas mesas de flechas e o tear são os postos iniciais. A sala de registros mantém quatro estantes, um púlpito e teto fechado.

O ponto de partida ativo é `tribesofmca:modular/haudenosaunee/palisaded_start`. Os dez templates novos estão em `structures/modular/haudenosaunee`. O gerador compartilhado de vilas antigas deve rodar antes dos geradores específicos, se for preciso refazer todos os recursos.

## Verificação

Validar blocos, NBTs, conexões, passagem no portão, continuidade da paliçada e vagas por profissão. Rodar o build com Java 17 e localizar uma vila natural em dois mundos novos. Testar MCA puro e o subconjunto de servidor do Optimized FPS. Inspecionar a residência e os postos no tick 640 e nos saves. Usar o cliente de QA e captura por script para conferir a praça, as construções e o portão.
