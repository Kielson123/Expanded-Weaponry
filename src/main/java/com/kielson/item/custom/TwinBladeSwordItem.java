package com.kielson.item.custom;

import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tier;

import static com.kielson.KielsonsAPIComponents.TWO_HANDED;

public class TwinBladeSwordItem extends SwordItem {
    private static final float ATTACK_DAMAGE = 2.0f;
    private static final float ATTACK_SPEED = -2.15f;

    public TwinBladeSwordItem(Tier tier, Properties properties) {
        super(
                tier,
                properties
                        .attributes(ExpandedMeleeWeaponItem.createAttributes(tier, ATTACK_DAMAGE, ATTACK_SPEED, "twin_blade_sword", 0.0))
                        .component(TWO_HANDED, Boolean.TRUE)
        );
    }
}
