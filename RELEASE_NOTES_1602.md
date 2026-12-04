# Tribes of MCA 16.0.2 — Forge 1.20.1

Esta versão corrige o crash de inicialização causado por `StructureProtectionMixin` não encontrar os métodos da estrutura no runtime Forge 1.20.1.

Build `jar` com Java 17: aprovado. O JAR 16.0.2 foi instalado localmente no perfil Modrinth `Optimized fps`. O perfil tinha o mod Towns and Towers desativado enquanto um datapack global ainda registrava duas estruturas dele; essa referência local foi removida e o arquivo original foi guardado em `F:\Minecraft-Performance-Lab\backups\Optimized_fps_original\moonlight-global-datapacks\...`.

Validação local: o jogo abriu, a criação do mundo passou do carregamento dos registros e entrou em singleplayer sem repetir o crash. O jogo ficou aberto no mundo de teste. Nenhuma versão foi publicada no Modrinth.
