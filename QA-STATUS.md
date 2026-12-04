# QA — Tribes of MCA 0.9.5-alpha.1

| Verificação | Resultado | Evidência |
|---|---|---|
| Regressão Java do núcleo | **PASS** | `QA-095-JAVA17.log`; 46/46 suítes, compiladas com `--release 17` no JDK 21 |
| Participação comunitária | **PASS no domínio** | `FestivalAttendanceTest`: 504 verificações; seis culturas, cooldown, idempotência, limite, save/reload e corrupção |
| Catálogo visual | **PASS no domínio** | `CulturalPropCatalogTest`: 26 verificações; IDs exclusivos das seis culturas |
| Modelos 3D e recursos | **PASS estático** | `Verificar-Recursos.py`: 6 modelos cúbicos, 6 PNG 16x16, 6 receitas, 12 traduções |
| Recursos anteriores | **PASS estático** | Seis culturas, seis perfis, 48 roupas e 18 estruturas NBT preservadas |
| Sintaxe Java 17 | **PASS** | `JavaSyntaxAudit`: 89 arquivos; parser não verifica APIs Forge |
| Contrato Forge de registro | **API pública pesquisada** | `DeferredRegister` e `FMLJavaModLoadingContext` seguem docs Forge 1.20.1; não é compilação |
| Gradle/ForgeGradle | **BLOCKED** | `QA-095-GRADLE-BLOCKED.log`: distribuição Gradle não disponível por DNS |
| JAR binário 0.9.5 e reobfuscation | **NOT_RUN** | Nenhum JAR novo gerado |
| Renderização 3D dos objetos no Minecraft | **NOT_RUN** | Modelos existem em JSON mas ainda não renderizados em jogo |
| Movimentação, partículas e eventos na IA MCA | **NOT_RUN** | Só domínio/estrutura Java; nenhum QA de gameplay |
| Multiplayer, TPS, migração de mundo real | **NOT_RUN** | Usuário optou por testes finais juntos |
| Armaduras 3D vestíveis, nativa Conversations GUI, escrita Kingdoms/Capitals, claims | **NÃO IMPLEMENTADO** | Escopo residual para desenvolvimento posterior |

**Não promover a versão a release jogável** sem a compilação e validação de runtime em Minecraft Forge 1.20.1.
