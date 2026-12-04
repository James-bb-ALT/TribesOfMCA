# Protocolo de QA dentro do Minecraft — Tribes of MCA 0.6.2

**Requer primeiro um JAR ForgeGradle/reobf gerado e validado, cliente e servidor dedicado.** Os comandos abaixo são do código Java, portanto não funcionam no mod `SOMENTE-CULTURAS`.

## Preparação

- Fazer backup do mundo; remover versões duplicadas de `tribesofmca` em `mods`.
- Confirmar MCA Reborn 7.7.1-beta.5, Townstead 0.8.0, Forge 47.3.0. Instalar Fish of Thieves, MCA Conversations, Kingdoms e Capitals apenas nos cenários individuais de compatibilidade; Capitals pode exigir Architectury.
- Verificar `/tribes debug diagnostics`, `/tribes wardrobe status`. Expectativa: o MCA reconhece **48/48** roupas, mas o registro sozinho não prova renderização.

## Seis culturas — repetir para cada uma

No chat, com OP, executar um comando por vez:

```
/townstead debug village "tribesofmca:nordic_village" 8
/townstead debug village "tribesofmca:guarani_village" 8
/townstead debug village "tribesofmca:maya_village" 8
/townstead debug village "tribesofmca:hausa_village" 8
/townstead debug village "tribesofmca:haudenosaunee_village" 8
/townstead debug village "tribesofmca:pirates_village" 8
```

Verificar em cada vila `/tribes culture inspect`, `/tribes crew village`, `/tribes social menu`, `/tribes social status`, `/tribes crew status` e, para não piratas, `/tribes wardrobe apply a`, `/tribes wardrobe apply b` como OP; comparar renderização e roupas previamente bloqueadas (não devem mudar).

## Proteção e IA

- Agressão de monstro -> guarda reage ao monstro vivo, não a jogador/animal neutro; alvo de outro mod não é roubado.
- Guardas sem monstros próximos não iniciam combate.
- Briga interna termina em 25% da vida efetiva, sem matar; testar armor, efeitos e projéteis.
- Motim com `/tribes debug provoke` em mundo de testes: fases, deposição, proteção por 60s e salvamento/recarga; relembrar que comando altera estado social.

## Multiplayer e segurança

- Dois jogadores em dimensões diferentes: menu social de um não pode afetar NPC distante do outro.
- Abrir `/tribes social menu`, afastar-se 9+ blocos ou trocar de dimensão antes de clicar: o comando deve recusar.
- Um jogador sem OP não pode usar `/tribes wardrobe apply a|b`.
- Tentativa de nova capitania com um player não pode roubar tripulação de outro sem as condições de votação.
- Acordo de paz unilateral continua sendo uma proposta até a outra autoridade aceitar.

## Persistência e Fish of Thieves

- Localizar seapost FOT real com comerciantes vanilla. A criação de NPCs MCA deve ocorrer uma vez por posto/dimensão e preservar a profissão/comércio dos vanilla.
- Reiniciar servidor 3 vezes; não duplicar tripulantes nem ressuscitar membros mortos.
- Simular desligamento controlado; testar recover de arquivos políticos e seapost; jamais excluir automaticamente `.bak` dos arquivos do usuário.
- Conferir `latest.log` de cliente e servidor para `ClassNotFoundException`, `NoSuchMethodError`, `Invalid clothing`, `Caused by` e `Exception` atribuídas a Tribes.

## Aprovado somente se

1. JAR `javafml` realmente compilado com as bibliotecas exatas.
2. Cliente + servidor dedicados iniciam com todas as dependências obrigatórias.
3. As seis culturas passam nos cenários acima; 48 roupas registradas e aparência visual testada.
4. Persistência após restart, sem duplicações e sem regressões multiplayer.
5. Nenhum outro mod teve NPCs/territórios/capitais alterados sem autorização.
