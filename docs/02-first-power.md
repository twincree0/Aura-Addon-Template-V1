# 2. Your first power

A power is one text file. This one has an ice bolt and a dash, and its owner never freezes.

The file is in a format called JSON. Three rules cover nearly every mistake: text goes in `"quotes"`, there is a comma **between** things but none after
the last one, and every `{` and `[` has a partner that closes it. IntelliJ underlines what is wrong in red.

## Make the file

In IntelliJ, right-click the folder `src/main/resources/data/youraddon/aura/power`, choose **New > File** and call it `frost.json`.

**New file:** `src/main/resources/data/youraddon/aura/power/frost.json`

```json
{
  "name": { "translate": "power.youraddon.frost" },
  "description": { "translate": "power.youraddon.frost.desc" },
  "icon": "aura:gui/ability/power",
  "color": "#9FE8FF",
  "kind": "innate",
  "group": "mutation",
  "energy": { "max": 100, "regen": 0.25, "delay": 30 },
  "abilities": [
    {
      "id": "ice_bolt",
      "title": { "translate": "power.youraddon.frost.ice_bolt" },
      "icon": "aura:gui/ability/blast",
      "activation": "press",
      "cooldown": 15,
      "energy": 10,
      "ability": { "type": "aura:energy_blast", "damage": 6 }
    },
    {
      "id": "slide",
      "title": { "translate": "power.youraddon.frost.slide" },
      "icon": "aura:gui/ability/dash",
      "activation": "press",
      "cooldown": 40,
      "energy": 15,
      "ability": { "type": "aura:dash", "power": 1.6 }
    },
    {
      "id": "warm_blood",
      "title": { "translate": "power.youraddon.frost.warm_blood" },
      "icon": "aura:gui/ability/shield",
      "activation": "passive",
      "ability": { "type": "aura:damage_immunity", "damage": "#minecraft:is_freezing" }
    }
  ]
}
```

What the parts mean:

- **name**, **title** and **description** do not hold the text itself, but the name of a line in the language file. That comes next.
- **kind** `innate` is a power that a player has. A suit has a `gear` power instead, see [guide 4](04-first-suit.md).
- **group** `mutation` means that nobody can have it together with another power of that group. All powers from genes are in it.
- **energy** goes up to `max`. It comes back by `regen` each tick, and starts `delay` ticks after some was used. The game has 20 ticks in a second,
  so this one fills by 5 a second.
- **activation** is `press`, `hold`, `toggle` (on and off) or `passive` (always on, without a key).
- **cooldown** is how many ticks you wait until the next use.
- **ability** says what happens. `type` picks one of the kinds that Aura has, and the rest are its settings.

## Give it words

Open `src/main/resources/assets/youraddon/lang/en_us.json`. It holds every word that players read. Put these lines right after the first `{`:

**At the start of:** `src/main/resources/assets/youraddon/lang/en_us.json`

```json
  "power.youraddon.frost": "Frost",
  "power.youraddon.frost.desc": "Cold hands, warm heart.",
  "power.youraddon.frost.ice_bolt": "Ice Bolt",
  "power.youraddon.frost.ice_bolt.desc": "Throws a bolt of ice where you look.",
  "power.youraddon.frost.slide": "Slide",
  "power.youraddon.frost.slide.desc": "Shoots you forward.",
  "power.youraddon.frost.warm_blood": "Warm Blood",
  "power.youraddon.frost.warm_blood.desc": "You never freeze.",
```

Every line ends with a comma here, because more lines follow. An ability's description is always its title with `.desc` behind it.

## Try it

1. **Build > Build Project** in IntelliJ, then start the game, or leave your world and open it again.
2. Press **T** and type this. The game completes the names with the Tab key:

```
/aura power add @s youraddon:frost
```

3. Press **R** for the ice bolt and **Z** for the slide. The next keys are **V**, **B** and **N**. Hit something with a bolt.
4. Press **K** to see your power with its words.

If the world does not open or the power is not in the list, look in [guide 9](09-when-something-is-wrong.md).

To take it away again: `/aura power remove @s youraddon:frost`.

## Add skills

Using abilities gives experience, each level gives a point, and points buy skills. Here one skill makes everything stronger, and the other turns the ice bolt into
a bigger one. Skills go in a list of their own, so replace the whole file:

**New file:** `src/main/resources/data/youraddon/aura/power/frost.json`

```json
{
  "name": { "translate": "power.youraddon.frost" },
  "description": { "translate": "power.youraddon.frost.desc" },
  "icon": "youraddon:gui/ability/snowflake",
  "color": "#9FE8FF",
  "kind": "innate",
  "group": "mutation",
  "energy": { "max": 100, "regen": 0.25, "delay": 30 },
  "abilities": [
    {
      "id": "ice_bolt",
      "title": { "translate": "power.youraddon.frost.ice_bolt" },
      "icon": "youraddon:gui/ability/snowflake",
      "activation": "press",
      "cooldown": 15,
      "energy": 10,
      "ability": { "type": "aura:energy_blast", "damage": 6 }
    },
    {
      "id": "ice_boulder",
      "title": { "translate": "power.youraddon.frost.ice_boulder" },
      "icon": "youraddon:gui/ability/snowflake",
      "activation": "press",
      "cooldown": 25,
      "energy": 18,
      "requires": ["ice_boulder"],
      "replaces": "ice_bolt",
      "ability": { "type": "aura:energy_blast", "damage": 10, "speed": 1.5, "radius": 3 }
    },
    {
      "id": "slide",
      "title": { "translate": "power.youraddon.frost.slide" },
      "icon": "aura:gui/ability/dash",
      "activation": "press",
      "cooldown": 40,
      "energy": 15,
      "ability": { "type": "aura:dash", "power": 1.6 }
    },
    {
      "id": "warm_blood",
      "title": { "translate": "power.youraddon.frost.warm_blood" },
      "icon": "aura:gui/ability/shield",
      "activation": "passive",
      "ability": { "type": "aura:damage_immunity", "damage": "#minecraft:is_freezing" }
    }
  ],
  "skills": [
    {
      "id": "colder",
      "title": { "translate": "skill.youraddon.frost.colder" },
      "description": { "translate": "skill.youraddon.frost.colder.desc" },
      "icon": "aura:gui/ability/strength",
      "x": 0,
      "y": 0,
      "bonuses": { "strength": 0.25 }
    },
    {
      "id": "ice_boulder",
      "title": { "translate": "skill.youraddon.frost.ice_boulder" },
      "description": { "translate": "skill.youraddon.frost.ice_boulder.desc" },
      "icon": "youraddon:gui/ability/snowflake",
      "x": 1,
      "y": 0,
      "parents": ["colder"],
      "cost": 2,
      "bonuses": {}
    }
  ]
}
```

- **x** and **y** are the place of a skill in the tree.
- **parents** are the skills that come first.
- **bonuses** can raise `strength`, `cooldown`, `max_energy` and `regen`. `0.25` is 25% better.
- **requires** on an ability names the skills that unlock it, and **replaces** makes it take the place and key of another one.

**At the start of:** `src/main/resources/assets/youraddon/lang/en_us.json`

```json
  "power.youraddon.frost.ice_boulder": "Ice Boulder",
  "power.youraddon.frost.ice_boulder.desc": "A slow, heavy lump of ice that bursts.",
  "skill.youraddon.frost.colder": "Colder",
  "skill.youraddon.frost.colder.desc": "Everything you do is 25% stronger.",
  "skill.youraddon.frost.ice_boulder": "Ice Boulder",
  "skill.youraddon.frost.ice_boulder.desc": "The Ice Bolt becomes an Ice Boulder.",
```

## An icon of your own

The power above already asks for one: `youraddon:gui/ability/snowflake` is the picture `assets/youraddon/textures/gui/ability/snowflake.png`. Copy the snowflake from the
starters there, and paint over it if you like. Icons are 16 by 16 pixels.

**Copy:** `docs/starters/ability/snowflake.png` **to** `src/main/resources/assets/youraddon/textures/gui/ability/snowflake.png`

Aura has icons that you can use from everywhere: `aura:gui/ability/` and then `beam`, `blast`, `dash`, `flight`, `power`, `regeneration`, `shield`, `shockwave`,
`strength` or `vision`.

Build, open the world again, and give yourself points to try the tree on the **K** screen:

```
/aura points @s youraddon:frost 10
```

## Make it yours

Change numbers and see what happens. Then swap in other abilities. These need nothing but their line:

| Write this as `ability` | With `activation` | What it does |
|---|---|---|
| `{ "type": "aura:flight" }` | `toggle` | Flies |
| `{ "type": "aura:energy_beam", "damage": 4 }` | `hold` | A beam from the eyes. Add `"origin": "hands"` for the hands |
| `{ "type": "aura:shockwave", "radius": 6, "damage": 8 }` | `press` | Hits everything around you |
| `{ "type": "aura:shield", "reduction": 0.7 }` | `hold` | Stops 70% of every hit |
| `{ "type": "aura:heal", "amount": 1, "interval": 40 }` | `passive` | Heals half a heart every two seconds |
| `{ "type": "aura:grapple", "range": 40 }` | `hold` | A grappling hook |
| `{ "type": "aura:hero_landing", "radius": 4, "damage": 6 }` | `passive` | Falling does not hurt you, only those around you |
| `{ "type": "aura:attribute", "attribute": "minecraft:movement_speed", "amount": 0.05 }` | `passive` | Changes an attribute, here speed |
| `{ "type": "aura:mob_effect", "effect": "minecraft:night_vision" }` | `toggle` | Any potion effect |

A `hold` or `toggle` ability uses its `energy` every tick, so give it a small number such as `0.4`. All settings are in
[the reference](reference.md#powers). For something that is not in this list, see [guide 7](07-java-abilities.md).

Only the first five abilities get a shared key. Give more a key of their own with [guide 8](08-looks-and-sounds.md#a-key-of-its-own).

So far only commands give this power. [Guide 5](05-genes.md) brings it into survival.

Next: [3. Your first item](03-first-item.md)
