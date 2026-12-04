# FIXES_064 — Tribes of MCA 0.6.4-alpha.1

## Correções concretas

1. **Identidade cultural de NPCs Fish of Thieves:** o adaptador passa por `CultureIdentityPolicy.resolve`. Apenas NPCs que tenham conjuntamente as tags `tribes_fot_autospawn`, `pmca_seapost` e uma origem válida `pmca_origin_fot_*` podem preservar identidade pirata diante de uma atribuição cultural divergente do Townstead. NPCs comuns seguem a atribuição registrada no Townstead. O mod **não modifica** a cultura armazenada pelo Townstead; o comportamento externo do Townstead requer validação no jogo.
2. **Formato de save de postos marítimos:** `SeapostRegistry.validKey` valida coordenadas como inteiros assinados de 32 bits **e** exige serialização canônica. Chaves com mais de 32 bits, sinal positivo explícito, zeros à esquerda, `-0`, namespace incorreto ou múltiplos `#` são rejeitadas ao carregar, evitando erro posterior na reconciliação. Dados incorretos não são sobrescritos.
3. **Diagnóstico:** `/tribes doctor` (OP 2) verifica consistência do ledger, relatório por cada uma das 6 culturas, total de NPCs, postos, brigas e quantidade de roupas realmente registradas, além da detecção de IDs reais dos mods. **É diagnóstico, não é prova de compatibilidade runtime.**
4. **Robustez de comandos:** `guard()` trata `IllegalStateException` durante validações do ledger e responde com erro, em vez de propagar o problema silenciosamente.
5. **Pipeline:** parser de sintaxe Java 17, testes Java SE, recurso JSON, verificador de JAR e GitHub Actions atualizados para 0.6.4. A workflow verifica a presença de `CultureIdentityPolicy.class` e `ReleaseDoctor.class` no JAR compilado.

## Testes executados

- 24 suítes standalone Java 17 aprovadas, 3 novas: `CultureIdentityPolicyTest` (30 verificações), `SeapostKeyBoundsTest` (33 verificações) e `ReleaseDoctorTest` (16 verificações).
- Total **1.275 verificações** (1.196 anteriores + 79 novas); 43 arquivos Java passam em análise sintática; 6 culturas, 6 perfis e 48 imagens validados.
- APIs MCA/Townstead e Kingdoms passaram na inspeção estática com os JARs fornecidos.
- **NÃO** foi executado ForgeGradle nem QA real de cliente/servidor.

## Fora de escopo / ainda aberto

- ForgeGradle `clean check build`, reobfuscação e JAR JavaFML validado (Maven não acessível por DNS).
- UI nativa de MCA Conversations (1.8.0). `ConversationsEvents` registra eventos internos, mas não foi identificada API pública estável de callbacks para efeitos do ledger. O menu `/tribes social menu` continua separado.
- Política de Kingdoms/Capitals sem API de escrita aprovada; atualmente Kingdoms é somente leitura.
- Testar IA, clientes, servidor dedicado, multiplayer, saves reais, renderização, economia/profissões e características culturais específicas.
