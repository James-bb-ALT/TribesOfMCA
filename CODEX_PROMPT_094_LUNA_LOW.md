# Codex/Luna Low — Tribes of MCA 0.9.4-alpha.1

Objetivo: compilar a fonte 0.9.4 no Forge 1.20.1/47.3.0/JDK17 e corrigir **somente** erros reais. Não iniciar testes manuais no mundo do usuário (ele testará no final). Use o código atual, não repleneje ou renomeie um JAR antigo.

1. Confirmar JDK 17, `build.gradle`, `mods.toml`, `gradle/wrapper`, ID `tribesofmca` e versão `0.9.4-alpha.1`.
2. `python Testar-Nucleo-Multitribo.py` deve terminar com **44 suítes PASS**. As novas `PhysicalProductionTest` (127 verificações) e `TradeCorridorTest` (55 verificações) não podem ser ignoradas.
3. `python Verificar-Recursos.py`; 6 culturas, 6 perfis, 48 texturas de vestuário e 18 estruturas NBT. Rodar auditor de sintaxe Java 17 (84 arquivos); isso **não** prova compilação Forge.
4. Rodar `powershell -ExecutionPolicy Bypass -File .\Compilar-TribesOfMCA-Forge1201.ps1` no Windows ou `./gradlew --no-daemon --stacktrace clean check build reobfJar`. Se falhar, ler a primeira causa real em vez de refatorar sistemas sem motivo.
5. Verificar tipagem Forge nos novos métodos `PhysicalProductionAdapter.plan/apply`, `BlockPos`, `ServerLevel`, `Mob.getNavigation`, `BuiltInRegistries.ITEM`, `ItemStack.matches`, além da árvore de comandos Brigadier e classes `WorldDynamics`, `TradeCorridor`. Corrigir assinaturas com referência ao Forge 1.20.1 real, preservando proteções.
6. Confirmar que nenhum produto físico é gerado sem a remoção dos ingredientes vanilla do **mesmo barril**, que só trabalhadores elegíveis dentro de 12 blocos produzem e que a produção é OFF por padrão. `PENDING` + receita são gravados antes de alterar slots, e a falha não pode ser repetida automaticamente.
7. Confirmar que corredor só é autorizado por OP, possui os dois opt-ins NPC-led, dimensão idêntica, raio 24–128, checkpoint carregado e mesmo UUID de mensageiro; a distância >48 só libera a troca após mensageiro alcançar destino, com os dois barris carregados. Não mover itens pela estrada nem criar chunk tickets.
8. Conferir `Verificar-JAR-Forge.py` PASS contra o JAR **real** reobfuscado, com `PhysicalProductionAdapter.class`, `TradeCorridor$Route.class`, recursos e `META-INF/mods.toml`. Entregar hash SHA256 do JAR.
9. Se não houver dependências ForgeGradle/JDK17, registrar bloqueio de build e entregar só fontes/logs. Não inventar runtime, TPS, multiplayer ou validação da GUI de MCA Conversations.

Entregáveis: `TribesOfMCA-0.9.4-alpha.1-Forge-1.20.1.jar` **somente após** build e gate PASS; ZIP de fontes corrigidas; logs; `QA-STATUS.md`; SHA-256.
