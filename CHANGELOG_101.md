# Tribes of MCA 1.0.1-rc.1 — correção incremental

Classificação do usuário: Minor (`x.y.Z`). Dependências e formato de save preservados.

- Corrigidos cinco erros comprovados pelo compilador Forge 47.3.0: `player.pick` recebe parcial em float; dimensões Vec3i dos templates são convertidas explicitamente para BlockPos.
- `/tribes doctor` consulta a versão efetivamente carregada pelo Forge.
- Argumentos de reino aceitam strings entre aspas, permitindo IDs com namespace sem perder os argumentos seguintes: `/tribes politics regency end "minecraft:qa"`.
- Metadata, verificadores, script Windows e workflow sincronizados em 1.0.1-rc.1; nome de exibição deixa de indicar alpha.
- Build `clean check build reobfJar` com Java 17 passou; 48 suítes e gate de conteúdo do JAR passaram. Resultados de runtime e limitações em `QA-101-STATUS.md`.

Nenhum bypass de claims, replay de PENDING, modificação de JAR de terceiros ou mudança do formato político foi introduzido.

O script Windows também procura JDK 17 em `%USERPROFILE%\.jdks` e inclui os documentos atuais e o preflight no arquivo de fontes.
