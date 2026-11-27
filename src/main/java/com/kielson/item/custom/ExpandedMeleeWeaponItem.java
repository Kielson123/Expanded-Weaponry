package com.kielson.item.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.AttackRange;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

public abstract class ExpandedMeleeWeaponItem extends Item {
    private static final float CREATIVE_MIN_MAX_RANGE = 5.0f;
    private static final float HITBOX_MARGIN = 0.3f;
    private static final float MOB_FACTOR = 1.0f;

    protected ExpandedMeleeWeaponItem(Properties properties) {
        super(properties);
    }

    protected static AttackRange createAttackRange(float minRange, float maxRange) {
        return new AttackRange(minRange, maxRange, minRange, Math.max(maxRange, CREATIVE_MIN_MAX_RANGE), HITBOX_MARGIN, MOB_FACTOR);
    }

    @Override
    public boolean canDestroyBlock(ItemStack stack, BlockState state, Level world, BlockPos pos, LivingEntity user) {
        return !user.hasInfiniteMaterials();
    }
}
