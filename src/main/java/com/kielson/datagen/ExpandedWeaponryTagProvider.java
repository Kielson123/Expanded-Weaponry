package com.kielson.datagen;

import com.kielson.ExpandedWeaponryTags;
import com.kielson.item.ExpandedWeaponryItems;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import org.jspecify.annotations.NonNull;

import java.util.concurrent.CompletableFuture;

public class ExpandedWeaponryTagProvider extends FabricTagsProvider.ItemTagsProvider {
    public ExpandedWeaponryTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> completableFuture) {
        super(output, completableFuture);
    }

    private void addItems(TagKey<Item> tag, Item... items) {
        var builder = this.builder(tag);
        for (Item item : items) {
            builder.add(item.builtInRegistryHolder().key());
        }
    }

    @Override
    protected void addTags(HolderLookup.@NonNull Provider arg) {
        // Mod item tags
        addItems(ExpandedWeaponryTags.DAGGERS, ExpandedWeaponryItems.Groups.DAGGERS);
        addItems(ExpandedWeaponryTags.HAMMERS, ExpandedWeaponryItems.Groups.HAMMERS);
        addItems(ExpandedWeaponryTags.TWIN_BLADE_SWORDS, ExpandedWeaponryItems.Groups.TWIN_BLADE_SWORDS);
        addItems(ExpandedWeaponryTags.GREATSWORDS, ExpandedWeaponryItems.Groups.GREATSWORDS);
        addItems(ExpandedWeaponryTags.SHIELDS, ExpandedWeaponryItems.Groups.SHIELDS);
        addItems(ExpandedWeaponryTags.BOWS, ExpandedWeaponryItems.LONGBOW);
        addItems(ExpandedWeaponryTags.SLINGSHOT_PROJECTILES,
                Items.IRON_NUGGET, Items.GOLD_NUGGET, Items.COPPER_NUGGET, Items.FLINT);

        var heavyArmors = this.builder(ExpandedWeaponryTags.HEAVY_ARMORS);
        for (int i = 0; i < ExpandedWeaponryItems.Groups.HEAVY_HELMETS.length; i++) {
            heavyArmors.add(ExpandedWeaponryItems.Groups.HEAVY_HELMETS[i].builtInRegistryHolder().key());
            heavyArmors.add(ExpandedWeaponryItems.Groups.HEAVY_CHESTPLATES[i].builtInRegistryHolder().key());
            heavyArmors.add(ExpandedWeaponryItems.Groups.HEAVY_LEGGINGS[i].builtInRegistryHolder().key());
            heavyArmors.add(ExpandedWeaponryItems.Groups.HEAVY_BOOTS[i].builtInRegistryHolder().key());
        }

        // Vanilla item tags
        addItems(ItemTags.HEAD_ARMOR, ExpandedWeaponryItems.Groups.HEAVY_HELMETS);
        addItems(ItemTags.CHEST_ARMOR, ExpandedWeaponryItems.Groups.HEAVY_CHESTPLATES);
        addItems(ItemTags.LEG_ARMOR, ExpandedWeaponryItems.Groups.HEAVY_LEGGINGS);
        addItems(ItemTags.FOOT_ARMOR, ExpandedWeaponryItems.Groups.HEAVY_BOOTS);

        this.builder(ItemTags.SWORDS)
                .addTag(ExpandedWeaponryTags.DAGGERS)
                .addTag(ExpandedWeaponryTags.TWIN_BLADE_SWORDS)
                .addTag(ExpandedWeaponryTags.GREATSWORDS);

        this.builder(ItemTags.BOW_ENCHANTABLE)
                .addTag(ExpandedWeaponryTags.BOWS);

        this.builder(ItemTags.DURABILITY_ENCHANTABLE)
                .addTag(ExpandedWeaponryTags.BOWS)
                .addTag(ExpandedWeaponryTags.HAMMERS);

        this.builder(ItemTags.SHARP_WEAPON_ENCHANTABLE)
                .addTag(ExpandedWeaponryTags.DAGGERS)
                .addTag(ExpandedWeaponryTags.HAMMERS)
                .addTag(ExpandedWeaponryTags.TWIN_BLADE_SWORDS)
                .addTag(ExpandedWeaponryTags.GREATSWORDS);
    }
}
