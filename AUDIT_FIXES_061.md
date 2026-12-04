# Auditoria corretiva — Tribes of MCA 0.6.1-alpha.1

## Escopo e evidência

Esta é uma **versão de código-fonte**, não um JAR instalável validado. A auditoria retroativa da 0.2.7 até 0.6.0 detectou falhas de paridade, diplomacia, aparência, segurança da sucessão e consistência de salvamento. Esta entrega corrige o núcleo destas falhas sem introduzir uma nova versão de gameplay 0.7.

## Correções efetuadas na fonte

| Item | Alteração | Verificação |
|---|---|---|
| Tomada administrativa | `forceClaimNpcCrew` agora reconhece os seis IDs de cultura | Testes por cultura no `AuditCorrectionsTest` |
| Paz unilateral | `signPeace` registra proposta com expiração, `acceptPeace` exige aceite da outra comunidade; NPC pode aceitar oferta documentada | Teste recusa aceitação pelo proponente e persiste estado |
| Tratados ambíguos | Tipo explícito `OfferKind` impede aceitar intercâmbio como aliança; NPCs só negociam em estado elegível, após confiança real | Testes anti-cross-accept, contra propostas durante a recuperação pós-deposição, reload |
| Governo NPC | `evaluateNpcAgreements` responde a ofertas válidas, propõe alianças após intercâmbio/confiança prévia, não fabrica relações de zero | Testes de fase `AFTERMATH` e eventos persistentes |
| Ex-capitão vulnerável | `protectedDeparture` bloqueia dano da própria antiga tripulação durante 1200 ticks, via Forge Hurt e Damage | Testes limite exato 1299/1300 |
| Votação com poucos NPCs | `claimWithQuorum`: maioria absoluta e quórum de 2/3 de NPCs reais adultos carregados, hearts do MCA, sem voto fictício | Testes de ausentes, outsider e `Map.of()` |
| Assassinato sem consequência | `grudgeAgainst` persistente identifica autor real e reduz ganho social com esse indivíduo | Testes morte, sucessão e save/load |
| Persistência duplicada do seapost | `SeapostReconciler` reabre registro órfão; restaura registro quando ledger sobrevive; não respawna tripulação legitimamente morta | Testes dos dois sentidos de falha parcial |
| Roupa não aplicada | `McaOutfitBridge` seleciona roupa por cargo e gênero, respeita bloqueio MCA e catálogo registrado; retry em tick | Assinaturas MCA por `javap`; **visual pendente** |
| Migração de saves | Campos novos opcionais, mesmo `schema=1`; relações antigas sem tipo de oferta não são aceitas automaticamente | Testes de load legacy |

## Evidência efetiva

- **696 verificações em 15 suítes Java standalone** compiladas com `javac --release 17` e executadas com `java -ea`; sem dependências Forge.
- Verificação estática das 9 classes MCA/Townstead selecionadas e dos contratos públicos de Kingdoms.
- Recursos: 6 culturas, 6 perfis de vila, 38 texturas piratas e 10 originais, 48 PNG no total.
- **Não houve `gradlew clean check build`, `reobfJar` nem teste in-game aqui**, por indisponibilidade DNS do Maven Forge.

## Lacunas ainda abertas e bloqueios

**P0 (bloqueia mod jogável):** JAR Forge compilado, `mods.toml` carregado, testes cliente e servidor dedicado, integração MCA/Townstead real, restart com mundo 0.6.0 e multiplayer.

**P1:** abrir as conversas pela UI nativa MCA Conversations; garantir IA real de guardas e motins sem sobrescrever metas de outros mods; provar aparência/sincronização das roupas após resource reload; proteção não letal contra todos os caminhos de dano de outros mods; semântica de relações com Kingdoms/Capitals em runtime.

**P2:** vestuário/modelos 3D, profissões próprias, economia, estruturas para as outras culturas, diálogos específicos por cultura, autonomia política profunda e integração de guerra/tributos com Kingdoms/Capitals.

**Política de entrega:** não chamar JAR de testado nem marcar fases P1/P2 como concluídas. Se qualquer test falhar, corrigir código, nunca reduzir suite.
