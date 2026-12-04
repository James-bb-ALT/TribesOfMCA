# Casas e profissões iniciais — 9.0.0-rc.1

Plano registrado antes da implementação. Nos novos templates Guarani, marcar cada morador com a profissão inicial e identificar a cama pela posição de nascimento. No servidor, reservar os POIs nativos e preencher as memórias HOME e JOB_SITE. Usar o método de profissão e o reconhecimento de moradia do MCA para que seus menus e addons observem os mesmos dados. Verificar a residência na vila do MCA, as sete camas e os sete postos sem duplicação em servidor mínimo e com Townstead. Preservar moradores existentes e permitir que outras culturas ativem o mesmo fluxo ao declarar profissões no template. As ogas usarão teto interno discreto para facilitar o reconhecimento de cômodo.

## Distribuição Guarani

| Moradia | Moradores | Trabalho inicial |
|---|---:|---|
| Oga pequena | 1 | 1 açougueiro, defumador na cozinha |
| Oga média | 2 | 2 pescadores, barris no celeiro |
| Oga grande | 4 | 1 açougueiro na cozinha e 3 agricultores com composteiras na roça |

As três ogas ganharam forro de bambu para o scanner de cômodos do MCA. A atribuição reserva os POIs vanilla e grava cama e posto no cérebro da entidade. A associação à vila usa o cadastro do MCA. A IA pode mudar os vínculos durante o jogo, conforme as regras nativas.

## Ativação por cultura

1. No gerador do template de moradia, use `Piece.bed_and_resident(..., initial_job='minecraft:farmer')` com um ID de profissão registrado. A função marca a entidade com `tribes_structure_culture` e `tribes_initial_job`.
2. Inclua essa moradia no structure start `tribesofmca:<cultura>_village`. Deixe cada residente adulto perto da cabeceira da sua cama e dentro da peça que contém a cama. Use um cômodo que o scanner do MCA reconheça.
3. Inclua na mesma vila um POI compatível e exclusivo para cada vaga. Os POIs de trabalho devem estar a até 72 blocos do centro da estrutura. Valide as peças rotacionadas e a população de uma vila gerada naturalmente.

`VillageStarterAssignments` usa a posição original para localizar a casa e tenta fazer a atribuição conforme os chunks e os POIs ficam disponíveis, durante até 30 tentativas por morador. O fluxo está ativo para Guarani. As outras culturas já podem adotá-lo declarando profissões e preparando os templates correspondentes. A atribuição respeita os vínculos já existentes.

## Validação

O primeiro ensaio identificou uma tag do probe de QA no namespace errado. A tag foi corrigida antes de repetir as execuções. [Relatório de servidor](../dist/qa-900/README.md)
