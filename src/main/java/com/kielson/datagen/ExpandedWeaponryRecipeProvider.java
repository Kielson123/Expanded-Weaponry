package com.kielson.datagen;

import com.kielson.item.ExpandedWeaponryItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;

import java.util.concurrent.CompletableFuture;

public class ExpandedWeaponryRecipeProvider extends FabricRecipeProvider {

    public ExpandedWeaponryRecipeProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    public void buildRecipes(RecipeOutput exporter) {
        // Daggers
        daggerRecipe(exporter, ExpandedWeaponryItems.WOODEN_DAGGER, ItemTags.PLANKS, "planks");
        daggerRecipe(exporter, ExpandedWeaponryItems.STONE_DAGGER, ItemTags.STONE_TOOL_MATERIALS, "stone");
        daggerRecipe(exporter, ExpandedWeaponryItems.IRON_DAGGER, Items.IRON_INGOT);
        daggerRecipe(exporter, ExpandedWeaponryItems.GOLDEN_DAGGER, Items.GOLD_INGOT);
        daggerRecipe(exporter, ExpandedWeaponryItems.DIAMOND_DAGGER, Items.DIAMOND);
        RecipeProvider.netheriteSmithing(exporter, ExpandedWeaponryItems.DIAMOND_DAGGER, RecipeCategory.COMBAT, ExpandedWeaponryItems.NETHERITE_DAGGER);

        // Hammers
        hammerRecipe(exporter, ExpandedWeaponryItems.WOODEN_HAMMER, ItemTags.PLANKS, "planks");
        hammerRecipe(exporter, ExpandedWeaponryItems.STONE_HAMMER, ItemTags.STONE_TOOL_MATERIALS, "stone");
        hammerRecipe(exporter, ExpandedWeaponryItems.IRON_HAMMER, Items.IRON_INGOT);
        hammerRecipe(exporter, ExpandedWeaponryItems.GOLDEN_HAMMER, Items.GOLD_INGOT);
        hammerRecipe(exporter, ExpandedWeaponryItems.DIAMOND_HAMMER, Items.DIAMOND);
        RecipeProvider.netheriteSmithing(exporter, ExpandedWeaponryItems.DIAMOND_HAMMER, RecipeCategory.COMBAT, ExpandedWeaponryItems.NETHERITE_HAMMER);

        // Spears
        spearRecipe(exporter, ExpandedWeaponryItems.WOODEN_SPEAR, ItemTags.PLANKS, "planks");
        spearRecipe(exporter, ExpandedWeaponryItems.STONE_SPEAR, ItemTags.STONE_TOOL_MATERIALS, "stone");
        spearRecipe(exporter, ExpandedWeaponryItems.IRON_SPEAR, Items.IRON_INGOT);
        spearRecipe(exporter, ExpandedWeaponryItems.GOLDEN_SPEAR, Items.GOLD_INGOT);
        spearRecipe(exporter, ExpandedWeaponryItems.DIAMOND_SPEAR, Items.DIAMOND);
        RecipeProvider.netheriteSmithing(exporter, ExpandedWeaponryItems.DIAMOND_SPEAR, RecipeCategory.COMBAT, ExpandedWeaponryItems.NETHERITE_SPEAR);

        // Twin Blade Swords
        twinBladeRecipe(exporter, ExpandedWeaponryItems.WOODEN_TWIN_BLADE_SWORD, ItemTags.PLANKS, "planks");
        twinBladeRecipe(exporter, ExpandedWeaponryItems.STONE_TWIN_BLADE_SWORD, ItemTags.STONE_TOOL_MATERIALS, "stone");
        twinBladeRecipe(exporter, ExpandedWeaponryItems.IRON_TWIN_BLADE_SWORD, Items.IRON_INGOT);
        twinBladeRecipe(exporter, ExpandedWeaponryItems.GOLDEN_TWIN_BLADE_SWORD, Items.GOLD_INGOT);
        twinBladeRecipe(exporter, ExpandedWeaponryItems.DIAMOND_TWIN_BLADE_SWORD, Items.DIAMOND);
        RecipeProvider.netheriteSmithing(exporter, ExpandedWeaponryItems.DIAMOND_TWIN_BLADE_SWORD, RecipeCategory.COMBAT, ExpandedWeaponryItems.NETHERITE_TWIN_BLADE_SWORD);

        // Greatswords
        greatswordRecipe(exporter, ExpandedWeaponryItems.WOODEN_GREATSWORD, ItemTags.PLANKS, "planks");
        greatswordRecipe(exporter, ExpandedWeaponryItems.STONE_GREATSWORD, ItemTags.STONE_TOOL_MATERIALS, "stone");
        greatswordRecipe(exporter, ExpandedWeaponryItems.IRON_GREATSWORD, Items.IRON_INGOT);
        greatswordRecipe(exporter, ExpandedWeaponryItems.GOLDEN_GREATSWORD, Items.GOLD_INGOT);
        greatswordRecipe(exporter, ExpandedWeaponryItems.DIAMOND_GREATSWORD, Items.DIAMOND);
        RecipeProvider.netheriteSmithing(exporter, ExpandedWeaponryItems.DIAMOND_GREATSWORD, RecipeCategory.COMBAT, ExpandedWeaponryItems.NETHERITE_GREATSWORD);

        // Shields
        shieldRecipe(exporter, ExpandedWeaponryItems.WOODEN_SHIELD, ItemTags.PLANKS, "wood");
        shieldRecipe(exporter, ExpandedWeaponryItems.STONE_SHIELD, ItemTags.STONE_TOOL_MATERIALS, "stone");
        shieldRecipe(exporter, ExpandedWeaponryItems.IRON_SHIELD, Items.IRON_INGOT);
        shieldRecipe(exporter, ExpandedWeaponryItems.GOLDEN_SHIELD, Items.GOLD_INGOT);
        shieldRecipe(exporter, ExpandedWeaponryItems.DIAMOND_SHIELD, Items.DIAMOND);
        RecipeProvider.netheriteSmithing(exporter, ExpandedWeaponryItems.DIAMOND_SHIELD, RecipeCategory.COMBAT, ExpandedWeaponryItems.NETHERITE_SHIELD);

        // Ranged
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ExpandedWeaponryItems.LONGBOW)
                .pattern("hhs")
                .pattern("h s")
                .pattern("hhs")
                .define('h', Items.STICK)
                .define('s', Items.STRING)
                .unlockedBy(RecipeProvider.getHasName(Items.STICK), RecipeProvider.has(Items.STICK))
                .unlockedBy(RecipeProvider.getHasName(Items.STRING), RecipeProvider.has(Items.STRING))
                .save(exporter);
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ExpandedWeaponryItems.SLINGSHOT)
                .pattern("hsh")
                .pattern(" h ")
                .define('h', Items.STICK)
                .define('s', Items.STRING)
                .unlockedBy(RecipeProvider.getHasName(Items.STICK), RecipeProvider.has(Items.STICK))
                .unlockedBy(RecipeProvider.getHasName(Items.STRING), RecipeProvider.has(Items.STRING))
                .save(exporter);

        // Heavy Armor
        heavyArmorSet(exporter, Items.IRON_INGOT, Items.IRON_BLOCK,
                ExpandedWeaponryItems.HEAVY_IRON_HELMET, ExpandedWeaponryItems.HEAVY_IRON_CHESTPLATE,
                ExpandedWeaponryItems.HEAVY_IRON_LEGGINGS, ExpandedWeaponryItems.HEAVY_IRON_BOOTS);
        heavyArmorSet(exporter, Items.GOLD_INGOT, Items.GOLD_BLOCK,
                ExpandedWeaponryItems.HEAVY_GOLDEN_HELMET, ExpandedWeaponryItems.HEAVY_GOLDEN_CHESTPLATE,
                ExpandedWeaponryItems.HEAVY_GOLDEN_LEGGINGS, ExpandedWeaponryItems.HEAVY_GOLDEN_BOOTS);
        heavyArmorSet(exporter, Items.DIAMOND, Items.DIAMOND_BLOCK,
                ExpandedWeaponryItems.HEAVY_DIAMOND_HELMET, ExpandedWeaponryItems.HEAVY_DIAMOND_CHESTPLATE,
                ExpandedWeaponryItems.HEAVY_DIAMOND_LEGGINGS, ExpandedWeaponryItems.HEAVY_DIAMOND_BOOTS);

        RecipeProvider.netheriteSmithing(exporter, ExpandedWeaponryItems.HEAVY_DIAMOND_BOOTS, RecipeCategory.COMBAT, ExpandedWeaponryItems.HEAVY_NETHERITE_BOOTS);
        RecipeProvider.netheriteSmithing(exporter, ExpandedWeaponryItems.HEAVY_DIAMOND_LEGGINGS, RecipeCategory.COMBAT, ExpandedWeaponryItems.HEAVY_NETHERITE_LEGGINGS);
        RecipeProvider.netheriteSmithing(exporter, ExpandedWeaponryItems.HEAVY_DIAMOND_CHESTPLATE, RecipeCategory.COMBAT, ExpandedWeaponryItems.HEAVY_NETHERITE_CHESTPLATE);
        RecipeProvider.netheriteSmithing(exporter, ExpandedWeaponryItems.HEAVY_DIAMOND_HELMET, RecipeCategory.COMBAT, ExpandedWeaponryItems.HEAVY_NETHERITE_HELMET);
    }

    private void daggerRecipe(RecipeOutput exporter, Item result, TagKey<Item> material, String criterionName) {
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, result)
                .pattern("b")
                .pattern("s")
                .define('b', material)
                .define('s', Items.STICK)
                .unlockedBy(criterionName, RecipeProvider.has(material))
                .unlockedBy(RecipeProvider.getHasName(Items.STICK), RecipeProvider.has(Items.STICK))
                .save(exporter);
    }

    private void daggerRecipe(RecipeOutput exporter, Item result, ItemLike material) {
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, result)
                .pattern("b")
                .pattern("s")
                .define('b', material)
                .define('s', Items.STICK)
                .unlockedBy(RecipeProvider.getHasName(material), RecipeProvider.has(material))
                .unlockedBy(RecipeProvider.getHasName(Items.STICK), RecipeProvider.has(Items.STICK))
                .save(exporter);
    }

    private void hammerRecipe(RecipeOutput exporter, Item result, TagKey<Item> material, String criterionName) {
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, result)
                .pattern("hhh")
                .pattern("hsh")
                .pattern(" s ")
                .define('h', material)
                .define('s', Items.STICK)
                .unlockedBy(criterionName, RecipeProvider.has(material))
                .unlockedBy(RecipeProvider.getHasName(Items.STICK), RecipeProvider.has(Items.STICK))
                .save(exporter);
    }

    private void hammerRecipe(RecipeOutput exporter, Item result, ItemLike material) {
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, result)
                .pattern("hhh")
                .pattern("hsh")
                .pattern(" s ")
                .define('h', material)
                .define('s', Items.STICK)
                .unlockedBy(RecipeProvider.getHasName(material), RecipeProvider.has(material))
                .unlockedBy(RecipeProvider.getHasName(Items.STICK), RecipeProvider.has(Items.STICK))
                .save(exporter);
    }

    private void spearRecipe(RecipeOutput exporter, Item result, TagKey<Item> material, String criterionName) {
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, result)
                .pattern("b  ")
                .pattern(" s ")
                .pattern("  s")
                .define('b', material)
                .define('s', Items.STICK)
                .unlockedBy(criterionName, RecipeProvider.has(material))
                .unlockedBy(RecipeProvider.getHasName(Items.STICK), RecipeProvider.has(Items.STICK))
                .save(exporter);
    }

    private void spearRecipe(RecipeOutput exporter, Item result, ItemLike material) {
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, result)
                .pattern("b  ")
                .pattern(" s ")
                .pattern("  s")
                .define('b', material)
                .define('s', Items.STICK)
                .unlockedBy(RecipeProvider.getHasName(material), RecipeProvider.has(material))
                .unlockedBy(RecipeProvider.getHasName(Items.STICK), RecipeProvider.has(Items.STICK))
                .save(exporter);
    }

    private void twinBladeRecipe(RecipeOutput exporter, Item result, TagKey<Item> material, String criterionName) {
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, result)
                .pattern("  b")
                .pattern(" s ")
                .pattern("b  ")
                .define('b', material)
                .define('s', Items.STICK)
                .unlockedBy(criterionName, RecipeProvider.has(material))
                .unlockedBy(RecipeProvider.getHasName(Items.STICK), RecipeProvider.has(Items.STICK))
                .save(exporter);
    }

    private void twinBladeRecipe(RecipeOutput exporter, Item result, ItemLike material) {
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, result)
                .pattern("  b")
                .pattern(" s ")
                .pattern("b  ")
                .define('b', material)
                .define('s', Items.STICK)
                .unlockedBy(RecipeProvider.getHasName(material), RecipeProvider.has(material))
                .unlockedBy(RecipeProvider.getHasName(Items.STICK), RecipeProvider.has(Items.STICK))
                .save(exporter);
    }

    private void greatswordRecipe(RecipeOutput exporter, Item result, TagKey<Item> material, String criterionName) {
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, result)
                .pattern(" bb")
                .pattern("bbb")
                .pattern("sb ")
                .define('b', material)
                .define('s', Items.STICK)
                .unlockedBy(criterionName, RecipeProvider.has(material))
                .unlockedBy(RecipeProvider.getHasName(Items.STICK), RecipeProvider.has(Items.STICK))
                .save(exporter);
    }

    private void greatswordRecipe(RecipeOutput exporter, Item result, ItemLike material) {
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, result)
                .pattern(" bb")
                .pattern("bbb")
                .pattern("sb ")
                .define('b', material)
                .define('s', Items.STICK)
                .unlockedBy(RecipeProvider.getHasName(material), RecipeProvider.has(material))
                .unlockedBy(RecipeProvider.getHasName(Items.STICK), RecipeProvider.has(Items.STICK))
                .save(exporter);
    }

    private void shieldRecipe(RecipeOutput exporter, Item result, TagKey<Item> material, String criterionName) {
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, result)
                .pattern("pmp")
                .pattern("ppp")
                .pattern(" p ")
                .define('p', ItemTags.PLANKS)
                .define('m', material)
                .unlockedBy(criterionName, RecipeProvider.has(material))
                .unlockedBy("planks", RecipeProvider.has(ItemTags.PLANKS))
                .save(exporter);
    }

    private void shieldRecipe(RecipeOutput exporter, Item result, ItemLike material) {
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, result)
                .pattern("pmp")
                .pattern("ppp")
                .pattern(" p ")
                .define('p', ItemTags.PLANKS)
                .define('m', material)
                .unlockedBy(RecipeProvider.getHasName(material), RecipeProvider.has(material))
                .unlockedBy("planks", RecipeProvider.has(ItemTags.PLANKS))
                .save(exporter);
    }

    private void heavyArmorSet(RecipeOutput exporter, ItemLike material, ItemLike block,
                               Item helmet, Item chestplate, Item leggings, Item boots) {
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, boots)
                .pattern("# #")
                .pattern("b #")
                .define('#', material)
                .define('b', block)
                .unlockedBy(RecipeProvider.getHasName(material), RecipeProvider.has(material))
                .save(exporter);
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, leggings)
                .pattern("#b#")
                .pattern("# #")
                .pattern("# #")
                .define('#', material)
                .define('b', block)
                .unlockedBy(RecipeProvider.getHasName(material), RecipeProvider.has(material))
                .save(exporter);
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, chestplate)
                .pattern("# #")
                .pattern("#b#")
                .pattern("###")
                .define('#', material)
                .define('b', block)
                .unlockedBy(RecipeProvider.getHasName(material), RecipeProvider.has(material))
                .save(exporter);
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, helmet)
                .pattern("#b#")
                .pattern("# #")
                .define('#', material)
                .define('b', block)
                .unlockedBy(RecipeProvider.getHasName(material), RecipeProvider.has(material))
                .save(exporter);
    }

    @Override
    public String getName() {
        return "ExpandedWeaponryRecipeProvider";
    }
}
