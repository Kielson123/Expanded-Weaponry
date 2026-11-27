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
        var builder = this.valueLookupBuilder(tag);
        for (Item item : items) {
            builder.add(item);
        }
    }

    @Override
    protected void addTags(HolderLookup.Provider arg) {
        // Mod item tags
        addItems(ExpandedWeaponryTags.DAGGERS, ExpandedWeaponryItems.Groups.DAGGERS);
        addItems(ExpandedWeaponryTags.HAMMERS, ExpandedWeaponryItems.Groups.HAMMERS);
        addItems(ExpandedWeaponryTags.TWIN_BLADE_SWORDS, ExpandedWeaponryItems.Groups.TWIN_BLADE_SWORDS);
        addItems(ExpandedWeaponryTags.GREATSWORDS, ExpandedWeaponryItems.Groups.GREATSWORDS);
        addItems(ExpandedWeaponryTags.SHIELDS, ExpandedWeaponryItems.Groups.SHIELDS);
        addItems(ExpandedWeaponryTags.BOWS, ExpandedWeaponryItems.LONGBOW);
        addItems(ExpandedWeaponryTags.SLINGSHOT_PROJECTILES,
                Items.IRON_NUGGET, Items.GOLD_NUGGET, Items.COPPER_NUGGET, Items.FLINT);

        var heavyArmors = this.valueLookupBuilder(ExpandedWeaponryTags.HEAVY_ARMORS);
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

        this.valueLookupBuilder(ItemTags.SWORDS)
                .addTag(ExpandedWeaponryTags.DAGGERS)
                .addTag(ExpandedWeaponryTags.TWIN_BLADE_SWORDS)
                .addTag(ExpandedWeaponryTags.GREATSWORDS);

        this.valueLookupBuilder(ItemTags.BOW_ENCHANTABLE)
                .addTag(ExpandedWeaponryTags.BOWS);

        this.valueLookupBuilder(ItemTags.DURABILITY_ENCHANTABLE)
                .addTag(ExpandedWeaponryTags.BOWS)
                .addTag(ExpandedWeaponryTags.HAMMERS);

        this.valueLookupBuilder(ItemTags.SHARP_WEAPON_ENCHANTABLE)
                .addTag(ExpandedWeaponryTags.DAGGERS)
                .addTag(ExpandedWeaponryTags.HAMMERS)
                .addTag(ExpandedWeaponryTags.TWIN_BLADE_SWORDS)
                .addTag(ExpandedWeaponryTags.GREATSWORDS);
    }
}
