# Tribes of MCA 17.0.0 — Minecraft Forge 1.20.1

A arquitetura das seis culturas usa texturas de 16×16, variação de materiais por posição e encaixes revistos em coberturas, troncos e beirais. [Notas da versão](RELEASE_NOTES_1700.md) · [Histórico visual](CHANGELOG_1700.md)

Os recursos finais já estão no projeto. Para reproduzir os novos sprites, execute `node tools/ArchitectureTiles.cjs` com Node 18 ou superior. Para verificar referências, transparência, UV e encaixes, execute `python tools/Verificar-Arquitetura.py` com Pillow. Aceita como argumento opcional o JAR compilado.

A instalação personalizada do Optimized fps tem código local ausente do repositório. Para reconstruí-la, execute `python tools/Aplicar-Arquitetura-1700.py original-16.0.13.jar release-17.0.0.jar novo-17.0.0.jar`. A ferramenta exige o SHA-256 da compilação original específica, preserva classes e dados e escreve um novo arquivo. Use apenas um JAR do Tribes por perfil.

## Recursos das versões anteriores

O porto pirata agora seleciona encostas costeiras com relevo natural, agrupa docas, centro e residências em três níveis de terreno, e liga entradas elevadas por escadas curtas. Praias planas não recebem terraços artificiais. A correção Hausa mantém os edifícios inteiros dentro da muralha e o portão alinhado à abertura.

Correções de geração: as vilas agora usam o centro do chunk e a altura real da superfície ao escolher sua cultura regional. O mapa costeiro dos Piratas amostra a cada quatro blocos para reconhecer enseadas e ancoradouros estreitos. Novas revisões dos templates nórdicos e piratas corrigem 25 orientações inválidas de conectores Jigsaw, sem alterar interiores nem sobrescrever revisões históricas. [Relatório e capturas antes/depois](validation/village_generation/README.md).

Controles navais visíveis enquanto o jogador pilota; barcos de doca aparecem sem tripulação; grandes navios nórdicos abrem passagem no gelo fino; civis MCA fogem quando uma ameaça invade a vila.

### Controles dos barcos

Ao pilotar, consulte a dica no canto inferior esquerdo: ela mostra as teclas atuais para avançar, recuar e virar. Nos barcos com vela, pressione a tecla **Vela** configurada em **Opções → Controles → Small Ships** para abrir ou recolher a vela; a dica também mostra o estado atual. Use **Agachar** para descer. As teclas exibidas acompanham suas configurações, inclusive se forem remapeadas.

Correção de inicialização Forge: `StructureProtectionMixin` usa os nomes SRG de Forge 1.20.1, evitando falha ao aplicar o mixin no cliente. As execuções de desenvolvimento também remapeiam refmaps para cliente e servidor.

Revisão Guarani reconstruída com oito módulos, materiais estáticos de palha, barro pintado e vigas amarradas. Geração com alturas locais, caminhos estreitos e apoios pontuais. [Revisão técnica](docs/REVISAO-GUARANI-1600.md) · [Testes e capturas](dist/qa-1600/README.md).



Novos aldeões MCA recebem uma das seis culturas do Tribes, com escolha por clima e identidade cultural já válida. NPCs salvos são preservados, inclusive em transferências posteriores de dimensão. Anões nativos continuam como povos separados.



Suporte opcional a Simple Dwarves 1.2, Dwarf’s Tyranny 1.0.8f e MCA Dwarven Legacy 0.5.0-alpha.1: contatos diplomáticos, pactos comerciais locais e trocas físicas entre barris dedicados. Veja `DWARVEN_INTEGRATION_200.md`.



Os testes atuais do porto caribenho e dos navios estão em [dist/qa-1500/README.md](dist/qa-1500/README.md). O histórico e as instruções de retomada estão em `CONTINUAR-DESENVOLVIMENTO.md`.



## Aldeia Guarani

O conjunto Guarani inclui casa comunal, opy, abrigo de cozinha e trabalho, três tamanhos de oga, celeiro elevado e apoio à roça. Os sete moradores gerados com a aldeia recebem cama própria, residência no cadastro do MCA e um posto inicial. São dois açougueiros na cozinha, dois pescadores no celeiro e três agricultores na roça. Os módulos rev16_ são conectados por caminhos adaptados ao terreno e combinam blocos vanilla com uma biblioteca arquitetônica estática. Os templates e pools históricos permanecem preservados. [Catálogo de construções](docs/VILA-GUARANI-800.md) · [Atribuições e reaproveitamento](docs/CASAS-PROFISSOES-900.md)

## Vila Haudenosaunee

Três tamanhos de longhouse, casa do conselho com sala de registros, celeiro elevado, oficina, fogueira na praça e paliçada com portão de duas torres. Sete moradores recebem camas e postos nativos do MCA. São quatro agricultores na horta, dois flecheiros e um pastor na oficina. [Catálogo e plano](docs/VILA-HAUDENOSAUNEE-1000.md)

## Vilas, regiões e diálogos

Use `/tribes region` para consultar a cultura regional e `/locate structure #tribesofmca:cultural_villages` para procurar uma vila. As seis vilas geram em chunks novos, com ruas e edifícios modulares independentes. Veja [pesquisa, catálogo e critérios](docs/VILAS-MODULARES-700.md). Consulte `CHANGELOG_600.md` para conhecer os comandos de migração e as integrações opcionais.

## Guarda-roupa 5.0

Cada cultura tem 70 trajes civis para cada modelo masculino e feminino, três trajes de liderança por modelo e 21 trajes profissionais por modelo. O total inclui as roupas históricas preservadas. As texturas novas são variações e composições derivadas dos desenhos existentes, com paletas e detalhes distintos; não são novos modelos 3D.

Os NPCs MCA novos recebem roupas civis pelo UUID. Líderes usam vestes de liderança; os demais usam roupas conforme a profissão exposta pelo Townstead ou, sem ele, a profissão vanilla do MCA, com retorno à roupa civil quando aplicável. Roupas alteradas ou desbloqueadas pelo jogador ou por outros mods permanecem protegidas. NPCs Fish of Thieves mantêm sua integração própria. Veja `CHANGELOG_500.md` e `dist/qa-500/README.md`.

## Preservado



Seis culturas, seis perfis de vila, 1393 roupas MCA, 18 estruturas, lealdade/guardas/motins, relações e diplomacia, profissões, eventos presenciais, produção física e comércio por barris, corredores NPC e persistência de estado `PENDING` em crash.



## Novo



- Seis equipamentos de cabeça vestíveis com geometria de armadura vanilla, textura e receita por cultura (sem apagar roupa/armadura MCA existente). OP: `/tribes wardrobe headgear equip` e `remove` para o NPC MCA adulto elegível próximo.

- Ponte opcional de **ações políticas do MCA Kingdoms**, com a autoridade do Kingdoms: `/tribes politics regency appoint <kingdom> <regent_uuid>`, `/tribes politics regency end <kingdom>`, `/tribes politics election open <kingdom> <candidate_a> <candidate_b>`, `/tribes politics election vote <election_uuid> <candidate_uuid>`, `/tribes politics election close <election_uuid>`.

- Verificações de release mais exigentes para 1.0.1-rc.1.



## Testes sem Forge



`python Testar-Nucleo-Multitribo.py` executa **53 suítes** Java compiladas com `--release 17` e audita recursos/estruturas.



## Compilação no Windows



```powershell

powershell -ExecutionPolicy Bypass -File .\Compilar-TribesOfMCA-Forge1201.ps1

```



`QA-200-STATUS.md`, `RELEASE_NOTES_200.md`, `CODEX_HANDOFF_100.md` e `RC1_RELEASE_PLAN.md` documentam integração, testes, segurança e limitações.



## Limitações conhecidas



Não há ligação dos 18 assuntos à GUI **nativa** MCA Conversations, nem integração autenticada de permissões de claims. Capitals permanece somente leitura, embora o Kingdoms já ofereça operações políticas nativas. As seis armaduras têm textura própria, mas geometria padrão. Essas pendências de feature são diferentes de compilação e testes e **não serão classificadas como completas** sem nova implementação.



IDs de reino com namespace devem ser informados entre aspas: `/tribes politics regency end "minecraft:qa"`.


Townstead é opcional: na sua ausência, a identidade cultural de novos NPCs é salva pelo Tribes e profissões vanilla são lidas diretamente do MCA. Integrações exclusivas do Townstead só funcionam quando ele está instalado. Fish of Thieves e os mods de anões também são opcionais.


## Cidade hauçá

Gidas de três tamanhos com pátio, mesquita com minarete, palácio, mercado coberto e celeiro de três silos. Sete moradores recebem camas e postos MCA. A cidade tem fonte, jardins e muralha com portão monumental. [Projeto](docs/VILA-HAUSA-1100.md)
 
## Vila maia

Templo-pirâmide com escadaria, palácio com pátio e galerias, quadra de bola com aros decorativos, observatório e casas de palha em três tamanhos. A praça recebe altar e estelas. Sete moradores usam camas e postos MCA. [Projeto](docs/VILA-MAIA-1200.md)
 
## Vila nórdica

Três tamanhos de longhouse, salão do chefe, ferraria com chaminé, celeiro e estábulo, torre de vigia e portão com paliçada. Sete moradores recebem camas e postos MCA. A torre tem acesso por escadaria de pedra e escada de mão. [Projeto](docs/VILA-NORDICA-1300.md)
 
## Porto pirata

O conjunto da 14.0 está preservado nos recursos para compatibilidade. A geração atual usa o porto caribenho da 15.0 descrito abaixo.
 
## Porto caribenho e navios

Porto colonial com telhas de tijolos, taverna, armazém com guindaste, estaleiro, fortaleza, residência do capitão e torre. Chalupa, bergantim e galeão surgem em oceano profundo com tripulações MCA de três, cinco e sete piratas. As embarcações são estáticas e têm camas e postos nativos. [Projeto](docs/PORTO-NAVIOS-1500.md)

As novas construções usam apenas blocos vanilla. Fish of Thieves e os demais auxiliares continuam opcionais. O conteúdo novo surge em chunks ainda não gerados.
