# Aura addon reference

Every setting of every kind of file that an addon can have, for Aura on Minecraft 26.2 with NeoForge 26.2.0.95 or newer. Most of an addon is JSON.
Java is only needed for its items and for kinds of ability that Aura does not have yet.

If you are new to this, start with the guides of the addon template, which show one thing at a time. The template is a project with Aura and everything
else set up. In Aura's own project, `./gradlew addonTemplate` packs it as `build/aura-addon-template-<version>.zip`.

In the examples, `example` stands for the id of your addon. In the Java examples, `ITEMS` is
`DeferredRegister.createItems("example")`.

## Where files go

| What | Folder |
|---|---|
| Power | `data/<addon>/aura/power/` |
| Suit | `data/<addon>/aura/suit/` |
| Blueprint | `data/<addon>/aura/blueprint/` |
| Gene | `data/<addon>/aura/gene/` |
| Side effect | `data/<addon>/aura/side_effect/` |
| Ring gate destination | `data/<addon>/aura/destination/` |
| Guidebook | `data/<addon>/aura/guide/` |
| Machine recipe | `data/<addon>/recipe/` |

Everything but recipes is loaded with the world, so leave the world and open it again after changing
one of these files. A mistake in one stops the world from loading, and the log names the file and the problem.

## Powers

```json
{
  "name": { "translate": "power.example.frost" },
  "icon": "aura:gui/ability/blast",
  "color": "#9FE8FF",
  "kind": "innate",
  "group": "mutation",
  "energy": { "max": 100, "regen": 0.25, "delay": 30 },
  "abilities": [
    {
      "id": "ice_bolt",
      "title": { "translate": "power.example.frost.ice_bolt" },
      "icon": "aura:gui/ability/blast",
      "activation": "press",
      "cooldown": 15,
      "energy": 10,
      "ability": { "type": "aura:energy_blast", "damage": 6 }
    }
  ],
  "skills": [
    {
      "id": "colder",
      "title": { "translate": "skill.example.frost.colder" },
      "icon": "aura:gui/ability/strength",
      "x": 0,
      "y": 0,
      "bonuses": { "strength": 0.25 }
    }
  ]
}
```

- **icon** `aura:gui/ability/blast` is the file `assets/aura/textures/gui/ability/blast.png`.
- **kind** is `innate` for a power the player has, `gear` for one that comes from a suit, or `item` for one that comes from another worn
  item. See [Powers from worn items](#powers-from-worn-items).
- **group** is optional. Two powers in the same group never combine.
- **selectable** is optional. Set it to `false` to hide the power from the power screen.
- **permanent** is optional. Set it to `true` for a power that survives death. Without it the player has to get the power again,
  but keeps its level and skills. The setting `powersOnDeath` can overrule this for a whole server.
- **energy** refills by `regen` every tick, starting `delay` ticks after some was spent. 20 ticks are one second.

**Abilities**

- **activation** is `press`, `hold`, `toggle` or `passive`. Passive abilities take no key.
- **energy** is the cost of one press, or the cost per tick while a hold or toggle ability runs.
- **cooldown** is in ticks. **xp** is what using it earns, 1 if left out.
- **requires** lists the skills that unlock it.
- **replaces** names the ability this one is evolved from. Once its skills are learned it takes the place and the key of that ability.
  Evolved abilities can evolve again. If its modules or its piece are missing, the older stage comes back.
- **modules** lists suit modules, by their ids, that must all be fitted.
- **piece** is `head`, `chest`, `legs` or `feet`. The ability stops while that piece of the suit is broken.
- **key** gives it a key of its own, by the name the key was registered with, such as `key.example.ice_bolt`. It works whichever ability bar is
  showing, and leaves the five shared keys to the other abilities. See [Keys of your own](#keys-of-your-own).
- **animation** is what the body does, in place of the ability's usual animation. `minecraft:empty` is for nothing. See [Animations](#animations).

The powers screen explains an ability with the text named after its title plus `.desc`, so for the ability above that is
`power.example.frost.ice_bolt.desc` in the language file. Powers and skills have an optional `description` instead, written like `name`.

**Skills** sit in a grid at `x` and `y`. `parents` lists the skills needed first and `cost` is the price in points, 1 if left out.
`bonuses` can raise `strength`, `cooldown`, `max_energy` and `regen`, where `0.25` means 25% better.

A power without skills has no levels either.

**Ability types**

| Type | Settings (with defaults) |
|---|---|
| `aura:flight` | `hover_speed` 1, `boost_speed` 1.2 blocks per tick, `thrusters` true, `style` `aura:flight/suit` or `aura:flight/hero`, `sound` `aura:flight` |
| `aura:hero_landing` | `min_fall` 4 blocks, `radius` 0, `damage` 0. Use it as `passive`: hard landings end on one knee and do not hurt the player |
| `aura:energy_beam` | `damage`, `interval` 10, `range` 32, `width` 0.12, `fire` 0 seconds, `origin` `eyes`, `hands`, `right_hand` or `chest`, `sound` `aura:beam` |
| `aura:energy_blast` | `damage`, `speed` 2.5, `radius` 0, `knockback` 0.6, `sound` `aura:blast` |
| `aura:shockwave` | `radius` 5, `damage` 6, `knockback` 1.2 |
| `aura:dash` | `power` 1.6 |
| `aura:shield` | `reduction` 0.8, `energy_per_damage` 2 |
| `aura:heal` | `amount`, `interval` 40 |
| `aura:attribute` | `attribute`, `amount`, `operation` `add_value` |
| `aura:mob_effect` | `effect`, `amplifier` 0 |
| `aura:damage_immunity` | `damage`, a damage type or a tag such as `#minecraft:is_fire` |
| `aura:grapple` | `range` 32, `speed` 3, `pull` 0.9 blocks per tick, `color`. Use it as `hold` for a hook built into a suit |
| `aura:particles` | `count` 2, `interval` 4 |

## Powers from worn items

A ring, a belt or a reactor can give a power for as long as it is worn. The power itself says which items do that:

```json
{
  "name": { "translate": "power.example.frost_ring" },
  "icon": "aura:gui/ability/blast",
  "kind": "item",
  "worn": { "items": "example:frost_ring", "slots": ["ring"] },
  "energy": { "max": 0 },
  "abilities": []
}
```

- **items** is an item, a list of items or a tag such as `#example:rings`. One of them is enough.
- **slots** is optional. It lists the names of Curios slots, or `head`, `chest`, `legs`, `feet`, `mainhand` and `offhand`. Without it, any armour
  or Curios slot counts, but not the hands.
- **energy** with a `max` of 0 is for a power that runs on something else. The display then leaves the energy bar out, or shows the energy of the
  suit if one is worn.

These powers run next to the one of a suit, and do not count towards its limit. The setting `maxItemPowers` has their own, 4 if nobody changes
it. Progress and cooldowns are kept while the item is off, and a cooldown only goes on while it is worn.

## Keys of your own

An ability can only name a key that some mod has registered, because the game sets up its keys before it reads any powers. Do it in the
addon's client class, and give it a name in the language file:

```java
modBus.addListener((RegisterKeyMappingsEvent e) -> e.register(new KeyMapping("key.example.ice_bolt", KeyConflictContext.IN_GAME,
        InputConstants.Type.KEYSYM, InputConstants.KEY_Y, KeyMapping.Category.GAMEPLAY)));
```

Curios already uses G. Aura handles the presses, so do not read that key yourself. An evolved ability keeps the key of the one it comes from. If the key does not
exist, the ability gets one of the shared keys, and the log says so.

## Grappling hooks, blasters and energy blades

These get everything they do from a component, so an addon only registers an item with its own numbers and gives it a model:

```java
ITEMS.registerItem("web_line", GrappleItem::new, p -> p.durability(400)
        .component(ModItems.GRAPPLE.get(), new Grapple(48, 4, 1.2F, 0xFFFFFF)));
ITEMS.registerItem("plasma_rifle", BlasterItem::new, p -> p.stacksTo(1)
        .component(ModItems.BLASTER.get(), new Blaster(10, 3.5F, 1.5F, 0.6F, 14, 16, 0xFF5030)));
ITEMS.registerItem("plasma_sword", EnergyBladeItem::new, p -> p.stacksTo(1)
        .component(ModItems.ENERGY_BLADE_STATS.get(), new EnergyBlade(11, 1.6F, 80, 0xFF5030)));
```

| Class | Values, in order |
|---|---|
| `Grapple` | range, hook speed, pull speed, colour |
| `Blaster` | damage, bolt speed, blast radius, knockback, ticks between shots, shots from one cell, colour |
| `EnergyBlade` | damage, swings per second, hits from one cell, colour of its charge bar |

- Weapons take their charge from any item in the tag `aura:weapon_cells`.
- Creatures in the entity tag `aura:grapple_immovable` are never pulled along. The player goes to them instead.
- A lit energy blade has the `aura:lit` component. Its item model can check that with `minecraft:has_component`.
- `ModItems.AURIUM_TOOLS` is the tool material of aurium.

## Suits

```json
{
  "name": { "translate": "suit.example.mark_1" },
  "power": "example:mark_1",
  "mode": "worn",
  "pieces": {
    "head": "example:mark_1_helmet",
    "chest": "example:mark_1_chestplate",
    "legs": "example:mark_1_leggings",
    "feet": "example:mark_1_boots"
  }
}
```

The power runs while every listed piece is worn, and its `kind` should be `gear`. The addon registers the pieces itself. They are ordinary armour:

```java
ArmorMaterial material = new ArmorMaterial(30, Map.of(ArmorType.HELMET, 3, ArmorType.CHESTPLATE, 8, ArmorType.LEGGINGS, 6, ArmorType.BOOTS, 3),
        12, SoundEvents.ARMOR_EQUIP_IRON, 2, 0.05F, TagKey.create(Registries.ITEM, Identifier.parse("c:ingots/aurium")),
        ResourceKey.create(EquipmentAssets.ROOT_ID, Identifier.parse("example:mark_1")));
ITEMS.registerSimpleItem("mark_1_helmet", p -> p.humanoidArmor(material, ArmorType.HELMET));
```

The last value of the material names the file `assets/example/equipment/mark_1.json`, which lists the
textures. Each one is a file in `textures/entity/equipment/humanoid/`, and in `humanoid_leggings/` for the leggings:

```json
{
  "layers": {
    "humanoid": [{ "texture": "example:mark_1" }],
    "humanoid_leggings": [{ "texture": "example:mark_1" }]
  }
}
```

**mode** is `worn` for a suit that goes on and comes off at a suit platform, or `walk_in` for one that also stands in
the world when the player steps out, so that they can climb back in.

**Where suits are worn.** Aura puts them in four Curios slots, not in the armour slots, and only a station can put one on. In code,
always ask `SuitManager.piece(player, EquipmentSlot.HEAD)` for a worn piece, because `getItemBySlot` finds the normal armour under it.
It also works for armour stands and other creatures. `SuitManager.worn(player)` gives the whole suit. Armour points, wear, enchantments
and armour models work as they do for normal armour, so a piece needs nothing extra. Addons need Curios to run, but no code for it.
A whole suit is locked in its slots: players cannot take pieces out in the Curios screen, and it only comes off with the suit key or your
code. Loose pieces, and suits with `by_hand`, can still be taken out.

**Suits belong to someone.** A platform belongs to the player who placed it, and a standing suit to the player who stepped out of it.
Aura lets nobody else wear, open or break them, unless the server turns `personalSuits` off. When your addon takes a suit from one or puts a
suit there, ask `SuitPlatformBlockEntity.mayUse(player)` or `SuitFrame.mayUse(player)` first. `claim(player)` always makes that player the owner.

**One suit at a time.** A player who wears a full suit cannot climb into, call or be given another one by a station. They have to get out
first.

These are all optional:

```json
{
  "suit_up": { "style": "aura:plates", "time": 80, "tune": "aura:suit_up" },
  "call_range": 64,
  "module_slots": 3,
  "keeps_broken": true,
  "paint": [{ "id": "plates", "name": { "translate": "paint.example.plates" }, "color": "#B3202A" }],
  "display": "aura:visor",
  "by_hand": false,
  "anywhere": false
}
```

- **suit_up** is how it goes on. `style` is `aura:arms` (robot arms), `aura:plates` (flying plates), `aura:unfold`, `aura:nanotech`,
  `aura:step_in` or one of your own. `time` is in ticks, from 10 to 400. `tune` is a sound that only the wearer hears, or
  `minecraft:empty` for none. If there are sounds with the same name and `_fast` or `_long` behind it, those play when it takes less than
  56 ticks, or 140 and more.
- **call_range** lets the player call the suit from that many blocks away, up to 256.
- **module_slots** is how many modules fit in the chest piece, up to 10.
- **keeps_broken** turns a worn out piece off instead of destroying it. Repairing it turns it back on.
- A suit platform uses 10,000 FE each time it puts a suit on someone, and nothing to take it off. A station of your own gets the amount,
  with the server's settings applied, from `SuitManager.suitUpCost()`.
- **paint** lists areas that can be painted in any colour on a suit platform. See below.
- **by_hand** lets players also put the pieces on by using them, or in the Curios screen, without a station, and take them off there.
- **anywhere** is for nanotech suits. The suit key puts the suit on from the inventory wherever the player is, and takes it off into
  the inventory. A platform in reach still comes first. A `walk_in` suit with it never stays standing. Aura's
  Nanotech Module turns this on for any suit it is fitted to. `SuitManager.dressCarried` does the same from code.
- **display** is what the wearer sees. Leave it out for Aura's normal one, or write your own. See [Suit displays](#suit-displays).

`/aura suitup <style>` plays any style on the suit you are wearing, which is the quick way to try one.

**Paint.** Give the armour one extra texture layer for each area, named after the area's id: with the id `plates`, a texture such as
`example:mark_1_plates`, drawn in light greys because the colour is multiplied with it. A layer whose area has no `color` stays
hidden until it is painted. Then let Aura colour the pieces, from the addon's client class:

```java
modBus.addListener((RegisterClientExtensionsEvent e) -> e.registerItem(SuitPaint.INSTANCE, MARK_1_HELMET.get(), MARK_1_CHESTPLATE.get()));
```

The area id `blast` is special. It needs no texture layer: it is the colour of the suit's `aura:energy_blast` and `aura:energy_beam`
abilities. An ability of your own joins in by returning true from `Ability.isBlast`, and then `AbilityContext.color` gives the chosen
colour. Anywhere else, use `SuitManager.blastColor(player, fallback)`, or `SuitManager.paint(player, area)` for any other area.

**Modules.** Any item with the `aura:module` component can be fitted on a suit platform:

```java
new Item.Properties().component(ModItems.MODULE.get(),
        new SuitModule(Identifier.parse("example:missiles"), Map.of("max_energy", 0.25F), Optional.empty()))
```

The first value is the id that an ability's `modules` asks for. The bonuses are the same as a skill's, plus `suit_up_speed` and
`call_range` in blocks. The last one can hold a suit-up style that replaces the suit's own.

**A suit's own energy source.** Listen to `PowerEnergyEvent` to change how much energy a power holds and how fast it refills. A
`regen` below zero drains it instead. `PowerManager.setEnergy` sets the energy directly.

**A suit over a suit.** `SuitManager.dressOver` puts a giant suit on over the one the player wears, and `SuitManager.undressOuter`
takes it off again, gives you its pieces and puts the inner suit back on. The inner suit is saved with the player, drops on death
like worn pieces, and comes back by itself however the outer one goes. Its power rests until then.

**The suit key.** Cancel `SuitKeyEvent` to do something else when a player presses the key, for example to send your suit away.

## Blueprints

A blueprint is finished when every component is installed at a desk. Aura keeps the designs and what each player has finished, and the
addon brings the desk: Rivetborn's Holo Desk shows the designs of every addon. For a desk of your own, call
`BlueprintManager.install(player, blueprint, component)` and `BlueprintManager.print(player, blueprint)` on the server, once you have
checked that the player is at the desk. `PowerManager.data(player)` has the finished `blueprints` and the open `research`, on both sides.
Aura's creative tab has no blueprints, so add yours to a tab of your addon with `BlueprintItem.of(key)`. JEI and similar mods show the
namespace of the blueprint as the mod it comes from.
Put the desk in the item tag `aura:design_stations`, so that JEI lists it.

```json
{
  "title": { "translate": "blueprint.example.mark_1" },
  "icon": { "id": "example:mark_1_chestplate" },
  "category": "example",
  "x": 0,
  "y": 0,
  "components": [
    { "ingredient": "aura:aurium_plate", "count": 8 },
    { "ingredient": "aura:aura_core", "count": 1 }
  ]
}
```

`category` is the tab in the desk, usually one per addon. `parents` lists the blueprints that must be finished first, and
`worn_suits` lists suits that the player must have worn at least once.
There can be up to 8 components.

## Machine recipes

```json
{
  "type": "aura:machine",
  "machine": "suit_fabricator",
  "blueprint": "example:mark_1",
  "ingredients": [
    {
      "ingredient": "aura:aurium_plate",
      "count": 5,
      "use": { "translate": "use.example.shell" },
      "find": { "translate": "find.example.aurium_forge" }
    },
    { "ingredient": "aura:aurium_circuit" }
  ],
  "result": { "id": "example:mark_1_helmet" },
  "time": 400,
  "power": 30
}
```

| Machine | Makes |
|---|---|
| `aurium_forge` | Metal parts. Burns furnace fuel, or uses 20 FE/t from a cable, and ignores `power` |
| `suit_fabricator` | Whole suits or single pieces. The only one that uses `blueprint` |
| `centrifuge` | Raw genes from DNA samples |
| `research_station` | Gene vials from raw genes |
| `gene_splicer` | Power injectors from genes |

- There can be up to 6 **ingredients**, each from a single slot. **count** is 1 if left out.
- **result** can be a list of up to 4 items, and then one run makes all of them. That way one blueprint and one run build a whole suit:
  `"result": [{ "id": "example:mark_1_chestplate" }, { "id": "example:mark_1_helmet" }]`. The first one stands for the recipe in lists,
  and the blueprint's title is its name.
- **use** says what an ingredient is for and **find** says where to get it. The machine's screen shows both, so fill them in.
- **time** is in ticks. **power** is the Forge Energy used each tick, 20 if left out.
- **keep_gene** set to `true` copies the gene of the first ingredient to the first result.

## Genes and injected powers

```json
{
  "name": { "translate": "gene.example.frost" },
  "description": { "translate": "gene.example.frost.desc" },
  "color": "#9FE8FF",
  "sources": ["minecraft:stray", "minecraft:polar_bear"]
}
```

`sources` is a creature, a list of creatures or a tag. Aura's sampler, centrifuge and research station work with every gene, so
the only recipe to write is the one that turns genes into a power:

```json
{
  "type": "aura:machine",
  "machine": "gene_splicer",
  "ingredients": [
    { "ingredient": "aura:injector" },
    { "ingredient": "aura:aura_core" },
    {
      "ingredient": {
        "neoforge:ingredient_type": "neoforge:components",
        "items": "aura:gene_vial",
        "components": { "aura:gene": "example:frost" }
      }
    }
  ],
  "result": {
    "id": "aura:power_injector",
    "components": { "aura:power": "example:frost", "aura:risk": 0.35 }
  },
  "time": 600,
  "power": 40
}
```

`aura:risk` is the chance of a side effect when injected by hand, from 0 to 1. A genetic infuser cuts it to a tenth.

A side effect has a `name`, a `weight` (how likely it is compared to the others), a list of potion `effects`, and `damage` in
half hearts:

```json
{
  "name": { "translate": "side_effect.example.chills" },
  "weight": 3,
  "effects": [{ "id": "minecraft:slowness", "duration": 600, "amplifier": 1 }],
  "damage": 2
}
```

## Places for the ring gate

Every file in `data/<addon>/aura/destination/` is a place that ring gates can dial. This one costs four million FE, stays open for a
minute, and sends everybody home after one Minecraft day:

```json
{
  "title": { "translate": "destination.example.city" },
  "description": { "translate": "destination.example.city.desc" },
  "icon": { "id": "minecraft:clock" },
  "color": "#5AA8FF",
  "dimension": "example:city",
  "position": [0, 65, 0],
  "facing": "north",
  "energy": 4000000,
  "open_ticks": 1200,
  "time_limit": 24000,
  "advancements": ["minecraft:end/kill_dragon"]
}
```

Only `title`, `icon` and `dimension` are required.

- **description** is shown in the gate's screen, in up to four short lines. Say there what the player will find, and what they need first.
- **icon** is an item, with components if you like.
- **color** is the edge of the portal and the bar of the trip clock. It is `#7FE8FF` if left out.
- **dimension** can be one of your own or any other. A place whose dimension does not exist cannot be dialled.
- **position** is the block that travellers land on, above the floor. The gate puts a plate there that nobody can break. If there is no
  room, it takes the nearest safe spot within 24 blocks, and if there is none it builds a small floor. Without a position it starts
  from the place that matches the gate's own, by the scale of the two dimensions, as a Nether portal does.
- **facing** is the way travellers look when they arrive. Without it, the way with the longest view.
- **energy** is the price in FE each time the gate is dialled, whoever goes through. It is 1,000,000 if left out and 8,000,000 at most,
  which is all that a gate holds. Players in creative mode pay nothing.
- **open_ticks** is how long the portal stays open, 900 if left out.
- **time_limit** is how many ticks a traveller can stay. Without it there is no limit.
- **advancements** must all be done by the player who dials. Anybody can follow them through. Until then the place is greyed out. Creative
  mode skips this too.

The gate's screen lists places by price. The land around the landing place has to be made before the portal opens, so the last clamp
waits for it. The first trip to a new dimension takes longer.

**Trips.** Going through puts the player on a trip, and this is what happens on it:

- The time limit starts when the player arrives. It only runs while they are online, and going back through the gate and in again starts
  it over. A clock at the top of the screen shows it, with warnings at five minutes, one minute, 30 seconds and each of the last ten.
- When the time is up, the player is put back on the steps of their gate, whether it still stands or not.
- The portal works both ways while it is open. After that, using the plate dials the gate at home again for free. If that gate is
  gone, the player is brought straight home.
- Dying, or leaving the dimension in any other way, ends the trip. Where a player respawns is up to the game.

On both sides, `player.getData(ModAttachments.TRIP)` is an `Optional<Trip>` with the `destination`, the gate's place as `home` and
the ticks `left`, which is `Trip.FOREVER` without a limit. To give more or less time, set the attachment to a new `Trip` on the server.
`trip.bringHome(player)` ends the trip early.

## Portals of your own

The see-through part of the ring gate works on its own, for example for a small portal that an ability opens. It needs two things: a
`PortalFeed` on the server, which loads the other side and sends it to the players nearby, and calls to `PortalViews` on the client.

On the server, keep one feed for as long as the portal exists:

```java
// The place where people come out, and how many chunks can be seen in every direction.
PortalFeed feed = new PortalFeed(targetLevel, landing, 4);

// Every tick. Players within the range, in blocks, get to see it.
feed.tick(level, portalCenter, 48, true);

// At the end, always. The land stays loaded for a few seconds more.
feed.close();
```

`feed.loaded()` goes from 0 to 1 as the land close to the landing place loads. Tick the feed with `false` as the last value to load the
land without showing it, and open the portal once it reaches 1. Until the first tick with `true`, `feed.settle(pos)` can still move the
landing place by a few blocks, to somewhere safe.

Send `feed.id()` to the client, for example in the update tag of a block entity. The renderer then does this:

```java
// While it collects what to draw, in extractRenderState.
PortalViews.show(id, center, facing, arrival, height);

// In submit, with the pose in the middle of the portal. The surface is round and lies in the x and y of the pose.
if (PortalViews.ready(id)) PortalViews.submit(id, pose, collector, radius, open, 0x7FE8FF);
```

- **center** is the middle of the surface in the world, and **facing** is the side that people walk in from.
- **arrival** is the way they look when they come out, and **height** is how far the middle is above the floor at the landing place.
- To let players look in from behind as well, turn both `facing` and `arrival` around when the camera is on that side. `GateAnchorRenderer`
  is a short example.
- **radius** is in blocks. **open** goes from 0 to 1. The portal bursts open on the way, and 1 is calm.
- The last value is the colour of the edge.

`PortalViews` is a client class, so only use it from client code. A feed only shows: moving players through is up to you, with
`entity.teleport`. The view has the blocks, the light and the sky of the other side as they were when it was sent. It does not show
creatures, chests and other block entities, or later changes. Each view draws the world a second time, so keep the number of
chunks low and close feeds that nobody needs.

## Effects and shader packs

Iris leaves out everything in the world that is drawn with a shader it does not know. Aura takes care of `RenderTypes.debugQuads()`:
with a shader pack on, those draws wait until the pack is done and then go on top of its picture. They are still hidden by what stands
in front of them. If you make a `RenderPipeline` of your own, ask for the same where you register it:

```java
AfterShaders.add(MY_PIPELINE);
```

These effects look the same as without a shader pack, so they get none of its bloom or fog. `AfterShaders` is a client class.

## A guidebook

`data/example/aura/guide/example.json`:

```json
{
  "title": { "translate": "guide.example.example" },
  "subtitle": { "translate": "guide.example.subtitle" },
  "color": "#C8102E",
  "chapters": [
    {
      "id": "start",
      "section": { "translate": "guide.example.section.basics" },
      "title": { "translate": "guide.example.start" },
      "icon": { "id": "example:mark_1_helmet" },
      "pages": [
        { "text": { "translate": "guide.example.start.1" } },
        {
          "text": { "translate": "guide.example.start.2" },
          "machine": ["example:suit_fabricator/mark_1_helmet"]
        }
      ]
    }
  ]
}
```

**section** is optional. It puts a heading above that chapter in the list, for it and the chapters after it. A book holds up to 512 chapters,
with up to 64 pages each.

A page can show up to 4 `machine` recipes, by id. It can also draw a crafting recipe with `crafting`, which has a `grid` of nine
ingredients, row by row with `{}` for an empty slot, and a `result`.

The book itself is Aura's item with the `aura:guide` component, so it needs a recipe but no Java:

```json
{
  "type": "minecraft:crafting_shapeless",
  "ingredients": ["aura:guidebook", "minecraft:redstone"],
  "result": { "id": "aura:guidebook", "components": { "aura:guide": "example:example" } }
}
```

## Achievements

Achievements are normal Minecraft advancements. For things only Aura knows about, use its trigger:

```json
"criteria": {
  "done": { "trigger": "aura:event", "conditions": { "event": "suited_up" } }
}
```

The events are `read_guide`, `sampled_dna`, `injected_by_hand`, `genetic_infuser`, `side_effect`, `suited_up` (a suit went on),
`gate_built`, `gate_trip` (through a ring gate), `skill` and `all_skills`. Java can send its own with
`ModTriggers.EVENT.get().trigger(player, "example:event")`.

## New machines

A new kind of machine needs Java. Extend `StationBlock` for one block or `LargeStationBlock` for a bigger one, and use
`EnergyStore` for its power. Register NeoForge's block energy capability for it, and cable will connect to it.

To give it a running sound, register one named after the block with `_loop` on the end, such as `example:arc_furnace_loop`. Aura plays it
while the block's `lit` state is true.

## New kinds of ability

Write a record with a codec for its settings, and register the codec. JSON powers can then use it as `example:launch`.

```java
public record LaunchAbility(float height) implements Ability {
    public static final MapCodec<LaunchAbility> CODEC =
            Codec.FLOAT.fieldOf("height").xmap(LaunchAbility::new, LaunchAbility::height);

    @Override
    public MapCodec<LaunchAbility> codec() {
        return CODEC;
    }

    @Override
    public void start(AbilityContext context) {
        // Runs on the server when the key is pressed.
    }
}
```

```java
public static final DeferredRegister<MapCodec<? extends Ability>> TYPES =
        DeferredRegister.create(AuraRegistries.ABILITY_TYPE, "example");

static {
    TYPES.register("launch", () -> LaunchAbility.CODEC);
}
```

Override `canStart` for an ability that cannot always be used. If it returns false, nothing is spent and no cooldown begins, so tell the
player why from there. When something fails later on, `PowerManager.clearCooldown` makes the ability ready again.

Call `TYPES.register(modBus)` in the mod's constructor. A press ability only gets `start`. The others get `start`, then `tick`
every tick, then `stop`. One ability object is shared by every player, so never store anything about a player in it.

If the ability should look like something, name an animation by overriding `animation()`. For a flash or a ring when it goes off,
call `AbilityEffects.register(LaunchAbility.class, (player, entry, color) -> ...)` in the addon's client class.

## Animations

An animation is a JSON file in NeoForge's format, at `assets/<addon>/neoforge/animations/entity/<name>.json`, and is used as
`<addon>:<name>`. Aura's own are good ones to start from. They work on every player, with any armour.

- The bones are `head`, `body`, `right_arm`, `left_arm`, `right_leg` and `left_leg`, plus `torso`, which bends everything above the hips,
  and `root`, which turns the whole body around the hips.
- Angles replace what the game does with a bone. A bone that the file leaves out keeps moving as usual.
- Add `_aim` to a bone, such as `right_arm_aim`, to make it follow where the player looks.

| Use | File |
|---|---|
| An ability | any name, set with `animation` |
| Flight with the `style` `example:flight/jet` | `flight/jet_hover`, `flight/jet_cruise` and `flight/jet_boost` |
| A suit-up style `example:drones` | `suit_up/drones`, and `suit_up/drones_front` for stepping in from the front, which is optional |

To play one from Java, use `PowerManager.animate(player, id)` on the server.

## Suit-up styles

A style decides where every plate of a suit is at each moment. Aura cuts the armour into plates, plays the style backwards when the
suit comes off, and handles the camera. Register it in the addon's client class:

```java
SuitStyle.register(Identifier.parse("example:drones"), new SuitStyle() {
    @Override
    public float plateSize() {
        return 4;
    }

    @Override
    public void place(SuitPlate plate, Moment moment, SuitPlate.Placement out) {
        // Plates higher up start later. Each one drops down from above.
        float t = moment.part(plate.height() * 0.7F, 0.3F);
        out.hidden = t == 0;
        out.inModel.translate(0, -3 * (1 - SuitStyle.easeOut(t)), 0);
        out.glow = 1 - t;
    }
});
```

`draw` can add things around the player, such as robot arms, and `cues` adds sounds at points in the sequence.

## Sounds

`sound` on `aura:energy_blast` is the id of one sound. On `aura:flight` and `aura:energy_beam` it is the start of several ids, so
`"sound": "example:mark_2_flight"` uses these:

| Ability | Sounds |
|---|---|
| `aura:flight` | `_start`, `_loop` while hovering, `_boost` at speed, `_stop` |
| `aura:energy_beam` | `_on`, `_loop`, `_off` |

Register them as sound events and list them in the addon's `sounds.json`. Loops need to be mono and end where they begin. Aura fades
between hovering and boosting by speed.

An addon can also give one player other jets than their power has, for example because they picked them for their suit. Register a picker
in the addon's client class. It gets every player who flies, on every tick, and returns the start of the ids, or nothing for the usual ones:

```java
FlightSounds.register(player -> MySuits.pickedJets(player));  // Optional<Identifier>
```

Aura's own sounds can be used in `cues` and in code. The full list is in `assets/aura/sounds.json`. Useful ones for suits are `aura:clamp`,
`aura:servo`, `aura:nanites`, `aura:whoosh`, `aura:power_up`, `aura:power_down` and `aura:equip`.

## Suit displays

A display draws what the wearer sees, in place of Aura's own. Register it in the addon's client class and name it in the suit's `display`:

```java
SuitDisplay.register(Identifier.parse("example:helmet"), (g, context) -> {
    float charge = context.maxEnergy() > 0 ? context.energy() / context.maxEnergy() : 0;
    Stroke.arc(g, g.guiWidth() / 2F, g.guiHeight() / 2F, 40, 180, 180 + 90 * charge, 2, 0xFF46C8FF, 0xFF46C8FF);
});
```

The `context` has the abilities with their keys and cooldowns, the condition of each piece, and `boot`, which goes from 0 to 1 in the
two seconds after the suit goes on. `VisorDisplay` in Aura is a full example.

## Menu and display colours

Players can pick a colour for all menus and one for the helmet display, with the colour wheel button that Aura adds next to every
`HelpButton`. A screen of an addon follows along when it reads the colour while it draws, and never copies it into a constant:

| Use | For |
|---|---|
| `Ui.ACCENT` | whatever is chosen, and buttons. `HoloButton`s made with it follow by themselves |
| `Ui.over(Ui.ACCENT)` | letters on top of it, white or dark |
| `Ui.accentInk()` | words in this colour on white |
| `Ui.tint()` | the pale background of what is chosen or under the mouse |
| `Ui.edge()`, `Ui.energy()` | bright lines, and gauges for energy |
| `UiColors.display(own)` | the main colour of a `SuitDisplay`. Gives `own` until the player picks one |
| `UiColors.displaySecond(own)` | its second colour, if it has two |

Warnings, and colours that mean something, should stay as they are. The colour in a guidebook's JSON is only used until the player picks
one for the menus. Addons built against Aura 0.9.5 or older have the old teal built in, and need to be built again.
The right 36 pixels of a window's title bar belong to the two buttons.

## The aurium shine

Aurium items have a slow blue shine in place of the purple one. Any item can have it with this model in `assets/<addon>/items/`:

```json
{ "model": { "type": "aura:shimmer", "model": "example:item/mark_1_helmet" } }
```

It shows when the item has an enchantment glint. Aurium always has one, from the component `minecraft:enchantment_glint_override`.

For worn armour, call `Shimmer.registerArmor(texture, Shimmer.ARMOR)` in the addon's client class, with the full path of the texture of
the armour's first layer, such as `example:textures/entity/equipment/humanoid/mark_1.png`. The leggings have a texture of their own under
`humanoid_leggings`. The armour then shows the blue shine when it has an enchantment glint.

Code that draws armour itself has to draw the shine as a second pass. `Shimmer.armor(texture)` is only the glint, or the game's own one for
a texture that is not registered, and it shows where the armour was drawn with `RenderTypes.armorCutoutNoCull` just before:

```java
collector.order(0).submitModel(model, state, pose, RenderTypes.armorCutoutNoCull(texture), light, OverlayTexture.NO_OVERLAY, -1, null, outline, null);
if (stack.hasFoil()) {
    collector.order(1).submitModel(model, state, pose, Shimmer.armor(texture), light, OverlayTexture.NO_OVERLAY, -1, null, outline, null);
}
```

## JEI

Your `aura:machine` recipes, blueprints and genes show up in JEI without any work, with the `use` and `find` texts as tooltips. For a
machine or a recipe type of your own, write a JEI plugin. `AuraJeiPlugin.MACHINES` has the JEI recipe type of each Aura machine, so you
can add your own block as a place to craft its recipes:

```java
@Override
public void registerRecipeCatalysts(IRecipeCatalystRegistration registration) {
    registration.addCraftingStation(AuraJeiPlugin.MACHINES.get(MachineKind.FORGE), MyBlocks.BIG_FORGE);
}
```
