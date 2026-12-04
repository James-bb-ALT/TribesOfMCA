# Experimental native dialogue data for MCA Conversations 1.8.0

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
