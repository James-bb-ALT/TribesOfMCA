# Sistema cívico multitribo — 0.7.0-alpha.1

**Alvo:** Forge 1.20.1, Java 17, MCA Reborn 7.7.1-beta.5, Townstead 0.8.0.

## Sem promessas de produção histórica

As profissões, projetos e construções são **interpretações de gameplay**, não afirmações de reconstrução histórica ou etnográfica. O conteúdo foi organizado para conferir identidade funcional às seis culturas **sem atribuir características morais ou comportamentais inatas** a qualquer povo. As construções são estruturas simples estilizadas, sem locais sagrados, itens ou entidades.

| Cultura | 3 profissões cívicas | 3 projetos NBT |
|---|---|---|
| Nórdicos | Construtor naval, provedor, cronista | Salão comunitário, oficina, atracadouro |
| Guarani Mbya | Cultivador, artesão, mediador | Jardim comunitário, espaço de artesanato, espaço de encontro |
| Maias | Construtor, cultivador, observador | Mercado, praça, espaço de estudos |
| Hausa | Comerciante, tecelão, cultivador | Mercado, oficina têxtil, pátio comunitário |
| Haudenosaunee | Cultivador, mediador, carpinteiro | Casa comunitária, espaço de conselho, horta |
| Piratas | Navegador, carpinteiro naval, cozinheiro | Doca, depósito de provisões, posto de vigia |

## Mecânica realmente implementada

1. A cada varredura de NPCs carregados próximos a jogadores, o núcleo encontra moradores MCA adultos e civis, não hostis, pertencentes a uma comunidade existente. Não cria profissões vanilla nem substitui IA, memórias ou NPCs.
2. Profissões são atribuídas de forma estável e persistida por UUID. O líder jogador pode reatribuir a profissão do **morador civil mais próximo da própria comunidade**. Só as três profissões da cultura são válidas.
3. Uma vez por 1.200 ticks, civis efetivamente carregados produzem **pontos virtuais** de alimento, materiais e conhecimento. Há contribuição comum mínima de 1 ponto por recurso para permitir desenvolvimento em comunidades pequenas. Trabalhos especializados geram bônus de 3 a 5 pontos. **Não são itens reais** e não alteram inventários ou comércio vanilla.
4. Cada cultura possui três projetos com custos distintos; o primeiro incompleto inicia automaticamente quando existem trabalhadores. Líderes podem selecionar outro projeto, mas não repetir o concluído.
5. Ao cumprir os custos, o projeto é registrado uma única vez, concede +4 moral e -2 ressentimento aos moradores vivos, e registra `CIVIC_PROJECT_COMPLETED` no histórico político. Não modifica terrenos automaticamente. Os dados do projeto e o histórico político usam **o mesmo arquivo e a mesma operação de salvamento atômico**.
6. A produção pausa durante conflito político; somente civis não rebelados e efetivamente carregados são contabilizados. Não há simulação offline nem multiplicação de produção após reiniciar o mundo. Um máximo de 32 civis por comunidade recebe crédito a cada ciclo; estoques têm limite de 500 por recurso.
7. Após três projetos concluídos, a produção para; não cria dados ou gravações periódicas desnecessárias.

## Comandos preparados (somente após compilar)

```mcfunction
/tribes civic status
/tribes civic catalog
/tribes civic assign <profissao_id>
/tribes civic project <projeto_id>
```

Use `/tribes civic catalog` para descobrir os IDs oficiais da cultura de sua comunidade. O comando `assign` opera sobre o civil adulto mais próximo a até 10 blocos e exige liderança da própria comunidade. O comando `project` também exige liderança.

## 18 templates físicos NBT

Os arquivos residem em `src/main/resources/data/tribesofmca/structures/civic/<cultura>/<projeto>.nbt` e o manifesto detalhado está em `docs/civic/template-manifest.json`.

Exemplo para um operador, **em uma área vazia de teste**:

```mcfunction
/place template tribesofmca:civic/nordic/community_hall ~ ~ ~
/place template tribesofmca:civic/guarani/community_garden ~ ~ ~
/place template tribesofmca:civic/maya/market ~ ~ ~
/place template tribesofmca:civic/hausa/textile_workshop ~ ~ ~
/place template tribesofmca:civic/haudenosaunee/community_house ~ ~ ~
/place template tribesofmca:civic/pirates/dock ~ ~ ~
```

`/place template` é um comando vanilla do Java Edition com permissão OP nível 2. **A colocação pode sobrescrever blocos**; não execute sobre casas ou builds. Templates não contêm entidades, blocos de comando ou inventários. As posições/variantes existem nos nomes exatos retornados por `/tribes civic catalog`.

## O que ainda NÃO está implementado

- Construção física automática ao concluir projetos; nenhum projeto altera o mundo sem ação do operador.
- Economia de itens, trocas físicas ou profissões registradas no MCA/vanilla. Os pontos de produção são internos ao sistema cívico.
- Equipamentos 3D interativos e modelos culturais personalizados; continuam pendentes.
- Integração nativa completa com a interface do MCA Conversations.
- Coordenação política com APIs mutáveis de Kingdoms/Capitals.
- Validação completa de produção cívica em ticks, servidor dedicado, multiplayer e renderização visual. A compilação ForgeGradle e o smoke de cliente de produção estão registrados no QA atual.

## QA reproduzível

```powershell
python Testar-Nucleo-Multitribo.py
python Verificar-Estruturas-070.py
python Verificar-Recursos.py
```

O JAR JavaFML **0.7.0-alpha.1** foi compilado e reobfuscado com Forge 47.3.0. O smoke de cliente de produção e os testes pendentes constam em `QA-STATUS.md` e nos relatórios em `dist/`.
