# 1. Setup

At the end of this guide, Minecraft starts with Aura and your own, still empty, addon.

## What you need

- **IntelliJ IDEA**, a free program for writing mods: <https://www.jetbrains.com/idea/download>. The free version is enough.
- About 5 GB of space, and a computer that runs Minecraft.
- A program for pixel pictures, for later. [Blockbench](https://www.blockbench.net) and [Piskel](https://www.piskelapp.com) are free.

You do not need to install Java or Minecraft for this. IntelliJ and the project get their own.

## Open the project

1. If you are reading this on GitHub, press the green **Code** button on the front page of the template and choose **Download ZIP**.
   Unpack the zip somewhere you will find it again, for example `Documents/mods`. Avoid folders that sync by themselves, such as OneDrive.
   They lock files while you work.
2. In IntelliJ choose **File > Open** and pick the folder with `build.gradle` in it. Choose **Trust Project**.
3. Wait. The bar at the bottom right shows what is going on. The first time takes 5 to 20 minutes, because Minecraft is downloaded and unpacked.

If it says something about a wrong Java version, open **Settings > Build, Execution, Deployment > Build Tools > Gradle**, and next to **Gradle JVM**
choose a version **25**. If there is none, choose **Download JDK** in the same list and take version 25. Then press the reload button in the
**Gradle** panel on the right.

## Give it your own name

Do this before anything else. Every addon needs an **id** that no other mod has. It is in front of everything you make, as in `youraddon:frost_sword`.

- Use only lowercase letters, digits and `_`, for example `frost_powers`.
- Take your time. Once people play with your addon, the id cannot change, or their items are gone.

1. Open the **Gradle** panel on the right (the elephant) and press **Execute Gradle Task**, the button that looks like a small window.
2. Type this on one line, with your own values, and press Enter:

```
gradle renameAddon -PaddonId=frost_powers "-PaddonName=Frost Powers" -Pauthor=yourname
```

3. When it says that it is done, press the reload button in the Gradle panel, and open this page again.

It renames the folders and fills in the name everywhere, also in these guides. From then on, every example in them has your own id in it and can be
copied as it is.

## Start the game

1. At the top right, choose **Client** in the list next to the green arrow, and press the arrow. If the list is empty, press reload in the Gradle panel.
2. Minecraft opens. Under **Mods** you find your addon by its name.
3. Make a new world: **Creative**, with **Allow Commands** on. Use this world for testing.

This is a separate Minecraft. It does not touch your normal worlds.

## How to try a change

| You changed | Do this |
|---|---|
| A file in `data/`: powers, suits, recipes | Press **Build > Build Project** in IntelliJ. In the game, leave the world and open it again |
| A file in `assets/`: pictures, models, names | Press **Build > Build Project**. In the game, press **F3 + T** and wait a moment |
| Java code or `gradle.properties` | Close the game and start it again |

## Keep your work safe

Make copies, or better, use Git. In IntelliJ choose **VCS > Share Project on GitHub**. It saves every version of your project, and you can go back when
something breaks. Leave the box for a private repository on, because the project has the jar of Aura in it.

## Renaming again

The command only works once. Later, change the parts by hand:

- **Only the name that players see:** change `mod_name` in `gradle.properties` and `itemGroup.youraddon` in `en_us.json`. That is always safe.
- **The id:** start again with a fresh copy of the template and copy your files over. Then replace the old id in them with
  **Edit > Find > Replace in Files**.

Next: [2. Your first power](02-first-power.md)
