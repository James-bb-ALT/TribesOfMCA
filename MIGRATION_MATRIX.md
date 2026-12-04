# Migração 0.5 → 0.6 (sem quebrar saves)

| Subsystem | 0.5 | 0.6 | Compatibilidade |
|---|---|---|---|
| Townstead cultures | 6 JSONs | 6 JSONs iguais | byte-for-byte |
| MCA village auto community | pirates only | 6 culturas | legacy pirate origin/id mantidos |
| FOT ships & seapost | pirates | pirates | mesma implementação |
| Captain/guard/order/mutiny | comandos pirata | comandos seis culturas | ledger existente sem alteração de schema |
| Social interactions | `talk()` rejeitava 5 culturas | 6 culturas; diálogo neutro + pirata | bonds antigos intactos |
| Recruitment | pirates only | same-culture six | intertribal não recruta sem consentimento |
| Intercommunity diplomacy | bilateral | contato cultural bilateral adicional | relations schema 1 inalterado |
| MCA Kingdoms | não ligado | consulta read-only opcional | governo/territórios não alterados |
| MCA Capitals | separado | separado | nenhuma mutação cruzada |
| Resource files | 6 perfis, 48 PNG | preservados | apenas metadados/idiomas atualizados |

**Pendente:** compilação Forge e smoke tests reais. O esquema de propriedades continua `1` e os nomes do arquivo de save não mudaram.


## Atualização corretiva 0.6.1

A entrega 0.6.1 aplica as correções de `AUDIT_FIXES_061.md` e os critérios de `SMOKE_TESTS_061.md`. O que foi verificado offline consta em `QA-STATUS.md`; não confundir contratos por `javap` com comportamento in-game.
