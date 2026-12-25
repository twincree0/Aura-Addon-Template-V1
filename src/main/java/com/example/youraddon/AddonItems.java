package com.example.youraddon;

import dev.auramod.aura.blueprint.BlueprintItem;
import dev.auramod.aura.registry.AuraRegistries;
import dev.auramod.aura.registry.ModItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.registries.DeferredRegister;

/** The items of your addon. See docs/03-first-item.md and docs/04-first-suit.md. */
public final class AddonItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(AddonMain.MOD_ID);
    public static final DeferredRegister<CreativeModeTab> TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, AddonMain.MOD_ID);

    // ==== YOUR ITEMS GO BELOW THIS LINE ====


    // ==== AND ABOVE THIS LINE ====

    static {
        // The creative tab. It shows every item and blueprint of your addon by itself, and stays hidden while there are none.
        TABS.register("main", () -> CreativeModeTab.builder()
                .title(Component.translatable("itemGroup." + AddonMain.MOD_ID))
                .icon(() -> new ItemStack(ITEMS.getEntries().stream().findFirst()
                        .map(item -> (Item) item.get()).orElse(ModItems.AURA_CORE.get())))
                .displayItems((params, out) -> {
                    ITEMS.getEntries().forEach(item -> out.accept(item.get()));
                    params.holders().lookup(AuraRegistries.BLUEPRINT).ifPresent(all -> all.listElements()
                            .filter(blueprint -> blueprint.key().identifier().getNamespace().equals(AddonMain.MOD_ID))
                            .forEach(blueprint -> out.accept(BlueprintItem.of(blueprint.key()))));
                }).build());
    }

    private AddonItems() {}
}
