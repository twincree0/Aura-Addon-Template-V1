package com.example.youraddon;

import dev.auramod.aura.client.SuitPaint;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;

/** Everything that players see: keys, displays and effects. It does not run on a server. See docs/08-looks-and-sounds.md. */
@Mod(value = AddonMain.MOD_ID, dist = Dist.CLIENT)
public final class AddonClient {
    public AddonClient(IEventBus bus) {
        // Shows the paint of a suit platform on every suit of this addon.
        bus.addListener((RegisterClientExtensionsEvent event) -> AddonSuits.PIECES.forEach(piece -> event.registerItem(SuitPaint.INSTANCE, piece.get())));

        // ==== YOUR CODE GOES BELOW THIS LINE ====

        // ==== AND ABOVE THIS LINE ====
    }
}
