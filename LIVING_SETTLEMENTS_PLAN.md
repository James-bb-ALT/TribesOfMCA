# LIVING_SETTLEMENTS_PLAN.md

Plano vivo do sistema **Tribes — Living Settlements, Autonomous Development & Adaptive Defense** em Minecraft Forge `1.20.1` (`47.3.0`, Java 17).

## Diretrizes Arquiteturais
1. Preservar geração inicial estática/modular intacta: evoluções são sempre incrementais sobre estruturas existentes e `StructureTemplate`s nativos (`tribesofmca:modular/*`).
2. Zero duplicação de sistemas: reutiliza `PhysicalBarter`/`PhysicalProduction` (barris), `SettlementCompositionCatalog`/`Planner`, `NaturalTreeSnapshot`/`NaturalTreeTransaction`, `AdaptiveTerrainHelper`, `WalledVillageProtection`/`WalledVillageZone`, `McaPersonalityReader`/`McaCultureBridge`, `GuardVillagers` + `mcamobcompat`, `Enhanced Hordes 2.0`, e `CulturalShips` (`TribesNavalBridge`).
3. Economia física e estoque reais: nenhuma obra cria blocos grátis (exceto modo criativo/debug ou fallback configurado em emergência explícita testada), respeitando bloqueios e esperas econômicas reais.
4. Persistência atômica e segura (`WorldSavedData` no Overworld/dimensão via NBT estruturado + snapshots/journaling para LOD 2 descarregado).
5. Separação LOD 0 / LOD 1 / LOD 2 com orçamento global de ticks e cache espacial.

## Fases de Entrega
- **Fase 1:** Auditoria completa do Tribes + estudo verificado dos projetos de referência + `THIRD_PARTY_ALGORITHMS.md`. (`CONCLUÍDA`)
- **Fase 2:** Infraestrutura compartilhada (`SettlementRecord`, `SettlementNeedsEvaluator` com histerese, `SettlementPersonalityProfile`, `SettlementWorkOrderManager`, `SettlementRequestSystem`, `GlobalSettlementScheduler`). (`CONCLUÍDA`)
- **Fase 3:** Construção incremental real por fases e percursos espaciais (Hilbert, Linear, Layer-based, Dependency-based), transportadores e IA física de construtores com blueprint (`StructureTemplate`), consumo real de barris e validação com estruturas culturais. (`CONCLUÍDA`)
- **Fase 4:** Manutenção periódica (estradas, buracos, cercas, iluminação cultural respeitando luz <= 1 e estilo da cultura), reparo por blueprint preservando baús/modificações e paisagismo/reflorestamento com árvore inteira. (`CONCLUÍDA`)
- **Fase 5:** Territórios/zonas distintas, planejamento adaptativo de muralhas (`poi_hull`, portões em estradas, projeção no relevo), proteção de propriedades do jogador (`tribes:protected_from_construction` / `maintenance`) e expansão segura de perímetro versionado (`ACTIVE` -> `READY_TO_ACTIVATE`). (`CONCLUÍDA`)
- **Fase 6:** Integração `Guard Villagers` + `mca-mob-compat` (`enlistHired`), profissões defensivas, demanda adaptativa de guardas mantendo piso civil e patrulhamento territorial em estradas/muralhas/torres. (`CONCLUÍDA`)
- **Fase 7:** Defesa territorial estrita (percepção localizada por guardas/torres/testemunhas, estados `PEACEFUL..EMERGENCY..RECOVERY`, limites de perseguição, resposta de civis e guardas modulada por personalidade individual MCA + doutrina cultural). (`CONCLUÍDA`)
- **Fase 8:** Memória coletiva de incidentes (`WALL_CLIMBED`, `WALL_OVERTOPPED`, `WALL_DESTROYED`, `GATE_BREACHED`, etc.), score de vulnerabilidade com decaimento temporal, reparo prioritário de brechas, elevação adaptativa limitada (sem loop infinito contra empilhamento), estruturas antiescalada e torres externas de vigia/sinal. (`CONCLUÍDA`)
- **Fase 9:** Compatibilidade e testes com `Enhanced Hordes 2.0` (tags `forge:horde_*`, resposta real a invasões sem duplicação). (`CONCLUÍDA`)
- **Fase 10:** Simulação estratégica LOD 2 em chunks descarregados com reconciliação incremental segura ao recarregar. (`CONCLUÍDA`)
- **Fase 11:** Integração avançada com comércio terrestre/naval (`TribesNavalBridge` & `TradeCorridor`), infraestruturas portuárias, decadência/ruínas e fundação conservativa de colônias filhas. (`CONCLUÍDA`)
- **Fase 12:** Suite completa de cenários (`LivingSettlementsRegressionTest` + `:check`), benchmarks (1/5/10/25/50 assentamentos), comando administrativo `/tribes settlement ...`, verificação ao vivo (`LivingSettlementsLiveSelfCheck` em servidor Forge 1.20.1 + capturas reais de cliente) e build final Forge 1.20.1. (`CONCLUÍDA`)
