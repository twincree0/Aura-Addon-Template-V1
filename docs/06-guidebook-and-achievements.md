# 6. Guidebook and achievements

## A guidebook

Aura's guidebook can hold a book of your own.

**New file:** `src/main/resources/data/youraddon/aura/guide/guide.json`

```json
{
  "title": { "translate": "itemGroup.youraddon" },
  "subtitle": { "translate": "guide.youraddon.subtitle" },
  "color": "#3C8FC8",
  "chapters": [
    {
      "id": "start",
      "title": { "translate": "guide.youraddon.start" },
      "icon": { "id": "youraddon:ice_crystal" },
      "pages": [
        { "text": { "translate": "guide.youraddon.start.1" } },
        {
          "text": { "translate": "guide.youraddon.start.2" },
          "machine": ["youraddon:aurium_forge/ice_crystal"]
        }
      ]
    },
    {
      "id": "suit",
      "title": { "translate": "suit.youraddon.frost" },
      "icon": { "id": "youraddon:frost_helmet" },
      "pages": [
        {
          "text": { "translate": "guide.youraddon.suit.1" },
          "machine": ["youraddon:suit_fabricator/frost"]
        }
      ]
    }
  ]
}
```

- A chapter needs an **id** that no other chapter in the book has, a title, an icon and at least one page.
- **machine** draws the recipe of a machine on the page. Its name is the path of the recipe file inside your `recipe` folder.
- `\n\n` in a text starts a new paragraph.

The book needs a recipe. Without one, nobody can get it:

**New file:** `src/main/resources/data/youraddon/recipe/guidebook.json`

```json
{
  "type": "minecraft:crafting_shapeless",
  "ingredients": [
    "aura:guidebook",
    "youraddon:ice_crystal"
  ],
  "result": {
    "id": "aura:guidebook",
    "components": { "aura:guide": "youraddon:guide" }
  }
}
```

**At the start of:** `src/main/resources/assets/youraddon/lang/en_us.json`

```json
  "guide.youraddon.subtitle": "All about ice",
  "guide.youraddon.start": "Ice Crystals",
  "guide.youraddon.start.1": "Everything here starts with ice crystals.\n\nCraft them from packed ice and an aurium ingot.",
  "guide.youraddon.start.2": "An Aurium Forge makes three at once.",
  "guide.youraddon.suit.1": "Craft its blueprint, and build the suit in a Suit Fabricator.",
```

To get it at once, type this in the game:

```
/give @s aura:guidebook[aura:guide="youraddon:guide"]
```

## Achievements

Each achievement is one file. The first one has a **background** and no **parent**, and that makes a tab of its own.

**New file:** `src/main/resources/data/youraddon/advancement/root.json`

```json
{
  "display": {
    "title": { "translate": "itemGroup.youraddon" },
    "description": { "translate": "advancements.youraddon.root.desc" },
    "icon": { "id": "youraddon:ice_crystal" },
    "background": "minecraft:block/packed_ice"
  },
  "criteria": {
    "crystal": {
      "trigger": "minecraft:inventory_changed",
      "conditions": { "items": [{ "items": "youraddon:ice_crystal" }] }
    }
  }
}
```

**New file:** `src/main/resources/data/youraddon/advancement/suit.json`

```json
{
  "parent": "youraddon:root",
  "display": {
    "title": { "translate": "advancements.youraddon.suit" },
    "description": { "translate": "advancements.youraddon.suit.desc" },
    "icon": { "id": "youraddon:frost_helmet" },
    "frame": "goal"
  },
  "criteria": {
    "helmet": {
      "trigger": "minecraft:inventory_changed",
      "conditions": { "items": [{ "items": "youraddon:frost_helmet" }] }
    }
  }
}
```

**At the start of:** `src/main/resources/assets/youraddon/lang/en_us.json`

```json
  "advancements.youraddon.root.desc": "Get an ice crystal",
  "advancements.youraddon.suit": "Ice Cold",
  "advancements.youraddon.suit.desc": "Build the Frost Suit",
```

Aura has a trigger for things that only it knows, such as putting on any suit. It looks like this, and [the reference](reference.md#achievements) lists the events:

```json
"done": { "trigger": "aura:event", "conditions": { "event": "suited_up" } }
```

The site <https://misode.github.io/advancement> makes these files by clicking. Choose version 26.2, or the newest one there.

Next: [7. New abilities in Java](07-java-abilities.md)
