from PIL import Image
from pathlib import Path
root=Path('src/main/resources/assets/tribesofmca/skins/clothing/normal');land=('nordic','guarani','maya','hausa','haudenosaunee');count=0
for culture in land:
 for gender in ('male','female'):
  for i in range(50):
   j=i if gender=='male' else 49-i
   source=root/'neutral'/culture/('a.png' if j==0 else 'b.png' if j==1 else f'variant_{j-1:02}.png')
   generated=root/gender/culture/'civilian'/f'variant_{i+1:02}.png'
   assert Image.open(source).convert('RGBA').getchannel('A').tobytes()==Image.open(generated).convert('RGBA').getchannel('A').tobytes(),generated
   count+=1
print('PASS:',count,'civilian alpha masks match their source textures')
for culture in (*land,'pirates'):
 for gender in ('male','female'):
  for i in range(3):
   source=root/'neutral'/culture/'leader.png' if culture!='pirates' else root/gender/'pirates'/'captain'/'captain_civilian.png'
   generated=root/gender/culture/'leaders'/f'leader_{i+1:02}.png'
   assert Image.open(source).convert('RGBA').getchannel('A').tobytes()==Image.open(generated).convert('RGBA').getchannel('A').tobytes(),generated
   count+=1
  jobs=('armorer','butcher','cartographer','cleric','farmer','fisherman','fletcher','leatherworker','librarian','mason','shepherd','toolsmith','weaponsmith','baker','beverage_artisan','climatologist','cook','hunter','scribe','tailor','witch')
  for i,job in enumerate(jobs):
   source=(root/'neutral'/culture/('a.png' if i%2==0 else 'b.png')) if culture!='pirates' else (root/gender/'pirates'/'civilian'/('deckhand.png' if i%2==0 else 'harbor_merchant.png'))
   generated=root/gender/culture/'professions'/f'{job}.png'
   assert Image.open(source).convert('RGBA').getchannel('A').tobytes()==Image.open(generated).convert('RGBA').getchannel('A').tobytes(),generated
   count+=1
print('PASS:',count,'generated civilian, leader and profession alpha masks match source textures')
