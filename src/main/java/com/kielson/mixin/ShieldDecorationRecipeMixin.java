package com.kielson.mixin;

import com.kielson.ExpandedWeaponryTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.BannerItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.CustomRecipe;
import net.minecraft.world.item.crafting.ShieldDecorationRecipe;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BannerPatternLayers;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ShieldDecorationRecipe.class)
public abstract class ShieldDecorationRecipeMixin extends CustomRecipe {
    public ShieldDecorationRecipeMixin(CraftingBookCategory category) {
        super(category);
    }

    @Unique
    private static boolean expandedWeaponry$isDecoratableShield(ItemStack stack) {
        return stack.is(ExpandedWeaponryTags.SHIELDS) || stack.is(Items.SHIELD);
    }

    @Inject(method = "matches(Lnet/minecraft/world/item/crafting/CraftingInput;Lnet/minecraft/world/level/Level;)Z", at = @At("HEAD"), cancellable = true)
    private void ExpandedWeaponry$injectedMatches(CraftingInput input, Level level, CallbackInfoReturnable<Boolean> cir) {
        if (input.ingredientCount() != 2) {
            cir.setReturnValue(false);
            return;
        }

        ItemStack shieldStack = ItemStack.EMPTY;
        ItemStack bannerStack = ItemStack.EMPTY;

        for (int i = 0; i < input.size(); ++i) {
            ItemStack current = input.getItem(i);
            if (current.isEmpty()) continue;

            if (current.getItem() instanceof BannerItem) {
                if (!bannerStack.isEmpty()) {
                    cir.setReturnValue(false);
                    return;
                }
                bannerStack = current;
                continue;
            }

            if (expandedWeaponry$isDecoratableShield(current)) {
                if (!shieldStack.isEmpty()) {
                    cir.setReturnValue(false);
                    return;
                }
                BannerPatternLayers bannerPatterns = current.getOrDefault(DataComponents.BANNER_PATTERNS, BannerPatternLayers.EMPTY);
                if (!bannerPatterns.layers().isEmpty()) {
                    cir.setReturnValue(false);
                    return;
                }
                shieldStack = current;
                continue;
            }

            cir.setReturnValue(false);
            return;
        }

        cir.setReturnValue(!shieldStack.isEmpty() && !bannerStack.isEmpty());
    }

    @Inject(method = "assemble(Lnet/minecraft/world/item/crafting/CraftingInput;Lnet/minecraft/core/HolderLookup$Provider;)Lnet/minecraft/world/item/ItemStack;", at = @At("HEAD"), cancellable = true)
    private void ExpandedWeaponry$injectedAssemble(CraftingInput input, HolderLookup.Provider registries, CallbackInfoReturnable<ItemStack> cir) {
        ItemStack bannerStack = ItemStack.EMPTY;
        ItemStack shieldStack = ItemStack.EMPTY;

        for (int i = 0; i < input.size(); ++i) {
            ItemStack current = input.getItem(i);
            if (current.isEmpty()) continue;

            if (current.getItem() instanceof BannerItem) {
                bannerStack = current;
                continue;
            }

            if (expandedWeaponry$isDecoratableShield(current)) {
                shieldStack = current.copyWithCount(1);
            }
        }

        if (shieldStack.isEmpty() || !(bannerStack.getItem() instanceof BannerItem bannerItem)) {
            cir.setReturnValue(ItemStack.EMPTY);
            return;
        }

        shieldStack.set(DataComponents.BANNER_PATTERNS, bannerStack.get(DataComponents.BANNER_PATTERNS));
        shieldStack.set(DataComponents.BASE_COLOR, bannerItem.getColor());
        cir.setReturnValue(shieldStack);
    }
}
