#!/usr/bin/env python3
"""Check the optional MCA Conversations 1.8.0 binary API without loading Minecraft.

This script validates only the public method contract used by the mod's
fail-closed coexistence guard. It is NOT a Forge runtime or UI test.
"""
from pathlib import Path
from zipfile import ZipFile
import argparse
import re
import subprocess
import sys

parser = argparse.ArgumentParser()
parser.add_argument('--jar', type=Path, default=None,
                    help='Path to actual mcaconversations-1.8.0.jar')
parser.add_argument('--require', action='store_true',
                    help='Fail if no JAR is provided')
a = parser.parse_args()
if a.jar is None:
    if a.require:
        sys.exit('FAIL: --jar is mandatory when --require is enabled')
    print('SKIP: optional MCA Conversations JAR not provided. Use --jar to inspect exact API.')
    sys.exit(0)
if not a.jar.is_file():
    sys.exit('FAIL: MCA Conversations JAR not found: ' + str(a.jar))
with ZipFile(a.jar) as z:
    if z.testzip() is not None:
        sys.exit('FAIL: CRC error in Conversations JAR')
    metadata = z.read('META-INF/mods.toml').decode('utf-8')
    if 'modId="mcaconversations"' not in metadata:
        sys.exit('FAIL: not an MCA Conversations JAR')
    if not re.search(r'(?m)^version="1\.8\.0"', metadata):
        sys.exit('FAIL: only MCA Conversations 1.8.0 is binary-verified here')
    binary = 'dev/otectus/mcaconversations/conversation/ConversationSessions.class'
    if binary not in z.namelist():
        sys.exit('FAIL: ConversationSessions.class missing')
result = subprocess.run(['javap', '-classpath', str(a.jar), '-public',
    'dev.otectus.mcaconversations.conversation.ConversationSessions'],
    check=True, capture_output=True, text=True)
required = ['public static boolean hasSessionWith(java.util.UUID);',
    'public static java.util.Optional<dev.otectus.mcaconversations.conversation.ConversationSession> raw(java.util.UUID);']
for signature in required:
    if signature not in result.stdout:
        sys.exit('FAIL: native session API changed or inaccessible: '+signature)
classes={
    'dev.otectus.mcaconversations.conversation.ConversationSession':
        ['playerId()', 'villagerId()', 'submissionSeq()', 'substantiveReplies()', 'handle()', 'lastOutcome()'],
    'dev.otectus.mcaconversations.conversation.ConversationHandle': ['sessionId()'],
}
for class_name,methods in classes.items():
    info=subprocess.run(['javap','-classpath',str(a.jar),'-public',class_name],
        check=True,capture_output=True,text=True)
    for method in methods:
        if method not in info.stdout:
            sys.exit('FAIL: native Conversations ABI mismatch: '+class_name+'.'+method)
print('PASS: MCA Conversations 1.8.0 session guard + read-only outcome ABI ('+str(2+sum(map(len,classes.values())))+' methods)')
print('NOTE: binary signature only; in-game sessions and custom UI remain untested.')
