# LUNA LOW — Tribes of MCA 0.9.5-alpha.1 — compilar e verificar

Você recebeu **o ZIP completo 0.9.5**, não a 0.9.4. NÃO repleneje o projeto: implemente apenas as correções de compilação Forge que o build demonstrar. Usuário testará o gameplay completo no final. Economize tokens; não faça pesquisa ampla quando o erro revelar o método exato.

## Ambiente e limites fixos

Minecraft Java **1.20.1**, Forge **47.3.0**, Java **17**, mod ID `tribesofmca`. MCA Reborn 7.7.1-beta.5; Townstead 0.8.0; MCA Conversations 1.8.0 e MCA Kingdoms/Capitals opcionais conforme `mods.toml`. Sem Fabric ou NeoForge. Não modificar JARs de terceiros.

### Etapas exatas

1. Extraia o ZIP em pasta NOVA. Verifique `build.gradle`, `mods.toml` e `Verificar-JAR-Forge.py` identificando **0.9.5-alpha.1**. Confira que existem `CulturalProps.java`, `CulturalPropCatalog.java`, `FestivalPolicy.java` e `FestivalAttendanceTest.java`.
2. Execute `py -3 Testar-Nucleo-Multitribo.py` e `py -3 Verificar-Recursos.py`. Exigir **46 suítes PASS** e novo verificador de **6 modelos 3D JSON, 6 PNGs, 6 receitas, 12 traduções, 48 roupas, 18 NBT**. Testes não podem ser excluídos.
3. Em JDK17, execute `javac --release 17 -d build/syntax-tool tools/JavaSyntaxAudit.java` e `java -cp build/syntax-tool JavaSyntaxAudit .`: **89 fontes Java**. Este parser não substitui compilação Forge.
4. Rode `powershell -ExecutionPolicy Bypass -File .\Compilar-TribesOfMCA-Forge1201.ps1` ou `./gradlew.bat --no-daemon --stacktrace clean check build reobfJar *> BUILD-095.log`. Se falhar, leia **a primeira falha REAL do compilador**, corrija menor alteração e rerode todas as regressões. Se falhar por DNS, não invente BUILD SUCCESSFUL; entregue log.
5. Pontos de atenção: `CulturalProps.ITEMS.register` no mod event bus, `FMLJavaModLoadingContext.get().getModEventBus()` (API oficial Forge 1.20.1), `ServerLevel.sendParticles`, `ParticleTypes.HAPPY_VILLAGER`, `Mob.getNavigation().moveTo`, Brigadier `/tribes festival`, `WorldDynamics.setFestivalEnabled`, persistência opcional `festival*`. Corrigir somente types/mappings reais.
6. Não modificar as 48 roupas do MCA nem tornar os 6 itens armaduras; são **objetos 3D segurados/exibidos**. Nenhuma função ativa pode teletransportar aldeões ou carregar chunks. Festival exige OP, depósito existente, NPC adulto/ocioso, limite 24 e registros anti-replay.
7. Reobf e release gate: `py -3 Verificar-JAR-Forge.py --jar caminho_real_do_095.jar --out QA-095-JAR-GATE.json`. Conferir classes novas, models/textures/recipes, versões e SHA256. Sem gate PASS, não entregar JAR para instalar.
8. Entrega: JAR somente se compilado, fontes ZIP atualizadas, BUILD-095.log, SHA256, QA com PASS/FAIL/NOT_RUN. Não alegar renderização ou in-game tests executados sem logs da versão 0.9.5.

Leia `VISUAL_FESTIVAIS_095.md` e `CODEX_HANDOFF_095.md` para critérios detalhados. Não iniciar uma versão 1.0 automaticamente.
