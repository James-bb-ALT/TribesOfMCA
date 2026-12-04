# Tribes of MCA 4.0.0-rc.1

## Roupas e profissões

- Cada uma das seis culturas oferece 50 trajes civis para cada modelo MCA masculino e feminino, três trajes adicionais de líder por modelo e uma roupa por modelo para cada uma das 21 profissões suportadas.
- As profissões incluem as 13 profissões vanilla e oito do Townstead: padeiro, artesão de bebidas, climatologista, cozinheiro, caçador, escriba, alfaiate e bruxa. O climatologista do Tough As Nails usa a mesma categoria. Outras profissões retornam ao traje civil; se a API estiver indisponível, a aparência é preservada.
- Total de 1153 texturas registradas, incluindo o catálogo e os IDs históricos preservados. As novas roupas são texturas derivadas dos desenhos existentes, com paletas, bordados e insígnias; não são novos modelos 3D ou 1153 desenhos originais independentes.
- A seleção de nascimento diferencia os modelos de NPC. Liderança tem prioridade sobre profissão, que tem prioridade sobre a roupa civil. Alterar ou desbloquear manualmente a roupa interrompe o controle do Tribes. NPCs anteriores sem prova de posse continuam preservados. Tripulantes reconhecidos do Fish of Thieves mantêm seus próprios uniformes de cargo.
- A atualização de profissão verifica NPCs gerenciados carregados a cada 200 ticks, sem modificar a profissão, agenda ou trabalho do Townstead e sem carregar chunks.

## Validação

- ForgeGradle 6, Java 17, `build --offline`: passou com 53 suítes de regressão. Auditoria de recursos verificou 1153 registros e imagens, dimensões, duplicatas e cobertura do catálogo.
- No servidor Forge 47.4.28 com a stack MCA e os três mods opcionais de anões, a sonda de QA confirmou os 1153 registros e a seleção de traje civil, fazendeiro, líder, profissão seguinte, retorno ao civil, indisponibilidade da API e respeito ao desbloqueio para 12 pares cultura/modelo. Uma profissão forçada no cenário confirmou a atualização pelo evento real de entidade e pelo snapshot do Townstead; sem posto de trabalho, o MCA pode remover a profissão do aldeão naturalmente.
- O cliente Forge conectado foi usado para capturas em cenário imobilizado e com roupas aplicadas por comando; os registros estão em `dist/qa-400/`. As capturas são amostras e não comprovam a renderização individual de todas as 1153 texturas, nem clipping em movimento.
- Esta é uma candidata de teste. Não foi executado teste prolongado de estabilidade ou inspeção visual de todas as combinações de idade, cabelo, equipamento e profissão.
