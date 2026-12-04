# Tribes of MCA 1.0.0-rc.1 — estado para fechamento

## Escopo que foi efetivamente implementado em fontes

- Os seis perfis culturais, 48 roupas e 18 projetos NBT, política local, comércio, produção, corredores e eventos continuam presentes.
- Seis novos capacetes/adornos **vestíveis** para humanos e MCA adulto, usando `ArmorItem` e o **renderizador de armadura vanilla já existente no MCA Reborn 7.7.1**. Cada cultura recebe um item, textura da camada `textures/models/armor`, ícone, receita e traduções. As silhuetas são as da armadura Minecraft: **não são modelos complexos personalizados de tricórnios/turbantes**.
- `/tribes wardrobe headgear equip` e `/tribes wardrobe headgear remove`: OP equipa/recolhe apenas sua própria peça em morador MCA adulto já vinculado, sem ocupar slot usado, sobrescrever peças de outros mods ou editar roupa do MCA. Os itens também podem ser dados/craftados para equipar jogadores normalmente.
- `KingdomsPoliticalOperations`: invoca somente a API pública `KingdomsPoliticsApi.get(server)` / `PoliticalService` de Kingdoms 0.3.0. Novações: nomear/remover regente, abrir eleição com dois candidatos, votar e fechar eleição. Todas exigem **comando de jogador** e passam pelo Kingdoms; o resultado verdadeiro é o recibo da API, com revisão, permissão e sucesso/rejeição. Não se reconhece automaticamente o capitão do Tribes como autoridade externa. Não altera arquivos de Kingdoms/Capitals diretamente.
- Permanece a checagem conservadora de claims: se detectar FTB Chunks/OPAC ou outros mods sem ponte testada, **bloqueia construções físicas e mudanças em barris**. Isso previne bypass, não constitui uma integração de permissões.
- A integração existente com MCA Conversations observa resultados reais e oferece 18 assuntos culturais no chat do Tribes. O preview de dados nativos continua separado/experimental: **não injeta botões no menu do Conversations 1.8.0**.

## Bloqueios que ainda não são apenas compilação e QA

Os seguintes requisitos, antes considerados pendências de features, **NÃO** estão integralmente concluídos nesta RC:

1. **GUI nativa MCA Conversations:** os arquivos de diálogo podem ser indexados, mas não há API pública comprovada que conecte os 18 assuntos à categoria inicial e encaminhe as consequências ao CommunityLedger. Não editar `conversations.cat.village.json` do outro mod nem introduzir mixin arriscado sem contrato + teste de runtime.
2. **Claims:** não há JARs/versionamento das APIs do FTB Chunks/OPAC enviados nesta conversa. O bloqueio conservador é intencional; integração de autorização real precisa de versão/contrato e testes com cada provedor.
3. **MCA Capitals:** o JAR 1.3.7 expõe leitura de capital, soberano e herdeiro; não foi comprovada API de escrita apropriada para succession/coronation. Kingoms 0.3.0 cobre operações políticas nativas delimitadas, mas não substitui as regras do Capitals.
4. **Vestíveis geométricos exclusivos:** as seis peças de cabeça usam geometria vanilla (3D de armadura), não modelos customizados com saliências únicas; sprites e texturas são próprios. Se o requisito for um tricórnio de geometria específica, é trabalho de renderer adicional.

Por isso **não é correto afirmar que só falta compilação e testes finais para toda a lista de features**. É possível congelar a 1.0 com o escopo suportado e documentar essas quatro exclusões, ou continuar desenvolvimento quando os contratos faltantes forem disponibilizados.

## Gates para o pacote compilável

1. **JDK 17**, Forge 47.3.0, Minecraft 1.20.1, namespace `tribesofmca`.
2. `python Testar-Nucleo-Multitribo.py`: todas as 48 suítes e regressões; conservar saves existentes.
3. `python Verificar-Recursos.py`: 6 culturas/perfis, 48 PNG roupa, 18 NBT, seis objetos de mão, seis capacetes, 12 receitas, 24 traduções de itens; seis texturas de armadura 64x32 e seis ícones 16x16.
4. `javac --release 17 -d build/syntax-tool tools/JavaSyntaxAudit.java` e `java -cp build/syntax-tool JavaSyntaxAudit .` (parser, **não** é compilação Forge).
5. `python Verificar-APIs-Kingdoms.py --kingdoms <JAR_0.3.0>`, `python Verificar-APIs-Capitals.py --capitals <JAR_1.3.7>`, `python Verificar-Conversations-Native-092.py --jar <JAR_1.8.0>` quando esses JARs estiverem disponíveis. Esses são contratos estáticos.
6. `Compilar-TribesOfMCA-Forge1201.ps1` no Windows JDK 17 (ou GitHub Actions de build) deve executar `clean check build`, `reobfJar`, empacotar os recursos e passar `Verificar-JAR-Forge.py`. Nunca aceitar JAR só de JSON ou renomear o 0.7.
7. Smoke test **cliente e servidor dedicados**, mesmo modpack, sem e com dependências opcionais, análise de erros, resolução de métodos, sincronização e migração; relatório de aprovações por integração.
8. Testes manuais em mundo temporário com backup: cabeça MCA/morador, cores dos acessórios, 18 NBT, barreiras de claims, saves corrompidos, eleições/revisões Kingdoms com permissões reais, morador em combate e multiplayer.
9. Medir TPS/impacto com seis comunidades ativas, inventários grandes, produção e caravanas, verificar que nada carrega chunks à força.

## Métricas de cobertura

PASS apenas para **núcleo puro Java e recursos estáticos**. Sem JAR Forge 1.0.0-rc.1 compilado, sem smoke in-game e sem claims GUI nativos testados. Ver `QA-100-STATUS.md` para a tabela de evidências.
