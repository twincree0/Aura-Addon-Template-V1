# Your Addon

An addon for [Aura](docs/reference.md), the superpower mod, for **Minecraft 26.2** with **NeoForge**.

This project starts out as a blank template. It has everything set up and nothing in it: no powers, no suits, no items. You add those, one
guide at a time, and most of it is done without writing any code.

## Start here

1. Follow [1. Setup](docs/01-setup.md). You need about half an hour, most of it spent waiting for downloads.
2. Then make [your first power](docs/02-first-power.md). It is one text file.

## The guides

| Guide | What you make | Java? |
|---|---|---|
| [1. Setup](docs/01-setup.md) | The project runs on your computer, with your own name on it | No |
| [2. Your first power](docs/02-first-power.md) | A power with abilities, keys and a skill tree | No |
| [3. Your first item](docs/03-first-item.md) | An item with a picture and recipes | One line |
| [4. Your first suit](docs/04-first-suit.md) | A suit with its own power, paint, a blueprint and a module | A few lines |
| [5. Genes](docs/05-genes.md) | A way to get your power in survival, from the DNA of creatures | No |
| [6. Guidebook and achievements](docs/06-guidebook-and-achievements.md) | A book that explains your addon | No |
| [7. New abilities in Java](docs/07-java-abilities.md) | Abilities that Aura does not have | Yes |
| [8. Looks and sounds](docs/08-looks-and-sounds.md) | Keys, effects, animations, sounds, helmet displays, suit-up styles | Yes |
| [9. When something is wrong](docs/09-when-something-is-wrong.md) | Look here first when it does not work | |
| [10. Sharing and updating](docs/10-share-and-update.md) | The jar that others can play with, and newer versions of Aura | No |

[The reference](docs/reference.md) lists every setting of every kind of file. The guides show one good way, and the reference shows all of them.

Do 1 and 2 first. After that you can pick what you like, but 4 builds on 3.

## Where things are

| Place | What is there |
|---|---|
| `gradle.properties` | The name, id and version of your addon |
| `src/main/java/com/example/youraddon/` | The Java code. The places for your own lines are marked |
| `src/main/resources/data/youraddon/` | What things **do**: powers, suits, recipes |
| `src/main/resources/assets/youraddon/` | What things **look like**: pictures, models, names, sounds |
| `docs/starters/` | Pictures to copy and paint over |
| `libs/` | Aura and Curios, which your addon runs with |
| `run/` | The worlds and settings of your test game. It appears when you first start it |

## Commands

Press **Execute Gradle Task** in the **Gradle** panel of IntelliJ and type one of these:

| Command | What it does |
|---|---|
| `gradle runClient` | Starts Minecraft with Aura and your addon, like the green arrow |
| `gradle runServer` | Starts a server with them |
| `gradle build` | Makes the jar of your addon, in `build/libs` |

If you have Java 25 installed, the Terminal works too: `.\gradlew build` on Windows, `./gradlew build` on a Mac or Linux.
