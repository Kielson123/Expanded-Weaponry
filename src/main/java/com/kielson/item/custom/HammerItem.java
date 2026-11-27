package com.kielson.item.custom;

import net.minecraft.world.item.Tier;

import static com.kielson.KielsonsAPIComponents.TWO_HANDED;

public class HammerItem extends ExpandedMeleeWeaponItem {
    private static final float ATTACK_DAMAGE = 7.0f;
    private static final float ATTACK_SPEED = -3.3f;

    public HammerItem(Tier tier, Properties properties) {
        super(
                scaledTier(tier, 1.1),
                properties
                        .attributes(createAttributes(tier, ATTACK_DAMAGE, ATTACK_SPEED, "hammer", 0.0))
                        .component(TWO_HANDED, Boolean.TRUE)
        );
    }
}
