# WORLDGEN_REWORK_NEXT_ACTION

**Status atual:** `COMPLETED` — Todas as fases do rework (`A` até `I`), builds (`gradlew.bat check build`), validações estáticas (`337` NBTs, `16/16` regressões), simulação em massa (`720` assentamentos), testes vivos nos `6` perfis do Modpack/Forge (`7` execuções), pranchas antes/depois e relatórios foram concluídos.

## Artefatos Produzidos
- Mod JAR final: `build/libs/TribesOfMCA-Forge-1.20.1-16.0.8.jar` (SHA-256: `6e5c2e25d88101b4d678a3bb1e593d3f15a04fe55abfc77868b0f4900a288336`)
- Gate de regressões: `WORLDGEN_REWORK_REGRESSIONS.json` (`16/16 PASS`, `liveForgeDataPresent: true`)
- Dashboard interativo: `validation/worldgen_rework/dashboard.html`
- Relatório principal: `WORLDGEN_REWORK_FINAL_REPORT.md`

## Recomendações / Escopo Não Coberto Localmente (Opcional em Ambiente Completo de Modpack)
1. **Mods ausentes na instância local de desenvolvimento:** `biomesoplenty`, `byg`/`biomeswevegone`, `wwoo` (World Weaving Overworld Overhaul), `croptopia` e `vampirism` (desabilitado localmente) permanecem validados apenas por inspeção estática/tags até serem executados em instância com esses JARs presentes.
2. **Navegação específica de cavalos sob dosséis/portões estreitos (`5/11` `horse_plaza_to_gate`):** embora a acessibilidade de NPCs/cavalos tenha subido de `0/81` (`0%`) para `39/55` (`70,9%`, com `14/14` controles positivos e `7/7` negativos aprovados), passagens montadas em terrenos muito íngremes ou sob copas de acácia ainda podem sofrer bloqueio pontual da hitbox de `2` blocos de largura do cavalo.
