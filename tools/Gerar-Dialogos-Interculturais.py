"""Idempotently populate en_us.json and pt_br.json with rich pairwise intercultural traveler dialogues."""
import json
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
LANG_DIR = ROOT / "src/main/resources/assets/tribesofmca/lang"

ROLES = {
    "guarani": ("Forest Path-Keeper", "Guardião das Trilhas Guarani"),
    "haudenosaunee": ("Wampum Envoy", "Emissário de Wampum"),
    "hausa": ("Suq Caravan Factor", "Mercador de Caravana Hauçá"),
    "maya": ("Sacbe Scribe-Traveler", "Escriba Viajante Maia"),
    "nordic": ("Skald-Voyager", "Navegador Escaldo Nórdico"),
    "pirates": ("Chart-Running Quartermaster", "Contramestre Navegador Pirata"),
}

STANCES = {
    "guarani": {
        "ally": ("Our Opy fire stays lit for trusted kin of your people.", "Nosso fogo da Opy segue aceso para os amigos de seu povo."),
        "neutral": ("Sit by the communal hearth awhile; share water and news of the trails.", "Sente-se junto à fogueira comunal; partilhe água e notícias das trilhas."),
        "rival": ("Walk the open paths only, traveler; our scouts keep watch by the tree line.", "Permaneça apenas nas trilhas abertas, viajante; nossos vigias observam a orla da mata."),
    },
    "haudenosaunee": {
        "ally": ("Your belt of friendship hangs honored beside the council fire.", "Seu cinto de amizade repousa honrado junto ao fogo do conselho."),
        "neutral": ("Speak plainly beneath the arched rafters; the council hears every neighbor in turn.", "Fale com franqueza sob as vigas arqueadas; o conselho escuta cada vizinho por vez."),
        "rival": ("Hold behind the palisade gate until the elders weigh your words.", "Aguarde junto ao portão da paliçada até que os anciãos avaliem suas palavras."),
    },
    "hausa": {
        "ally": ("Our courtyard shade and dyed silk are always open to sworn partners.", "A sombra de nossos pátios e nossos panos tingidos estão sempre abertos aos aliados."),
        "neutral": ("May your caravan prosper, traveler; take water at the plaza before inspecting the suq.", "Que sua caravana prospere, viajante; tome água na praça antes de visitar o suq."),
        "rival": ("Keep your goods sealed at the city gate; our wardens mind the weights today.", "Mantenha suas cargas seladas junto ao portão; nossos fiscais vigiam os pesos hoje."),
    },
    "maya": {
        "ally": ("Our scribes mark your banners among honored cities along the white sacbeob.", "Nossos escribas inscrevem seus estandartes entre as cidades honradas dos sacbeob."),
        "neutral": ("Ascend the limestone square in peace; observe the shadow of our gnomon.", "Suba à praça de calcário em paz; observe a sombra de nosso observatório."),
        "rival": ("Do not cross the ceremonial steps uninvited; the plaza guards watch the stelae.", "Não cruze as escadarias cerimoniais sem convite; a guarda vigia as estelas."),
    },
    "nordic": {
        "ally": ("Raise a horn at the chieftain's bench—oaths kept are never forgotten here.", "Erga um chifre no banco do Jarl — juramentos cumpridos jamais são esquecidos aqui."),
        "neutral": ("Step into the hall out of the wind; good timber and honest stories buy a seat.", "Entre no salão para fugir do vento; boa madeira e histórias honestas garantem assento."),
        "rival": ("Leave axes at the palisade, stranger; our hearth is sharp to uninvited blades.", "Deixe o machado na paliçada, forasteiro; nossa lareira não tolera lâminas sem convite."),
    },
    "pirates": {
        "ally": ("Any friend of our anchorage drinks free at the tavern tonight!", "Qualquer amigo do nosso ancoradouro bebe por conta da casa na taverna hoje!"),
        "neutral": ("Mind the moorings and keep your powder dry—step into the square and talk trade.", "Respeite os cabos no cais e mantenha a pólvora seca — entre na praça e fale de negócios."),
        "rival": ("Don't eye the fort cannons or the warehouse locks, mate; we've got eyes in the crow's nest.", "Não fique medindo os canhões do forte nem os cadeados do armazém, marujo; temos vigias no cesto."),
    },
}

ACTIONS = {
    "guarani": {
        "welcome": ("offers woven baskets of sweet corn and roasted manioc", "oferece cestos trançados de milho doce e mandioca assada"),
        "stories": ("sings a forest trail tale around the embers", "entoou um relato das trilhas da mata ao redor das brasas"),
        "trade_invitation": ("lays out clay vessels, seeds, and medicinal herbs for barter", "estende vasos de barro, sementes e ervas da mata para troca"),
        "cautious": ("keeps a quiet watch over the edge of the clearing", "mantém vigília silenciosa à beira da clareira"),
    },
    "haudenosaunee": {
        "welcome": ("presents a string of white wampum beads in greeting", "apresenta um fio de contas wampum brancas em saudação"),
        "stories": ("recounts winter council parables by the longhouse hearth", "narra parábolas do conselho de inverno junto à lareira da maloca"),
        "trade_invitation": ("opens dried Three Sisters provisions and furs for measured exchange", "abre provisões secas das Três Irmãs e peles para troca justa"),
        "cautious": ("stands formally beside the council post with arms folded", "permanece em postura formal junto ao poste do conselho"),
    },
    "hausa": {
        "welcome": ("pours cool spiced water from an earthenware jar", "serve água fresca com especiarias de uma ânfora de barro"),
        "stories": ("shares news from distant desert caravanserais", "compartilha notícias de caravanas e mercados distantes"),
        "trade_invitation": ("unrolls bolts of indigo cloth and brass scales", "desenrola peças de tecido anil e balanças de latão"),
        "cautious": ("records the visitor's seal carefully in the gate ledger", "anota com rigor o selo do viajante no registro do portão"),
    },
    "maya": {
        "welcome": ("offers roasted cacao beans in a painted stucco bowl", "oferece grãos de cacau torrados em tigela de estuque pintado"),
        "stories": ("compares star charts and seasonal calendar glyphs", "compara mapas estelares e glifos do calendário sazonal"),
        "trade_invitation": ("displays carved limestone, cotton weaves, and cacao cakes", "exibe calcário lavrado, tecidos de algodão e barras de cacau"),
        "cautious": ("surveys the terrace stairs with ceremonial reserve", "observa as escadarias do terraço com reserva cerimonial"),
    },
    "nordic": {
        "welcome": ("claps a heavy hand on a shoulder beside the mead barrel", "bate forte no ombro junto ao barril de hidromel"),
        "stories": ("recites a skaldic verse of storm-tossed fjords", "declama um verso escáldico sobre fiordes em tempestade"),
        "trade_invitation": ("sets forged iron ingots, salted fish, and spruce planks on the bench", "coloca lingotes forjados, peixe salgado e tábuas de pinho sobre o banco"),
        "cautious": ("rests a gauntleted hand near the carved shield rack", "apoia a mão enluvada perto do suporte de escudos"),
    },
    "pirates": {
        "welcome": ("raises a tin tankard near the harbor lamp", "ergue uma caneca de estanho sob a lanterna do cais"),
        "stories": ("spins a yarn about shoals, galleons, and reef passages", "conta causos sobre recifes, galeões e passagens secretas"),
        "trade_invitation": ("taps a branded rum barrel and unrolls a coastal manifest", "bate num barril marcado e desenrola um manifesto de carga"),
        "cautious": ("leans against a crate with one eye on the quay", "encosta-se num caixote sem tirar o olho do cais"),
    },
}

# All 30 ordered (visitor, host) pairs: (host_en, host_pt), (visitor_en, visitor_pt)
PAIRS = {
    ("guarani", "haudenosaunee"): (
        ("Guarani path-keeper, our Three Sisters gardens are kin to yours. Rest beneath the elm bark.", "Guardião Guarani, nossas roças das Três Irmãs são irmãs das suas. Descanse sob a casca de olmo."),
        ("Your arched longhouses shelter many fires like our tatyi. Let our peoples share seeds in peace.", "Suas malocas arqueadas abrigam muitos fogos como nossa tatyi. Que nossos povos troquem sementes em paz."),
    ),
    ("guarani", "hausa"): (
        ("Traveler of the green forests, step out of the sun into our mud-brick courtyard.", "Viajante das matas verdes, saia do sol e entre no frescor de nosso pátio de adobe."),
        ("Thick earthen walls hold coolness better than thatch against this heat! Our forest clays could learn from your bricks.", "Paredes espessas de barro guardam o frescor melhor que a palha neste calor! Nossa argila tem muito a aprender com seus tijolos."),
    ),
    ("guarani", "maya"): (
        ("Kin of the southern canopy, your painted clays echo the stucco of our plazas.", "Parente das copas do sul, suas argilas pintadas ecoam o estuque de nossas praças."),
        ("Look how you lift limestone above the jungle! Our Opy singers speak with wonder of your white roads.", "Veja como erguem calcário acima da selva! Nossos cantores da Opy falam maravilhados de suas estradas brancas."),
    ),
    ("guarani", "nordic"): (
        ("Light-footed woodsman! Your thatch would scatter in a northern gale, yet your hearth smells of honest timber.", "Mateiro de passo leve! Sua palha voaria num vendaval do norte, mas sua fogueira cheira a boa madeira."),
        ("And your longhouses stand like timber cliffs! Trade us iron axes and we shall teach your hunters the deep canopy.", "E suas casas longas se erguem como penhascos de madeira! Troquem machados de ferro e ensinaremos seus caçadores na mata fechada."),
    ),
    ("guarani", "pirates"): (
        ("Fresh off the jungle fringe, mate? Keep clear of the bilge and try some salted rations at the tavern.", "Acabou de sair da borda da selva, marujo? Afaste-se do porão e prove nossa ração salgada na taverna."),
        ("Even by the salt water you raise awnings like forest shade. Keep your ships from cutting our coastal palms!", "Mesmo junto à água salgada vocês erguem toldos como sombra da mata. Não derrubem nossas palmeiras da costa!"),
    ),
    ("haudenosaunee", "guarani"): (
        ("Runner of the Five Fires, come warm your hands by our communal hearth; here too every family has a voice.", "Mensageiro das Longhouses, aqueça as mãos em nossa fogueira comunal; aqui também cada família tem voz."),
        ("Your village breathes with the forest instead of shutting it behind walls. There is deep harmony in this clearing.", "Sua aldeia respira junto à floresta em vez de cercá-la com muros. Há profunda harmonia nesta clareira."),
    ),
    ("haudenosaunee", "hausa"): (
        ("Ambassador of wampum belts, our elders salute a people who govern with council and law.", "Embaixador dos cintos de wampum, nossos anciãos saúdam um povo que governa com conselho e lei."),
        ("Your city gates command the plain like a great confederacy. Let our runners carry your dyed cloth north.", "Seus portões dominam a planície como uma grande confederação. Deixe nossos mensageiros levarem seus panos tingidos ao norte."),
    ),
    ("haudenosaunee", "maya"): (
        ("Speaker of the northern councils, tread our limestone causeways and share what laws hold your longhouses together.", "Orador dos conselhos do norte, caminhe por nossos sacbeob e conte que leis unem suas malocas."),
        ("Your pyramid rises higher than our tallest elms, yet both our peoples measure unity through memory and calendar.", "Sua pirâmide sobe mais alto que nossos olmos, mas ambos os povos medem a união pela memória e pelo tempo."),
    ),
    ("haudenosaunee", "nordic"): (
        ("We know the strength of a stout palisade, wampum-bearer! Come test your stride at our moot square.", "Conhecemos a força de uma boa paliçada, portador de wampum! Venha medir passos na praça do nosso Thing."),
        ("Our curved bark roofs and your pitched pine halls share the same stubborn defiance against winter snow.", "Nossos tetos curvos de casca e seus salões de pinho partilham a mesma teimosia contra a neve do inverno."),
    ),
    ("haudenosaunee", "pirates"): (
        ("Look lively, council envoy—no long speeches on the quay unless they come with timber or hemp rope!", "Mexa-se, emissário do conselho — nada de discursos longos no cais a menos que tragam madeira ou corda de cânhamo!"),
        ("We guard our peace behind timber walls; you guard yours behind stone bastions and ships. Let neither break truce.", "Guardamos nossa paz atrás de paliçadas; vocês guardam a sua com bastiões e navios. Que nenhum rompa a trégua."),
    ),
    ("hausa", "guarani"): (
        ("Merchant of distant plains, your woven wool is bright beside our mud walls—rest by the cooking shelter.", "Mercador das planícies distantes, sua lã tecida brilha junto às nossas paredes — descanse no abrigo da cozinha."),
        ("Your weavers braid reeds as finely as our artisans dye indigo. Let us trade pottery for forest resins.", "Seus artesãos trançam fibras com a mesma fineza com que tingimos anil. Troquemos cerâmica por resinas da mata."),
    ),
    ("hausa", "haudenosaunee"): (
        ("Welcome, caravan factor! Few desert riders reach our northern woods; store your packs inside the council courtyard.", "Bem-vindo, mercador de caravanas! Poucos cavaleiros do deserto alcançam nossas matas; guarde seus fardos no pátio."),
        ("Your elevated granaries would keep dry even in river floods! Honest storage makes honest neighbors.", "Seus celeiros suspensos ficariam secos até em cheias de rio! Armazenamento honesto faz vizinhos honestos."),
    ),
    ("hausa", "maya"): (
        ("Factor of the red-earth cities, your market craft rivals the bustling stalls below our temple terrace.", "Mercador das cidades de barro vermelho, seus mercados rivalizam com as bancas sob nosso terraço."),
        ("Our scholars would trade whole scrolls of star lore for your glazed jars and salt-cured caravan hides.", "Nossos escribas trocariam pergaminhos estelares inteiros por seus potes e couros de caravana."),
    ),
    ("hausa", "nordic"): (
        ("From sand-wind to snow-frost! That bright tunic stands out against our dark spruce—come warm up by the forge.", "Do vento da areia à geada! Essa túnica clara destaca-se no nosso pinho escuro — venha aquecer-se na forja."),
        ("Iron and timber hold great value in the south; name your price in silver or grain and our ships will meet your riders.", "Ferro e madeira têm alto preço no sul; diga seu valor em prata ou grãos e nossas rotas encontrarão as suas."),
    ),
    ("hausa", "pirates"): (
        ("Now there is a merchant with silk worth more than salt fish! Step past the crates and let us haggle fairly.", "Aí sim um mercador com tecidos que valem mais que peixe salgado! Passe pelos caixotes e vamos negociar."),
        ("Even corsairs respect a clear ledger and dry warehouses. Keep the sea lanes safe and our suq will keep your sails mended.", "Até corsários respeitam livros limpos e armazéns secos. Mantenham as rotas seguras e nosso suq manterá suas velas."),
    ),
    ("maya", "guarani"): (
        ("Learned traveler of the white cities, look at our painted terracotta—our ancestors shared the forest's bounty.", "Sábio viajante das cidades brancas, veja nossa terracota pintada — nossos ancestrais partilharam a fartura da mata."),
        ("You keep the old forest rhythms alive in every oga and maize plot. May our scribes learn the names of your herbs.", "Vocês mantêm vivo o ritmo antigo da mata em cada oga e roça. Que nossos escribas aprendam o nome de suas ervas."),
    ),
    ("maya", "haudenosaunee"): (
        ("Star-watcher from the southern stone cities, walk beside our longhouses and count how our clans balance the council.", "Observador das estrelas das cidades de pedra, caminhe entre nossas malocas e veja como nossos clãs equilibram o conselho."),
        ("Your wampum strings record treaties as clearly as our carved stelae record kings. Wisdom wears different stone.", "Seus fios de wampum registram tratados com a mesma clareza que nossas estelas gravam reis."),
    ),
    ("maya", "hausa"): (
        ("Scribe of the jungle plazas, enter our suq and inspect ink, brass, and sun-dried granaries shaped for the dry season.", "Escriba das praças da selva, entre em nosso suq e veja tintas, latão e celeiros feitos para a estação seca."),
        ("Your geometric walls catch noon shadows cleanly enough to guide an astronomer's eye!", "Suas paredes geométricas projetam sombras tão nítidas que guiariam o olho de um astrônomo!"),
    ),
    ("maya", "nordic"): (
        ("Southern builder of white stone! Few men dare walk our snowy pine paths in woven sandals—come share roast meat.", "Construtor do sul de pedra branca! Poucos ousam cruzar nossa neve de sandálias — venha partilhar carne assada."),
        ("Stone endures, yet your carved timber halls gleam like obsidian under hearthlight. Teach our builders your roof trusses.", "A pedra perdura, mas seus salões de madeira entalhada brilham como obsidiana à luz da lareira."),
    ),
    ("maya", "pirates"): (
        ("A stargazer down on the pirate docks? Don't drop your astrolabe between the pier planks, scholar!", "Um astrônomo aqui no cais pirata? Não deixe seu astrolábio cair entre as tábuas do píer, sábio!"),
        ("Your navigators read the very same constellations we carve in limestone—trade me coastal tides for southern star tables.", "Seus navegadores leem as mesmas constelações que gravamos no calcário — troque marés por tabelas estelares."),
    ),
    ("nordic", "guarani"): (
        ("Traveler of the frozen seas, set down your heavy cloak; our shade trees and river breeze cool any wanderer.", "Viajante dos mares gelados, solte sua capa pesada; nossas árvores de sombra refrescam qualquer andarilho."),
        ("You clear space cleanly without slaughtering the forest around you—even a shipwright respects strong unbroken trunks.", "Vocês abrem clareiras sem devastar a floresta ao redor — até um carpinteiro naval respeita troncos inteiros."),
    ),
    ("nordic", "haudenosaunee"): (
        ("Skald-voyager, our gates open to travelers who honor hospitality and speak with steady truth.", "Navegador escaldo, nossos portões abrem-se a viajantes que honram a hospitalidade e falam com firme verdade."),
        ("A stout palisade, full granaries, and wide longhouses—your village looks ready to weather any siege or winter.", "Paliçada firme, celeiros cheios e malocas amplas — sua aldeia parece pronta para qualquer cerco ou inverno."),
    ),
    ("nordic", "hausa"): (
        ("Son of northern fjords, our adobe keeps the heat at bay just as your turf roofs keep out the frost.", "Filho dos fiordes do norte, nosso adobe barra o calor tal como seus tetos de turfa barram a geada."),
        ("I feared your desert had no shelter, yet this courtyard feels cooler than a mountain hall. Your craftsmen know clay!", "Temi que seu deserto não tivesse abrigo, mas este pátio é mais fresco que um salão serrano!"),
    ),
    ("nordic", "maya"): (
        ("Northern voyager, look upon our temple stairs and ball court; tell your skalds how stone stands tall in the jungle.", "Navegador do norte, contemple nossas escadarias e quadra de bola; conte aos escaldos como a pedra ergue-se na selva."),
        ("No king in the north stacked limestone so high—our oarsmen would sing of these terraced plazas for ten winters.", "Nenhum rei do norte empilhou calcário tão alto — nossos remadores cantariam estas praças por dez invernos."),
    ),
    ("nordic", "pirates"): (
        ("A true seafarer! Come aboard the tavern bench and tell us how your dragon-prows take a gale without breaking ribs!", "Um verdadeiro lobo do mar! Sente na taverna e conte como seus dracares aguentam temporal sem partir o cavername!"),
        ("Your broad-beamed galleons carry more cargo, yet give me one nimble longship and a coastal fog over a slow fort any day.", "Seus galeões levam mais carga, mas prefiro um dracar ágil na névoa costeira a qualquer fortaleza lenta."),
    ),
    ("pirates", "guarani"): (
        ("Sea-rover from the harbor towns, leave the cutlass outside the Opy; sit softly and taste warm corn broth.", "Navegante das cidades portuárias, deixe o sabre fora da Opy; sente-se em paz e prove caldo quente de milho."),
        ("Quiet air, full granaries, and clean timber roofs—a skipper could forget the tide for a whole moon here.", "Ar tranquilo, celeiros cheios e tetos limpos — um capitão quase esqueceria a maré por uma lua inteira aqui."),
    ),
    ("pirates", "haudenosaunee"): (
        ("Harbor quartermaster, keep steady pace along our paths; no swaggering near the council wampum.", "Contramestre do porto, mantenha passo firme pelas trilhas; nada de alarde junto ao wampum do conselho."),
        ("Honest timber stockades and tidy fields—looks like you run a tighter watch than half the admirals I know.", "Paliçadas bem assentadas e roças organizadas — vocês mantêm guarda melhor que metade dos almirantes que conheço."),
    ),
    ("pirates", "hausa"): (
        ("Ah, a coastal captain far inland! Keep your boots dry in the market lane and name what wares sit in your hold.", "Ah, um capitão costeiro longe do mar! Mantenha as botas secas na rua do mercado e diga que cargas traz no porão."),
        ("Gold scales, shaded roofs, and caravans thick as a merchant fleet—no wonder every skipper wants your dyes!", "Balanças de ouro, tetos sombreados e caravanas fartas — não admira que todo capitão cobice seus tecidos!"),
    ),
    ("pirates", "maya"): (
        ("Sailor of the open reefs, do not climb the observatory dome—speak from the square if you seek charts or trade.", "Marinheiro dos recifes, não suba na cúpula do observatório — fale da praça se busca cartas ou troca."),
        ("That round stone tower beats any lighthouse on the coast! Give a captain those star bearings and we'll never hit a reef.", "Essa torre redonda supera qualquer farol da costa! Dê essas marcações a um capitão e nunca mais batemos num recife."),
    ),
    ("pirates", "nordic"): (
        ("Look at this harbor salt—tall boots and sharp eyes! Let's see how your southern rig holds up beside our shipyard.", "Olhem esse lobo do mar — botas altas e olho vivo! Vamos ver se seu aparelho do sul aguenta nosso estaleiro."),
        ("Both our peoples live by keel, hemp rope, and salted barrels! Come wet your throat when your next longship lands.", "Ambos os povos vivem de quilha, corda de cânhamo e barril salgado! Venham beber quando seu dracar aportar."),
    ),
}

def update_lang(path, lang_idx):
    data = json.loads(path.read_text(encoding="utf-8"))
    for k, vals in ROLES.items():
        data[f"message.tribesofmca.encounter.role.{k}"] = vals[lang_idx]
    for cult, stances in STANCES.items():
        for st, vals in stances.items():
            data[f"message.tribesofmca.encounter.stance.{cult}.{st}"] = vals[lang_idx]
    for cult, acts in ACTIONS.items():
        for act, vals in acts.items():
            data[f"message.tribesofmca.encounter.action.{cult}.{act}"] = vals[lang_idx]
    for (v, h), (host_pair, vis_pair) in PAIRS.items():
        data[f"message.tribesofmca.encounter.pair.{v}_to_{h}.host"] = host_pair[lang_idx]
        data[f"message.tribesofmca.encounter.pair.{v}_to_{h}.visitor"] = vis_pair[lang_idx]
    if lang_idx == 0:
        data["message.tribesofmca.encounter.line"] = "[%s | %s] %s"
        data["message.tribesofmca.encounter.summary"] = "%s (%s) & %s (%s): %s"
        data["message.tribesofmca.diplomacy.emissary.accepted"] = "Delivered %s emissary gift to %s (trust=%s, stance=%s)."
        data["message.tribesofmca.diplomacy.emissary.same_culture"] = "This community already belongs to that culture; bring a gift from another people."
        data["message.tribesofmca.diplomacy.emissary.no_donor"] = "No recorded community of that origin culture exists yet in this world's ledger."
        data["message.tribesofmca.diplomacy.emissary.no_community"] = "This villager does not belong to a registered Tribes community yet."
        data["message.tribesofmca.diplomacy.emissary.invalid_item"] = "Hold a cultural prop from another people to deliver an emissary gift."
        data["message.tribesofmca.chronicle.header"] = "Tribes Chronicle: %s communities | %s relations (%s allied, %s rival)"
        data["message.tribesofmca.village.curfew.haudenosaunee"] = "Dusk falls: sentries beat the palisade drum and clear the main gate path."
        data["message.tribesofmca.village.curfew.hausa"] = "Evening call at the city gate: earthen lanterns lit along the fortified wall."
        data["message.tribesofmca.village.curfew.nordic"] = "Night watch sounds at the timber gate: hearths stoked inside the palisade."
        data["message.tribesofmca.village.curfew.default"] = "Night watch rises across the settlement perimeter."
        data["message.tribesofmca.village.breach_alert"] = "Wall watch alert! %s crossed inside the fortified perimeter!"
        data["message.tribesofmca.village.defense_thanks"] = "%s villagers honor your blade (defenses=%s)."
        data["message.tribesofmca.village.defense_hero"] = "Defender of %s! Your vigilance by the walls is celebrated across the settlement (%s defenses)."
        data["message.tribesofmca.village.gate.ally_day"] = "Gate watch salutes the allied envoy and waves them cleanly through the gate."
        data["message.tribesofmca.village.gate.ally_night"] = "Night gate guards lift a lantern for the allied envoy."
        data["message.tribesofmca.village.gate.neutral_day"] = "Gate sentries greet the traveler at the perimeter and point toward the plaza."
        data["message.tribesofmca.village.gate.neutral_night"] = "Night watch checks the traveler's lantern by the gate before granting passage."
        data["message.tribesofmca.village.gate.rival_day"] = "Gate guards keep shields raised at the entrance while escorting the rival envoy."
        data["message.tribesofmca.village.gate.rival_night"] = "Sentries hold the closed night gate, watching the rival traveler from the parapet."
    else:
        data["message.tribesofmca.encounter.line"] = "[%s | %s] %s"
        data["message.tribesofmca.encounter.summary"] = "%s (%s) e %s (%s): %s"
        data["message.tribesofmca.diplomacy.emissary.accepted"] = "Presente cultural de %s entregue a %s (confianca=%s, postura=%s)."
        data["message.tribesofmca.diplomacy.emissary.same_culture"] = "Esta comunidade ja pertence a essa cultura; traga um item cultural de outro povo."
        data["message.tribesofmca.diplomacy.emissary.no_donor"] = "Ainda nao ha comunidade registrada dessa cultura de origem na cronica."
        data["message.tribesofmca.diplomacy.emissary.no_community"] = "Este morador ainda nao pertence a uma comunidade registrada na cronica."
        data["message.tribesofmca.diplomacy.emissary.invalid_item"] = "Segure um artefato cultural de outro povo para entregar como emissario."
        data["message.tribesofmca.chronicle.header"] = "Cronica das Tribos: %s comunidades | %s relacoes (%s aliadas, %s rivais)"
        data["message.tribesofmca.village.curfew.haudenosaunee"] = "Anoitecer na palicada: vigias tocam o tambor do portao e fecham a passagem."
        data["message.tribesofmca.village.curfew.hausa"] = "Toque de recolher no portao da cidade: lanternas acesas ao longo da muralha."
        data["message.tribesofmca.village.curfew.nordic"] = "Vigilia noturna no portao de madeira: fogueiras reavivadas dentro da palicada."
        data["message.tribesofmca.village.curfew.default"] = "A guarda noturna assume o perimetro da aldeia."
        data["message.tribesofmca.village.breach_alert"] = "Alerta nas muralhas! %s invadiu o perimetro protegido!"
        data["message.tribesofmca.village.defense_thanks"] = "Moradores de %s agradecem sua defesa (defesas=%s)."
        data["message.tribesofmca.village.defense_hero"] = "Protetor de %s! Sua defesa das muralhas e celebrada por toda a vila (%s defesas)."
        data["message.tribesofmca.village.gate.ally_day"] = "A guarda do portao sauda o emissario aliado e libera passagem pela praca."
        data["message.tribesofmca.village.gate.ally_night"] = "Guardas noturnos erguem lanternas para guiar o emissario aliado pelo portao."
        data["message.tribesofmca.village.gate.neutral_day"] = "Sentinelas do portao cumprimentam o viajante e indicam o caminho ate a praca."
        data["message.tribesofmca.village.gate.neutral_night"] = "A vigia noturna confere a lanterna do viajante no portao antes de liberar entrada."
        data["message.tribesofmca.village.gate.rival_day"] = "Guardas do portao mantem escudos erguidos escoltando o emissario rival."
        data["message.tribesofmca.village.gate.rival_night"] = "Sentinelas mantem o portao fechado a noite e vigiam o viajante rival do parapeito."
    path.write_text(json.dumps(data, indent=2, ensure_ascii=False) + "\n", encoding="utf-8")

update_lang(LANG_DIR / "en_us.json", 0)
update_lang(LANG_DIR / "pt_br.json", 1)
print(f"Updated en_us.json and pt_br.json with {len(PAIRS)*2 + len(ROLES) + len(STANCES)*3 + len(ACTIONS)*4} encounter keys.")
