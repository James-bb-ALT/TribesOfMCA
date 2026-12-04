# Pipeline Real de Geração Natural — TribesOfMCA (16.0.8)

Documento reconstruído diretamente do código-fonte em `src/main/java/dev/arandu/tribes/` e `src/main/resources/data/tribesofmca/`.

## 1. Fluxo Real Executado pelo Forge / Minecraft 1.20.1

1. **World Seed & StructureSet (`worldgen/structure_set/cultural_villages.json`)**
   - `random_spread`, `salt=670031`, `spacing=32`, `separation=12`, `exclusion_zone(other_set="minecraft:villages", chunk_count=6)`.
   - 6 estruturas registradas com peso igual (`weight=1`): `guarani_village`, `haudenosaunee_village`, `hausa_village`, `maya_village`, `nordic_village`, `pirates_village`.
   - `pirate_ships.json` separado (`spacing=24`, `separation=12`, `salt=150076`) para `pirate_sloop` (3), `pirate_brigantine` (2), `pirate_galleon` (1).
   - `cultural_ghost_village.json` ativo somente se `ModList.get().isLoaded("biomemakeover")` (`CulturalGhostVillageStructure.java:23`).
2. **Biome Gate Inicial (`worldgen/structure/*.json`)**
   - Todas as 6 vilas usam `"biomes": "#tribesofmca:has_cultural_village"` (`#minecraft:is_overworld`), `"step": "surface_structures"`, e **`"terrain_adaptation": "beard_thin"`**.
3. **Seleção Regional & Validação de Bioma (`CulturalVillageStructure.java:48-69`, `RegionalCultures.java:15-80`, `RegionalCulturePolicy.java:4-26`)**
   - Ancora no centro do chunk: `x = chunkPos.getMinBlockX() + 8`, `z = chunkPos.getMinBlockZ() + 8`.
   - Calcula `centerY = surfaceY(c, x, z)` (`Heightmap.Types.WORLD_SURFACE_WG`) e `centerQuartY = Math.floorDiv(centerY, 4)`.
   - Chama `RegionalCultures.at(c.seed(), x, z, ..., centerQuartY)`:
     - Mapeia `(x, z)` ao **centro da macro-região de 1024×1024 blocos** (`RegionalCulturePolicy.center`: `Math.floorDiv(coord, 1024) * 1024 + 512`).
     - Amostra o bioma no centro da macro-região usando `centerQuartY` do chunk candidato (não da macro-região!) e converte em `Climate` (`COAST`, `COLD`, `DRY`, `TROPICAL`, `FOREST`, `TEMPERATE`).
     - Aplica hash determinístico da macro-região + `Climate` para escolher exatamente **1 cultura vencedora** por macro-região.
   - Verifica `if (biome.is(BiomeTags.IS_OCEAN) || biome.is(BiomeTags.IS_RIVER)) return Optional.empty()` no chunk candidato.
   - Verifica `RegionalCultures.isBiomeValidForCulture(culture, biome)` no centro e nos 4 cantos `(±24, ±24)` em suas respectivas altitudes `surfaceY`.
   - Despacha diretamente para `<Civ>Settlement.generate(c)` (ignorando o `start_pool` Jigsaw declarado no JSON, que só serve de fallback morto para culturas fora das 6).
4. **Análise de Terreno / Costa & Seleção de Arquétipo/Composição (Executado ANTES de validar todos os lotes!)**
   - `Pirates` (`PirateSettlement.java:58-66`): chama `PirateCoastlineAnalyzer.analyze` (snapshot 161×161 passo 4 usando `OCEAN_FLOOR_WG`, exige `relief >= 3`, >= 6 células navegáveis e >= 6 células terrestres), depois `SettlementCompositionCatalog.planForSettlement`.
   - `Guarani / Haudenosaunee / Hausa / Maya / Nordic`: calculam `center = ground(context, x, z)` (exceto `GuaraniSettlement`, que só calcula `center` na linha 85 **depois** de já ter avaliado e alocado todos os módulos nas linhas 55-84!), e chamam `SettlementCompositionCatalog.planForSettlement(culture, seed, chunkX, chunkZ)` → `SettlementCompositionPlanner.plan(...)`.
   - `NordicSettlement.java:65`: amostra `biome` para clima regional (COLD/COAST/DEFAULT) com `quartY = 16` **fixo** (`Y=64`!), divergindo de `CulturalVillageStructure` que usa `centerQuartY`.
5. **Planejamento Territorial & Seleção de Lotes (`*Settlement.java`)**
   - `GuaraniSettlement.java:55-84`: itera `selectedLots` em posições fixas `LOTS`, amostra grade **3×3** com `WORLD_SURFACE_WG` (pulando `LOGS`/`LEAVES`/não-ocludentes), **aborta toda a vila** se qualquer lote tiver `max - min > 3`, `highest - lowest > 10` ou `!terrain.withinBudget()`.
   - `HaudenosauneeSettlement.java:60-92`, `MayaSettlement.java:68-101`, `NordicSettlement.java:74-106`: usam `AdaptiveTerrainHelper.planDryLot` (amostrando `OCEAN_FLOOR_WG >= seaLevel`), exigindo `|targetY - center| <= 6`. Se um lote opcional falhar, continua; se um lote obrigatório/residencial ou centro falhar, aborta.
   - `HausaSettlement.java:61-89, 143-180`: busca anéis de deslocamento (`0..32` passo 2) garantindo que os 4 cantos fiquem dentro de `insidePerimeter(39, 37, 0.94)`. **Nota:** `city_gate` é removido do loop e posicionado depois em `z + wallLineZ` (`HausaSettlement:107-126`).
   - `PirateSettlement.java:74-137`: testa 3 rotações (`base`, `±90°`) e 7 shifts (`±4, ±8`), avalia `TerritorialAnalyzer.evaluateCandidate` contra `site.snapshot()` e `CoastalTerracePlanner`, valida via `SettlementPlacementValidator.validate`, e força `baseY = Math.max(eval.targetFloorY() - 2, site.seaLevel() - 1)`.
6. **Kiosk Bountiful Fixo + Estruturas Especiais (`*Settlement.java` + `CatalogSettlementPlacer.java`)**
   - Todas as 6 culturas tentam colocar `revXX_bounty_board_kiosk` (usando offsets fixos) **ANTES** de chamar `CatalogSettlementPlacer.selectAndPlaceLand`.
   - `CatalogSettlementPlacer.java:33-110`:
     - Amostra bioma em `quartY = 16` fixo (`Y=64`).
     - Constrói `SettlementContext` com `vampirismThreat = false`, `hasBountyBoardAlready = false`, `hasWaystoneAlready = false`, `hasTotemAlready = false`, `existingCookCount = 0`, etc. (ignorando o `bounty_board_kiosk` recém-colocado!).
     - Não checa perímetro de muralha em `hausa` / `haudenosaunee` / `nordic`.
     - Coloca todos os lotes `catalog_*` com `Rotation.NONE` e `origin.getY() = eval.targetFloorY()` (enquanto peças `rev*` usam `targetY - 2`!).
     - Conecta rota ao **centro** `(bestCx, bestCz)` do edifício, não à entrada.
7. **Peças de Perímetro, Caminho e Paisagismo Adicionadas ao `GenerationStub`**
   - Ordem dos pieces no `builder`:
     - `Guarani`: `[Modules..., GuaraniPathPiece, CulturalLandscapePiece]`
     - `Haudenosaunee`: `[Modules..., HaudenosauneePalisadePiece, HaudenosauneePathPiece, CulturalLandscapePiece]` (**muralha incondicional em todos os arquétipos**)
     - `Hausa`: `[Modules..., HausaWallPiece, HausaPathPiece, CulturalLandscapePiece]` (**muralha incondicional**)
     - `Maya`: `[Modules..., MayaPathPiece, CulturalLandscapePiece]`
     - `Nordic`: `[Modules..., NordicPalisadePiece, NordicPathPiece, CulturalLandscapePiece]` (**muralha incondicional**)
     - `Pirates`: `[Modules..., (Static Vessels se sem mod naval), PirateDockPiece, PiratePathPiece, PirateVegetationPiece]`
8. **Execução por Chunk (`postProcess` de cada `StructurePiece`)**
   - **ATENÇÃO (`terrain_adaptation: "beard_thin"`):** Antes de `postProcess`, o `Beardifier` do Vanilla modifica o terreno usando os `BoundingBox` de TODAS as `StructurePiece`s (incluindo `BoundingBox` expandidos verticalmente até `origin.getY() - 8` / `-16` e `PirateDockPiece`/`CulturalLandscapePiece`!).
   - `*ModulePiece.postProcess`:
     1. Limpa árvores via `TreeConflictResolver.clearConflictingTrees` + `clearUndergrowthOnly` (usando `protectedBoxes = List.of()`!).
     2. `AdaptiveTerrainHelper.prepareCutAndFill` (corta até `maxCut`, preenche até `maxFill` — com `blocks.PACKED_MUD`, `COARSE_DIRT`, `adobe_block`, `weathered_limestone`, `stone_foundation`, `colonial_stone_base`).
     3. `SafeStructurePlace.place` (thread-safe `StructureTemplate.placeInWorld`).
     4. `AdaptiveTerrainHelper.fillLayeredFoundation` (camadas de fundação até `structuralDepth + 2`, máx 10).
     5. `CulturalPostProcessHelper.onPiecePlaced` -> `BountifulIntegration.upgradeKioskBoard` -> `CatalogIntegrationPostProcessor.apply` -> loot tables + props opcionais.
   - `*PalisadePiece` / `HausaWallPiece`: constrói anel elíptico seguindo `findGround` (se água → `Integer.MIN_VALUE`, pula coluna deixando brecha!); `NordicPalisadePiece` não chama `TreeConflictResolver`.
   - `*PathPiece`: pinta caminhos seguindo `MOTION_BLOCKING_NO_LEAVES` e chama `buildEntranceStairs` (em Haudenosaunee/Hausa/Maya/Nordic passa `h.minY() + 2`, que aponta para `origin.getY() - 6` ou `-14`!).
   - `CulturalLandscapePiece` / `PirateVegetationPiece`: planta árvores e props nos chunks.
9. **Pós-Geração em Runtime**
   - `GuaraniVegetationCleanup` (`ChunkEvent.Load` → fila drenada no `ServerTickEvent.END` até 64/tick): limpa árvores conflitantes pós-decoração nos módulos (e apenas em `GuaraniPathPiece` via `finishVegetation`; outras culturas não têm `finishVegetation`!).
   - `VillagePopulationEnsurer`: ao aproximar jogador, detecta camas, spawna aldeões MCA e guardas, registra `VillageSecuritySavedData`, spawna navios reais (`RealShipSpawner`) se `culturalships` carregado.
   - `WalledVillageProtection`: bloqueia spawns hostis dentro de `WalledPerimeterPiece.containsInsideWall` ou `LivingSettlementEngine.isInsideActiveProtectedCore`, controla golems/guardas/fuga/toque de recolher.
   - `LivingSettlementEngine`: descobre vilas a cada 100 ticks perto de jogadores e registra `SettlementRecord` no `SettlementWorldSavedData` (atualmente registrando todas as pieces como `"tribesofmca:initial_piece"` com `category=RESIDENTIAL, cap=6` genéricos em `LivingSettlementEngine.java:246-249`!).

## 2. Anomalias Estruturais Identificadas na Análise Estática (A Verificar Experimentalmente)

1. **`beard_thin` + BoundingBoxes Expandidos (`worldgen/structure/*.json` + `*ModulePiece`/`*PathPiece`/`CulturalLandscapePiece`):** `terrain_adaptation: "beard_thin"` aplica bearding vanilla aos `BoundingBox` com `minY = origin.getY() - 8` / `-16` e grandes caixas de paisagismo/docas.
2. **Contradição Bioma-Tag vs `isBiomeValidForCulture` (`RegionalCultures.java:60-69` vs `climate_guarani.json`, `climate_haudenosaunee.json`):** tags incluem `amethyst_rainforest`, `moonlight_grove`, `lavender_forest`, `blooming_valley`, mas `colorfulFantasy` os rejeita.
3. **Hardcoded `quartY = 16` (`NordicSettlement.java:65`, `CatalogSettlementPlacer.java:33`):** ignora altitude real em biomas 3D.
4. **Macro-região 1024×1024 amostrando centro único (`RegionalCultures.java:26-28`):** centro oceânico força `pirates` em toda a região de 1024×1024 e bloqueia culturas terrestres; centro terrestre bloqueia `pirates` nas costas daquela região.
5. **Bug de altura em `buildEntranceStairs` (`HaudenosauneePathPiece:71`, `HausaPathPiece:71`, `MayaPathPiece:82`, `NordicPathPiece:74`):** usam `h.minY() + 2` quando `h.minY()` foi deslocado para `origin.getY() - 8` ou `-16`.
6. **Bypass de perímetro e duplicação em `CatalogSettlementPlacer.java:40-58, 88, 106`:** `hasBountyBoardAlready=false` duplica Bountiful; sem check de muralha (`insidePerimeter`); `Rotation.NONE` fixo; `origin.Y = eval.targetFloorY()` vs `-2`; rota aponta para centro em vez de porta.
7. **Blocos não registrados nos 6 `revXX_bounty_board_kiosk.nbt`:** `tribesofmca:wooden_bench`, `hausa_adobe_wall`, `hausa_terracotta_frieze`, `maya_limestone_pillar`, `harbor_cargo_barrel`.
8. **Muralhas incondicionais e posições fora do perímetro:** `HaudenosauneeSettlement`, `HausaSettlement`, `NordicSettlement` geram muralhas mesmo em `SMALL_HAMLET`/`COASTAL_COVE`; em `NordicSettlement`, `watchtower` `(±34, 44)` (`d = 1.158 > 1.0`) e `norse_harbor`/`norse_shipyard` `(26, 58)` ficam **fora** da paliçada e sem checagem de água!
9. **`LivingSettlementEngine.java:246-249`:** ao descobrir assentamentos naturais, registra TODAS as `StructurePiece`s com `"tribesofmca:initial_piece"` e `RESIDENTIAL cap=6`, perdendo `templateId` real, capacidade real e papel funcional!
10. **Caminhos falhando em blocos não-dirt (`HaudenosauneePathPiece:97`, `MayaPathPiece:108`) e ausência de limpeza de árvores/vegetação em caminhos não-Guarani (`GuaraniVegetationCleanup:60`).**
