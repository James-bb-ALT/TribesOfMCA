"""Compose only real screenshots and the user's reference; originals stay intact."""
from pathlib import Path
from PIL import Image,ImageOps,ImageDraw,ImageFont
import json,hashlib
root=Path(__file__).resolve().parents[2]
base=root/'dist/qa-1600';flat=base/'visual';out=base/'gallery';out.mkdir(exist_ok=True)
manifest=json.loads((flat/'captures.json').read_text())
assert len(manifest['frames'])==56
for row in manifest['frames']:
    assert hashlib.sha256((flat/row['file']).read_bytes()).hexdigest()==row['sha256']
names=['oga_small','oga_medium','oga_large','tatyi_communal_house','opy_prayer_house','kitchen_work_shelter','raised_granary','farm_shelter']
views=['front_iso','rear_iso','front','side','top','interior']
font=ImageFont.truetype('C:/Windows/Fonts/arial.ttf',19)
def tile(canvas,path,x,y,label,w=480,h=350,crop=True):
    im=Image.open(path).convert('RGB')
    if crop:im=im.crop((220,100,880,680))
    im=ImageOps.contain(im,(w,h-30))
    canvas.paste(im,(x+(w-im.width)//2,y+(h-30-im.height)//2))
    ImageDraw.Draw(canvas).text((x+8,y+h-27),label,font=font,fill='white')
for name in names:
    sheet=Image.new('RGB',(1440,740),(24,26,22))
    ImageDraw.Draw(sheet).text((12,5),name+' | Minecraft Forge 1.20.1 | 16.0.0-rc.1',font=font,fill='white')
    for i,view in enumerate(views):tile(sheet,flat/(name+'_'+view+'.png'),i%3*480,35+i//3*350,view,crop=view in ('front_iso','rear_iso'))
    sheet.save(out/(name+'.jpg'),quality=94)
reference=Image.open(root/'docs/reference-guarani.png')
boxes=[(12,584,541,1063)]*3+[(12,120,541,571),(546,119,969,572),(973,119,1430,571),(546,584,969,1064),(972,584,1430,1063)]
comparison=Image.new('RGB',(1440,2840),(24,26,22))
ImageDraw.Draw(comparison).text((12,5),'ANTES (Minecraft)                       REFERÊNCIA DO USUÁRIO                 DEPOIS (Minecraft)',font=font,fill='white')
for i,name in enumerate(names):
    tile(comparison,flat/(name+'_before.png'),0,35+i*350,name+' / antes')
    im=ImageOps.contain(reference.crop(boxes[i]),(480,320))
    comparison.paste(im,(480+(480-im.width)//2,35+i*350+(320-im.height)//2))
    tile(comparison,flat/(name+'_front_iso.png'),960,35+i*350,name+' / depois')
comparison.save(out/'antes-referencia-depois.jpg',quality=95)
for mode in ['minimal','terrain','seed2']:
    folder=base/mode/'captures';file=folder/'captures.json'
    if not file.exists():continue
    captures=json.loads(file.read_text())['frames'];assert len(captures)==10
    sheet=Image.new('RGB',(1440,1790),(24,26,22))
    ImageDraw.Draw(sheet).text((12,5),'Geração natural / '+mode+' / capturas reais',font=font,fill='white')
    for i,row in enumerate(captures):tile(sheet,folder/row['file'],i%2*720,35+i//2*350,row['file'],w=720,crop=False)
    sheet.save(out/('natural-'+mode+'.jpg'),quality=94)
before=base/'iteration-vegetation/village_iso.png'
after=base/'minimal/captures/village_iso.png'
if before.exists() and after.exists():
    sheet=Image.new('RGB',(1440,390),(24,26,22))
    tile(sheet,before,0,0,'Antes: vegetação após as estruturas',w=720,h=390,crop=False)
    tile(sheet,after,720,0,'Depois: limpeza final dos lotes e caminhos',w=720,h=390,crop=False)
    sheet.save(out/'vegetacao-antes-depois.jpg',quality=95)
print('PASS: eight individual sheets, before/reference/after comparison and available natural-world sheets.')
