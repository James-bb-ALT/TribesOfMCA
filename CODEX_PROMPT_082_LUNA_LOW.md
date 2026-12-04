# Prompt para Luna Low — Tribes of MCA 0.8.2-alpha.1

Você receberá o ZIP com **o projeto completo 0.8.2**, não código isolado. Seu objetivo é finalizar o build JavaFML reobfuscado do Forge 1.20.1 e corrigir erros concretos de API, **sem refatorar a arquitetura inteira**. O usuário fará testes manuais no Minecraft ao final.

**Executar literalmente o plano `CODEX_HANDOFF_082.md` incluído no ZIP.** Leia também `PHYSICAL_MARKET_082.md` e `QA-STATUS.md` para conhecer os limites de segurança.

### Ordem de trabalho sem planejamento adicional

1. Java 17. Inspecione `build.gradle`, `gradle/wrapper/gradle-wrapper.properties` e `META-INF/mods.toml`; versão alvo 0.8.2-alpha.1, Forge 47.3.0, Minecraft 1.20.1. Não trocar mappings/versões arbitrariamente.
2. Execute `python Testar-Nucleo-Multitribo.py`. **34 suítes** e 6 culturas devem passar. Não pular testes.
3. Execute `python Verificar-Recursos.py`, compile `tools/JavaSyntaxAudit.java` e rode o parser para todos os `.java`. Confirmar 48 roupas/18 NBT.
4. Tente build real pelo wrapper `./gradlew --no-daemon --stacktrace clean check build` (ou script PowerShell no Windows). Corrija **apenas** erros reproduzidos. Leia o primeiro diagnóstico relevante no log, encontre a assinatura certa e altere o menor trecho possível. Se falhar por download/DNS, registrar e parar tentativas redundantes.
5. Classes novas que exigem inspeção de types: `PhysicalBarterAdapter.java` (`ItemStack.matches`, `BarrelBlockEntity`, `BuiltInRegistries.ITEM`, `ResourceLocation`), `TribesOfMCA.java` (`ServerPlayer.pick`, `BlockHitResult`, `BlockPos.distSqr`, árvores de comandos, `Mob.getNavigation`, preflight NBT) e `WorldDynamics.java`/`CommunityStore.java` (persistência de depósitos, `PENDING`, resultado do evento). NÃO remover validação, não permitir barris compartilhados ou full inventories.
6. Confirmar `Verificar-JAR-Forge.py` PASS, JAR com `TribesOfMCA.class` e classes 0.8.2, `mods.toml` JavaFML, todas as culturas e assets. SHA-256 e logs.
7. Testes reais de gameplay não podem ser inferidos dos testes do domínio; marcar `NOT_RUN` quando não houver evidência. Usuário fará QA manual no final.

### Garantias de implementação

- Mercado físico: OP vincula barris vanilla, cada comunidade possui depósito único; 8 itens por 8 itens, sem dinheiro, sem NBT, sem itens gerados, sem chunks forçados. A confiança diplomática precisa existir e permitir a troca. `PENDING` persiste antes de qualquer mudança de slots e nunca é retomado automaticamente em falha; proteção de dado > conveniência.
- Mercado virtual original: continuar independente da troca de itens físicos.
- Trabalho cívico: visita ao depósito opt-in apenas com navegação livre, sem combate, sem ordens, no máximo uma avaliação a cada 200 ticks. Não converter empregos Townstead nem impor AI completa.
- Eventos: três resultados por cultura, sem recompensa duplicada após save/reload, sem catch-up offline.
- Construção: preview não altera dados/blocos; a colocação manual original continua protegida por PENDING, sem prometer construção automática.

### Entregar

JAR `TribesOfMCA-0.8.2-alpha.1-Forge-1.20.1.jar` **somente se build e gate passarem**, fontes revisadas, log e hash, relatório `QA-STATUS.md` com PASS/FAIL/NOT_RUN. Se build falhar, entregar fontes e erro concreto; jamais disfarçar o JAR 0.7/0.8.1 como 0.8.2.
