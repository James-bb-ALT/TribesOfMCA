# MCA Conversations 1.8.0 — contrato de compatibilidade

JAR de referência analisado: `mcaconversations-1.8.0.jar` (`modId="mcaconversations"`). Assinatura pública confirmada por `javap`:

```java
public static boolean hasSessionWith(java.util.UUID);
```

O método consulta sessões existentes cujo `villagerId()` seja o UUID procurado. Esta é apenas uma observação, não uma API para injetar tópicos, abrir GUIs ou registrar callbacks do Tribes.

O Tribes 0.6.5 verifica somente aldeões de comunidades reconhecidas e permite os comandos sociais quando o addon não está instalado ou quando o método responde `false`. Retorno `true` ou falha de resolução da API bloqueiam a alteração social.

Para validar o binário real antes de jogar:

```powershell
python .\Verificar-Conversations-ABI.py --jar "C:\caminho\mods\mcaconversations-1.8.0.jar" --require
```

## A conferir em Forge real

1. Sem MCA Conversations: ações sociais do Tribes continuam funcionais.
2. Com MCA Conversations 1.8.0, aldeão em sessão ativa: `/tribes social menu` e `/tribes social greet` devem recusar a ação, sem mudar trust ou resentment.
3. Abra o menu Tribes, inicie uma conversa MCA antes de clicar: `/tribes social choose <uuid> <action>` também deve ser recusado.
4. Após fechar a conversa nativa, a interação Tribes deve ser permitida, respeitando cooldown e outras regras.
5. Em multiplayer, um segundo jogador não deve alterar o estado social de um NPC em conversa com o primeiro.
6. Instale MCA Conversations de versão diferente para confirmar fail-closed e reportar a incompatibilidade via `/tribes doctor`.

**Pendente:** qualquer integração nativa para mostrar novos tópicos do Tribes no diálogo MCA Conversations. O contrato está separado da solução provisória por chat; não simular escolhas do MCA com mensagens que não possuam validação no servidor.
