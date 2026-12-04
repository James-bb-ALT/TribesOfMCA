#!/usr/bin/env python3
"""Non-runtime consistency check for the optional Conversations 1.8.0 pack."""
import argparse,json,re,zipfile
from pathlib import Path
root=Path(__file__).resolve().parent
preview=root/'extras/mcaconversations-1.8.0-preview'
arg=argparse.ArgumentParser()
arg.add_argument('--jar',type=Path,required=True)
a=arg.parse_args()
with zipfile.ZipFile(a.jar) as jar:
    names=set(jar.namelist())
    assert 'data/mcaconversations/dialogues/conversations.cat.village.json' in names, 'Wrong MCA Conversations JAR'
    assert 'data/mcaconversations/chat_intents/chitchat.json' in names, 'Missing intent registry'
    example=json.loads(jar.read('data/mcaconversations/dialogues/conversations.arc.dreams.resume.followup.json'))
    assert isinstance(example['answers'],list) and example['answers'][0]['results'][0]['actions']['conversations_say']
    native_ids=set()
    for n in names:
        if n.startswith('data/') and '/dialogues/' in n and n.endswith('.json'):
            native_ids.add(n.split('/dialogues/',1)[1])
    java=(root/'src/main/java/dev/arandu/tribes/politics/CulturalDialogueCatalog.java').read_text()
    culture_topics={culture:re.findall(r'new Topic\("([a-z_]+)"',block) for culture,block in
        re.findall(r'm\.put\("tribesofmca:([a-z_]+)",List\.of\((.*?)\)\);',java,re.S)}
    cultures=set(culture_topics)
    assert len(cultures)==6
    qa=0
    for culture in cultures:
        name=f'conversations.tribesofmca.{culture}.json'
        assert name not in native_ids,'Collision with native dialogue: '+name
        path=preview/'data/tribesofmca/dialogues'/name
        data=json.loads(path.read_text())
        topic_names=culture_topics[culture]
        assert len(data)==1 and len(data['answers'])==len(topic_names)==3
        assert [answer['name'] for answer in data['answers']]==topic_names
        for answer in data['answers']:
            results=answer['results'];assert len(results)==1
            result=results[0];assert result['baseChance']==1
            actions=result['actions'];assert set(actions)=={'next','conversations_say'}
            assert actions['next']=='conversations.cat.village'
            assert actions['conversations_say']['phrase']==f'tribesofmca.preview.{culture}.{answer["name"]}'
            qa+=1
    locs={lang:json.loads((preview/f'assets/tribesofmca/lang/{lang}.json').read_text()) for lang in ('pt_br','en_us')}
    assert locs['pt_br'].keys()==locs['en_us'].keys()
    assert len(locs['pt_br'])==qa==18
    assert all(isinstance(v,str) and v.strip() for m in locs.values() for v in m.values())
    assert json.loads((preview/'pack.mcmeta').read_text())['pack']['pack_format']==15
    print(f'PASS: {len(cultures)} additive native dialogue questions / {qa} preview answers / 2 locales; no collisions with MCA Conversations 1.8.0 JAR. GUI linkage NOT tested or implemented.')
