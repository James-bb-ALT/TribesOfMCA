# Icy asset/source paths

Installed JAR: `F:\Downloads\TribesOfMCA-0.7.0-alpha.1-Fontes-Completas-Forge1201\extras\mythic-equines\local_development\forge_harness\libs\icys-better-horses-2.1.8-forge-1.20.1.jar`  
SHA-256: `EB7BDBF9B9C053F26A5ECF5086A4ACA27818CE82EE3F350E4FFCED02A611ED4F`  
Version metadata: `2.1.8`, Minecraft `1.20.1`, Forge `[47,)`, GeckoLib `4.7.2+`.

Body geometry is generated in Java, not stored as a horse `.geo.json` in the JAR:

- Arabian: `icy/betterhorses/net/client/render/SmallHorseGeometry.java`; renderer registration in `IcysBetterHorsesClient.java` maps `ARABIAN_HORSE` to `SmallHorseRenderer`.
- Andalusian: `icy/betterhorses/net/client/render/MediumHorseGeometry.java`; registration maps `ANDALUSIAN_HORSE` to `MediumHorseRenderer`.
- Body rig consumer: `icy/betterhorses/net/client/render/BhHorseModel.java` (`body`, `neck2`, `head2`, `snout2`, `left_ear2`, `right_ear2`, `mane2`, `mane3`, `tail2`, plus four leg roots).
- GeckoLib stabilizer reference: `assets/icys-better-horses/geo/st.geo.json` and `assets/icys-better-horses/animations/st.animation.json`.

The source checkout used for read-only analysis is at `F:\Downloads\TribesOfMCA-0.7.0-alpha.1-Fontes-Completas-Forge1201\extras\mythic-equines\local_development\icy-source` (commit `6a960baf60a6da3250bca3639932291242239bb3`). Body `.bbmodel` source files are absent from this checkout; the Java geometry says it was generated from Blockbench but the claimed source model was not found.

Do not redistribute any composite model containing Icy geometry. See `LICENSE_ICYS_BML.txt` in this project and the embedded license in the JAR.
