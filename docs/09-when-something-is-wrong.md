# 9. When something is wrong

## Read the log

Nearly every mistake is written in the log, with the name of the file. It is in the **Run** panel at the bottom of IntelliJ while the game runs, and in `run/logs/latest.log`
afterwards. Click in the panel, press **Ctrl + F** and search for the id of your addon, or for `ERROR`.

A long error has the useful part in its first lines, or after the last `Caused by`.

## Setup

| What you see | What to do |
|---|---|
| `Unsupported class file major version`, or something about Java 17, 21 or 25 | In **Settings > Build, Execution, Deployment > Build Tools > Gradle**, set **Gradle JVM** to a version 25 |
| `Could not resolve`, `Could not GET` or `Read timed out` | A download failed. Check your internet and press the reload button in the Gradle panel. A VPN or a school network can block it |
| `AccessDeniedException` or `Unable to delete` | The game is still running, or OneDrive or a virus scanner holds the file. Close the game, or move the project |
| No **Client** next to the green arrow | Press the reload button in the Gradle panel, and wait until the bar at the bottom right is gone |
| `Missing or unsupported mandatory dependencies` | The jar of Aura or Curios in `libs/` does not fit `gradle.properties`. See [guide 10](10-share-and-update.md#a-newer-aura) |
| Red words everywhere in the Java files | The import is not finished, or it failed. Press the reload button in the Gradle panel and read what it says |

## Building

| What you see | What to do |
|---|---|
| `cannot find symbol` | A missing import: click on the red word and press **Alt + Enter**. Or a typing mistake |
| `';' expected` | Look at the end of the line **above** the one it names |
| `class X is public, should be declared in a file named X.java` | The file and the class need the same name, capital letters included |

## The world does not open

One of the files in `data/youraddon/aura/` has a mistake. The game asks whether to open the world in safe mode. Choose **Back to title screen**, not safe mode. Then search the log for
`Failed to parse` or for `Registry loading errors`. Behind the name of the file it says what is wrong:

| It says | What it means |
|---|---|
| `Unterminated object`, `Expected name`, `Use JsonReader.setLenient` | A comma is missing or there is one too many, or a bracket is not closed. IntelliJ shows it in red |
| `No key damage in MapLike` | The setting `damage` is missing |
| `Unknown registry key in ...: youraddon:something` | There is nothing with this id. A typing mistake, or the Java for it is not registered |
| `Unknown element name: ...` | A word is not one of the possible ones, for example in `activation` or `mode` |
| `Value 5000 outside of range` | The number is too large or too small |
| `Expected a colour like #46C8FF` | A colour is `#` and six digits or letters from A to F |
| `Ability x requires an unknown skill` | The name in `requires` has to be the `id` of a skill in the same power |

Always look at the first error, because the others often follow from it.

## In the game

| What you see | What to do |
|---|---|
| My change does not show | **Build > Build Project** first. Then open the world again for `data`, **F3 + T** for `assets`, and start the game again for Java |
| `power.youraddon.frost` instead of a name | That line is missing in `en_us.json`, or it is spelled in another way |
| **All** names are missing | `en_us.json` has a mistake, often a comma. Search the log for `en_us` |
| Pink and black item | Compare five things letter by letter: the id in Java, `items/<id>.json`, `models/item/<id>.json`, the `layer0` in it, and the PNG in `textures/item/` |
| Pink and black suit, or none at all | `equipment/<name>.json` needs the name that you gave to `AddonSuits.add`, and the PNGs go in `textures/entity/equipment/humanoid` and `humanoid_leggings` |
| The powers screen shows a pink and black icon | An icon `youraddon:gui/ability/x` is the file `textures/gui/ability/x.png`. The JSON has no `textures/` and no `.png` |
| **H** does nothing | All four pieces have to be with you, and `suit/<name>.json` has to name exactly these items. Without `"anywhere": true` you need a Suit Platform with power |
| The suit is on but has no abilities | The power's `kind` has to be `gear`, and `power` in the suit has to name it |
| `/aura power add` says that it comes from something you wear | Powers with the kind `gear` or `item` cannot be given. Put the suit or item on |
| `/aura power add` says no in another way | You already have a power of the same `group`, or as many as the server allows. Remove the old one first |
| An ability does nothing | Not enough energy, still cooling down, or its skill is missing. The **K** screen shows it |
| A recipe does not work | Search the log for `Parsing error loading recipe`. For JEI, open the world again |
| A sound is missing | It needs an entry in `sounds.json` **and** a line in `AddonSounds.java`. The file has to be OGG Vorbis |
| A server crashes with `invalid dist DEDICATED_SERVER` | Something outside of `AddonClient` uses a class of the client. Move it there |

## Find the mistake by halves

If nothing helps, take half of what you added out again and try. If it works, the mistake is in the half that you took out. Go on like this, and even a big mistake is found in a few
steps. With Git you can also go back to the last version that worked and compare.
