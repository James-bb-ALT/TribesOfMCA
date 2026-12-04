# Vilas modulares 7.0.0-rc.1 — plano e referências

A 6.0 gerava seis plataformas de planta fixa. A rodada 7.0 vai manter IDs de estruturas e pools legados para saves existentes. Novos chunks vão gerar uma praça inicial, ruas jigsaw e lotes independentes. Cada estilo terá três casas de plantas distintas, três oficinas com POIs vanilla, um marco próprio e quatro braços de ruas. As peças usam apenas blocos vanilla e moradores MCA. As vilas usam um conjunto próprio de estruturas e mantêm a seleção regional da 6.0.

## Referências visuais e decisões

| Povo | Referência visual | Tradução em Minecraft |
|---|---|---|
| Nórdicos | [National Museum of Denmark, Viking homes](https://en.natmus.dk/historical-knowledge/denmark/prehistoric-period-until-1050-ad/the-viking-age/the-people/viking-homes/) | Madeira escura, contrafortes e telhado alto. Salão da assembleia, ferraria, caça e suprimentos. |
| Guarani Mbya | [Galeria de aldeias do IPHAN](https://indl.iphan.gov.br/caracterizacao-territorial/caracterizacao-territorial-lingua-guarani-mbya/) | Madeira, coberturas vegetais, quintais e caminhos de terra. Pátio e casa coletiva de artesanato de ficção, sem reproduzir o interior de uma opy. |
| Maias | [Fotografia de Uxmal do INAH](https://www.inah.gob.mx/foto-del-dia/la-arquitectura-de-uxmal) e [galeria do sítio](https://lugares.inah.gob.mx/es/node/4482) | Casas em escala doméstica, pedra clara e frisos geométricos. Templo fictício com escadaria, terraços e câmara. |
| Hausa | [Smithsonian, fotografia de um conjunto em Kano](https://www.si.edu/es/object/archives/components/sova-eepa-1973-001-ref7716) | Terracota, pátios protegidos, portais e parapeitos. Mercado coberto e oficinas de tecido e couro. |
| Haudenosaunee | [Ganondagan, Seneca Bark Longhouse](https://www.ganondagan.org/bark-longhouse) e [Haudenosaunee Confederacy, Housing](https://www.haudenosauneeconfederacy.com/historical-life-as-a-haudenosaunee/housing/) | Casas alongadas de madeira com cobertura arredondada, corredor e camas laterais. Casa do conselho, horta e oficinas. |
| Piratas | [UNESCO, galeria de Port Royal](https://whc.unesco.org/en/list/1595/gallery/) | Ruas de madeira e pedra, casas de cais, taberna fortificada com torre de vigia, oficinas de pesca e suprimentos. |

[Galeria CTOV](https://modrinth.com/mod/ct-overhaul-village/gallery) orienta adaptação visual por bioma. [Galeria Towns and Towers](https://modrinth.com/datapack/towns-and-towers/gallery) orienta variedade de volumes, conjuntos costeiros e pontos focais. Arte e NBT serão originais. O catálogo registra inspirações arquitetônicas, não reconstruções históricas.

## Critérios de entrega

1. Referências e catálogo reproduzível de peças. O verificador valida hashes, referências de pools, camas, POIs, conectores e residentes.
2. Minecraft carrega os pools e gera uma vila natural composta por várias peças. Rodar o mesmo cenário no subconjunto Optimized FPS usado pela 6.0. Conservar resultados anteriores.
3. Informar cobertura real dos addons. A 6.0 testou coexistência no subconjunto, respostas básicas de Crime e migração, sem comprovar todas as mecânicas integradas. A 7.0 deve retestar essas rotas e manter a distinção entre atribuir cultura aos aldeões MCA novos e trocar o tipo de entidade.

Estado inicial: apenas pesquisa e plano. A 6.0 permanece disponível como candidata anterior.

## Primeiro checkpoint de implementação

O gerador `tools/Gerar-Vilas-700.py` produziu 72 templates, 12 para cada povo. Os templates antigos continuam registrados. A praça inicial liga quatro braços de caminhos. Os trechos têm lotes separados de moradia, profissão e marco. Casas contêm 1, 2 ou 3 camas e NPCs. Os POIs usam blocos do Minecraft. A composição será verificada pelo número e tipo de peças em uma estrutura natural, não só pela colocação manual de templates.

O primeiro ensaio jigsaw montou 11/13 peças nórdicas. A inspeção dos conectores mostrou que saídas de lotes tinham o mesmo nome das entradas. O jigsaw podia escolher a saída lateral como encaixe da rua. Separar nomes de entrada e saída, gerar novamente e repetir os dois cenários.

A correção dos conectores passou no servidor mínimo. As seis culturas montaram 13/13 peças. A vila natural Haudenosaunee da seed 713 em X=16, Z=-480 carregou 13 peças e sete moradores. A rodada terrain está em execução. Uma captura opcional do cliente será feita na vila natural para conferir a distribuição no terreno.

A primeira captura natural não enquadrou a vila. A distância de renderização do perfil de teste era curta para a câmera alta. Ajustar apenas servidor/cliente visual para maior distância, aproximar câmera e repetir. Sem alteração do JAR do produto.

### Ajuste de terreno após inspeção no cliente

A imagem Haudenosaunee exibiu casas e ruas sobre água. A altura da superfície de água pode passar pelo filtro de inclinação. Antes de aceitar uma vila modular de interior, verificar fluido no topo das amostras e incluir quatro pontos externos nos eixos das ruas. Para piratas conservar a possibilidade de orla. Recompilar e repetir a geração nos dois cenários. A imagem anterior fica como diagnóstico, não como prova do JAR final.

A recompilação com o filtro de fluido passou nas 56 suítes e nas duas rodadas de servidor. Seed 713: vila Haudenosaunee em X=624 Z=576 no cenário mínimo; vila nórdica em X=16 Z=-480 no cenário terrain. As duas tiveram 13 módulos e sete moradores. O SHA do JAR entregue foi reconciliado com ambos os manifestos da rodada final. O ensaio jigsaw dos seis estilos também passou nos dois cenários. A ocupação natural dos outros quatro estilos não foi inspecionada neste teste.
