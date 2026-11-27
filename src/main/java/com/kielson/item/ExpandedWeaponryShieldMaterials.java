package com.kielson.item;

import net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags;
import net.minecraft.tags.ItemTags;

public class ExpandedWeaponryShieldMaterials {
    public static final ShieldMaterial WOOD = new ShieldMaterial(
            140,
            1.5F,
            0.35F,
            8.0F,
            ItemTags.PLANKS);

    public static final ShieldMaterial STONE = new ShieldMaterial(
            230,
            2.5F,
            0.55F,
            7.0F,
            ItemTags.STONE_TOOL_MATERIALS);

    public static final ShieldMaterial IRON = new ShieldMaterial(
            380,
            5.0F,
            0.85F,
            5.0F,
            ConventionalItemTags.IRON_INGOTS);

    public static final ShieldMaterial GOLD = new ShieldMaterial(
            120,
            4.0F,
            0.9F,
            3.5F,
            ConventionalItemTags.GOLD_INGOTS);

    public static final ShieldMaterial DIAMOND = new ShieldMaterial(
            520,
            6.5F,
            0.95F,
            4.0F,
            ConventionalItemTags.DIAMOND_GEMS);

    public static final ShieldMaterial NETHERITE = new ShieldMaterial(
            800,
            8.0F,
            0.98F,
            3.0F,
            ConventionalItemTags.NETHERITE_INGOTS);
}
