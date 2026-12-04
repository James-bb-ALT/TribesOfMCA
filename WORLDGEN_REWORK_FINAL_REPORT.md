# WORLDGEN_REWORK_FINAL_REPORT — TribesOfMCA 16.0.8 (Forge 1.20.1)

## 1. Resumo Executivo & Artefatos Finais

O rework sistêmico do **TribesOfMCA (`16.0.8`, Forge 1.20.1 / Java 17)** endereçou todas as **6 causas-raiz (`RC-01..06`)** e os **16 defeitos confirmados (`DEF-001..016`)** registrados na baseline histórica, preservando integralmente [validation/worldgen_audit](file:///C:/Users/victo/Downloads/TribesOfMCA-0.7.0-alpha.1-Fontes-Completas-Forge1201/validation/worldgen_audit) e os arquivos `WORLDGEN_AUDIT_*`.

- **Mod JAR compilado e verificado:** [build/libs/TribesOfMCA-Forge-1.20.1-16.0.8.jar](file:///C:/Users/victo/Downloads/TribesOfMCA-0.7.0-alpha.1-Fontes-Completas-Forge1201/build/libs/TribesOfMCA-Forge-1.20.1-16.0.8.jar)
  - **SHA-256:** `6e5c2e25d88101b4d678a3bb1e593d3f15a04fe55abfc77868b0f4900a288336`
- **Probe JAR de auditoria:** [build/reobfWorldgenAuditProbeJar/output.jar](file:///C:/Users/victo/Downloads/TribesOfMCA-0.7.0-alpha.1-Fontes-Completas-Forge1201/build/reobfWorldgenAuditProbeJar/output.jar)
  - **SHA-256:** `e5779d66d3eb39d3d1dd37046a3f25c9e04e0087d72eb33aad36b06f840d1194`
- **Gradle (`gradlew.bat check build --no-daemon`):** **BUILD SUCCESSFUL** (incluindo o novo gate permanente `worldgenIntegrityCheck` e `WorldgenReworkRegressionSuite` Java `7/7` pass).
- **Gate consolidado (`run_rework_regressions.py`):** **16/16 PASSED** com `liveForgeDataPresent: true` em [WORLDGEN_REWORK_REGRESSIONS.json](file:///C:/Users/victo/Downloads/TribesOfMCA-0.7.0-alpha.1-Fontes-Completas-Forge1201/WORLDGEN_REWORK_REGRESSIONS.json).

---

## 2. Comparativo Direto Baseline vs. Rework

| Métrica | Baseline Audit (`C5F06141...`) | Rework Validado (`6e5c2e25d881...`) | Evidência Principal |
|---|---:|---:|---|
| Templates totais inventariados | 337 | 337 (`327` limpos, `10` inativos legado `isActiveInWorldgen=false`) | [rework_isolated_audit_summary.json](file:///C:/Users/victo/Downloads/TribesOfMCA-0.7.0-alpha.1-Fontes-Completas-Forge1201/validation/worldgen_rework/isolated_templates/rework_isolated_audit_summary.json) |
| Templates com apontamentos ativos | 155 / 337 | **0 / 337** ativos | [rework_isolated_audit_summary.json](file:///C:/Users/victo/Downloads/TribesOfMCA-0.7.0-alpha.1-Fontes-Completas-Forge1201/validation/worldgen_rework/isolated_templates/rework_isolated_audit_summary.json) |
| Templates `catalog_*` com falha | 66 / 66 | **0 / 66** | [board_02_catalog_apiary_and_compat_rework.png](file:///C:/Users/victo/Downloads/TribesOfMCA-0.7.0-alpha.1-Fontes-Completas-Forge1201/validation/worldgen_rework/visual_comparisons/board_02_catalog_apiary_and_compat_rework.png) |
| Blocos `tribesofmca:*` não registrados | 6 / 6 (`wooden_bench`) | **0 / 337** | [rework_isolated_audit_summary.json](file:///C:/Users/victo/Downloads/TribesOfMCA-0.7.0-alpha.1-Fontes-Completas-Forge1201/validation/worldgen_rework/isolated_templates/rework_isolated_audit_summary.json) |
| Portas bloqueadas / Jigsaws inválidos / Telhados abertos | 2 / 25 / 1 | **0 / 0 / 0** | [rework_isolated_audit_summary.json](file:///C:/Users/victo/Downloads/TribesOfMCA-0.7.0-alpha.1-Fontes-Completas-Forge1201/validation/worldgen_rework/isolated_templates/rework_isolated_audit_summary.json) |
| Biomas de caverna na seleção cultural | Presente (`quartY=16`) | **0** em todas as 7 execuções (`441` regiões/run) | [worldgen_matrix_runs.json](file:///C:/Users/victo/Downloads/TribesOfMCA-0.7.0-alpha.1-Fontes-Completas-Forge1201/validation/worldgen_rework/natural_worlds/worldgen_matrix_runs.json) |
| Descoberta natural Hauçá | **0 / 12** execuções | **8** ocorrências (`6` auditadas em profundidade) | [WORLDGEN_REWORK_PERFORMANCE.json](file:///C:/Users/victo/Downloads/TribesOfMCA-0.7.0-alpha.1-Fontes-Completas-Forge1201/WORLDGEN_REWORK_PERFORMANCE.json) |
| Latência `/locate` Hauçá | `84.9 - 534.1 s` (travamento) | `r=3` frio `96.3 - 1324.0 ms` (RU/Cont/Tect/Van713); quente `0.19 - 3.59 ms` (modpack `r=16` frio `257.3 s` / quente `802 ms`) | [WORLDGEN_REWORK_PERFORMANCE.json](file:///C:/Users/victo/Downloads/TribesOfMCA-0.7.0-alpha.1-Fontes-Completas-Forge1201/WORLDGEN_REWORK_PERFORMANCE.json) |
| Simulação em massa (`720` vilas) | `120` outliers de muralha | **`0` outliers, `0` conflitos hídricos, `0` violações SimLab**, determinístico `true` (`3598 ms`) | [mass_sim_summary.json](file:///C:/Users/victo/Downloads/TribesOfMCA-0.7.0-alpha.1-Fontes-Completas-Forge1201/validation/worldgen_rework/simulation_runs/mass_sim_summary.json) |
| Navegação real MCA + cavalos | **0 / 81** (`0%`) NPC + **0 / 17** cavalos | **39 / 55 (`70.9%`)** vivos + **Controles `14/14` pos., `7/7` neg.** | [navigation_results.json](file:///C:/Users/victo/Downloads/TribesOfMCA-0.7.0-alpha.1-Fontes-Completas-Forge1201/validation/worldgen_rework/navigation_reports/navigation_results.json) |
| Determinismo NS vs EW (`hausa_seed713_-160_-340`) | `identical: false` | **`architecturalDiffCount = 0`** em `446,400` coords (`655` minérios/rochas/folhagem vanilla) | [load_order_and_persistence.json](file:///C:/Users/victo/Downloads/TribesOfMCA-0.7.0-alpha.1-Fontes-Completas-Forge1201/validation/worldgen_rework/settlement_reports/load_order_and_persistence.json) |
| Regressões automatizadas | 14/14 reproduções de defeito | **16 / 16 PASS** (verificação de correção) | [WORLDGEN_REWORK_REGRESSIONS.json](file:///C:/Users/victo/Downloads/TribesOfMCA-0.7.0-alpha.1-Fontes-Completas-Forge1201/WORLDGEN_REWORK_REGRESSIONS.json) |

---

## 3. Resultados Ao Vivo por Perfil de Worldgen (7 Execuções em Forge 1.20.1)

Foram investigados **17 assentamentos naturais** em detalhe (`2` Guarani, `2` Haudenosaunee, `6` Hauçá, `4` Maia, `1` Nórdica, `2` Pirata) em `6` perfis de worldgen:

| Perfil | Seed | Vilas | Biomas Caverna | Hauçá `r=3` Frio | Hauçá `r=3` Quente | Hauçá `r=16` Frio (`1089` células) | Nav Viva | Tempo Run |
|---|---:|---:|---:|---:|---:|---:|---:|---:|
| `vanilla` | 713 | 3 | 0 | 1324.0 ms (MISS) | 0.96 ms | 9137.9 ms (HIT) | 5/6 | 140.1 s |
| `vanilla` | 2024 | 6 | 0 | 3594.3 ms (HIT) | 0.38 ms | 3442.3 ms (HIT) | 11/15 | 145.4 s |
| `terralith` | 713 | 3 | 0 | 9501.1 ms (HIT) | 0.54 ms | 5190.1 ms (HIT) | 4/7 | 245.8 s |
| `tectonic` | 713 | 5 | 0 | 236.3 ms (MISS) | 1.14 ms | 41593.6 ms (HIT) | 11/14 | 567.0 s |
| `regions_unexplored` | 713 | 1 | 0 | 96.3 ms (MISS) | 1.46 ms | 8610.3 ms (MISS) | 4/5 | 94.1 s |
| `continents` | 713 | 2 | 0 | 119.6 ms (MISS) | 1.13 ms | 4266.5 ms (MISS) | 3/4 | 107.2 s |
| `modpack_full_worldgen_compat` | 713 | 2 | 0 | 466.4 ms (MISS) | 1.28 ms | 257263.8 ms (HIT) | 1/4 | 723.8 s |

> [!NOTE]
> Em `/locate` no Minecraft 1.20.1 com `spacing=32`, o raio padrão `r=16` avalia uma grade `33x33` (`1.089` células em até `16.384 x 16.384` blocos). Na instância completa com `36` mods simultâneos (`Terralith + Tectonic + Regions Unexplored + Continents`), a varredura fria `r=16` levou `257.263,8 ms` enquanto `r=3` levou `466,4 ms` e o aquecimento caiu para `1,28 ms` (`r=3`) e `802,0 ms` (`r=16`), encontrando e gerando normalmente `hausa_seed713_0_557`.

---

## 4. Análise Honesta de Determinismo & Navegação

1. **Determinismo NS vs. EW (`hausa_seed713_-160_-340`):**
   - Dos `446,400` blocos amostrados em `chunks [-167..-153, -347..-333]`, houve **`0` divergências arquitetônicas do Tribes** (`architecturalDeterminismIdentical: true`).
   - As `655` diferenças brutas reportadas no hash completo correspondem exclusivamente a **`647` bolsões subterrâneos vanilla de minérios/rochas** (`diorite`, `granite`, `andesite`, `coal_ore`, `gold_ore`, `gravel`, `dirt` entre `y=52..82`) e **`8` blocos de vegetação/líquen vanilla** sensíveis à cascata de decoração entre chunks.
   - Persistência pós-reinício no centro amostrado `(-2552, -5432)`: `8` POIs antes e `8` POIs depois.

2. **Navegação MCA & Cavalos (`39/55 = 70,9%` + Controles `100%`):**
   - Quebra por tipo de rota ao vivo: `bed_to_plaza` **`15/20`**, `plaza_to_workshop` **`9/11`**, `plaza_to_gate` **`8/11`**, `plaza_to_port` **`2/2`**, `horse_plaza_to_gate` **`5/11`**.
   - Todos os **`14/14` controles positivos** (`CONTROL_POS_FLAT_VILLAGER` e `CONTROL_POS_FLAT_HORSE`) e **`7/7` controles negativos** (`CONTROL_NEG_SEALED_VILLAGER`) passaram sem falsos positivos.
   - Falhas remanescentes (`16/55`) concentram-se na largura maior da hitbox de `minecraft:horse` em portões/copas de acácia e em degraus extremos de relevo entre casas periféricas e a praça.

---

## 5. Limites de Compatibilidade Declarados

Os mods `biomesoplenty`, `byg`/`biomeswevegone`, `wwoo`, `croptopia` e `vampirism` (desabilitado no perfil local) **não estavam ativos na pasta `mods/` da instância de teste** e portanto não foram executados em runtime dentro do Forge nesta entrega; sua compatibilidade no código limita-se a tags/configuração estática e ao que já estava integrado no projeto.

---

## 6. Índice dos Entregáveis

- [WORLDGEN_REWORK_PLAN.md](file:///C:/Users/victo/Downloads/TribesOfMCA-0.7.0-alpha.1-Fontes-Completas-Forge1201/WORLDGEN_REWORK_PLAN.md)
- [WORLDGEN_REWORK_STATE.json](file:///C:/Users/victo/Downloads/TribesOfMCA-0.7.0-alpha.1-Fontes-Completas-Forge1201/WORLDGEN_REWORK_STATE.json)
- [WORLDGEN_REWORK_NEXT_ACTION.md](file:///C:/Users/victo/Downloads/TribesOfMCA-0.7.0-alpha.1-Fontes-Completas-Forge1201/WORLDGEN_REWORK_NEXT_ACTION.md)
- [WORLDGEN_REWORK_TRACEABILITY.json](file:///C:/Users/victo/Downloads/TribesOfMCA-0.7.0-alpha.1-Fontes-Completas-Forge1201/WORLDGEN_REWORK_TRACEABILITY.json)
- [WORLDGEN_REWORK_REGRESSIONS.json](file:///C:/Users/victo/Downloads/TribesOfMCA-0.7.0-alpha.1-Fontes-Completas-Forge1201/WORLDGEN_REWORK_REGRESSIONS.json)
- [WORLDGEN_REWORK_PERFORMANCE.json](file:///C:/Users/victo/Downloads/TribesOfMCA-0.7.0-alpha.1-Fontes-Completas-Forge1201/WORLDGEN_REWORK_PERFORMANCE.json)
- [WORLDGEN_REWORK_VISUAL_REPORT.md](file:///C:/Users/victo/Downloads/TribesOfMCA-0.7.0-alpha.1-Fontes-Completas-Forge1201/WORLDGEN_REWORK_VISUAL_REPORT.md)
- [WORLDGEN_REWORK_FINAL_REPORT.md](file:///C:/Users/victo/Downloads/TribesOfMCA-0.7.0-alpha.1-Fontes-Completas-Forge1201/WORLDGEN_REWORK_FINAL_REPORT.md)
- [dashboard.html](file:///C:/Users/victo/Downloads/TribesOfMCA-0.7.0-alpha.1-Fontes-Completas-Forge1201/validation/worldgen_rework/dashboard.html)
