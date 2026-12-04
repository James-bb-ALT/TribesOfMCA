#!/usr/bin/env python3
"""Check Forge source resources without running Minecraft (Python 3 stdlib only)."""
from pathlib import Path
from collections import Counter
import json, sys, struct
root=Path(__file__).resolve().parent/'src/main/resources'
issues=[]
def require(condition,description):
    if not condition:issues.append(description)
for file in root.rglob('*.json'):
    try:json.loads(file.read_text('utf-8'))
    except (ValueError,UnicodeError) as err:issues.append(f'JSON invalido {file}: {err}')
cultures=list((root/'data/tribesofmca/culture').glob('*.json'))
founding=list((root/'data/tribesofmca/founding_profile').glob('*.json'))
pngs=list((root/'assets/tribesofmca/skins/clothing').rglob('*.png'))
require(len(cultures)==6,f'Esperava 6 culturas, encontrei {len(cultures)}')
require(len(founding)==6,f'Esperava 6 perfis, encontrei {len(founding)}')
require(len(pngs)==1393,f'Esperava 1393 PNGs, encontrei {len(pngs)}')
for file in pngs:
    data=file.read_bytes()
    require(len(data)>24 and data[:8]==b'\x89PNG\r\n\x1a\n',f'PNG invalido: {file}')
    if len(data)>=24:
        width,height=struct.unpack('>II',data[16:24])
        expected=(64,64) if '/pirates/' in file.as_posix() else (128,128)
        require((width,height)==expected,f'Dimensoes inesperadas: {file}: {width}x{height} vs {expected}')
entries=json.loads((root/'data/tribesofmca/skins/clothing/pirates.json').read_text('utf-8'))
require(len(entries)==110,f'Esperava 110 roupas piratas, encontrei {len(entries)}')
for item in entries:
    ns,path=item['id'].split(':',1)
    require((root/'assets'/ns/(path if path.endswith('.png') else path+'.png')).exists(),f'Roupa sem imagem: {item["id"]}')
neutral_entries=json.loads((root/'data/tribesofmca/skins/clothing/neutral.json').read_text('utf-8'))
require(len(neutral_entries)==255,f'Esperava 255 roupas neutras, encontrei {len(neutral_entries)}')
expanded=json.loads((root/'data/tribesofmca/skins/clothing/expanded.json').read_text('utf-8'))
require(len(expanded)==788,f'Esperava 788 roupas novas, encontrei {len(expanded)}')
extra=json.loads((root/'data/tribesofmca/skins/clothing/extra_500.json').read_text('utf-8'))
require(len(extra)==240,'Esperadas 240 roupas adicionais')
ids=set()
for item in entries+neutral_entries+expanded+extra:
    name=item.get('id')
    require(isinstance(name,str) and name not in ids,f'ID de roupa duplicado ou invalido: {name}')
    ids.add(name)
    if isinstance(name,str) and ':' in name:
        ns,path=name.split(':',1)
        require((root/'assets'/ns/path).exists(),f'Roupa neutra ou pirata sem imagem: {name}')
for culture in ('nordic','guarani','maya','hausa','haudenosaunee'):
    for variant in ('a','b','leader',*[f'variant_{i:02}' for i in range(1,49)]):
        require(f'tribesofmca:skins/clothing/normal/neutral/{culture}/{variant}.png' in ids,
                f'Roupa sem registro para {culture}/{variant}')
# Real files, registrations and distinct generated variants for every culture/model.
import hashlib
normal=root/'assets/tribesofmca/skins/clothing/normal'
for culture in ('nordic','guarani','maya','hausa','haudenosaunee'):
    folder=normal/'neutral'/culture
    civilian=[folder/'a.png',folder/'b.png']+[folder/f'variant_{i:02}.png' for i in range(1,49)]
    require(all(f.is_file() for f in civilian),f'Faltam roupas para {culture}')
    require(len({hashlib.sha256(f.read_bytes()).digest() for f in civilian if f.is_file()})==50,f'Variantes repetidas: {culture}')
    leader='tribesofmca:skins/clothing/normal/neutral/'+culture+'/leader.png'
    require(any(e.get('id')==leader and e.get('exclude') is True for e in neutral_entries),f'Lider nao registrado/excluido do sorteio: {culture}')
for gender in ('male','female'):
    folder=normal/gender/'pirates/civilian'
    civilian=list(folder.glob('*.png'))
    require(len(civilian)==70,f'Piratas {gender}: esperadas 70 roupas civis')
    require(len({hashlib.sha256(f.read_bytes()).digest() for f in civilian})==70,f'Variantes piratas repetidas: {gender}')
for culture in ('nordic','guarani','maya','hausa','haudenosaunee'):
    for gender in ('male','female'):
        group=[f'tribesofmca:skins/clothing/normal/{gender}/{culture}/civilian/variant_{i:02}.png' for i in range(1,71)]
        require(all(key in ids for key in group),f'Faltam 50 roupas {gender} para {culture}')
        files=[root/'assets'/key.replace(':','/',1) for key in group]
        require(len({hashlib.sha256(f.read_bytes()).digest() for f in files if f.is_file()})==70,f'Variantes iguais {gender}/{culture}')
for culture in ('nordic','guarani','maya','hausa','haudenosaunee','pirates'):
    for gender in ('male','female'):
        for i in range(1,4):
            key=f'tribesofmca:skins/clothing/normal/{gender}/{culture}/leaders/leader_{i:02}.png'
            require(any(e.get('id')==key and e.get('exclude') is True for e in expanded),f'Lider ausente: {key}')
        jobs=[e for e in expanded if e['id'].startswith(f'tribesofmca:skins/clothing/normal/{gender}/{culture}/professions/')]
        require(len(jobs)==21 and all(e.get('exclude') is True for e in jobs),f'Profissoes incompletas: {gender}/{culture}')
require('16.0.0-rc.1' in (root/'META-INF/mods.toml').read_text('utf-8'),'mods.toml com versao incorreta')
reactions={'greet','greet_hostile','listen','listen_resentment','listen_ultimatum','apology','threat','parley_accepted','parley_rejected'}
for locale in ('pt_br','en_us'):
    langfile=root/'assets/tribesofmca/lang'/f'{locale}.json'
    require(langfile.is_file(),f'Idioma social {locale} nao encontrado')
    if langfile.is_file():
        translations=json.loads(langfile.read_text('utf-8'))
        for reaction in reactions:
            require('message.tribesofmca.social.'+reaction in translations,f'Falta frase {locale}: {reaction}')
            require('message.tribesofmca.social.pirates.'+reaction in translations,f'Falta frase pirata {locale}: {reaction}')

# 0.9.1: every scripted cultural topic must have PT/EN copy; never fake missing
# translations with a generic native MCA topic or overwrite MCA Conversations assets.
import re
catalog=(Path(__file__).resolve().parent/'src/main/java/dev/arandu/tribes/politics/CulturalDialogueCatalog.java').read_text('utf-8')
topics=re.findall(r'm\.put\("tribesofmca:([a-z_]+)"\s*,\s*List\.of\((.*?)\)\);',catalog,re.S)
require(len(topics)==6,f'Esperava 6 catalogos de dialogo cultural, encontrei {len(topics)}')
keys=[]
for culture,text in topics:
    topic_ids=re.findall(r'new Topic\("([a-z_]+)"',text)
    require(len(topic_ids)==9,f'Esperava 9 assuntos para {culture}, encontrado {topic_ids}')
    require(len(set(topic_ids))==9,f'Assuntos repetidos em {culture}')
    keys.extend('message.tribesofmca.cultural.'+culture+'.'+topic for topic in topic_ids)
require(len(set(keys))==54,f'Esperava 54 chaves culturais, encontrado {len(set(keys))}')
for locale in ('pt_br','en_us'):
    translations=json.loads((root/'assets/tribesofmca/lang'/f'{locale}.json').read_text('utf-8'))
    for key in keys+[k+".reply" for k in keys]:
        require(isinstance(translations.get(key),str) and len(translations[key].strip())>3,
            f'Dialogo cultural ausente/vazio {locale}: {key}')

# 0.9.5 3-D display props: six real registered (but not wearable) cosmetic items.
prop_ids=('nordic_hall_clasp','guarani_garden_pouch','maya_study_tablet',
          'hausa_market_satchel','haudenosaunee_council_token','pirates_naval_compass')
model_root=root/'assets/tribesofmca/models/item'
tex_root=root/'assets/tribesofmca/textures/item'
recipe_root=root/'data/tribesofmca/recipes'
architecture={'thatch_block','thatch_stairs','thatch_slab','thatch_ridge','thatch_eave','thatch_corner','bound_log','woven_panel','painted_clay','round_log','crossed_rafters','woven_basket','hanging_maize','bark_panel','bark_wall','bark_roof','bark_roof_slope_22','bark_roof_slope_45','bark_roof_slope_67','bark_roof_cap','bark_roof_end','bent_wooden_beam','bound_wooden_beam','wooden_lattice','woven_bark_panel','palisade_log','palisade_spike','palisade_brace','palisade_corner','palisade_gate','wampum_rack','adobe_block','adobe_bricks','adobe_plaster','adobe_stairs','adobe_slab','adobe_wall','adobe_pillar','adobe_buttress','hausa_geometric_relief','hausa_decorated_adobe','hausa_horizontal_frieze','hausa_vertical_frieze','hausa_decorated_column','hausa_door_frame','hausa_window_frame','hausa_pinnacle','hausa_pinnacle_corner','adobe_arch','adobe_arch_corner','adobe_arch_pointed','adobe_vault','adobe_dome','adobe_dome_cap','adobe_parapet','adobe_roof_edge','palm_wood_beam','woven_palm_roof','conical_thatch_roof','market_awning','clay_storage_jar','hanging_fabric','decorative_mat','limestone_block','limestone_bricks','limestone_stairs','limestone_slab','limestone_wall','weathered_limestone','carved_limestone','white_stucco','red_stucco','ochre_stucco','painted_stucco','maya_geometric_frieze','maya_carved_panel','maya_decorated_cornice','maya_relief_block','maya_carved_column','maya_stela','maya_altar','maya_roof_comb','maya_decorative_mask','maya_stair_balustrade','limestone_column','limestone_capital','limestone_architrave','corbel_vault','corbel_vault_corner','stepped_platform_edge','sloped_stone_wall','ballcourt_stone_ring','rounded_stone_wall','rounded_stone_roof','rounded_thatch_end','palm_thatch_roof','woven_wooden_wall','wooden_roof_beam','wooden_shingle_block','wooden_shingle_stairs','wooden_shingle_slab','wooden_shingle_corner','wooden_shingle_ridge','wooden_shingle_eave','curved_wooden_roof','wooden_roof_end','turf_roof_block','turf_roof_stairs','turf_roof_slab','turf_roof_corner','turf_roof_edge','turf_roof_ridge','norse_wooden_beam','norse_carved_beam','norse_diagonal_brace','norse_wooden_column','norse_roof_support','norse_vertical_planks','norse_wooden_railing','stone_foundation','rough_stone_wall','norse_dragon_roof_finial','norse_carved_roof_end','norse_crossed_beam','norse_carved_pillar','norse_knotwork_panel','norse_carved_door_frame','norse_round_shield','norse_decorative_frieze','norse_long_table','norse_wooden_bench','norse_sleeping_platform','norse_food_rack','norse_weapon_rack','norse_storage_barrel','norse_hay_rack','norse_animal_trough','norse_forge_hearth','norse_forge_bellows','norse_stone_hearth','clay_roof_tile','clay_roof_tile_stairs','clay_roof_tile_slab','clay_roof_ridge','clay_roof_corner','clay_roof_eave','weathered_clay_roof_tile','white_plaster_wall','weathered_plaster_wall','colonial_brick_wall','colonial_stone_base','colonial_wooden_column','colonial_arch','colonial_arcade','colonial_balcony','colonial_railing','wooden_shutters','colonial_window_frame','colonial_door_frame','colonial_cornice','colonial_wall_lantern','dock_planks','dock_support_pillar','dock_cross_brace','dock_mooring_post','rope_coil','cargo_net','wooden_crate','cargo_barrel','harbor_crane','anchor_decoration','tavern_table','tavern_bench','tavern_counter','bottle_shelf','fabric_awning','navigation_table','coastal_fort_stone','fort_bastion_corner','fort_parapet','fort_embrasure','fort_cannon_mount'}
require(len(list(model_root.glob('*.json')))==194,'Esperava 12 objetos/equipamentos e 182 blocos arquitetônicos')
for name in architecture:
    require((model_root/(name+'.json')).is_file(),f'Modelo arquitetônico ausente: {name}')
    require((root/'assets/tribesofmca/blockstates'/(name+'.json')).is_file(),f'Blockstate ausente: {name}')
require(len(list(tex_root.glob('*.png')))==12,'Esperava seis objetos e seis icones de armadura')
require(len(list(recipe_root.glob('*.json')))==194,'Esperava 12 receitas cosméticas e 182 arquitetônicas')
for prop in prop_ids:
    model=model_root/(prop+'.json')
    tex=tex_root/(prop+'.png')
    recipe=recipe_root/(prop+'.json')
    require(model.is_file() and tex.is_file() and recipe.is_file(),f'Objeto sem modelo/textura/receita: {prop}')
    if not all(f.is_file() for f in (model,tex,recipe)):continue
    data=json.loads(model.read_text('utf-8'))
    elements=data.get('elements',[])
    require(len(elements)>=2,f'{prop}: modelo sem relevo 3D')
    require(data.get('parent')=='minecraft:block/block',f'{prop}: parent de modelo invalido')
    require(data.get('textures',{}).get('all')=='tribesofmca:item/'+prop,f'{prop}: referencia textura')
    for element in elements:
        a,b=element.get('from',[]),element.get('to',[])
        require(len(a)==len(b)==3 and all(0<=v<u<=16 for v,u in zip(a,b)),f'{prop}: cubo invalido')
        require(all(x in element.get('faces',{}) for x in ('north','south','east','west','up','down')),
                f'{prop}: faces 3D incompletas')
    raw=tex.read_bytes()
    require(raw[:8]==b'\x89PNG\r\n\x1a\n' and tuple(struct.unpack('>II',raw[16:24]))==(16,16),f'{prop}: imagem 16x16 invalida')
    crafted=json.loads(recipe.read_text('utf-8'))
    require(crafted.get('type')=='minecraft:crafting_shapeless' and
            crafted.get('result',{}).get('item')=='tribesofmca:'+prop and
            crafted.get('result',{}).get('count')==1 and
            len(crafted.get('ingredients',[]))==2,f'{prop}: receita invalida')
    for locale in ('en_us','pt_br'):
        translations=json.loads((root/'assets/tribesofmca/lang'/f'{locale}.json').read_text('utf-8'))
        require(bool(translations.get('item.tribesofmca.'+prop)),f'{prop}: nome localizado em {locale} ausente')

# 2.0.0-rc.1: six HEAD-slot ArmorItems. Their geometry is the *vanilla*
# armor renderer attached to MCA; 64x32 material textures, not 3D display props.
wear_ids=('nordic_hall_helm','guarani_ceremonial_headband','maya_study_headdress',
          'hausa_market_turban','haudenosaunee_council_band','pirates_naval_hat')
for culture,item in zip(('nordic','guarani','maya','hausa','haudenosaunee','pirates'),wear_ids):
    files=(model_root/(item+'.json'),tex_root/(item+'.png'),recipe_root/(item+'.json'),
        root/'assets/tribesofmca/textures/models/armor'/(culture+'_layer_1.png'))
    require(all(f.is_file() for f in files),f'{culture}: wearable resource absent')
    if not all(f.is_file() for f in files):continue
    model=json.loads(files[0].read_text('utf8'))
    require(model.get('parent')=='minecraft:item/generated' and
        model.get('textures',{}).get('layer0')=='tribesofmca:item/'+item,f'{culture}: invalid wearable model')
    for path,dims in ((files[1],(16,16)),(files[3],(64,32))):
        buf=path.read_bytes()
        require(buf[:8]==b'\x89PNG\r\n\x1a\n' and tuple(struct.unpack('>II',buf[16:24]))==dims,
            f'{culture}: invalid PNG dimension for {path}')
    crafted=json.loads(files[2].read_text('utf8'))
    require(crafted.get('type')=='minecraft:crafting_shapeless' and
        crafted.get('result',{}).get('item')=='tribesofmca:'+item and
        any(ing.get('item')=='minecraft:leather_helmet' for ing in crafted.get('ingredients',[])),
        f'{culture}: wearable recipe invalid')
    for locale in ('en_us','pt_br'):
        translations=json.loads((root/'assets/tribesofmca/lang'/f'{locale}.json').read_text('utf8'))
        require(bool(translations.get('item.tribesofmca.'+item)),f'{culture}: no {locale} wearable label')

for tag, expected in [('humanoid_npc', 11), ('guard', 2)]:
    path=root/'data/mcamobcompat/tags/entity_types'/f'{tag}.json'
    if not path.is_file():
        issues.append(f'Missing optional dwarf classification: {tag}')
        continue
    document=json.loads(path.read_text('utf-8'))
    values=document.get('values',[])
    require(document.get('replace') is False and len(values)==expected,
        f'{tag}: invalid dwarf tag count or destructive replacement')
    require(all(isinstance(v,dict) and v.get('required') is False and
        v.get('id','').startswith(('simpledwarves:','dwarfs_tyranny:')) and
        'skeleton' not in v.get('id','') for v in values),
        f'{tag}: dwarf dependencies must remain optional; living NPCs only')

if issues:
    for issue in issues:print('ERRO:',issue)
    sys.exit(1)
import subprocess
subprocess.run([sys.executable, str(Path(__file__).resolve().parent/'Verificar-Estruturas-070.py')], check=True)
print('PASS: 6 artefatos 3D + 6 helmets vestiveis | 12 receitas | 24 nomes localizados')
print('PASS: 6 culturas | 1393 texturas e registros | JSONs validos | mods.toml 16.0.0-rc.1')
