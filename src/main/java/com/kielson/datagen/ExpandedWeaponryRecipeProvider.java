package com.kielson.datagen;

import com.kielson.item.ExpandedWeaponryItems;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.ItemLike;
import org.jspecify.annotations.NonNull;

import java.util.concurrent.CompletableFuture;

public class ExpandedWeaponryRecipeProvider extends FabricRecipeProvider {

    public ExpandedWeaponryRecipeProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> completableFuture) {
        super(output, completableFuture);
    }

    @Override
    protected @NonNull RecipeProvider createRecipeProvider(HolderLookup.@NonNull Provider registryLookup, @NonNull BootstrapContext<Recipe<?>> recipes, @NonNull BootstrapContext<Advancement> advancements) {
        return new RecipeProvider(recipes, advancements) {
            @Override
            public void buildRecipes() {
                daggerRecipe(ExpandedWeaponryItems.WOODEN_DAGGER, ItemTags.WOODEN_TOOL_MATERIALS, "planks");
                daggerRecipe(ExpandedWeaponryItems.STONE_DAGGER, ItemTags.STONE_TOOL_MATERIALS, "stone");
                daggerRecipe(ExpandedWeaponryItems.COPPER_DAGGER, ItemTags.COPPER_TOOL_MATERIALS, "copper");
                daggerRecipe(ExpandedWeaponryItems.IRON_DAGGER, ItemTags.IRON_TOOL_MATERIALS, "iron");
                daggerRecipe(ExpandedWeaponryItems.GOLDEN_DAGGER, ItemTags.GOLD_TOOL_MATERIALS, "gold");
                daggerRecipe(ExpandedWeaponryItems.DIAMOND_DAGGER, ItemTags.DIAMOND_TOOL_MATERIALS, "diamond");
                netheriteSmithing(ExpandedWeaponryItems.DIAMOND_DAGGER, RecipeCategory.COMBAT, ExpandedWeaponryItems.NETHERITE_DAGGER);

                hammerRecipe(ExpandedWeaponryItems.WOODEN_HAMMER, ItemTags.WOODEN_TOOL_MATERIALS, "planks");
                hammerRecipe(ExpandedWeaponryItems.STONE_HAMMER, ItemTags.STONE_TOOL_MATERIALS, "stone");
                hammerRecipe(ExpandedWeaponryItems.COPPER_HAMMER, ItemTags.COPPER_TOOL_MATERIALS, "copper");
                hammerRecipe(ExpandedWeaponryItems.IRON_HAMMER, ItemTags.IRON_TOOL_MATERIALS, "iron");
                hammerRecipe(ExpandedWeaponryItems.GOLDEN_HAMMER, ItemTags.GOLD_TOOL_MATERIALS, "gold");
                hammerRecipe(ExpandedWeaponryItems.DIAMOND_HAMMER, ItemTags.DIAMOND_TOOL_MATERIALS, "diamond");
                netheriteSmithing(ExpandedWeaponryItems.DIAMOND_HAMMER, RecipeCategory.COMBAT, ExpandedWeaponryItems.NETHERITE_HAMMER);

                twinBladeRecipe(ExpandedWeaponryItems.WOODEN_TWIN_BLADE_SWORD, ItemTags.WOODEN_TOOL_MATERIALS, "planks");
                twinBladeRecipe(ExpandedWeaponryItems.STONE_TWIN_BLADE_SWORD, ItemTags.STONE_TOOL_MATERIALS, "stone");
                twinBladeRecipe(ExpandedWeaponryItems.COPPER_TWIN_BLADE_SWORD, ItemTags.COPPER_TOOL_MATERIALS, "copper");
                twinBladeRecipe(ExpandedWeaponryItems.IRON_TWIN_BLADE_SWORD, ItemTags.IRON_TOOL_MATERIALS, "iron");
                twinBladeRecipe(ExpandedWeaponryItems.GOLDEN_TWIN_BLADE_SWORD, ItemTags.GOLD_TOOL_MATERIALS, "gold");
                twinBladeRecipe(ExpandedWeaponryItems.DIAMOND_TWIN_BLADE_SWORD, ItemTags.DIAMOND_TOOL_MATERIALS, "diamond");
                netheriteSmithing(ExpandedWeaponryItems.DIAMOND_TWIN_BLADE_SWORD, RecipeCategory.COMBAT, ExpandedWeaponryItems.NETHERITE_TWIN_BLADE_SWORD);

                greatswordRecipe(ExpandedWeaponryItems.WOODEN_GREATSWORD, ItemTags.WOODEN_TOOL_MATERIALS, "planks");
                greatswordRecipe(ExpandedWeaponryItems.STONE_GREATSWORD, ItemTags.STONE_TOOL_MATERIALS, "stone");
                greatswordRecipe(ExpandedWeaponryItems.COPPER_GREATSWORD, ItemTags.COPPER_TOOL_MATERIALS, "copper");
                greatswordRecipe(ExpandedWeaponryItems.IRON_GREATSWORD, ItemTags.IRON_TOOL_MATERIALS, "iron");
                greatswordRecipe(ExpandedWeaponryItems.GOLDEN_GREATSWORD, ItemTags.GOLD_TOOL_MATERIALS, "gold");
                greatswordRecipe(ExpandedWeaponryItems.DIAMOND_GREATSWORD, ItemTags.DIAMOND_TOOL_MATERIALS, "diamond");
                netheriteSmithing(ExpandedWeaponryItems.DIAMOND_GREATSWORD, RecipeCategory.COMBAT, ExpandedWeaponryItems.NETHERITE_GREATSWORD);

                shieldRecipe(ExpandedWeaponryItems.WOODEN_SHIELD, ItemTags.WOODEN_TOOL_MATERIALS, "wood");
                shieldRecipe(ExpandedWeaponryItems.STONE_SHIELD, ItemTags.STONE_TOOL_MATERIALS, "stone");
                shieldRecipe(ExpandedWeaponryItems.COPPER_SHIELD, ItemTags.COPPER_TOOL_MATERIALS, "copper");
                shieldRecipe(ExpandedWeaponryItems.IRON_SHIELD, ItemTags.IRON_TOOL_MATERIALS, "iron");
                shieldRecipe(ExpandedWeaponryItems.GOLDEN_SHIELD, ItemTags.GOLD_TOOL_MATERIALS, "gold");
                shieldRecipe(ExpandedWeaponryItems.DIAMOND_SHIELD, ItemTags.DIAMOND_TOOL_MATERIALS, "diamond");
                netheriteSmithing(ExpandedWeaponryItems.DIAMOND_SHIELD, RecipeCategory.COMBAT, ExpandedWeaponryItems.NETHERITE_SHIELD);

                shaped(RecipeCategory.COMBAT, ExpandedWeaponryItems.LONGBOW)
                        .pattern("hhs")
                        .pattern("h s")
                        .pattern("hhs")
                        .define('h', Items.STICK)
                        .define('s', Items.STRING)
                        .unlockedBy(getHasName(Items.STICK), has(Items.STICK))
                        .unlockedBy(getHasName(Items.STRING), has(Items.STRING))
                        .save(output);
                shaped(RecipeCategory.COMBAT, ExpandedWeaponryItems.SLINGSHOT)
                        .pattern("hsh")
                        .pattern(" h ")
                        .define('h', Items.STICK)
                        .define('s', Items.STRING)
                        .unlockedBy(getHasName(Items.STICK), has(Items.STICK))
                        .unlockedBy(getHasName(Items.STRING), has(Items.STRING))
                        .save(output);

                heavyArmorSet(
                        ItemTags.COPPER_TOOL_MATERIALS, Items.COPPER_BLOCK.weathering().unaffected(), "copper",
                        ExpandedWeaponryItems.HEAVY_COPPER_HELMET, ExpandedWeaponryItems.HEAVY_COPPER_CHESTPLATE,
                        ExpandedWeaponryItems.HEAVY_COPPER_LEGGINGS, ExpandedWeaponryItems.HEAVY_COPPER_BOOTS
                );
                heavyArmorSet(
                        ItemTags.IRON_TOOL_MATERIALS, Items.IRON_BLOCK, "iron",
                        ExpandedWeaponryItems.HEAVY_IRON_HELMET, ExpandedWeaponryItems.HEAVY_IRON_CHESTPLATE,
                        ExpandedWeaponryItems.HEAVY_IRON_LEGGINGS, ExpandedWeaponryItems.HEAVY_IRON_BOOTS
                );
                heavyArmorSet(
                        ItemTags.GOLD_TOOL_MATERIALS, Items.GOLD_BLOCK, "gold",
                        ExpandedWeaponryItems.HEAVY_GOLDEN_HELMET, ExpandedWeaponryItems.HEAVY_GOLDEN_CHESTPLATE,
                        ExpandedWeaponryItems.HEAVY_GOLDEN_LEGGINGS, ExpandedWeaponryItems.HEAVY_GOLDEN_BOOTS
                );
                heavyArmorSet(
                        ItemTags.DIAMOND_TOOL_MATERIALS, Items.DIAMOND_BLOCK, "diamond",
                        ExpandedWeaponryItems.HEAVY_DIAMOND_HELMET, ExpandedWeaponryItems.HEAVY_DIAMOND_CHESTPLATE,
                        ExpandedWeaponryItems.HEAVY_DIAMOND_LEGGINGS, ExpandedWeaponryItems.HEAVY_DIAMOND_BOOTS
                );

                netheriteSmithing(ExpandedWeaponryItems.HEAVY_DIAMOND_BOOTS, RecipeCategory.COMBAT, ExpandedWeaponryItems.HEAVY_NETHERITE_BOOTS);
                netheriteSmithing(ExpandedWeaponryItems.HEAVY_DIAMOND_LEGGINGS, RecipeCategory.COMBAT, ExpandedWeaponryItems.HEAVY_NETHERITE_LEGGINGS);
                netheriteSmithing(ExpandedWeaponryItems.HEAVY_DIAMOND_CHESTPLATE, RecipeCategory.COMBAT, ExpandedWeaponryItems.HEAVY_NETHERITE_CHESTPLATE);
                netheriteSmithing(ExpandedWeaponryItems.HEAVY_DIAMOND_HELMET, RecipeCategory.COMBAT, ExpandedWeaponryItems.HEAVY_NETHERITE_HELMET);
            }

            private void daggerRecipe(Item result, TagKey<Item> material, String criterionName) {
                shaped(RecipeCategory.COMBAT, result)
                        .pattern("b")
                        .pattern("s")
                        .define('b', material)
                        .define('s', Items.STICK)
                        .unlockedBy(criterionName, has(material))
                        .unlockedBy(getHasName(Items.STICK), has(Items.STICK))
                        .save(output);
            }

            private void hammerRecipe(Item result, TagKey<Item> material, String criterionName) {
                shaped(RecipeCategory.COMBAT, result)
                        .pattern("hhh")
                        .pattern("hsh")
                        .pattern(" s ")
                        .define('h', material)
                        .define('s', Items.STICK)
                        .unlockedBy(criterionName, has(material))
                        .unlockedBy(getHasName(Items.STICK), has(Items.STICK))
                        .save(output);
            }

            private void twinBladeRecipe(Item result, TagKey<Item> material, String criterionName) {
                shaped(RecipeCategory.COMBAT, result)
                        .pattern("  b")
                        .pattern(" s ")
                        .pattern("b  ")
                        .define('b', material)
                        .define('s', Items.STICK)
                        .unlockedBy(criterionName, has(material))
                        .unlockedBy(getHasName(Items.STICK), has(Items.STICK))
                        .save(output);
            }

            private void greatswordRecipe(Item result, TagKey<Item> material, String criterionName) {
                shaped(RecipeCategory.COMBAT, result)
                        .pattern(" bb")
                        .pattern("bbb")
                        .pattern("sb ")
                        .define('b', material)
                        .define('s', Items.STICK)
                        .unlockedBy(criterionName, has(material))
                        .unlockedBy(getHasName(Items.STICK), has(Items.STICK))
                        .save(output);
            }

            private void shieldRecipe(Item result, TagKey<Item> material, String criterionName) {
                shaped(RecipeCategory.COMBAT, result)
                        .pattern("pmp")
                        .pattern("ppp")
                        .pattern(" p ")
                        .define('p', ItemTags.PLANKS)
                        .define('m', material)
                        .unlockedBy(criterionName, has(material))
                        .unlockedBy("planks", has(ItemTags.PLANKS))
                        .save(output);
            }

            private void heavyArmorSet(TagKey<Item> material, ItemLike block, String criterionName,
                                       Item helmet, Item chestplate, Item leggings, Item boots) {
                shaped(RecipeCategory.COMBAT, boots)
                        .pattern("# #")
                        .pattern("b #")
                        .define('#', material)
                        .define('b', block)
                        .unlockedBy(criterionName, has(material))
                        .save(output);
                shaped(RecipeCategory.COMBAT, leggings)
                        .pattern("#b#")
                        .pattern("# #")
                        .pattern("# #")
                        .define('#', material)
                        .define('b', block)
                        .unlockedBy(criterionName, has(material))
                        .save(output);
                shaped(RecipeCategory.COMBAT, chestplate)
                        .pattern("# #")
                        .pattern("#b#")
                        .pattern("###")
                        .define('#', material)
                        .define('b', block)
                        .unlockedBy(criterionName, has(material))
                        .save(output);
                shaped(RecipeCategory.COMBAT, helmet)
                        .pattern("#b#")
                        .pattern("# #")
                        .define('#', material)
                        .define('b', block)
                        .unlockedBy(criterionName, has(material))
                        .save(output);
            }
        };
    }

    @Override
    public @NonNull String getName() {
        return "ExpandedWeaponryRecipeProvider";
    }
}
