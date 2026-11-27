package com.kielson.item;

import static com.kielson.ExpandedWeaponry.MOD_ID;

import java.util.EnumMap;
import java.util.List;
import java.util.function.Supplier;
import net.minecraft.Util;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;

public class ExpandedWeaponryArmorMaterials {

    public static final int HEAVY_IRON_DURABILITY = (int) (15 * 1.25);
    public static final int HEAVY_GOLD_DURABILITY = (int) (7 * 1.25);
    public static final int HEAVY_DIAMOND_DURABILITY = (int) (33 * 1.25);
    public static final int HEAVY_NETHERITE_DURABILITY = (int) (37 * 1.25);

    public static final Holder<ArmorMaterial> HEAVY_IRON = register(
            "heavy_iron",
            makeDefense(3, 6, 7, 3, 6),
            9,
            SoundEvents.ARMOR_EQUIP_IRON,
            2.0F,
            0.1F,
            () -> Ingredient.of(Items.IRON_INGOT)
    );

    public static final Holder<ArmorMaterial> HEAVY_GOLD = register(
            "heavy_gold",
            makeDefense(2, 4, 6, 3, 8),
            25,
            SoundEvents.ARMOR_EQUIP_GOLD,
            1.0F,
            0.1F,
            () -> Ingredient.of(Items.GOLD_INGOT)
    );

    public static final Holder<ArmorMaterial> HEAVY_DIAMOND = register(
            "heavy_diamond",
            makeDefense(4, 7, 9, 4, 12),
            10,
            SoundEvents.ARMOR_EQUIP_DIAMOND,
            4.0F,
            0.1F,
            () -> Ingredient.of(Items.DIAMOND)
    );

    public static final Holder<ArmorMaterial> HEAVY_NETHERITE = register(
            "heavy_netherite",
            makeDefense(4, 7, 9, 4, 12),
            15,
            SoundEvents.ARMOR_EQUIP_NETHERITE,
            5.0F,
            0.2F,
            () -> Ingredient.of(Items.NETHERITE_INGOT)
    );

    private static EnumMap<ArmorItem.Type, Integer> makeDefense(int boots, int leggings, int chestplate, int helmet, int body) {
        return Util.make(new EnumMap<>(ArmorItem.Type.class), map -> {
            map.put(ArmorItem.Type.BOOTS, boots);
            map.put(ArmorItem.Type.LEGGINGS, leggings);
            map.put(ArmorItem.Type.CHESTPLATE, chestplate);
            map.put(ArmorItem.Type.HELMET, helmet);
            map.put(ArmorItem.Type.BODY, body);
        });
    }

    private static Holder<ArmorMaterial> register(
            String name,
            EnumMap<ArmorItem.Type, Integer> defense,
            int enchantmentValue,
            Holder<SoundEvent> equipSound,
            float toughness,
            float knockbackResistance,
            Supplier<Ingredient> repairIngredient
    ) {
        List<ArmorMaterial.Layer> layers = List.of(
                new ArmorMaterial.Layer(ResourceLocation.fromNamespaceAndPath(MOD_ID, name))
        );
        return Registry.registerForHolder(
                BuiltInRegistries.ARMOR_MATERIAL,
                ResourceLocation.fromNamespaceAndPath(MOD_ID, name),
                new ArmorMaterial(defense, enchantmentValue, equipSound, repairIngredient, layers, toughness, knockbackResistance)
        );
    }

    public static void initialize() {}
}
