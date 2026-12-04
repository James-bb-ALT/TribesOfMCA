# Revisão arquitetônica Guarani — 16.0.0-rc.1

As seis funções da referência foram reconstruídas em oito módulos, pois Oga tem variantes pequena, média e grande. A referência original foi preservada em [reference-guarani.png](reference-guarani.png). Os grafismos são interpretações artísticas para o jogo.

## Construções

| Módulo | Alteração |
|---|---|
| Casa comunal | Fachada longitudinal, varanda com cinco apoios, bancos, mesa e cestos; cumeeira transversal à orientação antiga. |
| Opy | Fachada triangular vermelha, cobertura mais alta, grafismos claros, vigas cruzadas, bancos e fogueira acesa. |
| Cozinha/trabalho | Laterais abertas, caldeirão suspenso até a estrutura, fogo cercado por pedra, duas estações de açougueiro e bancadas. |
| Três Ogas | Plantas e capacidades distintas, faixa inferior escura, vigas, cestos, armazenamento e camas; entrada deslocada na média. |
| Celeiro elevado | Quatro pilares, vazio abaixo do piso, escada inclinada com apoios, fechamento trançado e dois barris. |
| Abrigo agrícola | Quatro canteiros e abrigo integrados, irrigação coberta, caminhos estreitos, cercas, três composteiras e milho pendurado. |

A biblioteca Guarani usa 13 materiais estáticos: seis peças de palha, tronco redondo, tronco amarrado, caibros cruzados, painel trançado, barro pintado, cesto e milho pendurado. Modelos JSON convencionais, receitas, loot e mineração; sem block entities ou renderizadores por quadro para a arquitetura. O beiral recebe transparência recortada no cliente. Outros materiais existentes no registro compartilhado foram preservados.

## Geração e compatibilidade

`GuaraniSettlement` escolhe oito lotes com posição e rotação próprias, amostra nove pontos por lote, recusa água/relevo excessivo e calcula cada piso local. `GuaraniModulePiece` coloca o template, processa os conectores jigsaw, limpa troncos/folhas que interceptam a construção e prolonga apoios localizados. Uma passagem final em chunks recém-gerados, enfileirada até o fim do tick, remove a vegetação adicionada posteriormente pela decoração do bioma. Isso evita reentrância durante a carga dos chunks e não varre chunks antigos. Os pilares do celeiro usam os blocos de viga convertidos, com prolongamento até o solo. O celeiro mantém espaço vazio sob o piso. `GuaraniPathPiece` conecta entradas por caminhos de dois a três blocos acompanhando o terreno, com degraus e preenchimentos curtos.

A composição tem nove peças serializáveis: oito edifícios e caminhos. Não há plataforma única nivelando a aldeia. A recusa de terrenos inadequados é intencional; não se promete implantação em qualquer encosta.

Os 148 templates históricos anteriores à revisão foram preservados byte a byte. A geração Guarani nova usa IDs `rev16_`; pools históricos continuam disponíveis para mundos antigos. A montagem atual usa peças próprias para permitir alturas locais, em vez do antigo conjunto jigsaw rígido. As demais rotas culturais foram preservadas.

Sete moradores recebem sete camas e sete postos distintos: dois açougueiros, dois pescadores e três agricultores. O sistema existente registra residência nativa MCA e deixa a IA ativa. A profissão inicial pode evoluir normalmente. NPCs já salvos são preservados.

## Evidências

- Build Java 17/Forge 1.20.1 isolado: `QA-1600-release-build.log`; 58 tarefas de regressão e `build` aprovados.
- NBT/modelos: `tools/Verificar-Guarani-1600.py` e `Verificar-Recursos.py`.
- Servidores: `tools/qa1600/run.py minimal`, `terrain`, `seed2`. Manifestos de mods, hashes, logs e resultados em `dist/qa-1600/<cenário>`.
- Persistência: `tools/qa1600/verify_saves.py` lê regiões de entidades e `mca_villages.dat` depois de uma parada limpa. Os três cenários passaram: sete moradias, sete postos e distribuição profissional correta.
- Capturas: `tools/qa1600/photo.py visual --reuse` reutiliza o mundo plano preparado; sem `--reuse`, prepara outro. `photo.py minimal`, `seed2` e `terrain` fotografam cópias dos mundos naturais aprovados.
- Pranchas: `tools/qa1600/gallery.py` conserva os originais e recorta/redimensiona somente as composições.

O cenário plano remove os conectores que `/place template` mantém expostos. Isso reproduz o processamento já usado na geração natural; não é correção de textura. Cada módulo possui seis vistas: frente isométrica, trás isométrica, frontal, lateral, topo e interior. Oito fotos históricas completam 56 imagens. Capturas reais do Minecraft; nenhuma imagem artificial usada como evidência. Áudio desligado nos próximos clientes de QA.

## Avaliação visual

Roteiro com os pesos do pedido: silhueta 25%, telhado 20%, materiais 15%, estrutura 15%, decoração/função 15%, implantação 10%. Comparação artística não é uma métrica automática de fidelidade. Não se declara nota numérica de semelhança nem ausência universal de artefatos em todos os mundos.

Resultados finais, pranchas e limitações em [dist/qa-1600/README.md](../dist/qa-1600/README.md).

### Inspeção individual concluída

| Módulo | Silhueta/telhado | Materiais/estrutura | Decoração/função | Terreno |
|---|---|---|---|---|
| Oga pequena | Compacta, duas águas e beiral | Barro vermelho, base escura, cantos amarrados | Cama, bancada, baú, esteira e cesto visíveis | Piso e caminho local conferidos |
| Oga média | Corpo mais longo e porta deslocada | Mesma linguagem, travessas e pilares legíveis | Duas camas e armazenamento; interior conferido | Entrada e transição para o terreno conferidas |
| Oga grande | Volume maior, quatro camas; cobertura contínua em degraus | Faixa escura e madeira exposta | Planta coletiva funcional; interior mais amplo | Apoios localizados, sem plataforma geral |
| Casa comunal | Fachada comprida e varanda com cinco apoios | Cumeeira longa, caibros e amarrações | Bancos, mesa e cestos; frente parcialmente aberta | Implantação e acesso conferidos nas três amostras |
| Opy | Triângulo frontal alto; maior inclinação discretizada em blocos | Fachada vermelha com grafismos claros e vigas cruzadas | Fogo e bancos laterais visíveis | Piso próprio e caminho de entrada conferidos |
| Cozinha | Abrigo aberto nas laterais; cobertura apoiada | Pilares, travessas e corrente até a cobertura | Caldeirão, fogo, cestos e dois postos conferidos | Circulação aberta e implantação local conferidas |
| Celeiro | Volume elevado e vazio inferior legíveis | Quatro postes, painéis trançados e escada inclinada | Dois barris e interior conferidos | Quatro apoios testados até o solo, nas três amostras |
| Abrigo agrícola | Abrigo e quatro canteiros formando um conjunto | Cobertura, cercas e estrutura leve | Irrigação, milho pendurado, três composteiras e armazenamento | Cultivos apoiados e acesso preservado nas amostras |

As pranchas usam enquadramentos comuns para permitir comparação. A discretização de telhados e as simplificações de objetos seguem a escala Minecraft; a prancha artística continua sendo referência, não uma reprodução em escala de cada elemento. Não foram observadas texturas ausentes ou interseções nas vistas inspecionadas. A falha de vegetação da primeira rodada e a correção estão documentadas nas capturas antes/depois.
