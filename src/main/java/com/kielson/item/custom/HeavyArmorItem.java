package com.kielson.item.custom;

import static com.kielson.ExpandedWeaponry.MOD_ID;

import com.google.common.base.Suppliers;
import java.util.function.Supplier;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.component.ItemAttributeModifiers;

public class HeavyArmorItem extends ArmorItem {
    private final Supplier<ItemAttributeModifiers> heavyModifiers;

    public HeavyArmorItem(Holder<ArmorMaterial> material, ArmorItem.Type type, int durabilityFactor, Properties properties) {
        super(material, type, properties.durability(type.getDurability(durabilityFactor)));
        this.heavyModifiers = Suppliers.memoize(() -> createAttributeModifiers(material.value(), type));
    }

    @Override
    public ItemAttributeModifiers getDefaultAttributeModifiers() {
        return this.heavyModifiers.get();
    }

    private static ItemAttributeModifiers createAttributeModifiers(ArmorMaterial material, ArmorItem.Type type) {
        EquipmentSlotGroup slot = EquipmentSlotGroup.bySlot(type.getSlot());
        return ItemAttributeModifiers.builder()
                .add(Attributes.ARMOR, new AttributeModifier(
                        ResourceLocation.fromNamespaceAndPath(MOD_ID, "armor_defense." + slot.getSerializedName()),
                        material.getDefense(type), AttributeModifier.Operation.ADD_VALUE), slot)
                .add(Attributes.ARMOR_TOUGHNESS, new AttributeModifier(
                        ResourceLocation.fromNamespaceAndPath(MOD_ID, "armor_toughness." + slot.getSerializedName()),
                        material.toughness(), AttributeModifier.Operation.ADD_VALUE), slot)
                .add(Attributes.KNOCKBACK_RESISTANCE, new AttributeModifier(
                        ResourceLocation.fromNamespaceAndPath(MOD_ID, "armor_knockback_resistance." + slot.getSerializedName()),
                        material.knockbackResistance(), AttributeModifier.Operation.ADD_VALUE), slot)
                .add(Attributes.MOVEMENT_SPEED, new AttributeModifier(
                        ResourceLocation.fromNamespaceAndPath(MOD_ID, "armor_slowness." + slot.getSerializedName()),
                        -0.04, AttributeModifier.Operation.ADD_MULTIPLIED_BASE), slot)
                .build();
    }
}
