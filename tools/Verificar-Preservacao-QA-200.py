import pathlib,struct,zlib,gzip,json,os
class NBT:
 def __init__(self,b):self.b=b;self.i=0
 def read(self,n):r=self.b[self.i:self.i+n];self.i+=n;return r
 def val(self,fmt):return struct.unpack('>'+fmt,self.read(struct.calcsize('>'+fmt)))[0]
 def string(self):return self.read(self.val('H')).decode('utf-8',errors='replace')
 def payload(self,t):
  if t in {1,2,3,4,5,6}:return self.val({1:'b',2:'h',3:'i',4:'q',5:'f',6:'d'}[t])
  if t==8:return self.string()
  if t==10:
   d={}
   while True:
    k=self.val('B')
    if not k:return d
    name=self.string();d[name]=self.payload(k)
  if t==9:
   k=self.val('B');return [self.payload(k) for _ in range(self.val('i'))]
  if t in {7,11,12}:return [self.val({7:'b',11:'i',12:'q'}[t]) for _ in range(self.val('i'))]
  raise ValueError(t)
 def root(self):t=self.val('B');self.string();return self.payload(t)
def entities(world):
 result={}
 for f in (world/'entities').glob('*.mca'):
  b=f.read_bytes()
  for i in range(1024):
   offset=int.from_bytes(b[i*4:i*4+3],'big')*4096
   if not offset:continue
   n=int.from_bytes(b[offset:offset+4],'big');kind=b[offset+4];raw=b[offset+5:offset+4+n]
   data=NBT(zlib.decompress(raw) if kind==2 else gzip.decompress(raw) if kind==1 else raw).root()
   for e in data.get('Entities',[]):
    if e.get('id') not in ['mca:male_villager','mca:female_villager']:continue
    uuid=':'.join(str(x) for x in e['UUID']);fd=e.get('ForgeData',{})
    result[uuid]={'culture':fd.get('townstead:state',{}).get('life',{}).get('culture'),'clothes':e.get('Clothes'),'locked':e.get('ClothingLocked'),'armor':e.get('ArmorItems'),'preserved':fd.get('tribes_culture_preserved'),'birth_culture':fd.get('tribes_birth_culture')}
 return result
if __name__=='__main__':
 root=pathlib.Path(os.environ['TEMP']);before=entities(root/'tribesofmca-qa-100/server/qa-base');after=entities(root/'tribesofmca-qa-stack/server/qa-stack')
 checks=[]
 for id,e in before.items():
  a=after.get(id);changed=[k for k in ['culture','clothes','locked','armor'] if a is None or e[k]!=a[k]]
  checks.append({'uuid':id,'preserved':not changed,'changed_fields':changed,'before':e,'after':a})
 out={'old_mca_count':len(before),'matched':sum(x['preserved'] for x in checks),'checks':checks}
 pathlib.Path('QA-200-preservation.json').write_text(json.dumps(out,ensure_ascii=False,indent=2),encoding='utf-8')
 print('MCA before',len(before),'preserved',out['matched']);print([(c['uuid'],c['changed_fields']) for c in checks if not c['preserved']])
