# QA — Tribes of MCA 1.0.1-rc.1

Data: 24/11/2026. Minecraft 1.20.1, Forge 47.3.0, Temurin 17.0.21, wrapper Gradle 8.8. Testes em pastas temporárias; nenhum save pessoal usado. EULA aceita pelo usuário apenas para o ambiente de testes.

## Resultado

**Build e smoke tests passaram; a estabilidade ampla ainda não foi certificada.** A distribuição permanece RC. O auditor de evidências registrou **26 PASS, 0 FAIL e 5 NOT_RUN**. Isso não transforma os fluxos não executados em aprovados.

| Verificação | Estado | Evidência |
|---|---|---|
| 48 suítes de domínio Java 17 | PASS | `QA-101-core.log`, `BUILD-101.log`, `BUILD-101-FINAL.log` |
| Sintaxe dos 95 arquivos Java | PASS | `QA-101-syntax.log`; parser não equivale a build |
| Forge `clean check build reobfJar` e build final | PASS | Ambos exit 0; build final repetiu `check build reobfJar` após atualizar a descrição |
| Gate do JAR real reobfuscado | PASS | `QA-101-RELEASE-GATE.json`; classes, seis culturas/perfis, 48 roupas, 18 NBT, 12 modelos/receitas e seis armaduras |
| ZIP de fontes recusado como JAR | PASS negativo | Verificador exit 1, como esperado; `negative-source-zip.log` |
| Contratos de dependências | PASS estático | Preflight em JARs originais disponíveis; não é teste de gameplay |
| Cliente e servidor sem opcionais | PASS smoke | MCA 7.7.1-beta.5 + Townstead 0.8.0; cliente entrou, comandos e save limpo |
| Cliente e servidor com opcionais | PASS smoke | Conversations 1.8.0, Kingdoms 0.3.0, Capitals 1.3.7 e Architectury 9.2.14; handshake e entrada no mundo |
| Comunidade e membro após restart | PASS | Mesmo ID `b1331ce5-1b9e-316d-895e-7420cc99c18f`, mesmo membro e estado CALM |
| Versão em `/tribes doctor` | PASS | Runtime anunciou 1.0.1-rc.1 |
| Adorno pirata pelo comando Tribes | PASS | Equipar, remover, negar slot ocupado e preservar capacete de ferro |
| Roupas das outras cinco culturas | PASS fixture | IDs A/B confirmados por `data get`; fixtures adultas destravadas para testar B. Roupa travada foi recusada, não sobrescrita |
| Cinco outros adornos | PASS registro/render smoke | Itens equipados por comando vanilla em fixtures; não confundir com cinco novos testes do vínculo de comunidade |
| Reino com namespace entre aspas | PASS rejeição nativa | Kingdoms recebeu `minecraft:qa` e retornou `no_government`, revisão 0; nenhuma eleição/regência bem-sucedida alegada |
| Vínculo de armazém por raycast | PASS | Jogador selecionou barril real a seis blocos; exercitou o argumento float corrigido |
| Produção física | PASS fixture | 3 trigos viraram 1 pão; 1 tronco e 3 canas preservados. Morador reposicionado pelo script para manter a fixture ao alcance. Final `PENDING=false`, produção depois desativada |
| JAR final: restart e `/reload` | PASS | Barril manteve 1 pão, 1 tronco e 3 canas; save/desligamento limpos |

Os logs do teste com cliente precedem a última atualização da descrição em `mods.toml`. A comparação de entradas dos JARs confirmou **todas as classes idênticas**, com diferença somente em `META-INF/mods.toml`. O JAR final foi então iniciado e recarregado em servidor de produção.

## Limites reais

1. **NOT_RUN:** dois clientes simultâneos; havia somente 1,2 GB de RAM livre na verificação. Os processos de QA foram encerrados; nenhum processo alheio foi fechado.
2. **NOT_RUN:** benchmark reprodutível com seis comunidades, TPS/FPS ou multiplayer prolongado. Houve avisos de atraso durante carga/teleportes e recarga; não atribuir desempenho ao mod sem comparação.
3. **NOT_RUN:** permissões com provedores reais FTB Chunks/OPAC. O bloqueio conservador existente permanece; testes de domínio cobrem a política.
4. **NOT_RUN:** ciclo bem-sucedido de regência/eleição em governo real do Kingdoms; só rejeições nativas sem governo foram exercitadas.
5. **NOT_RUN:** todos os caminhos de construção dos 18 projetos, trocas entre comunidades e corredores em gameplay. Templates/contratos e regressões foram auditados, mas isso não equivale à execução de cada caminho no mundo.

Persistem as exclusões de feature do plano RC1: GUI nativa dos 18 assuntos, autorização real de claims, escrita de soberania Capitals e meshes exclusivos dos adornos. O probe real do Conversations encontrou API e índice, mas **0/6 perguntas e 0/18 respostas** do preview; não apresentar o conteúdo nativo como concluído.

Os logs contêm avisos de mixins opcionais ausentes e mensagens `RuntimeDistCleaner` sobre classes de cliente no servidor durante o carregamento do conjunto de mods. O servidor iniciou e encerrou normalmente, mas o conjunto não recebeu selo de log livre de erros. Não foram editados JARs de terceiros para ocultar mensagens.

## Automação e reprodução

- `python Testar-Nucleo-Multitribo.py`
- JDK 17: `gradlew.bat --no-daemon --stacktrace clean check build reobfJar`
- `python Verificar-JAR-Forge.py --jar <JAR> --out <JSON>`
- `python tools/Verificar-Runtime-101.py --qa-dir <pasta extraída do pacote QA>` audita os registros fornecidos; **não executa novamente o jogo**.

O pacote QA contém scripts e fontes do módulo temporário de conexão/captura. Ele consulta o status Forge e entra pelo caminho normal, sem mouse/teclado. Quick Play sem essa consulta sofreu timeout; o caminho normal conectou. Scripts e módulo são exclusivos do ambiente descartável, não do mod distribuído. Os cenários usam fixtures e comandos administrativos, não uma campanha normal de sobrevivência.

Sem `.git` ou remoto nesta pasta: nenhum commit, push, tag ou release remoto foi realizado.
