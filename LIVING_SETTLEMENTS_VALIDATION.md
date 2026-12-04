# LIVING_SETTLEMENTS_VALIDATION.md

Caderno de verificação contínua e resultados finais do **Living Settlements, Autonomous Development & Adaptive Defense** (Minecraft Forge `1.20.1`, Java 17).

## 1. Suite de Regressão e Benchmarks (`:check :culturalships:check`)
- Comando executado após última edição de código:
  `.\gradlew.bat :check :culturalships:check :jar :culturalships:jar --no-daemon`
- Resultado: **`BUILD SUCCESSFUL`** (97 tasks executadas/verificadas, saída `0`), incluindo `LivingSettlementsRegressionTest` e todas as suítes existentes de `TribesOfMCA` e `CulturalShips`:
  - Crescimento habitacional com histerese (ativação >= 85%, retenção entre 70% e 85%, liberação < 70%).
  - Economia sem duplicação/invenção de materiais, produção local (`oak_log` -> `oak_planks`), deduplicação de ordens e detecção DFS de ciclos.
  - Percursos `DEPENDENCY_BASED` / `HILBERT`, batching espacial e reparo por blueprint preservando baús intactos e modificações do jogador.
  - Perímetro adaptativo: isolamento de cavernas profundas (`y=20`), exclusão de fazendas agrícolas externas e torres externas isoladas do núcleo protegido, preservação de proteção durante brecha pontual e troca atômica `v1 -> v2`.
  - Cenários de Defesa **A–M** (ameaça distante ignorada, animal pacífico ignorado, jogador pacífico ignorado, inimigo no núcleo, recuperação pós-brecha, limite de perseguição do guarda, fuga de tímido vs ajuda de corajoso, escalada `WALL_CLIMBED`, horda pesada/saltadora com elevação limitada sem loop infinito, torre externa de sinal, e coerência das 6 culturas).
  - Decaimento e entrada em `ruinState` no LOD 2 sob fome + baixas, recuperação gradual subsequente, roundtrip NBT completo preservando histórico e diário LOD 2.
  - Fundação de colônia filha com conservação estrita de colonos (`20 -> 16 + 4`) e estoque físico, mais validação das 6 culturas e variação intra-cultural.
  - Benchmarks reais de escala medidos em `LivingSettlementsRegressionTest`:
    - `1` assentamento (`4` ordens): `avg=0.238 ms`, `p95=0.468 ms`
    - `5` assentamentos (`22` ordens): `avg=0.774 ms`, `p95=2.053 ms`
    - `10` assentamentos (`44` ordens): `avg=0.755 ms`, `p95=2.092 ms`
    - `25` assentamentos (`108` ordens): `avg=1.589 ms`, `p95=2.779 ms`
    - `50` assentamentos (`218` ordens): `avg=2.434 ms`, `p95=5.670 ms`

## 2. Validação Ao Vivo em Servidor Dedicado Forge 1.20.1 (`[LIVING_SETTLEMENTS_SERVER_PASS]`)
- Executado em servidor Forge `1.20.1-47.4.28` com stack completo (`TribesOfMCA`, `CulturalShips`, `Small Ships 2.0.2`, `MCA Reborn 7.7.1-beta.5`, `Guard Villagers 1.20.1-1.6.19`, `MCA Mob Compatibility 0.3.0`, `MCA: Crime 0.8.0`, `GeckoLib 4.8.5`, `Architectury 9.2.14`) via `-Dtribes.livingCheck=true` (`LivingSettlementsLiveSelfCheck`).
- Verificações reais em `ServerLevel`:
  - Limpeza atômica de árvore inteira em conflito com canteiro (`NaturalTreeTransaction`), preservando integralmente um baú protegido com diamantes no lote.
  - Consumo físico real em `BarrelBlockEntity` (stacks decrementados sem fabricação/duplicação), manutenção incremental de estrada/iluminação cultural e conclusão progressiva de `tribesofmca:modular/guarani/rev16_oga_small`.
  - Proteção de spawn (`WalledVillageProtection.shouldBlockSpawnForLiving`) bloqueando `NATURAL` na superfície do núcleo ativo e permitindo em caverna subterrânea (`y=20`) e spawns de `REINFORCEMENT`.
  - Recrutamento de guarda real via `GuardAndHordeBridge`, corte territorial de perseguição e ordem automática `REPAIR_WALL` diante de `IncidentType.WALL_DESTROYED`.
  - Execução ao vivo dos comandos `/tribes settlement stats`, `/tribes settlement inspect` e `/tribes settlement defense`.
  - Saída observada: `[LIVING_SETTLEMENTS_SERVER_PASS] Live Forge 1.20.1 verification succeeded.`, `0` crash reports, encerramento limpo.

## 3. Verificação Visual Real em Cliente Forge 1.20.1 (`stage1_before` / `stage2_during` / `stage3_after`)
- Executado cliente Forge 1.20.1 real (`-Dtribes.livingShowcase=true` + `qa2100-probe-1.0.jar`) conectado ao servidor de demonstração e inspecionado diretamente nas 3 capturas PNG finais:
  - `stage1_before.png`: oga inicial guarani (`rev16_oga_medium`) rodeada por 3 árvores nativas sem blocos de construção ou blocos Jigsaw residuais.
  - `stage2_during.png`: árvore leste removida por inteiro (zero folhas flutuantes), construção progressiva da `rev16_oga_small` iniciada pela fundação e primeiros pilares de canto mantendo a estrutura original intacta.
  - `stage3_after.png`: 3 estruturas culturais concluídas (`rev16_oga_medium`, `rev16_oga_small`, `rev16_raised_granary` em palafitas sem blocos Jigsaw), paliçada cultural envolvente contornando todas as estruturas sem colisões, e árvore externa preservada fora do perímetro.

## 4. Artefatos Finais Gerados
- `build/libs/TribesOfMCA-Forge-1.20.1-16.0.0-rc.1.jar` (`11086295` bytes)
- `culturalships/build/libs/CulturalShips-Forge-1.20.1-0.1.0-alpha.1.jar` (`6079771` bytes)
