# Protocolo de Texturização — TribesOfMCA (Forge 1.20.1)

Este protocolo define os padrões obrigatórios de geometria, UV, transparência e pixel art para todos os blocos e itens do mod `tribesofmca`, evitando *z-fighting* (clipping), *gaps* (frestas/buracos) e texturas excessivamente simples.

## 1. Geometria de Modelos e Anti-Clipping (Zero Z-Fighting)
1. **Proibição de faces coplanares sobrepostas**: Dois elementos no mesmo modelo JSON nunca podem compartilhar exatamente a mesma coordenada de plano (`x`, `y` ou `z`) apontando na mesma direção com áreas 2D sobrepostas.
2. **Separação de camadas decorativas**: Frisos, amarrações (`#tie`), emendas (`#seam`), relevos e cordas sobrepostos a uma superfície base devem ser deslocados para fora em pelo menos `+0.03` unidades (ex.: `-0.03` ou `16.03`), ou ter a caixa base recortada.
3. **Encaixe estrutural limpo**: Travessas e vigas entre pilares (ex.: molduras de porta, portões, treliças) devem ser aparadas nas extremidades para encostar nos pilares sem invadir o volume externo do pilar, ou usar micro-deslocamento consistente.
4. **Limites de caixa (`[0, 16]`)**: Elementos estruturais devem permanecer dentro de `[0, 16]`; exceções de beiral (`thatch_eave`) ou pináculo devem ter offset lateral para nunca clipar na face do bloco adjacente.

## 2. Prevenção de Gaps e Renderização
1. **`cullface` estrito**: `cullface` só pode ser usado quando a face está exatamente na borda `0` ou `16` do bloco; nunca em faces recuadas.
2. **Texturas opacas vs. cutout**:
   - Texturas de blocos sólidos devem ter `alpha = 255` em 100% dos pixels (zero pixels transparentes acidentais).
   - Texturas com recorte transparente (ex.: `thatch_fringe.png`) exigem registro explícito de `RenderType.cutout()` no `ArchitecturalClient.java`.
3. **Continuidade de ladrilhamento (Tiling)**: Texturas repetíveis (madeira, pedra, estuque, adobe, palha, tijolo) devem ter continuidade nas bordas (`x=0 ↔ x=15` e `y=0 ↔ y=15`) para evitar linhas de emenda (*seams*) no mundo.
4. **UV consistente**: Coordenadas `uv` devem estar em `[0, 16]` e proporcionais às dimensões da face para evitar estiramento extremo ou cortes.

## 3. Qualidade de Pixel Art (Blocos)
1. **Resolução padrão**: `16x16` pixels (estilo Minecraft vanilla).
2. **Riqueza tonal mínima**: Texturas de blocos devem possuir **pelo menos 6 tons distintos** (sombra profunda, sombra média, base, realce suave, realce de borda/grão), evitando blocos chapados de 2–4 cores.
3. **Leitura de material**:
   - **Pedra / Calcário / Adobe**: fissuras sutis, micro-grão, argamassa sombreada com realce na borda inferior do tijolo.
   - **Madeira / Tábuas / Vigas**: veios longitudinais, nós sutis, junta entre tábuas com sombra + brilho.
   - **Palha / Tecido / Trançado**: entrelaçamento alternado com sombra de oclusão nos cruzamentos.
   - **Metal (`iron`)**: brilho especular diagonal, rebites/bordas chanfradas e variação metálica fria.
   - **Estuque / Reboco**: micro-textura mineral orgânica (sem ruído excessivo, mas nunca chapado).

## 4. Texturas e Modelos de Itens
1. **Ícones planos (`item/generated`)**: Devem ser `16x16` com **fundo transparente** (`alpha = 0` fora da silhueta), contorno escuro/sombreado legível em GUI `16x16` e **>= 6 cores** com sombreamento direcional (luz vindo do topo-esquerda).
2. **Proibição de quadrados opacos em itens 2D**: Nenhum item de inventário deve usar textura `16x16` totalmente opaca sem silhueta.
3. **Props 3D**: Modelos 3D de mão/item devem usar faces sem sobreposição coplanar e texturas ricas com sombreamento.

## 5. Receitas de Crafting
1. **100% construível com vanilla**: Todo bloco e item registrável do mod deve possuir receita válida alcançável a partir de itens `minecraft:*`.
2. **Zero conflitos de receita**: Nenhuma combinação idêntica de ingredientes *shapeless* pode produzir dois itens diferentes. Variantes (escadas, lajes, muros, pilares, arcos, telhados) devem usar receitas `crafting_shaped` distintas no padrão vanilla ou combinações únicas.
