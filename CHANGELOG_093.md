# Tribes of MCA 0.9.3-alpha.1 — integração social e profissões

## Funcionalidades implementadas em código-fonte

**Townstead 0.8.x: profissão e expediente**
- `TownsteadWorkerBridge` agora consulta `professionId`, `professionPathId`, `needs().collapsed()`, `needs().gated()` e `schedule().currentActivity()` pelos métodos públicos confirmados no JAR.
- Descanso, sono, socialização e alimentação **explicitamente identificados** pausam a produção de pontos cívicos e visitas ao depósito; dados opcionais ausentes não interrompem o funcionamento histórico.
- `CivicProfessionAlignment` reconhece famílias conhecidas de profissões (alimentação, materiais, conhecimento) e escolhe uma das **três funções cívicas da própria cultura** no primeiro preenchimento. Profissões desconhecidas mantêm o round-robin anterior. Atribuições existentes não são sobrescritas.
- Nenhum cargo Townstead/MCA é escrito, nenhuma profissão externa é registrada falsamente e nenhum item é fabricado.

**MCA Kingdoms 0.3.0: ações cívicas nativas e consentidas**
- Nova ponte `KingdomsCivicActionBridge` chama apenas os contratos públicos `CivicNetworkApi.speakerContext`, `requestIntroduction` e `requestCommissions`.
- Comandos explícitos `/tribes kingdoms introduce` e `/tribes kingdoms commissions`: morador adulto MCA próximo, linha de visão, sem combate e sem colisão com sessão de diálogo existente.
- O **próprio Kingdoms** decide qualificação (`servicesAvailable`, `introductionQualified`, `commissionQualified`) e devolve o recibo (`success`, `reason`). Sem `attach`, sem `setKingdom`, sem eleição, sem edição de trono ou sucessão.

**MCA Conversations 1.8.0: auditoria de recursos reais**
- `/tribes social native status` executa leitura **somente mediante comando do jogador** do `DialogueResourceIndex.read(ResourceManager)` público, contando perguntas e respostas culturais reconhecidas pelo **índice real do servidor** (6/18 possíveis).
- O datapack experimental de seis perguntas/18 respostas permanece em `extras/mcaconversations-1.8.0-preview/`, **desativado por padrão**. Não se afirma que esse índice injeta opções na GUI original.
- Os comandos sociais existentes, as sessões nativas e a deduplicação de resultados são mantidos.

## QA
- **42 suítes Java 17 aprovadas** (39 da 0.9.2 + 3 novas: `CivicProfessionAlignmentTest`, `KingdomsCivicActionBridgeTest`, `NativeDialogueResourceProbeTest`).
- `TownsteadWorkerBridgeTest` ampliado com casos de expediente, colapso e necessidades.
- Os métodos externos foram conferidos com `javap` nos JARs fornecidos (MCA Kingdoms 0.3.0, Townstead 0.8.0, MCA Conversations 1.8.0).
- **Compilação ForgeGradle, runtime do cliente e servidor, multiplayer, menus e persistência real de saves: NÃO EXECUTADOS nesta versão**.

## Pendências não resolvidas
- Adicionar temas culturais à **GUI nativa** MCA Conversations com roteamento de categorias e gating por cultura verificados in-game.
- Integrar eventos de transição política, eleições e tronos por APIs autorizadas sem competir com MCA Kingdoms/Capitals. O suporte atual realiza solicitações cívicas, não altera governos.
- Profissões nativas editáveis, carreira/XP Townstead e atividades com itens físicos; o reconhecimento atual **não** altera as profissões externas.
- Equipamentos 3D, caravanas, claims/permissões de terceiros, QA final, build Forge/reobf e teste multiplayer.
