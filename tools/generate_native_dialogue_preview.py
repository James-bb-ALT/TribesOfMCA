#!/usr/bin/env python3
"""Generate *non-installed* MCA Conversations 1.8.0 additive dialogue prototypes.

These files intentionally live under extras/, not src/main/resources: the native
GUI needs a verified entry-point before shipping custom questions. No overwrites
of mcaconversations assets and no jar/mixin edits are performed.
"""
from pathlib import Path
import json,re
root=Path(__file__).resolve().parents[1]
base=root/'extras/mcaconversations-1.8.0-preview'
java=(root/'src/main/java/dev/arandu/tribes/politics/CulturalDialogueCatalog.java').read_text()
cultures={}
for culture,block in re.findall(r'm\.put\("tribesofmca:([a-z_]+)",List\.of\((.*?)\)\);',java,re.S):
    topics=re.findall(r'new Topic\("([a-z_]+)"',block)
    if len(topics)!=3:raise ValueError('Incomplete cultural dialogue topics: '+culture)
    cultures[culture]=topics
if len(cultures)!=6:raise ValueError('Expected six cultures')
# The existing translations are the factual source for the names (no invented dialogue).
languages={}
for lang in ('pt_br','en_us'):
    translations=json.loads((root/f'src/main/resources/assets/tribesofmca/lang/{lang}.json').read_text())
    out={}
    for culture,topics in cultures.items():
        for topic in topics:
            key=f'message.tribesofmca.cultural.{culture}.{topic}'
            if key not in translations:raise ValueError(f'Missing translation {key} in {lang}')
            out[f'tribesofmca.preview.{culture}.{topic}']=translations[key]
    languages[lang]=out
    target=base/f'assets/tribesofmca/lang/{lang}.json'
    target.parent.mkdir(parents=True,exist_ok=True)
    target.write_text(json.dumps(out,ensure_ascii=False,indent=2)+'\n')
for culture,topics in cultures.items():
    question=f'conversations.tribesofmca.{culture}'
    # Minimal, additive native question schema verified against DialogueResourceIndex
    # and conversations.arc.* JAR assets. It is not reachable by the native UI yet.
    payload={'answers':[{'name':topic, 'results':[{'baseChance':1, 'actions':{
       'conversations_say':{'phrase':f'tribesofmca.preview.{culture}.{topic}'},
       'next':'conversations.cat.village'}}]} for topic in topics]}
    dest=base/f'data/tribesofmca/dialogues/{question}.json'
    dest.parent.mkdir(parents=True,exist_ok=True)
    dest.write_text(json.dumps(payload,ensure_ascii=False,indent=2)+'\n')
(base/'pack.mcmeta').write_text(json.dumps({'pack':{'pack_format':15,'description':'TribesOfMCA experimental native dialogue nodes; no native menu entry'}})+'\n')
(base/'README-NATIVE-DIALOGUE-PREVIEW.md').write_text('''# Experimental native dialogue data for MCA Conversations 1.8.0

These SIX self-contained dialogue questions contain 18 cultural answers in both
pt_br and en_us, strictly derived from the existing Tribes culture catalog.
They use the native dialogue JSON `answers/results/actions` format seen in the
MCA Conversations 1.8.0 JAR and never override another mod's questions.

**NOT active in the packaged Tribes JAR.** This is a source-only lab preview.
The native conversation GUI requires a verified parent category/entry-point to
show these questions; none is implemented here. The JSON being parseable does
NOT mean its answers appear in the game, route to a villager, or change hearts.
Do not install the preview into a valued world and expect new GUI buttons.
Do not replace `conversations.cat.village.json` or inject mixins into MCA.

To run static checks:
`python Verificar-Conversations-Native-092.py --jar /path/to/mcaconversations-1.8.0.jar`

If future MCA provides a supported question registration API, link these
namespaced IDs with proper context gating and server-side authorization,
then smoke-test with all six cultures before enabling in production.
''')
print('Native preview:',len(cultures),'questions,',sum(map(len,cultures.values())),'answers, 2 locale files')
