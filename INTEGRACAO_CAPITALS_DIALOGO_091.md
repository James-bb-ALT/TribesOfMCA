# Tribes of MCA 0.9.1-alpha.1 — MCA Capitals e conversas culturais

**Alvo exato:** Minecraft Forge 1.20.1, Java 17, MCA Reborn 7.7.1-beta.5, Townstead 0.8.0, MCA Kingdoms 0.3.0 e MCA Capitals 1.3.7. As integrações externas são opcionais e somente leitura.

## MCA Capitals — contrato real verificado no JAR

`Verificar-APIs-Capitals.py` e `javap` conferiram `CapitalManager.getCapitalForResident(UUID)` e `getCapitalBySovereign(UUID)`, além dos getters públicos `CapitalRecord.getCapitalId()`, `getVillageId()`, `getVillageDimensionId()`, `getSovereign()`, `getHeir()`, `getPlayerSovereignId()`, `isPlayerSovereign()`, `isMonarchyRejected()`, `isRoyalCharterIssued()` e `getState()`.

A nova classe `CapitalJurisdictionReader` lê esses getters por reflexão, sem ligação binária obrigatória com MCA Capitals. Qualquer assinatura ausente ou incompatível devolve `Optional.empty`, sem falsificar autoridade. O `JurisdictionPolicy` classifica as consultas como `LOCAL_TRIBES`, `KINGDOMS_RECOGNIZED`, `CAPITALS_RECOGNIZED` ou `DUAL_EXTERNAL`, deixando explícito que **capitão local do Tribes não é rei por isso**. Os dados externos não são copiados para o save nem usados para modificar tronos, reconhecimento, cidadania, territórios ou sucessão.

### Comandos preparados (somente após compilar)

```mcfunction
/tribes culture inspect
/tribes jurisdiction inspect
```

Eles examinam um morador MCA suportado próximo e mostram, quando disponíveis, reino/assentamento do Kingdoms, capital, soberano, herdeiro e a classificação da jurisdição. `Optional.empty` significa somente que a consulta não encontrou informação ou não estava disponível; **não prova ausência de governo no mundo**.

## 18 conversas culturais no chat do Tribes

`CulturalDialogueCatalog` declara exatamente **três temas por cultura** e usa os mecanismos `GREET` / `LISTEN` já existentes no `CommunityLedger`. Os textos foram acrescentados às traduções `pt_br` e `en_us`, sem editar a GUI do MCA ou alterar hearts.

| Cultura | Tópicos |
|---|---|
| Nórdicos | salão comunitário, estaleiro, provisões |
| Guarani Mbya | jardim comunitário, artesanato, encontro |
| Maias | mercado, espaço de estudo, praça |
| Hausa | mercado, têxteis, pátio |
| Haudenosaunee | conselho, horta, artesanato |
| Piratas | doca, suprimentos, vigia |

Comandos:

```mcfunction
/tribes social topics
/tribes social topic <member_uuid> <topic_id>
```

`topics` produz opções de chat clicáveis para o NPC adulto válido mais próximo, a até 8 blocos. `topic` **revalida o UUID do NPC** (sem trocar silenciosamente o alvo), distância, dimensão, linha de visão, combate, cultura, cooldown e sessão MCA Conversations ativa antes de chamar `CommunityLedger.talk`. A ação segue as regras de autorização do Tribes, não amplia poderes de jogadores, não muda a personalidade nativa e respeita cooldown/persistência social antigos.

**Limitação explícita:** as escolhas são apresentadas pelo **chat do Tribes**, não dentro da GUI do MCA Conversations. A análise do JAR Conversations 1.8.0 identificou carregamento de conteúdo via recursos, mas não provou um caminho seguro e suportado para inserir páginas próprias no menu nativo. Não foi feita modificação/mixin em JAR de terceiros. Criar tópicos na GUI continua uma etapa posterior condicionada à validação de ponto de extensão.

## Testes novos (Java 17, isolados)

- `CapitalJurisdictionReaderTest`: getters públicos, origem, soberano/herdeiro, carta real e erro de API; nenhum setter externo é executado.
- `JurisdictionPolicyTest`: quatro níveis de autoridade e ausência de promoção automática à realeza.
- `CulturalDialogueCatalogTest`: 6 culturas, 18 tópicos, ações limitadas a cumprimentar/escutar e IDs de tradução.
- `Verificar-Recursos.py`: assegura 18 chaves culturais não vazias nos dois idiomas.
- `Verificar-APIs-Capitals.py`: valida as assinaturas **no JAR 1.3.7 realmente fornecido** (verificação binária estática).

## O que ainda falta

1. **Compilar/reobfuscar o JAR 0.9.1** e testar em cliente e servidor Forge; o parser Java não valida tipos Forge.
2. Conferir comportamento da interface no jogo, alcance, cooldown, colisão com conversas nativas e diferenças linguísticas.
3. MCA Conversations nativo: adicionar tópicos via uma API pública de extensão (se comprovada), sem sobrescrever seu fluxo.
4. Kingdoms/Capitals: integração política transacional de escrita ainda **não implementada**; só autorizar após contrato versionado e teste de não duplicação de autoridade.
5. Equipamentos 3D culturais, proteção de claims e QA completo do modpack/multiplayer.

Os arquivos de salvamento anteriores não foram migrados nem convertidos: esta atualização não introduz novas propriedades obrigatórias.
