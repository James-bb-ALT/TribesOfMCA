# Tribes of MCA 0.6.3-alpha.1 — correções executadas

## Correção 1 — atualização de uniformes após promoção (Fish of Thieves)

**Falha anterior:** a 0.6.2 travava a roupa via `setClothingLocked(true)` após a primeira aplicação, mas novas atribuições de cargo não atualizavam a textura. O selo `tribes_fot_outfit_applied` existia, porém o servidor só tentava aplicar roupas com `tribes_fot_outfit_pending`.

**Mudança:** `McaOutfitBridge.applyPirate` usa `OutfitOwnershipPolicy` para distinguir:
- aplicação inicial explicitamente marcada como `tribes_fot_outfit_pending` e sem lock externo;
- roupa previamente aplicada pelo Tribes e ainda dentro dos 10 uniformes oficiais de papel/gênero;
- roupa customizada ou bloqueada por terceiros, que nunca deve ser substituída.

A cada 100 ticks o servidor confere uniformes de piratas marcados como `tribes_fot_outfit_applied` e atualiza somente se o cargo realmente mudou. Compatibilidade com as tags da 0.6.2; não exige atualização do formato de saves. A proteção para roupas de outras cinco culturas permanece inalterada.

**Validação realizada:** 155 checagens determinísticas no núcleo; todo o cliente/servidor/skin render exige teste real em jogo.

## Correção 2 — integridade de dados em saves

**Falha anterior:** listas duplicadas de membros dentro de uma comunidade, UUIDs repetidos de eventos, memória de rumores, relações diplomáticas e vínculos sociais podiam ser transformadas em Set/Map, mascarando registros corrompidos.

**Mudança:** `CommunityStore.read` rejeita duplicatas em todas essas coleções antes de materializar o estado. O arquivo corrompido original não é sobrescrito. Acrescentado limite explícito de 50.000 entradas na lista de IDs de relações. O schema de persistência continua `1`; saves antigos válidos permanecem compatíveis.

**Validação realizada:** `PersistenceDuplicateTest` cria saves válidos e injeta 5 corrupções, verificando recusa e preservação de bytes. Testes antigos de integridade e estresse continuam aprovados.

## Correção 3 — pipeline de QA/release

- GitHub Actions descobre TODAS as classes `*Test.java` no diretório de testes, em vez de manter uma lista fixa desatualizada;
- 21 suítes standalone executadas com `javac --release 17`;
- 38 arquivos Java passam no parser sintático Java 17 (não verifica símbolos do Forge);
- release gate continua rejeitando JARs `lowcodefml`/somente dados como se fossem o JavaFML executável;
- script Windows e workflow usam a versão 0.6.3, e não nomes herdados da 0.6.2.

## Bloqueios que NÃO foram resolvidos

1. ForgeGradle `clean check build` e `reobfJar` — o Maven do Forge não pode ser resolvido por DNS neste ambiente.
2. Testes reais de inicialização cliente e dedicado; multiplayer, migrações de saves reais e modpack do usuário.
3. Diálogos com efeito direto na GUI nativa de MCA Conversations 1.8.0; menu de chat é fallback verificado apenas no código.
4. API pública de escrita autorizada para Kingdoms/Capitals; atualmente integramos apenas leitura do Kingdoms.
5. QA in-game das roupas, animações, IA de guarda, motins, estruturas e desempenho.
6. Conteúdo cultural específico (edificações, profissões, costumes e sistemas econômicos de cada cultura) não deve ser marcado como entregue.

**Conclusão:** versão fonte alpha; não há JAR Forge completo testado nesta sessão.
