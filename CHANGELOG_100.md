# 1.0.0-rc.1 — preparação para release

- Criado o registro `CulturalHeadgear` com seis armaduras para slot HEAD, camadas de textura e receitas para jogadores. `McaHeadgearBridge` equipa/retira somente em NPC MCA adulto via comando OP, sem substituir equipagem preexistente.
- Criados seis ícones, seis modelos de item, seis texturas de armadura 64x32, seis receitas e 12 traduções, além dos seis objetos 3D de mão da 0.9.5.
- Integrada ponte política opcional para `KingdomsPoliticsApi/PoliticalService` (regência e eleições) com operação exclusivamente explícita de jogador, recibo de sucesso/erro e revisão do serviço Kingdoms. Nenhum governo ou save externo é sobrescrito diretamente.
- Mantidos o fail-closed de claims, os 18 temas culturais do chat Tribes e o preview separado de MCA Conversations 1.8.0. GUI nativa, permissão de claims e sucessão interna do Capitals não são dados como completos.
- Estendidos o gate JavaFML e o workflow de build para exigir as novas classes, os seis recursos vestíveis e versão exata 1.0.0-rc.1.
- Incluídos novos testes Java puros e checklist de compatibilidade entre saves, seis culturas, mods externos e multiplayer. Sem JAR Forge compilado nesta entrega.
