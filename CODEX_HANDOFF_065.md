# Handoff Codex — Tribes of MCA 0.6.5-alpha.1

## Objetivo obrigatório

Compilar, corrigir e testar o JAR Forge 1.20.1 completo; não gerar lowcodefml/data-only como substituto. Priorize a primeira compilação real antes de implementar mais sistemas. Use **Java 17, Forge 47.3.0, MCA Reborn 7.7.1-beta.5, Townstead 0.8.0**, além de MCA Conversations 1.8.0, MCA Kingdoms 0.3.0 e MCA Capitals 1.3.7 para QA de opcionais.

## Execução sem análise redundante

1. `python Testar-Nucleo-Multitribo.py` — deve executar todas as 25 suítes.
2. `python Verificar-APIs-MCA-Townstead.py --mca <JAR_MCA> --townstead <JAR_TOWNSTEAD>` e `python Verificar-APIs-Kingdoms.py --kingdoms <JAR_KINGDOMS>`.
3. `python Verificar-Conversations-ABI.py --jar <JAR_MCAV_CONVERSATIONS> --require`.
4. `powershell -ExecutionPolicy Bypass -File .\Compilar-TribesOfMCA-Forge1201.ps1` ou `./gradlew --no-daemon clean check build` em ambiente com ForgeGradle disponível. `check` deve executar todas as suítes de domínio por descoberta dinâmica.
5. `python Verificar-JAR-Forge.py --jar <JAR_REOBF>` — deve passar com `0.6.5-alpha.1`, `TribesOfMCA.class`, `OptionalConversationGuard.class`, seis culturas e 48 PNGs.
6. Iniciar cliente e servidor dedicados com dependências reais. Executar `/tribes doctor`, todas as interações sociais, teste de conversa concorrente, seapost, NPC de cada cultura, guarda/motim, salvar e reabrir; repetir com dois jogadores.
7. Registrar build-log, caminho e SHA-256 do JAR instalável, resultados de QA in-game e crashes. Corrigir código/mapas de eventos conforme erros reais, mantendo testes regressivos.

## Segurança e limites

- A 0.6.5 adiciona **coexistência com sessões de MCA Conversations**, não altera sua GUI. Se a API não responder, bloquear a escrita no ledger em vez de ignorar erro.
- Não editar dados políticos ou governos internos de MCA Kingdoms/Capitals sem API e ownership explícitos.
- Não sobrescrever aparências bloqueadas por jogadores ou Townstead.
- Preservar formato de save e as seis culturas; o Fish of Thieves continua opcional.
- Falha de compilação, ausência de cliente ou falta de QA multiplayer = **NÃO APROVAR RELEASE**. Registre o bloqueio objetivamente.
