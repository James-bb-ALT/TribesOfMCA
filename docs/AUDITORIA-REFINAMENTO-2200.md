# Auditoria e Refinamento Arquitetônico Global — `rev22` (Prompt 1)

## 1. Sistema Global de Detecção de Gaps
- Implementado em [Auditar-Gaps-Estruturas.py](file:///c:/Users/victo/Downloads/TribesOfMCA-0.7.0-alpha.1-Fontes-Completas-Forge1201/tools/Auditar-Gaps-Estruturas.py) varrendo os 90 templates ativos das 6 civilizações (`guarani`, `haudenosaunee`, `hausa`, `maya`, `nordic`, `pirates`), verificando blocos flutuantes, cumeeiras desconectadas, estandartes desanexados, portas bloqueadas e acessibilidade de POIs.

## 2. Sistema Global de Adaptação ao Terreno (Cut-and-Fill)
- [CutFillOptimizer.java](file:///c:/Users/victo/Downloads/TribesOfMCA-0.7.0-alpha.1-Fontes-Completas-Forge1201/src/main/java/dev/arandu/tribes/politics/CutFillOptimizer.java): planejador 2D de corte e aterro (`cutVolume`, `fillVolume`, `withinBudget` para orçamento configurável `maxCut = 4`, `maxFill = 4`, usando mediana/menor custo).
- [AdaptiveTerrainHelper.java](file:///c:/Users/victo/Downloads/TribesOfMCA-0.7.0-alpha.1-Fontes-Completas-Forge1201/src/main/java/dev/arandu/tribes/AdaptiveTerrainHelper.java): amostragem via `Heightmap.Types.OCEAN_FLOOR_WG` (sem copas de árvores), planejamento de lotes e execução limitada de corte/aterro (`prepareCutAndFill`), substituindo os pedestais de até 16 blocos de alvenaria por fundações baixas (`< 6` blocos).
- Integrado em [MayaSettlement.java](file:///c:/Users/victo/Downloads/TribesOfMCA-0.7.0-alpha.1-Fontes-Completas-Forge1201/src/main/java/dev/arandu/tribes/MayaSettlement.java), [MayaModulePiece.java](file:///c:/Users/victo/Downloads/TribesOfMCA-0.7.0-alpha.1-Fontes-Completas-Forge1201/src/main/java/dev/arandu/tribes/MayaModulePiece.java), [NordicSettlement.java](file:///c:/Users/victo/Downloads/TribesOfMCA-0.7.0-alpha.1-Fontes-Completas-Forge1201/src/main/java/dev/arandu/tribes/NordicSettlement.java) e [NordicModulePiece.java](file:///c:/Users/victo/Downloads/TribesOfMCA-0.7.0-alpha.1-Fontes-Completas-Forge1201/src/main/java/dev/arandu/tribes/NordicModulePiece.java).
- [PirateCoastlineAnalyzer.java](file:///c:/Users/victo/Downloads/TribesOfMCA-0.7.0-alpha.1-Fontes-Completas-Forge1201/src/main/java/dev/arandu/tribes/PirateCoastlineAnalyzer.java): rejeita `Biomes.MUSHROOM_FIELDS` para evitar cidades portuárias coloniais em pequenas ilhas de cogumelos.

## 3. Correções Geométricas por Civilização
- **Maia (`rev19_`):** seladas as 4 esquinas apsidais em `thatched_home_small/medium/large` com `rounded_stone_wall` + `woven_wooden_wall`, e corrigida a inclinação contínua do telhado de palha (`palm_thatch_roof`) eliminando a seção central achatada.
- **Nórdica (`rev20_`):** estendidos os pilares da `watchtower` até `y=12`, alinhado o telhado do `timber_gate` sobre a passarela em `y=8`, adicionada quilha de apoio sob o pináculo de proa do `norse_shipyard` e fundações `stone_foundation` sob os pórticos frontais.
- **Pirata (`rev21_`):** corrigidas as bases de apoio dos prop externos (`house_small`, `captains_tavern`, `cargo_warehouse`), fixados estandartes em paredes sólidas (`captains_residence`, `signal_tower`) e elevados os móveis do convés de popa (`ocean_brigantine`, `ocean_galleon`).

## 4. Validação
- `CutFillOptimizerTest`: 6 checks passed (incluindo caso Y=12..15 do adendo e rejeição de penhasco).
- `WalledVillageZoneTest`: 13 checks passed.
- `.\gradlew.bat clean check jar --no-daemon`: **BUILD SUCCESSFUL** (67 tasks).
