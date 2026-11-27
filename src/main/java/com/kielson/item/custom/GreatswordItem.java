package com.kielson.item.custom;

import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tier;

import static com.kielson.KielsonsAPIComponents.TWO_HANDED;

public class GreatswordItem extends SwordItem {
    private static final float ATTACK_DAMAGE = 5.0f;
    private static final float ATTACK_SPEED = -3.15f;
    private static final double REACH_BONUS = 1.5;

    public GreatswordItem(Tier tier, Properties properties) {
        super(
                tier,
                properties
                        .attributes(ExpandedMeleeWeaponItem.createAttributes(tier, ATTACK_DAMAGE, ATTACK_SPEED, "greatsword", REACH_BONUS))
                        .component(TWO_HANDED, Boolean.TRUE)
        );
    }
}
