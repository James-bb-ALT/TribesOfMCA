# Tribes of MCA — 1.0.0-rc.1 — status dos gates

| Verificação | Estado | Evidência / limitação |
|---|---|---|
| Núcleo Java 17 | **PASS** | 48 suítes pelo `Testar-Nucleo-Multitribo.py`, incluindo duas novas suítes |
| Catálogo vestível das seis culturas | **PASS isolado** | `CulturalHeadgearCatalogTest`; seis IDs, permissões e slots |
| Reino/Regência/eleições | **PASS isolado** | `KingdomsPoliticalOperationsTest`; permissões e recibos externos simulados, sem JVM Forge |
| MCA Kingdoms 0.3.0 assinatura | **PASS estático** | `Verificar-APIs-Kingdoms.py` sobre JAR fornecido; API regência/eleição conferida |
| MCA Capitals 1.3.7 assinatura | **PASS estático** | Métodos de leitura pública; nenhum setter testado |
| Diálogos extras 1.8.0 | **PASS estático** | Seis questões e 18 respostas no addon opcional; **GUI nativa NÃO implementada** |
| Cultura/roupas/NBT | **PASS estático** | Seis culturas/perfis, 48 roupas, 18 templates; recursos já existentes preservados |
| Seis itens cosméticos + seis armaduras | **PASS estático** | 12 receitas, 12 modelos de item, texturas/ícones, PT/EN |
| Sintaxe Java 17 | **PASS parser** | Inclui fontes da RC; não equivale a análise de tipos Forge |
| JAR Forge 47.3.0 reobfuscado | **NOT_RUN / BLOCKED** | Wrapper Gradle sem distribuição disponível por DNS no ambiente, sem build Forge |
| Gameplay/cliente/servidor/multiplayer/TPS | **NOT_RUN** | QA final não executado conforme pedido do usuário |
| Permissões reais de FTB Chunks/OPAC | **NÃO IMPLEMENTADO** | Ações são negadas com esses provedores instalados, fail closed |
| MCA Conversations nativo na GUI | **NÃO IMPLEMENTADO** | Conteúdo experimental não ligado ao menu do outro mod |
| Política/Capitals completa | **PARCIAL** | Kingdoms opera métodos públicos; Capitals continua somente leitura |
| Tricórnio/modelos 3D personalizados | **PARCIAL** | Vestível com geometria vanilla e texturas culturais, sem mesh exclusivo |

Status: **fonte 1.0.0-rc.1 em preparação para compilação**, não release estável. Não apresentar código com testes de domínio como mod executado em jogo.
