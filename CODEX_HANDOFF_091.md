# Handoff 0.9.1-alpha.1 — Codex / Luna Low

## Objetivo fixo

Gerar o **primeiro JAR real Forge 1.20.1 da versão 0.9.1** sem reimplementar o projeto. Minecraft 1.20.1, Forge 47.3.0, JDK 17; MCA Reborn 7.7.1-beta.5 e Townstead 0.8.0; Kingdoms 0.3.0, Capitals 1.3.7 e Conversations 1.8.0 opcionais. O usuário fará QA manual amplo ao final.

## Etapas obrigatórias

1. Não usar JAR nem fontes 0.9.0 como base. Abrir esta pasta que contém `build.gradle`, `src`, `CODEX_HANDOFF_091.md`, `INTEGRACAO_CAPITALS_DIALOGO_091.md` e `QA-STATUS.md`.
2. Confirmar `java -version` / `javac -version` **17**; `python Testar-Nucleo-Multitribo.py` precisa passar **38/38** suítes; `python Verificar-Recursos.py` garante 6 culturas, 6 perfis, 48 PNG, 18 NBT e 18 temas em PT/EN.
3. `python Verificar-APIs-Capitals.py --capitals <mcacapitals-1.3.7.jar>` e `python Verificar-APIs-Kingdoms.py --kingdoms <mcakingdoms-0.3.0.jar>` (se disponíveis). Não confundir ABI verificada com gameplay.
4. `javac --release 17 -d build/syntax-tool tools/JavaSyntaxAudit.java` seguido de `java -cp build/syntax-tool JavaSyntaxAudit .` deve analisar **70 arquivos Java**. Sintaxe não equivale a símbolos Forge resolvidos.
5. Rodar `powershell -ExecutionPolicy Bypass -File .\Compilar-TribesOfMCA-Forge1201.ps1` (Windows) ou `./gradlew --no-daemon clean check build` e inspecionar **primeiro erro real** de API. Foco nos comandos `jurisdiction inspect`, `social topics` e `social topic`, nos `Component.translatable` e `ClickEvent`, além das APIs Forge 1.20.1. Não remover funcionalidades ou testes para “passar”.
6. Checar `Verificar-JAR-Forge.py --jar <JAR_REAL> --out QA-091-RELEASE-GATE.json`, conferindo as três classes novas, o mod `tribesofmca`, 6 culturas, 48 roupas, 18 estruturas NBT e versão 0.9.1. Reobfuscado, SHA256 e logs.
7. **Não modificar JAR de terceiros**. `CapitalJurisdictionReader` é estritamente read-only e não altera Capitais; temas culturais usam chat Tribes com gates sociais existentes, sem injetar opções na GUI de MCA Conversations. A integração nativa GUI ainda é `NOT_IMPLEMENTED`.
8. Entregar JAR somente se compilado + gate. Caso contrário, fontes corrigidas, logs/erro preciso, SHA256 e QA. Não inventar testes multiplayer ou in-game.

## Preservar

Seis culturas, 48 roupas, 18 estruturas, comércio real/virtual, construção com opt-in, consentimento bilateral, reservas PENDING, economia, motins, guardas, realeza externa autônoma. Não modificar esquema de save nem introduzir eventos fora de loaded chunks.
