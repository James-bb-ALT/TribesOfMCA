# Porting backlog — Tribes of MCA 0.3.1-alpha.1

## Implementado em CÓDIGO e/ou validado por testes Java; Forge runtime não validado

- [x] Seis culturas Townstead, seis perfis de vila, 48 roupas originais e piratas.
- [x] Tripulação por vila MCA real; recrutamento, capitão NPC ou jogador, motim, sucessão e votos do núcleo.
- [x] Registro de rumores com UUID verificável, anti-spam, retentativa e memória limitada.
- [x] Provocações elegíveis com 15% de chance, cooldown de 120s, brigas de 12s, limite não letal de 25% do HP, exclusão de crianças MCA.
- [x] IA de aproximação e golpes de briga na fonte Forge; alvos dos outros mods preservados quando possível.
- [x] Diplomacia persistente por pares de comunidades: neutralidade, rivalidade, aliança bilateral, declaração de paz e incidentes entre tripulações.
- [x] `/tribes captain claim` com hearts *por jogador* via leitura da tabela de memórias MCA e recusa conservadora se falta entidade/dado.
- [x] Mundo schema 1 compatível com 0.2.8. `relations` ausente = nenhuma relação; `socialCooldownUntil` ausente = 0; brawls são transitórias.
- [x] No ciclo 0.2.9, seis suítes Java tinham 165 assertions aprovadas; no 0.3.0 são sete suítes / 197 assertions. APIs MCA verificadas por `javap`, mas reflexão simulada não é integração real.

## P0 — imediatamente para Codex (NÃO CONCLUÍDO)

- [ ] **Compilar ForgeGradle 6 com Forge 47.3.0 e JDK 17; corrigir Java mapeado, compilar `javafml`, executar `reobfJar`.**
- [ ] Testar loaded entity scope, AI goals MCA, `AgeState.ADULT`, `getVillagerBrain().getMemories()`, `getHearts()` no jogo.
- [ ] Testar `LivingDamageEvent` com armadura/absorção e outros listeners; verificar proteção real não letal e ausência de agressão permanente.
- [ ] Smoke test de carregamento em singleplayer e servidor dedicado com MCA 7.7.1-beta.5, Townstead 0.8.0, Kingdoms 0.3.0 e Capitals 1.3.7.
- [ ] Validar votação de claim, todas as entidades adultas carregadas, emoções e hearts de cada NPC corretos.
- [ ] QA perfis de vila, 48 texturas, mundos antigos e persistência anti-corrupção.
- [ ] Auditoria de controle de alvos de IA após logout/unloading, mudança de dimensão, morte e recarregamento do mundo.

## P1 — próximos sistemas

- [ ] Conversas e interações sociais com MCA Conversations, respeitando os comandos já disponíveis.
- [ ] Guardas piratas autônomos defendendo tripulação, brigas entre outras crews só por comportamento/hostilidade justificada.
- [ ] Comércio/profissão pirata e conversão automática dos **mobs originais** do Fish of Thieves, sem spawn invisível, gênero incorreto ou skin duplicada. (Identidade de navio por tags já iniciada em 0.3.1.)
- [ ] Compatibilidade formal MCA Kingdoms/Capitals (sem sobrescrever governos, aldeias ou memórias).
- [ ] Diálogos de motim/sucessão/alianças com UI e efeitos verificáveis.

## P2 — assets e estruturas

- [ ] Tricórnio, tapa-olho, faixa, bandeira, perna de pau, renderizadores 3D e equipamentos originais.
- [ ] Navio/docas/taverna com worldgen compatível com Townstead e mods de terreno.
- [ ] Perfomance/telemetria multi-jogador, servidores e distâncias maiores.

## NÃO FAZER

- Não declarar JAR de código pronto sem compilação ForgeGradle e prova de `@Mod` no JAR.
- Não forçar `mca:hearts` fictícios para autorizar claim.
- Não trocar dimensões por proximidade geográfica; não somar relacionamentos de jogadores diferentes.
- Não baixar bibliotecas Fabric 26.2 e misturá-las a Forge 1.20.1.
- Não alterar SavedData de Townstead, Kingdoms, Capitals ou MCA diretamente.

## 0.3.1-alpha.1 (acrescentado)

- [x] Guarda pirata reativo: cargo `GUARD`, alerta transitório por crew/dimensão, TTL 200 ticks, apenas ataque de monstros, sem sobrescrever AI de outros mods, testes Java puros.
- [x] Uma vila de piratas com >=3 membros ganha um guarda por seleção determinística; cargos de capitão e oficiais são preservados.
- [x] `/tribes officer guard` e `/tribes debug diagnostics` escritos na ponte Forge.
- [x] 32 testes de guarda adicionais; 197 no total. Auditoria binária MCA/Townstead de 8 classes com `javap`.
- [x] Pipeline GitHub Actions de compilação com ForgeGradle, SHA1 oficial do MDK, upload de JAR somente após compilação e inspeção.
- [ ] Validar o JAR real e comportamento dos guardas no jogo, com outros mods de combate, multiplayer e servidor dedicado.


## 0.3.1-alpha.1 — desenvolvido

- [x] Reconhecimento estrito de origens `pmca_origin_*` e dimensão; rejeição de tags conflitantes ou malformadas, sem agrupar navios por proximidade.
- [x] Tripulação NPC por origem de navio (`CommunityLedger.shipCrew`), com capitão, persistência, guarda automático (3+ NPCs) e convivência com comunidades MCA anteriores.
- [x] Comandos em **fonte** `/tribes ship inspect` e `/tribes ship register <ship_id>` (OP, falha reversível ao atribuir tags).
- [x] 53 novas verificações de origin/crew/save/integridade, 250 assertivas no total.
- [ ] Integrar **detecção automática de estrutura e spawn nativo** do Fish of Thieves usando o JAR Forge correto do mod e um contrato verificável. Tags do antigo Pirates, por si, não comprovam suporte automático FOT.
- [ ] Compilação real, testes in-game de navios, compatibilidade em mundos antigos.
