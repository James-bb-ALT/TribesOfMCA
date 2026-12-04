#!/usr/bin/env python3
"""Fail-closed release gate for a compiled JavaFML mod JAR (not gameplay validation)."""
from pathlib import Path
from zipfile import ZipFile, BadZipFile
import argparse, hashlib, sys, json, re

VERSION='2.0.0-rc.1'
parser=argparse.ArgumentParser()
parser.add_argument('--jar',type=Path,required=True)
parser.add_argument('--out',type=Path,default=None)
args=parser.parse_args()
errors=[]
counts={}
if not args.jar.is_file():errors.append('JAR missing: '+str(args.jar))
else:
    try:
        with ZipFile(args.jar) as z:
            bad=z.testzip()
            if bad:errors.append('ZIP CRC failed: '+bad)
            names=set(z.namelist())
            if any(n.startswith('qa/') for n in names):errors.append('QA probe must not be shipped in gameplay JAR')
            mandatory=[
                'META-INF/mods.toml','dev/arandu/tribes/TribesOfMCA.class',
                'dev/arandu/tribes/NewVillagerCultures.class',
                'dev/arandu/tribes/DwarfIntegration.class',
                'dev/arandu/tribes/politics/DwarfRelationsStore.class',
                'dev/arandu/tribes/politics/NewVillagerCulturePolicy.class',
                'dev/arandu/tribes/KingdomsReadOnlyBridge.class',
                'dev/arandu/tribes/FishOfThievesSeapostBridge.class',
                'dev/arandu/tribes/McaOutfitBridge.class',
                'dev/arandu/tribes/politics/WardrobeCatalog.class',
                'dev/arandu/tribes/politics/SocialTargetPolicy.class',
                'dev/arandu/tribes/politics/OptionalConversationGuard.class',
                'dev/arandu/tribes/politics/NativeConversationReader.class',
                'dev/arandu/tribes/politics/NativeConversationPolicy.class',
                'dev/arandu/tribes/politics/TownsteadWorkerBridge.class',
                'dev/arandu/tribes/politics/KingdomsCivicReader.class',
                'dev/arandu/tribes/politics/CapitalJurisdictionReader.class',
                'dev/arandu/tribes/politics/JurisdictionPolicy.class',
                'dev/arandu/tribes/politics/ConstructionProtectionPolicy.class',
                'dev/arandu/tribes/ConstructionWorldGuard.class',
                'dev/arandu/tribes/politics/CulturalDialogueCatalog.class',
                'dev/arandu/tribes/politics/CivicProfessionAlignment.class',
                'dev/arandu/tribes/politics/KingdomsCivicActionBridge.class',
                'dev/arandu/tribes/politics/NativeDialogueResourceProbe.class',
                'dev/arandu/tribes/politics/SeapostReconciler.class',
                'dev/arandu/tribes/politics/CommunityLedger.class',
                'dev/arandu/tribes/politics/CivicDevelopment.class',
                'dev/arandu/tribes/politics/CivicDevelopment$Design.class',
                'dev/arandu/tribes/politics/WorldDynamics.class',
                'dev/arandu/tribes/politics/WorldDynamics$Pair.class',
                'dev/arandu/tribes/politics/WorldDynamics$Warehouse.class',
                'dev/arandu/tribes/politics/WorldDynamics$BuildSite.class',
                'dev/arandu/tribes/politics/PhysicalBarter.class',
                'dev/arandu/tribes/politics/PhysicalProduction.class',
                'dev/arandu/tribes/politics/PhysicalProduction$Recipe.class',
                'dev/arandu/tribes/PhysicalProductionAdapter.class',
                'dev/arandu/tribes/politics/TradeCorridor.class',
                'dev/arandu/tribes/politics/TradeCorridor$Route.class',
                'dev/arandu/tribes/politics/WorksitePolicy.class',
                'dev/arandu/tribes/politics/FestivalPolicy.class',
                'dev/arandu/tribes/politics/CulturalPropCatalog.class',
                'dev/arandu/tribes/CulturalProps.class',
                'dev/arandu/tribes/CulturalHeadgear.class',
                'dev/arandu/tribes/McaHeadgearBridge.class',
                'dev/arandu/tribes/politics/CulturalHeadgearCatalog.class',
                'dev/arandu/tribes/politics/KingdomsPoliticalOperations.class',
                'dev/arandu/tribes/PhysicalBarterAdapter.class',
                'assets/tribesofmca/lang/pt_br.json','assets/tribesofmca/lang/en_us.json',
            ]
            for entry in mandatory:
                if entry not in names:errors.append('Missing compiled class/resource: '+entry)
            if 'META-INF/mods.toml' in names:
                meta=z.read('META-INF/mods.toml').decode('utf-8',errors='replace')
                if 'modLoader="javafml"' not in meta:errors.append('Not a JavaFML mod')
                if 'modId="tribesofmca"' not in meta:errors.append('Mod ID mismatch')
                if f'version="{VERSION}"' not in meta:errors.append('Version mismatch')
            counts['cultures']=len([n for n in names if re.fullmatch(r'data/tribesofmca/culture/[^/]+\.json',n)])
            counts['village_profiles']=len([n for n in names if re.fullmatch(r'data/tribesofmca/founding_profile/[^/]+\.json',n)])
            counts['outfit_pngs']=len([n for n in names if n.startswith('assets/tribesofmca/skins/clothing/') and n.endswith('.png')])
            if counts['cultures']!=6:errors.append('Expected exactly 6 culture resources')
            if counts['village_profiles']!=6:errors.append('Expected exactly 6 founding profiles')
            if counts['outfit_pngs']!=48:errors.append('Expected exactly 48 outfit PNG files')
            prop_names=('nordic_hall_clasp','guarani_garden_pouch','maya_study_tablet',
                        'hausa_market_satchel','haudenosaunee_council_token','pirates_naval_compass')
            for id in prop_names:
                for path in ('assets/tribesofmca/models/item/'+id+'.json',
                             'assets/tribesofmca/textures/item/'+id+'.png',
                             'data/tribesofmca/recipes/'+id+'.json'):
                    if path not in names:errors.append('Missing cultural 3-D item asset: '+path)
            counts['3d_cultural_props']=sum('assets/tribesofmca/models/item/'+i+'.json' in names for i in prop_names)
            headgear=('nordic_hall_helm','guarani_ceremonial_headband','maya_study_headdress',
                      'hausa_market_turban','haudenosaunee_council_band','pirates_naval_hat')
            for culture, item in zip(('nordic','guarani','maya','hausa','haudenosaunee','pirates'),headgear):
                for resource in ('assets/tribesofmca/models/item/'+item+'.json',
                    'assets/tribesofmca/textures/item/'+item+'.png',
                    'assets/tribesofmca/textures/models/armor/'+culture+'_layer_1.png',
                    'data/tribesofmca/recipes/'+item+'.json'):
                    if resource not in names:errors.append('Missing wearable resource: '+resource)
            counts['headgear_items']=len(headgear)
            counts['armor_textures']=len([n for n in names if n.startswith('assets/tribesofmca/textures/models/armor/') and n.endswith('.png')])
            if counts['armor_textures']!=6:errors.append('Expected exactly six armor layers')
            # 0.9.1: 18 culture-specific prompts must be packaged in both locales.
            cultural_by_locale={}
            for locale in ('pt_br','en_us'):
                language=f'assets/tribesofmca/lang/{locale}.json'
                if language in names:
                    translations=json.loads(z.read(language).decode('utf-8'))
                    ids={k for k,v in translations.items() if k.startswith('message.tribesofmca.cultural.')
                         and isinstance(v,str) and len(v.strip())>3}
                    cultural_by_locale[locale]=ids
                    if len(ids)!=18:errors.append(f'Expected 18 cultural dialogue translations in {locale}; got {len(ids)}')
            if len(cultural_by_locale)==2 and cultural_by_locale['pt_br']!=cultural_by_locale['en_us']:
                errors.append('Cultural dialogue translation key parity mismatch')
            counts['cultural_dialogue_keys']=len(cultural_by_locale.get('pt_br',set()))
            counts['civic_structures']=len([n for n in names if re.fullmatch(r'data/tribesofmca/structures/civic/[^/]+/[^/]+\.nbt',n)])
            if counts['civic_structures']!=18:errors.append('Expected exactly 18 civic NBT templates')
            for tag, expected in [('humanoid_npc',11),('guard',2)]:
                entry=f'data/mcamobcompat/tags/entity_types/{tag}.json'
                if entry not in names:
                    errors.append('Missing optional dwarf entity tag: '+tag)
                    continue
                document=json.loads(z.read(entry))
                values=document.get('values',[])
                if document.get('replace') is not False or len(values)!=expected or not all(
                    isinstance(v,dict) and v.get('required') is False for v in values):
                    errors.append('Invalid optional dwarf tag: '+tag)
                counts['dwarf_'+tag]=len(values)
    except (OSError,BadZipFile) as exc:errors.append('Unreadable JAR: '+str(exc))
report={'version':VERSION,'path':str(args.jar),'passed':not errors,'checks':counts,
        'sha256':hashlib.sha256(args.jar.read_bytes()).hexdigest() if args.jar.is_file() else None,
        'limitations':'Static package gate only; no Forge/MCA runtime, gameplay or multiplayer validation.',
        'errors':errors}
if args.out:
    args.out.parent.mkdir(parents=True,exist_ok=True)
    args.out.write_text(json.dumps(report,ensure_ascii=False,indent=2)+'\n',encoding='utf-8')
print(('PASS' if not errors else 'FAIL')+': '+str(args.jar)+' '+str(counts))
for issue in errors:print(' - '+issue)
sys.exit(1 if errors else 0)
