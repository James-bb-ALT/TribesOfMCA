# CODEX — handoff para compilar e validar 0.6.3-alpha.1

Alvo exato: Minecraft 1.20.1, Forge **47.3.0**, JDK **17**, MCA Reborn **7.7.1-beta.5**, Townstead **0.8.0**. Fish of Thieves, MCA Conversations 1.8.0, MCA Kingdoms 0.3.0 e MCA Capitals 1.3.7 são opcionais/compatibilidade; não adicione dependência obrigatória desnecessária.

## Passos obrigatórios, sem simular resultados

1. Rodar `python Testar-Nucleo-Multitribo.py`, `javac --release 17 -d build/syntax-tool tools/JavaSyntaxAudit.java` e `java -cp build/syntax-tool JavaSyntaxAudit .`; **21** suítes devem passar.
2. Executar `python Verificar-APIs-MCA-Townstead.py --mca <caminho JAR MCA> --townstead <caminho JAR Townstead> --output qa-api-contract.json`.
3. Com acesso à rede, obter o wrapper oficial de Forge 47.3.0 pelo script `Compilar-TribesOfMCA-Forge1201.ps1` ou workflow; executar `./gradlew --no-daemon --stacktrace clean check build`. Corrigir erros REAIS de resolução/mapeamento, preservando a lógica e os assets. Não criar JAR artificial só com classes Java SE.
4. Executar `python Verificar-JAR-Forge.py --jar <JAR_COMPILADO>` e conferir `reobfJar` e `mods.toml` versão `0.6.3-alpha.1`. Publicar um único artefato testável.
5. Executar os testes de `VALIDACAO_REAL_062.md`, mais: (a) promover um pirata do Fish of Thieves a guarda/imediato e verificar atualização de roupa; (b) personalizar manualmente o uniforme de outro NPC, confirmar que a nova rotina não altera a roupa; (c) migrar save da 0.6.2 e reiniciar servidor; (d) testar conflitos de guarda/motim nas seis culturas com MCA + outros mods.
6. Se estiver integrando a UI nativa do MCA Conversations, usar um adaptador oficial/extensível comprovado, não substituir catálogos globais, sobrescrever scripts do mod alheio ou fingir que comandos chat integram a GUI.
7. Verificar compatibilidade política Kingdoms/Capitals consultando suas APIs reais, sem escrever estado de monarquia/território sem contrato público e consenso do usuário.
8. Produzir `QA-RUNTIME-RESULTS.md` com cliente/servidor/multiplayer e logs; marcar cada bloco PASS/FAIL/NOT RUN com evidências.

## Critérios de bloqueio

Não liberar estável se a compilação JavaFML, os testes básicos no jogo, a persistência de mundo real e a aparência MCA não tiverem passado. Os testes Java SE, `javap` e os catálogos JSON **não** substituem isso.
