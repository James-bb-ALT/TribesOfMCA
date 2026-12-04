# Handoff Codex / Luna Low — Tribes of MCA 0.9.2-alpha.1

**Objetivo:** compilar um JAR Forge **real** da 0.9.2 sem enfraquecer os mecanismos de proteção. Minecraft 1.20.1, Forge 47.3.0, JDK 17, MCA Reborn 7.7.1-beta.5, Townstead 0.8.0. MCA Conversations 1.8.0, MCA Kingdoms 0.3.0 e MCA Capitals 1.3.7 são integrações opcionais verificadas estaticamente.

## Sequência concreta

1. Leia `PROTECAO_MUNDO_092.md`, `CHANGELOG_092.md`, `QA-STATUS.md`, `build.gradle`. Trate os handoffs históricos como arquivo, não como novo escopo.
2. Execute `python Testar-Nucleo-Multitribo.py`: **39/39 suítes**, incluindo `ConstructionProtectionPolicyTest`. `python Verificar-Recursos.py`: 6 culturas, 6 founding profiles, 48 roupas, 18 NBT.
3. Execute os verificadores de API com os **JARs reais** quando disponíveis; `Verificar-Conversations-Native-092.py --jar <mcaconversations-1.8.0.jar>` valida 6 perguntas/18 respostas em `extras/`, não que apareçam na GUI.
4. Compile `tools/JavaSyntaxAudit.java` com JDK 17 e analise as fontes; depois `./gradlew --no-daemon clean check build --stacktrace` (Windows: `gradlew.bat`). Se o wrapper precisar baixar o Gradle e não houver internet, pare após registrar o erro; não recrie JAR falso.
5. Para erros de Forge 1.20.1, inspecione as assinaturas efetivas de `net.minecraftforge.fml.ModList`, `ServerLevel.getSharedSpawnPos`, `ServerLevel.getWorldBorder`, `WorldBorder.isWithinBounds(BlockPos)`, `BlockState.isSolid`, `Level.OVERWORLD` e `BlockPos` na instalação real. Corrija a menor alteração possível, preserve guardas de chunks e claims.
6. Compile/reobfusque; valide o JAR com `python Verificar-JAR-Forge.py --jar <jar-real>` (obrigatório `ConstructionProtectionPolicy.class` + `ConstructionWorldGuard.class`, metadados 0.9.2, 6 culturas, 48 PNG e 18 NBT); salve SHA-256 e logs.
7. Se houver ambiente de teste isolado, smoke test cliente/servidor e comandos; usuário fará o QA manual completo no final. Marque `NOT_RUN` para qualquer teste in-game não executado. Não instalar o preview nativo experimental por padrão.

## Não negociar

- **Nunca** sobrescrever claims de outros mods. Sem bridge verificada, bloqueio é proposital e deve aparecer no diagnóstico; sem escape de administrador para ignorar claims.
- Nenhuma mutação de bloco ou inventário antes de salvar `PENDING` onde aplicável. Após falha, revisão manual do mundo/save em vez de replay.
- Não alterar os JARs de MCA, Townstead, Conversations, Kingdoms ou Capitals. Não mudar o formato de save, a autoridade externa nem as seis culturas.
- Não promover protótipos JSON do diretório `extras/` automaticamente para `src/main/resources`. Só integrar a GUI quando houver entrada nativa e gating confirmados com logs e ensaio em jogo.
- Não substituir um JAR 0.7/0.9.1 por um arquivo renomeado 0.9.2.

## Entregar

JAR 0.9.2 reobfuscado **apenas se** build + release gate passarem; código-fonte ZIP, logs de build e QA, SHA-256. Se bloqueado, fonte e diagnóstico sem alegar gameplay aprovado.
