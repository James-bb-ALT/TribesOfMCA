"""Read saved native MCA residence records after a clean server stop."""
from pathlib import Path
from collections import Counter
import sys,json,re,nbtlib
sys.path.insert(0,str(Path(__file__).resolve().parents[1]/'qa1500'))
from verify_saves import saved_entities,entity_id,pack_position

root=Path(__file__).resolve().parents[2]/'dist/qa-1600'
for mode in sys.argv[1:] or ['minimal','terrain','seed2']:
    evidence=root/mode
    result=json.loads((evidence/'result.json').read_text())
    assert result['pass'] and result['exit']==0
    log=(evidence/'server.log').read_text()
    expected=set(re.findall(r'\[QA1600\] PASS mca_registered_residence ([a-f0-9-]{36})',log))
    assert len(expected)==7
    world=Path(result['run'])/'world'
    homes={};jobs=set();roles=Counter()
    for file in (world/'entities').glob('r.*.mca'):
        for npc in saved_entities(file):
            if 'UUID' not in npc or (uid:=entity_id(npc)) not in expected:continue
            assert not int(npc.get('NoAI',0))
            assert str(npc['ForgeData']['tribes_structure_culture'])=='tribesofmca:guarani'
            memories=npc['Brain']['memories']
            home,job=(memories[k]['value'] for k in ('minecraft:home','minecraft:job_site'))
            assert home['dimension']==job['dimension']=='minecraft:overworld'
            homes[uid]=pack_position(home['pos']);jobs.add(tuple(job['pos']))
            roles[str(npc['VillagerData']['profession'])]+=1
    assert homes.keys()==expected and len(set(homes.values()))==len(jobs)==7
    assert roles=={'minecraft:butcher':2,'minecraft:fisherman':2,'minecraft:farmer':3}
    villages=nbtlib.load(world/'data/mca_villages.dat')['data']['villages']
    assert all(any(v['residentHomes'].get(uid)==pos for v in villages) for uid,pos in homes.items())
    report={'pass':True,'homes':7,'workplaces':7,'roles':dict(roles),'native_mca_save':True}
    (evidence/'save-verification.json').write_text(json.dumps(report,indent=2))
    print(mode+': PASS seven saved MCA homes and workplaces; active AI; expected professions.')
