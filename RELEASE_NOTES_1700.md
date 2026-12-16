# Tribes of MCA 17.0.0 — Arquitetura em 16×16

Revisão visual das construções Guarani, Haudenosaunee, Hauçá, Maia, Nórdica e Pirata para Minecraft Forge 1.20.1.

- 54 texturas redesenhadas, nove preservadas e oito novas. Palha com topo próprio, madeira com veio direcional, pedras com juntas desencontradas e adornos pixelados.
- Oito blocos com variação de modelo por posição, usando o sistema de recursos do Minecraft.
- Sobreposição nas emendas inclinadas de casca e palha, franjas visíveis por dentro, remoção de volumes invertidos dos troncos e correções de UV nas peças salientes.
- Os modelos de escada das casas maias continuam tratando cantos e rotações. As variantes agora usam o novo topo da palha.

A atualização altera a aparência dos blocos existentes. Reinicie o jogo depois de substituir o JAR. Nenhuma alteração de registro, NBT, colisão ou lógica de geração faz parte deste commit.

## Validação

Gradle check e jar passaram com Java 17, incluindo 88 tarefas de regressão. A verificação de arquitetura conferiu as 71 texturas, 235 modelos e 182 estados de bloco no JAR. A comparação visual usou painéis de repetição com referências vanilla. Ainda falta conferir as junções dentro do jogo.

Os seis verificadores históricos de vilas continuam parando no hash de nordic/house_small. Verificar-Recursos.py mantém expectativas antigas de versão e vestuário. Os resultados desses scripts e do auditor de suportes são os mesmos do commit anterior.

## Perfil com código local

O JAR desta release vem do código publicado. A instalação Optimized fps com alterações locais em 16.0.13 recebeu apenas os recursos visuais e metadados, preservando suas classes e dados. Para reproduzir essa instalação específica, consulte o README antes de substituir uma compilação personalizada.
