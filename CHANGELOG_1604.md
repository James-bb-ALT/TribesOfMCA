# 16.0.4 — geração e posicionamento de vilas

- Alinhamento de starts e assentamentos culturais ao centro do chunk, removendo o deslocamento para o noroeste.
- Seleção de cultura regional usando biomas amostrados na superfície real do terreno.
- Análise de costa pirata com resolução de quatro blocos para detectar canais estreitos e pontos de atracação.
- Revisões novas dos templates nórdicos e piratas corrigem 25 valores inválidos `south` para `south_up` em conectores Jigsaw. Revisões antigas e interiores foram preservados.
- Comparação de algoritmos e escolhas de composição baseada nos dados de Towns and Towers e CTOV, sem copiar seus arquivos ou templates.
- Servidor dedicado Forge 1.20.1 com MCA Reborn, seed `713`: quatro culturas geraram starts válidos; cinco testes com aldeões MCA confirmaram rotas em quatro vilas e no convés pirata. Guarani e Hausa não tiveram start dentro do raio pesquisado nessa seed.
- Capturas dos chunks salvos e evidências do servidor: `validation/village_generation/README.md` e `dist/qa-2400/`.
