package com.kielson.item.custom;

import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ToolMaterial;

public class DaggerItem extends ExpandedMeleeWeaponItem {
    private static final float ATTACK_DAMAGE = 0.5f;
    private static final float ATTACK_SPEED = -1.8f;
    private static final float ATTACK_RANGE_MIN = 0.0f;
    private static final float ATTACK_RANGE_MAX = 2.0f;

    public DaggerItem(ToolMaterial toolMaterial, Properties properties) {
        super(properties
                .sword(toolMaterial, ATTACK_DAMAGE, ATTACK_SPEED)
                .durability((int) (toolMaterial.durability() * 0.85))
                .component(DataComponents.ATTACK_RANGE, createAttackRange(ATTACK_RANGE_MIN, ATTACK_RANGE_MAX)));
    }
}
