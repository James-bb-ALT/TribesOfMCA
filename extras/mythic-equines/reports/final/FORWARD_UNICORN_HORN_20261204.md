# Forward unicorn horn, 0.1.3-local

The previous in-game lateral view showed the horn tip behind the base in the
live Icy idle pose. Increased the head-local forward rake from 27° to 49°.
The same horn segments and forehead anchor now point toward the muzzle in
the new side and three-quarter captures. Pegasus geometry is unchanged.

- Reobfuscated Forge 47.4.28 JAR built on Temurin 17 with Gradle 8.14.
- The packaged JAR loaded in isolated Forge with Icy 2.1.8, GeckoLib 4.8.6 and
  Caverns & Chasms 2.1.3. The tagged adult Arabian had the horn item, with no
  horse armor so the silhouette was visible. Client exited with code 0.
- The copper armor rod had zero volume contacts across 77 diagnostic samples.
  The intentional root/head contact remains in the other Small gear checks.
  See [the geometric audit](../rigging/FORWARD_HORN_EQUIPMENT_20261204.json).
- This revision was not relaunched in the full Optimized FPS profile.

JAR SHA-256: `fcec742eaf5326dca28910028bc4d1f8cabb01cf9f8f263eb59998a599db4649`
Runtime log SHA-256: `98de03897a3728747d97756fb31d1834cbac29929764b1906f89132a0fb0f5fe`

Local framebuffer capture hashes:

- `renders/unicorn_forward_20261204/unicorn_side.png` — `4e8d7800ae7d926710ccb01bacefde625c37d9a50d29bffbcd66e153d1587141`
- `renders/unicorn_forward_20261204/unicorn_front.png` — `1a357fef0db27b4cede55fd03a1cc04b24bc7b59784bec0a870020ec67cad6a8`
