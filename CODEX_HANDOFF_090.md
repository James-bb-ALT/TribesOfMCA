# Handoff 0.9.0-alpha.1 — Codex / Luna Low

## Contexto imutável

Minecraft Java **1.20.1**, Forge **47.3.0**, JDK **17**, MCA Reborn **7.7.1-beta.5**, Townstead **0.8.0**; MCA Conversations 1.8.0, Kingdoms 0.3.0, Capitals 1.3.7 e Fish of Thieves são opcionais em seus pontos de integração. Cultura e modId: `tribesofmca`. O usuário fará o QA manual amplo apenas ao final.

## Ordem obrigatória

1. Abrir **somente este pacote 0.9.0**, não renomear JARs de versões anteriores. Ler `AUTOMACAO_090.md`, `CHANGELOG_090.md`, `QA-STATUS.md` e `PORTING_BACKLOG.md`.
2. Executar `python Testar-Nucleo-Multitribo.py` ou `py -3 Testar-Nucleo-Multitribo.py`: **35/35** suítes. Não excluir testes para fazer o build passar.
3. Executar `python Verificar-Recursos.py`; 6 culturas, 6 perfis, 48 PNG, 18 NBT. Validar sintaxe: `javac --release 17 -d build/syntax-tool tools/JavaSyntaxAudit.java` e `java -cp build/syntax-tool JavaSyntaxAudit .`.
4. Compilar de verdade em Windows com `powershell -ExecutionPolicy Bypass -File .\\Compilar-TribesOfMCA-Forge1201.ps1` (Java 17) OU `\\gradlew.bat --no-daemon clean check build reobfJar` em PowerShell. Capturar primeiro erro útil, corrigir apenas o arquivo/método afetado e reexecutar build + testes.
5. Inspecionar especialmente `TribesOfMCA.java`: Brigadier `/tribes economy physical auto` e `/tribes civic build site`; `ServerLevel`, `BlockPos`, `StructureTemplate`, `BarrelBlockEntity`, `ItemStack.matches`, `Mob.getTarget` e assinaturas Forge 1.20.1. Validar tipos pelo compilador; o parser local **não** fez isso.
6. Verificar `CommunityStore.java` e `WorldDynamics.java`: opt-ins padrão `false`, 18 locais culturais, aprovação bilateral, `PENDING` escrito antes de tocar nos slots ou blocos, cooldown e impedimento de replay. Não remover a marca para forçar teste.
7. Rodar `python Verificar-JAR-Forge.py --jar <caminho-real-do-jar> --out dist/QA-090-RELEASE-GATE.json`. Confirmar reobfuscação, metadata `0.9.0-alpha.1` e presença de `WorldDynamics$BuildSite.class`.
8. Entregar JAR real apenas se o build e o release gate passarem. Anexar fontes corrigidas, log de build, SHA-256, relatórios `PASS/FAIL/NOT_RUN`, e registrar smoke tests executados — não presumir QA completo.

## Segurança e escopo

- **NÃO alterar governos externos ou inventários de aldeões/jogadores**, e não remover o requisito OP para autorizar comércio/construção.
- **NÃO** criar jobs de chunkloading, teletransporte, NPCs artificiais, estradas ou dados de `worldgen` não pedidos.
- Auto barter: até **2 trades/1200 ticks**, quantidade 8+8, barris a <=48 blocos, trabalhadores adultos a <=12 blocos de cada barril, mesma dimensão, two-sided opt-in, NPC-led, confiança >=35, cooldown 12000, saves `PENDING`/confirmado.
- Auto build: até **1 template/1200 ticks**, somente site aprovado por OP com projeto completo; trabalhador a <=32 blocos, área vazia/solo sólido/chunks carregados. Não suporta APIs de claims de terceiros. Nunca reexecutar `PENDING`.
- Não alterar IDs de culturas, JAR base MCA/Townstead, formato de save v1 ou APIs de outras versões de Minecraft.
- Documentar como **PENDENTE** GUI MCA Conversations nativa, Kingdoms/Capitals escrita, claims, multiplayer e QA visual.

## Entregáveis

`TribesOfMCA-0.9.0-alpha.1-Forge-1.20.1.jar` (se compilado e verificado), fontes corrigidas ZIP, `SHA256.txt`, `BUILD-090.log`, `QA-STATUS.md` com evidências; não usar JAR de dados como equivalente.
