# Handoff — 0.8.1-alpha.1 / Forge 1.20.1

## Objetivo
Compilar pela primeira vez a 0.8.1-alpha.1, mantendo os 4 sistemas de mundo vivo da 0.8.0 e a integração observacional de MCA Conversations/Townstead introduzida na 0.8.1. Não refatorar sem erro reproduzível.

## Passos obrigatórios
1. JDK 17. Confirme `build.gradle` versão 0.8.1-alpha.1, `mods.toml`, wrapper Gradle e disponibilidade de dependências; **não reaproveitar o JAR 0.7**.
2. `python Testar-Nucleo-Multitribo.py`: **31 suítes Java**; `NativeConversationsIntegrationTest` e `TownsteadWorkerBridgeTest` devem estar incluídas.
3. `python Verificar-Recursos.py` e `python Verificar-Estruturas-070.py`; auditar Java 17 com `tools/JavaSyntaxAudit`.
4. Com os JARs fornecidos, inspecionar ABI via `Verificar-APIs-MCA-Townstead.py` e `Verificar-Conversations-ABI.py` sem modificar addons.
5. `powershell -ExecutionPolicy Bypass -File .\Compilar-TribesOfMCA-Forge1201.ps1` (ou `gradlew.bat --no-daemon --stacktrace clean check build`). Corrigir **primeiro erro real** do compilador, mínima alteração, repetir regressões.
6. Verificar JAR via `python Verificar-JAR-Forge.py --jar <arquivo.jar>`; confirmar JavaFML, 6 culturas, 48 PNG, 18 NBT, classes novas, SHA-256.
7. Gerar `BUILD-081.log`, `QA-081.md`, zip de fontes corrigidas, hash. **Não afirmar teste in-game**: usuário quer testar tudo no final.

## Regras negativas
- Nunca escrever no arquivo/sessão de MCA Conversations; apenas ler resultados e aplicar ao ledger Tribes.
- Nunca sobrescrever cultura, profissão, necessidades ou gestão política dos addons em razão de um fallback.
- Não usar reflexões genéricas ou forçar captura de classes inexistentes. Dependências opcionais devem falhar fechadas.
- Não modificar saves de usuários e não executar testes manuais de mundos sem autorização.
- Não entregar um JAR de dados renomeado ou o JAR antigo como versão 0.8.1.

## Pendências que o build sozinho não encerra
MCA Conversations como GUI com tópicos exclusivos; carreira Townstead conectada a mecânicas econômicas (sem invadir autoria de empregos); governo Kingdoms/Capitals; testes in-game de IA, comércio, construções e multiplayer. Ler `INTEGRACAO_MCA_TOWNSTEAD_CONVERSATIONS_081.md` antes de avançar nesses tópicos.
