# Estado atual — revisão Guarani 16.0.0-rc.1

Checkpoint de 2026-11-28: revisão implementada e build isolado aprovado (58 regressões). Cenários minimal/terrain/seed2 e persistência nativa MCA aprovados. Entrega local concluída: 56 capturas planas, 30 naturais, três cenários e persistência aprovados. JAR em dist/TribesOfMCA-16.0.0-rc.1-Forge-1.20.1.jar; hashes e equivalência de código/recursos em dist/qa-1600/release-verification.json. Correções finais: vegetação pós-decoração em fila limitada no fim do tick, quatro pilares do celeiro prolongados com as vigas convertidas e fechamento automático da tela inicial Townstead no probe fotográfico. Detalhes atuais em docs/REVISAO-GUARANI-1600.md e dist/qa-1600/README.md. Usar build-qa1600/libs, não a saída build compartilhada. Não apagar trabalho de outras revisões; o registro de materiais e outros arquivos são compartilhados.

Scripts QA em tools/qa1600; clientes novos devem iniciar mudos. Diretório sem Git: entrega local, sem inventar push ou release remota.

Histórico anterior abaixo, preservado para consulta:

# Continuidade — Tribes of MCA 6.0 (em desenvolvimento)

Atualizado em 2026-11-26. Leia este arquivo antes de continuar. O usuário pediu documentação antecipada para permitir troca de agente se acabar o limite.

## Estado imediato

**6.0.0-rc.1 entregue localmente.** Build Java 17 e 56 suítes passaram. Os dois cenários de servidor passaram e as seis vilas foram capturadas no cliente. Veja a seção Entrega no fim deste arquivo para artefatos e limites da validação.

Workspace: `F:\Downloads\TribesOfMCA-0.7.0-alpha.1-Fontes-Completas-Forge1201`.
O diretório não é repositório Git (`git status` falhou anteriormente: sem `.git`). Não inventar remoto, commit, push, tag ou release.

## Pedido atual do usuário

1. Aumentar a complexidade e integrar MCA Crime e os demais addons presentes no perfil **Optimized fps** do Modrinth.
2. Compatibilidade com os geradores de terreno e modificadores de vila do perfil.
3. Criar vilas específicas para os seis povos: nordic, guarani, maya, hausa, haudenosaunee, pirates.
4. Separar o nascimento dos povos por regiões.
5. Criar interações especiais quando membros de outra tribo visitarem a região/vila.
6. Mais diálogos.
7. Substituir a população padrão MCA pelos novos NPCs culturais.
8. Documentar ANTES de implementar cada etapa e atualizar este documento após verificações.

Resposta explícita do usuário sobre migração: **“Novos; migração opcional dos existentes”**. Conversão automática somente em NPCs novos; existentes exigem ação explícita. Preservar UUID, família, corações, inventário, nome, idade, profissão e customizações. Não converter anões nativos nas seis culturas humanas.

## Autorizações e restrições persistentes

- Fazer o trabalho, build e testes autonomamente. EULA já aceita pelo usuário apenas nos ambientes descartáveis de QA.
- Testes por scripts e screenshots. **Não usar CUA/computer-use.** Para ver PNG local usar `view_image`.
- Forge 1.20.1, Java 17. O JAVA_HOME padrão aponta para Java 25 e quebra o Gradle 8.8. Sempre configurar no processo: `$env:JAVA_HOME = Join-Path $env:USERPROFILE '.jdks\temurin-17'`.
- Não modificar o perfil real Optimized fps nem seus saves; copiar os JARs necessários para QA isolado.
- Auxiliares opcionais: Townstead, Fish of Thieves, Simple Dwarves, Dwarf’s Tyranny, MCA Dwarven Legacy e outros addons. MCA continua obrigatório.
- Não afirmar estabilidade, compatibilidade total ou revisão visual sem evidência. Distinguir teste unitário, build, inicialização, jogo e screenshot.
- Versionamento do usuário: correção incremental x.y.Z; grande comportamento x.Y.0; etapa de features X.0.0. Esta rodada é candidata a 6.0.0-rc.1.
- Não usar subagentes: developer atual proíbe delegação sem pedido explícito aplicável.

## Última versão entregue (5.0)

JAR: `dist/TribesOfMCA-5.0.0-rc.1-Forge-1.20.1.jar`.
SHA256: `D8AF3CE84DF518546E00F79A0EB439AE9F92710CB79668E36CE84380DAF442A8`.
Relatório: `dist/qa-500/README.md`.
70 roupas civis por cultura/modelo, 3 líderes por modelo, 21 profissões por modelo; 1.393 PNGs registrados, incluindo históricos. Texturas são variações procedurais de desenhos anteriores, não peças todas desenhadas do zero.
Build Java 17 passou com 53 suítes. Servidor mínimo MCA+Architectury sem Townstead atribuiu cultura/roupa a 30 NPCs. Servidor com stack MCA e anões iniciou. Novas 240 texturas NÃO revisadas visualmente; troca de profissão sem Townstead não validada em jogo. Fish of Thieves não estava instalado na QA 5.0.
Revisão visual 4.0: 144 imagens em `dist/qa-400/visual-concluido`; não prova qualidade das peças novas 5.0.

## Registro histórico das primeiras alterações

1. **Novo** `src/main/java/dev/arandu/tribes/politics/RegionalCulturePolicy.java`
   - Macroregiões fixas de 1.024 blocos (`REGION_SIZE`), `Math.floorDiv` para coordenadas negativas.
   - Seleção determinística seed+região+clima. Climas COAST/COLD/DRY/TROPICAL/FOREST/TEMPERATE.
   - Costa -> piratas, frio -> nórdicos, seco -> Hausa, tropical -> Guarani/Maya; floresta -> Haudenosaunee/Guarani; temperado -> Haudenosaunee/Nordic/Maya.
2. **Novo** `src/main/java/dev/arandu/tribes/RegionalCultures.java`
   - Amostra o biome source real do gerador no centro da macroregião, sem carregar chunk.
   - Usa tags vanilla/Forge e temperatura para aceitar biomas modded.
   - Precisa validar compilação: campos/métodos como `BiomeTags.IS_SAVANNA`, `ServerChunkCache.randomState()` foram escolhidos pela API esperada; build ainda não executado.
3. **Novo** `src/main/java/dev/arandu/tribes/CulturalVillageStructure.java`
   - StructureType via DeferredRegister `tribesofmca:cultural_village`.
   - Codec com StructureSettings, culture e start_pool. Usa JigsawPlacement vanilla.
   - Aceita somente cultura da macroregião; rejeita oceanos/rios no local; amostra nove alturas e rejeita amplitude >7 e terrenos submersos.
   - Ainda SEM JSONs de structure/set/pools e SEM templates NBT. Nada disso foi testado.
4. **Modificado** `NewVillagerCultures.java`
   - Handler preserva loadedFromDisk e marcadores existentes.
   - Nova função package-private `assign(ServerLevel,Mob,boolean migration)`.
   - Prioridade: `tribes_structure_culture` válido -> cultura existente válida -> cultura regional.
   - Escreve `tribes_birth_culture`/`tribes_culture_assigned`, remove `tribes_culture_preserved` apenas após sucesso.
   - Migração explícita muda identidade cultural apenas, preserva roupa sem chamar applyBirth.
   - Nascimento aplica roupa de gênero com 70 escolhas. FOT mantém mecanismo próprio.
   - Removeu leitura antiga de founding_profile por NPC; **risco/decisão a revisar:** pesos personalizados de founding_profile já não governam novos NPCs nessa seleção regional. Documentar ou manter modo configurável antes de finalizar.
5. **Modificado** construtor `TribesOfMCA.java`
   - Registra `new RegionalEncounters()` (**classe ainda NÃO existe**) e `CulturalVillageStructure.TYPES` no mod bus.

Este registro descreve o início da rodada. Os checkpoints posteriores descrevem a implementação atual.

## Inventário real do modpack

Perfil: `%APPDATA%\ModrinthApp\profiles\Optimized fps\mods`.
Foi lido localmente; não precisa pesquisar web para assinaturas já disponíveis.
Addons principais: MCA 7.7.1-beta.5+1.20.1, Townstead 0.8.0, MCA Crime 0.8.0, Conversations 1.8.0, Capitals 1.3.7, Quests 1.7.1, Reputation 0.6.2, Descendants 1.2.5, MobCompat 0.3.0.
Anões: Simple Dwarves 1.2, Dwarf’s Tyranny 1.0.8f; Legacy 0.5.0-alpha.1 está no QA anterior.
Fish of Thieves: `fish_of_thieves-mc1.20.1-v3.4.0-forge.jar` EXISTE no perfil real.
Terrain/vilas: Terralith 2.5.4; Tectonic 3.0.17; Regions Unexplored 0.5.6; TerraBlender 3.0.1.11; Continents 1.1.14; CTOV 3.4.14; Towns and Towers 1.12; Improved Village Placement 1.1.1; Villages and Pillages 2.0.0; Structory 1.3.5; Lithostitched 1.4.12; Cristellib 1.1.6. Há muitos outros mods no pack: **não dizer que todos foram testados**.

## APIs verificadas por javap nos JARs exatos

Java: `%USERPROFILE%\.jdks\temurin-17\bin\javap.exe`.
MCA `forge.net.conczin.mca.entity.VillagerEntityMCA` estende `net.minecraft.world.entity.npc.Villager`.

MCA Crime 0.8.0 — `dev.otectus.mcacrime.api.McaCrimeApi`:
- `static int getApiVersion()`.
- `static Optional<CustodyView> custody(MinecraftServer, UUID)`.
- `static ServiceRefusalView serviceRefusal(ServerLevel, Entity, UUID, String)`.
- `static Optional<CrimePlayerSnapshot> snapshot(ServerPlayer)`.
- `static boolean mayEnforce(LivingEntity, LivingEntity)`.
- `static boolean isWanted(ServerPlayer)`.
`CustodyView` tem `lawful()`, `kidnapping()`, `captiveId()`, `remainingJailTicks()` etc. Presença de custody implica não recrutar/redirecionar/trabalhar com esse NPC.
`ServiceRefusalView`: `refused()`, `kind()`, `reasonKey()`, `repairKey()`.
**Tipos de serviço reais** (`ServiceKind` bytecode): `essential_food`, `essential_shelter`, `trade`, `luxury`, `fence`. Não inventar `social`: tipos desconhecidos retornam permitido. Usar `trade` para comércio e diálogos explicativos para negativa, não bloquear necessidades essenciais.
Api `publicView` exige CrimeCommunityKey; não inventar mapeamento com UUID de comunidade Tribes. Preferir consulta entity-aware acima.
Licença Crime/Reputation/Quests: GPL-3.0-only. Usar reflexão de APIs públicas; não copiar nem redistribuir implementação decompilada.

MCA Reputation 0.6.2 — `dev.otectus.mcareputation.api.McaReputationApi`:
- `static Optional<VillagerOpinion> getVillagerOpinion(MinecraftServer, UUID subject, Entity villager)`.
- `static OpinionResult getVillagerOpinionDetailed(MinecraftServer, UUID subject, Entity villager)`.
`VillagerOpinion`: `opinion()` int, `tierId()` String, `knownIncidents()` int, `basis()` enum.
Usar somente opinião conhecida local ao NPC para texto contextual; não replicar nem inflar reputação.

MCA Quests 1.7.1 — `dev.otectus.mcaquests.api.McaQuestsApi`:
- `static void notifyVillagerConversation(ServerPlayer, Entity)`.
Pode sinalizar uma conversa Tribes REAL aprovada pelo alcance/LOS/cooldown, uma vez, permitindo objetivos do Quests. Não notificar preview/status ou diálogo recusado.
- `publishExternalMapPoints(ServerPlayer,String,List<?>)` existe, mas não usar sem verificar modelos necessários.

Forge/Minecraft mapped jar 47.3.0 local:
`%USERPROFILE%\.gradle\caches\forge_gradle\minecraft_user_repo\net\minecraftforge\forge\1.20.1-47.3.0_mapped_official_1.20.1\forge-1.20.1-47.3.0_mapped_official_1.20.1.jar`.
`Structure.GenerationContext` verificado: registryAccess(), chunkGenerator(), biomeSource(), randomState(), structureTemplateManager(), random(), seed(), chunkPos(), heightAccessor(), validBiome().
`JigsawPlacement.addPieces(context, Holder<StructureTemplatePool>, Optional<ResourceLocation>, int, BlockPos, boolean, Optional<Heightmap.Types>, int)` existe.
`JigsawStructure` é FINAL: não estender. StructureType customizado foi escolhido por isso e para validar região antes de gerar.

## Plano restante — escrever detalhes antes de implementar

### A. Regiões e migração
- Revisar seleção regional e preservar opt-out/config original. Definir modo regional para não ignorar silenciosamente datapacks de founding_profile antigos.
- Criar `RegionalEncounters` (ou separar administração e encontros) com comandos mesclados na raiz `tribes` pelo RegisterCommandsEvent.
- `/tribes region` mostra cultura, centro/região; `/tribes migration preview` lista MCA elegíveis próximos; `/tribes migration apply <uuid>` exige OP, NPC carregado e alcance limitado. NÃO varrer nem converter o mundo todo.
- Testar consistência seed, negativos, fronteiras, biomas modded, antigos e preservação de customizações.

### B. Vilas originais
- Gerar seis templates originais com blocos vanilla para não exigir addons: casas, camas, estações de trabalho, caminhos e espaço comunitário, materiais/plantas diferentes por cultura.
- Não chamar um único prédio de vila. Planejamento: conjunto compacto de 4–6 residências + área comunitária, aproximadamente 49x49; variantes arquitetônicas legíveis.
- NBT 1.20.1 DataVersion3465. `nbtlib` 2.0.4 disponível em `py -3.10`.
- Templates podem conter entidades MCA com tag persistente `tribes_structure_culture`. Verificar idade/adultos, inicialização de genes/roupas, posição no piso, UUIDs únicos por instanciação. Alternativa vanilla + conversor MCA exige provar que preserva os marcadores.
- Gerar JSONs `worldgen/structure`, `structure_set`, `template_pool`, tags de biomas Overworld e tag de estrutura village. Não sobrescrever pools/structures de CTOV/Towns and Towers.
- Structure set comum com seis entradas; exclusão do set vanilla `minecraft:villages` é possível, mas NÃO garante distância a todos os sets externos. Documentar e testar colisões reais.
- Validar terreno inclinado com Tectonic. Inspecionar no jogo: `/locate structure`, geração natural, `/place template` como teste separado. Comando place não prova geração natural.

### C. Visitas e diálogos
- Encontros só entre MCA adultos vivos, próximos, carregados, sem combate/custódia; visitante tem cultura diferente da região e anfitrião tem a local.
- Limitar procura, cooldown persistente nos dados NPC, sem chunk tickets ou escaneamento global.
- Reação: boas-vindas, troca de histórias, convite comercial (somente se já houver pacto autorizado), cautela em rivalidade. Não criar aliança/comércio físico nem agressão automática apenas por cultura.
- Aproveitar ledger `existingRelation(a,b)`, `world().contact(...)` e cooldowns; evitar duplicar pontuação do contato atual.
- Diálogos atuais: `CulturalDialogueCatalog` tem 3 tópicos/cultura (18 total), traduções `message.tribesofmca.cultural.*` em pt_br/en_us. `culturalTopic` passa por `socialChoose` com alcance/LOS/idade/comunidade/cooldown. Aumentar com respostas completas contextualizadas, não só novos títulos.
- Existing test `CulturalDialogueCatalogTest` fixa 18 e 3 por cultura; atualizar verificações de paridade corretamente.

### D. Addons opcionais
- Criar ponte de reflexão Crime com estados ausente / disponível / incompatível e teste com fake API.
- Custódia impede trabalho/navegação comandada pelo Tribes e encontros; serviço trade respeita recusa original no comércio autorizado.
- Reputation enriquece textos com opinião conhecida sem modificar o addon.
- Quests recebe notify apenas após conversa real bem-sucedida.
- Conversations já possui guarda de sessões e leitura; Capitals/Kingdoms já possuem pontes; preservar. Descendants usa entidades MCA com genes/família preservados (não fingir que possui API dedicada nova).
- Registrar matriz honesta por addon: integração funcional / convivência preservada / não testado.

### E. Build, QA e entrega
- Atualizar versão para 6.0.0-rc.1 em build.gradle, mods.toml, manifest, README, `Verificar-Recursos.py`, novas notas/changelog. Não modificar registros históricos 4.0/5.0.
- Build `gradlew.bat build --offline --no-daemon --console plain` com JAVA_HOME17. Testar regras puras e ausência/presença de APIs.
- QA isolada com conjunto mínimo, stack MCA, depois terreno/vilas com dependências reais. Não copiar todo pack client-only para servidor.
- Rodar cliente e capturas via scripts para novas vilas/visitantes quando houver RAM. Não encerrar declarando revisão visual se não executou.
- Copiar JAR final para dist, logs e hashes para dist/qa-600; confirmar hash do JAR testado igual ao entregue.
- Arquivo sem Git: explicar impedimento de publicação, não criar remoto inventado.

## Ferramentas e ambientes existentes

QA raiz: `%TEMP%\tribesofmca-qa-stack`.
- `server/libraries` tem instalação Forge47.4.28; `server/mods` stack antiga4.0 + probe.
- `qa-500-isolated/server` stack MCA+anões+5.0; `server-minimal2` mínimo. Ambos parados ao fim da5.0.
- `qa500-minimal.py`, `qa500-minimal2.py`, `qa500-full.py`: scripts de smoke anteriores. Atenção: reaproveitam nomes de mundos; para6.0 criar diretórios e mundos novos.
- `client` instalação cliente pronta. `launch_client_300.py` copia mods de `server/mods` e probe e pode misturar versões: adaptar antes de executar.
- `probe.init.gradle` e `probe-src/qa` montam JAR de QA separado; não embutir no mod entregue.
- `build-visual-concluido.py` gera script de screenshots4.0, com IDs da rodada anterior. Não executar cegamente no6.0.
- `dist/qa-400/visual-concluido/Capturar-QA400.ps1`: referência de captura PrintWindow, teleporte e verificação de enquadramento.
- `Verificar-Estruturas-070.py` valida somente as18 estruturas civis antigas e não entende todos os tipos NBT. Criar validador separado para vilas novas; preservar checagem histórica.

## Skills usadas e forma de trabalhar

Já lidas nesta rodada: agent-reach, minecraft-forge-1-20-1, minecraft-automated-testing, minecraft-mod-compatibility, minecraft-reverse-engineering, minecraft-world-generation, i-have-adhd, gpt-taste, caveman.
Skill world-generation tem exemplos26.x: NÃO usar esses schemas em1.20.1; conferir JAR vanilla/mapped local.
Resolução via `mcptoon skills resolve` já executada. Web não foi necessária: inventário e APIs locais.
Respostas em português, concisas, atualizações de progresso regulares. Não pedir autorização repetida. Documentar antes de próximos blocos de implementação.

## Próxima ação registrada no plano inicial

Antes de novas alterações, revisar os cinco arquivos da rodada contra este plano; decidir e documentar a configuração de seleção regional versus os founding_profile anteriores. Depois criar a classe ausente RegionalEncounters/administrativa e as pontes Crime/Reputation/Quests, gerar vilas, adicionar testes, compilar. Atualizar esta seção a cada etapa verificada.

## Decisão antes da etapa A/D

- Seleção regional será o padrão em mundos novos, com `regionalCultures=true` na configuração. `false` restaura a política anterior de pesos dos founding_profile; essa leitura será mantida em função separada para compatibilidade de datapacks.
- Migração terá preview e aplicação por UUID, OP nível2, alcance32; somente MCA ainda não gerenciado. Muda cultura e preserva roupa/identidade social. Não sobrescrever cultura existente já gerenciada.
- Crime será consultado só pela API pública: custódia suspende trabalho/encontros; negativa de comércio é respeitada antes da transação. API ausente permite funcionamento normal; API instalada mas incompatível bloqueia operações físicas dependentes até diagnóstico.
- Quests receberá notificação apenas no caminho de sucesso da conversa cultural. Reputation será leitura contextual.

## Progresso A–D (implementado, ainda sem teste de jogo)

- Criadas RegionalEncounters, VisitPolicy, McaCrimeBridge e McaSocialAddons. Corrigida a referência faltante no construtor.
- Regiões com opção `regionalCultures=false` para restaurar os founding_profile antigos.
- Migração preview/apply por UUID, alcance32, OP2, cultura somente; custódia bloqueia.
- Visitas observadas entre NPCs próximos, com cooldown persistente de um dia; quatro reações. Nenhuma aliança, item ou agressão é criada pela visita.
- Crime consultado para suspender atividades de NPCs em custódia e recusar comércio quando a API nega; Quests notificado após conversa cultural bem-sucedida; Reputation exibe opinião local conhecida.
- Geradas seis vilas originais de49x49, quatro casas e oito habitantes/camas por vila, com áreas centrais distintas. Templates e JSONs em src/main/resources; manifesto docs/villages-600.json. O gerador original é tools/Gerar-Vilas-600.py.
- Catálogo expandido para54 temas com respostas PT/EN; gerador tools/Gerar-Dialogos-600.py.
- Primeira compilação falhou apenas por imports faltantes McaCrimeBridge/McaSocialAddons em TribesOfMCA; imports adicionados. Nova compilação pendente.
- Atenção: a integração de visitantes é reação/memória/mensagem, não IA de viagem autônoma. Convite de comércio não realiza troca.

## Correção de projeto antes da QA de mundo

Entidades de templates podem ser gravadas durante worldgen e entrar no ServerLevel como loadedFromDisk. A política distingue nossos nascimentos marcados por `tribes_structure_culture`: eles recebem inicialização cultural uma única vez mesmo nesse primeiro carregamento; MCA antigos sem esse marcador continuam preservados. Isso precisa de teste natural, não só summon.

## Plano antecipado da QA 6.0

Criar probe separado em tools/qa600, nunca no JAR do produto. Cenários: carregar seis estruturas e48 moradores de templates; verificar inicialização cultural/roupas; preservar entidade antiga no evento de carregamento; migração explícita; Crime com API real (sem custódia) e testes falsos para recusa; descoberta e geração natural de uma vila com seed fixa. Depois repetir com terrain/village mods reais e capturar cliente via script. Colocação de templates em bancada e geração natural terão resultados separados.

Build completo encontrou uma regressão real no diagnóstico do preview nativo de Conversations: ele passou a esperar54 respostas em um pacote histórico com18. Foi criada `nativePreviewTopics()` para manter o contrato do preview antigo e separar os54 diálogos Tribes; nova execução do build em andamento.

## Checkpoint verificável — build

`QA-600-build.log`: BUILD SUCCESSFUL em39s, 65 tarefas,56 suítes independentes. O catálogo nativo de Conversations permaneceu com18 respostas históricas; o catálogo Tribes tem54 temas/respostas. Validador de vilas passou para todos os seis templates. Isso ainda não é validação in-game.
Probe novo em tools/qa600/java/qa/Probe.java, resources e probe.init.gradle, compilação separada em andamento. Não usar probe antigo4.0: ele cria NPCs automaticamente e contaminaria os testes.
## Retomada em 26/11

O build da 6.0 e o probe separado compilaram. A primeira execução falhou antes de carregar mods porque jopt-simple faltava na instalação Forge de referência. A cópia isolada será complementada a partir do cache do cliente. Em seguida, rodar minimal e terrain e registrar resultados.

A primeira rodada mínima colocou as seis vilas e registrou oito nascimentos maias, mas só quatro estavam carregados na leitura após 40 ticks. O probe passará a manter os chunks das estruturas carregados durante a medição. A rodada com terreno usará outra porta para permitir execução simultânea.


## Checkpoint em jogo em 26/11

A segunda rodada mínima confirmou os seis templates, 48 moradores com cultura e roupa, registro de 1.393 roupas, funcionamento sem MCA Crime, preservação no evento de carregamento e migração explícita mantendo nome e roupa. A busca natural segue em execução. O primeiro terrain parou por conflito de porta com minimal. O script agora usa 25577 para minimal e 25578 para terrain. A segunda rodada terrain já carregou a pilha de mods e está iniciando o mundo.

### Segundo resultado com terreno e addons

O servidor terrain iniciou com o subconjunto listado em `dist/qa-600/terrain/mods.json`. Confirmou os seis templates, 48 moradores, registro de roupas, preservação e migração explícita. A ponte real do MCA Crime respondeu AVAILABLE em custódia e comércio permitido. A busca natural ainda está rodando em ambos os cenários. Esse teste não cria prisão ou recusa de serviço real, e não cobre o perfil completo.

### Correção antes do novo teste natural

O bytecode de JigsawPlacement 1.20.1 mostra que a função que adiciona as peças retorna sem registrar a peça inicial quando a profundidade é zero. Isso explica a busca longa com templates válidos. Alterar para profundidade 1, com o mesmo pool de peça única sem conectores, e reforçar o carregamento do entorno natural no probe. Recompilar e repetir minimal e terrain.

### Compatibilidade exercitada nesta rodada

Os manifestos de `dist/qa-600/minimal` e `dist/qa-600/terrain` registram os JARs usados e seus hashes. O cenário terrain usa os addons MCA selecionados, Fish of Thieves, os dois mods de anões e a pilha de geração do perfil. O teste executa a consulta de Crime sem caso aberto. Conversations, Capitals, Descendants, Mob Compatibility, Fish of Thieves e os mods de anões participam da inicialização e da criação dos aldeões, com suas funcionalidades específicas ainda fora da cobertura. Reputation e Quests têm integração no caminho de diálogo, ainda sem sessão de jogador testada nesta rodada.

### Geração natural confirmada no cenário mínimo

Após trocar a profundidade do jigsaw para 1, o servidor mínimo encontrou uma vila na seed 713, em X=16 e Z=-480, e confirmou oito moradores naturais com cultura igual à do template. O cenário terminou com ALL_PASS. Build final passou novamente com 56 suítes. O servidor terrain com o mesmo JAR está em execução.

### Plano de captura antes da QA visual

A captura será feita pelo próprio framebuffer do Minecraft, usando a API Screenshot em um probe exclusivo de QA. Um cliente local em modo espectador passa pelas seis vilas colocadas em bancada. As imagens serão examinadas para confirmar arquitetura, caminhos e enquadramento. O JAR de produção permanece idêntico ao que passou no cenário mínimo. A captura só será publicada se o cliente entrar no mundo e as imagens forem verificadas.

### Checkpoint após o teste com terrain

O cenário terrain com o JAR corrigido terminou com código 0 e ALL_PASS. Seed 713, vila natural em X=-448, Z=-352, oito moradores de cultura compatível. No mesmo cenário, os seis templates de bancada foram colocados no servidor e inicializaram 48 moradores. Consultas MCA Crime AVAILABLE para custódia ausente e comércio permitido. A versão 6.0 é empacotável com esse resultado. Captura visual separada em execução por `py -3 tools/qa600/visual.py`.

A primeira captura parou antes de abrir o cliente porque o cache antigo de QA perdeu bibliotecas do Forge e o JAR vanilla. O script passa a resolver caminhos ausentes com os arquivos de mesma versão do cache local do Modrinth, sem instalar ou alterar o perfil do usuário.



O cliente chegou a carregar Forge, mas o nome 1.20.1-47.4.28.jar do cache fez o ModLauncher enxergar o Minecraft vanilla duas vezes. A cópia isolada agora usa o nome 1.20.1.jar esperado pela lista de exclusão do Forge. A validação dos servidores e o JAR do mod não mudaram.

A captura chegou à tela de aviso do Forge. O usuário enviou a imagem que identifica o qa600-probe-1.0.jar sem metadados de recursos. Adicionar pack.mcmeta com formato 15 ao probe e reconstruir apenas esse JAR.

Metadados do probe corrigiram a tela de aviso. O fluxo Quick Play iniciou a conexão, mas o servidor ainda não registrou login. A próxima tentativa usa o mesmo fluxo de conexão Forge empregado na QA 4.0: consulta de status, dados de Forge e tela de conexão normal. Desligar a rodada anterior antes de iniciar uma nova.

A captura do estado da janela por script confirmou a tela inicial de acessibilidade do Minecraft em um perfil novo. O launcher de QA preenche exclusivamente as opções descartáveis do cliente para deixar essa tela já dispensada e evitar pausa sem foco. Não muda as opções do perfil real.

Captura confirmada pelo cliente real. A primeira imagem mostrou avisos de entrada sobre parte da vila. O probe aguarda dez segundos em jogo, oculta HUD e pula o tutorial no cliente descartável antes de capturar. O cenário visual pulou a busca natural na repetição, que já passou separadamente nos cenários minimal e terrain.

## Entrega 6.0.0-rc.1 em 26/11

- JAR entregue em `dist/TribesOfMCA-6.0.0-rc.1-Forge-1.20.1.jar` com o mesmo SHA-256 dos dois cenários de servidor que passaram.
- QA registrada em `dist/qa-600/README.md`. Os cenários minimal e terrain terminaram com ALL_PASS e código 0. O cliente entrou no servidor visual, produziu seis PNGs válidos e a prancha em `dist/qa-600/visual/vilas.png` foi conferida.
- A captura visual usa estruturas em bancada acima do chão, enquanto a geração natural foi verificada pela localização e população no servidor.
- Os testes específicos ainda abertos são visitas e diálogos em uma sessão de jogo, incluindo progresso real no Quests, reação à opinião Reputation e recusa real do Crime. A pilha instalada inteira não foi exercitada. As visitas são reações a encontros locais e não implementam viagens autônomas.
- O workspace continua sem Git. A entrega é local.


## Rodada 7.0 — arquitetura modular

O usuário avaliou os layouts da 6.0 como simples e pediu módulos independentes. A pesquisa, referências de imagem e critérios estão em `docs/VILAS-MODULARES-700.md`. A 6.0 é a linha de base para compatibilidade, spawn, diálogos e migração. A 7.0 vai substituir a montagem das vilas em chunks novos com pools jigsaw próprios, mantendo leituras dos pools e templates antigos. Usar o gerador e o QA registrados no documento.

### Entrega e testes da 7.0

Build Java 17, 56 suítes, validador de recursos e verificador dos 72 módulos passaram. Os cenários minimal e terrain tiveram ALL_PASS e encerramento limpo. Jigsaw montou 13/13 para cada estética em ambos os cenários. As vilas naturais Haudenosaunee tiveram sete moradores com cultura e trajes. O MCA Crime respondeu no subconjunto terrain. O JAR em `dist/TribesOfMCA-7.0.0-rc.1-Forge-1.20.1.jar` tem SHA igual ao JAR das duas execuções. O relatório está em `dist/qa-700/README.md`. A captura da vila natural está em execução com `tools/qa700/visual.py`. A 7.0 redesenha a geração das vilas, aproveitando as mecânicas de spawn, diálogo e visitas da 6.0. A matriz não valida cada addon instalado nem os fluxos sociais em sessão.

### Checkpoint final da 7.0

Artefato local `dist/TribesOfMCA-7.0.0-rc.1-Forge-1.20.1.jar`. A versão final inclui a separação dos conectores de entrada/saída e o filtro de superfície para vilas de interior, corrigidos durante QA. As 56 suítes e os dois cenários de servidor passaram. A seed 713 gerou Haudenosaunee no cenário mínimo, X=624 Z=576, e nórdicos no cenário Optimized FPS selecionado, X=16 Z=-480. Os dois mundos tiveram 13 peças e sete moradores com cultura e vestuário. O cliente capturou a vila natural Haudenosaunee em terra e seu hash foi conferido com o JAR entregue. Links, referências e limites no relatório `dist/qa-700/README.md` e no catálogo `docs/VILAS-MODULARES-700.md`. Não existe repositório Git local. Prioridade de continuidade: validar funções sociais em sessão, ampliar amostra de terreno dos outros estilos e testar os fluxos nativos dos addons separadamente.

## Rodada 8.0 — aldeia Guarani

A prancha do usuário orienta oito edifícios em seis categorias, com três tamanhos de oga. Plano e validação em `docs/VILA-GUARANI-800.md`.

A 8.0.0-rc.1 foi entregue localmente. Validação estática, build, montagem dos seis povos, geração Guarani natural nos dois cenários e sete capturas reais concluídos. JAR e evidências em `dist/qa-800/README.md`. Os IDs legados e os 72 templantes anteriores foram verificados. A pasta permanece sem repositório Git.

## Rodada 9.0 — atribuição nativa

Plano e instruções para os templates em `docs/CASAS-PROFISSOES-900.md`. `VillageStarterAssignments` e o gerador compartilhado aceitam moradores de qualquer uma das seis culturas. Guarani declara sete vagas. As outras culturas podem ativar o fluxo quando forem definidos os ofícios e os postos de cada vila.

A 9.0.0-rc.1 passou nas 56 suítes e nos dois servidores. Foram conferidos sete moradores, sete camas, sete postos, a distribuição de ofícios e os registros no MCA durante o jogo e no save dos dois mundos. JAR em `dist/TribesOfMCA-9.0.0-rc.1-Forge-1.20.1.jar`. Evidências e comandos em `dist/qa-900/README.md`. A cópia de trabalho está sem repositório Git.

## Rodada 10.0 — vila Haudenosaunee

Projeto e validação em `docs/VILA-HAUDENOSAUNEE-1000.md`. A 10.0.0-rc.1 implementou a vila modular, a paliçada com portão de duas torres e os vínculos nativos de sete moradores. Quatro são agricultores, dois flecheiros e um pastor. Os dois servidores e os saves passaram. O relatório e as capturas estão em `dist/qa-1000/README.md`. A pasta está fora de um repositório Git.

## Rodada 11.0 — cidade hauçá
Plano em docs/VILA-HAUSA-1100.md. Implementar a prancha e validar casas e trabalhos MCA.

A 11.0.0-rc.1 foi concluída. Build com 56 suítes, dez templates hauçás, 95 templates históricos preservados. Ambos os servidores passaram com sete camas e postos distintos, incluindo registros MCA nos saves. Quatro agricultores, dois pastores e um açougueiro. Onze capturas revisadas em dist/qa-1100/visual/construcoes.png. Relatório em dist/qa-1100/README.md. JAR em dist/TribesOfMCA-11.0.0-rc.1-Forge-1.20.1.jar. Sem Git local.

## Rodada 12.0 — vila maia
Plano em docs/VILA-MAIA-1200.md. Construir os módulos da prancha e validar geração e vínculos MCA.
 
A 12.0.0-rc.1 foi concluída. Dez templates novos e 13 peças na cidade maia. Templo, palácio, quadra, observatório, três casas, altar e oficina. Os dois servidores passaram com 80 degraus de altura livre e sete vínculos nativos MCA. Quatro agricultores, dois pedreiros e um pastor, confirmados também nos saves. Build passou nas 56 suítes. JAR em dist/TribesOfMCA-12.0.0-rc.1-Forge-1.20.1.jar, relatório e dez capturas em dist/qa-1200/README.md. A vegetação limita alguns ângulos, principalmente a fachada da casa pequena. A pasta segue sem Git.

## Rodada 13.0 — vila nórdica
Plano em docs/VILA-NORDICA-1300.md. Montar a prancha e validar geração, vínculos MCA e capturas.

## Rodada 14.0 — vila pirata
Pedido para continuar os povos restantes. Plano em docs/VILA-PIRATA-1400.md. Finalizar a validação nórdica e construir a vila pirata modular.
 
Na entrega 14.0, a validação nórdica passou nos dois servidores e nos saves. Quatro agricultores e três armeiros mantiveram sete camas e sete postos distintos. As capturas da vila nórdica estão em dist/qa-1300/visual/construcoes.png e usam o JAR 14.0.
 
A 14.0.0-rc.1 concluiu as vilas nórdica e pirata. Ambas passaram nos cenários mínimo e Optimized FPS selecionado, com quatro saves conferidos e sete moradores por mundo. Nórdicos com quatro agricultores e três armeiros. Piratas com três pescadores, dois pastores e dois açougueiros. Build com 56 suítes. Vinte templates novos entre as duas etapas. O JAR final está em dist/TribesOfMCA-14.0.0-rc.1-Forge-1.20.1.jar. Relatório principal em dist/qa-1400/README.md. Capturas nórdicas em dist/qa-1300/visual/construcoes.png e piratas em dist/qa-1400/visual/construcoes.png. Barco estático. As vistas aéreas têm chunks distantes incompletos nas bordas. Os seis povos agora usam seus conjuntos modulares. A pasta segue sem Git.

## Rodada 16.0 — revisão arquitetônica Guarani em andamento

Pedido integral e status em docs/REVISAO-GUARANI-1600.md. Biblioteca estática ArchitecturalBlocks e geradores Gerar-Materiais-Arquitetura-1600.py/Gerar-Guarani-1600.py implementados. Oito protótipos rev16_ preservam os templates antigos e os sete moradores com seus jobs. A geração ativa ainda é a anterior. Versão de trabalho 16.0.0-dev.1. Verificar-Recursos passou; build em QA-1600-dev-build.log. Ainda faltam refinamento artístico, geometria dos detalhes, terreno/vegetação/caminhos, pools novos, testes in-game e prancha comparativa. Não declarar tarefa concluída nem pontuação visual de 90%. O novo anexo contém só texto; referência arquitetônica está na conversa anterior, sem arquivo local identificado. A entrega 15.0 abaixo continua sendo a versão validada disponível em dist.

## Rodada 15.0 — porto caribenho e navios

A 15.0.0-rc.1 foi concluída. Plano e arquitetura em docs/PORTO-NAVIOS-1500.md. Treze templates novos, 148 modulares no total e 135 anteriores preservados. Seis edifícios da prancha, duas casas, praça e cantos. Chalupa, bergantim e galeão estáticos surgem no oceano com 3/5/7 piratas MCA. Sete moradores no porto. Apenas blocos vanilla.

Build com 56 suítes aprovado. Minimal e terrain passaram na seed 713, incluindo as três embarcações naturais, altura/água, 22 casas e 22 postos nativos com profissões iniciais. Os saves confirmaram esses vínculos. A recarga separada passou com 22 moradores vivos, casas MCA, cultura e tripulações a bordo. A stack alterou carreiras para guardas, arqueiro e desemprego; a atribuição inicial não congela profissões nem reverte mudanças posteriores.

VillageStarterAssignments aceita tribes_initial_structure e tribes_initial_building. A análise MCA decide se o tipo preferido está disponível; a execução usa processBuilding pela API pública. Isso resolve a ambiguidade fishermans_hut/big_house com Townstead e preserva a classificação automática do MCA base. Os chunks são aguardados antes da leitura do cômodo. Moradores em terra são procurados pelo HOME e podem visitar arredores; tripulantes devem permanecer fisicamente a bordo.

Corrigidos o desnível do jigsaw, quartos da residência do capitão, escada da varanda sob o beiral, passarelas de defesa e estados laterais de cercas e muros. Dezesseis capturas finais revisadas em dist/qa-1500/visual/construcoes.png. Fotos das tripulações usam poses somente no mundo descartável após a checagem de IA ativa. O cliente visual é mínimo; 30 JARs selecionados do Optimized FPS foram testados no servidor. O perfil completo do cliente não foi validado nesta etapa.

JAR final em dist/TribesOfMCA-15.0.0-rc.1-Forge-1.20.1.jar. SHA-256 c47b588d3e67412d6de0ce844fd17a365d4d697563eb9f875a5b020377cea9c6. Relatório em dist/qa-1500/README.md, cenários em minimal/terrain/visual/reload. Reproduzir com tools/qa1500, Gerar-Porto-Navios-1500.py e Verificar-Porto-Navios-1500.py. recheck.py --verify usa porta 25580 e verifica a recarga. Probes exclusivos de QA, excluídos da produção. Sem Git local; entrega feita em arquivos, sem publicação remota.
