# Babric/StationAPI integration excerpts

These source excerpts come from an unofficial private compatibility project
for classic Aether in Minecraft Beta 1.7.3. **This is not a standalone,
buildable or installable mod.**

The examples cover StationAPI dimension registration, chunk lighting after
cache insertion, save-path access, screen lifecycle Mixins, and client/common
particle boundaries. Read them as reference code; some examples refer to
classes from the unpublished port.

Original Aether gameplay code, translated gameplay implementations, artwork,
music, modified Minecraft files, and binary dependencies are not included.
The [original Aether 1.02 release](https://modrinth.com/mod/aether/version/b1.7.3-1.02)
is a separate ModLoader release, not a drop-in build input for these excerpts.
The [Aether Team license information](https://github.com/The-Aether-Team/The-Aether-Archived#-license-information)
describes the upstream rights. This repository is not affiliated with Mojang
or The Aether Team.

## License

The included integration excerpts and documentation are licensed under the
[MIT License](LICENSE). It does not apply to Aether, Minecraft, or StationAPI.
