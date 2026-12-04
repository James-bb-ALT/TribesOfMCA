"""Deterministic 16px straw atlas and conventional baked block resources."""
from pathlib import Path
import json,random
from PIL import Image
ROOT=Path(__file__).resolve().parents[1]/'src/main/resources'
A=ROOT/'assets/tribesofmca'
def write(path,value):
 path.parent.mkdir(parents=True,exist_ok=True);path.write_text(json.dumps(value,indent=2)+'\n',encoding='utf8')
rng=random.Random(1600)
im=Image.new('RGB',(16,16))
colors=[(162,128,76),(180,146,91),(193,160,104),(205,173,115),(170,137,83)]
for x in range(16):
 base=rng.randrange(len(colors))
 for y in range(16):
  c=colors[(base+(1 if rng.random()<.16 else 0))%len(colors)]
  im.putpixel((x,y),c)
(A/'textures/block').mkdir(parents=True,exist_ok=True)
im.save(A/'textures/block/thatch.png')
fringe=Image.new('RGBA',(16,16),(0,0,0,0))
for x in range(16):
 length=10+(x*7%6)
 for y in range(length):fringe.putpixel((x,y),(*colors[(x+y//6)%len(colors)],255))
fringe.save(A/'textures/block/thatch_fringe.png')
tex={'all':'tribesofmca:block/thatch'}
write(A/'models/block/thatch_block.json',{'parent':'minecraft:block/cube_all','textures':tex})
textures={k:'tribesofmca:block/thatch' for k in ('bottom','top','side')}
for name in ('thatch_slab','thatch_ridge','thatch_eave'):
 write(A/f'models/block/{name}.json',{'parent':'minecraft:block/slab','textures':textures})
 write(A/f'models/block/{name}_top.json',{'parent':'minecraft:block/slab_top','textures':textures})
 write(A/f'blockstates/{name}.json',{'variants':{'type=bottom':{'model':f'tribesofmca:block/{name}'},'type=top':{'model':f'tribesofmca:block/{name}_top'},'type=double':{'model':'tribesofmca:block/thatch_block'}}})
for suffix,base_y in (('',0),('_top',8)):
 elements=[{'from':[0,base_y,0],'to':[16,base_y+8,16],'faces':{f:{'texture':'#side'} for f in ('up','down','north','south','east','west')}}]
 for face,lo,hi in [('north',[0,base_y-4,0],[16,base_y+8,0]),('south',[0,base_y-4,16],[16,base_y+8,16]),('east',[16,base_y-4,0],[16,base_y+8,16]),('west',[0,base_y-4,0],[0,base_y+8,16])]:
  elements.append({'from':lo,'to':hi,'faces':{face:{'texture':'#fringe','uv':[0,0,16,16]}}})
 write(A/f'models/block/thatch_eave{suffix}.json',{'textures':{**textures,'fringe':'tribesofmca:block/thatch_fringe','particle':'tribesofmca:block/thatch'},'elements':elements})
for name in ('thatch_stairs','thatch_corner'):
 for suffix,parent in (('','stairs'),('_inner','inner_stairs'),('_outer','outer_stairs')):
  write(A/f'models/block/{name}{suffix}.json',{'parent':'minecraft:block/'+parent,'textures':textures})
 variants={}
 for facing,angle in (('east',0),('south',90),('west',180),('north',270)):
  for half in ('bottom','top'):
   for shape in ('straight','inner_left','inner_right','outer_left','outer_right'):
    turn=angle+(-90 if shape.endswith('left') else 0)+(90 if half=='top' and shape!='straight' else 0)
    model={'model':'tribesofmca:block/'+name+('_inner' if shape.startswith('inner') else '_outer' if shape.startswith('outer') else ''),'y':turn%360,'uvlock':True}
    if half=='top':model['x']=180
    variants[f'facing={facing},half={half},shape={shape}']=model
 write(A/f'blockstates/{name}.json',{'variants':variants})
write(A/'blockstates/thatch_block.json',{'variants':{'':{'model':'tribesofmca:block/thatch_block'}}})
beam=[]
def cube(lo,hi,texture):return {'from':lo,'to':hi,'faces':{f:{'texture':texture} for f in ('up','down','north','south','east','west')}}
beam.extend([cube([4,0,3],[12,16,13],'#wood'),cube([3,0,4],[13,16,12],'#wood')])
for element in beam:
 for face in ('up','down'):element['faces'][face]['texture']='#end'
for y in (4,11):beam.append(cube([2,y,2],[14,y+2,14],'#rope'))
write(A/'models/block/bound_log.json',{'textures':{'wood':'minecraft:block/jungle_log','end':'minecraft:block/jungle_log_top','rope':'minecraft:block/stripped_bamboo_block','particle':'minecraft:block/jungle_log'},'elements':beam})
write(A/'blockstates/bound_log.json',{'variants':{'axis=y':{'model':'tribesofmca:block/bound_log'},'axis=x':{'model':'tribesofmca:block/bound_log','x':90,'y':90},'axis=z':{'model':'tribesofmca:block/bound_log','x':90}}})
for name in ('round_log','crossed_rafters'):
 elements=beam[:2] if name=='round_log' else [dict(cube([1,6,6],[15,10,10],'#wood'),rotation={'origin':[8,8,8],'axis':'y','angle':angle}) for angle in (-45,45)]
 write(A/f'models/block/{name}.json',{'textures':{'wood':'minecraft:block/jungle_log','end':'minecraft:block/jungle_log_top','particle':'minecraft:block/jungle_log'},'elements':elements})
 write(A/f'blockstates/{name}.json',{'variants':{'axis=y':{'model':'tribesofmca:block/'+name},'axis=x':{'model':'tribesofmca:block/'+name,'x':90,'y':90},'axis=z':{'model':'tribesofmca:block/'+name,'x':90}}})
write(A/'models/block/woven_basket.json',{'textures':{'basket':'tribesofmca:block/woven_panel','particle':'tribesofmca:block/woven_panel'},'elements':[cube([2,0,2],[14,2,14],'#basket'),cube([2,2,2],[4,11,14],'#basket'),cube([12,2,2],[14,11,14],'#basket'),cube([4,2,2],[12,11,4],'#basket'),cube([4,2,12],[12,11,14],'#basket')]})
corn=[]
for x,y,z in ((3,1,5),(7,0,8),(10,2,4)):
 corn.append(cube([x,y,z],[x+3,y+11,z+3],'#grain'))
corn.append(cube([3,12,6],[13,19,9],'#tie'))
write(A/'models/block/hanging_maize.json',{'textures':{'grain':'minecraft:block/hay_block_top','tie':'minecraft:block/stripped_bamboo_block','particle':'minecraft:block/hay_block_top'},'elements':corn})
for name in ('woven_basket','hanging_maize'):write(A/f'blockstates/{name}.json',{'variants':{'':{'model':'tribesofmca:block/'+name}}})
frieze=Image.new('RGB',(16,16),(151,77,53))
# Abstract square spiral, an artistic game motif rather than a religious emblem.
from PIL import ImageDraw
draw=ImageDraw.Draw(frieze)
draw.line([(2,2),(13,2),(13,13),(2,13),(2,6),(9,6),(9,10),(6,10)],fill=(228,207,164),width=2)
frieze.save(A/'textures/block/painted_clay.png')
weave=Image.new('RGB',(16,16))
for x in range(16):
 for y in range(16):weave.putpixel((x,y),((178,139,78) if (x//2+y//2)%2 else (206,177,113)) if x%4 and y%4 else (125,96,53))
weave.save(A/'textures/block/woven_panel.png')
for name in ('painted_clay','woven_panel'):
 write(A/f'models/block/{name}.json',{'parent':'minecraft:block/cube_all','textures':{'all':'tribesofmca:block/'+name}})
 write(A/f'blockstates/{name}.json',{'variants':{'':{'model':'tribesofmca:block/'+name}}})
names=('thatch_block','thatch_stairs','thatch_slab','thatch_ridge','thatch_eave','thatch_corner','bound_log','woven_panel','painted_clay','round_log','crossed_rafters','woven_basket','hanging_maize')
for name in names:
 write(A/f'models/item/{name}.json',{'parent':'tribesofmca:block/'+name})
 write(ROOT/f'data/tribesofmca/loot_tables/blocks/{name}.json',{'type':'minecraft:block','pools':[{'rolls':1,'entries':[{'type':'minecraft:item','name':'tribesofmca:'+name}],'conditions':[{'condition':'minecraft:survives_explosion'}]}]})
ingredients={'thatch_block':['minecraft:wheat','minecraft:string'],'thatch_stairs':['tribesofmca:thatch_block'],'thatch_slab':['tribesofmca:thatch_block'],'thatch_ridge':['tribesofmca:thatch_slab','minecraft:string'],'thatch_eave':['tribesofmca:thatch_slab','minecraft:bamboo'],'thatch_corner':['tribesofmca:thatch_stairs','minecraft:string'],'bound_log':['minecraft:jungle_log','minecraft:string'],'woven_panel':['minecraft:bamboo','minecraft:string'],'painted_clay':['minecraft:terracotta','minecraft:white_dye'],'round_log':['minecraft:jungle_log'],'crossed_rafters':['tribesofmca:round_log','minecraft:string'],'woven_basket':['tribesofmca:woven_panel','minecraft:string'],'hanging_maize':['minecraft:wheat','minecraft:wheat','minecraft:string']}
for name,items in ingredients.items():write(ROOT/f'data/tribesofmca/recipes/{name}.json',{'type':'minecraft:crafting_shapeless','ingredients':[{'item':i} for i in items],'result':{'item':'tribesofmca:'+name}})
for name in ('thatch_slab','thatch_ridge','thatch_eave'):
 write(ROOT/f'data/tribesofmca/loot_tables/blocks/{name}.json',{'type':'minecraft:block','pools':[{'rolls':1,'entries':[{'type':'minecraft:item','name':'tribesofmca:'+name,'functions':[{'function':'minecraft:set_count','count':2,'conditions':[{'condition':'minecraft:block_state_property','block':'tribesofmca:'+name,'properties':{'type':'double'}}]}]}],'conditions':[{'condition':'minecraft:survives_explosion'}]}]})
for lang,labels in [('pt_br',('Palha estrutural','Escadas de palha','Laje de palha','Cumeeira de palha','Beiral de palha','Canto de palha')),('en_us',('Thatch','Thatch stairs','Thatch slab','Thatch ridge','Thatch eave','Thatch corner'))]:
 p=A/f'lang/{lang}.json';d=json.loads(p.read_text(encoding='utf8'));d.update({'block.tribesofmca.'+n:l for n,l in zip(names,labels)});write(p,d)
for lang,labels in [('pt_br',('Tronco amarrado','Painel trançado','Barro com grafismo artístico')),('en_us',('Bound timber','Woven panel','Painted clay'))]:
 p=A/f'lang/{lang}.json';d=json.loads(p.read_text(encoding='utf8'));d.update({'block.tribesofmca.'+n:l for n,l in zip(names[6:9],labels)});write(p,d)
for lang,labels in [('pt_br',('Tronco arredondado','Caibros cruzados','Cesto trançado','Milho pendurado')),('en_us',('Rounded timber','Crossed rafters','Woven basket','Hanging maize'))]:
 p=A/f'lang/{lang}.json';d=json.loads(p.read_text(encoding='utf8'));d.update({'block.tribesofmca.'+n:l for n,l in zip(names[9:],labels)});write(p,d)
for tool,ids in [('hoe',names[:6]),('axe',('bound_log','round_log','crossed_rafters','woven_panel','woven_basket')),('pickaxe',('painted_clay',))]:
 path=ROOT/f'data/minecraft/tags/blocks/mineable/{tool}.json'
 values=json.loads(path.read_text()).get('values',[]) if path.exists() else []
 write(path,{'replace':False,'values':list(dict.fromkeys(values+['tribesofmca:'+name for name in ids]))})
print('13 static architectural blocks, 16px textures, baked models, recipes, loot and translations generated.')
