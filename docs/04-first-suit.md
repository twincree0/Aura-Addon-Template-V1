# 4. Your first suit

A suit is four pieces of armour with a power in it. This guide makes the **Frost Suit**: it flies, shoots ice and can be painted. It takes these steps, and nothing shows
up right until the last one is done:

1. Four items, from one line of Java
2. How the items look
3. How the suit looks on a player
4. The power
5. The suit, which ties it all together
6. The words

## 1. Four items

`AddonSuits.add` makes the helmet, chestplate, leggings and boots at once.

**Between the lines in:** `src/main/java/com/example/youraddon/AddonItems.java`

```java
    public static final List<DeferredItem<Item>> FROST_SUIT = AddonSuits.add("frost", 30, 3, 8, 6, 3, 2, 0.05F, "c:ingots/aurium");
```

**With the imports in:** `src/main/java/com/example/youraddon/AddonItems.java`

```java
import java.util.List;
```

The values are, in order: the name, how long it lasts (iron has 15, diamond 33), the armour points of the helmet, chestplate, leggings and boots, the toughness, how much it
holds against pushes, and what repairs it on an anvil. The items are called `frost_helmet`, `frost_chestplate`, `frost_leggings` and `frost_boots`.

## 2. How the items look

Four pictures and two model files for each, as in [guide 3](03-first-item.md).

**Copy:** `docs/starters/item/helmet.png` **to** `src/main/resources/assets/youraddon/textures/item/frost_helmet.png`

**Copy:** `docs/starters/item/chestplate.png` **to** `src/main/resources/assets/youraddon/textures/item/frost_chestplate.png`

**Copy:** `docs/starters/item/leggings.png` **to** `src/main/resources/assets/youraddon/textures/item/frost_leggings.png`

**Copy:** `docs/starters/item/boots.png` **to** `src/main/resources/assets/youraddon/textures/item/frost_boots.png`

**New file:** `src/main/resources/assets/youraddon/models/item/frost_helmet.json`

```json
{
  "parent": "minecraft:item/generated",
  "textures": { "layer0": "youraddon:item/frost_helmet" }
}
```

**New file:** `src/main/resources/assets/youraddon/models/item/frost_chestplate.json`

```json
{
  "parent": "minecraft:item/generated",
  "textures": { "layer0": "youraddon:item/frost_chestplate" }
}
```

**New file:** `src/main/resources/assets/youraddon/models/item/frost_leggings.json`

```json
{
  "parent": "minecraft:item/generated",
  "textures": { "layer0": "youraddon:item/frost_leggings" }
}
```

**New file:** `src/main/resources/assets/youraddon/models/item/frost_boots.json`

```json
{
  "parent": "minecraft:item/generated",
  "textures": { "layer0": "youraddon:item/frost_boots" }
}
```

**New file:** `src/main/resources/assets/youraddon/items/frost_helmet.json`

```json
{ "model": { "type": "minecraft:model", "model": "youraddon:item/frost_helmet" } }
```

**New file:** `src/main/resources/assets/youraddon/items/frost_chestplate.json`

```json
{ "model": { "type": "minecraft:model", "model": "youraddon:item/frost_chestplate" } }
```

**New file:** `src/main/resources/assets/youraddon/items/frost_leggings.json`

```json
{ "model": { "type": "minecraft:model", "model": "youraddon:item/frost_leggings" } }
```

**New file:** `src/main/resources/assets/youraddon/items/frost_boots.json`

```json
{ "model": { "type": "minecraft:model", "model": "youraddon:item/frost_boots" } }
```

## 3. How the suit looks on a player

A suit has two pictures of 64 by 32 pixels: one for the helmet, chestplate and boots, and one for the leggings. They show the suit cut open and laid flat.

**Copy:** `docs/starters/suit/humanoid.png` **to** `src/main/resources/assets/youraddon/textures/entity/equipment/humanoid/frost.png`

**Copy:** `docs/starters/suit/humanoid_leggings.png` **to** `src/main/resources/assets/youraddon/textures/entity/equipment/humanoid_leggings/frost.png`

Paint over them later. These maps show which part is where. The left arm and leg are the same as the right ones, mirrored:

![Helmet, chestplate and boots](starters/layout_humanoid.png)

![Leggings](starters/layout_humanoid_leggings.png)

This file says which pictures the suit uses. The second one in each list is for paint, further down.

**New file:** `src/main/resources/assets/youraddon/equipment/frost.json`

```json
{
  "layers": {
    "humanoid": [
      { "texture": "youraddon:frost" },
      { "texture": "youraddon:frost_plates" }
    ],
    "humanoid_leggings": [
      { "texture": "youraddon:frost" },
      { "texture": "youraddon:frost_plates" }
    ]
  }
}
```

**Copy:** `docs/starters/paint/humanoid.png` **to** `src/main/resources/assets/youraddon/textures/entity/equipment/humanoid/frost_plates.png`

**Copy:** `docs/starters/paint/humanoid_leggings.png` **to** `src/main/resources/assets/youraddon/textures/entity/equipment/humanoid_leggings/frost_plates.png`

## 4. The power

The same as in [guide 2](02-first-power.md), but its **kind** is `gear`. It works while the suit is on.

**New file:** `src/main/resources/data/youraddon/aura/power/frost_suit.json`

```json
{
  "name": { "translate": "power.youraddon.frost_suit" },
  "icon": "aura:gui/ability/flight",
  "color": "#9FE8FF",
  "kind": "gear",
  "energy": { "max": 200, "regen": 0.5, "delay": 20 },
  "abilities": [
    {
      "id": "flight",
      "title": { "translate": "power.youraddon.frost_suit.flight" },
      "icon": "aura:gui/ability/flight",
      "activation": "toggle",
      "energy": 0.2,
      "piece": "feet",
      "ability": { "type": "aura:flight", "boost_speed": 1.2 }
    },
    {
      "id": "blast",
      "title": { "translate": "power.youraddon.frost_suit.blast" },
      "icon": "aura:gui/ability/blast",
      "activation": "press",
      "cooldown": 10,
      "energy": 8,
      "ability": { "type": "aura:energy_blast", "damage": 8 }
    }
  ]
}
```

**piece** means that the ability stops when that piece of the suit is broken. Here the boots fly.

## 5. The suit

**New file:** `src/main/resources/data/youraddon/aura/suit/frost.json`

```json
{
  "name": { "translate": "suit.youraddon.frost" },
  "power": "youraddon:frost_suit",
  "mode": "worn",
  "pieces": {
    "head": "youraddon:frost_helmet",
    "chest": "youraddon:frost_chestplate",
    "legs": "youraddon:frost_leggings",
    "feet": "youraddon:frost_boots"
  },
  "suit_up": { "style": "aura:nanotech", "time": 80 },
  "anywhere": true,
  "keeps_broken": true,
  "module_slots": 2,
  "paint": [
    { "id": "plates", "name": { "translate": "paint.youraddon.plates" }, "color": "#5AA8FF" }
  ]
}
```

- **suit_up** is how it goes on. Other styles are `aura:arms`, `aura:plates`, `aura:unfold` and `aura:step_in`.
- **anywhere** lets you put it on from your inventory, wherever you are. That is good for testing. Set it to `false` and the suit only goes on at a **Suit Platform**.
- **keeps_broken** switches a worn out piece off instead of destroying it.
- **mode** `walk_in` makes a suit that stays standing when you step out. For that, `anywhere` has to be `false`.

## 6. The words

**At the start of:** `src/main/resources/assets/youraddon/lang/en_us.json`

```json
  "item.youraddon.frost_helmet": "Frost Suit Helmet",
  "item.youraddon.frost_chestplate": "Frost Suit Chestplate",
  "item.youraddon.frost_leggings": "Frost Suit Leggings",
  "item.youraddon.frost_boots": "Frost Suit Boots",
  "suit.youraddon.frost": "Frost Suit",
  "power.youraddon.frost_suit": "Frost Suit",
  "power.youraddon.frost_suit.flight": "Ice Jets",
  "power.youraddon.frost_suit.flight.desc": "Fly. Sprint to go faster.",
  "power.youraddon.frost_suit.blast": "Frost Blast",
  "power.youraddon.frost_suit.blast.desc": "Fires a blast from your palm.",
  "paint.youraddon.plates": "Plates",
```

## Try it

1. Start the game again. Take the four pieces from the tab of your addon, so that they are in your inventory.
2. Press **H**. The suit builds itself around you. Press **F5** to look at it from outside.
3. Press **R** to fly and **Z** to shoot. Press **H** again to take it off.

`/aura suitup aura:plates` plays another style on the suit you are wearing.

Suits have slots of their own next to the normal armour. That is why you cannot put a piece on like a normal helmet.

**With a platform:** put down a **Suit Platform** from Aura, and use an **Aurium Cell** on it for power. Put the pieces in it, stand on top and press **H**. The colour wheel on its screen
paints the plates.

## Paint

Every area in the suit's **paint** list belongs to one more picture. The area `plates` colours the picture whose name ends in `_plates`, as in `frost_plates.png`. Draw it in light greys, because
the game mixes the colour with it, and leave everything else see-through. You can add more areas in the same way, such as `trim` with `frost_trim.png`: one more entry in `paint`, and one more line in each list of
`equipment/frost.json`.

The area `blast` is special. It needs no picture and colours the shots of the suit.

## A blueprint and a recipe

In survival, suits are built in Aura's **Suit Fabricator**, from a blueprint. First the blueprint:

**New file:** `src/main/resources/data/youraddon/aura/blueprint/frost.json`

```json
{
  "title": { "translate": "blueprint.youraddon.frost" },
  "description": { "translate": "blueprint.youraddon.frost.desc" },
  "icon": { "id": "youraddon:frost_chestplate" },
  "category": "youraddon",
  "x": 0,
  "y": 0,
  "components": [
    { "ingredient": "youraddon:ice_crystal", "count": 4 },
    { "ingredient": "aura:aurium_plate", "count": 8 },
    { "ingredient": "aura:aura_core", "count": 1 }
  ]
}
```

The **components** are what a player installs at a desk to finish the design. Aura itself has no desk. The **Holo Desk** of the Iron Man addon shows the designs of every addon. So that people can
also build your suit without that addon, let them craft the blueprint:

**New file:** `src/main/resources/data/youraddon/recipe/frost_blueprint.json`

```json
{
  "type": "minecraft:crafting_shapeless",
  "ingredients": [
    "minecraft:paper",
    "youraddon:ice_crystal",
    "aura:aurium_circuit"
  ],
  "result": {
    "id": "aura:blueprint",
    "components": { "aura:blueprint": "youraddon:frost" }
  }
}
```

Then the recipe. One run makes all four pieces:

**New file:** `src/main/resources/data/youraddon/recipe/suit_fabricator/frost.json`

```json
{
  "type": "aura:machine",
  "machine": "suit_fabricator",
  "blueprint": "youraddon:frost",
  "ingredients": [
    {
      "ingredient": "aura:aurium_plate",
      "count": 20,
      "use": { "translate": "use.youraddon.shell" },
      "find": { "translate": "find.youraddon.aurium_forge" }
    },
    {
      "ingredient": "youraddon:ice_crystal",
      "count": 8,
      "use": { "translate": "use.youraddon.cold" },
      "find": { "translate": "find.youraddon.aurium_forge" }
    },
    {
      "ingredient": "aura:aura_core",
      "use": { "translate": "use.youraddon.runs_suit" },
      "find": { "translate": "find.youraddon.aurium_forge" }
    }
  ],
  "result": [
    { "id": "youraddon:frost_chestplate" },
    { "id": "youraddon:frost_helmet" },
    { "id": "youraddon:frost_leggings" },
    { "id": "youraddon:frost_boots" }
  ],
  "time": 600,
  "power": 30
}
```

**At the start of:** `src/main/resources/assets/youraddon/lang/en_us.json`

```json
  "blueprint.youraddon.frost": "Frost Suit",
  "blueprint.youraddon.frost.desc": "A light suit that flies and shoots ice.",
  "use.youraddon.shell": "The shell of the suit",
  "use.youraddon.runs_suit": "Runs the suit",
  "find.youraddon.aurium_forge": "Made in an Aurium Forge",
```

A machine takes up to 6 ingredients. One ingredient has to fit in one slot, so never ask for more than a full stack.

## A module

Modules are items that a player fits into a suit on a platform. This one makes any suit 25% stronger:

**Between the lines in:** `src/main/java/com/example/youraddon/AddonItems.java`

```java
    public static final DeferredItem<Item> DEEP_FREEZE_MODULE = ITEMS.registerSimpleItem("deep_freeze_module", p -> p.stacksTo(1)
            .component(ModItems.MODULE.get(), new SuitModule(AddonMain.id("deep_freeze"), Map.of("strength", 0.25F), Optional.empty())));
```

**With the imports in:** `src/main/java/com/example/youraddon/AddonItems.java`

```java
import dev.auramod.aura.suit.SuitModule;
import java.util.Map;
import java.util.Optional;
```

**Copy:** `docs/starters/item/module.png` **to** `src/main/resources/assets/youraddon/textures/item/deep_freeze_module.png`

**New file:** `src/main/resources/assets/youraddon/models/item/deep_freeze_module.json`

```json
{
  "parent": "minecraft:item/generated",
  "textures": { "layer0": "youraddon:item/deep_freeze_module" }
}
```

**New file:** `src/main/resources/assets/youraddon/items/deep_freeze_module.json`

```json
{ "model": { "type": "minecraft:model", "model": "youraddon:item/deep_freeze_module" } }
```

**At the start of:** `src/main/resources/assets/youraddon/lang/en_us.json`

```json
  "item.youraddon.deep_freeze_module": "Deep Freeze Module",
```

To let a module unlock an ability, add `"modules": ["youraddon:deep_freeze"]` to that ability in the power.

Next: [5. Genes](05-genes.md), or [6. Guidebook and achievements](06-guidebook-and-achievements.md)
