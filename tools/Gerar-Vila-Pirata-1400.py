"""Create an original pirate harbor from independent vanilla modules."""
from importlib.util import module_from_spec,spec_from_file_location
from pathlib import Path
import json
spec=spec_from_file_location('villages',Path(__file__).with_name('Gerar-Vilas-700.py'))
base=module_from_spec(spec)
spec.loader.exec_module(base)
n=base.n
CULTURE='pirates'
PREFIX='tribesofmca:modular/pirates'
SLAB={'type':'bottom','waterlogged':'false'}
SLOTS=((9,0,'north_up','harbor_house_large'),(28,0,'north_up','captains_tavern'),
       (37,9,'east_up','drydock_ship'),(37,28,'east_up','signal_tower'),
       (28,37,'south_up','harbor_house_medium'),(9,37,'south_up','sailmakers_loft'),
       (0,28,'west_up','cargo_warehouse'),(0,9,'west_up','harbor_house_small'))
ROLES={'harbor_house_small':('fisherman',),'harbor_house_medium':('shepherd','shepherd'),
       'harbor_house_large':('butcher','butcher','fisherman','fisherman')}

def ground(p,x,z,x1,z1):
    p.box(x,0,z,x1,1,z1,'cobblestone')
    p.box(x,2,z,x1,2,z1,'spruce_planks')
    p.box(x,3,z,x1,5,z1,'air')

def flag(p,x,y,z,face='north'):
    p.block(x,y,z,'black_wall_banner',{'facing':face},n.Compound({
        'id':n.String('minecraft:banner'),'Patterns':n.List[n.Compound]([
            n.Compound({'Pattern':n.String('mc'),'Color':n.Int(0)}),
            n.Compound({'Pattern':n.String('bs'),'Color':n.Int(0)})])}))

def lot(name):
    p=base.Piece(CULTURE,name,19,29)
    ground(p,0,0,18,28)
    p.connector(9,3,0,'north_up')
    for x in range(19):
        p.block(x,3,28,'spruce_fence')
    if name in {row[3] for row in SLOTS[::2]}:
        p.connector(18,3,28,'east_up',PREFIX+'/quay_corner_lot',final='minecraft:spruce_fence')
    return p

def roof(p,x0,z0,x1,z1,y,wood='dark_oak'):
    mid=(x0+x1)//2
    for x in range(x0,x1+1):
        lift=min(x-x0,x1-x)//2
        for z in range(z0,z1+1):
            p.block(x,y+lift,z,wood+'_planks')
        for z in (z0+1,z1-1):
            if lift:p.box(x,y,z,x,y+lift-1,z,'oak_planks')
    p.box(mid,y+(mid-x0)//2+1,z0,mid,y+(mid-x0)//2+1,z1,'spruce_log',{'axis':'z'})

def room(p,x0,z0,x1,z1,y=3,top=7):
    p.box(x0,y-1,z0,x1,y-1,z1,'oak_planks')
    p.box(x0,y,z0,x1,top,z1,'oak_planks')
    p.box(x0+1,y,z0+1,x1-1,top-1,z1-1,'air')
    p.box(x0,top,z0,x1,top,z1,'spruce_planks')
    for x in (x0,x1):
        for z in (*range(z0,z1,4),z1):base.column(p,x,z,top,'spruce_log',y=y)
    center=(x0+x1)//2
    base.door(p,center,z0,'spruce',y)
    for x in (x0+1,x1-1):
        p.block(x,y+1,z0,'glass_pane',{'north':'false','south':'false','east':'true','west':'true','waterlogged':'false'})
    roof(p,x0-1,z0-1,x1+1,z1+1,top+1)

def chest(p,x,y,z):
    p.block(x,y,z,'chest',{'type':'single','facing':'north','waterlogged':'false'},
            n.Compound({'id':n.String('minecraft:chest')}))

def home(size):
    p=lot('harbor_house_'+size)
    width,back={'small':(9,17),'medium':(11,21),'large':(15,25)}[size]
    left,right=9-width//2,9+width//2
    room(p,left,6,right,back)
    positions={'small':[(7,11)],'medium':[(6,12),(12,12)],
               'large':[(4,11),(14,11),(4,18),(14,18)]}[size]
    for i,((x,z),job) in enumerate(zip(positions,ROLES[p.name],strict=True)):
        p.bed_and_resident(x,z,i,initial_job='minecraft:'+job)
    for x in (left,right):base.lamp(p,x,5,5)
    p.block(9,7,5,'spruce_log',{'axis':'x'})
    flag(p,9,7,4)
    if size=='large':
        # A raised quarterdeck behind the sleeping bays.
        p.box(3,8,21,15,8,24,'spruce_planks')
        p.box(3,9,24,15,9,24,'spruce_fence')
        for y in range(3,9):
            p.block(15,y,22,'ladder',{'facing':'west','waterlogged':'false'})
            p.block(16,y,22,'spruce_log',{'axis':'y'})
        p.block(15,8,22,'air')
    p.save()

def tavern():
    p=lot('captains_tavern')
    room(p,2,7,16,24,top=8)
    p.box(8,3,7,10,5,7,'air')
    for x in (4,14):
        p.box(x,3,10,x,3,20,'dark_oak_slab',SLAB)
    for z in (12,18):
        p.box(7,3,z,11,3,z,'dark_oak_planks')
        p.block(9,4,z,'flower_pot')
    for z in (21,23):
        p.fixture(4,3,z,'smoker',{'facing':'east','lit':'false'})
    p.box(10,3,22,14,3,22,'dark_oak_planks')
    chest(p,14,3,23)
    for x in (3,15):
        base.column(p,x,4,7,'spruce_log')
        base.lamp(p,x,6,5,True)
    p.box(3,7,4,15,7,5,'spruce_planks')
    flag(p,9,7,6)
    p.save()

def warehouse():
    p=lot('cargo_warehouse')
    room(p,3,6,15,25,top=9)
    p.box(8,3,6,10,6,6,'air')
    for z in (10,14,18):
        p.fixture(5,3,z,'barrel',{'facing':'east','open':'false'})
        chest(p,13,3,z)
    for z in (21,23):
        p.block(5,3,z,'hay_block',{'axis':'y'})
        p.block(5,4,z,'hay_block',{'axis':'y'})
    p.box(4,3,24,14,3,24,'spruce_planks')
    base.lamp(p,9,8,13,True)
    p.save()

def sailmaker():
    p=lot('sailmakers_loft')
    room(p,3,9,15,24,top=8)
    p.box(8,3,9,10,5,9,'air')
    for x in (5,7):
        p.block(x,3,17,'loom',{'facing':'east'})
    p.block(13,3,18,'crafting_table')
    for x in range(5,14):
        p.block(x,3,22,'spruce_planks')
        p.block(x,4,22,'white_wool' if x%2 else 'black_wool')
    for x in (3,15):
        base.column(p,x,4,6,'spruce_log')
    p.box(3,7,4,15,7,8,'white_wool')
    p.box(8,7,4,10,7,8,'black_wool')
    for y in range(4,8):
        p.block(13,y,6,'chain',{'axis':'y','waterlogged':'false'})
    base.lamp(p,9,7,12,True)
    p.save()

def tower():
    p=lot('signal_tower')
    for x in (5,13):
        for z in (10,23):base.column(p,x,z,15,'spruce_log')
    p.box(5,6,10,13,6,23,'spruce_planks')
    p.box(4,13,9,14,13,24,'spruce_planks')
    for x in (4,14):p.box(x,14,9,x,14,24,'spruce_fence')
    for z in (9,24):p.box(4,14,z,14,14,z,'spruce_fence')
    p.box(8,14,9,10,14,9,'air')
    for y in range(3,14):
        p.block(9,y,9,'ladder',{'facing':'north','waterlogged':'false'})
        p.block(9,y,10,'spruce_log',{'axis':'y'})
    roof(p,3,8,15,25,16,'spruce')
    p.box(9,19,17,9,23,17,'spruce_log',{'axis':'y'})
    flag(p,9,22,16)
    for x in (5,13):base.lamp(p,x,12,12,True)
    p.save()

def shipyard():
    p=lot('drydock_ship')
    # A contained basin supports the static hull on any generated terrain.
    p.box(3,1,4,15,1,25,'stone_bricks')
    p.box(4,2,5,14,2,24,'water',{'level':'0'})
    for z in range(7,24):
        half=2 if z in (7,23) else 3 if z in (8,22) else 4
        p.box(9-half,2,z,9+half,3,z,'dark_oak_planks')
        p.box(9-half+1,4,z,9+half-1,4,z,'spruce_planks')
        for x in (9-half,9+half):p.block(x,4,z,'dark_oak_fence')
    p.box(7,5,19,11,7,22,'dark_oak_planks')
    p.box(8,5,19,10,6,21,'air')
    base.door(p,9,19,'spruce',5)
    p.box(9,5,15,9,19,15,'spruce_log',{'axis':'y'})
    p.box(4,16,15,14,16,15,'spruce_log',{'axis':'x'})
    for x in range(5,14):
        for y in range(9,16):
            if x==9:continue
            p.block(x,y,15,'white_wool')
    flag(p,9,19,14)
    # Gangway leading from the public quay onto the deck.
    for i in range(3):
        p.box(8,2,3+i,10,2+i,3+i,'spruce_planks')
        for x in range(8,11):
            base.stair(p,x,3+i,3+i,'spruce','south')
            p.box(x,4+i,3+i,x,5+i,3+i,'air')
    p.box(8,4,6,10,4,7,'spruce_planks')
    p.save()

def corner():
    p=base.Piece(CULTURE,'quay_corner',29,29)
    ground(p,26,0,28,28)
    ground(p,0,26,25,28)
    for i in range(29):
        p.block(i,3,28,'spruce_fence')
        p.block(28,3,i,'spruce_fence')
    p.connector(0,3,28,'west_up',final='minecraft:spruce_fence')
    for x,z in ((25,3),(3,25),(25,25)):
        base.column(p,x,z,5,'spruce_log')
        base.lamp(p,x,6,z)
    p.save()

def plaza():
    p=base.Piece(CULTURE,'harbor_square',38,38)
    ground(p,0,0,37,37)
    p.box(15,2,15,22,2,22,'dark_oak_planks')
    p.box(18,3,18,19,8,19,'spruce_log',{'axis':'y'})
    p.box(15,7,18,22,7,18,'spruce_log',{'axis':'x'})
    flag(p,18,7,17)
    flag(p,19,7,17)
    for x in (14,23):p.box(x,3,16,x,3,21,'dark_oak_slab',SLAB)
    for x,z in ((6,6),(31,6),(6,31),(31,31)):
        base.column(p,x,z,5,'spruce_log')
        base.lamp(p,x,6,z)
    for x,z,face,name in SLOTS:
        base.pool(CULTURE,name+'_lot',[name])
        p.connector(x,3,z,face,PREFIX+'/'+name+'_lot')
    p.connector(19,3,19,'up_north',name='village_origin')
    p.save()

if __name__=='__main__':
    for size in ('small','medium','large'):home(size)
    tavern()
    warehouse()
    sailmaker()
    tower()
    shipyard()
    corner()
    base.pool(CULTURE,'quay_corner_lot',['quay_corner'])
    plaza()
    start=base.pool(CULTURE,'harbor_start',['harbor_square'])
    path=base.DATA/'worldgen/structure/pirates_village.json'
    config=json.loads(path.read_text())
    config.update(start_pool=start,depth=2)
    base.write_json(path,config)
    base.write_json(base.ROOT/'docs/villages-1400.json',{'templates':base.MANIFEST,'roles':ROLES})
    print('Pirates: 10 templates, 13 pieces, 7 assigned residents.')
