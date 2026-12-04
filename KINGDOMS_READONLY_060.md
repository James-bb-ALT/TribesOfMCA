# Integração segura: MCA Kingdoms 0.3.0 + MCA Capitals 1.3.7

A auditoria `javap` do JAR mcakingdoms-0.3.0.jar confirma:

- `dev.otectus.mcakingdoms.api.McaKingdomsApi.get(MinecraftServer)` → `KingdomsService`
- `KingdomsService.getResidence(Entity)` → `Optional<SettlementView>`
- `SettlementView.id()`, `.kingdomId()`, `.displayName()`

O adaptador `KingdomsReadOnlyBridge.java` usa essas APIs **somente para obter residência, reino e nome** em `/tribes culture inspect`. Não invoca métodos `registerCandidate`, `setKingdom`, `setResidence`, `merge`, nem ações de facções/organizações. Classificação e soberania permanecem no Kingdoms.

MCA Capitals 1.3.7 possui extensa lógica de realeza e sucessão, mas o levantamento não confirmou uma API pública estável para escrita de eventos de Tribes. Portanto:

- nunca duplicar tronos, casas, sucessões, guerras ou identidades oficiais;
- o título de líder em Tribes é **papel social local**, não rei ou cargo legal em Capitals;
- alianças/contatos do Tribes não modificam relações diplomáticas de Kingdoms/Capitals;
- nenhuma dependência rígida: bridge falha fechado se Kingdoms não estiver carregado.

**Próxima investigação para Codex:** validar em cliente/servidor o retorno `getResidence` com e sem Kingdoms instalado; mapear corretamente village ID MCA→settlement; planejar integração futura via API de registro pública, nunca campos privados.
