package com.example.youraddon;

import com.mojang.serialization.MapCodec;
import dev.auramod.aura.ability.Ability;
import dev.auramod.aura.registry.AuraRegistries;
import net.neoforged.neoforge.registries.DeferredRegister;

/** New kinds of ability, for when the ones in Aura are not enough. See docs/07-java-abilities.md. */
public final class AddonAbilities {
    public static final DeferredRegister<MapCodec<? extends Ability>> TYPES = DeferredRegister.create(AuraRegistries.ABILITY_TYPE, AddonMain.MOD_ID);

    static {
        // ==== YOUR ABILITIES GO BELOW THIS LINE ====

        // ==== AND ABOVE THIS LINE ====
    }

    private AddonAbilities() {}
}
