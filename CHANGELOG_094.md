# Tribes of MCA 0.9.4-alpha.1 — changelog

- Núcleo `PhysicalProduction`: receitas vanilla com ingredientes físicos (trigo/pão, cana/papel, carvalho/tábuas), associadas às três especializações cívicas de cada uma das seis culturas.
- `PhysicalProductionAdapter`: simulação de slot, limite de capacidade, itens sem NBT, verificação de integridade e rollback best-effort.
- `WorldDynamics`/`CommunityStore`: produção física opt-in por comunidade, cooldown, `PENDING` durável com receita, compatibilidade com saves anteriores e rejeição de estados malformados.
- `TradeCorridor`: caminho interpolado até 128 blocos, checkpoints, mensageiro real identificado por UUID, persistência e antipassagem instantânea. Usa navegação vanilla, sem carregar chunks nem teletransportar NPCs.
- `TribesOfMCA`: ciclo server-side limitado de produção (<=3 operações a cada 1.200 ticks), avaliação de rotas (<=8 corredores a cada 200 ticks) e integração com troca física existente, com verificação de chegada para pares registrados.
- Novos comandos de produção e corredores; os antigos permanecem.
- Novas suítes `PhysicalProductionTest` e `TradeCorridorTest`; 44 suítes no total.
- Recursos anteriores, seis culturas, 48 roupas e 18 NBT mantidos.

**Não implementado:** conexão dos assuntos culturais à GUI nativa MCA Conversations, escrita política Kingdoms/Capitals, extensão de proteção com API de claims autorizada, transporte de itens no inventário dos NPCs ou carregamento de estradas distantes. **Não compilado** no Forge neste ambiente.
