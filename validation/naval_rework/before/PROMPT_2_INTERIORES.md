# PROMPT 2 — Rework de interiores das seis civilizações

## Missão

Atue como desenvolvedor sênior de mods Minecraft Forge 1.20.1, designer de ambientes voxel e responsável por QA funcional. Execute as alterações no projeto, não apenas um plano. Esta tarefa sucede o Prompt 1 (refinamento externo, gaps e adaptação ao terreno). Preserve os exteriores aprovados e transforme cada estrutura em um espaço habitado, funcional e culturalmente distinto.

As treze pranchas anexas são referências artísticas em estilo Minecraft: seis de interiores (referência visual principal desta tarefa) e sete de exteriores e embarcações (para preservar a arquitetura aprovada). Não são plantas executivas nem documentação arqueológica. O ZIP `todos-reworks-visual.zip` documenta os reworks anteriores de cinco civilizações; não apresenta uma série completa de capturas internas nem o rework guarani. Não presuma que os interiores estejam vazios ou incorretos sem inspecionar o estado real do projeto. Os IDs abaixo são os identificados na auditoria anterior; confira-os contra o registro atual e descubra quaisquer variantes adicionais.

## Referências visuais obrigatórias — interiores Minecraft/voxel

Abra e examine efetivamente as seis imagens PNG em `referencias/interiores/` antes de implementar cada civilização. Não use fotografias reais como referência estética principal. As renderizações mostram a direção visual desejada em Minecraft, com cortes isométricos, materiais pixel art, mobiliário modular, estrutura aparente e iluminação. Use as pranchas externas em `referencias/exteriores/` para manter a coerência com os edifícios aprovados.

- Os cortes das imagens são apenas recursos de visualização: não remova paredes ou telhados dos templates finais para imitar a prancha.
- Reproduza a composição, função, densidade, materiais, escala e organização por meio de blocos, lajes, escadas e modelos customizados estáticos compatíveis com Forge 1.20.1. Adapte os detalhes ao envelope e aos POIs reais; não copie proporções impossíveis ou decoração que bloqueie a circulação.
- As imagens são conceitos artísticos gerados, não screenshots do mod nem prova de precisão histórica. Em caso de conflito, preserve o exterior aprovado, a acessibilidade e a coerência cultural. Não copie símbolos ou objetos anacrônicos ou sagrados sem validação.
- Cada prancha apresenta seis painéis selecionados. As estruturas sem painel próprio continuam obrigatórias conforme as especificações individuais das seções 4–9, extrapolando a linguagem visual da mesma cultura. Não confunda a casa comunal com uma residência grande.
- Na entrega, compare as capturas reais de cada interior com a prancha correspondente. Registre diferenças necessárias e não use as imagens geradas como evidência de implementação.

### Guarani

Ogas pequena, média e grande, Opy, cozinha e trabalho, celeiro elevado e abrigo agrícola. A casa comunal deve ter layout próprio conforme a seção 4.

![Guarani — referência interna Minecraft](referencias/interiores/01_guarani.png)

### Haudenosaunee

Longhouses pequena, média e grande, casa do conselho, celeiro elevado e oficina.

![Haudenosaunee — referência interna Minecraft](referencias/interiores/02_haudenosaunee.png)

### Hauçá

Gidas pequena, média e grande, mesquita, palácio e mercado.

![Hauçá — referência interna Minecraft](referencias/interiores/03_hausa.png)

### Maia

Câmara do templo, palácio, observatório, casas pequena e grande e oficina agrícola.

![Maia — referência interna Minecraft](referencias/interiores/04_maia.png)

### Nórdica

Longhouses pequena e grande, salão do chefe, ferraria, celeiro/estábulo e carpintaria.

![Nórdica — referência interna Minecraft](referencias/interiores/05_nordica.png)

### Pirata

Taverna, armazém, oficina de velas, estaleiro, residência do capitão e fortaleza costeira.

![Pirata — referência interna Minecraft](referencias/interiores/06_pirata.png)

### Pranchas externas complementares

- [ 01_guarani.png ](referencias/exteriores/01_guarani.png)
- [ 02_haudenosaunee.png ](referencias/exteriores/02_haudenosaunee.png)
- [ 03_hausa.png ](referencias/exteriores/03_hausa.png)
- [ 04_maia.png ](referencias/exteriores/04_maia.png)
- [ 05_nordica.png ](referencias/exteriores/05_nordica.png)
- [ 06_pirata.png ](referencias/exteriores/06_pirata.png)
- [ 07_pirata_navios.png ](referencias/exteriores/07_pirata_navios.png)

## 1. Pré-requisitos e proteção contra regressão

- Verifique o estado do Git, as mudanças do Prompt 1, os templates NBT/schematics, geradores, blocos, blockstates, modelos, tags, POIs, profissões, rotinas e sistemas de armazenamento. Não reverta trabalho alheio nem limpe arquivos sem necessidade.
- Gere um inventário real por civilização, ID, variante, dimensões, pavimentos, entradas, função, capacidade residencial, POIs e estado do interior. Inclua estruturas adicionais não listadas neste documento.
- Capture o baseline de exteriores e interiores no jogo antes das mudanças. Se o Prompt 1 não estiver finalizado, registre conflitos e evite modificar componentes externos ainda em revisão.
- Preserve silhueta, telhados, paredes externas, fundações, frisos, ornamentação e integração com o terreno. Alterações mínimas de janelas, portas, ventilação e acesso são permitidas somente por necessidade funcional documentada.
- Preserve IDs de registro, compatibilidade de mundos, dados persistentes, profissão, capacidade residencial, economia, administração e loot. Não substitua POIs funcionais por adereços sem integração equivalente.
- Trabalhe por civilização, com commits pequenos e verificáveis. Reutilize infraestrutura existente. Não crie seis sistemas independentes de interiores.

## 2. Regras globais de arquitetura interna

Forma segue função. Uma taverna, ferraria, templo, residência, celeiro e palácio não podem compartilhar o mesmo arranjo genérico de camas, baús e bancadas.

- Reserve circulação antes de mobiliário: portas, soleiras, escadas, corredores, áreas de interação, headroom, guarda-corpos e acesso a todos os POIs. Dimensione-os pelas dimensões e navegação reais das entidades. Prefira corredores de dois blocos nas áreas de maior tráfego, quando o espaço permitir.
- Modele cômodos com função definida e volume adequado. Não force ambientes incompatíveis com o tamanho da estrutura. Não crie segundo andar fictício sem acesso ou sem espaço útil.
- Telhados arqueados e inclinados devem normalmente exibir sua estrutura interna: vigas, arcos, travessas, caibros. Lajes, terraços e abóbadas devem ter tetos compatíveis com o exterior. Preserve aberturas de ventilação intencionais.
- Distribua mobiliário por função, com materiais e texturas coerentes com cada cultura. Utilize objetos apoiados, móveis alinhados às paredes, prateleiras acessíveis, armazenamento e detalhes que indiquem uso cotidiano. Não preencha o chão indiscriminadamente.
- Adote iluminação quente e localizada quando coerente; preserve luz natural e verifique níveis de spawn. Fogueiras devem ser compatíveis com ventilação, segurança e desempenho; teste propagação de fogo com as regras reais do mundo.
- Não confunda decoração com funcionalidade. Um barril decorativo não é automaticamente um inventário; um assento visual não implica interação; uma bancada visual não é automaticamente POI. Implemente comportamento somente quando necessário e documente o que é estático.
- Não invente práticas sagradas, inscrições autênticas ou objetos rituais. As soluções culturais deste documento são interpretações de gameplay inspiradas nas referências, não reconstruções históricas universais.

## 3. Biblioteca compartilhada

Reaproveite recursos existentes antes de registrar novos blocos. Considere componentes de mesas, bancos, assentos, camas/esteiras, plataformas de dormir, prateleiras, divisórias, vasos, cestos, sacos, potes, barris, caixas, ferramentas, alimentos, racks de secagem, tecidos, cordas, redes, suportes de ferramentas, luminárias, braseiros, vigas, escadas e guarda-corpos.

Implemente modelos estáticos e baked models, blockstates com orientação correta, texturas pixel art compatíveis com o mod, VoxelShapes coerentes e geometrias reutilizáveis. Não use entidades ou block entities para objetos puramente estáticos. Mobiliário funcional deve utilizar infraestrutura de inventário, interação, cama ou POI apropriada. Se houver integração opcional com outros mods, valide presença, versão e API antes do uso.

## 4. Guarani

Identifique os IDs reais das oito categorias/variantes abaixo. Priorize pisos de terra batida, barro, madeira natural, bambu, fibras vegetais, cestos e cerâmica. As Ogas devem ter estrutura de telhado visível; a casa comunal e a Opy devem permanecer amplas e não parecer dormitórios genéricos.

| Estrutura | Layout e requisitos |
|---|---|
| Oga pequena | Entrada com esteira, área familiar, espaço de dormir, cestos, recipientes e armazenamento doméstico compacto. |
| Oga média | Área familiar, esteiras ou plataformas de dormir, armazenamento, preparação de alimentos e convivência. |
| Oga grande | Múltiplos espaços familiares, divisórias leves, maior armazenamento, convivência e trabalho doméstico. |
| Casa comunal | Eixo central livre, bancos laterais, esteiras, pilares e vigas aparentes, recipientes e espaço de reunião. Sem excesso de camas. |
| Opy | Entrada definida, espaço cerimonial desobstruído, piso coerente, iluminação discreta e estrutura interna aparente; bancos somente quando apropriados à direção artística. Não inventar objetos sagrados. |
| Abrigo de cozinha e trabalho | Fogueira segura, preparação de alimentos, bancadas, recipientes, utensílios, cestos e armazenamento. Preservar laterais abertas. |
| Celeiro elevado | Grãos, cestos, alimentos secos, prateleiras e acesso funcional. Manter o espaço vazio sob o piso suspenso. |
| Abrigo agrícola | Ferramentas, sementes, cestos de colheita, bancada, secagem e conexão desobstruída com a roça. |

## 5. Haudenosaunee

Organize as longhouses em módulos longitudinais: corredor central, pontos de fogueira e compartimentos familiares nas laterais, com plataformas elevadas, prateleiras, cestos e divisórias leves. Utilize casca de árvore, madeira, fibras e terra batida. Exponha os arcos internos; não coloque forro plano para esconder a cobertura. Mantenha saídas de fumaça alinhadas e seguras.

| ID | Layout e requisitos |
|---|---|
| `bark_longhouse_small` | Corredor central, um núcleo de fogueira, plataformas laterais, cestos e armazenamento familiar. |
| `bark_longhouse_medium` | Corredor contínuo, dois ou mais núcleos de fogueira quando couberem, módulos familiares repetíveis, prateleiras e alimentos secos. |
| `bark_longhouse_large` | Múltiplos módulos familiares, fogueiras distribuídas, preparação de alimentos, armazenamento comum e acesso pelas extremidades quando existente. |
| `arched_council_house` | Entrada aberta, espaço de reunião, fogueira central, bancos, área administrativa discreta. Não utilizar camas como composição predominante. |
| `stilt_granary` | Cestos de grãos, prateleiras, alimentos secos, circulação compacta e acesso pela escada. |
| `open_workshop` | Bancadas, fibras, madeira em processamento, ferramentas, suportes de materiais e armazenamento. Laterais abertas. |
| `ceremonial_plaza` | Espaço aberto: fogueira, bancos e circulação; sem criar interior artificial. |
| `palisade_gate` | Passagem central livre, acesso às plataformas, guarda-corpos, observação e pequeno armazenamento de apoio. |
| `three_sisters_field` | Área aberta: ferramentas, cestos, armazenamento periférico e acesso aos cultivos. |

Caso exista uma sala de registros, preserve sua função sem convertê-la em escritório medieval genérico. Adapte o mobiliário e POIs existentes; não trate wampum como equivalente direto de escrita alfabética ou livros.

## 6. Hauçá

Priorize adobe, reboco terroso, nichos, cerâmica, esteiras, tecidos, vigas e pátios. Organize ambientes privados protegidos da exposição externa. Preserve galerias abertas e terraços onde existirem.

| ID | Layout e requisitos |
|---|---|
| `gida_small` | Entrada de transição, pequeno pátio, ambiente familiar, dormir, alimentos, vasos e armazenamento. |
| `gida_medium` | Entrada inspirada no zaure, pátio principal, cômodos, galeria sombreada, trabalho doméstico, depósito e convivência. |
| `gida_large` | Recepção, pátio, ambientes familiares independentes, espaços privados, galerias, depósitos e acesso ao terraço se existente. |
| `mosque` | Salão de oração livre, esteiras, colunas, nicho coerente com a orientação adotada, iluminação discreta e acesso ao minarete se previsto. Não inventar inscrições árabes ou inserir mobiliário incompatível. |
| `royal_palace` | Recepção, administração, salão da liderança, pátio, galerias, depósito e salas privadas; tecidos, cerâmica e mobiliário de prestígio. |
| `suq_market` | Bancas especializadas em grãos, alimentos, tecidos, cerâmica, artesanato e ferramentas, cada uma com mercadorias, balcão, armazenamento e acesso de comerciante/cliente. |
| `granary_court` | Grãos, sacos, cestos, depósitos, espaço de carregamento e secagem. |
| `city_gate` | Passagem livre, acesso às torres e plataformas, espaços de guarda, armazenamento e iluminação. |
| `adobe_plaza` | Espaço aberto: fonte ou poço, bancos, sombra e circulação. Preservar acesso aos edifícios. |

## 7. Maia

Priorize calcário, estuque, cerâmica, bancos de pedra, relevos, esteiras e abóbadas por aproximação de fiadas. Nas residências, utilize mais madeira e fibras vegetais. Preserve a monumentalidade externa e evite interiores de castelo europeu.

| ID | Layout e requisitos |
|---|---|
| `pyramid_temple` | Câmara do santuário superior, entrada, pedestal/elemento cerimonial coerente, relevos, iluminação e cobertura interna compatível. Não escavar toda a pirâmide para criar salas sem propósito. |
| `courtyard_palace` | Galeria frontal, pátio aberto, recepção, administração, câmaras residenciais, depósitos, corredores, bancos, cerâmica e frisos. |
| `ball_court` | Campo livre, acessos, plataformas de observação; pequenos depósitos somente se houver espaço real. Não bloquear futura mecânica de jogo. |
| `round_observatory` | Câmara principal, aberturas de observação, banco de pedra, área de trabalho, iluminação e circulação vertical se prevista. Sem telescópios modernos. |
| `thatched_home_small` | Área familiar, esteira, cerâmica, cestos, armazenamento compacto e vigas visíveis. |
| `thatched_home_medium` | Dormir, convivência, preparação de alimentos, prateleiras e armazenamento. |
| `thatched_home_large` | Múltiplas áreas familiares, divisórias discretas, bancos, esteiras, recipientes e trabalho doméstico. |
| `ceremonial_square` | Espaço aberto, altar, estelas e circulação. Não inventar inscrições arqueológicas. |
| `terrace_workyard` | Bancadas, recipientes, ferramentas, sementes, processamento e armazenamento, acesso à plantação. |

Câmaras subterrâneas especiais só devem existir se forem variantes intencionais de gameplay, com acessibilidade, loot e arquitetura previstos pelo mod.

## 8. Nórdica

Priorize madeira, pedra, vigas aparentes, bancos, mesas, plataformas de dormir, fogueiras, barris, couro e tecidos. Diferencie as longhouses domésticas do salão do chefe e das oficinas.

| ID | Layout e requisitos |
|---|---|
| `timber_longhouse_small` | Fogueira, bancos laterais, dormir, armazenamento, mesa pequena, utensílios e vigas aparentes. |
| `timber_longhouse_medium` | Eixo longitudinal, fogueira, módulos familiares, mesas, bancos, alimentos secos e armazenamento. |
| `timber_longhouse_large` | Múltiplos módulos familiares, fogueiras proporcionais, grandes mesas, plataformas laterais, áreas de trabalho e pilares. |
| `chieftain_hall` | Entrada de prestígio, salão de banquetes, mesas compridas, bancos, fogueira, assento de liderança, pilares esculpidos, escudos e área administrativa. Não transformar em dormitório comum. |
| `smithy` | Forja segura, bigorna, fole, bancadas, carvão, minérios, lingotes, ferramentas, resfriamento, armazenamento e exaustão. |
| `barn_stable` | Setores para feno/grãos e animais, baias, cochos, água, ferramentas e corredores; mezanino acessível se existir. |
| `watchtower` | Base acessível, escada, plataforma aberta de observação, guarda-corpo e iluminação. Não bloquear a visão nem reintroduzir gaps corrigidos. |
| `timber_gate` | Passagem central livre, acesso às plataformas, escadas, guarda-corpos, área de guarda e armazenamento. Validar os compartimentos laterais. |
| `moot_square` | Espaço aberto, fogueira, bancos, reuniões e circulação. |
| `turf_house` | Ambiente compacto, fogo seguro, dormir, armazenamento e estrutura de sustentação da turfa visível. |
| `carpentry_workshop` | Bancadas, madeira, ferramentas, peças em construção, suportes e armazenamento. |
| `fishing_hut` | Redes, remos, barris, cestos, peixes, secagem e acesso ao cais. |
| `norse_shipyard` | Bancadas, suportes de casco, ferramentas, madeira, cordas, remos e rampa livre. |
| `norse_harbor` | Área aberta de carga, caixas, barris, redes, amarração, embarque e conexão entre cais e terra. |

## 9. Pirata

Priorize madeira, reboco, alvenaria, telhas cerâmicas, mobiliário colonial marítimo, barris, caixas, cordas, mapas, tecidos e lanternas. Diferencie residência, taverna, mansão do capitão e armazém pelo uso interno, e não apenas pela escala.

| ID | Layout e requisitos |
|---|---|
| `house_small` | Cama, mesa, banco, cozinha compacta, prateleira, iluminação e armazenamento. |
| `house_medium` | Convivência, cozinha, mesa e armazenamento; quartos, escada e varanda no pavimento superior quando existir. |
| `house_large` | Sala principal, refeições, cozinha, quartos, armazenamento, ambientes secundários, escadas e varanda. |
| `captains_tavern` | Térreo com salão, balcão, mesas, bancos, barris, cozinha e depósito; quartos de hospedagem, corredor e varanda no piso superior quando existente. |
| `cargo_warehouse` | Entrada de carga larga, corredor principal, pilhas organizadas de caixas e barris, sacos, redes, prateleiras, mesa administrativa e conexão ao cais. |
| `sailmakers_loft` | Bancadas compridas, tecido enrolado, velas, cordas, redes, ferramentas, reparação e armazenamento. |
| `covered_shipyard` | Casco em construção, andaimes, suportes, madeira, ferramentas, remos, polias e rampa livre. |
| `coastal_fort` | Entrada, pátio, quartéis, sala de comando, depósitos, suprimentos, escadas e acesso às muralhas/plataformas. |
| `captains_residence` | Recepção, escritório, mesa de navegação, mapas, reuniões, quartos, armazenamento, terraço e varanda. Mobiliário de prestígio. |
| `signal_tower` | Acesso vertical, plataforma, guarda-corpo, lanternas, suportes de bandeiras e armazenamento pequeno. |
| `harbor_square` | Espaço aberto de comércio: bancas, mercadorias, mesas, caixas, barris, toldos e circulação. |
| `ocean_sloop` | Convés, comando, cordas, armazenamento compacto e embarque. Não forçar cabine em casco pequeno. |
| `ocean_brigantine` | Convés, comando, escotilha, porão/carga e pequena cabine somente se o volume comportar. |
| `ocean_galleon` | Conveses, cabine do capitão, área de tripulação, porão, armazenamento, escadas e escotilhas, conforme o casco real. |

### Embarcações externas

Se Small Ships, Shippy Ships ou outro backend naval estiver integrado, preserve a implementação funcional. Detecte suas capacidades reais. Não coloque blocos estáticos dentro de entidades móveis; não assuma existência de conveses caminháveis, armazenamento extensível ou interiores customizáveis. Use apenas APIs verificadas. Quando o modelo não comportar interior, marque `NOT_APPLICABLE` com justificativa; aplique decoração apenas ao fallback estático ou à tecnologia que efetivamente a permita. Não implemente física naval nesta tarefa.

## 10. Planejador semântico reutilizável

Adapte a infraestrutura existente, evitando abstrações redundantes. Interfaces conceituais: `InteriorPlanner`, `RoomType`, `RoomTemplate`, `FurnitureModule`, `InteriorPalette`, `FurniturePlacementValidator`, `InteriorAccessibilityValidator`.

Cada módulo deve definir footprint, volume, orientação, suporte, blocos, espaço de circulação, posições de interação, POIs, restrições de altura e paleta. As variantes devem ser determinísticas pela seed e pela identidade da estrutura; não depender da ordem de iteração de mapas ou de RNG global.

Ordem de execução:
1. Determinar envelope interno e ambientes existentes.
2. Reservar entradas, circulação, escadas e zonas de interação.
3. Posicionar estrutura interna, divisórias e mobiliário principal.
4. Posicionar POIs e armazenamento, preservando capacidades.
5. Posicionar iluminação e decoração secundária.
6. Validar colisões, suporte, acesso e integridade; corrigir conflitos.

Exemplo conceitual de uma longhouse (não é planta obrigatória; ajuste ao tamanho real):

```text
                  ENTRADA
                     v
+-----------------------------------+
| dormir | guardar | dormir | guardar|
|        |         |        |        |
|======== circulação central =======|
|           fogueira segura         |
|======== circulação central =======|
| guardar| dormir  | guardar| dormir |
+-----------------------------------+
                SAÍDA (se prevista)
```

Para residências de múltiplos pavimentos, a escada e seu desembarque devem ser reservados antes dos móveis. Para oficinas, mantenha fluxo entrada -> bancada/POI -> armazenamento -> saída. Para pátios, mantenha o centro aberto e conecte todos os cômodos que dependam dele.

## 11. QA funcional e técnico

- Compile e execute os testes existentes. Adicione testes de validação dos módulos, ocupação, orientação, suporte e integridade do piso/teto; cubra as rotações horizontais e espelhamento quando suportado.
- Valide, no servidor e no cliente de desenvolvimento, os NPCs reais do mod chegando aos POIs e camas, interagindo com objetos, abrindo portas quando suportado, usando escadas e circulando entre ambientes. O jogador conseguir entrar não é prova de que um NPC consegue.
- Verifique portas, headroom, colisões de modelos parciais, guarda-corpos, acesso aos pavimentos, inventários, iluminação, incêndio, serialização, reload de chunks e persistência depois de salvar/reabrir. Não introduza processamento por tick desnecessário.
- Reexecute testes de worldgen do Prompt 1 nas seeds 713 e 2024 e em sementes adicionais pertinentes. Valide que interiores não alterem bounding boxes, acessos ao terreno ou fundações de forma indevida.
- Compare métricas de desempenho e capacidade antes/depois quando houver infraestrutura de benchmark. Não invente resultados. Se uma validação não puder ser executada, reporte `BLOCKED` com causa, comando tentado e evidência.

## 12. Capturas visuais obrigatórias

Use screenshots reais do Minecraft, não renders externos. Para cada edifício fechado, gere: vista da entrada, vista inversa, cantos principais, teto/estrutura, mobiliário, áreas funcionais, escadas, todos os pavimentos e ambientes relevantes. Para estruturas abertas, mostre sua organização funcional e seus acessos. Para barcos, capture somente os ambientes de fato existentes e suportados.

A câmera deve estar em espaço livre, sem clipping, com FOV/distância adequados, iluminação estabilizada e chunks carregados. Não remova telhados de estruturas reais para obter imagens; use uma cópia de teste para vistas de corte e plantas. Identifique frente pelo acesso real. Mantenha condições consistentes para antes/depois.

Gere uma prancha por civilização: nome e ID, exterior preservado, planta/corte interno quando possível, screenshots antes/depois, capacidade residencial, POIs e status de acessibilidade. Salve capturas individuais em pastas identificadas por civilização, ID e variante, e inclua um manifesto dos arquivos. Não marque interiores invisíveis ou não testados como aprovados.

## 13. Critérios de aceitação

| Critério | Peso qualitativo |
|---|---:|
| Funcionalidade e acessibilidade | 25% |
| Identidade cultural | 20% |
| Organização espacial | 20% |
| Mobiliário e decoração | 15% |
| Iluminação | 10% |
| Detalhes estruturais internos | 10% |

Use a avaliação como checklist qualitativo, não como uma métrica automática de similaridade. Falhas impeditivas: POI/cama inacessível, pavimento sem acesso, circulação obstruída, decoração flutuante, gaps involuntários, incêndio que destrói edifício, exterior aprovado significativamente alterado, regressão funcional ou deterioração relevante de desempenho. Ambientes vazios só são aceitáveis se a função exigir espaço livre. Estruturas sem interior, como praças, não são falhas.

## 14. Entrega final

- Inventário real de todas as estruturas e variantes, incluindo as seis civilizações.
- Interiores implementados, biblioteca de mobiliário e módulos reutilizáveis quando necessários.
- Relatório por ID com mudanças, função, POIs, capacidade, testes e status (`PASS`, `FAIL`, `BLOCKED`, `NOT_APPLICABLE`).
- Pranchas por civilização, capturas internas e plantas/cortes de teste, comparativos antes/depois.
- Resultados de testes, build Forge 1.20.1 e instruções reproduzíveis para validar o resultado.
- Registro de limitações, mudanças externas mínimas e regressões encontradas. Não declare conclusão com base apenas em compilação ou geração de screenshots.

Execute efetivamente o trabalho. Preserve a qualidade do rework externo e concentre-se em ambientes convincentes, culturalmente distintos e funcionalmente acessíveis aos NPCs.
