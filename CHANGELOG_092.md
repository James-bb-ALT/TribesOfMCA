# 0.9.2-alpha.1

- Política de proteção de estruturas e inventários: detecção conservadora de mods de claims sem bridge de permissões, bloqueio fail-closed.
- Preflight unificado para preview, registro de site, construção manual e automática; validação da fronteira do mundo, faixa de 64 blocos do spawn, chunks carregados, fundação sólida, volume vazio e dimensões NBT.
- Comércio físico manual e autônomo também não modifica barris em servidores com mods de claims conhecidos e sem autorização verificada.
- `/tribes doctor` exibe IDs de claims detectados e a restrição correspondente.
- Protótipo **não instalado** de seis diálogos MCA Conversations nativos (18 respostas) e respectivas traduções; verificador próprio contra JAR real 1.8.0, sem sobrescrever diálogos do mod.
- 39 suítes Java 17 PASS; `ConstructionProtectionPolicyTest` adiciona 99 assertions; parser 73 arquivos Java; seis culturas, 48 roupas, 18 templates NBT preservados.
- ForgeGradle/JAR 0.9.2 e testes de cliente/servidor continuam bloqueados/não executados no ambiente local. GUI MCA Conversations e governança mutável externa não são consideradas completas.
