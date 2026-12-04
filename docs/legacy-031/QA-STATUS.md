# QA — 0.3.1-alpha.1

## Executado e comprovado no ambiente de desenvolvimento

| Suíte | Assertions | Resultado |
|---|---:|---|
| CommunityLedgerTest | 29 | PASS |
| MutinyRebellionTest | 29 | PASS |
| VillageCrewsTest | 26 | PASS |
| ClaimRumorsTest | 19 | PASS |
| SocialDiplomacyTest | 50 | PASS |
| McaRelationshipReaderTest | 12 | PASS |
| GuardDefenseTest | 32 | PASS |
| ShipCrewsTest | 53 | PASS |
| **Total** | **250** | **PASS** |

Comandos executados: `javac --release 17` + `java -ea`, `python Verificar-Recursos.py`, `javap` de 8 classes em dois JARs fornecidos. Nenhum arquivo de mundo foi alterado.

Verificação binária com `Verificar-APIs-MCA-Townstead.py`: `VillagerEntityMCA`, `VillagerLike`, `Residency`, `Village`, `VillagerBrain`, `Memories`, `CultureAssignment`, `Culture` — todos os métodos exigidos pelo código encontrados.

## Implementado, ainda sem teste no Forge

- `GuardThreatTracker`: não persistente, por tripulação/dimensão, TTL de 200 ticks (10 s), limite de 512 alertas, apenas monstros confirmados pelo adaptador.
- `TribesOfMCA#onHurt` registra alertas após `LivingHurtEvent` quando um monstro ataca membro.
- IA de defesa: guarda só adquire um alvo `Monster` próximo, já observado atacando sua comunidade; preserva alvos de outros mods; aproxima e ataca. Ainda precisa testar colisões com MCA Goals e capacidade real dos aldeões de causar dano.
- Uma vila com pelo menos três membros adultos recebe um guarda (a primeira associação de 3+ membros). O cargo `GUARD` é persistido como enum compatível no mesmo schema 1.
- Comandos `/tribes officer guard` e `/tribes debug diagnostics`.

## Não concluído

- ForgeGradle JavaFML build, remapping, boot real no Minecraft e teste no servidor dedicado.
- Testes de guardas com monstros distintos, MCA AI, mobs de mods, interrupção de alvos, logout e unload.
- Navegação e desempenho com muitas vilas piratas; 25% HP com absorção/armadura/mods.
- Integração real Fish of Thieves, MCA Conversations, Kingdoms/Capitals; classes não incluídas nem declaradas como concluídas.

## Observações

A workflow de GitHub só publica artefato JAR após sucesso de `clean check build` e checagem de `TribesOfMCA.class`, 6 culturas, 6 perfis e 48 PNGs. Não substitui QA dentro do Minecraft.


### 0.3.1: verificações adicionais

- 53 asserts da nova suíte `ShipCrewsTest`: validação de tags, casos nulos, dimensões, IDs diferentes, mínimo de 2, guarda, persistência, idempotência, não roubar membros de vila/crew e OP takeover da mesma crew.
- Os 197 asserts prévios permanecem passando. JDK local de execução pode ser >=17; compilação usa `javac --release 17`.
- Teste de `/tribes ship register` é somente inspeção de fonte/sem simulação Forge: requer compilar com ForgeGradle e testar entidades reais.
- Sem verificação de Fish of Thieves: JAR da versão Forge não está disponível nesta sessão; integração por **tags explícitas**, não por identificação automática de navio.
- O JAR é gerado apenas por `gradlew clean check build`, com inspeção de classe `@Mod` e recursos na workflow. Nenhum JAR pronto é declarado nesta entrega.
