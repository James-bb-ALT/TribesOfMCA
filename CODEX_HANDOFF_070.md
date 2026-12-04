# Handoff Codex — Tribes of MCA 0.7.0-alpha.1

## Objetivo

Produzir **um JAR JavaFML Forge 1.20.1-47.3.0 real e testável** a partir deste código-fonte, sem inventar classes de compatibilidade ou renomear JARs de dados. A compilação foi postergada pelo usuário até 0.7.0.

## Evidências já verificadas

- 27 suítes de Java 17; `CivicDevelopmentTest` (192 asserts) e `CivicSmallSettlementsTest` (38 asserts) novos.
- 18 templates de construções gzip-NBT verificados, 3 por cultura, com correspondência exata entre nomes de projeto Java e IDs dos NBTs.
- 6 culturas Townstead e 6 perfis de vila preservados.
- 48 texturas de roupas anteriores preservadas.
- Sintaxe parseada dos 48 arquivos Java, sem validação de símbolos Forge.
- Novo arquivo de save cívico NÃO foi criado: projeto e política usam `data/tribesofmca_politics_v1.properties` com campos `civicCommunities`, `cv.<UUID>.*` opcionais e retrocompatíveis.

## Ordem obrigatória

1. **JDK 17.** Executar `python Testar-Nucleo-Multitribo.py` e `python Verificar-Estruturas-070.py`.
2. Obter `gradlew` oficial Forge MDK 1.20.1-47.3.0, validando o SHA-1 do ZIP, ou aproveitar wrapper já fornecido pelo ambiente. Não mudar para Fabric/NeoForge.
3. Executar `./gradlew clean check build --stacktrace` (Windows: `./gradlew.bat clean check build --stacktrace`). Corrigir **erros reais de compilação ou runtime**, preservando interfaces públicas do CommunityLedger/CommunityStore e salvamento compatível.
4. Validar via `python Verificar-JAR-Forge.py --jar <jar_gerado>`; deve conter `@Mod`, as classes `CivicDevelopment`, 18 arquivos `.nbt`, 48 PNG e 6 culturas.
5. Colocar o JAR reobfuscado em um ambiente de teste com MCA 7.7.1-beta.5, Townstead 0.8.0, Forge >=47.3.0, sem duplicatas antigas; adicionar MCA Conversations/Kingdoms/Capitals/Fish of Thieves opcionalmente.
6. Iniciar **cliente e servidor dedicado**, testar `/tribes doctor`, `/tribes civic catalog`, `/tribes civic status`, `/tribes civic assign`, `/tribes civic project`. Testar em todas as seis culturas, capitão NPC, ausência de NPC próximo, oficiais e incompatibilidade de cultura. Verificar que não se alteram profissões MCA nem inventários.
7. Testar `/place template tribesofmca:civic/<culture>/<project>` em mundo de teste com OP. Confirmar dimensões, modelo, iluminação e ausência de crashes; não gerar em casas existentes.
8. Confirmar upgrades de saves 0.6.x e reinício após projetos concluídos: sem repetir recompensas nem duplicar NBTs ou relações políticas. Testar duas instâncias cliente no mesmo servidor para persistência e sincronização.
9. Entregar JAR, ZIP de fontes, log de build, resultado smoke test, SHA-256 e lista objetiva de pendências reais. Marcar cada validação como executada ou não executada; não transformar inspeção estática em gameplay test.

## Áreas que ainda exigem trabalho posterior

- MCA Conversations: completar diálogo nativo e eventos com escrita no ledger sem competir com sessões existentes.
- MCA Kingdoms/Capitals: integração de governança somente após verificar APIs realmente disponíveis na versão Forge instalada.
- Geração procedimental de estruturas em vilas, profissões reais MCA e itens de vestuário 3D.
- QA de comportamento de guardas e motins em jogo, migração de worlds reais e desempenho em modpack carregado.

## Ponto central

**Não criar um novo sistema de saves em arquivo separado para projetos.** Isso violaria a atomicidade entre conquista cívica, moral e evento político. Corrigir incompatibilidades sem perder o estado anterior ou aplicar recompensa duas vezes.
