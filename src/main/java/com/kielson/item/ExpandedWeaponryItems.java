package com.kielson.item;

import com.kielson.item.custom.*;
import com.kielson.util.ItemHelper;
import com.kielson.util.RangedWeaponStats;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Tiers;

import static com.kielson.ExpandedWeaponry.MOD_ID;

public class ExpandedWeaponryItems {

    //Daggers
    public static final Item WOODEN_DAGGER = ItemHelper.registerItem(MOD_ID, "wooden_dagger",
            properties -> new DaggerItem(Tiers.WOOD, properties), new Item.Properties());
    public static final Item STONE_DAGGER = ItemHelper.registerItem(MOD_ID, "stone_dagger",
            properties -> new DaggerItem(Tiers.STONE, properties), new Item.Properties());
    public static final Item IRON_DAGGER = ItemHelper.registerItem(MOD_ID, "iron_dagger",
            properties -> new DaggerItem(Tiers.IRON, properties), new Item.Properties());
    public static final Item GOLDEN_DAGGER = ItemHelper.registerItem(MOD_ID, "golden_dagger",
            properties -> new DaggerItem(Tiers.GOLD, properties), new Item.Properties());
    public static final Item DIAMOND_DAGGER = ItemHelper.registerItem(MOD_ID, "diamond_dagger",
            properties -> new DaggerItem(Tiers.DIAMOND, properties), new Item.Properties());
    public static final Item NETHERITE_DAGGER = ItemHelper.registerItem(MOD_ID, "netherite_dagger",
            properties -> new DaggerItem(Tiers.NETHERITE, properties.fireResistant()), new Item.Properties());

    //Hammers
    public static final Item WOODEN_HAMMER = ItemHelper.registerItem(MOD_ID, "wooden_hammer",
            properties -> new HammerItem(Tiers.WOOD, properties), new Item.Properties());
    public static final Item STONE_HAMMER = ItemHelper.registerItem(MOD_ID, "stone_hammer",
            properties -> new HammerItem(Tiers.STONE, properties), new Item.Properties());
    public static final Item IRON_HAMMER = ItemHelper.registerItem(MOD_ID, "iron_hammer",
            properties -> new HammerItem(Tiers.IRON, properties), new Item.Properties());
    public static final Item GOLDEN_HAMMER = ItemHelper.registerItem(MOD_ID, "golden_hammer",
            properties -> new HammerItem(Tiers.GOLD, properties), new Item.Properties());
    public static final Item DIAMOND_HAMMER = ItemHelper.registerItem(MOD_ID, "diamond_hammer",
            properties -> new HammerItem(Tiers.DIAMOND, properties), new Item.Properties());
    public static final Item NETHERITE_HAMMER = ItemHelper.registerItem(MOD_ID, "netherite_hammer",
            properties -> new HammerItem(Tiers.NETHERITE, properties.fireResistant()), new Item.Properties());

    //Spears
    public static final Item WOODEN_SPEAR = ItemHelper.registerItem(MOD_ID, "wooden_spear",
            properties -> new SpearItem(Tiers.WOOD, properties), new Item.Properties());
    public static final Item STONE_SPEAR = ItemHelper.registerItem(MOD_ID, "stone_spear",
            properties -> new SpearItem(Tiers.STONE, properties), new Item.Properties());
    public static final Item IRON_SPEAR = ItemHelper.registerItem(MOD_ID, "iron_spear",
            properties -> new SpearItem(Tiers.IRON, properties), new Item.Properties());
    public static final Item GOLDEN_SPEAR = ItemHelper.registerItem(MOD_ID, "golden_spear",
            properties -> new SpearItem(Tiers.GOLD, properties), new Item.Properties());
    public static final Item DIAMOND_SPEAR = ItemHelper.registerItem(MOD_ID, "diamond_spear",
            properties -> new SpearItem(Tiers.DIAMOND, properties), new Item.Properties());
    public static final Item NETHERITE_SPEAR = ItemHelper.registerItem(MOD_ID, "netherite_spear",
            properties -> new SpearItem(Tiers.NETHERITE, properties.fireResistant()), new Item.Properties());

    //Twin Blade Swords
    public static final Item WOODEN_TWIN_BLADE_SWORD = ItemHelper.registerItem(MOD_ID, "wooden_twin_blade_sword",
            properties -> new TwinBladeSwordItem(Tiers.WOOD, properties), new Item.Properties());
    public static final Item STONE_TWIN_BLADE_SWORD = ItemHelper.registerItem(MOD_ID, "stone_twin_blade_sword",
            properties -> new TwinBladeSwordItem(Tiers.STONE, properties), new Item.Properties());
    public static final Item IRON_TWIN_BLADE_SWORD = ItemHelper.registerItem(MOD_ID, "iron_twin_blade_sword",
            properties -> new TwinBladeSwordItem(Tiers.IRON, properties), new Item.Properties());
    public static final Item GOLDEN_TWIN_BLADE_SWORD = ItemHelper.registerItem(MOD_ID, "golden_twin_blade_sword",
            properties -> new TwinBladeSwordItem(Tiers.GOLD, properties), new Item.Properties());
    public static final Item DIAMOND_TWIN_BLADE_SWORD = ItemHelper.registerItem(MOD_ID, "diamond_twin_blade_sword",
            properties -> new TwinBladeSwordItem(Tiers.DIAMOND, properties), new Item.Properties());
    public static final Item NETHERITE_TWIN_BLADE_SWORD = ItemHelper.registerItem(MOD_ID, "netherite_twin_blade_sword",
            properties -> new TwinBladeSwordItem(Tiers.NETHERITE, properties.fireResistant()), new Item.Properties());

    //Greatswords
    public static final Item WOODEN_GREATSWORD = ItemHelper.registerItem(MOD_ID, "wooden_greatsword",
            properties -> new GreatswordItem(Tiers.WOOD, properties), new Item.Properties());
    public static final Item STONE_GREATSWORD = ItemHelper.registerItem(MOD_ID, "stone_greatsword",
            properties -> new GreatswordItem(Tiers.STONE, properties), new Item.Properties());
    public static final Item IRON_GREATSWORD = ItemHelper.registerItem(MOD_ID, "iron_greatsword",
            properties -> new GreatswordItem(Tiers.IRON, properties), new Item.Properties());
    public static final Item GOLDEN_GREATSWORD = ItemHelper.registerItem(MOD_ID, "golden_greatsword",
            properties -> new GreatswordItem(Tiers.GOLD, properties), new Item.Properties());
    public static final Item DIAMOND_GREATSWORD = ItemHelper.registerItem(MOD_ID, "diamond_greatsword",
            properties -> new GreatswordItem(Tiers.DIAMOND, properties), new Item.Properties());
    public static final Item NETHERITE_GREATSWORD = ItemHelper.registerItem(MOD_ID, "netherite_greatsword",
            properties -> new GreatswordItem(Tiers.NETHERITE, properties.fireResistant()), new Item.Properties());

    //Shields
    public static final Item WOODEN_SHIELD = ItemHelper.registerItem(MOD_ID, "wooden_shield",
            properties -> new CustomShield(ExpandedWeaponryShieldMaterials.WOOD, properties), new Item.Properties());
    public static final Item STONE_SHIELD = ItemHelper.registerItem(MOD_ID, "stone_shield",
            properties -> new CustomShield(ExpandedWeaponryShieldMaterials.STONE, properties), new Item.Properties());
    public static final Item IRON_SHIELD = ItemHelper.registerItem(MOD_ID, "iron_shield",
            properties -> new CustomShield(ExpandedWeaponryShieldMaterials.IRON, properties), new Item.Properties());
    public static final Item GOLDEN_SHIELD = ItemHelper.registerItem(MOD_ID, "golden_shield",
            properties -> new CustomShield(ExpandedWeaponryShieldMaterials.GOLD, properties), new Item.Properties());
    public static final Item DIAMOND_SHIELD = ItemHelper.registerItem(MOD_ID, "diamond_shield",
            properties -> new CustomShield(ExpandedWeaponryShieldMaterials.DIAMOND, properties), new Item.Properties());
    public static final Item NETHERITE_SHIELD = ItemHelper.registerItem(MOD_ID, "netherite_shield",
            properties -> new CustomShield(ExpandedWeaponryShieldMaterials.NETHERITE, properties.fireResistant()), new Item.Properties());

    //Ranged
    public static final Item LONGBOW = ItemHelper.registerItem(MOD_ID, "longbow",
            properties -> new CustomBow(new RangedWeaponStats(8.5, 1.8, 3.75), properties.durability(428)), new Item.Properties());
    public static final Item SLINGSHOT = ItemHelper.registerItem(MOD_ID, "slingshot", SlingshotItem::new, new Item.Properties());

    //Armor
    public static final Item HEAVY_IRON_HELMET = ItemHelper.registerItem(MOD_ID, "heavy_iron_helmet",
            properties -> new HeavyArmorItem(ExpandedWeaponryArmorMaterials.HEAVY_IRON, ArmorItem.Type.HELMET, ExpandedWeaponryArmorMaterials.HEAVY_IRON_DURABILITY, properties), new Item.Properties());
    public static final Item HEAVY_IRON_CHESTPLATE = ItemHelper.registerItem(MOD_ID, "heavy_iron_chestplate",
            properties -> new HeavyArmorItem(ExpandedWeaponryArmorMaterials.HEAVY_IRON, ArmorItem.Type.CHESTPLATE, ExpandedWeaponryArmorMaterials.HEAVY_IRON_DURABILITY, properties), new Item.Properties());
    public static final Item HEAVY_IRON_LEGGINGS = ItemHelper.registerItem(MOD_ID, "heavy_iron_leggings",
            properties -> new HeavyArmorItem(ExpandedWeaponryArmorMaterials.HEAVY_IRON, ArmorItem.Type.LEGGINGS, ExpandedWeaponryArmorMaterials.HEAVY_IRON_DURABILITY, properties), new Item.Properties());
    public static final Item HEAVY_IRON_BOOTS = ItemHelper.registerItem(MOD_ID, "heavy_iron_boots",
            properties -> new HeavyArmorItem(ExpandedWeaponryArmorMaterials.HEAVY_IRON, ArmorItem.Type.BOOTS, ExpandedWeaponryArmorMaterials.HEAVY_IRON_DURABILITY, properties), new Item.Properties());

    public static final Item HEAVY_GOLDEN_HELMET = ItemHelper.registerItem(MOD_ID, "heavy_golden_helmet",
            properties -> new HeavyArmorItem(ExpandedWeaponryArmorMaterials.HEAVY_GOLD, ArmorItem.Type.HELMET, ExpandedWeaponryArmorMaterials.HEAVY_GOLD_DURABILITY, properties), new Item.Properties());
    public static final Item HEAVY_GOLDEN_CHESTPLATE = ItemHelper.registerItem(MOD_ID, "heavy_golden_chestplate",
            properties -> new HeavyArmorItem(ExpandedWeaponryArmorMaterials.HEAVY_GOLD, ArmorItem.Type.CHESTPLATE, ExpandedWeaponryArmorMaterials.HEAVY_GOLD_DURABILITY, properties), new Item.Properties());
    public static final Item HEAVY_GOLDEN_LEGGINGS = ItemHelper.registerItem(MOD_ID, "heavy_golden_leggings",
            properties -> new HeavyArmorItem(ExpandedWeaponryArmorMaterials.HEAVY_GOLD, ArmorItem.Type.LEGGINGS, ExpandedWeaponryArmorMaterials.HEAVY_GOLD_DURABILITY, properties), new Item.Properties());
    public static final Item HEAVY_GOLDEN_BOOTS = ItemHelper.registerItem(MOD_ID, "heavy_golden_boots",
            properties -> new HeavyArmorItem(ExpandedWeaponryArmorMaterials.HEAVY_GOLD, ArmorItem.Type.BOOTS, ExpandedWeaponryArmorMaterials.HEAVY_GOLD_DURABILITY, properties), new Item.Properties());

    public static final Item HEAVY_DIAMOND_HELMET = ItemHelper.registerItem(MOD_ID, "heavy_diamond_helmet",
            properties -> new HeavyArmorItem(ExpandedWeaponryArmorMaterials.HEAVY_DIAMOND, ArmorItem.Type.HELMET, ExpandedWeaponryArmorMaterials.HEAVY_DIAMOND_DURABILITY, properties), new Item.Properties());
    public static final Item HEAVY_DIAMOND_CHESTPLATE = ItemHelper.registerItem(MOD_ID, "heavy_diamond_chestplate",
            properties -> new HeavyArmorItem(ExpandedWeaponryArmorMaterials.HEAVY_DIAMOND, ArmorItem.Type.CHESTPLATE, ExpandedWeaponryArmorMaterials.HEAVY_DIAMOND_DURABILITY, properties), new Item.Properties());
    public static final Item HEAVY_DIAMOND_LEGGINGS = ItemHelper.registerItem(MOD_ID, "heavy_diamond_leggings",
            properties -> new HeavyArmorItem(ExpandedWeaponryArmorMaterials.HEAVY_DIAMOND, ArmorItem.Type.LEGGINGS, ExpandedWeaponryArmorMaterials.HEAVY_DIAMOND_DURABILITY, properties), new Item.Properties());
    public static final Item HEAVY_DIAMOND_BOOTS = ItemHelper.registerItem(MOD_ID, "heavy_diamond_boots",
            properties -> new HeavyArmorItem(ExpandedWeaponryArmorMaterials.HEAVY_DIAMOND, ArmorItem.Type.BOOTS, ExpandedWeaponryArmorMaterials.HEAVY_DIAMOND_DURABILITY, properties), new Item.Properties());

    public static final Item HEAVY_NETHERITE_HELMET = ItemHelper.registerItem(MOD_ID, "heavy_netherite_helmet",
            properties -> new HeavyArmorItem(ExpandedWeaponryArmorMaterials.HEAVY_NETHERITE, ArmorItem.Type.HELMET, ExpandedWeaponryArmorMaterials.HEAVY_NETHERITE_DURABILITY, properties), new Item.Properties().fireResistant());
    public static final Item HEAVY_NETHERITE_CHESTPLATE = ItemHelper.registerItem(MOD_ID, "heavy_netherite_chestplate",
            properties -> new HeavyArmorItem(ExpandedWeaponryArmorMaterials.HEAVY_NETHERITE, ArmorItem.Type.CHESTPLATE, ExpandedWeaponryArmorMaterials.HEAVY_NETHERITE_DURABILITY, properties), new Item.Properties().fireResistant());
    public static final Item HEAVY_NETHERITE_LEGGINGS = ItemHelper.registerItem(MOD_ID, "heavy_netherite_leggings",
            properties -> new HeavyArmorItem(ExpandedWeaponryArmorMaterials.HEAVY_NETHERITE, ArmorItem.Type.LEGGINGS, ExpandedWeaponryArmorMaterials.HEAVY_NETHERITE_DURABILITY, properties), new Item.Properties().fireResistant());
    public static final Item HEAVY_NETHERITE_BOOTS = ItemHelper.registerItem(MOD_ID, "heavy_netherite_boots",
            properties -> new HeavyArmorItem(ExpandedWeaponryArmorMaterials.HEAVY_NETHERITE, ArmorItem.Type.BOOTS, ExpandedWeaponryArmorMaterials.HEAVY_NETHERITE_DURABILITY, properties), new Item.Properties().fireResistant());

    public static void initialize() {
    }

    public static class Groups {
        public static final Item[] DAGGERS = new Item[]{
                WOODEN_DAGGER, STONE_DAGGER, IRON_DAGGER, GOLDEN_DAGGER, DIAMOND_DAGGER, NETHERITE_DAGGER
        };
        public static final Item[] HAMMERS = new Item[]{
                WOODEN_HAMMER, STONE_HAMMER, IRON_HAMMER, GOLDEN_HAMMER, DIAMOND_HAMMER, NETHERITE_HAMMER
        };
        public static final Item[] SPEARS = new Item[]{
                WOODEN_SPEAR, STONE_SPEAR, IRON_SPEAR, GOLDEN_SPEAR, DIAMOND_SPEAR, NETHERITE_SPEAR
        };
        public static final Item[] TWIN_BLADE_SWORDS = new Item[]{
                WOODEN_TWIN_BLADE_SWORD, STONE_TWIN_BLADE_SWORD, IRON_TWIN_BLADE_SWORD, GOLDEN_TWIN_BLADE_SWORD, DIAMOND_TWIN_BLADE_SWORD, NETHERITE_TWIN_BLADE_SWORD
        };
        public static final Item[] GREATSWORDS = new Item[]{
                WOODEN_GREATSWORD, STONE_GREATSWORD, IRON_GREATSWORD, GOLDEN_GREATSWORD, DIAMOND_GREATSWORD, NETHERITE_GREATSWORD
        };
        public static final Item[] SHIELDS = new Item[]{
                WOODEN_SHIELD, STONE_SHIELD, IRON_SHIELD, GOLDEN_SHIELD, DIAMOND_SHIELD, NETHERITE_SHIELD
        };
        public static final Item[] HEAVY_HELMETS = new Item[]{
                HEAVY_IRON_HELMET, HEAVY_GOLDEN_HELMET, HEAVY_DIAMOND_HELMET, HEAVY_NETHERITE_HELMET
        };
        public static final Item[] HEAVY_CHESTPLATES = new Item[]{
                HEAVY_IRON_CHESTPLATE, HEAVY_GOLDEN_CHESTPLATE, HEAVY_DIAMOND_CHESTPLATE, HEAVY_NETHERITE_CHESTPLATE
        };
        public static final Item[] HEAVY_LEGGINGS = new Item[]{
                HEAVY_IRON_LEGGINGS, HEAVY_GOLDEN_LEGGINGS, HEAVY_DIAMOND_LEGGINGS, HEAVY_NETHERITE_LEGGINGS
        };
        public static final Item[] HEAVY_BOOTS = new Item[]{
                HEAVY_IRON_BOOTS, HEAVY_GOLDEN_BOOTS, HEAVY_DIAMOND_BOOTS, HEAVY_NETHERITE_BOOTS
        };
    }
}
