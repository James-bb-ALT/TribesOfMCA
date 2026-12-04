# Tribes of MCA 3.0.0-rc.1

## Guarda-roupa

- Cinco culturas terrestres: 50 roupas civis e uma roupa de liderança para cada cultura, compartilhadas pelos modelos MCA masculino e feminino.
- Piratas: 50 roupas civis por modelo masculino e feminino, além das dez roupas de cargo já existentes, incluindo o capitão.
- Total: 365 texturas de roupa registradas. As novas imagens são variações geradas dos desenhos existentes: paletas, brilho e detalhes tecidos, não 317 desenhos feitos à mão. As máscaras alfa e a disposição UV são preservadas; os arquivos originais permanecem.
- Recém-nascidos elegíveis recebem uma das 50 variantes da própria cultura, de forma estável pelo UUID. A ponte Fish of Thieves continua responsável pelos próprios uniformes.
- A roupa especial é aplicada a líderes NPC somente quando o Tribes havia registrado a posse da roupa inicial e ela continua bloqueada e inalterada. Quando deixa de ser líder, o NPC volta à roupa civil registrada. Roupas desbloqueadas ou modificadas, e NPCs anteriores sem marca de posse, permanecem intocados.

## Verificação

- ForgeGradle offline `build`: passou, incluindo 52 suítes Java; auditoria de recursos validou 365 registros, dimensões e 50 arquivos distintos por grupo civil.
- Servidor Forge 47.4.28 com MCA, Townstead, MCA stack, Simple Dwarves, Dwarf’s Tyranny e Dwarven Legacy: reconheceu 365 roupas; sonda executou promoção, restauração e proteção de roupa desbloqueada nos seis grupos. A sonda chamou a ponte diretamente; não simulou toda a eleição política nem todas as combinações de mods ausentes.
- Cliente Forge conectado: 48 capturas estáticas de uma roupa civil e uma de líder de cada cultura em quatro ângulos. Revisão dos seis quadros não mostrou textura faltando nem clipping evidente nas poses capturadas. A aparência foi aplicada por comando de QA para a captura, após o teste funcional de servidor.
- As demais centenas de variantes, animações, idades, equipamentos e combinações de cabelo não foram inspecionadas individualmente. A versão permanece candidata.

Artefatos e logs em `dist/qa-300/`; JAR em `dist/TribesOfMCA-3.0.0-rc.1-Forge-1.20.1.jar`.
