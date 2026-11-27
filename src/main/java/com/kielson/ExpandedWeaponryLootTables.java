package com.kielson;

import com.kielson.item.ExpandedWeaponryItems;
import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;

public class ExpandedWeaponryLootTables {

    public static void initialize() {
        LootTableEvents.MODIFY_DROPS.register((registryEntry, context, drops) -> {
            if (!registryEntry.is(BuiltInLootTables.TRIAL_CHAMBERS_REWARD_RARE)) {
                return;
            }
            for (int i = 0; i < drops.size(); i++) {
                ItemStack stack = drops.get(i);
                if (stack.is(Items.SHIELD)) {
                    ItemStack replacement = new ItemStack(ExpandedWeaponryItems.DIAMOND_SHIELD, stack.getCount());
                    if (stack.isDamaged() && stack.getMaxDamage() > 0) {
                        float damageFraction = (float) stack.getDamageValue() / stack.getMaxDamage();
                        replacement.setDamageValue(Math.round(damageFraction * replacement.getMaxDamage()));
                    }
                    drops.set(i, replacement);
                }
            }
        });
    }
}
