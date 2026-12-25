package com.example.youraddon;

import net.minecraft.core.registries.Registries;
import net.minecraft.sounds.SoundEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

/** The sounds of your addon. See docs/08-looks-and-sounds.md. */
public final class AddonSounds {
    public static final DeferredRegister<SoundEvent> SOUNDS = DeferredRegister.create(Registries.SOUND_EVENT, AddonMain.MOD_ID);

    // ==== YOUR SOUNDS GO BELOW THIS LINE ====


    // ==== AND ABOVE THIS LINE ====

    private static DeferredHolder<SoundEvent, SoundEvent> sound(String name) {
        return SOUNDS.register(name, () -> SoundEvent.createVariableRangeEvent(AddonMain.id(name)));
    }

    private AddonSounds() {}
}
