# Tribes of MCA 0.8.0 — mundo vivo (Forge 1.20.1)

## Design de engenharia

Status: código-fonte implementado; domínio Java 17 testado; integração Forge e gameplay da 0.8.0 AINDA SEM BUILD/QA. A 0.7.0 é o último JAR compilado com evidências fornecidas pelo usuário. A 0.8.0 não altera o sistema de governo, a IA nativa do MCA nem os dados internos de Kingdoms/Capitals.

### 1. Economia e comércio bilateral

O sistema de 0.7 produz FOOD, MATERIALS e KNOWLEDGE como **pontos cívicos virtuais**, não itens Minecraft. A 0.8.0 permite comércio entre duas comunidades reais, somente quando:

- Cada comunidade possui líder ativo, está em `CALM` e tem estado cívico com estoque disponível.
- Existe relação diplomática com confiança >= 35 e sem rivalidade. Acordo não é gerado pelo comércio; a aprovação prévia ocorre via intercâmbio cultural bilateral ou aproximação entre **dois líderes NPC**.
- Dois moradores adultos carregados e elegíveis estiverem em dimensão idêntica e até 24 blocos. Sem chunkloading e sem simulação de comerciantes offline.
- Uma comunidade tem ao menos 20 unidades e excedente relativo de >=16 de um recurso; a outra tem excedente de outro recurso.
- A operação transfere **8 unidades de cada direção**, conservando os totais e respeitando o limite de 500 por estoque. Sem troca unilateral, sem compras com itens reais, sem duplicação ou câmbio monetário.
- Um par não pode repetir a troca antes de 12.000 ticks. O cooldown é persistente.

Comandos após compilar: `/tribes economy status`, `/tribes economy trade <community_uuid>`. A troca automática NPC–NPC ou com acordo válido ocorre nas verificações periódicas próximas aos jogadores. A troca manual exige que o jogador seja líder e esteja perto de representantes de ambas as comunidades.

### 2. Diplomacia emergente entre líderes NPC

Somente encontros fisicamente verificados por membros de **duas comunidades NPC de culturas diferentes**, sem conflito e sem registro recente de agressão, podem aumentar confiança em 5 pontos a cada 6.000 ticks. Limite de 35, sem criar aliança artificial. O mecanismo `evaluateNpcAgreements` da 0.6.1 pode então propor e responder a tratados. Um líder jogador não tem consentimento presumido. Kingdoms e Capitals permanecem autoridades independentes.

### 3. Eventos culturais com efeitos reais

Cada cultura recebe um evento por dia de jogo **ativo** (24.000 ticks): Nordic `ASSEMBLY`, Guarani `COLLECTIVE_WORK`, Maya `OBSERVATION`, Hausa `MARKET_DAY`, Haudenosaunee `COUNCIL`, Pirates `PROVISION_CHECK`. Um evento credita até 6 pontos virtuais de um recurso cultural e acrescenta até 1 de moral aos membros vivos. Eventos não ocorrem em comunidades descarregadas e não acumulam produção offline; o primeiro encontro só agenda o próximo evento. O último evento é persistido junto com os dados políticos.

Essa associação de eventos é **gameplay fictício**. Não representa uma afirmação etnográfica.

### 4. Construção física vinculada ao projeto cívico

Estruturas da versão 0.7 são 18 modelos NBT já existentes. A 0.8 adiciona colocação física controlada por `/tribes civic build <project_id>` (OP nível 2 e capitão da comunidade), após a conclusão do projeto. `/tribes civic build status` mostra estado da reserva.

Verificações: template existe e tem dimensão limitada; área inteira carregada, vazia e com piso sólido; ao menos um morador da própria comunidade próximo; mundo na mesma dimensão do jogador. **Não há construção automática e o comando não deve ser usado em mundo sem backup.** Outros sistemas de proteção de terreno de servidores não foram integrados à verificação, portanto somente operadores devem usar o comando.

O arquivo de save registra uma reserva `PENDING` **antes** de mudar blocos; depois de placement confirma `PLACED`. Em caso de crash/retorno falso, `PENDING` fica bloqueado para evitar gerar a mesma estrutura duas vezes. **Não repetir o comando**: inspeção e recuperação manual são necessárias. É uma proteção contra duplicidade, não uma transação atômica entre blocos e arquivo.

### 5. Persistência e compatibilidade

Os campos `wdSettlements`, `wd.*` e `wdPairs`, `wp.*` são opcionais e ficam no mesmo `tribesofmca_politics_v1.properties` que política, relações e estados cívicos. O schema continua `1`, preservando leitura de saves 0.7. A leitura rejeita UUIDs duplicados, estados órfãos, IDs inconsistentes, tempos negativos, dimensão inválida e projetos não concluídos. O arquivo de origem não é sobrescrito em falha.

Limites: até 5.000 estados de comunidade, 10.000 pares de contato/comércio, no máximo três builds por comunidade; até oito pares processados por ciclo e 48 comunidades observadas no batch de comércio. Sem movimentação de itens físicos, sem persistir entidades vivas diretamente, sem forçar chunks.

## Testes

`WorldDynamicsTest` cobre seis culturas, eventos e cooldown, ausência de produção offline, trade com consentimento e conservação de recursos, spam, NPC contact, recusa a líder jogador, builds pendentes e duplicação, reload, corrupção de campos, lista de pares duplicada e compatibilidade com saves simulados da 0.7.

`python Testar-Nucleo-Multitribo.py`: 28 suítes, incluindo as 27 anteriores e a nova. A análise de sintaxe usa `tools/JavaSyntaxAudit.java`. A árvore Forge `TribesOfMCA.java` requer ForgeGradle para checagem de tipos; parser de sintaxe não é suficiente.

## Aceitação in-game (adiada pelo usuário)

- Testar `/tribes economy status` e `/tribes economy trade` com comunidades próximas, confiança 35+ e estoques complementares.
- Monitorar NPC-NPC por vários dias, inclusive intervalos sem jogadores/chunks.
- Confirmar 6 eventos culturais distintos, ganho de moral sem duplicação após restart.
- Concluir projeto cívico; usar `civic build status` e `civic build` numa área totalmente vazia; inspecionar colisões, rotação, luz e bloco suporte.
- Interromper entre reserva e placement num mundo descartável para validar estado `PENDING`.
- Multiplayer, permissões OP, locks de roupas, navegação, IA de guardas, Kingdoms/Capitals/Conversations e migração de saves reais.

Não afirmar esses testes como PASS sem logs da 0.8.0.
