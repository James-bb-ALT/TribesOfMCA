# Handoff Codex — Tribes of MCA 0.6.4-alpha.1

Alvo exato: Minecraft **1.20.1**, Forge **47.3.0**, Java **17**, MCA Reborn **7.7.1-beta.5**, Townstead **0.8.0**. Compatibilidade opcional: Fish of Thieves 1.20.1, MCA Conversations 1.8.0, MCA Kingdoms 0.3.0, MCA Capitals 1.3.7.

1. Execute `python3 Testar-Nucleo-Multitribo.py`, exigindo **24 suítes**; compare `QA-RUN-064.txt`.
2. Execute `javac --release 17 -d build/syntax-tool tools/JavaSyntaxAudit.java` e `java -cp build/syntax-tool JavaSyntaxAudit .` (só sintaxe).
3. Execute `python3 Verificar-APIs-MCA-Townstead.py --mca <mca.jar> --townstead <townstead.jar>` e `python3 Verificar-APIs-Kingdoms.py --kingdoms <kingdoms.jar>`.
4. **Obrigatório:** obter Forge MDK 1.20.1-47.3.0, verificar SHA-1, instalar wrapper e executar `./gradlew --no-daemon --stacktrace clean check build`; corrigir os erros reais de compilação e mapeamento sem suprimir funcionalidades. No Windows há `Compilar-TribesOfMCA-Forge1201.ps1`.
5. Exigir `reobfJar`, `META-INF/mods.toml`, modId `tribesofmca`, versão `0.6.4-alpha.1`, classes `dev.arandu.tribes.TribesOfMCA`, `politics.CultureIdentityPolicy`, `politics.ReleaseDoctor`; executar `Verificar-JAR-Forge.py` no binário real. **Não empacotar classes Java SE como JAR jogável.**
6. Smoke test **in-game**: `/tribes doctor`, `/tribes culture list`, `/tribes wardrobe status`, `/tribes seapost status`, as seis culturas, portos verdadeiros, capacitação NPC, troca de roupas, motins, salvamento e restart. Inspecionar `latest.log`.
7. MCA Conversations: não sobrescrever os catálogos globais do outro mod. Exigir API pública de callbacks comprovada, ou manter o chat separado e documentar a pendência.
8. Testar cliente, servidor dedicado e pelo menos dois jogadores. Submeter `QA-RUNTIME-RESULTS.md` com PASS/FAIL/NOT RUN e evidências reais, além do JAR apenas se o build aprovar.

**Não chamar a versão de estável enquanto qualquer bloqueador P0 estiver aberto.**
