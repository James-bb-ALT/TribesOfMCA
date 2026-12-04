# Tribes of MCA 16.0.7 — Forge 1.20.1

Corrige a vila Hausa murada: construções que atravessavam a muralha agora são colocadas inteiramente dentro do perímetro, preservando espaço entre os edifícios. O portão fica dentro da vila e a muralha abre um vão alinhado a ele.

Validação: `gradlew check jar reobfJar` passou. O servidor Forge carregou a versão 16.0.7 e completou a verificação de navegação de uma vila Maya. No primeiro teste, o seed 713 não tinha vila Hausa no raio de busca 4; a tentativa de `/place structure` também não gerou uma. Assim, a geometria Hausa não foi confirmada por captura in-game, e não há comparação visual antes/depois para este seed.
