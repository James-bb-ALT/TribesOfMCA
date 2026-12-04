#!/usr/bin/env python3
"""Read-only Kingdoms 0.3.0 contract verifier; never loads or mutates the mod."""
import argparse,zipfile,subprocess,sys
p=argparse.ArgumentParser();p.add_argument('--kingdoms',required=True);args=p.parse_args()
classes={
'dev/otectus/mcakingdoms/api/McaKingdomsApi.class':['get('],
'dev/otectus/mcakingdoms/api/KingdomsService.class':['getResidence(', 'getCivicIdentity('],
'dev/otectus/mcakingdoms/api/CivicIdentityView.class':['originSettlement()', 'originKingdom()', 'residenceSettlement()', 'residenceKingdom()', 'source()'],
'dev/otectus/mcakingdoms/api/SettlementView.class':['id()','kingdomId()','displayName()'],
'dev/otectus/mcakingdoms/api/civic/CivicNetworkApi.class':['speakerContext(', 'requestIntroduction(', 'requestCommissions('],
'dev/otectus/mcakingdoms/api/civic/CivicContactContext.class':['servicesAvailable()', 'introductionQualified()', 'commissionQualified()', 'organization()', 'role()'],
'dev/otectus/mcakingdoms/api/civic/CivicActionResult.class':['success()', 'reason()'],
'dev/otectus/mcakingdoms/api/politics/KingdomsPoliticsApi.class':['get('],
'dev/otectus/mcakingdoms/api/politics/PoliticalService.class':['revision()', 'appointRegent(', 'endRegency(', 'openElection(', 'castBallot(', 'closeElection('],
'dev/otectus/mcakingdoms/api/politics/Politics$Result.class':['success()', 'revision()', 'message()']}
with zipfile.ZipFile(args.kingdoms) as z:
    names=set(z.namelist())
    assert z.testzip() is None
    for name,methods in classes.items():
        assert name in names, name
        klass=name.removesuffix('.class').replace('/','.')
        result=subprocess.run(['javap','-classpath',args.kingdoms,'-public',klass],text=True,capture_output=True,check=True)
        for method in methods:assert method in result.stdout,(klass,method)
print('PASS: MCA Kingdoms API read-only + user-initiated civic action signatures (static, NOT runtime QA)')
