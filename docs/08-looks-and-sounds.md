# 8. Looks and sounds

Pick what you need. The parts do not build on each other, but they use the powers and the suit from guides 2, 4 and 7. Code in this guide goes into `AddonClient.java`, which only runs for
players and not on a server. Never use a class with `client` in its name anywhere else, or servers crash.

## A key of its own

Aura has five keys for abilities. A sixth ability needs a key of its own, and so does one that should always be on the same key.

**Between the lines in:** `src/main/java/com/example/youraddon/AddonClient.java`

```java
        bus.addListener((RegisterKeyMappingsEvent event) -> {
            KeyMapping.Category category = new KeyMapping.Category(AddonMain.id("keys"));
            event.registerCategory(category);
            event.register(new KeyMapping("key.youraddon.nova", KeyConflictContext.IN_GAME, InputConstants.Type.KEYSYM, InputConstants.KEY_Y, category));
        });
```

**With the imports in:** `src/main/java/com/example/youraddon/AddonClient.java`

```java
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.client.settings.KeyConflictContext;
```

**At the start of:** `src/main/resources/assets/youraddon/lang/en_us.json`

```json
  "key.category.youraddon.keys": "Your Addon",
  "key.youraddon.nova": "Frost Nova",
```

Then add this line to the ability in the power's JSON, for example to `nova` in `blizzard.json`, below its `"energy"`:

```json
"key": "key.youraddon.nova",
```

`KEY_Y` is the key that it starts with. Choose one that is free: Curios uses **G** and Aura **R**, **Z**, **V**, **B**, **N**, **J**, **K** and **H**. Players can change it under **Options > Controls**.

Do not check the key yourself. Aura does that.

## An effect for your ability

This runs for everybody who sees the player use the ability. It adds a ring of snow to the Frost Nova:

**Between the lines in:** `src/main/java/com/example/youraddon/AddonClient.java`

```java
        AbilityEffects.register(FrostNovaAbility.class, (player, entry, color) -> {
            for (int i = 0; i < 60; i++) {
                double angle = i * Math.PI / 30;
                player.level().addParticle(ParticleTypes.CLOUD, player.getX(), player.getY() + 0.2, player.getZ(), Math.cos(angle) * 0.6, 0, Math.sin(angle) * 0.6);
            }
        });
```

**With the imports in:** `src/main/java/com/example/youraddon/AddonClient.java`

```java
import dev.auramod.aura.client.AbilityEffects;
import net.minecraft.core.particles.ParticleTypes;
```

## Sounds

A sound needs a line of Java, an entry in `sounds.json`, and a file. This one plays a sound that Minecraft already has, higher than usual:

**Between the lines in:** `src/main/java/com/example/youraddon/AddonSounds.java`

```java
    public static final DeferredHolder<SoundEvent, SoundEvent> ICE_SHOT = sound("ice_shot");
```

**New file:** `src/main/resources/assets/youraddon/sounds.json`

```json
{
  "ice_shot": {
    "subtitle": "subtitles.youraddon.ice_shot",
    "sounds": [
      { "name": "minecraft:block.glass.break", "type": "event", "pitch": 1.4 }
    ]
  }
}
```

**At the start of:** `src/main/resources/assets/youraddon/lang/en_us.json`

```json
  "subtitles.youraddon.ice_shot": "Ice shatters",
```

To use a sound of your own, save it as `assets/youraddon/sounds/ice_shot.ogg` and write `"sounds": ["youraddon:ice_shot"]`. It has to be an **OGG Vorbis** file with **one channel (mono)**.
The free program [Audacity](https://www.audacityteam.org) saves those. Stereo sounds play everywhere at the same loudness.

Shots take a sound in their settings:

```json
"ability": { "type": "aura:energy_blast", "damage": 6, "sound": "youraddon:ice_shot" }
```

In Java, use `context.level().playSound(null, player.blockPosition(), AddonSounds.ICE_SHOT.get(), SoundSource.PLAYERS, 1, 1);`. The last two numbers are loudness and pitch.
[The reference](reference.md#sounds) has the sounds of flying and of beams, which come in several parts.

## An animation

This one throws both arms up and takes them down again.

**New file:** `src/main/resources/assets/youraddon/neoforge/animations/entity/arms_up.json`

```json
{
  "length": 0.8,
  "loop": false,
  "animations": [
    {
      "bone": "right_arm",
      "target": "minecraft:rotation",
      "keyframes": [
        { "timestamp": 0, "target": [0, 0, 0], "interpolation": "minecraft:catmullrom" },
        { "timestamp": 0.2, "target": [-170, 0, 15], "interpolation": "minecraft:catmullrom" },
        { "timestamp": 0.5, "target": [-170, 0, 15], "interpolation": "minecraft:catmullrom" },
        { "timestamp": 0.8, "target": [0, 0, 0], "interpolation": "minecraft:catmullrom" }
      ]
    },
    {
      "bone": "left_arm",
      "target": "minecraft:rotation",
      "keyframes": [
        { "timestamp": 0, "target": [0, 0, 0], "interpolation": "minecraft:catmullrom" },
        { "timestamp": 0.2, "target": [-170, 0, -15], "interpolation": "minecraft:catmullrom" },
        { "timestamp": 0.5, "target": [-170, 0, -15], "interpolation": "minecraft:catmullrom" },
        { "timestamp": 0.8, "target": [0, 0, 0], "interpolation": "minecraft:catmullrom" }
      ]
    }
  ]
}
```

**timestamp** is in seconds and **target** holds angles: forwards and back, turning, and sideways. The bones are `head`, `body`, `right_arm`, `left_arm`, `right_leg`, `left_leg`, `torso` and
`root`.

Any ability can use it, with this line next to its `"activation"`:

```json
"animation": "youraddon:arms_up",
```

## What you see from inside the suit

A display draws over the screen while the suit is on. This one has an arc on the left of the crosshair that empties with the energy, and the number below it:

**Between the lines in:** `src/main/java/com/example/youraddon/AddonClient.java`

```java
        SuitDisplay.register(AddonMain.id("frost"), (graphics, context) -> {
            float full = context.maxEnergy() > 0 ? context.energy() / context.maxEnergy() : 0;
            float x = graphics.guiWidth() / 2F, y = graphics.guiHeight() / 2F;
            // Colours are 0xFF and then the same six letters as in JSON.
            Stroke.arc(graphics, x, y, 40, 135, 225, 2, 0x409FE8FF, 0x409FE8FF);
            Stroke.arc(graphics, x, y, 40, 135, 135 + 90 * full, 2, 0xFF9FE8FF, 0xFFFFFFFF);
            graphics.centeredText(Minecraft.getInstance().font, Math.round(context.energy()) + "", (int) x, (int) y + 46, 0xFF9FE8FF);
        });
```

**With the imports in:** `src/main/java/com/example/youraddon/AddonClient.java`

```java
import dev.auramod.aura.client.Stroke;
import dev.auramod.aura.client.SuitDisplay;
import net.minecraft.client.Minecraft;
```

The suit asks for it with this line in `suit/frost.json`:

```json
"display": "youraddon:frost",
```

It takes the place of Aura's whole display, abilities and their keys included. `context.abilities()` has them, so that you can draw them yourself.

## How the suit goes on

Aura cuts a suit into small plates. A suit-up style says where each plate is at every moment, from the start to the end. In this one, plates fall from the sky, feet first:

**Between the lines in:** `src/main/java/com/example/youraddon/AddonClient.java`

```java
        SuitStyle.register(AddonMain.id("snowfall"), new SuitStyle() {
            @Override
            public float plateSize() {
                return 4;
            }

            @Override
            public void place(SuitPlate plate, Moment moment, SuitPlate.Placement out) {
                // Goes from 0 to 1 for each plate. Plates higher up start later.
                float t = moment.part(plate.height() * 0.6F + plate.random() * 0.1F, 0.3F);
                out.hidden = t == 0;
                out.inModel.translate(0, -3 * (1 - SuitStyle.easeOut(t)), 0);
                out.glow = 1 - t;
            }
        });
```

**With the imports in:** `src/main/java/com/example/youraddon/AddonClient.java`

```java
import dev.auramod.aura.client.suitup.SuitPlate;
import dev.auramod.aura.client.suitup.SuitStyle;
```

Put the suit on and try it with `/aura suitup youraddon:snowfall`. If you like it, write it as the `style` in the suit's JSON.

## More

[The reference](reference.md) also has blasters, energy blades and grappling hooks, powers from rings, machines, places for the ring gate, portals, menu colours and JEI.

Next: [9. When something is wrong](09-when-something-is-wrong.md)
