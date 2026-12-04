# Codex — entregar build real Tribes of MCA 0.3.1-alpha.1, Forge 1.20.1

## Objetivo prioritário: JAR funcional, não novas funcionalidades

Compilar o projeto Forge 47.3.0 com JDK 17, gerar JAR real `javafml`/`reobfJar`, e provar que inicia com MCA Reborn 7.7.1-beta.5 e Townstead 0.8.0. Não informar sucesso com testes Java standalone nem fabricar JAR data-only. Preserve `src/main/resources` e suas 6 culturas, 6 perfis, 48 PNGs.

## O que fazer

1. `python Verificar-Recursos.py` — precisa passar.
2. `powershell -ExecutionPolicy Bypass -File .\Testar-Nucleo-Politico.ps1` (Windows) ou compile com `javac --release 17` as classes de `politics/*.java` e todas as `src/test/java/.../*.java`, executando as **8 suítes (250 asserts)**.
3. A partir dos JARs reais da instalação: `python Verificar-APIs-MCA-Townstead.py --mca <jar> --townstead <jar>`; confirme que a classe MCA Forge tem prefixo `forge.net.conczin.mca` e que Townstead possui `CultureAssignment.recorded/ofVillage/ensure`.
4. `powershell -ExecutionPolicy Bypass -File .\Compilar-TribesOfMCA-Forge1201.ps1`, ou publique o projeto para usar a workflow `.github/workflows/forge-1201-build.yml` em Actions com JDK 17. Capturar logs. Corrigir erro por erro de ForgeGradle até `clean check build` e `reobfJar` passarem, nunca omitir classes para forçar sucesso.
5. Verificar JAR (não data-only): `dev/arandu/tribes/TribesOfMCA.class`, `GuardThreatTracker.class`, `ShipOrigin.class`, `META-INF/mods.toml` JavaFML, 6 culturas, 6 perfis e 48 roupas. Empacotar `dist/TribesOfMCA-0.3.1-alpha.1-Forge-1.20.1.jar`.
6. Testar em cliente e servidor dedicado isolados; abrir cópia de um mundo, rodar `/townstead debug village "tribesofmca:pirates_village" 8`, `/tribes debug diagnostics`, `/tribes crew village`, `/tribes crew roster`.
7. Testar `/tribes officer guard`: monstro ataca um pirata da mesma crew → guarda reage em até 10 s (raio <=16 blocos); monstro fora do alcance, atacante jogador, outro NPC/crew, outro mundo e alvo preexistente de mod não ativam defesa indevida. Monstro morto/ausente não é perseguido. Checar memory lifecycle e restart.
8. Testar brigas, motins, morte e sucessão (não letal em 25%), voting hearts >=40 e diplomacia em cópia de mundo; documentar o que passou e o que falhou. Não gerar navios ou estruturas sem suporte real.
9. Persistência: teste schema 1 0.2.9, sem sobrescrever salvamento corrompido; role GUARD deve sobreviver restart; alertas de guarda devem desaparecer.
10. Entregar `dist/qa-report.md` com data, comandos, ambiente, logs, erros corrigidos; não declarar runtime QA que não foi executado.

## Pendências intencionais

- MCA Conversations: diálogos interativos; precisa mapear APIs reais dos JARs.
- Fish of Thieves: navio/crew/guardas autônomos; não foi portado.
- MCA Kingdoms/Capitals: tratados/governos sem substituir SavedData de terceiros.
- Aparências 3D: tricórnio, tapa-olho, faixas, armaduras e bandeiras.

Consultar `PORTING_BACKLOG.md`, `MIGRATION_MATRIX.md` e `QA-STATUS.md` para matriz de escopo.


## Requisitos 0.3.1 — compatibilidade Fish of Thieves

1. Executar `ShipCrewsTest` com as outras **7** suítes, total **250** assertions. A workflow já exige as classes `ShipOrigin.class` e `GuardThreatTracker.class` no JAR real.
2. Confirmar no ambiente Forge que `Entity.getTags`, `addTag`, `removeTag`, `ServerLevel.dimension().location()` e `StringArgumentType.word` têm assinaturas apropriadas. Não omitir a ponte `McaCultureBridge` nem o comando de registro.
3. Validar no jogo `/tribes ship register <id>` com dois NPCs MCA piratas, `/tribes ship inspect`, salvamento, segundo navio, guarda com 3 tripulantes e sobrevivência a restart.
4. Se o usuário fornecer **Fish of Thieves Forge 1.20.1 JAR**, auditar entidade, estrutura, tags e hooks de spawn; criar integração NATIVA com opt-in/config, sem assumir que `pmca_origin_*` será aplicado pelo FOT automaticamente. Não converter todos os piratas próximos a navios.
5. Em mundos de 0.3.0, preservar tripulações de vila e membros registrados; não remapear/migrar sem opt-in e backup. SavedData de Kingdoms/Capitals/Townstead intocados.
6. Não enviar um JAR `lowcodefml` disfarçado de código JavaFML. Exigir `@Mod`, build reobfuscado, arquivo SHA256 e smoke test de inicialização.
