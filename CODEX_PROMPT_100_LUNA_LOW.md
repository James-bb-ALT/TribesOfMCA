# CODEX / LUNA LOW — TRIBES OF MCA 1.0.0-rc.1 — BUILD + RELEASE GATES

Objetivo: **compilar o projeto do ZIP integral, ajustar somente falhas reais da API Forge 1.20.1, executar os testes automatizados disponíveis e produzir o JAR reobfuscado validado**. Não reprojetar módulos anteriores. O usuário reservou os testes manuais profundos para o fim. Nenhum JAR 1.0 está presente nesta fonte: não renomeie um arquivo antigo.

## Configuração fixa

- Minecraft Java Edition **1.20.1**; Forge **47.3.0**; Java/JDK **17**, Gradle wrapper do projeto; `modId=tribesofmca`.
- MCA Reborn **7.7.1-beta.5**, Townstead **0.8.0**, MCA Conversations **1.8.0**, Kingdoms **0.3.0**, Capitals **1.3.7**. Dependências opcionais não são requisito de classloading para inicializar o Tribes.
- Plataforma de compilação recomendada: Windows 64-bit com internet para ForgeGradle. Não trocar para Forge 1.21, Fabric, NeoForge, outro Java ou versão antiga de MCA para contornar erros.
- Padrão de segurança: se um procedimento de escrita não conseguir verificar permissões de claims, **negar a operação**. O save mantém a marca `PENDING` após crashes, sem replay automático.
- Os testes de domínio são 48 suítes Java, compiladas com `javac --release 17`. **São testes isolados**, não evidência de cliente/servidor Forge.

## Etapa 1: verificar a pasta

Confirme `build.gradle`, `settings.gradle`, `gradle/wrapper/gradle-wrapper.jar`, `gradlew.bat`, `src/main/java/dev/arandu/tribes/TribesOfMCA.java`, `CulturalHeadgear.java`, `McaHeadgearBridge.java`, `src/main/java/dev/arandu/tribes/politics/KingdomsPoliticalOperations.java`, `Verificar-JAR-Forge.py`.

Confirme que `build.gradle`, `META-INF/mods.toml`, verificador de JAR e workflow contêm `1.0.0-rc.1`. Se não contiverem, você abriu o projeto errado.

## Etapa 2: teste isolado / modelos / ABI (ordem exata)

Na raiz da fonte, PowerShell:

```powershell
java -version
javac -version
py -3 .\Testar-Nucleo-Multitribo.py
py -3 .\Verificar-Recursos.py
javac --release 17 -d build\syntax-tool tools\JavaSyntaxAudit.java
java -cp build\syntax-tool JavaSyntaxAudit .
```

**Esperado:** 48 suítes, seis culturas, seis perfis de vila, 48 roupas PNG, 18 NBT, seis objetos culturais de mão, seis armaduras com ícones e camadas 64x32, 12 receitas, 24 rótulos de item PT/EN, sintaxe de 95 arquivos Java. Não excluir classes nem reduzir assertions. Em caso de erro, corrigir apenas a falha indicada e repetir.

Se tiver os JARs externos, executar:

```powershell
py -3 .\Verificar-Preflight-100.py --deps-dir "C:\Caminho\Com\Os\Jars"
py -3 .\Verificar-APIs-Kingdoms.py --kingdoms "C:\Caminho\Com\Os\Jars\mcakingdoms-0.3.0.jar"
py -3 .\Verificar-APIs-Capitals.py --capitals "C:\Caminho\Com\Os\Jars\mcacapitals-1.3.7.jar"
py -3 .\Verificar-Conversations-Native-092.py --jar "C:\Caminho\Com\Os\Jars\mcaconversations-1.8.0.jar"
```

A lista de recursos culturais antigos e os objetos 3D novos foram auditados no ZIP de entrada. Os verificadores estáticos de ABI examinam JARs reais; não substituem testes in-game.

## Etapa 3: build de verdade

O script Windows seleciona um JDK 17 disponível e chama o ForgeGradle:

```powershell
powershell -ExecutionPolicy Bypass -File .\Compilar-TribesOfMCA-Forge1201.ps1 -ProjectPath (Get-Location).Path
```

Como alternativa direta, já com `JAVA_HOME` em JDK 17:

```powershell
.\gradlew.bat --no-daemon --stacktrace clean check build reobfJar *>&1 | Tee-Object BUILD-100.log
```

Não rode `-NoRunTests` no fechamento. Se não baixar a distribuição Gradle por DNS, registrar exatamente `UnknownHostException`, URL e `BUILD-100.log`; não fingir build. Se compilar, seguir para o primeiro erro `compileJava` e fazer um **patch mínimo** em uma classe por vez. Repetir toda a suíte após alterar o código.

## Etapa 4: suspeitas de compilação previstas (não são erros até o compilador provar)

- `CulturalHeadgear`: `ArmorItem.Type.HELMET`, `ArmorMaterials.LEATHER`, `IForgeItem.getArmorTexture(ItemStack,Entity,EquipmentSlot,String)`. O material e a geometria vanilla foram escolhidos por compatibilidade com a camada `HumanoidArmorLayer` do MCA. Não adicionar mixin de renderização.
- `McaHeadgearBridge`: `Mob.getItemBySlot`, `setItemSlot`, `setDropChance`, `ItemStack.isSameItemSameTags`, `RegistryObject.isPresent`. Não equipar slot preenchido, não editar `setClothes()` nem alterar a tag de roupa de terceiros.
- `TribesOfMCA`: nova árvore Brigadier `wardrobe headgear` e `politics`. Não remover validações de distância, OP ou contexto de sessão.
- `KingdomsPoliticalOperations`: reflexão sobre a API **publicada** `KingdomsPoliticsApi.get(server)` e `PoliticalService` (regency/election). Não chamar `CapitalRecord.setSovereign` ou `setHeir` — não são uma transação autorizada e podem corromper dados de outro mod.
- Scripts de release: o workflow deve exigir **12 modelos de item** (6 objetos de mão + 6 capacetes), **6** texturas de armadura e metadata **1.0.0-rc.1**.

## Etapa 5: release gate, JAR e SHA-256

Identificar `build/libs/*.jar` que seja o binário real e tenha `TribesOfMCA.class`. Executar:

```powershell
py -3 .\Verificar-JAR-Forge.py --jar "C:\Caminho\Real\TribesOfMCA-1.0.0-rc.1-Forge-1.20.1.jar" --out QA-100-RELEASE-GATE.json
Get-FileHash "C:\Caminho\Real\TribesOfMCA-1.0.0-rc.1-Forge-1.20.1.jar" -Algorithm SHA256
```

O gate exige: classes de políticas antigas, `CulturalHeadgear`, `McaHeadgearBridge`, `CulturalHeadgearCatalog`, `KingdomsPoliticalOperations`, seis culturas/perfis, 48 texturas de roupa, 18 NBT, 12 modelos/receitas, seis PNG de armor 64x32 e linguagens. O teste negativo de ZIP de fontes como JAR deve ser recusado.

## Etapa 6: smoke tests de ambiente e relatório

Faça smoke em **mundo descartável** depois da compilação se houver ambiente Forge disponível (não usar o save principal): cliente, servidor dedicado, comandos `/tribes doctor`, roupa/armor MCA, cultura, estruturas, trades e produção, ausência de dependências opcionais, MCA Conversations/Kingdoms/Capitals presentes. Reproduza somente o que de fato rodar. Não registrar `PASS` em multiplayer/TPS/renderização quando não houve medida.

## Segurança e escopo inegociáveis

- Não editar JARs de MCA/Kingdoms/Capitals/Conversations, nem habilitar bypass de claims.
- Não reexecutar item/barrel/build com status `PENDING`, mesmo após reload.
- Não transformar capitão local em rei. Somente Kingdoms valida seus próprios comandos; Capitals segue read-only.
- Não alegar que tópicos culturais estão na GUI MCA Conversations: o preview de 18 assuntos não tem entrada comprovada na categoria da interface.
- Não alegar que os seis capacetes usam mesh exclusivo: são `ArmorItem` no renderer padrão, com textura própria.
- Não alegar "só resta compilar" para os recursos nativos ausentes. Eles são os quatro bloqueios de feature declarados em `RC1_RELEASE_PLAN.md`.

## Entregue exatamente

1. JAR 1.0.0-rc.1 reobfuscado **somente se o gate passar**, e SHA256;
2. ZIP completo de fontes corrigidas;
3. `BUILD-100.log`, resumo de resultados da suíte e verificador de JAR;
4. relatório de `PASS/FAIL/NOT_RUN` explícitos;
5. lista curta de quaisquer limitações não resolvidas (não inventar solução).

Não envie atualizações vagas; execute o próximo comando e responda com o resultado e o caminho real dos artefatos.
