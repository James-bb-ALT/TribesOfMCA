# Validação de ambientação — concluída

- `TreeConflictResolver` + `GuaraniVegetationCleanup` (generalizado para todas as 6 culturas): remoção integral de árvores conflitantes antes da colocação e pós-decoração, preservando madeira arquitetônica, folhas persistentes e copas altas sobre caminhos.
- `CulturalLandscapeProfile` + `CulturalLandscapePiece`: paisagismo por zonas com amostragem não-gradeada (`LandscapeSampler`) e validação de volume completo (`LandscapeVolume.clear`) nas 6 civilizações.
- `SettlementCompositionCatalog`: arquétipos e composição variável integrados a `GuaraniSettlement`, `HaudenosauneeSettlement`, `HausaSettlement`, `MayaSettlement`, `NordicSettlement` e `PirateSettlement`.
- `.\gradlew.bat check jar --no-daemon`: **BUILD SUCCESSFUL** (75 tasks, incluindo `AmbientationDiversityTest` com 120 assentamentos, `NaturalTreeSnapshotTest`, `NaturalTreeTransactionTest`, `LandscapeSamplerTest`, `LandscapeVolumeTest`, `InteriorAccessibilityTest`, `CutFillOptimizerTest`, `WalledVillageZoneTest`).
- `tools/qa2300_ambientation_30.py`: capturas reais em Overworld (seeds `713` e `2024`) e 6 pranchas comparativas em `dist/qa-2300-ambientation/comparativo_*.png` inspecionadas.
