# Tribes of MCA 0.8.2-alpha.1 — mercado físico e eventos (Forge 1.20.1)

**Escopo:** código-fonte implementado, regressões Java 17 aprovadas; integração Forge ainda não compilada/testada nesta versão. O último JAR com evidências de execução é o 0.7.0 do usuário; **não** instalá-lo como 0.8.2.

## Mercado de itens físicos (separado dos pontos cívicos)

- Comércios anteriores da 0.8.0 continuam trocando pontos `FOOD / MATERIALS / KNOWLEDGE` virtualmente.
- Novo mercado físico troca **8 itens por 8 itens** entre **dois barris vanilla**, **sem emitir moeda nem gerar itens**.
- Lista restrita de mercadorias vanilla sem NBT, sem nome personalizado: `minecraft:wheat`, `minecraft:cobblestone`, `minecraft:paper`. Outros itens permanecem intocados.
- A cotação requer estoques complementares (um depósito exporta commodity que o outro possui em quantidade inferior por pelo menos oito unidades, e vice-versa), inventários com espaço para receber, duas comunidades com líderes ativos em fase `CALM`, relação prévia com confiança >= 35 e sem rivalidade.
- A operação manual exige OP nível 2. Os dois barris devem estar carregados na **mesma dimensão**, a até 48 blocos do operador e a até 48 blocos um do outro. Nunca carrega chunks nem converte inventários do MCA/vanilla ou de outros mods.
- Cooldown independente de 12.000 ticks por par; salva-se no mesmo arquivo político v1, com novos campos **opcionais** para manter migração desde 0.8.1.
- **Registro de segurança:** `PENDING` é persistido *antes* de escrever qualquer slot; a troca real é simulada sobre cópias de **todos os slots** de ambos os barris, com rejeição de alterações entre simulação e commit. Após a atualização, o registro passa a confirmado. Se houver crash no meio, o par permanece `PENDING` e **não há repetição automática**. O administrador deve comparar os dois inventários e o arquivo de dados antes de qualquer recuperação manual.
- Não há atomicidade transacional entre o salvamento do mundo Minecraft e um arquivo `.properties` externo. Em caso de erro durante a gravação, pode ser necessário recuperar manualmente. A proteção `PENDING` prioriza **não duplicar** itens em detrimento de retomar a operação automaticamente.

### Comandos (disponíveis apenas se o JAR 0.8.2 compilar e carregar)

```mcfunction
/tribes economy status
/tribes economy warehouse bind <community_uuid>
/tribes economy warehouse status
/tribes economy physical status
/tribes economy physical trade <first_uuid> <second_uuid>
```

`warehouse bind` usa o **barril vanilla para o qual o OP estiver olhando** em até 6 blocos. Um barril nunca poderá pertencer a mais de uma comunidade. Uma comunidade com troca pendente não pode mudar seu depósito. **Não coloque itens insubstituíveis nos barris de teste.**

### Operação segura de teste

1. Faça cópia do mundo. Crie duas comunidades de culturas diferentes, com líderes ativos, e realize intercâmbio diplomático bilateral até atingir confiança >=35.
2. Posicione dois barris separados, acessíveis e próximos, e associe um a cada UUID com `warehouse bind`.
3. Coloque pelo menos 8 `wheat` no barril A e 8 `cobblestone` no B. Deixe espaço livre para recebimento.
4. Confira `/tribes economy physical status` e execute `/tribes economy physical trade <A> <B>` como OP. Deve haver exatamente 8 itens a menos em A de trigo e 8 a mais em B, com o inverso para pedra.
5. Teste cooldown, desconexão/restart e inspeção de `PENDING` **apenas em mundo descartável**. Nunca reexecute manualmente uma troca que falhou até conferir o estado físico dos dois barris.

## Atividade observável dos moradores

- Quando um OP associa um barril à comunidade, adultos MCA elegíveis, com profissão cívica atribuída, sem combate, sem ordem explícita e com navegação ociosa podem **visitar** esse depósito se estiverem entre quatro e dezesseis blocos dele.
- O comportamento é **opt-in**, é analisado no máximo a cada 200 ticks, nunca forçará chunks, não sobrescreve tarefas/ordens ativas e não modifica a profissão Townstead/MCA. O destino pode ser imediatamente substituído por uma tarefa do MCA; precisa de validação de gameplay.
- Não gera recursos Minecraft físicos nem altera os estoques do barril por simples presença dos trabalhadores; a produção cívica anterior continua virtual e separada.

## 18 resultados comunitários

- Cada uma das 6 culturas dispõe agora de **3 eventos diferentes** (18 combinações), alternados a cada dia ativo da comunidade. O primeiro encontro apenas agenda o primeiro evento.
- Comunidades descarregadas **não acumulam dias em atraso**. Um evento dá no máximo 6 pontos virtuais culturais e até 1 ponto de moral a membros vivos, respeitando limite de 0–100.
- Quando algum estoque virtual da comunidade estiver abaixo de 20, o evento pode ter o sufixo `_RELIEF`, reduzindo também em 1 o ressentimento; o recurso recebido não muda de tipo para preservar o equilíbrio anterior.
- `eventCount` e `lastEventKind` opcionais no save mantêm os resultados após reinício e rejeitam valores inválidos.
- Não existe ainda festa visual, GUI de escolha ou participação individual no evento: essas extensões pertencem a uma iteração posterior.

## Construções físicas

- Foram preservados os 18 NBT e o mecanismo 0.8.0 de reserva durável `PENDING` seguida de `PLACED`, sob comando OP. **Não há geração automática de prédios**.
- Novo `/tribes civic build preview <project_id>` verifica template, dimensões, projeto concluído, presença de morador, chunks carregados, piso sólido e volume vazio **sem alterar blocos ou saves**.
- A colocação real permanece `/tribes civic build <project_id>`; não é compatível ainda com proteção de terreno/claims dos servidores. Exige backup. Não chamar essas verificações de prova de construção automática.

## Garantias e limites

- Mantidos: 6 culturas, 6 perfis de vila, 48 roupas, 18 modelos NBT, diplomacia/motins, Townstead e MCA Conversations da 0.8.1.
- Novos classes: `PhysicalBarter`, `WorksitePolicy`, `PhysicalBarterAdapter`; persistência opcional em `CommunityStore` e `WorldDynamics`.
- Testes: `PhysicalBarterTest`, `WorksitePolicyTest`, `WorldEventVarietyTest` (além das regressões anteriores).
- **Não validado:** ForgeGradle/reobf 0.8.2, aplicação de slots reais em servidor, proteção contra plugins de claims, comportamento visual dos trabalhadores, eventos in-game, multiplayer, perdas de energia entre saves.
