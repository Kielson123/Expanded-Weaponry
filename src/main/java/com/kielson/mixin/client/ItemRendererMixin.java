package com.kielson.mixin.client;

import com.kielson.client.ExpandedWeaponryClient;
import net.minecraft.client.renderer.ItemModelShaper;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(ItemRenderer.class)
public abstract class ItemRendererMixin {

    @Shadow
    @Final
    private ItemModelShaper itemModelShaper;

    @ModifyVariable(
            method = "render(Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/item/ItemDisplayContext;ZLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;IILnet/minecraft/client/resources/model/BakedModel;)V",
            at = @At("HEAD"),
            argsOnly = true
    )
    private BakedModel expandedWeaponry$swapItemModel(BakedModel value, ItemStack stack, ItemDisplayContext displayContext) {
        boolean isGuiContext = displayContext == ItemDisplayContext.GUI
                || displayContext == ItemDisplayContext.GROUND
                || displayContext == ItemDisplayContext.FIXED;

        ResourceLocation overrideModel = isGuiContext
                ? ExpandedWeaponryClient.GUI_MODELS.get(stack.getItem())
                : ExpandedWeaponryClient.IN_HAND_MODELS.get(stack.getItem());

        if (overrideModel != null) {
            BakedModel customModel = this.itemModelShaper.getModelManager().getModel(overrideModel);
            if (customModel != null) {
                return customModel;
            }
        }
        return value;
    }
}
