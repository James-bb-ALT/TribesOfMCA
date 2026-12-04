# QA — Tribes of MCA 0.4.0-alpha.1 (10 nov 2026)

## Aprovado no executor offline

| Teste Java 17 | Assertivas | Resultado |
|---|---:|---|
| CommunityLedgerTest | 29 | PASS |
| MutinyRebellionTest | 29 | PASS |
| VillageCrewsTest | 26 | PASS |
| ClaimRumorsTest | 19 | PASS |
| SocialDiplomacyTest | 50 | PASS |
| McaRelationshipReaderTest | 12 | PASS |
| GuardDefenseTest | 32 | PASS |
| ShipCrewsTest | 53 | PASS |
| **SeapostIntegrationTest (novo)** | **58** | **PASS** |
| **Total** | **308** | **PASS** |

- Compilação standalone: `javac --release 17 -encoding UTF-8 ...`.
- `Verificar-Recursos.py`: 6 culturas, 6 founding profiles, 48 imagens e 38 cadastros piratas: PASS.
- `Verificar-APIs-MCA-Townstead.py`: 8 classes reais no JAR MCA Reborn 7.7.1-beta.5 e Townstead 0.8.0: PASS.
- Fonte original Fish of Thieves branch 1.20.1: `fishofthieves:seapost` e comerciantes FISHERMAN/LEATHERWORKER conferidos em `SeapostPieces.java`, mas **não havia JAR FOT local** para inspeção binária.
- Regressão da persistência: `SeapostRegistry` aceita saves novos e reiniciados, evita duplicatas, preserva arquivo original inválido e guarda flag enabled entre restart.

## Ainda não verificado

- **ForgeGradle/JavaFML (0/1 build validado)**: ambiente não tem Maven Forge ou Gradle em cache; sem JAR instalável produzido nesta etapa.
- Spawn real em seapost, execução e carregamento das 4 entidades MCA, colisão, navegação, roupas, gênero, idade e desempenho (teste em cliente/servidor pendente).
- Vida útil das entidades após unload/chunk reload, coabitação de dois comerciantes vanilla e quatro MCA, load com MCA Mob Compat e outros complementos.
- Não consideramos testes Java standalone prova de compatibilidade em jogo; `FISH_OF_THIEVES_1201.md` define QA necessário.

## Pendências de maior risco

1. Corrigir divergências de métodos 1.20.1 `StructureManager`, `EntityType`, Forge event APIs no primeiro build real.
2. Validar se o MCA ativa skins da cultura pirata para NPCs criados por código; o marcador `pmca_*` identifica crew, mas **não obriga o mecanismo de roupas**.
3. Validar in-game se `LivingDamageEvent#setAmount(0)` impede dano interno residual após cálculo de absorção.
4. Evitar populações excessivas em worldgen antigo com muitos seaposts: cada posto deve gerar uma vez, somente próximo de jogadores.
