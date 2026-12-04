# QA — Tribes of MCA 2.0.0-rc.1

**Testes de servidor concluídos; candidata RC, sem certificação de cliente ou estabilidade geral.** O usuário orientou continuar somente com servidor. Nenhum save/config/mod do perfil Optimized fps foi alterado.

## Resultado

- Java 17 / ForgeGradle 6: `check build reobfJar` passou; **51 suítes** de domínio, incluindo persistência/corrupção, seleção cultural e diplomacia anã. Recursos, estruturas e JAR passaram nos verificadores.
- **17 MCA preexistentes** conservaram cultura, roupa, trava e armadura na comparação dos NBTs antes/depois. O campo de preservação impede nova atribuição em transferências de dimensão.
- Conversão vanilla → MCA e novos MCA receberam cultura Tribes. Fixtures das **seis culturas** receberam seus trajes; anões permaneceram entidades nativas.
- Geração natural em mundo normal, seed 240112026: **14 MCA**, todos com cultura Tribes, **0 aldeões vanilla** no trecho inspecionado. O fixture liberou seus 81 chunks forçados antes de encerrar; o código do mod não os força. Culturas observadas nesse trecho: Haudenosaunee e piratas.
- **11 tipos anões** reconhecidos como `HUMANOID_NPC`; **2 guardas** também `GUARD`. Nenhum foi classificado como gado nos testes finais.
- Pactos e comércio real funcionaram com Simple Dwarves e Tyranny; recusas antes do pacto, cooldown e revogação por agressão foram observadas.
- Após **reiniciar o servidor**, pactos, reputação/confiança, recibos, reservas encerradas, barris e uniforme pirata foram recarregados corretamente.

## Matriz executada no mesmo JAR final

| Simple Dwarves | Dwarf’s Tyranny | Dwarven Legacy | Resultado |
|---|---|---|---|
| ausente | ausente | ausente | PASS: inicialização, nascimento/FOT e ausência opcional |
| presente | ausente | ausente | PASS: classificação, pacto, troca e recusa |
| ausente | presente | ausente | PASS: classificação, pacto e troca |
| presente | ausente | presente | PASS: identidade Legacy, classificação, pacto e troca |
| presente | presente | presente | PASS: dois pactos, duas trocas, agressão e reinício |

O jogador usado foi **Forge FakePlayer** com identidade QA e permissões no servidor descartável. Os comandos, raycast, blocos, eventos de dano, APIs dos mods, inventários e salvamentos são reais no servidor; não equivale a cliente conectado ou multiplayer.

## Recibo de conservação no caso combinado

Inicial: humano com 16 trigo; posto Simple com 8 pedregulhos; posto Tyranny com 8 papéis.
Após duas trocas: humano com 8 pedregulhos + 8 papéis; cada posto com 8 trigo. **32 itens antes e depois**, iguais após reinício. PENDING=false nos dois registros; o pacto Simple passou a false e confiança -20 após agressão, enquanto a confiança nativa Legacy passou a -12 pelo próprio Legacy.

## Ambiente

Minecraft 1.20.1, Java Temurin 17.0.21. Build Forge **47.3.0** preservado; runtime **47.4.28**, como o perfil e exigido pelo Tyranny 1.0.8f.

Stack copiada dos JARs locais: MCA 7.7.1-beta.5, Townstead 0.8.0, Capitals 1.3.7, Conversations 1.8.0, Crime 0.8.0, Quests 1.7.1, Reputation 0.6.2, Mob Compatibility 0.3.0, Descendants 1.2.5, Architectury 9.2.14, GeckoLib 4.8.5 e Guard Villagers 1.6.19. Kingdoms não está instalado nessa stack, embora existam configurações antigas no perfil.

Anões: Simple Dwarves 1.2-1.20.1 e Dwarf’s Tyranny 1.0.8f do perfil. Dwarven Legacy **0.5.0-alpha.1** foi recompilado em cópia isolada, com Gradle 8.8; suas 17 classes são idênticas às do JAR já existente no projeto indicado. O Simple Dwarves de compilação e runtime tem o mesmo SHA256. Nenhuma fonte do projeto anão original foi alterada.

## Limites e rastreabilidade

Não executados: cliente/renderização 2.0.0, dois jogadores reais, pack completo, benchmark de TPS, caravanas anãs, interface/comissões nativas do Legacy e geração real de estruturas FOT. Esses resultados não autorizam chamar a versão de estável geral.

Avisos de mixins opcionais e tentativas de carregar classes de cliente pela stack permanecem nos logs; não houve crash nas cinco combinações finais. A cópia QA antiga continha dados de Kingdoms: o Forge avisou sobre 11 registros ausentes nessa cópia. A comparação dos 17 MCA não certifica migração integral de um pack do qual se removeu Kingdoms; os testes comerciais finais usaram mundos novos.

Traces anteriores registram ajustes nos fixtures: interpolação da cabeça do FakePlayer para o raycast e rejeição explícita de IDs não registrados (o registro Forge retorna um tipo padrão). Esses runs foram substituídos pela matriz final, com verificações mais fortes. Também foi corrigida uma regressão real da política de nascimento que poderia travar uniformes FOT antes do adaptador de oficiais. A fixture final confirmou capitão → tripulante sem perder a cultura pirata.

Resultados detalhados: `dist/qa-200/summary.json`, logs `QA-200-server-*.log`, resultados `QA-200-matrix-*.json`, `QA-200-reload.json`, `QA-200-worldgen.json`, `QA-200-preservation.json` e arquivos/harness no ZIP QA. Não há Git/remoto nesta pasta; a entrega é local.

SHA256 do JAR final: `8bfedc784224b96c3b5bb33f10fdbde47c87b71d742ba33c696db357d9c11d42`.
