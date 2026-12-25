package com.example.youraddon;

import com.mojang.logging.LogUtils;
import net.minecraft.resources.Identifier;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;

/** The start of your addon. You only change this file when a guide in docs/ says so. */
@Mod(AddonMain.MOD_ID)
public final class AddonMain {
    public static final String MOD_ID = "youraddon";
    /** Writes to the log: AddonMain.LOGGER.info("Hello"); */
    public static final Logger LOGGER = LogUtils.getLogger();

    public AddonMain(IEventBus bus) {
        AddonItems.ITEMS.register(bus);
        AddonItems.TABS.register(bus);
        AddonAbilities.TYPES.register(bus);
        AddonSounds.SOUNDS.register(bus);
    }

    /** The full id of something in your addon: id("frost") is "youraddon:frost". */
    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }
}
