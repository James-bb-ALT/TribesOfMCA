# Tribes of MCA 0.4.0-alpha.1 — Forge 1.20.1

**Entrega: código-fonte para build ForgeGradle 6 (Java 17), não JAR validado.**

Compatibilidade de referência: Forge >=47.3.0, MCA Reborn 7.7.1-beta.5, Townstead 0.8.0; Fish of Thieves Forge 1.20.1 **opcional**.

## Escopo integrado

- 6 culturas: nórdica, Guarani Mbya, maia, Hausa, Haudenosaunee e pirata; 6 perfis de fundação, 48 roupas PNG (10 antigas + 38 piratas), recursos preservados.
- Núcleo de política/tripulações: capitão jogador ou NPC, imediato, contramestre, guarda, recrutamento, eleição, sucessão, motim, ressentimento, brigas não letais (piso de 25%), rumores, diplomacia bilateral e relações MCA via leitura refletida de hearts.
- Tripulações automáticas por vila MCA real e por tags explícitas de origem `pmca_origin_*`, sem fundir navios de origens distintas.
- **Novo 0.4.0**: integração automática, opcional, com a **estrutura real `fishofthieves:seapost`** do Fish of Thieves. Detecta comerciantes vanilla originais, cria até quatro piratas MCA sem apagar aqueles comerciantes, atribui uma crew NPC e registra geração única por estrutura/dimensão em arquivo próprio.
- `SeapostRegistry`: configurável (enable/disable), persistente, arquivo independente, salva atomicamente com backup, falha fechada em dados inválidos. Quatro MCA são um conjunto limitado; mortes não levam a respawn automático.
- `/tribes seapost status|enable|disable|scan` (últimos três OP). `scan` exige estar na estrutura real. Inclui comandos anteriores `/tribes ship inspect`, `/tribes ship register <id>`, `/tribes captain claim`, `/tribes diplomacy ...`.
- CI GitHub Actions (`.github/workflows/forge-1201-build.yml`) com 9 suítes, `clean check build`, inspeção do JAR e publicação condicional de artefato.

## Validação comprovada (offline)

**308/308 verificações Java 17 aprovadas em 9 suítes**: 29+29+26+19+50+12+32+53+58. `Verificar-Recursos.py` confirma 6 culturas, 6 perfis, 48 PNGs e JSON válido; `Verificar-APIs-MCA-Townstead.py` validou 8 classes contra JARs MCA/Townstead reais.

Não foi possível rodar ForgeGradle neste executor (DNS para Maven Forge indisponível). **Nenhuma função de runtime foi validada no Minecraft.** Não instalar pastas ou .class isoladas em `mods/`. Build JavaFML somente após compilar `reobfJar`.

## Compilar o JAR

**Windows:** a partir da raiz extraída, com JDK 17 e acesso à internet:

```powershell
powershell -ExecutionPolicy Bypass -File .\Compilar-TribesOfMCA-Forge1201.ps1
```

**CI:** publicar projeto (raiz com `build.gradle`) no GitHub e rodar Actions → Compile Tribes of MCA. Somente um build íntegro gera artefato JAR. Nunca chamar um JAR de dados `lowcodefml` de versão completa.

**Para o Codex:** comece por [`CODEX.md`](CODEX.md), com passos para resolver APIs, compilar e efetuar smoke tests. Contrato do Fish of Thieves e casos de teste em [`FISH_OF_THIEVES_1201.md`](FISH_OF_THIEVES_1201.md); matriz pendente em [`PORTING_BACKLOG.md`](PORTING_BACKLOG.md). Documentação de versões anteriores arquivada em `docs/legacy-031/`.
