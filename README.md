# Mocap Plus - Emotecraft

Makes [Emotecraft](https://modrinth.com/plugin/emotecraft) emotes show up in mocap recordings. Custom emotes work too.

Needs [Mocap Plus](https://github.com/vowless-dev/mc-mocap-mod). Might also work with the original [Motion Capture](https://modrinth.com/mod/motion-capture) 1.4-alpha-10. Only needed on the server.

Fork of the [compatibility layer](https://github.com/mt1006/mc-mocap-ec-comp) by mt1006 and LOUDO. Don't install both.

![](https://raw.githubusercontent.com/mt1006/mc-mocap-ec-comp/_common/screenshots/example1.png)

## Building

Put the Mocap Plus, Emotecraft and Player Animation Library jars in `libs/fabric` and `libs/neoforge` and run `gradlew build`. Each Minecraft version is on its own branch. You also need `services-*.jar` (it's inside the Player Animation Library jar) in `libs/nested`.
