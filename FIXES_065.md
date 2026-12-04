# Tribes of MCA 0.6.5-alpha.1 — correções verificadas

## Coexistência com MCA Conversations 1.8.0

**Problema da 0.6.4:** o menu social por chat e as ações `/tribes social greet|listen|apologize|threaten|parley` podiam executar uma segunda interação quando o MCA Conversations já mantinha uma sessão com o mesmo aldeão. A sessão nativa não era consultada, criando resultados políticos paralelos e potencialmente contraditórios.

**Correção:** o projeto possui `politics/OptionalConversationGuard.java`. Se `mcaconversations` não estiver instalado, o comportamento antigo é mantido. Quando instalado, o Tribes consulta, por reflexão, `ConversationSessions.hasSessionWith(UUID)` do MCA Conversations 1.8.0 e impede interações sobre o NPC ocupado. Se o método não existir, lançar exceção ou tiver assinatura incompatível, o status é `UNKNOWN`, e a ação é recusada sem modificar confiança, ressentimento ou lealdade.

Pontos de bloqueio no adaptador Forge: menu inicial, clique por UUID e execução final de ação social. O último ponto é importante para evitar alteração após um menu ter sido aberto e antes do clique. O `/tribes doctor` apresenta o estado da integração para o morador mais próximo quando a dependência está instalada.

**Limite:** a interface nativa MCA Conversations não foi substituída nem conectada às escolhas do domínio Tribes; isso requer contrato de integração específico entre os dois mods. Esta revisão apenas implementa coexistência segura de sessões.

**Evidência:** `javap` sobre `mcaconversations-1.8.0.jar` confirmou `public static boolean hasSessionWith(java.util.UUID);`. `Verificar-Conversations-ABI.py --jar <caminho>` repete a conferência. `OptionalConversationGuardTest` cobre 18 condições: sessão ativa, ausente, classe/método ausentes, retorno incompatível, exceção da API e comportamento fail-closed. Todos os outros testes do núcleo foram preservados.

## Gate Gradle completo

**Problema da 0.6.4:** `build.gradle` listava somente uma parte das suítes nas tarefas de regressão, apesar de a etapa de QA independente descobrir 24 suítes.

**Correção:** `check` depende agora de tarefas registradas automaticamente para cada `*Test.java` em `src/test/java/dev/arandu/tribes/politics/`. A versão 0.6.5 contém 25 suítes, incluindo a nova de compatibilidade. A workflow do GitHub Actions mantém a descoberta própria e verifica que `OptionalConversationGuard.class` está presente no JAR resultante.

**Gate de liberação:** `Verificar-JAR-Forge.py` e o script PowerShell agora usam 0.6.5-alpha.1 e rejeitam JARs com metadados antigos ou sem a nova classe. Isto NÃO substitui reobfuscação com ForgeGradle nem QA dentro do Minecraft.

## Compatibilidade e regressões

- Preservados os dados da 0.6.4 e o esquema de saves: nenhuma migração forçada.
- Seis culturas, seis founding profiles e as 48 roupas originais preservadas.
- Não adiciona dependência obrigatória de MCA Conversations.
- Testes do núcleo executados com Java `--release 17 -ea`.
- Ainda não existe JAR completo compilado e comprovado no Forge 1.20.1 nesta sessão.
