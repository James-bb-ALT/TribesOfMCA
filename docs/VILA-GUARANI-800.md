# Aldeia Guarani — 8.0.0-rc.1

## Plano registrado antes das alterações

Referência visual: prancha fornecida pelo usuário nesta conversa. Criar interpretação em blocos vanilla de seis usos: casa comunal (tatyi, rótulo da prancha), opy, cozinha/trabalho, oga familiar, celeiro e abrigo agrícola. A opy é uma interpretação artística, sem atribuir autenticidade histórica a seus detalhes. Gerar telhados com fardos e acabamento de bambu, pilares de madeira, vedações de barro e tramas de bambu.

A vila continua modular. Oito lotes em quatro ruas abrigam três tamanhos de oga e os cinco edifícios restantes. Só novos chunks usam o novo pool. Manter os arquivos e IDs das peças já publicadas. Validar os 13 novos NBTs, as 13 peças após montagem, a geração natural, a população e uma captura com o cliente Forge. Nenhum bloco novo planejado.

## Execução

Foram gerados 13 módulos Guarani: oito edifícios, quatro ruas e praça. Os PNGs planejados incluem vista da vila natural e uma vista de cada categoria da prancha. O validador conferiu as sete posições de nascimento, camas, blocos vanilla, hashes e ligações. A primeira verificação encontrou uma bancada na posição de nascimento da oga pequena; foi movida para o eixo central e a nova validação passou. Os 72 módulos anteriores mantêm seus hashes.

A primeira inicialização não abriu a porta porque a atualização da versão no harness também substituiu 127.0.0.1 por 128.0.0.1. Restaurar loopback nas rotinas de servidor e cliente e recompilar apenas o probe. O conteúdo do JAR do mod passou na conferência de hashes.

## Entrega

JAR local em `dist/TribesOfMCA-8.0.0-rc.1-Forge-1.20.1.jar`. As seis categorias se distribuem por oito lotes. São casas pequenas, médias e grandes, casa comunal com varanda, opy de empena alta, cozinha com defumador, celeiro elevado e abrigo agrícola com canteiros. As 56 suítes passaram. As duas aldeias naturais tiveram 13 peças e sete moradores. Foram conferidas sete capturas reais no cliente. Os hashes e as coordenadas estão em `dist/qa-800/README.md`. Nenhum recurso novo é exigido do jogador além do JAR e das dependências existentes.
