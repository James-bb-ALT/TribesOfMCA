# Integração anã — 2.0.0-rc.1

Os mods são opcionais. Sem eles, o Tribes continua funcionando. Onze IDs de NPCs vivos foram conferidos nos registros dos JARs Simple Dwarves 1.2 e Dwarf’s Tyranny 1.0.8f. Esqueletos, projéteis e pet rocks não são parceiros diplomáticos.

Tags opcionais do MCA Mob Compatibility classificam esses onze tipos como `HUMANOID_NPC` e os defensores/guardas como `GUARD`. Não substituem modelos, entidades ou IA. A presença de Dwarven Legacy é independente dessa classificação; o próprio Legacy continua exigindo Simple Dwarves.

A unidade comercial é um **representante anão e seu posto**, não uma vila inventada. Com Dwarven Legacy, `inspect` mostra o hall nativo e lê a confiança daquele anão no jogador, sem modificar seus dados. Para Tyranny, a ponte lê `GetReputationProcedure.execute(Entity)`. API indisponível ou reputação negativa bloqueia negociações. O NPC deve estar vivo, adulto, sem alvo hostil e perto do jogador. Confiança Tribes e reputação nativa são independentes.

1. OP, perto do anão (8 blocos), olhe para um barril exclusivo (6 blocos) e execute `/tribes dwarves register <npc_uuid>`. O barril deve ficar a até 16 blocos do anão e não pode pertencer a outro posto/armazém humano.
2. Como líder jogador Tribes, use `/tribes dwarves greet <npc_uuid>`. Cada contato concede 10 de confiança; intervalo mínimo de 1200 ticks. Com confiança 20 e reputação nativa não negativa, `/tribes dwarves pact <npc_uuid>` firma o pacto comercial local.
3. Registre o armazém humano com `/tribes economy warehouse bind <comunidade_uuid>`. OP que também lidera a comunidade pode executar `/tribes dwarves trade <npc_uuid>`. Barris carregados, desbloqueados e a até 64 blocos entre si; anão perto do posto e do jogador.

`/tribes dwarves inspect <npc_uuid>` mostra confiança, reputação, pacto, PENDING e último recibo. Cada troca move 8 unidades de estoques complementares entre trigo, pedregulho e papel, usando o catálogo físico existente. Não cria recursos. Intervalo mínimo de 12000 ticks. Não há caravanas anãs automáticas, minas automáticas, guerra militar ou alteração da diplomacia Kingdoms.

Barris são autorizados pelo OP. Claims sem ponte validada bloqueiam registro/troca. Inventários e trocas nativas dos anões não são modificados. A troca simula ambas as saídas, grava PENDING antes de alterar slots e força salvamento dos chunks antes de limpar a reserva. Esse salvamento pode pausar o servidor; não é um benchmark. Falha de gravação desativa a ponte até reiniciar e revisar o arquivo. Nunca remover PENDING para repetir sem conferir ambos os barris.

Agressão do líder ao representante registrado reduz confiança em 40 e desfaz o pacto. Hostilidade/reputação nativa é verificada em cada negociação. Morte, remoção ou substituição do representante impede uso do posto; não há reassociação automática.

`onlyTribesCulturesForNewMcaVillagers=true` em `config/tribesofmca-common.toml` afeta somente aldeões MCA novos. NPCs de disco são preservados; anões, Guard Villagers e outros mobs nativos não entram nessa conversão cultural. Em locais sem pesos positivos, a regra distribui entre as seis culturas, sem criar estruturas nem carregar chunks.
