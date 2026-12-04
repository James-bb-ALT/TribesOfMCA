# Codex — finalizar Tribes of MCA 0.6.2 sem resultados fictícios

Objetivo: resolver todos os bloqueios P0 e P1 documentados em `RELEASE_GATE_062.md`, preservando a compatibilidade retroativa com saves `schema=1` e as seis culturas. Só depois implementar P2 e promover versão estável. Não gerar `lowcodefml` no lugar do JavaFML real.

## Execução

1. Abrir este projeto completo e conferir `build.gradle` com Java 17, Forge 1.20.1-47.3.0, `modId=tribesofmca`, MCA 7.7.1-beta.5, Townstead 0.8.0.
2. Executar `python Testar-Nucleo-Multitribo.py`; deve descobrir automaticamente 19 suítes. Em seguida `javac --release 17 -d build/syntax-tool tools/JavaSyntaxAudit.java` e `java -cp build/syntax-tool JavaSyntaxAudit .`.
3. Executar `./gradlew --no-daemon clean check build` e `reobfJar`. Corrigir erro real de Forge/mappings sem remover módulos ou testes.
4. Executar `python Verificar-JAR-Forge.py --jar build/libs/NOME_DO_ARQUIVO.jar`. Aceitar somente `.class` do Forge real + `META-INF/mods.toml` JavaFML; não empacotar arquivos Java como se fossem classes executáveis.
5. Instalar JAR em Forge dedicado e cliente, testar os casos `VALIDACAO_REAL_062.md` e registrar logs, comandos e screenshots.
6. Incorporar diálogos na **UI nativa** do MCA Conversations 1.8.0 usando APIs/recursos compatíveis verificados (o menu de chat da 0.6.2 é fallback, não deve ser confundido com integração nativa); preservar as entradas de outros addons.
7. Validar MCA Kingdoms 0.3.0 read-only e investigar MCA Capitals 1.3.7; jamais escrever dados de governo/território de outros mods sem API pública e testes.
8. Validar Fish of Thieves 1.20.1, sem conversão indevida dos comerciantes vanilla; garantir roupa e classe social corretas; reconciliar saves após crash.
9. Testar multiplayer, performance e compatibilidade de goal selectors. Só marcar conclusão após prova reproduzível.

## Alterações novas desta base

- `src/main/java/dev/arandu/tribes/politics/WardrobeCatalog.java` — catálogo seguro de roupas das seis culturas.
- `src/main/java/dev/arandu/tribes/McaOutfitBridge.java` — aplica apenas roupa reconhecida e não bloqueada; diagnóstico `registeredCount`.
- `src/main/java/dev/arandu/tribes/TribesOfMCA.java` — `/tribes wardrobe status|apply a|b`, `/tribes social menu|choose` com proteção por UUID, permissão e linha de visão.
- `src/main/java/dev/arandu/tribes/politics/CommunityStore.java` — flags estritas e UUIDs sem duplicatas.
- `src/test/java/dev/arandu/tribes/politics/{WardrobeRegressionTest,SocialTargetPolicyTest,PersistenceStressTest,PersistenceIntegrityTest}.java` — 4 suítes novas.
- `tools/JavaSyntaxAudit.java` e `Verificar-JAR-Forge.py` — inspeções estáticas, sem simular runtime.

## IMPORTANTE

Não alegar que compilação Forge ou validação em jogo passou porque o parser Java ou os testes de domínio passaram. Produzir relatório com tabelas **PASSOU / FALHOU / NÃO EXECUTADO**, logs e SHA256 do JAR quando realmente compilado.
