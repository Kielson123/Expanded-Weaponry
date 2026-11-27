package com.kielson.datagen;

import com.kielson.client.ClientItemHelper;
import com.kielson.item.ExpandedWeaponryItems;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.models.BlockModelGenerators;
import net.minecraft.data.models.ItemModelGenerators;
import net.minecraft.data.models.model.ModelTemplates;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ShieldItem;

import static com.kielson.ExpandedWeaponry.MOD_ID;

@Environment(EnvType.CLIENT)
public class ExpandedWeaponryModelProvider extends FabricModelProvider {
    public ExpandedWeaponryModelProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockStateModelGenerator) {}

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerator) {
        for (Item item : ExpandedWeaponryItems.Groups.DAGGERS) {
            itemModelGenerator.generateFlatItem(item, ModelTemplates.FLAT_HANDHELD_ITEM);
        }
        for (Item item : ExpandedWeaponryItems.Groups.HEAVY_HELMETS) {
            itemModelGenerator.generateFlatItem(item, ModelTemplates.FLAT_ITEM);
        }
        for (Item item : ExpandedWeaponryItems.Groups.HEAVY_CHESTPLATES) {
            itemModelGenerator.generateFlatItem(item, ModelTemplates.FLAT_ITEM);
        }
        for (Item item : ExpandedWeaponryItems.Groups.HEAVY_LEGGINGS) {
            itemModelGenerator.generateFlatItem(item, ModelTemplates.FLAT_ITEM);
        }
        for (Item item : ExpandedWeaponryItems.Groups.HEAVY_BOOTS) {
            itemModelGenerator.generateFlatItem(item, ModelTemplates.FLAT_ITEM);
        }
        for (Item item : ExpandedWeaponryItems.Groups.SHIELDS) {
            ClientItemHelper.generateShield(
                    itemModelGenerator,
                    MOD_ID,
                    BuiltInRegistries.ITEM.getKey(item).getPath(),
                    (ShieldItem) item
            );
        }
    }
}
