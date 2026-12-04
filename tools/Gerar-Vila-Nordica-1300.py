"""Build a fortified Nordic settlement with independent vanilla templates."""
from importlib.util import module_from_spec,spec_from_file_location
from pathlib import Path
import json
spec=spec_from_file_location('villages',Path(__file__).with_name('Gerar-Vilas-700.py'))
base=module_from_spec(spec)
spec.loader.exec_module(base)
n=base.n
CULTURE='nordic'
PREFIX='tribesofmca:modular/nordic'
LOG='spruce_log'
BEAM='stripped_spruce_log'
WOOD='dark_oak_planks'
SLAB={'type':'bottom','waterlogged':'false'}
SLOTS=((9,0,'north_up','timber_longhouse_large'),(28,0,'north_up','chieftain_hall'),
       (37,9,'east_up','timber_gate'),(37,28,'east_up','watchtower'),
       (28,37,'south_up','timber_longhouse_medium'),(9,37,'south_up','smithy'),
       (0,28,'west_up','barn_stable'),(0,9,'west_up','timber_longhouse_small'))
OWNERS={row[3] for row in SLOTS[::2]}
ROLES={'timber_longhouse_small':('farmer',),
       'timber_longhouse_medium':('armorer','armorer'),
       'timber_longhouse_large':('armorer','farmer','farmer','farmer')}

def ground(p,x0,z0,x1,z1,material='coarse_dirt'):
    base.ground(p,x0,z0,x1,z1,material)
    p.box(x0,3,z0,x1,5,z1,'air')

def wall_post(p,x,z):
    base.column(p,x,z,6+(x%3==0),LOG)
    p.block(x,7+(x%3==0),z,'spruce_fence')

def banner(p,x,y,z,face='north'):
    p.block(x,y,z,'blue_wall_banner',{'facing':face},n.Compound({
        'id':n.String('minecraft:banner'),'Patterns':n.List[n.Compound]([
            n.Compound({'Pattern':n.String(pattern),'Color':n.Int(0)})
            for pattern in ('bo','cr','cs')])}))

def lot(name):
    p=base.Piece(CULTURE,name,19,29)
    ground(p,0,0,18,27)
    p.box(7,2,0,11,2,6,'gravel')
    p.connector(9,3,0,'north_up')
    base.ground(p,0,28,18,28,'coarse_dirt')
    for x in range(19):wall_post(p,x,28)
    if name in OWNERS:
        p.connector(18,3,28,'east_up',PREFIX+'/timber_corner_lot',
                    final='minecraft:spruce_log[axis=y]')
    return p

def gable(p,x0,z0,x1,z1,y,material='spruce_planks'):
    # Closed, pitched shell with projecting ridge and end rafters.
    middle=(x0+x1)//2
    for x in range(x0,x1+1):
        lift=min(x-x0,x1-x)
        for z in range(z0,z1+1):
            rib=z in (z0,z1) or (z-z0)%5==0
            p.block(x,y+lift,z,BEAM if rib else material,
                    {'axis':'z'} if rib else None)
        for z in (z0+1,z1-1):
            if lift:p.box(x,y,z,x,y+lift-1,z,WOOD)
    peak=y+middle-x0
    p.box(middle,peak+1,z0,middle,peak+1,z1,BEAM,{'axis':'z'})
    for z in (z0,z1):
        for x in (middle-1,middle+1):
            p.block(x,peak+2,z,LOG,{'axis':'x'})
        p.block(middle,peak+1,z,'chiseled_stone_bricks')

def timber_room(p,x0,z0,x1,z1,top=7):
    p.box(x0,2,z0,x1,2,z1,'mossy_cobblestone')
    p.box(x0,3,z0,x1,top,z1,WOOD)
    p.box(x0+1,3,z0+1,x1-1,top-1,z1-1,'air')
    p.box(x0,top,z0,x1,top,z1,'spruce_planks')
    for x in (x0,x1):
        for z in (*range(z0,z1,4),z1):base.column(p,x,z,top,LOG)
    p.box(x0,top,z0,x1,top,z0,BEAM,{'axis':'x'})
    base.door(p,(x0+x1)//2,z0,'spruce')
    for x in (x0+1,x1-1):
        p.block(x,4,z0,'glass_pane',{'east':'true','west':'true','north':'false','south':'false','waterlogged':'false'})

def hearth(p,x,z):
    p.box(x-1,2,z-1,x+1,2,z+1,'cobblestone')
    p.block(x,3,z,'campfire',{'facing':'north','lit':'true','signal_fire':'false','waterlogged':'false'})
    for dx,dz in ((-1,0),(1,0),(0,-1),(0,1)):
        p.block(x+dx,3,z+dz,'cobblestone_wall')

def home(size):
    p=lot('timber_longhouse_'+size)
    width,front,back={'small':(9,7,18),'medium':(11,6,22),'large':(13,4,25)}[size]
    lo,hi=9-width//2,9+width//2
    timber_room(p,lo,front,hi,back)
    gable(p,lo-1,front-1,hi+1,back+1,8)
    positions={'small':[(7,12)],'medium':[(6,12),(12,12)],
               'large':[(5,10),(13,10),(5,18),(13,18)]}[size]
    for index,((x,z),job) in enumerate(zip(positions,ROLES[p.name],strict=True)):
        p.bed_and_resident(x,z,index,initial_job='minecraft:'+job)
    for z in range(front+3,back,5):base.lamp(p,9,6,z,True)
    banner(p,9,7,front-1)
    p.box(8,2,front-2,10,2,front-1,'mossy_cobblestone')
    p.save()

def hall():
    p=lot('chieftain_hall')
    timber_room(p,2,6,16,24,8)
    p.box(8,3,6,10,5,6,'air')
    for x in (2,16):
        base.column(p,x,4,8,LOG)
        p.box(x,8,4,x,8,24,BEAM,{'axis':'z'})
    p.box(2,8,4,16,8,4,BEAM,{'axis':'x'})
    gable(p,1,3,17,25,9)
    for x in (4,14):p.box(x,3,10,x,3,21,'spruce_slab',SLAB)
    hearth(p,9,14)
    p.box(7,3,22,11,3,23,'spruce_planks')
    p.block(9,4,23,'blue_wool')
    for x in (5,13):base.lamp(p,x,7,8,True)
    banner(p,9,8,3)
    p.save()

def smithy():
    p=lot('smithy')
    timber_room(p,3,10,15,24,7)
    p.box(8,3,10,10,5,10,'air')
    for x in (3,15):
        base.column(p,x,5,6,LOG)
        p.box(x,6,5,x,6,10,BEAM,{'axis':'z'})
    p.box(2,7,4,16,7,10,'spruce_planks')
    gable(p,2,9,16,25,8)
    for z in (13,15,17):
        p.fixture(5,3,z,'blast_furnace',{'facing':'east','lit':'false'})
    p.block(13,3,15,'smithing_table')
    p.block(13,3,18,'grindstone',{'face':'floor','facing':'north'})
    p.block(6,3,7,'anvil',{'facing':'north'})
    p.box(12,2,6,14,2,8,'stone_bricks')
    p.block(13,2,7,'water',{'level':'0'})
    # Stone chimney with an open flue above the protected forge fire.
    p.box(4,3,20,8,15,24,'stone_bricks')
    p.box(5,4,21,7,15,23,'air')
    p.box(5,3,20,7,5,20,'air')
    p.block(6,3,22,'campfire',{'facing':'north','lit':'true','signal_fire':'false','waterlogged':'false'})
    p.box(4,16,20,8,16,24,'stone_brick_slab',SLAB)
    p.box(5,16,21,7,16,23,'air')
    p.box(3,6,5,15,6,5,BEAM,{'axis':'x'})
    banner(p,9,6,4)
    base.lamp(p,9,6,8,True)
    p.save()

def barn():
    p=lot('barn_stable')
    timber_room(p,4,12,14,24,7)
    gable(p,3,11,15,25,8,'hay_block')
    p.box(8,3,12,10,5,12,'air')
    for x in (4,10):
        base.column(p,x,5,6,LOG)
        p.box(x,3,5,x,3,10,'spruce_fence')
    p.box(4,3,5,10,3,5,'spruce_fence')
    p.block(7,3,5,'spruce_fence_gate',{'facing':'north','open':'false','powered':'false','in_wall':'false'})
    p.box(4,7,4,10,7,11,'hay_block',{'axis':'z'})
    for x in (6,12):p.block(x,3,22,'hay_block',{'axis':'y'})
    for x,z in ((2,7),(16,7),(2,9),(16,9)):
        p.block(x,3,z,'composter',{'level':'2'})
    for x in (1,2,16,17):
        for z in range(14,25):
            p.block(x,2,z,'farmland',{'moisture':'7'})
            p.block(x,3,z,'wheat',{'age':'7'})
    for x in (3,15):p.box(x,2,14,x,2,24,'water',{'level':'0'})
    base.lamp(p,9,6,16,True)
    p.save()

def tower():
    p=lot('watchtower')
    p.box(5,3,11,13,5,23,'mossy_cobblestone')
    for x in range(8,11):
        for i in range(3):
            p.box(x,2,8+i,x,2+i,8+i,'cobblestone')
            base.stair(p,x,3+i,8+i,'cobblestone','south')
            p.box(x,4+i,8+i,x,5+i,8+i,'air')
    for x in (5,13):
        for z in (12,22):base.column(p,x,z,16,LOG)
    p.box(5,6,12,13,6,22,'spruce_planks')
    p.box(4,13,11,14,13,23,'spruce_planks')
    for x in (4,14):p.box(x,14,11,x,14,23,'spruce_fence')
    for z in (11,23):p.box(4,14,z,14,14,z,'spruce_fence')
    p.box(8,14,11,10,14,11,'air')
    p.box(9,6,12,9,12,12,LOG,{'axis':'y'})
    for y in range(6,14):
        p.block(9,y,11,'ladder',{'facing':'north','waterlogged':'false'})
    gable(p,3,10,15,24,17)
    base.column(p,7,12,12,LOG,y=7)
    banner(p,7,11,11)
    base.lamp(p,11,12,12,True)
    p.save()

def gate():
    p=lot('timber_gate')
    for x in (5,13):
        for z in (23,27):base.column(p,x,z,10,LOG)
    p.box(5,9,23,13,9,27,'spruce_planks')
    p.box(5,10,23,13,10,23,'spruce_fence')
    gable(p,4,22,14,28,11)
    for x in range(7,12):
        p.box(x,3,28,x,7,28,'air')
        p.block(x,8,28,BEAM,{'axis':'x'})
        p.block(x,2,28,'gravel')
    for x in (5,13):
        p.block(x,7,28,LOG,{'axis':'y'})
        banner(p,x,7,28,'south')
        base.lamp(p,x,5,26,True)
    p.save()

def corner():
    p=base.Piece(CULTURE,'timber_corner',29,29)
    for x,z in [(i,28) for i in range(29)]+[(28,i) for i in range(28)]:
        base.ground(p,x,z,x,z,'coarse_dirt')
        wall_post(p,x,z)
    p.connector(0,3,28,'west_up',final='minecraft:spruce_log[axis=y]')
    p.save()

def plaza():
    p=base.Piece(CULTURE,'moot_square',38,38)
    ground(p,0,0,37,37,'gravel')
    p.box(14,2,14,23,2,23,'mossy_cobblestone')
    hearth(p,18,18)
    for x in (13,24):p.box(x,3,15,x,3,22,'spruce_slab',SLAB)
    for x,z in ((6,6),(31,6),(6,31),(31,31)):
        base.column(p,x,z,6,LOG)
        base.lamp(p,x,7,z)
        banner(p,x,5,z-1)
    for x,z,face,name in SLOTS:
        base.pool(CULTURE,name+'_lot',[name])
        p.connector(x,3,z,face,PREFIX+'/'+name+'_lot')
    p.connector(19,3,19,'up_north',name='village_origin')
    p.save()

if __name__=='__main__':
    for size in ('small','medium','large'):home(size)
    hall()
    smithy()
    barn()
    tower()
    gate()
    corner()
    base.pool(CULTURE,'timber_corner_lot',['timber_corner'])
    plaza()
    start=base.pool(CULTURE,'timber_start',['moot_square'])
    path=base.DATA/'worldgen/structure/nordic_village.json'
    cfg=json.loads(path.read_text())
    cfg.update(start_pool=start,depth=2)
    base.write_json(path,cfg)
    base.write_json(base.ROOT/'docs/villages-1300.json',{'templates':base.MANIFEST,'roles':ROLES})
    print('Nordic: 10 templates, 13 placed pieces, 7 assigned residents.')
