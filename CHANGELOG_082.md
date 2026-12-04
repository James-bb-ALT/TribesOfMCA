# Tribes of MCA 0.8.2-alpha.1 — alterações

- **Comércio físico opcional:** dois barris vanilla associados por OP a comunidades reais, três commodities permitidas (trigo, pedregulho, papel), cotação bilateral 8:8, estoque conservado, cooldown separado da economia virtual, permissão/diplomacia prévia, reserva `PENDING` antes de slots, fail-closed após crash.
- **Trabalhadores observáveis:** cidadãos adultos com profissão cívica, sem ordem ou combate e com navegação ociosa, podem visitar o barril local vinculado sem substituir as tarefas MCA/Townstead.
- **18 resultados de eventos** (três por cultura), com eventos de mitigação `RELIEF` quando estoques estiverem baixos, sem aumentar arbitrariamente o estoque de outra commodity; estado persistido.
- **Prévia segura de estrutura:** `/tribes civic build preview <project>` verifica terreno sem colocar blocos, salvar ou reservar.
- Persistência com campos opcionais `warehouse.*`, `lastPhysicalTradeAt`, `pendingPhysical`, `eventCount`, `lastEventKind`, permitindo leitura de saves 0.8.1.
- Três suítes novas: `PhysicalBarterTest`, `WorksitePolicyTest`, `WorldEventVarietyTest`; 34 suítes ao todo. Java sintático e recursos auditados; ForgeGradle ainda não executado.
