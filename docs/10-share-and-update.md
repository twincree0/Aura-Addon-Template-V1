# 10. Sharing and updating

## Make the jar

1. Raise `mod_version` in `gradle.properties`, for example from `0.1.0` to `0.2.0`.
2. Run `gradle build` (**Gradle** panel, **Execute Gradle Task**).
3. The jar is in `build/libs`, for example `youraddon-0.2.0.jar`.

Try the jar once in a normal Minecraft before you share it. Things sometimes work in IntelliJ and not in the jar, for example when capital letters in a file name are wrong.

## What players need

Tell people to put these in their `mods` folder:

- **NeoForge** for Minecraft 26.2, version 26.2.0.95 or newer
- **Aura** for 26.2, the version in your `gradle.properties` or newer
- **Curios** for 26.2, version 16.0.1 or newer: <https://www.curseforge.com/minecraft/mc-mods/curios>
- your jar

Your jar has only your addon in it. Do not pack Aura into it. Link to the place where you got Aura instead.

`mod_license` in `gradle.properties` says what others may do with your addon. `All Rights Reserved` means nothing without asking you. `MIT` lets everybody use and change it.

## Test with friends

- **Same Wi-Fi:** open your world, press **Esc > Open to LAN**. Everybody needs the same jars.
- **A server on your computer:** run `gradle runServer`. The first time it stops at once: open `run/server/eula.txt`, read the text behind the link, and write `eula=true` if you agree. In
  `run/server/server.properties`, set `online-mode=false`, because the test game has no real account. Then start it again, start the client, and join `localhost`.
- **Two players on your computer:** with the server running, run `gradle runClient -Pplayer=Ann` and `gradle runClient -Pplayer=Ben`.

Always test on a server once before you share. That is where mistakes with client classes show up.

## Between versions

- **Never rename or remove an id** that people already have: items, powers, skills, suits. Their things would be gone. Names in `en_us.json` can always change.
- New items, powers and skills are always safe to add.

## A newer Aura

1. Get the template for the new version of Aura.
2. From its `libs/` folder, copy everything into yours, and delete the old Aura jar.
3. In your `gradle.properties`, change `aura_version`, and `neo_version` and `curios_version` too if they are different in the new template.
4. Press the reload button in the Gradle panel, start the game, and read the log.

An addon made with this template is only for Minecraft 26.2. Aura for 1.21.1 is a different version of the mod.

Back to [the overview](../README.md)
