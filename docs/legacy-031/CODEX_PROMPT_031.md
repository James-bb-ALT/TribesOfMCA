# Codex — compilar e validar Tribes of MCA 0.3.1-alpha.1

Repositório de referência do projeto legado: https://github.com/James-bb-ALT/Pirates-of-MCA-Source

Você recebeu o ZIP completo `TribesOfMCA-0.3.1-alpha.1-Fontes-Completas-Codex-Forge1201.zip`. Trabalhe neste projeto (Forge 1.20.1, ForgeGradle 6, JDK 17, MCA Reborn 7.7.1-beta.5, Townstead 0.8.0). Não reimplemente tudo do zero.

1. Leia na íntegra `CODEX.md`, `MIGRATION_MATRIX.md`, `PORTING_BACKLOG.md` e `QA-STATUS.md`. Não remova culturas nem 48 sprites.
2. Rode `python Verificar-Recursos.py`, `python Verificar-APIs-MCA-Townstead.py --mca <jar_mca> --townstead <jar_townstead>` (usando JARs reais) e as oito suítes Java em `src/test`. Alvo: **250 asserts**.
3. Compile o JavaFML de verdade: `./gradlew --no-daemon clean check build reobfJar` usando Forge 47.3.0. Investigue os erros de Gradle/Mojang mappings, `ServerTickEvent`, MCACulture Bridge e Brigadier. Não substitua o JAR por um data-only.
4. Migração nova: `ShipOrigin` valida tags `pmca_origin_*`; `CommunityLedger.shipCrew` associa 2+ piratas adultos e livres da mesma embarcação e dimensão, isola IDs e preserva vilas MCA. Verifique a compilação e teste `/tribes ship inspect` e `/tribes ship register <ship_id>` (OP). Validar rollback de tags em falha e persistência após restart.
5. Teste guardas, brigas, motins, lealdade, ações do jogador, votos do MCA e relações diplomáticas com mods instalados. Isolar comandos e NPCs por servidor/dimensão. A antiga versão 0.3.0 continua tendo IDs e schema 1, não converter automaticamente crews previamente vinculadas a vilas.
6. Se o JAR correto do Fish of Thieves Forge 1.20.1 estiver disponível, audite os registries e entidades originais. Só então implemente conversão real de mobs/estruturas FOT. A implementação atual lê tags do Pirates, **não** detecta automaticamente estruturas FOT sem tais tags.
7. Entregue um `.jar` compilado/reobfuscado em `dist/`, o código atualizado, um `qa-report.md` com logs e o SHA256. Critérios: `dev/arandu/tribes/TribesOfMCA.class`, `META-INF/mods.toml` JavaFML, `ShipOrigin.class`, seis culturas, seis perfis e 48 sprites. Sem declarar sucesso de integração ou jogo sem evidência.

Prioridade acima de novos recursos: **compilação Forge + smoke test cliente/servidor**. Corrija bugs que impedem esse marco antes de expandir a superfície.
