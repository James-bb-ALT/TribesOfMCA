#!/usr/bin/env python3
"""Audit recorded Forge runtime evidence; does not launch Minecraft or replace live tests."""
import argparse,json,re
from pathlib import Path
p=argparse.ArgumentParser(description=__doc__)
p.add_argument('--qa-dir',type=Path,required=True)
a=p.parse_args();root=a.qa_dir

def read(name):
 path=root/name
 if not path.is_file():raise SystemExit('Missing evidence: '+str(path))
 return path.read_text(encoding='utf-8-sig',errors='replace')
base_server=read('server-base.log');base_client=read('client-base.log')
server=read('QA-101-server-optionals.log');client=read('QA-101-client-optionals.log')
final=read('QA-101-server-final-reload.log');state=read('politics-after-runtime.properties')
checks=[]
def check(name,ok,evidence):checks.append({'name':name,'status':'PASS' if ok else 'FAIL','evidence':evidence})
check('base_client_join', 'TribesQA joined the game' in base_server,'server-base.log: logged-in client, no optional integrations')
check('operator_required','Acessorios exigem OP nivel 2.' in base_client,'client-base.log: non-OP denied')
check('headgear_equipped_and_removed',all(t in base_client for t in ['Acessorio cultural equipado','Acessorio cultural retirado']),'client-base.log')
check('foreign_headgear_preserved','Operacao bloqueada: slot de cabeca ocupado' in base_client and 'id: "minecraft:iron_helmet"' in base_server,'server-base.log: HEAD item remained iron after denied operation')
check('production_client_server_join','TribesQA joined the game' in server and 'Connected to a modded server.' in client,'QA-101 client/server optionals logs')
check('runtime_version','Tribes 1.0.1-rc.1 | comunidades=1 | membros=1' in client,'doctor output')
check('community_reloaded','Tripulacao b1331ce5 | cultura=tribesofmca:pirates | membros=1' in client,'same community/member after restart')
for culture in ['nordic','guarani','maya','hausa','haudenosaunee']:
 check('clothing_'+culture,all('tribesofmca:skins/clothing/normal/neutral/'+culture+'/'+v+'.png' in server for v in ['a','b']),'server entity data receipts; unlocked disposable adult fixtures')
for item in ['nordic_hall_helm','guarani_ceremonial_headband','maya_study_headdress','hausa_market_turban','haudenosaunee_council_band','pirates_naval_hat']:
 check('registered_headgear_'+item,'id: "tribesofmca:'+item+'"' in server,'HEAD item data; pirate through Tribes command, other five through vanilla item-replace fixture')
check('namespaced_kingdom_reached_native_service',all(x in client for x in ['END_REGENCY | minecraft:qa | politics.mcakingdoms.refusal.no_government','OPEN_ELECTION | minecraft:qa | politics.mcakingdoms.refusal.no_government']),'native rejection, not a successful election/regency')
check('native_conversations_probe','API=true | index=true | perguntas=0/6 | respostas=0/18 | fatal=false' in client,'API present; native content is absent, not GUI acceptance')
check('warehouse_ray_bind','Deposito vinculado a b1331ce5' in client,'real player.pick -> barrel')
barrel_lines=[line for line in server.splitlines() if 'has the following block data:' in line]
crafted=any('id: "minecraft:bread", Count: 1b' in line and 'id: "minecraft:wheat"' not in line and 'id: "minecraft:oak_log", Count: 1b' in line and 'id: "minecraft:sugar_cane", Count: 3b' in line for line in barrel_lines)
check('physical_recipe_conservation',crafted,'3 wheat -> 1 bread; oak_log and sugar_cane unchanged; worker repositioned within test fixture')
check('production_settled_and_disabled','pendingProduction=false' in state and 'physicalProductionEnabled=false' in state and re.search(r'lastProductionAt=[1-9][0-9]*',state) is not None,'saved politics after real crafting')
check('final_binary_world_start','Done (' in final and 'Politics loaded' in final,'final shipped JAR')
check('final_barrel_reload','id: "minecraft:bread", Count: 1b' in final,'same barrel inventory after process restart and resource reload')
check('final_clean_shutdown','Stopping server' in final and 'All dimensions are saved' in final[final.rfind('Stopping server'):],'final server log')
not_run=[{'name':name,'status':'NOT_RUN','reason':reason} for name,reason in [
 ('two_simultaneous_clients','Only one real client; 1.2 GB RAM available before stopping QA processes.'),
 ('six_community_tps_benchmark','No reproducible benchmark or six-community load test performed.'),
 ('real_claim_provider_permissions','No FTB Chunks/OPAC runtime supplied; conservative blocking retained.'),
 ('successful_external_government_operations','Native no-government rejections tested; no real kingdom election/regency lifecycle created.'),
 ('full_structure_and_trade_corridor_gameplay','18 templates checked statically; all placement, caravan and trade paths not exercised in-game.')]]
result={'version':'1.0.1-rc.1','kind':'RECORDED_RUNTIME_EVIDENCE_AUDIT','checks':checks+not_run,'pass':sum(x['status']=='PASS' for x in checks),'fail':sum(x['status']=='FAIL' for x in checks),'not_run':len(not_run),'stable_release_claim':False}
(root/'runtime-results.json').write_text(json.dumps(result,ensure_ascii=False,indent=2)+'\n',encoding='utf-8')
print(f"Runtime evidence: PASS={result['pass']} FAIL={result['fail']} NOT_RUN={result['not_run']}; stability is not certified")
raise SystemExit(1 if result['fail'] else 0)
