"""Architectural prototypes, separate IDs; never replaces the active pools."""
from pathlib import Path
from importlib.util import spec_from_file_location,module_from_spec
import gzip,io,hashlib
spec=spec_from_file_location('guarani900',Path(__file__).with_name('Gerar-Vila-Guarani-900.py'))
old=module_from_spec(spec);spec.loader.exec_module(old)
b=old.base;n=b.n
Original=b.Piece
class Piece(Original):
 def __init__(self,culture,name,w,d):super().__init__(culture,'rev16_'+name,w,d)
 def save(self):
  # Finish structural joints and useful furnishings before serializing.
  for (x,y,z),(name,props,tag) in list(self.blocks.items()):
   if name in ('jungle_log','stripped_jungle_log'):
    axis=dict(props).get('axis','y');delta={'x':(1,0,0),'y':(0,1,0),'z':(0,0,1)}[axis]
    adjacent=[self.blocks.get((x+sign*delta[0],y+sign*delta[1],z+sign*delta[2]),('air',(),None))[0] for sign in (-1,1)]
    bound=any(n not in ('jungle_log','stripped_jungle_log','tribesofmca:round_log','tribesofmca:bound_log') for n in adjacent)
    self.block(x,y,z,'tribesofmca:bound_log' if bound else 'tribesofmca:round_log',{'axis':axis})
   if self.name.endswith('raised_granary') and name=='bamboo_mosaic':self.block(x,y,z,'tribesofmca:woven_panel')
  if 'oga_' in self.name:
   self.block(self.w//2,3,3,'brown_carpet')
   self.block(self.w-3,3,3,'tribesofmca:woven_basket')
   self.block(2,3,self.d-4,'decorated_pot')
   self.block(self.w-3,3,self.d-3,'decorated_pot')
   self.block(self.w//2,6,self.d//2,'lantern',{'hanging':'true','waterlogged':'false'})
   self.block(self.w-4,3,self.d-4,'chest',{'facing':'north','type':'single','waterlogged':'false'},n.Compound({'id':n.String('minecraft:chest')}))
   if self.name.endswith('oga_small'):
    self.block(3,3,self.d-3,'tribesofmca:woven_basket')
    self.block(self.w//2,6,4,'tribesofmca:hanging_maize')
   for entity in self.entities:entity['nbt']['ForgeData']['tribes_initial_building']=n.String('big_house' if len(self.entities)>=4 else 'house')
   if self.name.endswith('oga_medium'):
    self.block(5,3,6,'brown_terracotta');self.block(5,4,6,'red_terracotta')
    self.block(self.w//2,3,self.d//2,'campfire',{'facing':'north','lit':'true','signal_fire':'false','waterlogged':'false'})
    b.door(self,3,6,'bamboo')
    self.box(3,2,3,4,2,5,'dirt_path')
  if self.name.endswith('opy_prayer_house'):
   self.box(2,8,5,10,8,5,'terracotta');self.box(2,8,13,10,8,13,'terracotta')
   for x,y in ((3,4),(3,6),(9,4),(9,6),(6,9)):self.block(x,y,5,'tribesofmca:painted_clay')
   for x in (3,9):self.box(x,3,8,x,3,12,'jungle_slab',old.SLAB)
   self.block(4,3,9,'brown_carpet');self.block(8,3,9,'brown_carpet')
   self.block(4,3,9,'brown_carpet');self.block(8,3,9,'brown_carpet')
   self.block(6,3,10,'campfire',{'facing':'north','lit':'true','signal_fire':'false','waterlogged':'false'})
   for x,z in ((5,10),(7,10),(6,9),(6,11)):self.block(x,3,z,'cobblestone_slab',old.SLAB)
  if self.name.endswith('kitchen_work_shelter'):
   self.block(5,5,8,'cauldron')
   self.box(5,6,8,5,10,8,'chain',{'axis':'y','waterlogged':'false'})
   for x in (3,7):self.block(x,3,10,'tribesofmca:woven_basket')
  if self.name.endswith('farm_shelter'):
   for x in (3,5,7,9):self.block(x,5,13,'tribesofmca:hanging_maize')
   self.block(4,4,15,'tribesofmca:woven_basket')
  if self.name.endswith('tatyi_communal_house'):
   for x in (4,18):self.block(x,3,5,'tribesofmca:woven_basket')
   for x in (5,17):self.block(x,3,11,'decorated_pot')
   for x in (6,16):self.block(x,6,9,'lantern',{'hanging':'true','waterlogged':'false'})
   self.block(11,3,10,'campfire',{'facing':'north','lit':'true','signal_fire':'false','waterlogged':'false'})
  super().save()
  path=b.DATA/'structures'/(self.id.split(':')[1]+'.nbt')
  data=n.load(path)
  for state in data['palette']:
   state['Name']=n.String(str(state['Name']).replace('minecraft:tribesofmca:','tribesofmca:'))
  stream=io.BytesIO();data.write(stream);path.write_bytes(gzip.compress(stream.getvalue(),mtime=0))
  b.MANIFEST[-1]['sha256']=hashlib.sha256(path.read_bytes()).hexdigest()
old.Piece=Piece
old.RED='red_terracotta';old.CLAY='brown_terracotta'
def floor(p,material='packed_mud'):
 # Only the occupied footprint has a thin floor; adaptive supports come later.
 p.box(1,2,3,p.w-2,2,p.d-2,material)
 p.box(1,3,3,p.w-2,7,p.d-2,'air')
 p.box(p.w//2-1,2,0,p.w//2+1,2,3,'dirt_path')
 p.connector(p.w//2,3,0,'north_up')
def roof(p,x0,z0,x1,z1,y,*,gables=False,steep=False,across=False):
 if p.name.endswith('opy_prayer_house'):gables=True;y+=1
 lo,hi=(z0,z1) if across else (x0,x1)
 mid=(lo+hi)//2
 slope=1.2 if steep else 1.0
 for a in range(lo,hi+1):
  depth=min(a-lo,hi-a);rise=int(depth*slope)
  for run in range(x0,x1+1) if across else range(z0,z1+1):
   x,z=(run,a) if across else (a,run)
   face=('south' if a<mid else 'north') if across else ('east' if a<mid else 'west')
   b.stair(p,x,y+rise,z,'tribesofmca:thatch',face)
   if depth>0 and rise-int((depth-1)*slope)>1:p.block(x,y+rise-1,z,'tribesofmca:thatch_block')
   if run%4==0 and rise:p.block(x,y+rise-1,z,'stripped_jungle_log',{'axis':'x' if across else 'z'})
   if a in (lo,hi) or run in ((x0,x1) if across else (z0,z1)):
    p.block(x,y+rise-1,z,'tribesofmca:thatch_eave',{'type':'top','waterlogged':'false'})
   if gables and run in ((x0+1,x1-1) if across else (z0+1,z1-1)):
    for yy in range(y,y+rise):p.block(x,yy,z,'red_terracotta' if p.name.endswith('opy_prayer_house') else 'terracotta' if p.name.endswith('tatyi_communal_house') else 'tribesofmca:woven_panel')
 for run in range(x0,x1+1) if across else range(z0,z1+1):
  x,z=(run,mid) if across else (mid,run)
  p.block(x,y+int((mid-lo)*slope)+1,z,'jungle_log',{'axis':'x' if across else 'z'})
 for run in ((x0,x1) if across else (z0,z1)):
  x,z=(run,mid) if across else (mid,run)
  p.block(x,y+int((mid-lo)*slope)+2,z,'tribesofmca:crossed_rafters',{'axis':'x' if across else 'z'})
old.floor=floor;old.thatch=roof
def communal():
 p=Piece('guarani','tatyi_communal_house',23,15);floor(p)
 old.earthen_room(p,2,7,20,12,6)
 p.box(4,3,7,18,5,7,'air')
 for x in (2,6,11,16,20):b.column(p,x,4,6,'jungle_log')
 p.box(2,6,4,20,6,4,'jungle_log',{'axis':'x'})
 for z in (8,11):
  p.box(4,3,z,18,3,z,'jungle_slab',old.SLAB)
 p.box(9,3,9,13,3,9,'bamboo_mosaic')
 roof(p,1,3,21,13,7,across=True,gables=True)
 p.save()
def granary():
 p=Piece('guarani','raised_granary',9,13)
 p.connector(4,3,0,'north_up')
 p.box(3,2,0,5,2,2,'dirt_path')
 p.box(1,3,4,7,5,11,'air')
 for x in (2,6):
  for z in (6,10):b.column(p,x,z,9,'jungle_log',y=3)
 p.box(2,6,6,6,6,10,'jungle_planks')
 for x in (2,6):p.box(x,7,6,x,9,10,'bamboo_mosaic')
 for z in (6,10):p.box(2,7,z,6,9,z,'bamboo_mosaic')
 p.box(3,7,7,5,9,9,'air');b.door(p,4,6,'bamboo',7)
 for i in range(4):
  for x in (3,4,5):
   if x!=4 and i:p.box(x,3,2+i,x,2+i,2+i,'jungle_planks')
   b.stair(p,x,3+i,2+i,'jungle','south')
 for x in (2,6):
  for z in (6,10):b.column(p,x,z,9,'jungle_log',y=3)
 for x in (3,5):p.fixture(x,7,9,'barrel',{'facing':'up','open':'false'})
 roof(p,1,5,7,11,10,gables=True);p.save()
def farm():
 p=Piece('guarani','farm_shelter',13,19)
 p.connector(6,3,0,'north_up');p.box(5,2,0,7,2,3,'dirt_path')
 # Four small crop groups around a narrow cross-path and covered irrigation.
 for start_x,start_z in ((2,5),(8,5),(2,10),(8,10)):
  for x in range(start_x,start_x+3):
   for z in range(start_z,start_z+3):
    p.block(x,2,z,'farmland',{'moisture':'7'})
    p.block(x,3,z,'wheat' if start_x==2 else 'carrots',{'age':'7'})
 p.box(6,2,3,6,2,12,'dirt_path');p.box(2,2,8,10,2,8,'dirt_path')
 p.block(6,2,8,'jungle_slab',{'type':'bottom','waterlogged':'true'})
 p.box(2,2,13,10,2,17,'packed_mud')
 for x in (2,10):
  for z in (13,16):b.column(p,x,z,6,'jungle_log')
 p.box(2,6,13,10,6,13,'jungle_log',{'axis':'x'})
 p.box(2,3,15,4,3,15,'bamboo_mosaic')
 for z in (13,14,15):p.fixture(9,3,z,'composter',{'level':'2'})
 p.fixture(7,3,16,'barrel',{'facing':'up','open':'false'})
 for x in (1,11):
  for z in range(5,18):p.block(x,3,z,'bamboo_fence',{'north':str(z>5).lower(),'south':str(z<17).lower(),'east':'false','west':'false','waterlogged':'false'})
 roof(p,1,12,11,17,7);p.save()
old.oga('small',9,13,[(3,8)])
old.oga('medium',11,16,[(3,10),(7,10)])
old.oga('large',15,21,[(3,9),(11,9),(3,15),(11,15)])
communal();old.opy();old.kitchen();granary();farm()
b.write_json(b.ROOT/'docs/villages-1600-prototypes.json',{'status':'Active via GuaraniSettlement local-height structure pieces; historical pools preserved','templates':b.MANIFEST})
print('Eight rev16_ architecture modules written. GuaraniSettlement places these at local terrain heights; historical pools preserved.')
