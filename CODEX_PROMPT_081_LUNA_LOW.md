# Codex / Luna Low — 0.8.1-alpha.1 (steering de baixo custo)

## Missão fechada
Produza o **primeiro JAR completo 0.8.1-alpha.1** de Tribes of MCA para **Minecraft Forge 1.20.1 / Forge 47.3.0 / Java 17** a partir do ZIP anexado. Não replaneje nem acrescente features fora do escopo. **O usuário fará os testes manuais finais, não agora.** A 0.7 compilada é apenas baseline: jamais renomeie seu JAR como 0.8.1.

## Critérios funcionais fixos
- Preservar 6 culturas, 6 perfis Townstead, 48 roupas, 18 estruturas NBT, 18 profissões cívicas e 18 projetos.
- Preservar WorldDynamics 0.8 (comércio cívico, eventos culturais, contato NPC, reservas de construção) e sistemas sociais anteriores.
- `NativeConversationReader` e `NativeConversationPolicy` devem **observar** a sessão nativa de MCA Conversations 1.8.0 e creditar no máximo um outcome por sequência, com cooldown persistente; não modificar o addon ou hearts MCA.
- `TownsteadWorkerBridge` só consulta empregos e necessidades do Townstead; se `collapsed == true`, suprimir a produção virtual Tribes daquele NPC. Não mudar profissão Townstead nem alocar trabalhos automaticamente no addon.
- `McaCultureBridge` deve usar residência ou `VillageManager.findNearestVillage(...,64)` sem alterar a vila original.
- Dependência opcional ausente ou ABI diferente: falha controlada sem crash nem aplicação de efeitos sociais falsos.
- Não tocar nos mods MCA, Townstead, Conversations, Fish of Thieves, Kingdoms ou Capitals; não modificar saves reais nem executar comandos in-game sem ambiente descartável.

## Ordem exata de execução
1. Extrair o ZIP e **ler somente** `CODEX_HANDOFF_081.md`, `INTEGRACAO_MCA_TOWNSTEAD_CONVERSATIONS_081.md`, `QA-STATUS.md`, `build.gradle`, `mods.toml` e as classes novas se houver erros. Evite ler todos os documentos legados.
2. Confirmar JDK 17: `java -version`, `javac -version`; versão do projeto 0.8.1-alpha.1. Não alterar o namespace `tribesofmca`.
3. Rodar `python Testar-Nucleo-Multitribo.py`: **31 suites**; depois `python Verificar-Recursos.py` e `python Verificar-Estruturas-070.py`.
4. Se os JARs estiverem disponíveis: `python Verificar-Conversations-ABI.py --jar "caminho\mcaconversations-1.8.0.jar" --require`; executar script `Verificar-APIs-MCA-Townstead.py` conforme argumentos aceitos (`--help`). Inspecionar assinatura com `javap`, não inventar API.
5. Compilar com `powershell -ExecutionPolicy Bypass -File .\Compilar-TribesOfMCA-Forge1201.ps1` (o script escolhe JDK 17, repõe wrapper quando necessário e executa Gradle `clean check build`). Alternativa: `.\gradlew.bat --no-daemon --stacktrace clean check build`.
6. Se compilação falhar, capturar **a primeira mensagem de erro completa** (nome da classe + linha + símbolo + causa), editar apenas os arquivos necessários, repetir compilação; após cada edição, repetir as 31 suites. Não fazer refatoração ampla nem suprimir `compileJava`/`reobfJar`.
7. Se houver `BUILD SUCCESSFUL`, localizar `build\libs\*.jar` (não `-sources`/`-dev`), rodar `python Verificar-JAR-Forge.py --jar <JAR>`, conferir mod `javafml`, classes de integração, texturas, NBT, e calcular SHA-256. Só então nomear `TribesOfMCA-0.8.1-alpha.1-Forge-1.20.1.jar`.
8. Documentar `QA-081.md` (PASS/FAIL/NOT_RUN), `BUILD-081.log`, `SHA256SUMS.txt`, resumo de diferenças e zip do fonte corrigido. **Não marcar in-game, multiplayer, TPS ou GUI nativa como PASS sem evidência real**.

## Erros e correções
- `HOME read-only`: nunca usar `$home` como variável PowerShell; script atual usa `$jdkCandidate`.
- `UnknownHostException` Gradle/Maven: registrar endpoint e DNS, interromper tentativas idênticas; usar cache Gradle/artefatos oficiais disponibilizados pelo usuário, não baixar de fontes desconhecidas.
- `cannot find symbol` Forge/Mojang: confirmar mappings **1.20.1 official** e assinaturas com JAR das dependências; corrigir a chamada mínima, não criar stub em `src/main`.
- `NoSuchMethodError` / reflexão: testar ABI exata, usar fail-closed. Nunca fazer reflection forçada em objetos MCA privados.
- `duplicate modId` / conflito: preservar somente um `tribesofmca`, não alterar MCA base.
- Falha em save: manter esquema anterior e testes de migração; não escrever sobre mundo do usuário.

## O que entregar
JAR 0.8.1 apenas após build e validação; ZIP integral de fontes; logs e hashes. Se não houver rede ou `BUILD SUCCESSFUL`, entregar os fontes e erro verificável, sem JAR falso. Relatar explicitamente que MCA Conversations 0.8.1 é integração **observacional, não GUI completa**, e que validação final in-game foi adiada pelo usuário.
