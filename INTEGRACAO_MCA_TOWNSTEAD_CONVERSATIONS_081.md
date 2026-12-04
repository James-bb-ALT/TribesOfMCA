# Tribes of MCA 0.8.1 — Integração MCA / Townstead / Conversations

## Estado verificado no código

| Dependência | Confirmado no código 0.8.1 | Limite |
|---|---|---|
| MCA Reborn 7.7.1-beta.5 | Detecta aldeão MCA; consulta idade, vínculos, vila e aparência; persistência própria do Tribes | Testes em Forge 0.8.1 não executados |
| Townstead 0.8.0 | Usa cultura registrada por aldeão; identifica vila MCA residencial ou próxima (raio 64); consulta `TownsteadAPI.villager(npc).needs().collapsed()` e o ID de profissão | Nenhuma alteração nas profissões, necessidades ou IA interna do Townstead; trabalhos cívicos do Tribes são separados |
| MCA Conversations 1.8.0 | Proteção de sessão nativa ativa + leitura somente observacional de resultados `ConversationSessions.raw(playerUUID)`, `ConversationSession.lastOutcome()`; aplica consequência pequena de confiança/ressentimento **somente ao ledger Tribes** | **Não injeta tópicos na GUI**, não escreve hearts ou memórias do MCA, não assegura captura de todas as respostas entre dois polls de 20 ticks |
| MCA Kingdoms / Capitals | Consulta de residência e identidade civil (origem/reino/assentamento/fonte) via API pública Kingdoms 0.3.0; não a modifica | Diplomacia/sucessão nativas ainda não integradas por API pública comprovada |

### Fluxo nativo MCA Conversations 1.8.0

1. Cada 20 ticks, apenas quando `ModList.isLoaded("mcaconversations")`, busca `ConversationSessions.raw(UUID)` dos jogadores conectados; uma sessão ausente ou ABI incompatível não produz evento.
2. Examina `playerId`, `villagerId`, identificador da sessão, `submissionSeq`, `substantiveReplies`, `lastOutcome`.
3. Sessões de chat sem `ConversationHandle` (GUI) recebem UUID determinístico derivado de jogador, aldeão e `startedGameTime()` nativos, sem inventar resultado; handles existentes são preservados e os participantes são conferidos quando disponíveis.
4. `NativeConversationPolicy` bloqueia reprocessamento do mesmo resultado por identificador da sessão e sequência; somente resultados efetivos e reconhecidos são considerados.
5. Valida entidade MCA carregada, viva, da cultura suportada, pertencente a comunidade, no mesmo mundo do jogador e a até 16 blocos; o Tribes atualiza apenas sua confiança/ressentimento local.
6. Um cooldown persistido de 200 ticks por vínculo limita a acumulação. Saves anteriores sem a chave nova continuam legíveis.
7. Estado transitório da policy é limpo ao fechar mundo; nenhum dado de sessão do outro addon é gravado pelo Tribes.

**Implicação importante:** polling a cada 20 ticks pode não observar respostas muito rápidas de uma mesma sessão. Não afirmar equivalência completa com integração por evento sem teste real; para cobertura integral futura, instrumentar um evento público de resposta do MCA Conversations, caso exista na versão exata, ou implementar adapter opt-in após aprovação de API. Nunca modificar diretamente o JAR do addon.

### Townstead: regras

- Somente `needs().collapsed() == true` confirmado suprime geração virtual de recursos cívicos; ausência do addon/erro de reflexão não é interpretada como colapso.
- `professionId` é apresentado em `/tribes townstead inspect`; não é substituído pelas profissões cívicas internas do Tribes.
- Não atribuir vila por consulta read-only; fallback via `VillageManager.findNearestVillage(pos,64)` somente quando residência formal estiver ausente.
- Persistência e migração entre saves devem ser testadas no mundo real após compilação.

### Verificações reproduzíveis

```powershell
python Testar-Nucleo-Multitribo.py
python Verificar-Recursos.py
python Verificar-Estruturas-070.py
python Verificar-APIs-MCA-Townstead.py --help
python Verificar-Conversations-ABI.py --jar "C:\caminho\mcaconversations-1.8.0.jar" --require
powershell -ExecutionPolicy Bypass -File .\Compilar-TribesOfMCA-Forge1201.ps1
```

`javap` para as assinaturas verificadas: `TownsteadAPI.villager`, `TownsteadVillagerSnapshot.needs/professionId`, `TownsteadNeedsSnapshot.collapsed`, `ConversationSessions.raw`, `ConversationSession.lastOutcome`, `ConversationHandle.sessionId` e `VillageManager.findNearestVillage`. Esses checks são **estáticos**, não comprovam side effects no jogo.

### Aceite in-game diferido para o teste final do usuário

1. Com os dois addons instalados, abrir conversa MCA nativa: cada resposta substancial deve gerar no máximo uma alteração moderada no estado social do Tribes e não modificar hearts MCA.
2. Repetir o mesmo estado e reiniciar o mundo: não obter duplicidade no mesmo cooldown.
3. Sem MCA Conversations, interação própria do Tribes deve continuar disponível e nunca causar `ClassNotFoundException`.
4. Com Townstead, aldeão em colapso não gera pontos cívicos; após recuperar-se, pode voltar a gerar.
5. Morador não-residente próximo de uma vila, dentro dos 64 blocos, identifica a cultura correta sem tomar posse da vila.
6. Revalidar em servidor dedicado, reconexão de jogadores e dois jogadores conversando com NPCs distintos.

### MCA Kingdoms 0.3.0 (read-only)

`KingdomsCivicReader` consulta `KingdomsService.getCivicIdentity(Entity)` por reflexão através de interfaces públicas (as implementações concretas podem ser não públicas), devolvendo origem/residência e `source`. `/tribes culture inspect` imprime os valores quando disponíveis. Ausência da API, exceção ou resposta inválida não escreve nenhum valor no Tribes ou Kingdoms. Kingdoms mantém controle exclusivo de assentamento/governo. Não existe hook confirmado para alterar sucessão do MCA Capitals; essa pendência continua aberta.
