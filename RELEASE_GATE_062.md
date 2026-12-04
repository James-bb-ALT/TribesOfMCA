# Tribes of MCA — critérios de entrega da 0.6.2 (Forge 1.20.1)

## Status honesto

Esta entrega NÃO elimina todos os bloqueios; não existe JAR 0.6.2 validado.
ForgeGradle depende de `maven.minecraftforge.net` e a sessão de desenvolvimento não resolve esse domínio (curl code 6). Testes Java standalone, análise sintática e `javap` NÃO são compilação JavaFML, testes de cliente, servidor ou multiplayer.

## Correções incrementais nesta versão

- 6 culturas: vestuário manual com 2 variantes neutras de cada cultura não pirata; preserva roupa pré-bloqueada pelo MCA. Comando OP `/tribes wardrobe apply a|b`.
- Diagnóstico de catálogo MCA `/tribes wardrobe status`: número de texturas Tribes realmente registradas, esperado 48/48. Nenhuma imagem é forçada se o carregador não reconheceu o ID.
- Menu social clicável `/tribes social menu`, com comando por UUID, distância <=8 blocos, mesma dimensão, adulto, comunidade válida, NPC vivo, sem alvo de combate e linha de visão. É menu de chat, NÃO interface nativa MCA Conversations.
- Carregamento de saves fail-closed: booleans `true/false` estritos, UUIDs de comunidade/membro sem duplicatas. Regressão sobre dados corrompidos e preservação do arquivo original.
- Stress test offline: 120 comunidades, 1.200 NPCs, 1.100 vínculos sociais, 220 relações diplomáticas; serialização e leitura do arquivo de 2.110.842 bytes.
- Execução automática de todas as 19 suítes Java; parser sintático de todos os arquivos `.java` com Java 17; verificador do JAR impede publicar arquivo `lowcodefml` de culturas como mod JavaFML funcional.

## Gate obrigatório para publicar JAR

1. No Windows (JDK 17, Python 3, rede): `powershell -ExecutionPolicy Bypass -File .\Compilar-TribesOfMCA-Forge1201.ps1`.
2. No GitHub, após colocar este repositório completo em um repositório próprio, executar `.github/workflows/forge-1201-build.yml` no Actions.
3. Após `./gradlew --no-daemon clean check build`, verificar `reobfJar`, inspeção `Verificar-JAR-Forge.py --jar <artefato>` e modId `tribesofmca`, versão `0.6.2-alpha.1`.
4. Rodar um servidor dedicado e cliente Forge 1.20.1-47.3.0 com MCA 7.7.1-beta.5 e Townstead 0.8.0; confirmar carregamento sem exceptions e comandos `/tribes`.
5. Seguir `VALIDACAO_REAL_062.md` e não publicar como estável sem os cenários de seis culturas, FOT, persistência e multiplayer.

`Verificar-JAR-Forge.py` verifica o pacote, **não prova que as classes referenciam métodos Forge corretos ou que o jogo iniciou.**

## Pendências que continuam abertas

**P0:** compilação JavaFML/reobf real, corrigir erros de mapeamento que surgirem, iniciar cliente e servidor dedicado, salvar e recarregar mundos reais 0.5/0.6 e multiplayer simultâneo.

**P1:** UI nativa MCA Conversations (não sobrescrever diálogos globais), IA de guardas/motins sob outros goal selectors/mods, renderização/sincronização visual das 48 roupas, Kingdoms/Capitals com autorização de API, consistência dos dados após crash de servidor real.

**P2:** equipamentos 3D, profissões particulares, arquitetura, economia, sistemas culturais específicos e conteúdo próprio para cada uma das cinco culturas não piratas; testes em modpack completo e benchmark de TPS em servidor.

Não falsificar resultado de build nem atribuir sucesso de QA in-game ao parser sintático ou ao teste de modelos de domínio.
