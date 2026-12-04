# 0.8.1-alpha.1 — Integrações observacionais (Forge 1.20.1)

## Implementado em fonte
- MCA Conversations 1.8.0: leitura somente de resultados efetivos de sessões (incluindo chat sem GUI), validação de contexto (jogador/NPC) e controle anti-replay; mudanças pequenas apenas no vínculo social Tribes, com cooldown persistente.
- Townstead 0.8.0: consulta de profissão e colapso por necessidades; aldeão comprovadamente incapacitado deixa de produzir pontos cívicos virtuais; não altera empregos do Townstead.
- MCA: leitura de vila formal ou próxima (64 blocos), sem chamar operações de atribuição de cultura durante diagnósticos.
- MCA Kingdoms 0.3.0: consulta da identidade civil pública (assentamento de origem e residência, reino, fonte), com suporte para implementações não públicas e sem escrever governos.
- Testes: 31 suítes Java 17; análise de sintaxe do projeto; validação de recursos e contratos binários das dependências reais.

## Segurança e compatibilidade
- Preservadas seis culturas, 48 roupas, 18 estruturas e economia virtual da 0.8.0.
- Saves antigos v1: campo social `nativeAvailableAt` opcional; rejeição de valores negativos e arquivos malformados sem sobrescrita.
- Dependências opcionais são consultadas via reflexão e falham sem produzir falsos eventos sociais.
- MCA Conversations continua dono de hearts, GUI e sessões; Kingdoms/Capitals continuam donos dos governos.

## NÃO concluído
- Build ForgeGradle/reobf JAR 0.8.1; validação in-game e multiplayer.
- Conteúdo novo diretamente na GUI MCA Conversations e integração política de escrita entre mods.
- Economia com itens reais, carreiras MCA/Townstead e construção automática: ficam para a 0.8.2.
