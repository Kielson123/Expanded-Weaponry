package com.kielson.mixin;

import com.kielson.item.CustomShield;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin(Player.class)
public abstract class PlayerMixin extends LivingEntity {
    protected PlayerMixin(EntityType<? extends LivingEntity> entityType, Level level) {
        super(entityType, level);
    }

    @ModifyConstant(method = "hurtCurrentlyUsedShield", constant = @Constant(floatValue = 3.0F))
    private float expandedWeaponry$lowerCustomShieldDamageThreshold(float threshold) {
        if (this.getUseItem().getItem() instanceof CustomShield) {
            return 1.0F;
        }
        return threshold;
    }
}
