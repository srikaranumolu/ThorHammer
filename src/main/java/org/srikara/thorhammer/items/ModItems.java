package org.srikara.thorhammer.items;

import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.minecraft.util.Rarity;

public class ModItems {
    public static final Item MJOLNIR = registerMjolnir();
    public static final Item URU = registerItem("uru", true);

    private static Item registerItem(String name, boolean shiny) {
        Identifier id = Identifier.of("thorhammer", name);
        RegistryKey<Item> key = RegistryKey.of(RegistryKeys.ITEM, id);
        Item.Settings settings = new Item.Settings()
                .registryKey(key)
                .rarity(Rarity.EPIC)
                .component(DataComponentTypes.ENCHANTMENT_GLINT_OVERRIDE, shiny);
        return Registry.register(Registries.ITEM, key, new Item(settings));
    }

    private static Item registerMjolnir() {
        Identifier id = Identifier.of("thorhammer", "mjolnir");
        RegistryKey<Item> key = RegistryKey.of(RegistryKeys.ITEM, id);
        Item.Settings settings = new Item.Settings()
                .registryKey(key)
                .rarity(Rarity.EPIC)
                .component(DataComponentTypes.ENCHANTMENT_GLINT_OVERRIDE, true);
        return Registry.register(Registries.ITEM, key, new MjolnirItem(settings));
    }

    public static void registerModItems() {
        // empty
    }
}
