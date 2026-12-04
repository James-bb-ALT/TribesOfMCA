# Codex — concluir Tribes of MCA 0.4.0-alpha.1, Forge 1.20.1

**Prioridade máxima:** produzir **JAR JavaFML REAL** com ForgeGradle 6 + JDK 17 e testar. Não transformar código não compilado em JAR data-only. Não omitir classes para a build passar. Usar MCA Reborn 7.7.1-beta.5 e Townstead 0.8.0 reais.

## Sequência obrigatória

1. `python Verificar-Recursos.py`; esperar PASS 6 culturas, 6 perfis, 48 PNGs, `0.4.0-alpha.1`.
2. `powershell -ExecutionPolicy Bypass -File .\Testar-Nucleo-Politico.ps1` (Windows), ou `javac --release 17 -d out src/main/java/dev/arandu/tribes/politics/*.java src/test/java/dev/arandu/tribes/politics/*.java` e execute as **9** classes `*Test` com `java -ea`. Esperar **308/308 assertions**.
3. `python Verificar-APIs-MCA-Townstead.py --mca <arquivo-real> --townstead <arquivo-real>`; classes Java/JAR com prefixo Forge verificadas, 8 contratos.
4. **Baixar FOT Forge 1.20.1** e conferir `fishofthieves:seapost` em `data/fishofthieves/worldgen/structure/seapost.json` e os marcadores de comerciantes de `SeapostPieces`, conforme `FISH_OF_THIEVES_1201.md`.
5. `powershell -ExecutionPolicy Bypass -File .\Compilar-TribesOfMCA-Forge1201.ps1` ou `./gradlew --no-daemon clean check build` em executor com internet. **Corrigir até compilar, incluindo** `FishOfThievesSeapostBridge.java`, `SeapostRegistry.java`, `McaCultureBridge.java` e todos os novos comandos. Não inventar métodos se mappings diferirem: ler assinaturas reais das dependências Forge 47.3.0.
6. Conferir dentro do JAR reobfuscado `dev/arandu/tribes/TribesOfMCA.class`, `dev/arandu/tribes/FishOfThievesSeapostBridge.class`, `dev/arandu/tribes/politics/SeapostRegistry.class`, `META-INF/mods.toml`, as 6 culturas, 6 perfis e 48 PNGs. Gerar `TribesOfMCA-0.4.0-alpha.1-Forge-1.20.1.jar` com SHA256.
7. Testar **cliente e servidor dedicado** em mundo backup com Fish of Thieves Forge 1.20.1, MCA, Townstead, MCA Mob Compat; seguir **todos** os casos `FISH_OF_THIEVES_1201.md`, inclusive `/locate structure fishofthieves:seapost`, `seapost status|scan|disable|enable`, confronto, restart, roupas, ordem, motim, OP e guardas. Não converter comerciantes originais nem gravar dados em outros mods.
8. Registrar evidências reais em `dist/qa-report.md`: ambiente, comandos, prints/logs, erros e resoluções; separar testes standalone de teste in-game.

## Correções de risco conhecidas

- `FishOfThievesSeapostBridge#scan`: Forge `StructureManager.getStructureWithPieceAt(BlockPos, ResourceKey<Structure>)`, `StructureStart#getChunkPos`, registro `mca:male_villager|female_villager` foram verificados em fonte/javap, mas falta compilação combinada.
- A estrutura FOT é **seapost**, não navio móvel. FOT cria aldeões vanilla FISHERMAN/LEATHERWORKER, não piratas MCA. O bridge somente acrescenta personagens MCA na estrutura real sem retirar comerciantes.
- `SeapostRegistry` permanece independente do arquivo `tribesofmca_politics_v1.properties`. Falha de load desabilita spawn e preserva o original. Confirmar IO/backup em Windows.
- `LivingDamageEvent` pode ser não cancelável; usar `setAmount(0)` no piso de dano e validar durante gameplay.
- MCA roupa/cultura para NPCs criados por código **não foi comprovada**. Não reportar como resolvido até verificar skins visíveis e sem duplicações em jogo.
- O Forge 47.3.0 é requerido. Nunca realizar upload/lançamento sem relatório de build e validação.

## Entrega esperada

JAR instalável somente se compile/build/reobf passarem, código-fonte da correção, relatório QA com diferenças, comandos testados, observação clara das pendências (MCA Conversations, Kingdoms/Capitals, estrutura de navios 3D e Fish of Thieves). Preservar saves antigos e os 69 arquivos de recursos existentes.
