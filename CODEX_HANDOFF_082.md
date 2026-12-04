# Handoff técnico 0.8.2 — Codex / Luna Low

Objetivo: compilar e integrar **Tribes of MCA 0.8.2-alpha.1** no Minecraft Forge 1.20.1 (Forge >=47.3.0, Java 17), **sem** supor gameplay validado. O usuário fará teste manual abrangente no fim do desenvolvimento.

## Ordem obrigatória, sem redefinir arquitetura

1. **Abrir exatamente esta árvore**, não projeto antigo 0.7/0.8.0/0.8.1. Ler `PHYSICAL_MARKET_082.md`, `QA-STATUS.md`, `CODEX.md`, `WorldDynamics.java`, `CommunityStore.java`, `PhysicalBarterAdapter.java`, `TribesOfMCA.java`.
2. Executar `python Testar-Nucleo-Multitribo.py`. Meta: **34 suítes**. Corrigir somente regressões demonstradas; não reduzir asserts nem excluir testes.
3. Executar `python Verificar-Recursos.py`; validar 6 culturas, 6 founding profiles, 48 roupas e 18 NBT. Rodar `tools/JavaSyntaxAudit.java` para Java 17. Sintaxe **não** equivale à tipagem Forge.
4. Compilar de verdade: `./gradlew --no-daemon clean check build` (Linux) ou `powershell -ExecutionPolicy Bypass -File .\Compilar-TribesOfMCA-Forge1201.ps1` (Windows, Java 17). Não produzir JAR só com `.json/.png`.
5. Corrigir **primeiro erro de compilação concreto**, em ordem, sem refatorar sistemas anteriores. Verificar em particular `BarrelBlockEntity`, `ItemStack.matches`, `BuiltInRegistries.ITEM`, `ServerPlayer.pick`, `BlockHitResult`, Brigadier economy tree, `Mob.getNavigation`, `hasChunkAt`, `ResourceLocation` e `StructureTemplate` nos mappings oficiais Forge 1.20.1. Corrigir assinaturas pelo compilador, não por especulação. Reiniciar `check` após cada alteração.
6. `python Verificar-JAR-Forge.py --jar <path>`: deve exigir `TribesOfMCA.class`, `WorldDynamics.class`, `PhysicalBarter.class`, `PhysicalBarterAdapter.class`, `WorksitePolicy.class`, 6 culturas, 48 PNG, 18 NBT e mods.toml 0.8.2.
7. Verificar que o JAR final está **reobfuscado** e contém `@Mod("tribesofmca")`; copiar apenas o JAR que passou no release gate. Salvar SHA-256, logs, fontes finais e `QA-STATUS.md` com `PASS`, `FAIL`, `NOT_RUN` explícitos.
8. Se o ambiente tiver Forge + runtime, executar smoke tests de carregamento cliente/servidor e registrar resultados. NÃO testar economia de itens em mundo real sem backup. **Não inventar** resultados in-game; o usuário fará QA final.

## Critérios essenciais de correção

- A 0.8.2 não pode mudar o funcionamento da troca de **pontos virtuais** da 0.8.0; física e virtual são sistemas distintos.
- A física só atua em barris opt-in de OP e commodities vanilla **sem NBT**; 8 por 8, sem emitir itens/moedas, sem inventários de jogadores/NPCs, sem carregamento de chunks.
- Validar **antes** de mutar: confiança >=35, não rival, 2 líderes ativos, mesmo mundo, barris próximos, espaço livre, estoque suficiente, cooldown 12.000 ticks, sem `PENDING` anterior.
- Salvar `PENDING` em `.properties` *antes* de trocar itens. `PhysicalBarterAdapter.plan` opera sobre cópias. Depois `apply`, confirmar e salvar. Se crash/exceção, **não auto-reexecutar**; deixar inspeção manual. Não remover o `PENDING` nem inventar atomicidade entre `.properties` e NBT dos baús.
- Comunidades das 6 culturas têm acesso simétrico ao mercado; identidade política, outros mods e save v1 existentes preservados.
- Profissões: navegação ociosa e opt-in somente, 200 ticks, 4–16 blocos, sem substituir AI normal, ordens, combate, chunkloading ou jobs Townstead.
- Eventos: 3 outcomes/cultura, cooldown 24.000 ticks de mundo ativo, +6 pontos virtual no máximo, `eventCount` e `lastEventKind` persistidos, nenhuma duplicação/offline catchup.
- Construções: preview **somente leitura**; `build` permanece OP e com reserva de segurança, sem prometer construção automática.

## Pendências que NÃO podem ser marcadas como resolvidas só com `check`

- Renderização e sincronização efetiva das 48 roupas em cliente.
- Movimento e IA real dos NPCs no modpack inteiro.
- Caixa de diálogo nativa MCA Conversations com novos tópicos (0.8.1 apenas observa respostas).
- Profissões MCA/Townstead nativas, inventários/rotas econômicas gerados por NPCs e construção autônoma com proteção de claims.
- Integração governamental de escrita com MCA Kingdoms/Capitals.
- Multiplayer, TPS, migração de saves reais, integridade em queda de energia.

Entregar arquivos: `TribesOfMCA-0.8.2-alpha.1-Forge-1.20.1.jar` (somente se verificado), fontes corrigidas ZIP, log de build, SHA256 e `QA-STATUS.md`. Se não conseguir compilar, entregar apenas fonte e o bloqueio exato. **Não renomear JAR 0.7.0 ou 0.8.1 para 0.8.2.**
