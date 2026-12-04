# LIVING_SETTLEMENTS_ALGORITHMS.md

Resumo dos algoritmos implementados de raiz limpa em `dev.arandu.tribes.living.*` para Forge 1.20.1:

1. **Avaliação de Necessidades com Histerese (`SettlementNeedsEvaluator`)**
   - Limiares assimétricos de ativação/liberação para habitação (85%/70%), segurança alimentar (3/5 dias), capacidade de armazenamento (80%/65%), produção, infraestrutura e defesa.
   - Impede oscilação liga/desliga próximo a limiares e respeita bloqueios reais de crise ou ruína.
2. **IA Estratégica Baseada em Utilidade (`SettlementStrategicAI`)**
   - Pontuação composta `(severidade * preferênciaCultural * pesoEstratégico * modificadorPersonalidade * benefício) - custo`.
   - Pré-requisitos obrigatórios, congelamento de projetos estéticos sob ataque/emergência e prioridade absoluta para reparo de brechas e segurança alimentar crítica.
3. **Fila Persistente e Sistema Transacional de Requisições (`SettlementWorkOrderManager`, `SettlementRequestSystem`)**
   - Deduplicação por `dedupeKey`, bloqueio por sobreposição de footprint (`hasAreaConflict`), resolução em 4 etapas (estoque físico exato em barris -> substitutos culturais -> manufatura local com insumos reais -> importação aliada), detecção DFS de ciclos e reversão de reservas em timeout/cancelamento.
4. **Percursos Construtivos Espaciais e Preservação (`ConstructionTraversal`, `PhysicalConstructionService`, `BlueprintRepairPlanner`)**
   - Percursos `HILBERT` (`xy2dHilbert`), `LINEAR`, `LAYER_BASED` e `DEPENDENCY_BASED` com partição em lotes espaciais.
   - Remoção prévia atômica de árvores inteiras conflituantes via `NaturalTreeSnapshot.identify` + `NaturalTreeTransaction.remove`.
   - Subtração física em barris (`pendingPhysicalWithdrawals` drenado em `LivingSettlementEngine`), preservação rigorosa de contêineres/baús, tags `tribes:protected_from_*` e edições autorizadas do jogador.
5. **Perímetro Adaptativo e Expansão Segura (`AdaptivePerimeterPlanner`, `SettlementWallRegistry`, `SettlementDevelopmentPlanner`)**
   - Envoltória convexa 2D (`convexHull2D` via Andrew's Monotone Chain) sobre estruturas essenciais + lotes reservados, rasterização ortogonal fechada, mesclagem de vãos de estrada (`MAXIMUM_ROAD_GAP = 2`, `MAXIMUM_GATE_WIDTH = 5`) e segmentação em trechos de 8–16 blocos.
   - Promoção atômica de versões (`v1 ACTIVE` preservado enquanto `v2` está em `UNDER_CONSTRUCTION` -> `READY_TO_ACTIVATE` -> troca atômica).
   - Isolamento vertical (cavernas profundas abaixo de `minY` não bloqueiam spawns naturais) e exclusão de fazendas/torres isoladas do núcleo protegido.
6. **Defesa Territorial Estrita e Aprendizado Adaptativo (`SettlementDefensePlanner`, `SettlementIncidentMemory`, `GuardAndHordeBridge`)**
   - Percepção estritamente localizada, ignora animais pacíficos e jogadores inocentes, aplica limite territorial de perseguição (`guardPursuitLimitBlocks`), pondera coragem/prudência via `McaPersonalityReader`, e recruta guardas via reflexão segura para `mcamobcompat` (`CharacterTransitions.enlistHired`) + `guardvillagers` (`Guard`).
   - Memória de incidentes com coalescência (janela de 200 ticks) e decaimento exponencial; reforço adaptado limitado (altura máxima com teto anti-loop infinito, borda antiescalada e torres externas).
7. **Simulação LOD 0 / LOD 1 / LOD 2 e Fundação de Colônias Filhas (`GlobalSettlementScheduler`, `SettlementDevelopmentPlanner`)**
   - Escalador adaptativo por MSPT de servidor.
   - Simulação estratégica em chunks descarregados (LOD 2) incluindo declínio/ruína sob fome e baixas ou recuperação gradual, mais expedições fundadoras conservando integralmente população e estoque.
