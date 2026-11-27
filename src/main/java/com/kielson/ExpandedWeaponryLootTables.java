package com.kielson;

import com.kielson.item.ExpandedWeaponryItems;
import com.mojang.serialization.MapCodec;
import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.functions.LootItemFunction;
import net.minecraft.world.level.storage.loot.functions.LootItemFunctionType;

import static com.kielson.ExpandedWeaponry.MOD_ID;

public class ExpandedWeaponryLootTables {

    private static final ReplaceShieldLootFunction REPLACE_SHIELD_FUNCTION = new ReplaceShieldLootFunction();
    private static final LootItemFunctionType<ReplaceShieldLootFunction> REPLACE_SHIELD_TYPE = Registry.register(
            BuiltInRegistries.LOOT_FUNCTION_TYPE,
            ResourceLocation.fromNamespaceAndPath(MOD_ID, "replace_trial_chamber_shield"),
            new LootItemFunctionType<>(MapCodec.unit(REPLACE_SHIELD_FUNCTION))
    );

    public static void initialize() {
        LootTableEvents.MODIFY.register((key, tableBuilder, source, registries) -> {
            if (BuiltInLootTables.TRIAL_CHAMBERS_REWARD_RARE.equals(key)) {
                tableBuilder.apply(() -> REPLACE_SHIELD_FUNCTION);
            }
        });
    }

    private static final class ReplaceShieldLootFunction implements LootItemFunction {
        @Override
        public LootItemFunctionType<? extends LootItemFunction> getType() {
            return REPLACE_SHIELD_TYPE;
        }

        @Override
        public ItemStack apply(ItemStack stack, LootContext context) {
            if (!stack.is(Items.SHIELD)) {
                return stack;
            }
            ItemStack replacement = new ItemStack(ExpandedWeaponryItems.DIAMOND_SHIELD, stack.getCount());
            if (stack.isDamaged() && stack.getMaxDamage() > 0) {
                float damageFraction = (float) stack.getDamageValue() / stack.getMaxDamage();
                replacement.setDamageValue(Math.round(damageFraction * replacement.getMaxDamage()));
            }
            return replacement;
        }
    }
}
