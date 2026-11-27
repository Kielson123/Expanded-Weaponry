package com.kielson.item.custom;

import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ToolMaterial;

import static com.kielson.KielsonsAPIComponents.TWO_HANDED;

public class HammerItem extends ExpandedMeleeWeaponItem {
    private static final float ATTACK_DAMAGE = 7.0f;
    private static final float ATTACK_SPEED = -3.3f;
    private static final float ATTACK_RANGE_MIN = 1.5f;
    private static final float ATTACK_RANGE_MAX = 3.0f;

    public HammerItem(ToolMaterial toolMaterial, Properties properties) {
        super(properties
                .axe(toolMaterial, ATTACK_DAMAGE, ATTACK_SPEED)
                .durability((int) (toolMaterial.durability() * 1.1))
                .component(TWO_HANDED, Boolean.TRUE)
                .component(DataComponents.ATTACK_RANGE, createAttackRange(ATTACK_RANGE_MIN, ATTACK_RANGE_MAX)));
    }
}
