package com.kielson.item.custom;

import net.minecraft.world.item.Tier;

import static com.kielson.KielsonsAPIComponents.TWO_HANDED;

public class SpearItem extends ExpandedMeleeWeaponItem {
    private static final float ATTACK_DAMAGE = 2.0f;
    private static final float ATTACK_SPEED = -3.2f;
    private static final double REACH_BONUS = 1.5;

    public SpearItem(Tier tier, Properties properties) {
        super(
                tier,
                properties
                        .attributes(createAttributes(tier, ATTACK_DAMAGE, ATTACK_SPEED, "spear", REACH_BONUS))
                        .component(TWO_HANDED, Boolean.TRUE)
        );
    }
}
