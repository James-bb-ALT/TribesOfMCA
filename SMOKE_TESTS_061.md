# Plano de teste in-game — 0.6.1-alpha.1

## Instalação / dependências

- Cliente e servidor dedicado Minecraft 1.20.1 + Forge 47.3.0+, MCA Reborn 7.7.1-beta.5, Townstead 0.8.0; FOT/Kingdoms/Capitals/Conversations opcionais com as versões exatas do modpack.
- Mantenha BACKUP completo do mundo. Não coloque JAR antigo data-only `tribesofmca` junto ao novo JavaFML.
- Guarde `logs/latest.log`, crash report e SHA256 do JAR reobf.

## A. Paridade das seis culturas (6×)

Para cada `tribesofmca:nordic`, `guarani`, `maya`, `hausa`, `haudenosaunee`, `pirates`:

1. Spawnar vila via Townstead com perfil conhecido; inspecionar cultura e formar/registrar comunidade.
2. Testar 3+ moradores e guarda, líder NPC, oficial, ordens e proteção não letal a 25% HP.
3. `crew force` por OP, rejeição de mistura cultural, eleição/claim com ≥2/3 presentes e hearts reais de ≥40.
4. `social greet`, `listen`, `apologize`, `threaten`, `parley`, `rumors`: efeitos e cooldown, outro jogador com relação separada.
5. Mortes, troca de capitão, ressentimentos e motins; salvar, fechar servidor, voltar e comparar UUIDs/estado.
6. Vila mista com 2 culturas e mesmo village ID: testar isolamento por cultura e não fusão de membros.

## B. Diplomacia

- 2 comunidades comandadas por jogadores: `peace` propõe, **não** altera postura antes de `peace_accept` pelo outro capitão.
- NPC com relação hostil documentada pode aceitar apenas após intervalo seguro sem nova agressão; nunca sem proposta.
- Propostas de intercâmbio e aliança não são intercambiáveis. NPC não propõe quando `AFTERMATH`, rebelião ou ultimato.
- Com confiança previamente conquistada, NPC pode propor acordo e outro NPC aceitar; nenhuma relação nova nasce de valor zero.
- Reiniciar servidor antes/depois do prazo do acordo; confirmar sem propostas/guerras duplicadas.

## C. Piratas Fish of Thieves

- Perto de `fishofthieves:seapost` real, confirmar 2 comerciantes vanilla intactos, 4 piratas MCA distintos, cargos e roupas corretas.
- Reiniciar antes do commit e após commit; conferir reconciliador, ausência de NPCs duplicados.
- Eliminar NPC da tripulação: não renasce após restart. Diferentes portos/dimensões: não compartilhar UUID de comunidade.
- Roupas bloqueadas manualmente pelo MCA: manter seleção, nunca sobrescrever.

## D. Compatibilidade e segurança

- Cliente+servidor dedicado, dois jogadores em liderança simultânea, desconexão, morte, reload e chunk unload.
- Com/sem MCA Kingdoms, MCA Capitals, MCA Conversations, Fish of Thieves. Nunca modificar registros políticos de outros mods.
- Monstros e PvP; ex-capitão protegido contra seus ex-tripulantes por 60 s, não contra outros atacantes.
- Validar que ataques de terceiros, armor/absorption e dano customizado respeitam piso de 25% sem immortality em mobs normais.
- Anexar logs, capturas, lista de mods e resultados em `QA-STATUS.md` antes de classificar beta/jogável.
