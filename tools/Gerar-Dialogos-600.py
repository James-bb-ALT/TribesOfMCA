from pathlib import Path
import json,re
root=Path(__file__).resolve().parents[1]
catalog=(root/'src/main/java/dev/arandu/tribes/politics/CulturalDialogueCatalog.java').read_text(encoding='utf8')
profiles={
'nordic':('salão comunitário','community hall',[
('O salão abre para reuniões e para quem precisa se aquecer. As decisões são discutidas com os moradores.','The hall hosts meetings and offers shelter from the cold. Residents discuss decisions together.'),
('Na oficina cuidamos das ferramentas e das embarcações. Uma peça bem reparada evita uma viagem perdida.','At the workshop we maintain tools and boats. A sound repair can save a whole journey.'),
('Guardamos uma reserva para o inverno. Antes de negociar, conferimos o que cada casa precisa.','We keep a winter reserve. Before trading, we check what every household needs.')]),
'guarani':('espaço de encontro','gathering space',[
('A horta é cuidada por quem mora aqui. Pergunte antes de colher; a próxima refeição pode depender daquela planta.','Residents tend the garden. Ask before harvesting; someone may be counting on that plant for their next meal.'),
('Na oficina trocamos técnicas de trabalho. Pode observar, mas peça licença antes de usar as ferramentas.','We share working techniques at the workshop. You may watch, but ask before using the tools.'),
('Aqui há lugar para ouvir os vizinhos. Um visitante também pode contar o que encontrou na estrada.','This is a place to listen to neighbors. Visitors can also tell us what they found on the road.')]),
'maya':('praça central','central plaza',[
('Cada banca mantém seus próprios estoques. Um acordo entre comunidades não dá acesso livre aos depósitos.','Each stall keeps its own stock. An agreement between communities does not grant free access to stores.'),
('Anotamos caminhos, colheitas e reparos. Se descobrir algo útil, compartilhe com quem cuida dos registros.','We record routes, harvests and repairs. If you learn something useful, tell the record keepers.'),
('A praça reúne moradores de várias ocupações. As casas ao redor continuam sendo espaços privados.','People of different occupations gather in the plaza. The surrounding homes remain private.')]),
'hausa':('pátio do mercado','market courtyard',[
('Uma boa troca começa com uma medida justa. Confira os bens e o espaço no depósito antes de fechar o acordo.','A good exchange starts with a fair measure. Check the goods and storage space before agreeing.'),
('Alguns tecidos servem ao trabalho; outros marcam uma função na comunidade. A roupa não substitui a confiança.','Some textiles serve everyday work; others mark a community role. Clothing does not replace trust.'),
('O pátio é um ponto de encontro e descanso. Respeite quem está trabalhando nas oficinas próximas.','The courtyard is a meeting and resting place. Respect those working in nearby workshops.')]),
'haudenosaunee':('espaço do conselho','council space',[
('No conselho, ouvir também faz parte da decisão. Uma visita não transforma ninguém em representante dos moradores.','Listening is part of decision making at the council. A visit does not make someone a representative of the residents.'),
('A horta precisa de trabalho constante. Compartilhar uma técnica pode valer mais que uma promessa de colheita.','The garden needs steady care. Sharing a technique can be worth more than promising a harvest.'),
('As oficinas ajudam a manter as casas e os caminhos. Visitantes podem conversar com os artesãos sem interromper o serviço.','Workshops help maintain homes and paths. Visitors can speak with craftspeople without interrupting their work.')]),
'pirates':('píer comunitário','community pier',[
('O píer recebe tripulações de passagem. As embarcações e as cargas continuam pertencendo aos seus donos.','The pier welcomes passing crews. Boats and cargo still belong to their owners.'),
('Antes de zarpar, contamos comida, ferramentas e espaço. Um baú aberto não é uma autorização para retirar carga.','Before sailing, we count food, tools and free space. An open chest is not permission to take cargo.'),
('A vigia observa perigos reais. Ser de outra tripulação não torna alguém um inimigo.','The watch looks for real dangers. Belonging to another crew does not make someone an enemy.')])}
extra={
'routes':('Caminhos da região','Regional routes','Use {place} como referência. Regiões vizinhas podem abrigar outros povos; anuncie sua chegada antes de entrar nas casas.','Use the {place} as a landmark. Neighboring regions may host other peoples; announce your arrival before entering homes.'),
'guests':('Receber visitantes','Welcoming visitors','Recebemos visitantes em {place}. Se houver rivalidade, preferimos conversar com cautela antes de oferecer serviços.','We receive visitors at the {place}. If there is a rivalry, we prefer a cautious conversation before offering services.'),
'local_law':('Leis e reparação','Law and restitution','Ser visitante não é crime. Quando existe uma recusa de serviço, consulte a autoridade local sobre a reparação necessária.','Being a visitor is not a crime. When a service is refused, ask the local authority how to make amends.'),
'settlement_story':('História da vila','Settlement history','Esta vila cresceu em torno de {place}. Cada nova casa traz necessidades e histórias que os moradores precisam conciliar.','This settlement grew around the {place}. Every new household brings needs and stories for residents to reconcile.'),
'exchange':('Intercâmbio entre povos','Exchange between peoples','Podemos começar compartilhando notícias em {place}. Trocas de mercadorias exigem acordo e estoques disponíveis; uma saudação não basta.','We can start by sharing news at the {place}. Trading goods needs an agreement and available stock; a greeting alone is not enough.'),
'lodging':('Abrigo e descanso','Shelter and rest','Pergunte em {place} onde pode descansar. As camas das famílias não ficam livres só porque os moradores saíram para trabalhar.','Ask at the {place} where you can rest. Family beds are not free to use just because residents went to work.')}
for locale,idx in [('pt_br',0),('en_us',1)]:
 p=root/'src/main/resources/assets/tribesofmca/lang'/f'{locale}.json';data=json.loads(p.read_text(encoding='utf8'))
 for culture,body in re.findall(r'm\.put\("tribesofmca:([a-z_]+)"\s*,\s*List\.of\((.*?)\)\);',catalog,re.S):
  topics=re.findall(r'new Topic\("([a-z_]+)"',body);pt,en,replies=profiles[culture];place=[pt,en][idx]
  for i,topic in enumerate(topics):
   key=f'message.tribesofmca.cultural.{culture}.{topic}'
   if topic in extra:
    v=extra[topic];data[key]=v[idx];data[key+'.reply']=v[2+idx].format(place=place)
   else:data[key+'.reply']=replies[i][idx]
 data.update({k:v[idx] for k,v in {
 'message.tribesofmca.visit.welcome':('%s recebe %s, visitante do povo %s, e apresenta a vila.','%s welcomes %s, a visitor from %s, and introduces the settlement.'),
 'message.tribesofmca.visit.stories':('%s troca notícias e histórias de viagem com %s, do povo %s.','%s shares news and travel stories with %s, from %s.'),
 'message.tribesofmca.visit.trade_invitation':('%s convida %s, do povo %s, a conversar sobre comércio entre as comunidades.','%s invites %s, from %s, to discuss trade between their communities.'),
 'message.tribesofmca.visit.cautious':('%s recebe %s, do povo %s, com cautela por causa da rivalidade entre as comunidades.','%s cautiously receives %s, from %s, because of the rivalry between their communities.'),
 'message.tribesofmca.crime.custody':('Este morador está sob custódia. Resolva a situação pelo MCA Crime.','This resident is in custody. Resolve the situation through MCA Crime.'),
 'message.tribesofmca.crime.unavailable':('A API do MCA Crime está indisponível. A ação foi suspensa.','The MCA Crime API is unavailable. This action has been suspended.'),
 'message.tribesofmca.reputation.known':('Opinião local conhecida pelo MCA Reputation: %s','Local opinion known by MCA Reputation: %s')}.items()})
 p.write_text(json.dumps(data,ensure_ascii=False,indent=2)+'\n',encoding='utf8')
print('54 topics and replies, PT/EN, plus visit and crime messages')
