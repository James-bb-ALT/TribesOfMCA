# PROMPT DE EXECUÇÃO — LUNA LOW — TRIBES OF MCA 0.9.0-alpha.1

Você é o agente implementador e compilador. Recebeu o projeto **Tribes of MCA 0.9.0-alpha.1**. Trabalhe diretamente nele. Não faça um planejamento alternativo, não gere arquivos de demonstração nem reimplemente sistemas já presentes. Sua única tarefa é obter **um JAR Forge 1.20.1 reobfuscado** mantendo a 0.9.0 intacta, corrigindo exclusivamente erros comprovados.

## Ambiente fixo

- Windows x64; Minecraft Java 1.20.1; Minecraft Forge **47.3.0**; JDK **17**; mod ID `tribesofmca`.
- MCA Reborn `7.7.1-beta.5`, Townstead `0.8.0`, MCA Conversations `1.8.0` e Kingdoms `0.3.0` são dependências de runtime/integração opcional segundo o `mods.toml`.
- O usuário fará todos os testes manuais de gameplay e multiplayer no fim: **não afirmar que foram realizados**. Execute testes automatizados de código agora.
- Não subir nada para GitHub nem instalar modelos/softwares extras sem necessidade da compilação; economize tokens e alterações.

## Regras inegociáveis

1. Não trocar versões, loaders, mapeamentos ou modId; não converter Forge em Fabric.
2. Não excluir testes, fontes ou arquivos para conseguir build; não substituir o JAR com recursos apenas.
3. Não modificar inventários de jogadores/aldeões MCA, governos de MCA Kingdoms/Capitals, nem estruturas que já ocupam o mundo.
4. O comércio automático deve continuar **desligado em saves legados**, e exigir permissão OP, duas comunidades NPC, dois barris exclusivos e dois opt-ins independentes.
5. Preservar `PENDING` tanto para barganha física quanto para construção. **Nunca** repetir automaticamente operação pendente após crash.
6. Não gerar spawns ou carregar chunks à força. O algoritmo atua apenas onde há trabalhadores adultos e ociosos já carregados.
7. Limites: máximo **2** trocas reais por 1.200 ticks de servidor, **1** estrutura por 1.200 ticks, 8 por 8 itens vanilla sem NBT, confiança >=35, cooldown por par 12.000 ticks, distância entre barris <=48 blocos, trabalhadores a <=12 blocos de seus respectivos barris, trabalhadores para construção a <=32 blocos.
8. Conservar as seis culturas, seis perfis, 48 roupas e 18 templates NBT. Não associar os comportamentos dos Piratas a todas as culturas por engano.
9. Priorizar correções mínimas do primeiro erro **real** reportado pelo compilador. Não gerar planos extensos ou revisões especulativas.

## Procedimento determinístico

**Etapa 1 — Orientação (somente leitura).** Verificar que existem `build.gradle`, `gradlew.bat`, `src/main/java/dev/arandu/tribes/TribesOfMCA.java`, `src/main/java/dev/arandu/tribes/politics/WorldDynamics.java`, `CommunityStore.java`, `PhysicalBarterAdapter.java`, `AUTOMACAO_090.md`, `QA-STATUS.md`, `CODEX_HANDOFF_090.md`. Confirmar que `build.gradle` e `mods.toml` contêm `0.9.0-alpha.1`.

**Etapa 2 — Baseline isolado.** Rodar no diretório raiz:

```powershell
py -3 .\Testar-Nucleo-Multitribo.py
py -3 .\Verificar-Recursos.py
javac --release 17 -d build/syntax-tool tools/JavaSyntaxAudit.java
java -cp build/syntax-tool JavaSyntaxAudit .
```

Resultado esperado: **35 suítes PASS**, incluindo `AutonomousWorldTest` com **157** verificações; parser **64 arquivos Java**; seis culturas e 18 NBT. Se falhar, encontrar primeiro erro e corrigir só ele. Reexecutar esses comandos.

**Etapa 3 — JDK/ForgeGradle.** Verificar `java -version`, `javac -version` (17). Usar wrapper incluso. Não recriar `gradlew.bat` a menos que falte ou esteja comprovadamente corrompido.

**Etapa 4 — Build real.** Rodar:

```powershell
.\gradlew.bat --no-daemon --stacktrace clean check build reobfJar *> BUILD-090.log
```

Se houver incompatibilidade de JDK, Gradle ou API, localizar o primeiro erro concreto do `BUILD-090.log`. O código usa mappings **official 1.20.1**. Conferir as assinaturas com os JARs do ambiente, corrigindo a menor alteração possível. Não fazer tentativas de downloads de URL aleatória; manter repositórios oficiais.

**Etapa 5 — Pontos de compilação prioritários.** Inspecionar nesta ordem quando o compilador reclamar: (a) `TribesOfMCA.java` árvore Brigadier `economy physical auto` / `civic build site` e `cancel`; (b) `BlockPos`, `ServerLevel`, `StructureTemplate`, `StructurePlaceSettings`, `BarrelBlockEntity`, `Mob.getTarget()`, `ItemStack.matches`; (c) `CommunityStore` e serialização `autonomousTradeEnabled`/`buildSites`; (d) `WorldDynamics$BuildSite` e testes; (e) `Forge EventBus`, `TickEvent` e registry. Não alterar lógica do domínio se o erro for somente import/assinatura.

**Etapa 6 — Verificação do resultado.** Localizar JAR reobfuscado em `build/libs`; executar:

```powershell
py -3 .\Verificar-JAR-Forge.py --jar "<CAMINHO_REAL_DO_JAR>" --out QA-090-RELEASE-GATE.json
Get-FileHash "<CAMINHO_REAL_DO_JAR>" -Algorithm SHA256
```

Se falhar no release gate, o arquivo não deve ser chamado de JAR pronto. Exigir `.class` JavaFML, versão 0.9, seis culturas, 48 PNG, 18 NBT, `WorldDynamics$BuildSite.class`.

**Etapa 7 — Entregas.** Somente após PASS: disponibilizar `TribesOfMCA-0.9.0-alpha.1-Forge-1.20.1.jar`, código-fonte ZIP atualizado, SHA256, `BUILD-090.log` e `QA-STATUS.md` com resultados verificados. Se build não for possível, entregar fonte + log + erro preciso, **nunca renomear JAR antigo**.

## Critérios funcionais para QA final — não executar em mundo principal

- `/tribes doctor`: conferir auto-trades e sites, e zero `PENDING` inicial.
- Operador vincula dois barris e roda `/tribes economy physical auto <uuid> enable` para ambos. Somente após confiança >=35 e presença de trabalhadores NPC deve haver troca 8 por 8. Um único enable não basta.
- `/tribes economy physical auto <uuid> disable` deve funcionar como kill switch, inclusive com trade pendente, sem apagar a marca.
- `/tribes civic build site <uuid> <project_id>` registra posição, mas só coloca blocos quando projeto e terreno estiverem prontos. `/tribes civic build site cancel <uuid> <project_id>` funciona antes de reservar; falha quando já `PENDING`/`PLACED`.
- Após restart, nenhuma troca nem construção `PENDING` pode duplicar itens ou blocos. Backup do mundo é obrigatório.
- Repetir para as seis culturas e as demais integrações somente na etapa final de QA.

Documente explicitamente `NOT_RUN` para Forge runtime, multiplayer ou UI MCA Conversations quando não executados. Leia `AUTOMACAO_090.md` para os contratos completos; não invente conclusões.
