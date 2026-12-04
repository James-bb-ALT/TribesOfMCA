#!/usr/bin/env python3
"""Generate 18 original, non-sacred, block-only 1.20.1 structure templates.

Physical buildings are optional: /place template requires an operator and never
runs automatically. Based on generic gameplay motifs rather than a historical
reconstruction. No block entities, inventories, NPCs or loot are created.
"""
from __future__ import annotations
import gzip, json, struct, hashlib
from pathlib import Path
ROOT=Path(__file__).resolve().parents[1]
DATA=ROOT/'src/main/resources/data/tribesofmca/structures/civic'
DOCS=ROOT/'docs/civic'

# palettes are conventional 1.20.1 full block IDs. No unknown mod blocks.
PALETTES={
    'nordic':('minecraft:spruce_planks','minecraft:dark_oak_log','minecraft:spruce_slab','minecraft:spruce_fence','minecraft:lantern'),
    'guarani':('minecraft:jungle_planks','minecraft:oak_log','minecraft:jungle_slab','minecraft:oak_fence','minecraft:flowering_azalea_leaves'),
    'maya':('minecraft:stone_bricks','minecraft:polished_andesite','minecraft:smooth_stone_slab','minecraft:stone_brick_wall','minecraft:lantern'),
    'hausa':('minecraft:orange_terracotta','minecraft:terracotta','minecraft:acacia_slab','minecraft:acacia_fence','minecraft:lantern'),
    'haudenosaunee':('minecraft:oak_planks','minecraft:oak_log','minecraft:oak_slab','minecraft:oak_fence','minecraft:lantern'),
    'pirates':('minecraft:dark_oak_planks','minecraft:spruce_log','minecraft:dark_oak_slab','minecraft:dark_oak_fence','minecraft:lantern'),
}
BUILDINGS={
 'nordic':[('community_hall','hall',13,9),('workshop','workshop',10,8),('landing','dock',13,7)],
 'guarani':[('community_garden','garden',11,11),('craft_space','pavilion',11,9),('gathering_space','courtyard',13,11)],
 'maya':[('market','market',12,10),('plaza','plaza',13,13),('study_space','workshop',11,9)],
 'hausa':[('market','market',12,10),('textile_workshop','workshop',11,9),('courtyard','courtyard',13,13)],
 'haudenosaunee':[('community_house','hall',15,8),('meeting_space','pavilion',12,10),('garden','garden',11,10)],
 'pirates':[('dock','dock',15,9),('supply_store','workshop',10,9),('watch_post','tower',9,9)],
}

def nbt_name(s):
    raw=s.encode();return struct.pack('>H',len(raw))+raw

def nbt_str(name,value):
    raw=value.encode();return b'\x08'+nbt_name(name)+struct.pack('>H',len(raw))+raw

def nbt_int(name,value):return b'\x03'+nbt_name(name)+struct.pack('>i',value)

def nbt_list(name,tag,elements):return b'\x09'+nbt_name(name)+bytes([tag])+struct.pack('>i',len(elements))+b''.join(elements)

def nbt_compound(name,payload):return b'\x0a'+nbt_name(name)+payload+b'\x00'

def generate(culture,project,family,w,d,palette):
    blocks={}
    def place(x,y,z,index):
        if x<0 or y<0 or z<0 or x>=w or z>=d:return
        blocks[(x,y,z)]=index
    def rect(x1,z1,x2,z2,y,idx):
        for x in range(x1,x2+1):
            for z in range(z1,z2+1):place(x,y,z,idx)
    if family=='dock':
        # Elevated pier with posts, no water requirement, 100% manual placement.
        for x in range(1,w-1):
            for z in range(1,d-1):
                if x in range(w//2-2,w//2+3) or z<3:place(x,3,z,0)
        for x in (2,w-3):
            for z in (1,d-2,):
                for y in range(0,4):place(x,y,z,1)
        for x in range(1,w-1):
            if x%2==0:place(x,4,1,3)
        for z in range(1,d-1):
            if z%2==0:place(w//2-2,4,z,3)
    elif family in ('garden','plaza','courtyard'):
        rect(1,1,w-2,d-2,0,0)
        for x in range(1,w-1):
            if family!='plaza' and x%2:place(x,1,1,3);place(x,1,d-2,3)
        for z in range(1,d-1):
            if family!='plaza' and z%2:place(1,1,z,3);place(w-2,1,z,3)
        for x in range(2,w-2):
            for z in range(2,d-2):
                if family=='garden' and (x+z)%5==0:place(x,1,z,4)
                if family=='courtyard' and (x in (3,w-4) and z in (3,d-4)):
                    for y in range(1,4):place(x,y,z,1)
        if family=='courtyard':
            for x in range(3,w-3):place(x,4,3,2);place(x,4,d-4,2)
            for z in range(3,d-3):place(3,4,z,2);place(w-4,4,z,2)
    elif family=='market':
        rect(1,1,w-2,d-2,0,0)
        for x in (2,w-5):
            for z in (2,d-5):
                for px,pz in ((x,z),(x+2,z),(x,z+2),(x+2,z+2)):
                    for y in range(1,4):place(px,y,pz,3)
                rect(x,z,x+2,z+2,4,2)
    elif family=='tower':
        for x in (2,w-3):
            for z in (2,d-3):
                for y in range(0,7):place(x,y,z,1)
        rect(1,1,w-2,d-2,6,0)
        for x in range(1,w-1):
            if x%2==1:place(x,7,1,3);place(x,7,d-2,3)
        for z in range(1,d-1):
            if z%2==1:place(1,7,z,3);place(w-2,7,z,3)
        place(w//2,8,d//2,4)
    else:
        # Workshops/halls/pavilions: shelters with entry gap and open interiors.
        rect(1,1,w-2,d-2,0,0)
        for x in (1,w-2):
            for z in (1,d-2):
                for y in range(1,5):place(x,y,z,1)
        if family=='hall':
            for x in range(1,w-1):
                for z in (1,d-2):
                    if x not in (w//2,w//2-1):place(x,1,z,0)
        for x in range(1,w-1):
            for z in range(1,d-1):
                place(x,5,z,2)
        # Entry stays open; no loot or block-entity NBT.
        place(w//2,5,d//2,4)
    height=max(y for _,y,_ in blocks)+1
    # Deterministic palette and block order.
    entry=[]
    for (x,y,z),state in sorted(blocks.items()):
        entry.append(nbt_compound('',nbt_list('pos',3,[struct.pack('>i',n) for n in (x,y,z)])+nbt_int('state',state))[3:])
        # slicing [3:] removes compound's initial tag and empty name; list expects payload only
    names=[nbt_compound('',nbt_str('Name',name))[3:] for name in palette]
    # Minecraft structure format: palette(list compound), blocks(list compound), entities(empty list compound)
    content=nbt_int('DataVersion',3465)+nbt_list('size',3,[struct.pack('>i',n) for n in (w,height,d)])+nbt_list('palette',10,names)+nbt_list('blocks',10,entry)+nbt_list('entities',10,[])
    raw=nbt_compound('',content)
    out=DATA/culture/f'{project}.nbt';out.parent.mkdir(parents=True,exist_ok=True)
    # gzip deterministic timestamp; byte equality across regenerations
    import io
    buf=io.BytesIO()
    with gzip.GzipFile(filename='',mode='wb',fileobj=buf,mtime=0) as gz:gz.write(raw)
    out.write_bytes(buf.getvalue())
    return {'id':f'tribesofmca:civic/{culture}/{project}','culture':f'tribesofmca:{culture}', 'project':project,'family':family,'size':[w,height,d],'blocks':len(entry),'sha256':hashlib.sha256(out.read_bytes()).hexdigest(),'path':str(out.relative_to(ROOT))}

if __name__=='__main__':
    DOCS.mkdir(parents=True,exist_ok=True)
    manifest=[]
    for culture,templates in BUILDINGS.items():
        for project,family,width,depth in templates:
            manifest.append(generate(culture,project,family,width,depth,PALETTES[culture]))
    (DOCS/'template-manifest.json').write_text(json.dumps({'format':'1.20.1 structure-template, gzip NBT','automatic_placement':False,'historical_reconstruction':False,'templates':manifest},ensure_ascii=False,indent=2)+'\n')
    print('Generated',len(manifest),'Minecraft structure templates, no block entities')
