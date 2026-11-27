package com.kielson.item.custom;

import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ToolMaterial;

import static com.kielson.KielsonsAPIComponents.TWO_HANDED;

public class TwinBladeSwordItem extends ExpandedMeleeWeaponItem {
    private static final float ATTACK_DAMAGE = 2.0f;
    private static final float ATTACK_SPEED = -2.15f;
    private static final float ATTACK_RANGE_MIN = 0.0f;
    private static final float ATTACK_RANGE_MAX = 3.0f;

    public TwinBladeSwordItem(ToolMaterial toolMaterial, Properties properties) {
        super(properties
                .sword(toolMaterial, ATTACK_DAMAGE, ATTACK_SPEED)
                .durability(toolMaterial.durability())
                .component(TWO_HANDED, Boolean.TRUE)
                .component(DataComponents.ATTACK_RANGE, createAttackRange(ATTACK_RANGE_MIN, ATTACK_RANGE_MAX)));
    }
}
