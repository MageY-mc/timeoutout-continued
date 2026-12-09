# Changelog

## 1.2.0+26.3
- Unofficial community continuation ported to **Minecraft 26.3** (Java 25, unobfuscated).
- Added **NeoForge 26.3** support alongside **Fabric 26.3** (standalone—no Fabric API required!).
- Replaced fragile `@Redirect` in `ServerLoginPacketListenerImpl` with a conflict-free `@ModifyConstant` on the vanilla 600-tick login timeout.
- Added safe parent directory creation and value validation when loading `config/timeoutout.json`.
