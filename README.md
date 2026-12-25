# Mocap Plus - Emotecraft

Makes [Mocap Plus](https://github.com/vowless-dev/mc-mocap-mod) (or [Motion Capture](https://modrinth.com/mod/motion-capture)) record emotes of [Emotecraft](https://modrinth.com/plugin/emotecraft) and play them for actors.

Has to be installed on the server, together with both mods. Emotes that only the recorded player has are saved in the recording.

It is based on the [compatibility layer](https://github.com/mt1006/mc-mocap-ec-comp) by mt1006 and LOUDO, which supports Minecraft 1.21 - 1.21.11. Recordings made with it work here too. Don't install both.

To build it, put Mocap Plus, Emotecraft and Player Animation Library in `libs/fabric` and `libs/neoforge`, and `services-*.jar` from inside of Player Animation Library in `libs/nested`. Then run `gradlew build`.

## Example

![](https://raw.githubusercontent.com/mt1006/mc-mocap-ec-comp/_common/screenshots/example1.png)
