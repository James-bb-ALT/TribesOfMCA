"""Generate Caribbean port modules and three crewed ocean vessels."""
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
SLOTS=((13,0,'north_up','captains_residence'),(40,0,'north_up','caribbean_tavern'),
       (53,13,'east_up','covered_shipyard'),(53,40,'east_up','coastal_watchtower'),
       (40,53,'south_up','caribbean_house_medium'),(13,53,'south_up','coastal_fort'),
       (0,40,'west_up','crane_warehouse'),(0,13,'west_up','caribbean_house_small'))
ROLES={'caribbean_house_small':('fisherman',),'caribbean_house_medium':('shepherd','shepherd'),
       'captains_residence':('butcher','butcher','fisherman','fisherman')}
SHIPS={'sloop':(11,25,3,20),'brigantine':(15,39,5,28),'galleon':(19,51,7,36)}

def save(p):
    """NBT placement needs explicit side states for continuous guardrails."""
    directions={'north':(0,-1),'south':(0,1),'east':(1,0),'west':(-1,0)}
    def material(pos):
        name,props,tag=p.blocks.get(pos,('air',(),None))
        return str(tag['final_state']).split('[')[0].removeprefix('minecraft:') if name=='jigsaw' else name
    def solid(name):
        return name in {'calcite','stone','smooth_sandstone','polished_blackstone'} or name.endswith(('_planks','_log','bricks','_concrete'))
    for (x,y,z),(name,props,tag) in list(p.blocks.items()):
        final=name=='jigsaw' and str(tag['final_state'])=='minecraft:dark_oak_fence'
        if not final and not name.endswith(('_fence','_wall')):continue
        wall=name.endswith('_wall')
        states={'waterlogged':'false'}
        if wall:states['up']='true'
        for direction,(dx,dz) in directions.items():
            neighbor=material((x+dx,y,z+dz))
            connects=solid(neighbor) or neighbor.endswith('_wall' if wall else '_fence')
            if final and direction==dict(props)['orientation'].split('_')[0]:connects=True
            states[direction]=('low' if connects else 'none') if wall else str(connects).lower()
        if final:
            tag['final_state']=n.String('minecraft:dark_oak_fence['+','.join(k+'='+v for k,v in sorted(states.items()))+']')
            for link in p.links:
                if link['position']==[x,y,z]:link['final_state']=str(tag['final_state'])
        else:p.block(x,y,z,name,states,tag)
    p.save()

def ground(p,x,z,x1,z1,material='spruce_planks'):
    p.box(x,0,z,x1,1,z1,'stone_bricks')
    p.box(x,2,z,x1,2,z1,material)
    p.box(x,3,z,x1,5,z1,'air')

def flag(p,x,y,z,face='north'):
    p.block(x,y,z,'black_wall_banner',{'facing':face},n.Compound({
        'id':n.String('minecraft:banner'),'Patterns':n.List[n.Compound]([
            n.Compound({'Pattern':n.String('mc'),'Color':n.Int(0)}),
            n.Compound({'Pattern':n.String('bs'),'Color':n.Int(0)})])}))

def lot(name):
    p=base.Piece(CULTURE,name,27,31)
    ground(p,0,0,26,30)
    p.connector(13,3,0,'north_up')
    for x in range(27):p.block(x,3,30,'dark_oak_fence')
    if name in {row[3] for row in SLOTS[::2]}:
        p.connector(26,3,30,'east_up',PREFIX+'/caribbean_corner_lot',final='minecraft:dark_oak_fence')
    return p

def tiled_roof(p,x0,z0,x1,z1,y):
    middle=(x0+x1)//2
    for x in range(x0,x1+1):
        lift=min(x-x0,x1-x)//2
        for z in range(z0,z1+1):
            base.stair(p,x,y+lift,z,'brick','east' if x<middle else 'west')
        for z in (z0+1,z1-1):
            if lift:p.box(x,y,z,x,y+lift-1,z,'calcite')
    p.box(middle,y+(middle-x0)//2+1,z0,middle,y+(middle-x0)//2+1,z1,'brick_slab',SLAB)

def room(p,x0,z0,x1,z1,y=3,top=7,entry=True):
    p.box(x0,y-1,z0,x1,y-1,z1,'dark_oak_planks')
    p.box(x0,y,z0,x1,top,z1,'calcite')
    p.box(x0+1,y,z0+1,x1-1,top-1,z1-1,'air')
    p.box(x0,top,z0,x1,top,z1,'dark_oak_planks')
    for x in (x0,x1):
        for z in (*range(z0,z1,4),z1):base.column(p,x,z,top,'stripped_dark_oak_log',y=y)
    if entry:base.door(p,(x0+x1)//2,z0,'dark_oak',y)
    for x in (x0+2,x1-2):
        p.block(x,y+1,z0,'glass_pane',{'north':'false','south':'false','east':'true','west':'true','waterlogged':'false'})

def chest(p,x,y,z):
    p.block(x,y,z,'chest',{'type':'single','facing':'north','waterlogged':'false'},
            n.Compound({'id':n.String('minecraft:chest')}))

def steps(p,x0,x1,z0,count,y=3):
    for i in range(count):
        for x in range(x0,x1+1):
            p.box(x,2,z0+i,x,y+i-1,z0+i,'stone_bricks')
            base.stair(p,x,y+i,z0+i,'stone_brick','south')
            p.box(x,y+i+1,z0+i,x,y+i+2,z0+i,'air')

def home(size):
    name='captains_residence' if size=='large' else 'caribbean_house_'+size
    p=lot(name)
    width,back={'small':(11,20),'medium':(15,24),'large':(23,27)}[size]
    lo,hi=13-width//2,13+width//2
    room(p,lo,7,hi,back,y=5 if size=="large" else 3,top=9 if size=="large" else 7)
    positions={'small':[(10,13)],'medium':[(8,13),(18,13)],
               'large':[(4,13),(22,13),(4,21),(22,21)]}[size]
    for i,((x,z),job) in enumerate(zip(positions,ROLES[name],strict=True)):
        p.bed_and_resident(x,z,i,y=5 if size=='large' else 3,initial_job='minecraft:'+job)
    if size!="large":tiled_roof(p,lo-1,6,hi+1,back+1,8)
    for x in (lo,hi):base.lamp(p,x,5,6)
    if size=='large':
        tiled_roof(p,lo-1,6,lo+4,back+1,10)
        tiled_roof(p,hi-4,6,hi+1,back+1,10)
        room(p,6,15,20,25,10,13)
        tiled_roof(p,5,14,21,26,14)
        p.box(6,9,4,20,9,14,'smooth_sandstone')
        for x in (6,20):
            p.box(x,10,4,x,10,14,'sandstone_wall')
        p.box(6,10,4,20,10,4,'sandstone_wall')
        for x in (8,18):base.column(p,x,5,8,'smooth_sandstone')
        room(p,18,20,24,26,14,18)
        tiled_roof(p,17,19,25,27,19)
        # Closed rooms and a real entrance let MCA's room scanner register beds.
        for wall_x in (11,15):
            p.box(wall_x,5,8,wall_x,8,26,'dark_oak_planks')
            for z in (11,22):
                for offset,half in enumerate(('lower','upper')):
                    p.block(wall_x,5+offset,z,'dark_oak_door',{'facing':'east','half':half,
                        'hinge':'left','open':'false','powered':'false'})
        p.box(3,5,17,10,8,17,'dark_oak_planks')
        p.box(16,5,17,23,8,17,'dark_oak_planks')
        steps(p,12,14,4,2)
        p.box(12,4,6,14,4,6,'stone_bricks')
        # Reach the balcony along its front edge, clear of the low side eaves.
        for step in range(7):
            for z in (4,5):
                p.box(step,2,z,step,2+step,z,'stone_bricks')
                base.stair(p,step,3+step,z,'stone_brick','east')
                p.box(step,4+step,z,step,5+step,z,'air')
    else:
        p.box(10,7,4,16,7,6,'oak_slab',SLAB)
        for x in (10,16):base.column(p,x,4,6,'spruce_log')
    save(p)

def tavern():
    p=lot('caribbean_tavern')
    room(p,3,8,23,27)
    p.box(12,3,8,14,5,8,'air')
    room(p,5,11,21,26,8,11)
    tiled_roof(p,4,10,22,27,12)
    p.box(3,7,4,23,7,10,'dark_oak_planks')
    for x in (3,23):
        base.column(p,x,4,6,'stripped_dark_oak_log')
        p.box(x,8,4,x,8,10,'dark_oak_fence')
    p.box(3,8,4,23,8,4,'dark_oak_fence')
    p.box(12,9,8,14,9,8,'dark_oak_planks')
    flag(p,13,9,7)
    for z in (12,18):
        p.box(9,3,z,17,3,z,'dark_oak_planks')
        for x in (8,18):p.block(x,3,z,'oak_slab',SLAB)
    for z in (23,25):p.fixture(5,3,z,'smoker',{'facing':'east','lit':'false'})
    chest(p,21,3,25)
    for x in (6,20):base.lamp(p,x,6,10,True)
    steps(p,1,2,4,5)
    p.box(1,7,9,5,7,10,'dark_oak_planks')
    p.box(6,10,21,8,18,23,'bricks')
    p.box(7,11,22,7,18,22,'air')
    save(p)

def warehouse():
    p=lot('crane_warehouse')
    room(p,3,9,23,27,top=9)
    tiled_roof(p,2,8,24,28,10)
    p.box(11,3,9,15,6,9,'air')
    for z in (14,19,24):
        p.fixture(6,3,z,'barrel',{'facing':'east','open':'false'})
        chest(p,20,3,z)
    p.box(5,3,5,5,13,5,'spruce_log',{'axis':'y'})
    p.box(5,13,5,15,13,5,'spruce_log',{'axis':'x'})
    for y in range(9,13):p.block(15,y,5,'chain',{'axis':'y','waterlogged':'false'})
    chest(p,15,8,5)
    for x in (3,23):base.lamp(p,x,6,8)
    save(p)

def shipyard():
    p=lot('covered_shipyard')
    for x in (2,24):
        for z in (6,13,20,27):base.column(p,x,z,9,'stripped_dark_oak_log')
        p.box(x,9,6,x,9,27,'spruce_log',{'axis':'z'})
    tiled_roof(p,1,5,25,28,10)
    for z in range(9,24):
        width=2 if z in (9,23) else 4
        p.box(13-width,3,z,13+width,3,z,'dark_oak_planks')
        for x in (13-width,13+width):p.block(x,4,z,'oak_planks')
    for x in (4,22):p.block(x,3,23,'loom',{'facing':'north'})
    p.block(4,3,19,'crafting_table')
    p.box(6,9,15,20,9,15,'spruce_log',{'axis':'x'})
    p.box(13,6,15,13,8,15,'chain',{'axis':'y','waterlogged':'false'})
    for x in (6,20):base.lamp(p,x,8,10,True)
    save(p)

def fort():
    p=lot('coastal_fort')
    p.box(1,2,4,25,2,29,'mossy_stone_bricks')
    for x in (2,24):p.box(x,3,5,x,9,28,'stone_bricks')
    for z in (5,28):p.box(2,3,z,24,9,z,'stone_bricks')
    for x in range(2,25,2):
        for z in (5,28):p.block(x,10,z,'stone_brick_wall')
    for z in range(5,29,2):
        for x in (2,24):p.block(x,10,z,'stone_brick_wall')
    for x0 in (2,20):
        for z0 in (5,24):
            p.box(x0,3,z0,x0+4,12,z0+4,'stone_bricks')
            p.box(x0+1,3,z0+1,x0+3,11,z0+3,'air')
            p.box(x0+1,8,z0+1,x0+3,8,z0+3,'stone_bricks')
            for y in range(3,12):
                p.block(x0+2,y,z0+1,'ladder',{'facing':'south','waterlogged':'false'})
            exit_z=z0+4 if z0==5 else z0
            p.box(x0+1,9,exit_z,x0+3,10,exit_z,'air')
            tiled_roof(p,x0-1,z0-1,x0+5,z0+5,13)
    for x0 in (3,21):
        p.box(x0,8,10,x0+2,8,23,'stone_bricks')
    for x in (6,20):p.box(x,9,10,x,9,23,'stone_brick_wall')
    p.box(11,3,5,15,6,5,'air')
    p.box(12,7,5,14,7,5,'air')
    for x in (4,22):
        for z in (13,19):
            p.block(x,9,z,'polished_blackstone')
            p.box(x-1,10,z,x+1,10,z,'black_concrete')
    p.box(12,10,28,14,14,28,'spruce_log',{'axis':'y'})
    flag(p,13,13,27)
    save(p)

def tower():
    p=lot('coastal_watchtower')
    p.box(8,3,11,18,5,24,'stone_bricks')
    for x in (8,18):
        for z in (12,23):base.column(p,x,z,16,'stripped_dark_oak_log')
    p.box(7,13,11,19,13,24,'spruce_planks')
    for x in (7,19):p.box(x,14,11,x,14,24,'dark_oak_fence')
    for z in (11,24):p.box(7,14,z,19,14,z,'dark_oak_fence')
    tiled_roof(p,6,10,20,25,17)
    p.box(13,6,12,13,13,12,'spruce_log',{'axis':'y'})
    for y in range(3,14):p.block(13,y,11,'ladder',{'facing':'north','waterlogged':'false'})
    p.box(12,14,11,14,14,11,'air')
    for x in (9,17):base.lamp(p,x,12,13,True)
    p.box(13,22,17,13,25,17,'spruce_log',{'axis':'y'})
    flag(p,13,24,16)
    save(p)

def corner():
    p=base.Piece(CULTURE,'caribbean_quay_corner',31,31)
    ground(p,28,0,30,30)
    ground(p,0,28,27,30)
    for i in range(31):
        p.block(i,3,30,'dark_oak_fence')
        p.block(30,3,i,'dark_oak_fence')
    p.connector(0,3,30,'west_up',final='minecraft:dark_oak_fence')
    save(p)

def palm(p,x,z):
    p.box(x-2,2,z-2,x+2,2,z+2,'grass_block')
    base.column(p,x,z,11,'jungle_log')
    for dx,dz in ((0,0),(-1,0),(1,0),(0,-1),(0,1)):
        for distance in range(1,4):
            p.block(x+dx*distance,12-distance//3,z+dz*distance,'jungle_leaves',
                    {'distance':'1','persistent':'true','waterlogged':'false'})

def plaza():
    p=base.Piece(CULTURE,'caribbean_square',54,54)
    ground(p,0,0,53,53,'smooth_sandstone')
    p.box(21,2,21,32,2,32,'spruce_planks')
    p.box(25,3,25,28,3,28,'stone_bricks')
    p.box(26,3,26,27,3,27,'water',{'level':'0'})
    for x,z in ((10,10),(43,10),(10,43),(43,43)):palm(p,x,z)
    for x,z,face,name in SLOTS:
        base.pool(CULTURE,name+'_lot',[name])
        p.connector(x,3,z,face,PREFIX+'/'+name+'_lot')
    p.connector(27,3,27,'up_north',name='village_origin')
    save(p)

def ocean_ship(kind,w,d,crew,height):
    name='ocean_'+kind
    p=base.Piece(CULTURE,name,w,d)
    mid=w//2
    # Explicit air clears the dry interior, decks and sail silhouette.
    p.box(0,0,0,w-1,height+2,d-1,'air')
    p.box(0,0,0,w-1,2,d-1,'water',{'level':'0'})
    for z in range(1,d-1):
        taper=min(z-1,d-2-z)
        half=min(mid-1,1+taper//2)
        for y in range(6):
            spread=max(0,half-(4-y)//2)
            p.box(mid-spread,y,z,mid+spread,y,z,'dark_oak_planks' if y<4 else 'spruce_planks')
        p.box(mid-half+1,3,z,mid+half-1,4,z,'air')
        for x in (mid-half,mid+half):
            p.block(x,6,z,'dark_oak_fence')
    # Close both ends of the deck railing.
    for z in (1,d-2):p.box(mid-1,6,z,mid+1,6,z,'dark_oak_fence')
    front=d-(11 if crew==3 else 15 if crew==5 else 19)
    back=d-4
    lo,hi=2,w-3
    room(p,lo,front,hi,back,6,9)
    tiled_roof(p,lo-1,front-1,hi+1,back+1,10)
    # Three, five and seven berths in side bays, with a central aisle.
    spots=[]
    for z in range(front+3,back-2,4):
        spots.extend(((lo+1,z),(hi-1,z)))
    if len(spots)<crew:spots.append((mid,back-3))
    for index,(x,z) in enumerate(spots[:crew]):
        p.bed_and_resident(x,z,index,y=6,initial_job='minecraft:fisherman')
        p.entities[-1]['nbt']['ForgeData']['tribes_initial_structure']=n.String('tribesofmca:pirate_'+kind)
        p.entities[-1]['nbt']['ForgeData']['tribes_initial_building']=n.String('fishermans_hut')
        if index==0:
            p.entities[-1]['nbt']['CustomName']=n.String(json.dumps({'text':'Capitão pirata'},ensure_ascii=False))
    for index in range(crew):
        p.fixture(lo+1+index,6,back-1,'barrel',{'facing':'up','open':'false'})
    base.lamp(p,mid,8,front+2,True)
    mast_positions=[d//3] if crew==3 else [d//4,d//2] if crew==5 else [d//5,2*d//5,3*d//5]
    for number,z in enumerate(mast_positions):
        top=height-number*2
        p.box(mid,6,z,mid,top,z,'spruce_log',{'axis':'y'})
        sail_width=mid-1
        p.box(mid-sail_width,top-3,z,mid+sail_width,top-3,z,'spruce_log',{'axis':'x'})
        for x in range(mid-sail_width,mid+sail_width+1):
            if x==mid:continue
            for y in range(max(12,top-10),top-3):
                p.block(x,y,z,'black_wool' if number==0 and y>=top-7 else 'white_wool')
        flag(p,mid,top,z-1)
    # Small bow platform remains inside the railings.
    for x in range(mid-1,mid+2):p.block(x,5,2,'spruce_planks')
    save(p)
    return name

if __name__=='__main__':
    for size in ('small','medium','large'):home(size)
    tavern()
    warehouse()
    shipyard()
    fort()
    tower()
    corner()
    base.pool(CULTURE,'caribbean_corner_lot',['caribbean_quay_corner'])
    plaza()
    start=base.pool(CULTURE,'caribbean_start',['caribbean_square'])
    village=base.DATA/'worldgen/structure/pirates_village.json'
    config=json.loads(village.read_text())
    config.update(start_pool=start,depth=2)
    base.write_json(village,config)
    for kind,args in SHIPS.items():
        template=ocean_ship(kind,*args)
        ship_pool=base.pool(CULTURE,'ocean_'+kind+'_start',[template])
        base.write_json(base.DATA/f'worldgen/structure/pirate_{kind}.json',{
            'type':'tribesofmca:pirate_ship','start_pool':ship_pool,
            'biomes':'#minecraft:is_ocean','step':'surface_structures',
            'spawn_overrides':{},'terrain_adaptation':'none'})
    base.write_json(base.DATA/'worldgen/structure_set/pirate_ships.json',{
        'structures':[{'structure':'tribesofmca:pirate_'+kind,'weight':weight}
                      for kind,weight in zip(SHIPS,(3,2,1))],
        'placement':{'type':'minecraft:random_spread','spacing':24,'separation':12,'salt':150076}})
    base.write_json(base.ROOT/'docs/villages-1500.json',{'templates':base.MANIFEST,'roles':ROLES,'ships':SHIPS})
    print('Caribbean port: 13 templates including 3 ocean vessels with 3/5/7 crew.')
