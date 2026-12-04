# Codex/Luna Low — congelamento e build 1.0.0-rc.1

Leia `RC1_RELEASE_PLAN.md` e `QA-100-STATUS.md`. A 1.0.0-rc.1 **não contém JAR**. Você deve fazer somente o build, corrigir diagnósticos concretos da API Forge e realizar smoke tests automatizados em mundo de teste. O usuário pediu que os testes manuais completos sejam os últimos.

## Contratos fixos

- Minecraft **1.20.1**, Forge **47.3.0**, Java **17** e mod ID `tribesofmca`.
- MCA Reborn **7.7.1-beta.5**, Townstead **0.8.0**, Kingdoms **0.3.0**, Capitals **1.3.7**, Conversations **1.8.0**; opcionais devem falhar fechados sem `NoClassDefFoundError`.
- Preservar seis culturas, seis perfis, 48 roupas, 18 NBT, salvamento político v1 e persistência de `PENDING` (trade/prod/estruturas).
- Os seis vestíveis são `ArmorItem` e usam `McaHeadgearBridge` com slot HEAD vazio. Nunca forçar substituir armaduras/looks do MCA.
- Política externa somente via `KingdomsPoliticalOperations` e `PoliticalService`; obedecer retornos/revisões do Kingdoms, não impor sucessão ao Capitals.
- Falha fechada de FTB Chunks/OPAC é deliberada, não inserir bypass por OP que contorne claims silenciosamente. A GUI nativa do Conversations continua sem hook público validado — não afirmar integração.

## Ordem de execução

1. `python Testar-Nucleo-Multitribo.py`; meta 48/48 suítes. Rodar também o verificador de recursos, auditoria de 18 estruturas, verificador de APIs dos JARs disponíveis e parser Java 17.
2. Confirmar JDK17. No Windows: `powershell -ExecutionPolicy Bypass -File .\\Compilar-TribesOfMCA-Forge1201.ps1`. Alternativa: `gradlew.bat --no-daemon --stacktrace clean check build reobfJar`.
3. Corrigir primeiro erro de `compileJava` com o menor patch possível; atenção a `ArmorItem.Type.HELMET`, `IForgeItem.getArmorTexture`, `Mob.setItemSlot`, `Mob.setDropChance`, `RegistryObject.isPresent`, métodos de comandos Brigadier e assinatura de `ItemStack.isSameItemSameTags`.
4. Após compilar, `python Verificar-JAR-Forge.py --jar <JAR>` deve encontrar os itens, classes, 12 modelos, 12 receitas, seis armaduras, 18 NBT e metadata RC. Nunca substituir pelo JAR 0.7 ou um ZIP de fontes.
5. Executar smoke de cliente e servidor dedicado em mundo descartável, registrar stacktraces e dependências instaladas. Somente marcar PASS para ações realmente executadas.
6. Entregar JAR reobfuscated, ZIP de fontes corrigidas, SHA256, log de build e relatório QA com PASS/FAIL/NOT_RUN. Em caso de erro, entregar fonte/log — não fabricar resultados.

## Limitações que não serão escondidas

Não confundir compilação com comprovação de GUI MCA Conversations, claims reais, mesh personalizado ou governança do Capitals. São requisitos funcionais **parciais ou pendentes** indicados no plano de release. Não alterar diretamente JARs ou dados de terceiros.
