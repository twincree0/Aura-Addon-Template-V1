# 3. Your first item

An ice crystal. An item always needs the same things: a line of Java, a picture, two small files for its model, a name, and usually a recipe.

## The line of Java

Open `src/main/java/com/example/youraddon/AddonItems.java`. Your items go between the two marked lines.

**Between the lines in:** `src/main/java/com/example/youraddon/AddonItems.java`

```java
    public static final DeferredItem<Item> ICE_CRYSTAL = ITEMS.registerSimpleItem("ice_crystal", p -> p);
```

`DeferredItem` turns red at first, because the file does not know it yet. Click on the red word, press **Alt + Enter** and choose **Import class**. That adds a line at
the top of the file. You can also type it there yourself, with the others that start with `import`:

**With the imports in:** `src/main/java/com/example/youraddon/AddonItems.java`

```java
import net.neoforged.neoforge.registries.DeferredItem;
```

If IntelliJ offers more than one class with the same name, the guides always show the right one.

`"ice_crystal"` is the id of the item, so its full name is `youraddon:ice_crystal`. `p -> p` is for a plain item. These are other endings:

| Instead of `p -> p` | The item |
|---|---|
| `p -> p.stacksTo(16)` | stacks to 16 |
| `p -> p.fireResistant()` | does not burn in lava |
| `p -> p.rarity(Rarity.EPIC)` | has a purple name |

## The picture

Pictures of items are PNG files with 16 by 16 pixels.

**Copy:** `docs/starters/item/crystal.png` **to** `src/main/resources/assets/youraddon/textures/item/ice_crystal.png`

## The model

Two files. The first one says that the item is a flat picture, and which one:

**New file:** `src/main/resources/assets/youraddon/models/item/ice_crystal.json`

```json
{
  "parent": "minecraft:item/generated",
  "textures": { "layer0": "youraddon:item/ice_crystal" }
}
```

For something that is held like a tool, write `minecraft:item/handheld` as the parent.

The second one says which model the item uses. It has to have the id of the item as its name:

**New file:** `src/main/resources/assets/youraddon/items/ice_crystal.json`

```json
{ "model": { "type": "minecraft:model", "model": "youraddon:item/ice_crystal" } }
```

## The name

**At the start of:** `src/main/resources/assets/youraddon/lang/en_us.json`

```json
  "item.youraddon.ice_crystal": "Ice Crystal",
```

## Recipes

This one is for the crafting table. The letters stand for items, and a space is an empty place.

**New file:** `src/main/resources/data/youraddon/recipe/ice_crystal.json`

```json
{
  "type": "minecraft:crafting_shaped",
  "pattern": [
    " I ",
    "IAI",
    " I "
  ],
  "key": {
    "I": "minecraft:packed_ice",
    "A": "#c:ingots/aurium"
  },
  "result": { "id": "youraddon:ice_crystal", "count": 2 }
}
```

A `#` in front means a tag, which is a group of items. With it, metals of other mods work too. The site <https://crafting.thedestruc7i0n.ca> makes recipe files by clicking. Choose
the newest version there.

And this one is for Aura's **Aurium Forge**, which gives more:

**New file:** `src/main/resources/data/youraddon/recipe/aurium_forge/ice_crystal.json`

```json
{
  "type": "aura:machine",
  "machine": "aurium_forge",
  "ingredients": [
    {
      "ingredient": "minecraft:packed_ice",
      "count": 2,
      "use": { "translate": "use.youraddon.cold" },
      "find": { "translate": "find.youraddon.packed_ice" }
    },
    {
      "ingredient": "#c:ingots/aurium",
      "use": { "translate": "use.youraddon.holds_cold" },
      "find": { "translate": "find.youraddon.aurium" }
    }
  ],
  "result": { "id": "youraddon:ice_crystal", "count": 3 },
  "time": 200
}
```

`use` and `find` are shown on the machine's screen: what a part is for, and where to get it.

**At the start of:** `src/main/resources/assets/youraddon/lang/en_us.json`

```json
  "use.youraddon.cold": "The cold",
  "use.youraddon.holds_cold": "Keeps the cold inside",
  "find.youraddon.packed_ice": "Ice spikes, or nine ice",
  "find.youraddon.aurium": "Aurium ore, between Y -48 and 48",
```

## Try it

Close the game and start it again, because Java changed. Your addon now has a tab of its own in the creative inventory, with the crystal in it. Every item that you add later shows up there by
itself. Point at the crystal and press **R** to see its recipes in JEI.

A pink and black picture means that the game did not find the model or the texture. The names of the files have to be exactly the id.

Next: [4. Your first suit](04-first-suit.md)
