# Tribes of MCA 0.9.2-alpha.1 — proteção de terreno e compatibilidade de conversas

Alvo: Minecraft Forge 1.20.1 / 47.3.0 / Java 17. Esta entrega é **código-fonte e testes estáticos**, não um JAR nem uma validação no jogo.

## Segurança de blocos e inventários

A 0.9.1 permitia ao Forge posicionar NBTs em qualquer volume vazio/carregado, mesmo quando outro mod pudesse possuir uma proteção de terrenos. Como `StructureTemplate.placeInWorld` e o `BarrelBlockEntity.setItem` não são equivalentes a um jogador autorizado pelo sistema de claims, a 0.9.2 falha de forma conservadora:

- `ConstructionProtectionPolicy`: regra pura, testada por `ConstructionProtectionPolicyTest` em seis culturas; bloqueia falta de autorização, NBT >32×24×32, mundo fora da borda, raio de 64 blocos do spawn do Overworld, chunks descarregados, ocupação e piso sem suporte.
- `ConstructionWorldGuard`: mesmo preflight para `/tribes civic build`, `/tribes civic build preview`, registro de `/tribes civic build site` e construção automática. Exige que **todo o volume** esteja carregado, vazio, dentro da borda e sobre solo sólido.
- `ftbchunks`, `openpartiesandclaims`, `flan`, `minecolonies` e outros IDs explicitamente listados são detectados pelo Forge `ModList`. **Com um desses mods carregados, o Tribes não posiciona estruturas nem movimenta itens dos barris** enquanto não existir uma integração de permissão verificada. Não há comando para burlar essa trava.
- `/tribes doctor` informa quais IDs reconhecidos estão bloqueando essas operações. Demais sistemas sociais, políticos e econômicos virtuais continuam funcionando.
- Não há leitura de permissões reais de FTB Chunks/OPAC neste momento: **a 0.9.2 bloqueia as operações**, não implementa autorização de claims. Pode haver outros mods ou plugins de proteção não identificados. Não se deve afirmar que a lista de IDs cobre todos os servidores.
- O sistema de reserva `PENDING` e a gravação antes de qualquer alteração física foram preservados; não há replay automático após crash.

## MCA Conversations 1.8.0: conteúdo experimental não instalado

A inspeção real de `mcaconversations-1.8.0.jar` confirmou que `DialogueResourceIndex` enumera arquivos JSON sob `data/<namespace>/dialogues` e usa o formato `answers` / `results` / `actions`. A 0.9.2 gerou um pacote **experimental e separado**, sob `extras/mcaconversations-1.8.0-preview/`:

- Seis perguntas nativas em namespace próprio `tribesofmca`, com três respostas por cultura (18), e traduções `pt_br`/`en_us` derivadas do catálogo cultural 0.9.1.
- Não sobrescreve `mcaconversations:conversations.cat.village` nem outros arquivos do mod; não contém mixins nem alterações no JAR original.
- `Verificar-Conversations-Native-092.py --jar <mcaconversations.jar>` compara IDs, estrutura das respostas e traduções com o JAR 1.8.0 real; é uma validação **estática**.
- **O conteúdo NÃO foi habilitado em `src/main/resources` e não há ligação à categoria inicial da GUI.** É um protótipo de recursos para a próxima etapa. Não reivindicar botões nativos, respostas visíveis ou efeitos sociais dentro do MCA Conversations.
- Os 18 temas atuais continuam funcionais através dos comandos/chat do Tribes, respeitando a sessão de conversa externa e o cooldown.

## Autoridades políticas

Kingdoms 0.3.0 e Capitals 1.3.7 continuam **somente leitura**. Não foram introduzidas alterações de governo, coroação ou sucessão porque o contrato de escrita interoperável não foi verificado. `/tribes jurisdiction inspect` mantém o diagnóstico de identidade civil e soberania da 0.9.1.

## Testes antes do Forge

```bash
python3 Testar-Nucleo-Multitribo.py
python3 Verificar-Recursos.py
python3 Verificar-Conversations-Native-092.py --jar /caminho/mcaconversations-1.8.0.jar
javac --release 17 -d build/syntax-tool tools/JavaSyntaxAudit.java
java -cp build/syntax-tool JavaSyntaxAudit .
```

Resultado: **39 suítes Java**, 73 arquivos com sintaxe verificada, 99 novas afirmações de proteção, 6 culturas, 6 founding profiles, 48 roupas e 18 NBT. Esses testes não verificam compilação Forge ou execução in-game.

## QA final (somente em mundo com backup)

1. Sem mod de claims, confirme `/tribes civic build preview` em terreno livre; dentro do raio de spawn e fora da borda ele deve rejeitar.
2. Em perfil isolado com FTB Chunks ou OPAC, confirme que não há colocação NBT nem troca física de barris, manual ou automática, enquanto o mod de claims estiver carregado.
3. Confira que `PENDING` não foi apagado, que os sistemas virtuais ainda funcionam e que `/tribes doctor` exibe o bloqueio.
4. Não ative o preview de diálogos nativos no mundo principal; ainda não há integração de GUI nem QA de conteúdo.

**Pendências:** bridge autorizada de claims, entrada oficial na GUI de MCA Conversations, escrita interoperável de Kingdoms/Capitals, equipamentos 3D, build Forge e QA multiplayer.
