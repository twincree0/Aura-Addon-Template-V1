# 7. New abilities in Java

Try the ability types that Aura has first ([list](reference.md#powers)). If yours is not among them, write it here. This guide makes two: a burst that freezes
everything around you, and a breath of cold air for as long as you hold the key.

An ability is a small file with two parts: its **settings**, which a power's JSON fills in, and **what it does**.

## One press: Frost Nova

Right-click the folder with `AddonMain` in it and choose **New > Java Class**.

**New file:** `src/main/java/com/example/youraddon/FrostNovaAbility.java`

```java
package com.example.youraddon;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import dev.auramod.aura.Aura;
import dev.auramod.aura.ability.Ability;
import dev.auramod.aura.ability.AbilityContext;
import dev.auramod.aura.ability.AuraDamage;
import dev.auramod.aura.ability.Raycast;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;

/** Hurts and slows every creature around the player. */
public record FrostNovaAbility(float radius, float damage, int seconds) implements Ability {
    // The settings. Each line has the name in the JSON, the value if it is left out, and the smallest and largest value.
    public static final MapCodec<FrostNovaAbility> CODEC = RecordCodecBuilder.mapCodec(i -> i.group(
            Codec.floatRange(1, 32).optionalFieldOf("radius", 6F).forGetter(FrostNovaAbility::radius),
            Codec.floatRange(0, 1000).optionalFieldOf("damage", 4F).forGetter(FrostNovaAbility::damage),
            Codec.intRange(1, 60).optionalFieldOf("seconds", 5).forGetter(FrostNovaAbility::seconds)
    ).apply(i, FrostNovaAbility::new));

    @Override
    public MapCodec<FrostNovaAbility> codec() {
        return CODEC;
    }

    /** What the body does. This is one of Aura's animations. */
    @Override
    public Identifier animation() {
        return Aura.id("ground_slam");
    }

    /** Runs once, when the key is pressed. */
    @Override
    public void start(AbilityContext context) {
        ServerPlayer player = context.player();
        for (LivingEntity target : context.level().getEntitiesOfClass(LivingEntity.class, player.getBoundingBox().inflate(radius), Raycast::canHit)) {
            if (target == player || target.distanceTo(player) > radius) continue;
            // strength() grows with the player's skills and modules.
            target.hurtServer(context.level(), AuraDamage.energy(player, player), damage * context.strength());
            target.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, seconds * 20, 3));
            target.setTicksFrozen(target.getTicksRequiredToFreeze() + seconds * 20);
        }
        context.level().sendParticles(ParticleTypes.SNOWFLAKE, player.getX(), player.getY() + 0.5, player.getZ(), 200, radius / 2, 0.3, radius / 2, 0.05);
        context.level().playSound(null, player.blockPosition(), SoundEvents.PLAYER_HURT_FREEZE, SoundSource.PLAYERS, 1, 0.7F);
    }
}
```

## As long as you hold: Cold Breath

`tick` runs 20 times a second while the ability is on.

**New file:** `src/main/java/com/example/youraddon/ColdBreathAbility.java`

```java
package com.example.youraddon;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import dev.auramod.aura.ability.Ability;
import dev.auramod.aura.ability.AbilityContext;
import dev.auramod.aura.ability.AuraDamage;
import dev.auramod.aura.ability.Raycast;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;

/** Cold air that hurts whatever is in front of the player. It has only one setting, so its codec is shorter. */
public record ColdBreathAbility(float damage) implements Ability {
    public static final MapCodec<ColdBreathAbility> CODEC = Codec.floatRange(0, 1000).optionalFieldOf("damage", 2F)
            .xmap(ColdBreathAbility::new, ColdBreathAbility::damage);
    private static final double RANGE = 6;

    @Override
    public MapCodec<ColdBreathAbility> codec() {
        return CODEC;
    }

    @Override
    public void tick(AbilityContext context) {
        ServerPlayer player = context.player();
        Vec3 look = player.getLookAngle();
        Vec3 mouth = player.getEyePosition().add(look.scale(0.6));
        // With a count of 0, the next three numbers are the way that the particle flies.
        for (int i = 0; i < 4; i++) {
            Vec3 way = look.offsetRandom(player.getRandom(), 0.5F);
            context.level().sendParticles(ParticleTypes.SNOWFLAKE, mouth.x, mouth.y - 0.2, mouth.z, 0, way.x, way.y, way.z, 0.6);
        }
        // Damage only twice a second.
        if (context.ticks() % 10 != 0) return;
        for (LivingEntity target : context.level().getEntitiesOfClass(LivingEntity.class, player.getBoundingBox().inflate(RANGE), Raycast::canHit)) {
            Vec3 to = target.getEyePosition().subtract(player.getEyePosition());
            // 1 is straight ahead and 0 is to the side.
            if (target == player || to.length() > RANGE || to.normalize().dot(look) < 0.8 || !player.hasLineOfSight(target)) continue;
            target.hurtServer(context.level(), AuraDamage.energy(player, player), damage * context.strength());
            target.setTicksFrozen(target.getTicksFrozen() + 40);
        }
    }
}
```

## Tell Aura about them

**Between the lines in:** `src/main/java/com/example/youraddon/AddonAbilities.java`

```java
        TYPES.register("frost_nova", () -> FrostNovaAbility.CODEC);
        TYPES.register("cold_breath", () -> ColdBreathAbility.CODEC);
```

## Use them

From now on, `youraddon:frost_nova` and `youraddon:cold_breath` work in every power, like Aura's own. Here is a power that has both:

**New file:** `src/main/resources/data/youraddon/aura/power/blizzard.json`

```json
{
  "name": { "translate": "power.youraddon.blizzard" },
  "icon": "aura:gui/ability/shockwave",
  "color": "#D8F4FF",
  "kind": "innate",
  "group": "mutation",
  "energy": { "max": 100, "regen": 0.4, "delay": 30 },
  "abilities": [
    {
      "id": "nova",
      "title": { "translate": "power.youraddon.blizzard.nova" },
      "icon": "aura:gui/ability/shockwave",
      "activation": "press",
      "cooldown": 100,
      "energy": 30,
      "ability": { "type": "youraddon:frost_nova", "radius": 7, "damage": 6 }
    },
    {
      "id": "breath",
      "title": { "translate": "power.youraddon.blizzard.breath" },
      "icon": "aura:gui/ability/beam",
      "activation": "hold",
      "energy": 0.8,
      "ability": { "type": "youraddon:cold_breath" }
    }
  ]
}
```

**At the start of:** `src/main/resources/assets/youraddon/lang/en_us.json`

```json
  "power.youraddon.blizzard": "Blizzard",
  "power.youraddon.blizzard.nova": "Frost Nova",
  "power.youraddon.blizzard.nova.desc": "Freezes everything around you.",
  "power.youraddon.blizzard.breath": "Cold Breath",
  "power.youraddon.blizzard.breath.desc": "Hold to breathe out cold air.",
```

Start the game again. Both powers are in the group `mutation`, so take the first one away before you add the second:

```
/aura power remove @s youraddon:frost
/aura power add @s youraddon:blizzard
```

## What you can use

| Method | When it runs |
|---|---|
| `canStart` | Before a press counts. Return `false`, and no energy is used and no cooldown starts |
| `start` | Once, when the ability begins |
| `tick` | Every tick while a hold, toggle or passive ability runs |
| `stop` | Once, when that ends |

| In `context` | What it is |
|---|---|
| `player()`, `level()` | Who uses it, and the world they are in |
| `ticks()` | How long it has been running |
| `strength()` | Multiply your damage with this, so that skills count |
| `color()` | The colour of the power, or the paint of the suit |
| `drain(5)` | Takes 5 more energy. Returns `false` if there is not enough |

| From Aura | What it does |
|---|---|
| `Motion.push(player, new Vec3(0, 1, 0))` | Moves a player. Setting their speed yourself does not work |
| `Raycast.look(player, 32, 1)` | What the player looks at, up to 32 blocks away |
| `AuraDamage.energy(player, player)` | Damage from an ability, as `hurtServer` wants it |
| `SuitManager.worn(player)` | The suit that a player wears |
| `PowerManager.animate(player, id)` | Plays an animation on a player |

**One rule:** never keep something about a player in the ability itself. There is only one ability for all players, so they would share it.

Next: [8. Looks and sounds](08-looks-and-sounds.md)
