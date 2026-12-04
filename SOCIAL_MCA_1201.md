# MCA social integration — updated for Tribes 0.6.0

The original 0.5.0 social mechanics were implemented exclusively for pirates.
In 0.6.0, `CommunityLedger.talk` and `/tribes social ...` apply to all 6 cultures.
Pirates keep maritime-specific `message.tribesofmca.social.pirates.*` strings;
other cultures use neutral `message.tribesofmca.social.*` translations in pt_br/en_us.

Relationships and hearts are **read** from MCA 7.7.1-beta.5, never fabricated.
The native MCA Conversations GUI is **not yet integrated**; these are command-driven actions.
`CULTURAL_PARITY_AUDIT.md` provides the matrix and test coverage.


## Atualização corretiva 0.6.1

A entrega 0.6.1 aplica as correções de `AUDIT_FIXES_061.md` e os critérios de `SMOKE_TESTS_061.md`. O que foi verificado offline consta em `QA-STATUS.md`; não confundir contratos por `javap` com comportamento in-game.
