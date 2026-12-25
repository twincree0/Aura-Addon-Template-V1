package com.example.youraddon;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.equipment.EquipmentAssets;
import net.neoforged.neoforge.registries.DeferredItem;

/** A tool that makes the four pieces of a suit from one line in AddonItems. See docs/04-first-suit.md. */
public final class AddonSuits {
    /** Every suit piece of this addon. AddonClient uses it to show paint. */
    static final List<DeferredItem<Item>> PIECES = new ArrayList<>();

    /**
     * Registers name_helmet, name_chestplate, name_leggings and name_boots, and returns them in that order.
     *
     * @param durability          how much it takes before it is worn out. Iron armour has 15, diamond 33
     * @param helmet              armour points of the helmet. The next three are for the other pieces. Diamond has 3, 8, 6, 3
     * @param toughness           how well each piece holds against hard hits. Diamond has 2
     * @param knockbackResistance how much of a push each piece takes away, from 0 to 1. Netherite has 0.1
     * @param repairedWith        the item tag that repairs it on an anvil, such as "c:ingots/aurium"
     */
    static List<DeferredItem<Item>> add(String name, int durability, int helmet, int chestplate, int leggings, int boots,
                                        float toughness, float knockbackResistance, String repairedWith) {
        Map<ArmorType, Integer> defense = Map.of(ArmorType.HELMET, helmet, ArmorType.CHESTPLATE, chestplate,
                ArmorType.LEGGINGS, leggings, ArmorType.BOOTS, boots);
        ArmorMaterial material = new ArmorMaterial(durability, defense, 12, SoundEvents.ARMOR_EQUIP_IRON, toughness, knockbackResistance,
                TagKey.create(Registries.ITEM, Identifier.parse(repairedWith)), ResourceKey.create(EquipmentAssets.ROOT_ID, AddonMain.id(name)));
        List<DeferredItem<Item>> pieces = List.of(piece(name, material, ArmorType.HELMET), piece(name, material, ArmorType.CHESTPLATE),
                piece(name, material, ArmorType.LEGGINGS), piece(name, material, ArmorType.BOOTS));
        PIECES.addAll(pieces);
        return pieces;
    }

    private static DeferredItem<Item> piece(String name, ArmorMaterial material, ArmorType type) {
        return AddonItems.ITEMS.registerSimpleItem(name + "_" + type.getName(), p -> p.humanoidArmor(material, type));
    }

    private AddonSuits() {}
}
