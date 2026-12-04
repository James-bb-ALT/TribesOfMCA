# Prompt Codex — Luna Low — Tribes of MCA 0.9.1-alpha.1

Execute **a compilação e auditoria de compatibilidade desta fonte 0.9.1**. Leia `CODEX_HANDOFF_091.md`, `INTEGRACAO_CAPITALS_DIALOGO_091.md` e `QA-STATUS.md`. Não redesenhe o mod, não gere nova arquitetura e não implemente propostas de roadmap fora da 0.9.1. Minimizar custo de tokens: um erro real → menor correção → repetir teste.

**Alvo imutável:** Minecraft 1.20.1, Forge 47.3.0, Java 17, MCA 7.7.1-beta.5, Townstead 0.8.0. Kingdoms 0.3.0, Capitals 1.3.7, Conversations 1.8.0 opcionais. Mod ID `tribesofmca`.

1. Na raiz, executar `python Testar-Nucleo-Multitribo.py` (38 suítes), `python Verificar-Recursos.py` (6 culturas/48 PNG/18 NBT/18 tópicos PT/EN), `python Verificar-APIs-Capitals.py --capitals <caminho_real_jar>` e `python Verificar-APIs-Kingdoms.py --kingdoms <caminho_real_jar>`.
2. Java syntax audit: `javac --release 17 -d build/syntax-tool tools/JavaSyntaxAudit.java`; `java -cp build/syntax-tool JavaSyntaxAudit .` (70 arquivos).
3. `powershell -ExecutionPolicy Bypass -File .\Compilar-TribesOfMCA-Forge1201.ps1` no Windows com JDK 17, ou `./gradlew --no-daemon --stacktrace clean check build`. **Corrigir somente erros específicos observados no log**. Atenção a `Component.translatable`, `ClickEvent`, Brigadier `social topic`/`jurisdiction inspect`, `CapitalJurisdictionReader` e `CulturalDialogueCatalog`.
4. Não criar chamadas setters de MCA Kingdoms/Capitals. `CapitalManager.getCapitalForResident` e getters `CapitalRecord` são públicos e read-only; verificadores registram ABI, não runtime.
5. As escolhas culturais usam os comandos sociais já autenticados, **não a GUI nativa do MCA Conversations**. Nunca alterar o JAR Conversations para injetar conteúdo. Se não existir API comprovada de extensão da GUI, manter como pendência.
6. Verificar `Verificar-JAR-Forge.py --jar <jar-gerado> --out QA-091-RELEASE-GATE.json`; reobf, classes Java, metadata 0.9.1, 6 culturas, 48 roupas e 18 estruturas. SHA-256 do JAR real. Não renomear um JAR 0.9.0 como 0.9.1.
7. Entregar JAR somente se `build` e gate forem `PASS`, ZIP de fontes, log e relatório QA; do contrário informar o primeiro erro real e entregar o fonte, sem inventar sucesso de gameplay/multiplayer. Não subir GitHub sem pedido.

**Conservar:** saves, soberania Kingdoms/Capitals, 6 culturas, roupas, motins, guardas, diplomacia, pontos cívicos e comércio de barris, construção com `PENDING` e todos os testes anteriores. O usuário fará gameplay QA somente no final.
