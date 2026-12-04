"""Original compact cultural village templates for Minecraft 1.20.1 (nbtlib 2.0.4).
Not historical reconstructions. Uses vanilla blocks and native MCA inhabitants.
"""
from pathlib import Path
import json,gzip,hashlib
import nbtlib as n
R=Path(__file__).resolve().parents[1]/'src/main/resources/data/tribesofmca'
CULTURES=['nordic','guarani','maya','hausa','haudenosaunee','pirates']
PALETTES={
'nordic':('spruce_planks','stripped_spruce_log','dark_oak_planks','stone_bricks','blue'),
'guarani':('jungle_planks','stripped_jungle_log','mangrove_roots','mud_bricks','green'),
'maya':('smooth_sandstone','cut_sandstone','chiseled_sandstone','stone_bricks','cyan'),
'hausa':('terracotta','smooth_red_sandstone','cut_red_sandstone','mud_bricks','orange'),
'haudenosaunee':('dark_oak_planks','stripped_dark_oak_log','spruce_planks','cobblestone','red'),
'pirates':('oak_planks','spruce_log','dark_oak_planks','cobblestone','black')}
def jsonfile(path,obj):
 path.parent.mkdir(parents=True,exist_ok=True);path.write_text(json.dumps(obj,indent=2,ensure_ascii=False)+'\n',encoding='utf8')
manifest=[]
for culture in CULTURES:
 wall,pillar,roof,foundation,color=PALETTES[culture];blocks={};palette=[];indices={};entities=[];beds=[]
 def state(name,props=None):
  name='minecraft:'+name;key=(name,tuple(sorted((props or {}).items())))
  if key not in indices:
   obj=n.Compound({'Name':n.String(name)})
   if props:obj['Properties']=n.Compound({k:n.String(v) for k,v in props.items()})
   indices[key]=len(palette);palette.append(obj)
  return indices[key]
 def block(x,y,z,name,props=None,nbt=None):
  assert 0<=x<49 and 0<=z<49 and 0<=y<24,(x,y,z)
  blocks[x,y,z]=(state(name,props),nbt)
 def box(x1,y1,z1,x2,y2,z2,name,props=None):
  for x in range(x1,x2+1):
   for y in range(y1,y2+1):
    for z in range(z1,z2+1):block(x,y,z,name,props)
 # A buried foundation, low perimeter, cleared footprint and cross paths.
 box(0,0,0,48,3,48,foundation)
 box(0,4,0,48,4,48,'grass_block',{'snowy':'false'})
 box(0,5,0,48,22,48,'air')
 box(21,4,0,27,4,48,'gravel');box(0,4,21,48,4,27,'gravel')
 def bed(x,y,z):
  block(x,y,z,color+'_bed',{'facing':'north','part':'foot','occupied':'false'})
  block(x,y,z-1,color+'_bed',{'facing':'north','part':'head','occupied':'false'});beds.append((x,y,z))
 def house(x,z,w,d,kind):
  floor=5 if culture=='guarani' else 4
  if culture=='guarani':
   for xx in [x,x+w-1]:
    for zz in [z,z+d-1]:box(xx,4,zz,xx,6,zz,pillar,{'axis':'y'})
  box(x,floor,z,x+w-1,floor,z+d-1,wall)
  box(x,floor+1,z,x+w-1,floor+4,z+d-1,wall)
  box(x+1,floor+1,z+1,x+w-2,floor+4,z+d-2,'air')
  for xx in [x,x+w-1]:
   for zz in [z,z+d-1]:box(xx,floor+1,zz,xx,floor+4,zz,pillar,{'axis':'y'} if 'log' in pillar else None)
  door=x+w//2
  block(door,floor+1,z+d-1,'air');block(door,floor+2,z+d-1,'air')
  if floor==5:block(door,5,z+d,'jungle_stairs',{'facing':'north','half':'bottom','shape':'straight','waterlogged':'false'})
  else:
   for half,yy in [('lower',floor+1),('upper',floor+2)]:block(door,yy,z+d-1,('spruce' if culture=='nordic' else 'oak')+'_door',{'facing':'south','half':half,'hinge':'left','open':'false','powered':'false'})
  if culture=='guarani':
   box(x+1,floor+2,z,x+w-2,floor+3,z,'air')
   box(x,floor+2,z+2,x,floor+3,z+d-3,'air')
  else:
   for xx in [x+1,x+w-2]:block(xx,floor+2,z,'glass_pane',{'north':'false','south':'false','east':'true','west':'true','waterlogged':'false'})
  if culture in ['maya','hausa']:
   box(x,floor+5,z,x+w-1,floor+5,z+d-1,roof)
   for xx in range(x,x+w,2):block(xx,floor+6,z,roof);block(xx,floor+6,z+d-1,roof)
  else:
   for step in range(w//2+1):
    box(x+step,floor+5+step//2,z,x+w-1-step,floor+5+step//2,z+d-1,roof)
  bed(x+2,floor+1,z+3);bed(x+w-3,floor+1,z+3)
  block(x+1,floor+1,z+d-2,'barrel',{'facing':'up','open':'false'},n.Compound({'id':n.String('minecraft:barrel')}))
  block(x+w-2,floor+1,z+d-2,['composter','cartography_table','loom','fletching_table'][kind%4])
  block(door,floor+4,z+d-2,'lantern',{'hanging':'true','waterlogged':'false'})
  for sex,xx in [('male',x+2),('female',x+w-3)]:
   yy=floor+1;zz=z+d-3
   tag=n.Compound({'id':n.String('mca:'+sex+'_villager'),'Age':n.Int(0),'AgeState':n.Int(5),'PersistenceRequired':n.Byte(1),'ForgeData':n.Compound({'tribes_structure_culture':n.String('tribesofmca:'+culture)})})
   entities.append(n.Compound({'pos':n.List[n.Double]([xx+.5,yy,zz+.5]),'blockPos':n.List[n.Int]([xx,yy,zz]),'nbt':tag}))
 # Four homes; elongated longhouses for Nordic and Haudenosaunee.
 size=(13,15) if culture in ['nordic','haudenosaunee'] else (11,12)
 for i,(x,z) in enumerate([(4,3),(32,3),(4,31),(32,31)]):house(x,z,*size,i)
 # Central civic feature differs per culture.
 if culture=='maya':
  for k in range(3):box(18+k,5+k,18+k,30-k,5+k,30-k,'smooth_sandstone')
  box(23,8,23,25,8,25,'chiseled_sandstone');block(24,9,24,'lantern',{'hanging':'false','waterlogged':'false'})
 elif culture=='hausa':
  box(18,4,18,30,4,30,'smooth_sandstone');box(22,5,22,26,5,26,'cut_sandstone');box(23,5,23,25,5,25,'water',{'level':'0'})
  for x in [18,30]:
   for z in [18,30]:box(x,5,z,x,8,z,'oak_fence');box(x-1,9,z-1,x+1,9,z+1,'orange_wool')
 elif culture=='pirates':
  box(19,4,8,29,4,40,'spruce_planks')
  for z in range(8,41,4):block(19,5,z,'oak_fence');block(29,5,z,'oak_fence')
  box(23,5,23,25,10,25,'spruce_log',{'axis':'y'});box(24,10,20,24,14,23,'black_wool')
 elif culture=='nordic':
  box(19,4,19,29,4,29,'stone_bricks')
  for x,z in [(19,19),(29,19),(19,29),(29,29)]:box(x,5,z,x,8,z,'spruce_log',{'axis':'y'})
  box(19,9,19,29,9,29,'spruce_planks');block(24,5,24,'campfire',{'facing':'north','lit':'false','signal_fire':'false','waterlogged':'false'})
 elif culture=='haudenosaunee':
  box(19,4,19,29,4,29,'dark_oak_planks')
  for x in [20,28]:box(x,5,20,x,5,28,'oak_slab',{'type':'bottom','waterlogged':'false'})
  box(23,5,23,25,5,25,'spruce_slab',{'type':'bottom','waterlogged':'false'})
 else:
  box(19,4,19,29,4,29,'moss_block')
  for x,z in [(19,19),(29,19),(19,29),(29,29)]:box(x,5,z,x,8,z,'jungle_log',{'axis':'y'})
  box(19,9,19,29,9,29,'jungle_leaves',{'distance':'1','persistent':'true','waterlogged':'false'})
  box(23,5,23,25,5,25,'jungle_slab',{'type':'bottom','waterlogged':'false'})
 # Shared food patch and bell; crops are reachable from the path.
 for x in range(18,21):
  for z in range(33,44):block(x,4,z,'farmland',{'moisture':'7'});block(x,5,z,'wheat',{'age':'7'})
 box(17,4,33,17,4,43,'water',{'level':'0'})
 block(24,5,31,'bell',{'attachment':'floor','facing':'north','powered':'false'})
 tagblocks=[]
 for pos,(idx,be) in sorted(blocks.items()):
  obj=n.Compound({'pos':n.List[n.Int](pos),'state':n.Int(idx)})
  if be is not None:obj['nbt']=be
  tagblocks.append(obj)
 template=n.File({'DataVersion':n.Int(3465),'size':n.List[n.Int]([49,24,49]),'palette':n.List[n.Compound](palette),'blocks':n.List[n.Compound](tagblocks),'entities':n.List[n.Compound](entities)})
 target=R/'structures/villages'/f'{culture}.nbt';target.parent.mkdir(parents=True,exist_ok=True);template.save(target,gzipped=True)
 manifest.append({'culture':culture,'size':[49,24,49],'beds':len(beds),'residents':len(entities),'sha256':hashlib.sha256(target.read_bytes()).hexdigest()})
 jsonfile(R/'worldgen/template_pool/villages'/f'{culture}.json',{'name':f'tribesofmca:villages/{culture}','fallback':'minecraft:empty','elements':[{'weight':1,'element':{'element_type':'minecraft:single_pool_element','location':f'tribesofmca:villages/{culture}','processors':'minecraft:empty','projection':'rigid'}}]})
 jsonfile(R/'worldgen/structure'/f'{culture}_village.json',{'type':'tribesofmca:cultural_village','culture':f'tribesofmca:{culture}','start_pool':f'tribesofmca:villages/{culture}','biomes':'#tribesofmca:has_cultural_village','step':'surface_structures','spawn_overrides':{},'terrain_adaptation':'beard_thin'})
jsonfile(R/'tags/worldgen/biome/has_cultural_village.json',{'replace':False,'values':['#minecraft:is_overworld']})
jsonfile(R/'worldgen/structure_set/cultural_villages.json',{'structures':[{'structure':f'tribesofmca:{c}_village','weight':1} for c in CULTURES],'placement':{'type':'minecraft:random_spread','salt':670031,'spacing':32,'separation':12,'exclusion_zone':{'other_set':'minecraft:villages','chunk_count':6}}})
# Additive vanilla village tag: other mods can recognize the settlement category.
jsonfile(R.parent/'minecraft/tags/worldgen/structure/village.json',{'replace':False,'values':[f'tribesofmca:{c}_village' for c in CULTURES]})
jsonfile(Path(__file__).resolve().parents[1]/'docs/villages-600.json',{'historical_reconstruction':False,'templates':manifest})
print('Generated six original villages:',sum(v['residents'] for v in manifest),'MCA residents,',sum(v['beds'] for v in manifest),'beds')
