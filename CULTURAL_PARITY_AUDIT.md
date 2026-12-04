# Auditoria retroativa de paridade — 0.2.4 até 0.6.0

## Erro de escopo encontrado nas versões 0.3–0.5

- **0.2.4**: seis culturas e vestuário/perfis em JSON, sem lógica política transversal.
- **0.2.6–0.3.1**: eleição/ordens/motins e guardas implementados majoritariamente no fluxo Piratas; `McaCultureBridge.isPirate` filtrava os demais.
- **0.4.0**: Fish of Thieves seapost, corretamente exclusivo dos piratas por contexto; porém formação MCA via vila continuava pirata-only.
- **0.5.0**: método `talk` rejeitava tudo que não fosse `tribesofmca:pirates`; comandos sociais e recrutamento também.

## Paridade em fonte na 0.6.0

| Cultura | Cultura + vila Townstead | Comunidade MCA | Liderança/guarda/ordens | Social + rumores + motim | Diplomacia intercomunitária | Fish of Thieves |
|---|---|---|---|---|---|---|
| Nórdicos | Sim | Sim | Sim | Sim | Sim | Não aplicável |
| Guarani Mbya | Sim | Sim | Sim | Sim | Sim | Não aplicável |
| Maias | Sim | Sim | Sim | Sim | Sim | Não aplicável |
| Hausa | Sim | Sim | Sim | Sim | Sim | Não aplicável |
| Haudenosaunee | Sim | Sim | Sim | Sim | Sim | Não aplicável |
| Piratas | Sim | Sim | Sim | Sim | Sim | Sim, em código |

### Garantias implementadas

1. `CultureCatalog` exige exatamente os seis IDs oficiais do pacote, sem detecção por proximidade, nome ou etnia.
2. `villageCrew(village,culture,...)` cria comunidades isoladas por cultura e dimensão; IDs e origens legadas dos piratas preservados.
3. `TribesOfMCA` procura NPCs MCA de todas as culturas e agrupa por `(MCA village ID, Townstead culture)`, sem converter aldeões vanilla.
4. Os comandos sociais escolhem qualquer morador cadastrado, não só piratas, e a lógica `talk` aceita as seis culturas.
5. Recrutamento entre culturas é explicitamente rejeitado; troca social é via negociação diplomática.
6. Os efeitos de motins, defesa, brawls não letais, eventos testemunhados e persistência usam o mesmo núcleo Java para todas as culturas.
7. Textos sociais náuticos são exclusivos dos piratas; mensagens neutras são usadas nas demais culturas.
8. Leitura MCA Kingdoms é **somente leitura**; governo, cidades, território e casas continuam nas mãos de MCA Kingdoms/Capitals.

### Limitações honestas

- **Paridade comprovada apenas em fonte e testes Java**, não no Minecraft. MCA e Townstead precisam devolver cultura e identidade de vila corretamente em runtime.
- Não há identidades históricas complexas exclusivas por cultura (conselhos, tradições, costumes, edifícios ou linguagem próprios). Os papéis são nomes de gameplay genéricos e não alegações antropológicas.
- A 0.6.0 não altera liderança política global do Kingdoms/Capitals; diplomacia é interna ao Tribes e pactos não geram guerras reais ou tributos.
- Aldeões sem cultura Townstead atribuída ou sem vila MCA não recebem automaticamente comunidade; `/tribes crew found` dá caminho manual.
- Fish of Thieves seapost não é um comportamento esperado de Nórdicos/Guarani/Maias/Hausa/Haudenosaunee.


## Atualização corretiva 0.6.1

A entrega 0.6.1 aplica as correções de `AUDIT_FIXES_061.md` e os critérios de `SMOKE_TESTS_061.md`. O que foi verificado offline consta em `QA-STATUS.md`; não confundir contratos por `javap` com comportamento in-game.
