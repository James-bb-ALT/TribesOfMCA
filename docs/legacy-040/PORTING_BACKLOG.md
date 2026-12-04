# Tribes of MCA — backlog após 0.4.0-alpha.1

## Nesta entrega (implementado em código; runtime pendente)

- [x] Estrutura autêntica `fishofthieves:seapost` (verificada na fonte 1.20.1) em vez de tags inventadas.
- [x] Auto-spawn de quatro piratas MCA por estrutura validada e comerciantes vanilla preservados.
- [x] Origem persistente por dimensão/chunk, `pmca_origin_fot_*`, cargo guarda/imediato/contramestre e capitão NPC, compatível com `shipCrew` 0.3.1.
- [x] Arquivo próprio de postos com backup, fail-closed, idempotência de saves, configuração OP para habilitar/desabilitar.
- [x] `/tribes seapost status|enable|disable|scan` na fonte, com verificação de estrutura.
- [x] Testes standalone 308/308, recursos 6/6/48, contrato MCA/Townstead 8/8.
- [ ] **Compilação ForgeGradle real**, reobfJar, cliente e servidor dedicados: bloqueador de entrega instalável.
- [ ] Garantir roupas piratas MCA visíveis em NPCs do seapost via integração efetiva com sistema de vestuário/cultura.
- [ ] QA multiplayer, ciclos de unload/restart, spawn em geometrias reais da estrutura, compatibilidade MCA Mob Compat.

## Próximos marcos

- [ ] **0.4.1**: smoke test in-game, JAR compilado, correções de build/mappings/IA e skins com logs de execução.
- [ ] **0.4.2**: atribuição visual completa de capitão, imediato, contramestre, guarda e marinheiro; gênero/idades/nome.
- [ ] **0.5.x**: MCA Conversations, diálogos de diplomacia e motins reais sem introduzir conversas positivas em NPCs hostis; profissões e trades piratas persistentes.
- [ ] **0.6.x**: compatibilidade com MCA Kingdoms/Capitals e facções/capitais, tratados e relações entre diferentes culturas sem governo duplicado.
- [ ] **0.7.x**: modelos 3D de tricórnios, tapa-olhos, bandeiras, portos e navios conforme dependências e autorização para assets.
- [ ] **1.0.0**: testes de worlds antigos, compatibilidade, performance, documentação, licenças e lançamento.

**Importante:** o Fish of Thieves 1.20.1 confirmado fornece peixes, flora e posto marítimo; não foi comprovada nenhuma API para converter navios móveis ou mobs piratas. A integração de uma embarcação real depende de outros mods/estruturas e de seus JARs exatos.
