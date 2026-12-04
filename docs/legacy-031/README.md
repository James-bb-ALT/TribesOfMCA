# Tribes of MCA 0.3.1-alpha.1 — Forge 1.20.1

**Status:** fontes de mod JavaFML + assets intactos; compilação ForgeGradle e testes no Minecraft **não concluídos**. Última build de dados comprovada pelo usuário: versão que gera a vila pirata pelo Townstead. Nunca instalar os arquivos desta pasta diretamente em `mods/`.

## O que está implementado no código

- Seis culturas e seis perfis de vila (Nórdica, Guarani Mbya, Maia, Hausa, Haudenosaunee e Pirata).
- 10 trajes originais e 38 roupas piratas (48 PNGs); nenhum textura anterior removida.
- Motor de tripulações, capitania, sucessão, lealdade, conspiradores, motins e denúncias.
- Relações diplomáticas entre tripulações, rumores, encontros sociais e brigas não letais.
- Reivindicação de capitania com votação dos aldeões MCA via hearts reais.
- **Novo 0.3.0:** cargo `GUARD` e atribuição automática de um guarda em vilas piratas com 3+ tripulantes. Guardas podem reagir a **monstros que atacaram sua comunidade nos últimos 10 segundos**, se estiverem carregados a até 16 blocos. Não perseguem jogadores nem aldeões neutros por esse mecanismo. Alertas são transitórios, exclusivos por tripulação e dimensão, com máximo de 512 entradas.
- Novo `/tribes officer guard` (capitão jogador, alvo próximo) e `/tribes debug diagnostics` (OP).
- Guarda preserva os AI targets existentes de outros mods quando não são de propriedade deste complemento; não escreve em SavedData de MCA/Townstead/Kingdoms/Capitals.

## Testes offline feitos

- **250 assertions Java 17 aprovadas**, distribuídas em 8 suítes: 29 + 29 + 26 + 19 + 50 + 12 + 32 + 53.
- **8 classes do contrato binário MCA/Townstead** conferidas com `javap` diretamente nos JARs enviados pelo usuário, sem classe/método ausente.
- `python Verificar-Recursos.py`: 6 culturas, 6 perfis, 48 PNGs e JSONs válidos.

Esses números **não** significam que o Forge carregou o mod. A ponte de eventos é código-fonte não compilado com ForgeGradle neste ambiente por indisponibilidade de Maven/Gradle na rede local do executor.

## Como gerar o JAR corretamente

### No Codex ou em Windows

1. Abra a pasta extraída do ZIP como projeto.
2. Use JDK 17 e ForgeGradle 6. Rode `powershell -ExecutionPolicy Bypass -File .\Compilar-TribesOfMCA-Forge1201.ps1`.
3. Corrija quaisquer erros reais de compilação Forge (APIs/eventos/nomes), sem desativar os sistemas. Depois teste cliente, servidor dedicado e mundo de backup.
4. Gere JAR reobfuscado apenas após sucesso, usando `reobfJar`. Não usar o JAR data-only da 0.2.7 como substituto do mod de código.

### GitHub Actions (evita instalação manual de ForgeGradle)

Publique o projeto como repositório GitHub com `build.gradle` na raiz. A workflow `.github/workflows/forge-1201-build.yml` executará os testes e tentará compilar no runner com internet. O JAR aparece em **Actions → Compile Tribes of MCA → Artifacts** **somente se a compilação passar**. Em falhas, baixe o artefato `ForgeGradle-build-log` e entregue ao Codex para correção. Não existe garantia de build bem-sucedida antes da primeira execução.

## Verificação binária de compatibilidade

Se tiver os JARs na máquina:

```powershell
python .\Verificar-APIs-MCA-Townstead.py --mca "C:\caminho\minecraft-comes-alive-7.7.1-beta.5+1.20.1-universal.jar" --townstead "C:\caminho\townstead-0.8.0-1.20.1.jar"
```

## Comandos novos (somente após JAR real compilado)

```mcfunction
/tribes officer guard
/tribes debug diagnostics
```

Outros comandos anteriores permanecem registrados em `TribesOfMCA.java`.

## Regras de integração

- Forge mínimo 47.3.0, Java 17, Minecraft 1.20.1, MCA Reborn 7.7.1-beta.5, Townstead 0.8.0.
- Não converter qualquer aldeão de outra cultura em pirata; `McaCultureBridge` consulta cultura Townstead e identidade MCA.
- Não sobrescrever governos King­doms/Capitals, nem alterar a memória MCA sem permissão do usuário.
- Testar após reload, restart, logout e troca de dimensão; nenhum alerta de guarda é salvo no mundo.
- Dados persistentes usam `data/tribesofmca_politics_v1.properties`, mantendo schema 1.


## Delta 0.3.1: identidade de navio por tags explícitas (Fish of Thieves / Pirates compat)

- Acrescentado `ShipOrigin` para reconhecer exclusivamente `pmca_origin_<identificador>` de um NPC MCA pirata; um `pmca_seapost` sozinho **não basta** para identificar a embarcação. Tags conflitantes ou inválidas são rejeitadas.
- Grupo de **dois ou mais piratas MCA adultos livres** com a mesma origem na mesma dimensão passa a formar uma tripulação NPC autônoma persistente, com capitão e um guarda se houver 3+ membros.
- Um navio diferente (ou outro mundo/dimensão) gera outro UUID, sem fundir crews. Aderir a um grupo não rouba NPCs já vinculados ao Townstead/crews anteriores.
- `/tribes ship inspect` informa a origem do pirata MCA mais próximo e a tripulação associada.
- `/tribes ship register <ship_id>` é **somente OP (2)** e registra dois ou mais piratas **já identificados** como piratas MCA, adultos e livres em raio de 12 blocos. Grava a tag nos NPCs e funda a crew no mesmo comando. Recusa tags conflitantes e tenta reverter tags em falha.
- Tags de navegação/crew do mod original (`pmca_crew_*`) **não são alteradas**; integração com Fish of Thieves é por metadados explícitos, sem API/estrutura verificada. Não nasce navio nem surgem piratas de outros mobs automaticamente.
- Preservados os métodos e a identidade dos grupos MCA de 0.3.0. Mesmo save `schema=1`. Novos grupos têm origem `SHIP_ORIGIN:minecraft:overworld#pmca_origin_*`.
- Novas 53 verificações `ShipCrewsTest`; total **250 assertions Java**, oito suítes, compiladas com Java 17.

### Testar em mundo de cópia, após build real

1. Crie dois piratas MCA adultos livres perto de você (ou use NPCs de uma embarcação compatível, carregada). Execute `/tribes ship register pearl01` como OP.
2. `/tribes ship inspect` deve mostrar `minecraft:overworld#pmca_origin_pearl01` e ID de crew.
3. `/tribes crew status` é apenas para **capitão jogador**; tripulações NPC são inspecionadas por `/tribes ship inspect`. Para tomar o comando, use claim por votação MCA ou OP force se necessário.
4. Registre `pearl02` com outros dois NPCs e verifique que são duas tripulações independentes.
5. Saia/reentre no mundo: as duas crews e capitães devem persistir. Com mais um pirata livre da mesma origem, a crew deve ganhar guarda.
6. Compare com `/tribes crew village`: NPCs que já pertencem à vila MCA não são migrados automaticamente de uma crew preexistente para navio.

Este é **código-fonte experimental**. Sem compilação ForgeGradle e smoke test de mundo não é um JAR de gameplay validado.
