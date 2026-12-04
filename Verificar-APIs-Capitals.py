#!/usr/bin/env python3
"""Verify actual public getter ABI of MCA Capitals 1.3.7 JAR (NO runtime claims)."""
import argparse
import subprocess
import zipfile
p=argparse.ArgumentParser()
p.add_argument('--capitals',required=True)
a=p.parse_args()
classes={
    'com/majesttyx/mcacapitals/capital/CapitalManager.class':[
        'getCapitalForResident(java.util.UUID)',
        'getCapitalBySovereign(java.util.UUID)'],
    'com/majesttyx/mcacapitals/capital/CapitalRecord.class':[
        'getCapitalId()', 'getVillageId()', 'getVillageDimensionId()',
        'getSovereign()', 'getHeir()', 'getPlayerSovereignId()',
        'isPlayerSovereign()', 'isMonarchyRejected()',
        'isRoyalCharterIssued()', 'getState()'],
}
with zipfile.ZipFile(a.capitals) as z:
    assert z.testzip() is None,'Corrupted MCA Capitals JAR'
    for classfile,methods in classes.items():
        assert classfile in z.namelist(),classfile+' missing'
        name=classfile.removesuffix('.class').replace('/','.')
        javap=subprocess.run(['javap','-classpath',a.capitals,'-public',name],
            capture_output=True,text=True,check=True)
        for method in methods:
            assert method in javap.stdout,f'{name}: missing public signature {method}'
print('PASS: MCA Capitals public read-only ABI signatures (JAR inspected, NOT in-game validated)')
