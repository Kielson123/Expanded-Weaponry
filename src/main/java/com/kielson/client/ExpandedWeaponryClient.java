package com.kielson.client;

import com.kielson.item.ExpandedWeaponryItems;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.renderer.special.SpecialModelRenderers;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;

import static com.kielson.ExpandedWeaponry.MOD_ID;

public class ExpandedWeaponryClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        SpecialModelRenderers.ID_MAPPER.put(Identifier.fromNamespaceAndPath(MOD_ID, "shields"), ShieldSpecialRenderer.Unbaked.MAP_CODEC);
        for (Item shield : ExpandedWeaponryItems.Groups.SHIELDS) {
            ClientItemHelper.registerDynamicShield(MOD_ID, BuiltInRegistries.ITEM.getKey(shield).getPath());
        }
    }
}
