# Codex / Luna Low — Tribes of MCA 0.9.3-alpha.1

**Objetivo:** compilar o código-fonte 0.9.3, corrigir incompatibilidades reais do Forge 1.20.1 e produzir um JAR JavaFML reobfuscado **somente se** o build e os gates passarem. Não inferir teste em jogo de suítes Java isoladas.

Parâmetros fixos: Minecraft Java 1.20.1, **Forge 47.3.0**, JDK **17**, modId `tribesofmca`, MCA Reborn `7.7.1-beta.5`, Townstead `0.8.0`. Integrações opcionais: MCA Conversations `1.8.0`, MCA Kingdoms `0.3.0`, MCA Capitals `1.3.7`, Fish of Thieves.

1. Ler `CHANGELOG_093.md`, `QA-STATUS.md`, `PORTING_BACKLOG.md`, `INTEGRACAO_CAPITALS_DIALOGO_091.md` e `PROTECAO_MUNDO_092.md`.
2. Executar `python Testar-Nucleo-Multitribo.py`: **42/42 suítes**. Executar `python Verificar-Recursos.py`: seis culturas, seis perfis, 48 roupas e 18 NBT. Executar o parser `tools/JavaSyntaxAudit.java` para **79 arquivos Java**.
3. Com JARs de referência locais executar `python Verificar-APIs-Kingdoms.py --kingdoms caminho/mcakingdoms-0.3.0.jar`, `python Verificar-Conversations-Native-092.py --jar caminho/mcaconversations-1.8.0.jar` e `python Verificar-APIs-MCA-Townstead.py` conforme o `--help` real.
4. No Windows com JDK 17, rodar `powershell -ExecutionPolicy Bypass -File .\Compilar-TribesOfMCA-Forge1201.ps1`. Alternativa: `.\gradlew.bat --no-daemon clean check build --stacktrace`. Se a dependência externa falhar por DNS, capturar logs; não tratar como bug do Java.
5. Corrigir **apenas erros concretos** de imports, mappings e assinaturas, especialmente `MinecraftServer.getResourceManager`, comandos Brigadier, `net.minecraft.world.entity.Entity`, `TownsteadAPI`, os eventos Forge, `KingdomsCivicActionBridge` e a reflexão do `DialogueResourceIndex`. Não apagar validações nem entidades.
6. **Não editar MCA Conversations, MCA Kingdoms, MCA Capitals ou Townstead**. As ações cívicas pertencem ao Kingdoms; o Tribes apenas as solicita após clique do jogador e `speakerContext` positivo. Não criar categorias nativas de GUI sem um registro público estável e confirmação real.
7. Rodar `python Verificar-JAR-Forge.py --jar <jar-real> --out QA-093-RELEASE-GATE.json`; exigir classes `CivicProfessionAlignment`, `KingdomsCivicActionBridge`, `NativeDialogueResourceProbe`, 6 culturas, 48 PNG, 18 NBT e versão 0.9.3. Verificar reobfuscação e SHA-256.
8. Entregar fontes corrigidas, build log e JAR **apenas se compilado**. Marcar `NOT_RUN` para quaisquer testes in-game não executados. O usuário realizará os testes manuais finais mais adiante.

**Requisitos para não regredir:** líderes/motins/diplomacia, Fish of Thieves, roupas, seis culturas, 18 projetos e estruturas, eventos, comércio virtual e físico `PENDING`, proteção fail-closed de claims. Nenhum save deve ativar automação nova implicitamente.
