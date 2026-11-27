package com.kielson.datagen;

import com.kielson.ExpandedWeaponryTags;
import com.kielson.item.ExpandedWeaponryItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;

import java.util.concurrent.CompletableFuture;

public class ExpandedWeaponryTagProvider extends FabricTagProvider.ItemTagProvider {
    public ExpandedWeaponryTagProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> completableFuture) {
        super(output, completableFuture);
    }

    private void addItems(TagKey<Item> tag, Item... items) {
        FabricTagBuilder builder = this.getOrCreateTagBuilder(tag);
        for (Item item : items) {
            builder.add(item);
        }
    }

    @Override
    protected void addTags(HolderLookup.Provider arg) {
        // Mod item tags
        addItems(ExpandedWeaponryTags.DAGGERS, ExpandedWeaponryItems.Groups.DAGGERS);
        addItems(ExpandedWeaponryTags.HAMMERS, ExpandedWeaponryItems.Groups.HAMMERS);
        addItems(ExpandedWeaponryTags.SPEARS, ExpandedWeaponryItems.Groups.SPEARS);
        addItems(ExpandedWeaponryTags.TWIN_BLADE_SWORDS, ExpandedWeaponryItems.Groups.TWIN_BLADE_SWORDS);
        addItems(ExpandedWeaponryTags.GREATSWORDS, ExpandedWeaponryItems.Groups.GREATSWORDS);
        addItems(ExpandedWeaponryTags.SHIELDS, ExpandedWeaponryItems.Groups.SHIELDS);
        addItems(ExpandedWeaponryTags.BOWS, ExpandedWeaponryItems.LONGBOW);
        addItems(ExpandedWeaponryTags.SLINGSHOT_PROJECTILES,
                Items.IRON_NUGGET, Items.GOLD_NUGGET, Items.FLINT);

        FabricTagBuilder heavyArmors = this.getOrCreateTagBuilder(ExpandedWeaponryTags.HEAVY_ARMORS);
        for (int i = 0; i < ExpandedWeaponryItems.Groups.HEAVY_HELMETS.length; i++) {
            heavyArmors.add(ExpandedWeaponryItems.Groups.HEAVY_HELMETS[i]);
            heavyArmors.add(ExpandedWeaponryItems.Groups.HEAVY_CHESTPLATES[i]);
            heavyArmors.add(ExpandedWeaponryItems.Groups.HEAVY_LEGGINGS[i]);
            heavyArmors.add(ExpandedWeaponryItems.Groups.HEAVY_BOOTS[i]);
        }

        // Vanilla item tags
        addItems(ItemTags.HEAD_ARMOR, ExpandedWeaponryItems.Groups.HEAVY_HELMETS);
        addItems(ItemTags.CHEST_ARMOR, ExpandedWeaponryItems.Groups.HEAVY_CHESTPLATES);
        addItems(ItemTags.LEG_ARMOR, ExpandedWeaponryItems.Groups.HEAVY_LEGGINGS);
        addItems(ItemTags.FOOT_ARMOR, ExpandedWeaponryItems.Groups.HEAVY_BOOTS);

        this.getOrCreateTagBuilder(ItemTags.SWORDS)
                .forceAddTag(ExpandedWeaponryTags.DAGGERS)
                .forceAddTag(ExpandedWeaponryTags.TWIN_BLADE_SWORDS)
                .forceAddTag(ExpandedWeaponryTags.GREATSWORDS);

        this.getOrCreateTagBuilder(ItemTags.BOW_ENCHANTABLE)
                .forceAddTag(ExpandedWeaponryTags.BOWS);

        this.getOrCreateTagBuilder(ItemTags.DURABILITY_ENCHANTABLE)
                .forceAddTag(ExpandedWeaponryTags.BOWS)
                .forceAddTag(ExpandedWeaponryTags.HAMMERS)
                .forceAddTag(ExpandedWeaponryTags.SPEARS);

        this.getOrCreateTagBuilder(ItemTags.SHARP_WEAPON_ENCHANTABLE)
                .forceAddTag(ExpandedWeaponryTags.DAGGERS)
                .forceAddTag(ExpandedWeaponryTags.HAMMERS)
                .forceAddTag(ExpandedWeaponryTags.SPEARS)
                .forceAddTag(ExpandedWeaponryTags.TWIN_BLADE_SWORDS)
                .forceAddTag(ExpandedWeaponryTags.GREATSWORDS);
    }
}
