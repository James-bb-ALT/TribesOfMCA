# Matriz de mapeamento técnico, verificada contra os JARs do usuário

| Origem | Forge 1.20.1 / MCA 7.7.1-beta.5 / Townstead 0.8.0 | Situação |
|---|---|---|
| Fabric `ServerTickEvents` | `TickEvent.ServerTickEvent`, Forge event bus, `getServer()` | Adaptado em fonte |
| Fabric `ServerLifecycleEvents` | `ServerStartingEvent`, `ServerStoppingEvent` | Adaptado em fonte |
| Fabric commands callback | `RegisterCommandsEvent` | Adaptado em fonte |
| Fabric entity load hooks | Loop de NPCs carregados próximos a jogadores, 100 ticks | Adaptado; QA in-game pendente |
| `net.conczin.mca.entity.VillagerEntityMCA` | `forge.net.conczin.mca.entity.VillagerEntityMCA` | Classe confirmada em JAR por `javap` |
| MCA `getResidency().getHomeVillage()` | `Optional<forge.net.conczin.mca.server.world.data.Village>` | Método confirmado em JAR por `javap` |
| `Village.getId()` | `int` + dimensão para chave `dimension#villageId` | Método confirmado em JAR |
| Cultura de aldeão | `CultureAssignment.recorded`, `Culture.id()`; fallback `ensure` | API confirmada em JAR |
| Aldeão sem vila | Nenhuma captaincy automática, permanece livre | Core + bridge implementados |
| MCA player hearts | `Relationship.getHearts()` existe; acesso confiável **por jogador** ainda não validado | Claim sem comando |
| Família/diálogos MCA 26.2 | `forge.net.conczin.mca` 7.7.1, chamadas diferentes | Pendente |
| Política de vila | Arquivo próprio `tribesofmca_politics_v1.properties` | Implementado + testado offline |
| `LivingHurtEvent` | Registro de agressão social | Adaptado |
| Proteção não letal final | `LivingDamageEvent`, após reduções de dano | Adaptado em fonte; QA in-game pendente |
| Kingdoms 0.3.0 / Capitals 1.3.7 | Registradores políticos de terceiros | Apenas compatibilidade passiva; nunca gravar internamente |
| Texturas e roupas | 10 visuais originais + 38 piratas convertidos | Preservados e validados estaticamente |

**Não assumir que `Townstead founding profile` gera navios.** A função disponível é gerar vilas culturais usando Townstead; estruturas piratas exigem código separado.

**Referência original para Codex**: https://github.com/James-bb-ALT/Pirates-of-MCA-Source (não portar blocos de código Fabric sem revisar).

## Delta 0.3.1-alpha.1

| Sistema | Implementação | QA realizado | Bloqueio atual |
|---|---|---|---|
| Provocações 15%, brigas 12s | `CommunityLedger.tryProvocation`, `Brawl`, `TribesOfMCA` | 50 asserts social/diplomacia (parte) | Build Forge, IA real e piso HP |
| Diplomacia e rivalidade | `Relation`, `offerAlliance`, `acceptAlliance`, `foreignAssault`, `CommunityStore` | Save/restart, bilateralidade, cooldown e limites | Comando Brigadier e QA multiplayer |
| Heart-by-player para capitania | `McaRelationshipReader`, `McaCultureBridge`, `claimCaptain` | 12 asserts de reflexão simulada; `javap` no JAR MCA | Reflexão real, todas as entidades carregadas |
| Faixa etária MCA | `AgeState.ADULT` via reflexão | JAR MCA `javap`, simulação | Validação in-game |
| Persistência 0.2.8 → 0.3.0 | `CommunityStore`, schema 1 | JSON/properties, testes antigos e novos | World save in-game |

## Delta 0.3.1-alpha.1

| Componente | Implementação no Forge fonte | QA |
|---|---|---|
| Guarda da tripulação | `CommunityLedger.Role.GUARD`, `villageCrew` e `appoint` | Testes Java |
| Memória de agressor | `GuardThreatTracker` (não persistente, TTL 200 ticks) | 32 testes Java |
| Combate contra monstro | `TribesOfMCA.onHurt`, `defendCrew`, Mob navigation | Requer ForgeGradle e teste in-game |
| Diagnóstico do mundo | `/tribes debug diagnostics` (OP) | Requer ForgeGradle |
| Automação de compilação | `.github/workflows/forge-1201-build.yml` | Não executada neste ambiente |


## Delta 0.3.1-alpha.1 — origem de navios

| Recurso | Tradução Forge | Estado |
|---|---|---|
| `pmca_origin_*` em NPC do Pirates 26.2 | `Entity.getTags()` + `ShipOrigin` com validação e dimensão | Código + 53 asserts Java |
| Composição de crew embarcada | `CommunityLedger.shipCrew`, dois adultos MCA livres, ID de origem persistente | Código + testes de restart |
| Fish of Thieves sem tag de origem | Nunca inferir ID por coordenadas; OP pode vincular via `/tribes ship register <id>` | Implementado em fonte |
| Autoria de navio/estrutura FOT | Integração com API Forge de estrutura e reposição de mobs nativos | **NÃO implementada** (JAR FOT indisponível) |
| Compatibilidade com vila MCA e Kingdoms | Crew MCA e crew navio têm namespaces de origem distintos; não reatribuem membros ocupados | Testes Java; QA Forge pendente |
| `pmca_crew_*` antigo | Metadado legado preservado, sem sincronização até auditar interação com Pirates | Pendente |
