package com.kielson.item.custom;

import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tier;

public class DaggerItem extends SwordItem {
    private static final float ATTACK_DAMAGE = 0.5f;
    private static final float ATTACK_SPEED = -1.8f;
    private static final double REACH_BONUS = -1.0;

    public DaggerItem(Tier tier, Properties properties) {
        super(
                ExpandedMeleeWeaponItem.scaledTier(tier, 0.85),
                properties.attributes(ExpandedMeleeWeaponItem.createAttributes(tier, ATTACK_DAMAGE, ATTACK_SPEED, "dagger", REACH_BONUS))
        );
    }
}
