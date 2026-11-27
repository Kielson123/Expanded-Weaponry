package com.kielson.client;

import com.kielson.item.ExpandedWeaponryItems;
import java.util.HashMap;
import java.util.Map;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.model.loading.v1.ModelLoadingPlugin;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ShieldItem;

import static com.kielson.ExpandedWeaponry.MOD_ID;

public class ExpandedWeaponryClient implements ClientModInitializer {
    public static final Map<Item, ResourceLocation> IN_HAND_MODELS = new HashMap<>();
    public static final Map<Item, ResourceLocation> GUI_MODELS = new HashMap<>();

    @Override
    public void onInitializeClient() {
        for (Item shield : ExpandedWeaponryItems.Groups.SHIELDS) {
            ClientItemHelper.registerDynamicShield(MOD_ID, BuiltInRegistries.ITEM.getKey(shield).getPath(), (ShieldItem) shield);
        }

        for (Item hammer : ExpandedWeaponryItems.Groups.HAMMERS) {
            String path = BuiltInRegistries.ITEM.getKey(hammer).getPath();
            IN_HAND_MODELS.put(hammer, ResourceLocation.fromNamespaceAndPath(MOD_ID, "item/" + path + "_in_hand"));
        }
        for (Item greatsword : ExpandedWeaponryItems.Groups.GREATSWORDS) {
            String path = BuiltInRegistries.ITEM.getKey(greatsword).getPath();
            GUI_MODELS.put(greatsword, ResourceLocation.fromNamespaceAndPath(MOD_ID, "item/" + path + "_gui"));
        }
        for (Item spear : ExpandedWeaponryItems.Groups.SPEARS) {
            String path = BuiltInRegistries.ITEM.getKey(spear).getPath();
            GUI_MODELS.put(spear, ResourceLocation.fromNamespaceAndPath(MOD_ID, "item/" + path + "_gui"));
        }
        for (Item twinBlade : ExpandedWeaponryItems.Groups.TWIN_BLADE_SWORDS) {
            String path = BuiltInRegistries.ITEM.getKey(twinBlade).getPath();
            GUI_MODELS.put(twinBlade, ResourceLocation.fromNamespaceAndPath(MOD_ID, "item/" + path + "_gui"));
        }

        ModelLoadingPlugin.register(pluginContext -> {
            pluginContext.addModels(IN_HAND_MODELS.values());
            pluginContext.addModels(GUI_MODELS.values());
        });
    }
}
