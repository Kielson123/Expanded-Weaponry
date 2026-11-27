package com.kielson.item;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.*;

import static com.kielson.ExpandedWeaponry.MOD_ID;

public class ExpandedWeaponryItemGroups {

    public static final ResourceKey<CreativeModeTab> EXPANDED_WEAPONRY_KEY = ResourceKey.create(
            BuiltInRegistries.CREATIVE_MODE_TAB.key(), ResourceLocation.fromNamespaceAndPath(MOD_ID, "expanded_weaponry")
    );

    public static final CreativeModeTab EXPANDED_WEAPONRY_TAB = FabricItemGroup.builder()
            .icon(() -> new ItemStack(ExpandedWeaponryItems.GOLDEN_HAMMER)).title(Component.translatable("itemGroup." + MOD_ID))
            .displayItems((params, output) -> {
                for (Item daggerItem : ExpandedWeaponryItems.Groups.DAGGERS) {
                    output.accept(daggerItem);
                }
                for (Item hammerItem : ExpandedWeaponryItems.Groups.HAMMERS) {
                    output.accept(hammerItem);
                }
                for (Item spearItem : ExpandedWeaponryItems.Groups.SPEARS) {
                    output.accept(spearItem);
                }
                for (Item twinBladeSwordItem : ExpandedWeaponryItems.Groups.TWIN_BLADE_SWORDS) {
                    output.accept(twinBladeSwordItem);
                }
                for (Item greatswordItem : ExpandedWeaponryItems.Groups.GREATSWORDS) {
                    output.accept(greatswordItem);
                }
                for (Item shieldItem : ExpandedWeaponryItems.Groups.SHIELDS) {
                    output.accept(shieldItem);
                }

                output.accept(ExpandedWeaponryItems.LONGBOW);
                output.accept(ExpandedWeaponryItems.SLINGSHOT);

                for (int i = 0; i < ExpandedWeaponryItems.Groups.HEAVY_HELMETS.length; i++) {
                    output.accept(ExpandedWeaponryItems.Groups.HEAVY_HELMETS[i]);
                    output.accept(ExpandedWeaponryItems.Groups.HEAVY_CHESTPLATES[i]);
                    output.accept(ExpandedWeaponryItems.Groups.HEAVY_LEGGINGS[i]);
                    output.accept(ExpandedWeaponryItems.Groups.HEAVY_BOOTS[i]);
                }
            }).build();

    private static void addItemsToCombat() {
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.COMBAT).register(content -> {
            for (Item daggerItem : ExpandedWeaponryItems.Groups.DAGGERS) {
                content.addBefore(Items.TRIDENT, daggerItem);
            }
            for (Item hammerItem : ExpandedWeaponryItems.Groups.HAMMERS) {
                content.addBefore(Items.TRIDENT, hammerItem);
            }
            for (Item spearItem : ExpandedWeaponryItems.Groups.SPEARS) {
                content.addBefore(Items.TRIDENT, spearItem);
            }
            for (Item twinBladeSwordItem : ExpandedWeaponryItems.Groups.TWIN_BLADE_SWORDS) {
                content.addBefore(Items.TRIDENT, twinBladeSwordItem);
            }
            for (Item greatswordItem : ExpandedWeaponryItems.Groups.GREATSWORDS) {
                content.addBefore(Items.TRIDENT, greatswordItem);
            }
            for (Item shieldItem : ExpandedWeaponryItems.Groups.SHIELDS) {
                content.addBefore(Items.LEATHER_HELMET, shieldItem);
            }

            content.addAfter(Items.BOW, ExpandedWeaponryItems.LONGBOW);
            content.addAfter(Items.CROSSBOW, ExpandedWeaponryItems.SLINGSHOT);

            for (int i = 0; i < ExpandedWeaponryItems.Groups.HEAVY_HELMETS.length; i++) {
                content.addBefore(Items.TURTLE_HELMET, ExpandedWeaponryItems.Groups.HEAVY_HELMETS[i]);
                content.addBefore(Items.TURTLE_HELMET, ExpandedWeaponryItems.Groups.HEAVY_CHESTPLATES[i]);
                content.addBefore(Items.TURTLE_HELMET, ExpandedWeaponryItems.Groups.HEAVY_LEGGINGS[i]);
                content.addBefore(Items.TURTLE_HELMET, ExpandedWeaponryItems.Groups.HEAVY_BOOTS[i]);
            }
        });
    }

    public static void initialize() {
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, EXPANDED_WEAPONRY_KEY, EXPANDED_WEAPONRY_TAB);
        addItemsToCombat();
    }
}
