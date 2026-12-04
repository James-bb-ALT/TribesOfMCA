# Codex / Luna Low — BUILD FINAL da 0.8.0-alpha.1 (Forge 1.20.1)

Você recebeu o ZIP `TribesOfMCA-0.8.0-alpha.1-Fontes-Completas-Forge1201.zip`. Sua tarefa é compilá-lo, **não redesenvolver os sistemas**. O usuário vai executar os testes manuais finais depois. O JAR 0.7 que estava no pacote Windows64 é apenas referência, nunca renomeie como 0.8.

## Parâmetros congelados

- Minecraft Java 1.20.1; Forge 47.3.0; Java/JDK **17**; ForgeGradle 6.
- MCA Reborn 7.7.1-beta.5; Townstead 0.8.0; Fish of Thieves, MCA Conversations 1.8.0, Kingdoms 0.3.0 e Capitals 1.3.7 são opcionais.
- Mod ID **tribesofmca** e `javafml`. Seis culturas, seis founding profiles, 48 PNG, 18 NBT. Não mudar nomes/IDs de dados salvos.
- Código 0.8 novo: `src/main/java/dev/arandu/tribes/politics/WorldDynamics.java`, atualizações de `CommunityLedger`, `CivicDevelopment`, `CommunityStore` e `TribesOfMCA.java`; testes `WorldDynamicsTest`.
- Substituir o JAR 0.7 na pasta `mods` por JAR 0.8 **somente após build e gate PASS**. Não instalar ambos.

## Sequência EXATA

1. Extraia em pasta nova; abra terminal na raiz do projeto (deve conter `build.gradle`). Não navegue nas pastas `dist/` como se fossem o código atual: são logs históricos da 0.7.
2. Execute `java -version` e `javac -version`, selecione **JDK 17**, não 21/22. Confira `gradle/wrapper/gradle-wrapper.jar` e `gradlew.bat`.
3. Execute `python Testar-Nucleo-Multitribo.py` e confirme **28/28 suítes**. Se falhar, corrija só a falha apontada e execute novamente.
4. Execute `python Verificar-Recursos.py` e `python Verificar-Estruturas-070.py`: requisitos de 6 culturas, 6 perfis, 48 skins e 18 estruturas.
5. Execute `powershell -ExecutionPolicy Bypass -File .\Compilar-TribesOfMCA-Forge1201.ps1` (sem `-NoRunTests`). Este script seleciona JDK 17, roda Gradle e o gate de JAR. Alternativamente `.\gradlew.bat --no-daemon clean check build --stacktrace`.
6. Se `compileJava` falhar, atue no **primeiro erro**, não mude arquitetura. Inspecione a assinatura concreta na dependência Forge 1.20.1: atenção a `ServerLevel.getStructureManager()`, `StructureTemplate.placeInWorld`, `.getBlockState(...).isSolid()` e `src/main/java/dev/arandu/tribes/TribesOfMCA.java`.
7. Recompile, rerode as suítes e execute `python Verificar-JAR-Forge.py --jar CAMINHO_DO_JAR` para confirmar `WorldDynamics.class`, a classe @Mod e todos os recursos. `reobfJar` precisa ter executado. Preserve hashes.
8. Verifique `mods.toml` `version="0.8.0-alpha.1"`; não confunda com versão 0.7.
9. **Não rode testes manuais em mundos do usuário agora.** O usuário fará isso ao final. Registre `NOT_RUN` para teste de vestuário visual, construção em mundo real, IA, multiplayer, TPS e Kingdoms/Capitals.
10. Entregue na mesma execução: `TribesOfMCA-0.8.0-alpha.1-Forge-1.20.1.jar` se compilado, fontes corrigidas ZIP, `BUILD-080.log`, `QA-080.md` e SHA-256; se não compilar, entregue fontes+logs e nunca invente JAR.

## Restrições que não podem ser violadas

- `WorldDynamics.trade` move **pontos cívicos** em duas direções, sem criar/deletar itens de inventário e sem superar stock 500; exige trust >=35 e cooldown 12000.
- `WorldDynamics.contact` só para líderes NPC de culturas diferentes com encontro carregado e validado (mesma dimensão, 24 blocos), cooldown 6000. Não forjar consentimento de capitão jogador nem escrever em Kingdoms/Capitals.
- Eventos de cada cultura são uma vez por 24000 ticks ativos, sem backfill offline.
- `civic build` deve ser OP/manual, somente com projeto concluído. A área precisa estar vazia, carregada, com piso sólido. **A reserva PENDING é salva antes de colocar blocos**, e crashes não podem repetir posicionamento automaticamente.
- Arquivo `tribesofmca_politics_v1.properties` deve continuar compatível com 0.7. Campos `wd*` são opcionais, corrompidos devem falhar fechados.
- Não altere nem recompila mods de terceiros. Mantenha a cobertura das seis culturas.

Responda no fim com: build PASS/FAIL, JAR hash (se existir), 28 suítes PASS/FAIL, verificadores PASS/FAIL, alterações exatas por arquivo e itens ainda NOT_RUN. Seja conciso e não faça pesquisas amplas; use os contratos acima e o primeiro erro real de compilação.
