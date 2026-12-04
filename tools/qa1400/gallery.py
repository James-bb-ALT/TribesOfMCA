"""Assemble screenshots produced by the isolated QA client."""

from pathlib import Path

from PIL import Image,ImageDraw,ImageFont,ImageOps

import json

ROOT=Path(__file__).resolve().parents[2]/'dist/qa-1400/visual'

result=json.loads((ROOT/'result.json').read_text())

assert result['pass'] and result['run']==(ROOT/'environment.txt').read_text().strip()

frames=[('harbor_house_small','Casa pequena'),('harbor_house_medium','Casa média'),('harbor_house_large','Casa grande'),
        ('captains_tavern','Taverna'),('cargo_warehouse','Armazém'),('sailmakers_loft','Oficina de velas'),
        ('signal_tower','Torre de sinais'),('drydock_ship','Ancoradouro e barco'),
        ('harbor_square','Praça portuária'),('aldeia','Vista geral')]
canvas=Image.new('RGB',(1240,1250),'#241a16')

draw=ImageDraw.Draw(canvas)

heading=ImageFont.truetype('C:/Windows/Fonts/segoeuib.ttf',30)

label=ImageFont.truetype('C:/Windows/Fonts/segoeui.ttf',20)

draw.text((22,15),'Porto pirata em Minecraft',font=heading,fill='#fff1dc')

for i,(name,title) in enumerate(frames):

    with Image.open(ROOT/(name+'.png')) as source:

        source.verify()

    with Image.open(ROOT/(name+'.png')) as source:

        frame=ImageOps.contain(source.convert('RGB'),(392,257))

    x,y=22+(i%3)*402,65+(i//3)*294

    canvas.paste(frame,(x,y))

    draw.text((x,y+260),title,font=label,fill='#fff1dc')

canvas.save(ROOT/'construcoes.png',optimize=True)

print('10 screenshots assembled.')

