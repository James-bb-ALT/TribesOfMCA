# 0.9.0-alpha.1 — mudanças verificadas

## Implementação

- `WorldDynamics.java`: `autonomousTradeEnabled` opt-in por comunidade (padrão `false`), política de troca de itens físicos por NPCs com consentimento bilateral, limitação de cooldown, revogação segura durante transações pendentes.
- `WorldDynamics.java`: `BuildSite` para 18 projetos culturais, autorização/cancelamento, conferência de projeto concluído e reserva física persistente `PENDING` antes de colocar blocos.
- `CommunityStore.java`: serialização opcional dos novos campos no save v1; arquivos 0.8.2 continuam legíveis, sem ativação implícita. Flags inválidas, locais repetidos e coordenadas inválidas são rejeitados sem sobrescrever o arquivo original.
- `TribesOfMCA.java`: motor de automação controlado no tick do servidor, com operadores de armazenamento e construção, limites globais e verificação de presença de trabalhadores adultos próximos; comandos novos e `/tribes doctor` atualizado.
- `AutonomousWorldTest.java`: regressão cobrindo as seis culturas, 18 locais, consentimento, cooldown, falha/recarga, revogação e corrupção de arquivos.
- Metadados, workflow de build, verificador do JAR e scripts de QA atualizados para `0.9.0-alpha.1`.

## Limites obrigatórios

- A sintaxe das fontes foi validada com JDK 17, **não** foi compilada contra Forge/Minecraft. Sem JAR 0.9.0 nesta entrega.
- O usuário escolheu concentrar o QA manual de gameplay no fim. Não alegar que NPCs negociaram ou construíram em jogo.
- Não foram integrados sistemas de proteção de terrenos por terceiros, GUI nativa MCA Conversations, governos de escrita Kingdoms/Capitals ou modelos 3D.
- Logs e pacotes anteriores no diretório `dist/` pertencem **à 0.7.0**, não são prova de execução da 0.9.0.
