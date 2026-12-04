# Migração técnica 0.3.1 → 0.4.0-alpha.1

| Componente | Origem | Destino | Regra |
|---|---|---|---|
| seis culturas, seis perfis | 0.3.1 | preservados | não alterar JSON nem texturas |
| 48 roupas PNG (38 piratas, 10 regionais) | 0.3.1 | preservadas | verificar resoluções e IDs |
| `CommunityLedger` schema 1 | 0.3.1 | mantido | novos cargos NPC por `assignNpcOutpostOfficers`, sem migração de save |
| `pmca_origin_*` / `ShipOrigin` | 0.3.1 | reaproveitado | tags explícitas, dimensão e estrutura determinam origem |
| Fish of Thieves 1.20.1 | `SeapostPieces.java` oficial | `FishOfThievesSeapostBridge.java` | detectar estrutura exata, preservar comerciantes vanilla, criar 4 MCA |
| persitência de seapost | inexistente | `SeapostRegistry.java` schema 1 | novo arquivo separado, atômico, fail-closed, não respawn após morte |
| servidor Forge | eventos 0.3.1 | scan a cada 100 ticks; comandos seapost | teste de runtime pendente |
| dano não letal | `LivingDamageEvent#setCanceled(true)` | `setAmount(Math.max(0,safe))` | evitar cancelar evento não cancelável; QA pendente |
| pipeline CI | 8 suites, 250 asserts | 9 suites, 308 asserts | JAR só após build e inspeção completos |

## Origem verificada

- Fish of Thieves `common/src/main/java/com/stevekung/fishofthieves/structure/SeapostPieces.java` no branch `1.20.1`: spawns vanilla fisherman/leatherworker.
- Fish of Thieves `common/src/generated/resources/data/fishofthieves/worldgen/structure/seapost.json`: `fishofthieves:seapost`.
- MCA 7.7.1-beta.5 universal JAR: `EntitiesMCA` fornece `male_villager` e `female_villager` (confirmado com `javap`).
- Forge 1.20.1 StructureManager: assinatura pública `getStructureWithPieceAt(BlockPos, ResourceKey<Structure>)` documentada; ainda precisa de ForgeGradle.

Nenhuma transferência de jogador/NPC de tripulações antigas é feita silenciosamente. Novos NPCs do seapost entram na própria crew. Ver `CODEX.md` para testes.
