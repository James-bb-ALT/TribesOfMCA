# Tribes of MCA 0.9.0-alpha.1 — automação autorizada de economia e construções

## Garantias (implementadas em fonte; ainda NÃO testadas no Forge)

- Todas as 6 culturas compartilham as regras. Não há alteração das roupas (48), culturas (6), perfis de vila (6), templates NBT (18), MCA Kingdoms/Capitals ou inventários de jogadores.
- Trocas de itens reais: estritamente **8 itens vanilla sem NBT por 8** entre dois barris explicitamente vinculados, na mesma dimensão, a até 48 blocos entre si. Simulação de inventário integral antes de modificar slots. Nenhuma moeda/mercadoria é criada.
- Somente duas comunidades **lideradas por NPCs** e cada uma com consentimento `autonomousTradeEnabled=true`, previamente habilitado por OP. A relação diplomática precisa de confiança >=35 e não pode ser rival. Ambas as comunidades devem estar em `CALM`, ter dois barris válidos e dois trabalhadores adultos MCA, carregados e ociosos a até 12 blocos de seus respectivos barris. Nunca carrega chunks nem aproxima NPCs à força.
- A cada 1.200 ticks o servidor tenta **até duas** operações automáticas, conforme os dados carregados. Cada par respeita cooldown de 12.000 ticks. Não faz catch-up quando a região está descarregada.
- Cada operação escreve `pendingPhysical=true` no arquivo político **ANTES** de trocar os itens. Só confirma depois de manipular os dois barris. Falha/crash pode deixar operação `PENDING`: **nunca refazer automaticamente ou limpar sem auditar os dois barris e o save**. Isso não representa atomicidade física entre os dois inventários e o arquivo de dados.
- `disable` permite desligar a automação mesmo com transação pendente; não apaga o registro. `enable` é rejeitado enquanto há pendência do depósito.
- Construções: OP registra um **local exato**, com a posição 6 blocos à frente, vinculado a `community_uuid` + `project_id`. Somente depois de o projeto cívico estar concluído, com líder válido, cultura correta, morador adulto carregado até 32 blocos, estrutura NBT válida, chão sólido e *todo* o volume vazio e carregado, o servidor pode colocar **uma** estrutura por varredura (1.200 ticks).
- A reserva `BUILD_RESERVED_AUTO` é gravada antes de modificar os blocos. Falha deixa `PENDING`, impedindo colocar a mesma estrutura novamente; inspeção manual obrigatória.
- OP pode cancelar um local **antes** da reserva. Depois de `PENDING` ou `PLACED`, o registro é imutável pelo comando de cancelamento.
- As verificações são de terreno (`isAir`, suporte sólido e chunk carregado). **Não implementam APIs de claims/WorldGuard/FTB Chunks**. Em servidores com proteção de terrenos, não habilitar construção automática até integrar as verificações de claims.

## Comandos 0.9.0 (após compilar)

```mcfunction
/tribes economy warehouse bind <community_uuid>
/tribes economy warehouse status
/tribes economy physical auto <community_uuid> enable
/tribes economy physical auto <community_uuid> disable
/tribes economy physical status
/tribes civic build site <community_uuid> <project_id>
/tribes civic build site cancel <community_uuid> <project_id>
/tribes doctor
```

Os comandos de autorização exigem OP nível 2. Para `warehouse bind`, aponte para um barril vanilla a menos de 6 blocos. Para `build site`, posicione-se em terreno aberto, olhando para o local desejado e com um morador da comunidade a até 32 blocos. A operação **não coloca blocos imediatamente**.

Para determinar `community_uuid`, consulte `/tribes culture inspect` próximo ao morador ou `/tribes crew inspect`. Para `project_id`, use `/tribes civic catalog` próximo à cultura.

## Como validar, apenas no fim do desenvolvimento (mundo de testes com backup)

1. Iniciar servidor com as seis culturas, verificar `/tribes doctor`. Nenhuma operação deve estar habilitada em um save antigo.
2. Vincular dois barris sem itens de jogadores; habilitar cada comunidade explicitamente e confirmar que uma só autorização **não** realiza troca.
3. Obter confiança >=35 sem rivalidade, colocar NPCs adultos perto de ambos os depósitos, abastecer itens aceitos, avançar o tempo e conferir conservação exata dos itens, cooldown, logs e estado `PENDING`/confirmado.
4. Simular falha depois da primeira gravação: reiniciar e conferir que o sistema não reexecuta a transação pendente. Inspecionar os barris manualmente.
5. Registrar um local para cada uma das seis culturas e completar um projeto. Validar template, terreno, chunk, idempotência e persistência depois de reiniciar.
6. Repetir com um local bloqueado e um chunk descarregado: não deve haver substituição de blocos nem carregamento forçado.
7. Repetir com MCA Conversations, Townstead, Fish of Thieves, Kingdoms e Capitals instalados em conjunto; nenhum governo/inventário de terceiro deve ser sobrescrito.

## Escopo e limitações

A execução automática é **local, condicionada a NPCs ativos e depósitos próximos**. Não cria caravanas, rotas entre dimensões ou vendedores. Eventos e pontos cívicos anteriores continuam independentes. A integração nativa da GUI MCA Conversations, escrita política em Kingdoms/Capitals, equipamentos 3D e testes de multiplayer/TPS permanecem pendentes.
