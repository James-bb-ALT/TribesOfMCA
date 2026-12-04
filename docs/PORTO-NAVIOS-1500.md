# Porto caribenho e navios tripulados — 15.0.0-rc.1

Plano anterior à implementação. Usar a nova prancha para construir taverna de dois pisos, armazém com guindaste, estaleiro coberto, fortaleza costeira, residência do capitão e torre. Acrescentar duas casas menores para completar as moradias. Os módulos serão ligados à praça portuária por jigsaw e usarão blocos vanilla, paredes claras, madeira e telhas de tijolos.

Criar três templates de navio oceânico, chalupa, bergantim e galeão, com tripulações de três, cinco e sete piratas MCA. As embarcações serão estruturas estáticas. A geração amostra água e profundidade do terreno e aceita apenas oceano, com posicionamento relativo ao nível do mar do gerador ativo.

Os tripulantes terão cultura pirata, roupas, camas e barris de pescador. O serviço de atribuição MCA aceitará um ID de estrutura explícito nos templates de navio, além do ID habitual de vila. Os conveses terão guarda-corpos e as cabines terão teto fechado para reconhecimento de cômodo.

Validar conectores, paletas, cabeceiras, posições livres e embarque dos NPCs. Testar porto e as três classes de navio em mundos novos, no MCA mínimo e no subconjunto Optimized FPS. Conferir água sob os navios, população após a IA rodar, vínculos MCA e saves. Capturar o porto e as embarcações no cliente por scripts.

Implementação em `tools/Gerar-Porto-Navios-1500.py`, com manifestos em `docs/villages-1500.json`. O porto usa 13 peças na montagem e dez templates próprios. Os navios acrescentam três templates. Todas as paletas são vanilla. As conexões de cercas e muros são gravadas nos estados NBT.

| Embarcação | Tripulantes | Template X × Y × Z |
|---|---|---|
| Chalupa | 3 | 11 × 23 × 25 |
| Bergantim | 5 | 15 × 31 × 39 |
| Galeão | 7 | 19 × 39 × 51 |

`PirateShipStructure` usa o nível do mar do gerador e 25 amostras ao redor do candidato. O serviço comum de moradia e profissão aceita `tribes_initial_structure` e `tribes_initial_building`. A preferência de tipo só é usada quando o scan MCA a oferece; os demais casos mantêm a classificação automática. A execução utiliza a API pública de processamento para preservar a validação e os hooks dos addons. A residência do capitão tem quatro quartos e corredor. A fortaleza tem passarelas de defesa com acesso pelas quatro torres.

O relatório de validação e os comandos de reprodução ficam em `dist/qa-1500/README.md`. As fotos de tripulação organizada são poses exclusivas do mundo descartável de captura, feitas após o teste com IA ativa. Os templates mantêm a IA dos NPCs.
