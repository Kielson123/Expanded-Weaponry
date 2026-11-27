package com.kielson.mixin;

import com.kielson.ExpandedWeaponryTags;
import com.kielson.item.ExpandedWeaponryItems;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.entity.projectile.arrow.Arrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Arrow.class)
public abstract class ArrowEntityMixin extends AbstractArrow {

    protected ArrowEntityMixin(EntityType<? extends AbstractArrow> type, Level level) {
        super(type, level);
    }

    @Unique
    private boolean expandedWeaponry$isSlingshotProjectile() {
        ItemStack stack = this.getPickupItemStackOrigin();
        ItemStack shotFrom = this.getWeaponItem();
        return shotFrom != null
                && stack.is(ExpandedWeaponryTags.SLINGSHOT_PROJECTILES)
                && shotFrom.is(ExpandedWeaponryItems.SLINGSHOT);
    }

    @Inject(method = "doPostHurtEffects", at = @At("HEAD"))
    protected void ExpandedWeaponry$onHit(LivingEntity mob, CallbackInfo ci) {
        if (!(this.level() instanceof ServerLevel serverLevel) || !expandedWeaponry$isSlingshotProjectile()) {
            return;
        }
        if (this.getOwner() instanceof Player player && !player.hasInfiniteMaterials()) {
            if (serverLevel.getRandom().nextBoolean()) {
                this.spawnAtLocation(serverLevel, this.getPickupItemStackOrigin().getItem());
            }
        }
        this.discard();
    }

    @Inject(method = "tick", at = @At("HEAD"))
    protected void ExpandedWeaponry$onGroundHit(CallbackInfo ci) {
        if (!(this.level() instanceof ServerLevel serverLevel) || !expandedWeaponry$isSlingshotProjectile()) {
            return;
        }
        if (this.isInGround() && this.inGroundTime != 0) {
            if (this.getOwner() instanceof Player player && !player.hasInfiniteMaterials()) {
                this.spawnAtLocation(serverLevel, this.getPickupItemStackOrigin().getItem());
            }
            this.discard();
        }
    }
}
