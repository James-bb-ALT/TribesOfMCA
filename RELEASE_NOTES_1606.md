# Tribes of MCA 16.0.6 — Forge 1.20.1

Esta versão dá formas distintas às estruturas opcionais de Waystones, Spell Engine e Friends & Foes. O santuário de Waystones ganha cobertura e acesso em pedra; o Spell Engine ganha um pequeno estudo com estantes; Friends & Foes recebe um jardim cercado de abelhas com uma estação de cobre. Pisos, pilares, coberturas e cercas acompanham a cultura da vila.

Inclui também as correções da versão 16.0.5: alertas de ameaça restritos à superfície com classificação de inimigos, mínimo de duas casas por vila, portões funcionais nos três perímetros murados e textura Woven Bark Panel mais detalhada.

Os locais das três estruturas são escolhidos por área natural desocupada e mantidos estáveis entre chunks. A validação visual carregou as integrações opcionais e as dependências encontradas no perfil local; o probe confirmou a colocação dos três blocos principais na vila Nórdica do seed 713.

Validação: `gradlew check jar reobfJar` passou. O probe confirmou duas casas, uma peça de portão e três blocos de portão funcionais; os testes também cobrem o limite de superfície dos alertas e a composição habitacional das seis culturas. Capturas reais em `dist/qa-1606/nordic_seed_713/` e relatório em `dist/qa-1606/RELATORIO_QA.md`.

Build local instalada no perfil Optimized fps. Não foi publicada no Modrinth.
