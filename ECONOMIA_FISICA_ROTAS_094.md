# Tribes of MCA 0.9.4-alpha.1 — fabricação física e corredores comerciais

## Estado

Implementado em fonte, não compilado contra ForgeGradle nem validado dentro do Minecraft. O último JAR com evidências de execução continua sendo o JAR 0.7.0 fornecido anteriormente. Esta fonte **não** autoriza distribuir esse JAR como 0.9.4.

### Produção física

- Produção e comércio são sistemas distintos dos pontos virtuais `FOOD/MATERIALS/KNOWLEDGE` existentes desde a 0.7. A produção não gera itens a partir de pontos virtuais.
- Apenas em um **barril vanilla** explicitamente vinculado a uma comunidade, por comando de OP. A comunidade precisa autorizar a produção com `enable` (padrão **OFF** para saves novos ou antigos).
- Um adulto MCA vivo, sem combate/ordem, com atividade cívica e uma das três especializações compatíveis deve estar presente e a <=12 blocos do depósito. O Townstead pode impedir o trabalho durante descanso/incapacidade.
- Três receitas vanilla de exemplo, com **ingredientes físicos consumidos**:
  - FOOD: 3 `minecraft:wheat` -> 1 `minecraft:bread`;
  - MATERIALS: 1 `minecraft:oak_log` -> 4 `minecraft:oak_planks`;
  - KNOWLEDGE: 3 `minecraft:sugar_cane` -> 3 `minecraft:paper`.
- O sistema faz snapshot de todos os slots, simula consumo e inserção, e só executa se houver espaço e ingredientes. Tags, itens personalizados e outros inventários são ignorados.
- 1 processamento por comunidade/6.000 ticks, máximo 3 por ciclo global de 1.200 ticks, sem processamento offline.
- `PENDING` + **receita esperada** gravados no save antes de qualquer modificação de slot. Crash/exceção deixa o estado bloqueado para inspeção manual. A confirmação grava o recibo e limpa `PENDING`; não há garantia de atomicidade entre arquivo `properties` e inventário Minecraft.
- Falha fechada se FTB Chunks, OPAC ou outro mod de claims conhecido estiver carregado e sem autorização validada.

**Comandos** (somente depois de build real, OP nível 2):

```mcfunction
/tribes economy warehouse bind <community_uuid>
/tribes economy production <community_uuid> enable
/tribes economy production <community_uuid> disable
/tribes economy production status
```

O comando de desligamento funciona mesmo durante uma produção pendente, mas **não apaga** a pendência. Não reutilizar o barril ou forçar produção antes da recuperação manual.

### Corredor comercial com mensageiro visível

- A 0.9.0 já permitia troca automática 8x8 com barris próximos (<=48 blocos). A 0.9.4 acrescenta um **corredor aprovado** para depósitos na mesma dimensão separados entre **24 e 128 blocos** e elevação <=12 blocos.
- Depósitos/culturas devem ter autorização bilateral de comércio automático, ambas as comunidades lideradas por NPC e confiança diplomática >=35.
- A geometria é uma sequência determinística de pontos com intervalos de ~16 blocos, calculada entre os dois barris. Não altera o terreno, não constrói estradas e **não chama chunkloading**.
- Um adulto MCA da primeira comunidade no par canônico é marcado como mensageiro. Somente o **mesmo UUID** pode avançar os checkpoints, andando pelo pathfinder vanilla. Combate, ordens, tarefas MCA e descanso interrompem o progresso; o jogador precisa manter os chunks carregados por meios normais.
- O mensageiro não carrega itens em seu inventário. **Os itens permanecem nos dois barris** até que o mensageiro chegue fisicamente ao destino, haja um trabalhador da outra comunidade próximo, **ambos os barris estejam carregados** e a troca 8x8 passe novamente por checagem de confiança, disponibilidade, espaço e `PENDING` antes da transferência de slots.
- O progresso e a identidade do mensageiro persistem no arquivo de política v1. Após a troca confirmada, o corredor é reinicializado para exigir uma viagem nova. Não há transferência entre dimensões nem passagem por áreas descarregadas.
- Proteções conhecidas de claims sem ponte validada continuam bloqueando a troca e a navegação assistida.

**Comandos** (OP):

```mcfunction
/tribes economy physical auto <community_uuid> enable
/tribes economy corridor register <first_uuid> <second_uuid>
/tribes economy corridor status
/tribes economy corridor cancel <first_uuid> <second_uuid>
```

A direção do trajeto é **canônica por UUID**, apresentada em `/tribes economy corridor status`; não corresponde necessariamente à ordem digitada. O cancelamento é bloqueado se houver uma troca física `PENDING`.

### Limites de compatibilidade

- Não existe ainda interface de caravanas, NPCs transportando mercadorias no inventário, rotas que atravessam dimensões ou viagens com chunks descarregados. O percurso em linha reta pode ser inviável em terrenos acidentados; o NPC para sem gerar rota alternativa artificial.
- Integrações com a GUI nativa MCA Conversations, escrita governamental Kingdoms/Capitals, claims autorizadas, equipamentos 3D e multiplayer permanecem pendentes. Nenhuma afirmação de funcionamento in-game pode vir dos testes Java isolados.
- O esquema de persistência continua `v1`; novos campos são opcionais e começam desativados, compatíveis com saves 0.9.3. Erros de estado/UUID/corrupção são rejeitados sem sobrescrever o original.

### QA final em mundo descartável

1. Checar seis culturas, autorizações OFF por padrão e integridade de saves antigos.
2. Vincular um barril por comunidade e testar cada receita com ingredientes exatos, barril cheio, item customizado e trabalhador em descanso.
3. Verificar que trabalho sem recursos reais **não** gera itens. Conferir saldos antes/depois e recibos.
4. Criar um par com confiança >=35, habilitar as duas comunidades e registrar um corredor 24–128 blocos; inspecionar etapas, UUID do mensageiro e saída do trajeto.
5. Seguir o mensageiro para manter os chunks carregados e verificar que a troca não ocorre antes da chegada. Reiniciar o mundo no meio e conferir persistência do progresso.
6. Forçar falha entre `PENDING` e escrita do inventário num mundo descartável e conferir que o sistema **não** repete a operação; recuperação manual obrigatória.
7. Repetir em cliente e servidor dedicado, com Townstead, MCA Conversations, Kingdoms, Capitals e mod de claims, verificando bloqueio e ausência de crashes. Não testar no mundo principal sem backup.
