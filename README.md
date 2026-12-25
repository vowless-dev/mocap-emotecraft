# Mocap Plus - Emotecraft

Lets you record [Emotecraft](https://modrinth.com/plugin/emotecraft) emotes, including your own custom ones.

Made for [Mocap Plus](https://github.com/vowless-dev/mc-mocap-mod), the original [Motion Capture](https://modrinth.com/mod/motion-capture) (1.4-alpha-10) should work too. Goes on the server, or just in your mods folder for singleplayer.

This is a fork of the [compatibility layer](https://github.com/mt1006/mc-mocap-ec-comp) by mt1006 and LOUDO with 26.x support and custom emotes. Use one or the other, not both. Recordings from theirs work here.

![](https://raw.githubusercontent.com/mt1006/mc-mocap-ec-comp/_common/screenshots/example1.png)

## Building

Put the Mocap Plus, Emotecraft and Player Animation Library jars in `libs/fabric` and `libs/neoforge` and run `gradlew build`. Each Minecraft version is on its own branch. You also need `services-*.jar` (it's inside the Player Animation Library jar) in `libs/nested`.
