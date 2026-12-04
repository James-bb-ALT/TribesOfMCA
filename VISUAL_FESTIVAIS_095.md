# Tribes of MCA 0.9.5-alpha.1 — visual e eventos culturais

## Implementado em código

### Seis acessórios 3D cosméticos

Um item distinto por cultura, registrado via `DeferredRegister<Item>` no mod event bus Forge 1.20.1:

| Cultura | Item `/give` | Nome em português |
|---|---|---|
| Nordic | `tribesofmca:nordic_hall_clasp` | Fecho do Salão Comunitário |
| Guarani | `tribesofmca:guarani_garden_pouch` | Bolsa do Jardim Comunitário |
| Maya | `tribesofmca:maya_study_tablet` | Placa de Estudos |
| Hausa | `tribesofmca:hausa_market_satchel` | Bolsa do Mercado |
| Haudenosaunee | `tribesofmca:haudenosaunee_council_token` | Símbolo do Conselho |
| Pirates | `tribesofmca:pirates_naval_compass` | Bússola da Tripulação |

Cada item possui um modelo JSON **com cubos tridimensionais reais**, uma textura PNG 16x16, nome PT-BR/EN-US e uma receita `crafting_shapeless` de dois ingredientes vanilla. São objetos ficcionais de exibição ou segurados na mão, não representações etnográficas autênticas.

**Limite importante:** os itens NÃO são vestíveis como armaduras, NÃO aplicam skins a aldeões MCA, NÃO são modelos 3D equipados na cabeça/corpo, NÃO têm estatísticas de combate e NÃO substituem as 48 roupas existentes. Modelos vestíveis/render layers próprios seguem como pendência. A renderização exata dos modelos no cliente **não foi testada**.

### Participação presencial nos eventos comunitários

Os 18 resultados de eventos (três por cultura) continuam produzindo pontos cívicos virtuais com o cooldown da versão 0.8.2. Na 0.9.5, um operador pode ativar uma **atividade de reunião opcional**, usando um barril já registrado como local de encontro comunitário.

- Padrão **OFF em saves anteriores**. Ativação requer barril válido da comunidade e OP nível 2.
- Depois de um novo evento, inicia-se uma janela de reunião de **2400 ticks**. Evento descarregado nunca acumula sessões passadas.
- Apenas NPCs MCA adultos, vivos, carregados, da própria comunidade, em estado cívico elegível, sem combate/ordem explícita e com navegação ociosa participam.
- O NPC pode caminhar para o local quando está entre 4 e 12 blocos. Só recebe crédito ao estar a até **4 blocos** da posição do barril. O transporte e o pathfinding permanecem sob controle do MCA.
- Cada NPC pode participar **uma vez por sessão**, máximo de **24 participantes por comunidade/evento**. Participação dá até +2 moral e -1 ressentimento, respeitando 0..100. O evento-base ainda pode conceder +1 moral de forma independente.
- Participantes produzem partículas `HAPPY_VILLAGER` no local quando uma participação válida é registrada. Não há coreografia, festivais com animações customizadas, menu com decisões ou escolha de diálogo.
- `festivalEnabled`, `festivalStartedAt`, `festivalUntil` e IDs dos participantes são persistidos no mesmo arquivo político v1. Ausência desses campos em saves 0.9.4 mantém a função **desabilitada**. Registros inválidos falham fechados.
- O comando `disable` é um kill switch: encerra imediatamente a sessão e preserva o histórico; uma reativação não ressuscita a sessão anterior.

Comandos (após compilar o JAR 0.9.5):

```mcfunction
/tribes festival status
/tribes festival enable <community_uuid>
/tribes festival disable <community_uuid>
/give @s tribesofmca:nordic_hall_clasp
/give @s tribesofmca:guarani_garden_pouch
/give @s tribesofmca:maya_study_tablet
/give @s tribesofmca:hausa_market_satchel
/give @s tribesofmca:haudenosaunee_council_token
/give @s tribesofmca:pirates_naval_compass
```

O estado é independente para todas as seis culturas; o `venue` já existe como depósito vinculado pelo operador em `/tribes economy warehouse bind`.

## Testes automáticos nesta versão

- `FestivalAttendanceTest`: regras de elegibilidade, cooldown, limite de 24, seis culturas, ativação e desativação, save/reload, ausência de duplicação, arquivo corrompido e migração de 0.9.4.
- `CulturalPropCatalogTest`: seis IDs de itens distintos, catalogados por cultura sem confundir acessórios decorativos com armaduras.
- `Verificar-Recursos.py`: seis modelos JSON 3D com pelo menos dois volumes, seis PNG 16x16, seis receitas e nomes nos dois idiomas; preservação dos 48 PNG de roupas e 18 NBT.
- `Verificar-JAR-Forge.py`: exige `CulturalProps.class`, `CulturalPropCatalog.class`, `FestivalPolicy.class` e os novos recursos no JAR final.

## O que falta antes da 1.0

- Compilar com ForgeGradle 1.20.1/47.3.0 sob JDK 17; testar uso dos itens na mão/moldura e particles no cliente, pathfinding de NPCs e servidor multiplayer.
- Criar modelos **vestíveis** em NPCs MCA, com render layer/animação/skins específicas; os objetos atuais são somente decorativos.
- Interações sociais com diálogos diretamente na GUI MCA Conversations; ações governamentais autenticadas em Kingdoms/Capitals; suporte real a APIs de claims.
- QA final com mundos descartáveis antes de instalar em mundo de produção.
