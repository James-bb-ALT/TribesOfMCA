# Codex/Luna Low — 0.9.5-alpha.1

Objetivo: compilar o projeto existente no Forge 1.20.1/Forge 47.3.0/JDK17 e corrigir **somente erros concretos de build**. Não reimplementar políticas sociais nem refatorar culturas. O usuário fará QA visual/gameplay ao final.

1. Leia `VISUAL_FESTIVAIS_095.md`, `QA-STATUS.md`, `CODEX.md` e `CHANGELOG_095.md`.
2. Execute `python Testar-Nucleo-Multitribo.py`: **46 suítes**, incluindo `FestivalAttendanceTest` com **504 verificações** e `CulturalPropCatalogTest` com **26**.
3. Execute `python Verificar-Recursos.py`: 6 culturas, 6 perfis, 48 roupas, 18 NBT, 6 itens 3D, 6 PNG e 6 receitas.
4. Use JDK17 e `powershell -ExecutionPolicy Bypass -File .\Compilar-TribesOfMCA-Forge1201.ps1` (ou `gradlew.bat --no-daemon clean check build reobfJar`); capturar primeiro erro real.
5. Pontos de API Forge: `CulturalProps.ITEMS.register(FMLJavaModLoadingContext.get().getModEventBus())`, item `new Item.Properties().stacksTo(1)`, `ServerLevel.sendParticles`, `Mob.getNavigation().moveTo`, árvore Brigadier `festival`. Compare assinaturas com os mapeamentos official 1.20.1 e corrija o menor trecho.
6. Garantias: festivais desligados em saves 0.9.4, só com barril registrado e OP; participantes NPC adultos, carregados, ociosos e sem ordens; máximo 24/evento; participante recebe crédito apenas uma vez; save único `tribesofmca_politics_v1.properties`; nenhum chunkload.
7. Itens 3D são **cosméticos em mão/moldura**, NÃO armaduras, NÃO alterações de 48 roupas, NÃO NPC outfits automáticos. Não registrar IDs duplicados ou usar APIs Fabric.
8. Execute `python Verificar-JAR-Forge.py --jar <JAR_BINARIO_095> --out dist/QA-095-JAR-GATE.json`; confirmar `CulturalProps.class`, `FestivalPolicy.class`, 6 modelos/PNG/receitas, 48 roupas, 18 NBT e `mods.toml` 0.9.5.
9. Entregue JAR binário reobfuscado somente se compilação/gate passarem, fontes, log, SHA256 e testes com estados PASS/FAIL/NOT_RUN. Não renomear JAR da 0.9.4 como 0.9.5.
