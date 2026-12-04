# Fish of Thieves (Forge 1.20.1) — contrato nativo verificado

## Evidência: não inventar NPCs ou navios

Fonte pública do Fish of Thieves, branch **`1.20.1`**:
- [SeapostPieces.java](https://github.com/SteveKunG/FishOfThieves/blob/1.20.1/common/src/main/java/com/stevekung/fishofthieves/structure/SeapostPieces.java): `handleDataMarker` usa `EntityType.VILLAGER.create(...)`, cria **VILLAGER vanilla**, profissionais `LEATHERWORKER` e `FISHERMAN`, preserva comerciantes e os coloca na estrutura.
- [SeapostStructure.java](https://github.com/SteveKunG/FishOfThieves/blob/1.20.1/common/src/main/java/com/stevekung/fishofthieves/structure/SeapostStructure.java): gera peças da estrutura no oceano.
- [Worldgen data](https://github.com/SteveKunG/FishOfThieves/blob/1.20.1/common/src/generated/resources/data/fishofthieves/worldgen/structure/seapost.json): identificador **`fishofthieves:seapost`**.
- [Modrinth](https://modrinth.com/mod/fish-of-thieves): Forge 1.20.1 disponível; Fish of Thieves principalmente adiciona peixes, flora e postos marítimos. **Não pressupor que ele adiciona navios móveis, capitães MCA ou tags `pmca_origin_*`.**

## Integração 0.4.0-alpha.1 (código, ainda sem build Forge)

`FishOfThievesSeapostBridge` verifica se `fishofthieves` e `mca` estão carregados. A cada 100 ticks de servidor varre *somente* comerciantes carregados próximos a jogadores, verifica se o comerciante é `FISHERMAN` ou `LEATHERWORKER` e consulta `world.structureManager().getStructureWithPieceAt(...)` com ResourceKey da estrutura `fishofthieves:seapost`. **Bioma costeiro ou proximidade com água NÃO bastam.**

Ao identificar um posto autêntico ainda não registrado:
1. Chave persistente: dimensão + `getChunkPos()` da estrutura original, não posição do jogador.
2. Tag de origem: `pmca_origin_fot_<chunkX>_<chunkZ>` (negativos usam `n`). `ShipOrigin.key()` qualifica pela dimensão.
3. Procura membros MCA adultos com a tag em até 24 blocos, para retomar somente spawns incompletos de sessões anteriores.
4. Acrescenta até **4 MCA** (2 de cada sexo), usando os IDs verificados `mca:male_villager` e `mca:female_villager`, verifica colisões, aplica `pmca_seapost`, `pmca_origin_*` e `tribes_fot_autospawn`; não substitui nem remove comerciantes vanilla.
5. Integra a crew persistente no `CommunityLedger.shipCrew()`, adiciona guarda, imediato e contramestre se elegíveis.
6. Registra o posto em `data/tribesofmca_seaposts_v1.properties` para **nunca respawnar** após mortes/restart; modo enabled pode ser alterado pelo OP. Falha de carregamento do arquivo desativa o spawn sem sobrescrever dados.

Esse processo não atribui de maneira comprovada as roupas MCA ao vivo (requer validar a API de cultura/roupas), não altera `SavedData` do Fish/Townstead e não cria navios. A persistência do registro de postos usa arquivo próprio, schema 1; a persistência política mantém `tribesofmca_politics_v1.properties`, schema 1.

### Comandos (após compilar JAR JavaFML)

```mcfunction
/tribes seapost status
/tribes seapost enable
/tribes seapost disable
/tribes seapost scan
/tribes ship inspect
```

`scan` (OP) exige estar dentro da estrutura real; pode forçar integração mesmo quando os comerciantes vanilla morreram. `enable`/`disable`/`scan` são OP nível 2. `status` é leitura.

### QA obrigatório in-game

1. Backup do mundo e instância isolada com Forge 47.3.0, MCA 7.7.1-beta.5, Townstead 0.8.0, Fish of Thieves Forge 1.20.1.
2. `/locate structure fishofthieves:seapost`; teleporte e aguarde 5–10 s. O posto mantém seus dois comerciantes originais.
3. `/tribes seapost status`: incrementa número de postos; quatro NPCs MCA vivos com tags `pmca_*` e tripulação própria; `/tribes ship inspect` mostra crew.
4. Restart: nenhum NPC extra; matar capitão após marcar completo: **não respawnar** nem recriar crew. Manual `scan` também não duplica.
5. Dois seaposts na mesma dimensão + dois em dimensões diferentes não misturam UUIDs.
6. Mundo sem FOT: sem spawn / sem crash; mundo com FOT mas sem MCA não inicia por dependência obrigatória declarada; arquivo corrompido de registro não deve ser sobrescrito.
7. Desabilitar via OP e reiniciar: persiste. Reabilitar: novos postos funcionam. Reconciliação após falha em spawn #2/#3: não duplica NPCs com origem já existente.
8. Testar com `MCA Mob Compat`, mundo já gerado, multiplayer/dedicated e marcas de estrutura em Y diferente; nome, aparência e idade exigem inspeção visual.

**Não realizado nesta sessão:** compilação ForgeGradle, jogo, multiplayer. JAR instalável não foi certificado. Se API Mojang divergir, corrigir no build real (veja `CODEX.md`).


## Atualização corretiva 0.6.1

A entrega 0.6.1 aplica as correções de `AUDIT_FIXES_061.md` e os critérios de `SMOKE_TESTS_061.md`. O que foi verificado offline consta em `QA-STATUS.md`; não confundir contratos por `javap` com comportamento in-game.
