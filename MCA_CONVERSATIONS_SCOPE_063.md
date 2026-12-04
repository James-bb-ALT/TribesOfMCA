# MCA Conversations 1.8.0 — integração ainda pendente

Foi inspecionado `mcaconversations-1.8.0.jar`:
- `data/mcaconversations/conversation_catalog/topics.json` define tópicos e requisitos de entrada;
- `data/mcaconversations/chat_intents/*.json` define intenções de chat;
- `data/mcaconversations/conversation_beats/*.json` e `data/mcaconversations/dialogues/*.json` definem falas e efeitos.

Esses catálogos pertencem ao MCA Conversations e **não oferecem, por si sós, chamada comprovada para atualizar o `CommunityLedger` do Tribes**. Publicar um diálogo que aparenta mudar lealdade/motim sem disparar os efeitos reais é enganoso. A opção segura implementada segue sendo `/tribes social menu`, com alvo por UUID e todas as verificações de distância/combate.

Para fechar esta pendência, localizar API/evento público de extensão do Conversations, registrar o handler server-side para `SocialAction`, mapear respostas de UI para as alterações reais do ledger e testar com 6 culturas. Não substituir `_system.json`, `topics.json` ou qualquer catálogo global de outro mod.
