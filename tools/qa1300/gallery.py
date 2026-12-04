"""Assemble screenshots produced by the isolated QA client."""

from pathlib import Path

from PIL import Image,ImageDraw,ImageFont,ImageOps

import json

ROOT=Path(__file__).resolve().parents[2]/'dist/qa-1300/visual'

result=json.loads((ROOT/'result.json').read_text())

assert result['pass'] and result['run']==(ROOT/'environment.txt').read_text().strip()

frames=[('timber_longhouse_small','Longhouse pequena'),('timber_longhouse_medium','Longhouse média'),
        ('timber_longhouse_large','Longhouse grande'),('chieftain_hall','Salão do chefe'),('smithy','Ferraria'),
        ('barn_stable','Celeiro e estábulo'),('watchtower','Torre de vigia'),('timber_gate','Portão'),
        ('timber_gate_inside','Portão pelo pátio'),('moot_square','Praça'),('aldeia','Vista geral')]
canvas=Image.new('RGB',(1240,1250),'#241a16')

draw=ImageDraw.Draw(canvas)

heading=ImageFont.truetype('C:/Windows/Fonts/segoeuib.ttf',30)

label=ImageFont.truetype('C:/Windows/Fonts/segoeui.ttf',20)

draw.text((22,15),'Vila nórdica em Minecraft',font=heading,fill='#fff1dc')

for i,(name,title) in enumerate(frames):

    with Image.open(ROOT/(name+'.png')) as source:

        source.verify()

    with Image.open(ROOT/(name+'.png')) as source:

        frame=ImageOps.contain(source.convert('RGB'),(392,257))

    x,y=22+(i%3)*402,65+(i//3)*294

    canvas.paste(frame,(x,y))

    draw.text((x,y+260),title,font=label,fill='#fff1dc')

canvas.save(ROOT/'construcoes.png',optimize=True)

print('11 screenshots assembled.')

