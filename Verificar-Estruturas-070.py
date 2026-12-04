#!/usr/bin/env python3
"""Validate all shipped 1.20.1 gzip-NBT structure templates without external packages."""
import gzip,json,hashlib,struct,sys,re
from pathlib import Path
ROOT=Path(__file__).resolve().parent
MANIFEST=ROOT/'docs/civic/template-manifest.json'
class Reader:
    def __init__(self,raw):self.raw=raw;self.i=0
    def read(self,n):
        if n<0 or self.i+n>len(self.raw):raise ValueError('Unexpected EOF / invalid field length')
        b=self.raw[self.i:self.i+n];self.i+=n;return b
    def i32(self):return struct.unpack('>i',self.read(4))[0]
    def s(self):return self.read(struct.unpack('>H',self.read(2))[0]).decode('utf-8')
    def payload(self,t):
        if t==3:return self.i32()
        if t==8:return self.s()
        if t==10:
            out={}
            while True:
                k=self.read(1)[0]
                if k==0:return out
                n=self.s()
                if n in out:raise ValueError('Duplicate NBT field: '+n)
                out[n]=self.payload(k)
        if t==9:
            subtype=self.read(1)[0];length=self.i32()
            if length<0 or length>20000:raise ValueError('Invalid list length')
            return [self.payload(subtype) for _ in range(length)]
        raise ValueError('Unsupported NBT type: '+str(t))
    def root(self):
        if self.read(1)!=b'\x0a':raise ValueError('Root must be compound')
        if self.s()!='':raise ValueError('Unnamed root expected')
        result=self.payload(10)
        if self.i!=len(self.raw):raise ValueError('Trailing bytes')
        return result

def main():
    docs=json.loads(MANIFEST.read_text('utf-8'))
    entries=docs['templates']
    assert len(entries)==18,'Exactly 18 templates required'
    assert not docs['automatic_placement']
    assert not docs['historical_reconstruction']
    seen=set();projects={}
    for record in entries:
        tid=record['id'];assert tid.startswith('tribesofmca:civic/') and tid not in seen
        seen.add(tid)
        proj=record['project'];culture=record['culture']
        assert culture.startswith('tribesofmca:')
        projects.setdefault(culture,set()).add(proj)
        path=ROOT/record['path']
        assert path.is_file(),f'Missing template {path}'
        rawfile=path.read_bytes()
        assert hashlib.sha256(rawfile).hexdigest()==record['sha256'],'Template checksum changed'
        obj=Reader(gzip.decompress(rawfile)).root()
        assert obj['DataVersion']==3465
        size=obj['size'];assert size==record['size'] and len(size)==3 and all(1<=n<=16 for n in size) and size[0]>=3 and size[2]>=3,f'Bad template dimensions {tid}'
        palette=obj['palette'];assert len(palette)==5
        assert all(isinstance(p['Name'],str) and p['Name'].startswith('minecraft:') for p in palette)
        assert obj['entities']==[],f'NPCs/items/loot not allowed in {tid}'
        blocks=obj['blocks'];assert len(blocks)==record['blocks'] and 20<=len(blocks)<4000
        positions=set()
        for entry in blocks:
            pos=entry['pos'];state=entry['state']
            assert len(pos)==3 and all(0<=pos[i]<size[i] for i in range(3)),f'Out of bounds block {tid}'
            assert 0<=state<len(palette) and tuple(pos) not in positions
            positions.add(tuple(pos))
        assert not any('command_block' in p['Name'] or 'chest' in p['Name'] or 'spawner' in p['Name'] for p in palette)
    expected={'tribesofmca:nordic','tribesofmca:guarani','tribesofmca:maya','tribesofmca:hausa','tribesofmca:haudenosaunee','tribesofmca:pirates'}
    assert set(projects)==expected
    assert all(len(v)==3 for v in projects.values())
    java=(ROOT/'src/main/java/dev/arandu/tribes/politics/CivicDevelopment.java').read_text('utf-8')
    java_projects={}
    for line in java.splitlines():
        match=re.search(r'register\(map,"(nordic|guarani|maya|hausa|haudenosaunee|pirates)"',line)
        if match:
            java_projects['tribesofmca:'+match.group(1)]=set(re.findall(r'project\("([a-z_]+)"',line))
    assert java_projects==projects,'Mismatch between Java civic projects and the 18 structure template names'
    print('PASS: 18 original gzip NBT templates, six cultures, three projects each; all block positions and checksums valid')

if __name__=='__main__':
    try:main()
    except Exception as e:
        print('ERRO estrutura 0.7:',repr(e));sys.exit(1)
