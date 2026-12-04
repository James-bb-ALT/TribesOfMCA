# Backlog 1.0.0-rc.1

### Implementado e validado em fonte
- [x] Paridade das 6 culturas, 48 roupas, 18 NBT, política e sociedade, economia/produção/rotas/eventos herdados.
- [x] Seis equipamentos vestíveis `ArmorItem` (slot HEAD, modelo de armadura Minecraft, texturas e receitas por cultura), comandos de equipar/remover com proteção contra sobrescrita.
- [x] Ponte de regência/eleições via `KingdomsPoliticsApi` com revisões e recibos nativos; operação só solicitada explicitamente por jogador.
- [x] Mecanismos fail-closed de claims, segurança de barris e estruturas, marca `PENDING` persistente.
- [x] CI e verificador de JAR RC; 48 suítes Java de regressão.

### **Pendências funcionais reais** (não confundir com smoke tests)
- [ ] 18 diálogos na GUI nativa do MCA Conversations com efeitos reconhecidos no ledger e contrato de extensão testado.
- [ ] Permissões reais de FTB Chunks/OPAC e outros claims via APIs versionadas; proteção atual bloqueia operações.
- [ ] Escrita de sucessão/coroação via contrato público de MCA Capitals (não localizado na versão 1.3.7 fornecida).
- [ ] Armaduras com formas customizadas (ex. tricórnio) além da geometria 3D vanilla.

### **Pendências de build e QA**
- [ ] JDK17 + ForgeGradle 47.3.0 `clean check build` + `reobfJar`; JAR e SHA256.
- [ ] Cliente e servidor dedicado com modpack real, sem exceções, multiplayer e TPS.
- [ ] Testes finais de roupas, diálogos, claims, economia, governo, estruturas, migrações e inventários.

Ver `RC1_RELEASE_PLAN.md` e `QA-100-STATUS.md`.
